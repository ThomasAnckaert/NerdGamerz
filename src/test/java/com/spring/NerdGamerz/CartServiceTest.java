package com.spring.NerdGamerz;

import com.spring.NerdGamerz.data_access.dao.CartDataAccess;
import com.spring.NerdGamerz.data_access.dao.CartLineDataAccess;
import com.spring.NerdGamerz.data_access.dao.ProductDataAccess;
import com.spring.NerdGamerz.data_access.dao.UserDataAccess;
import com.spring.NerdGamerz.model.Cart;
import com.spring.NerdGamerz.model.CartLine;
import com.spring.NerdGamerz.model.Product;
import com.spring.NerdGamerz.model.User;
import com.spring.NerdGamerz.service.CartService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import jakarta.servlet.http.HttpSession;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CartServiceTest {

    @Mock
    private CartDataAccess cda;

    @Mock
    private CartLineDataAccess clda;

    @Mock
    private UserDataAccess uda;

    @Mock
    private ProductDataAccess pda;

    @Mock
    private HttpSession session;

    private CartService cartService;

    private User user;
    private Product product;
    private Cart cart;

    @BeforeEach
    void setUp() {

        cartService = new CartService(
                cda,
                clda,
                uda,
                pda
        );

        user = new User();
        user.setId(1);

        product = new Product();
        product.setId(10);
        product.setPrix(50.0);
        product.setStock(100);

        cart = new Cart();
        cart.setId(5);
        cart.setCustomer(user);
    }

    @Test
    void shouldReturnExistingCart() {

        when(cda.getCurrentCart(user.getId()))
                .thenReturn(cart);

        Cart result = cartService.getCartbyUserOrCreateIt(user);

        assertNotNull(result);
        assertEquals(cart, result);

        verify(cda).getCurrentCart(user.getId());
        verify(cda, never()).addCart(any());
    }


    @Test
    void shouldCreateCartWhenUserHasNoCart() {

        when(cda.getCurrentCart(user.getId()))
                .thenReturn(null);

        Cart result = cartService.getCartbyUserOrCreateIt(user);

        assertNotNull(result);
        assertEquals(user, result.getCustomer());

        verify(cda).getCurrentCart(user.getId());
        verify(cda).addCart(result);
    }

    @Test
    void shouldAddNewProductToCart() {

        when(cda.getCurrentCart(user.getId()))
                .thenReturn(cart);

        when(clda.findByCartIdAndProductId(
                cart.getId(),
                product.getId()
        )).thenReturn(null);

        cartService.addProductToCart(
                product,
                user,
                2
        );

        verify(clda).addCartLine(argThat(cl ->

                cl.getCart().equals(cart)
                        && cl.getProduct().equals(product)
                        && cl.getStock() == 2
                        && cl.getTotalPriceLine() == 100.0
        ));
    }


    @Test
    void shouldIncreaseExistingProductQuantity() {

        CartLine existingLine = new CartLine();

        existingLine.setId(20);
        existingLine.setCart(cart);
        existingLine.setProduct(product);
        existingLine.setStock(2);
        existingLine.setTotalPriceLine(100.0);

        when(cda.getCurrentCart(user.getId()))
                .thenReturn(cart);

        when(clda.findByCartIdAndProductId(
                cart.getId(),
                product.getId()
        )).thenReturn(existingLine);

        cartService.addProductToCart(
                product,
                user,
                3
        );

        assertEquals(5, existingLine.getStock());
        assertEquals(250.0, existingLine.getTotalPriceLine());

        verify(clda).editCartLine(existingLine);
        verify(clda, never()).addCartLine(any());
    }

    @Test
    void shouldReturnAllCartLines() {

        CartLine line1 = new CartLine();
        CartLine line2 = new CartLine();

        List<CartLine> lines = Arrays.asList(
                line1,
                line2
        );

        when(cda.getCurrentCart(user.getId()))
                .thenReturn(cart);

        when(clda.findByCartId(cart.getId()))
                .thenReturn(lines);

        List<CartLine> result =
                cartService.getAllCartLines(user);

        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals(lines, result);

        verify(clda).findByCartId(cart.getId());
    }

    @Test
    void shouldCreateSessionCartWhenItDoesNotExist() {

        when(session.getAttribute("cart"))
                .thenReturn(null);

        cartService.addProductToSessionCart(
                product,
                2,
                session
        );

        verify(session).setAttribute(
                eq("cart"),
                argThat(value -> {

                    List<CartLine> lines =
                            (List<CartLine>) value;

                    return lines.size() == 1
                            && lines.get(0).getProduct().equals(product)
                            && lines.get(0).getStock() == 2
                            && lines.get(0).getTotalPriceLine() == 100.0;
                })
        );
    }

    @Test
    void shouldIncreaseProductQuantityInSessionCart() {

        CartLine line = new CartLine();

        line.setProduct(product);
        line.setStock(2);
        line.setTotalPriceLine(100.0);

        List<CartLine> lines =
                new ArrayList<>();

        lines.add(line);

        when(session.getAttribute("cart"))
                .thenReturn(lines);

        cartService.addProductToSessionCart(
                product,
                3,
                session
        );

        assertEquals(5, line.getStock());
        assertEquals(250.0, line.getTotalPriceLine());

        assertEquals(1, lines.size());
    }


    @Test
    void shouldAddDifferentProductToSessionCart() {

        Product anotherProduct = new Product();

        anotherProduct.setId(20);
        anotherProduct.setPrix(100.0);
        anotherProduct.setStock(50);

        CartLine line = new CartLine();

        line.setProduct(product);
        line.setStock(2);
        line.setTotalPriceLine(100.0);

        List<CartLine> lines =
                new ArrayList<>();

        lines.add(line);

        when(session.getAttribute("cart"))
                .thenReturn(lines);

        cartService.addProductToSessionCart(
                anotherProduct,
                1,
                session
        );

        assertEquals(2, lines.size());

        assertEquals(
                anotherProduct,
                lines.get(1).getProduct()
        );

        assertEquals(
                1,
                lines.get(1).getStock()
        );

        assertEquals(
                100.0,
                lines.get(1).getTotalPriceLine()
        );
    }

    @Test
    void shouldEditLoggedUserCartLine() {

        CartLine lineToUpdate = new CartLine();

        lineToUpdate.setId(20);
        lineToUpdate.setCart(cart);
        lineToUpdate.setProduct(product);
        lineToUpdate.setStock(2);
        lineToUpdate.setTotalPriceLine(100.0);

        CartLine requestedLine = new CartLine();

        requestedLine.setProduct(product);
        requestedLine.setStock(5);

        when(cda.getCurrentCart(user.getId()))
                .thenReturn(cart);

        when(clda.findByCartIdAndProductId(
                cart.getId(),
                product.getId()
        )).thenReturn(lineToUpdate);

        cartService.editCartLine(
                session,
                requestedLine,
                user
        );

        assertEquals(5, lineToUpdate.getStock());
        assertEquals(250.0, lineToUpdate.getTotalPriceLine());

        verify(clda).editCartLine(lineToUpdate);
    }


    @Test
    void shouldEditGuestCartLine() {

        CartLine existingLine = new CartLine();

        existingLine.setProduct(product);
        existingLine.setStock(2);
        existingLine.setTotalPriceLine(100.0);

        CartLine requestedLine = new CartLine();

        requestedLine.setProduct(product);
        requestedLine.setStock(4);

        List<CartLine> lines =
                new ArrayList<>();

        lines.add(existingLine);

        when(session.getAttribute("cart"))
                .thenReturn(lines);

        cartService.editCartLine(
                session,
                requestedLine,
                null
        );

        assertEquals(4, existingLine.getStock());
        assertEquals(200.0, existingLine.getTotalPriceLine());
    }

    @Test
    void shouldSetCartAsPaidAndUpdateProductStock() {

        CartLine line = new CartLine();

        line.setId(20);
        line.setCart(cart);
        line.setProduct(product);
        line.setStock(3);
        line.setTotalPriceLine(150.0);

        when(cda.getCurrentCart(user.getId()))
                .thenReturn(cart);

        when(clda.findByCartId(cart.getId()))
                .thenReturn(Arrays.asList(line));

        when(uda.findById(user.getId()))
                .thenReturn(user);

        cartService.setCartAsPaid(user.getId(), cart.getPaidPrice());

        assertTrue(cart.isPaid());

        assertEquals(
                97,
                product.getStock()
        );

        verify(cda).editCart(cart);
        verify(pda).update(product);
    }

    @Test
    void shouldDeleteLoggedUserCartLine() {

        CartLine line = new CartLine();

        line.setId(20);
        line.setProduct(product);

        when(clda.findById(20))
                .thenReturn(line);

        cartService.deleteCartLine(
                20,
                session,
                user
        );

        verify(clda).findById(20);
        verify(clda).delete(20);
    }


    @Test
    void shouldDeleteGuestCartLine() {

        CartLine line = new CartLine();

        line.setId(10);
        line.setProduct(product);

        List<CartLine> lines =
                new ArrayList<>();

        lines.add(line);

        when(session.getAttribute("cart"))
                .thenReturn(lines);

        cartService.deleteCartLine(
                product.getId(),
                session,
                null
        );

        assertTrue(lines.isEmpty());

        verify(session).setAttribute(
                eq("cart"),
                eq(lines)
        );
    }

    @Test
    void shouldReturnGuestCartPrice() {

        CartLine line1 = new CartLine();
        line1.setTotalPriceLine(100.0);

        CartLine line2 = new CartLine();
        line2.setTotalPriceLine(50.0);

        when(session.getAttribute("cart"))
                .thenReturn(Arrays.asList(
                        line1,
                        line2
                ));

        Double result =
                cartService.getCartPrice(
                        session,
                        null
                );

        assertEquals(150.0, result);
    }


    @Test
    void shouldReturnZeroWhenGuestCartIsEmpty() {

        when(session.getAttribute("cart"))
                .thenReturn(null);

        Double result =
                cartService.getCartPrice(
                        session,
                        null
                );

        assertEquals(0.0, result);
    }


    @Test
    void shouldReturnLoggedUserCartPrice() {

        CartLine line1 = new CartLine();
        line1.setTotalPriceLine(100.0);

        CartLine line2 = new CartLine();
        line2.setTotalPriceLine(75.0);

        when(cda.getCurrentCart(user.getId()))
                .thenReturn(cart);

        when(clda.findByCartId(cart.getId()))
                .thenReturn(Arrays.asList(
                        line1,
                        line2
                ));

        Double result =
                cartService.getCartPrice(
                        session,
                        user
                );

        assertEquals(175.0, result);
    }

    @Test
    void shouldMergeGuestCartWithExistingLoggedCartLine() {

        CartLine guestLine = new CartLine();

        guestLine.setProduct(product);
        guestLine.setStock(2);
        guestLine.setTotalPriceLine(100.0);

        CartLine loggedLine = new CartLine();

        loggedLine.setProduct(product);
        loggedLine.setStock(3);
        loggedLine.setTotalPriceLine(150.0);

        when(session.getAttribute("cart"))
                .thenReturn(
                        new ArrayList<>(
                                Arrays.asList(guestLine)
                        )
                );

        when(cda.getCurrentCart(user.getId()))
                .thenReturn(cart);

        when(clda.findByCartIdAndProductId(
                cart.getId(),
                product.getId()
        )).thenReturn(loggedLine);

        cartService.mergeCarts(
                session,
                user
        );

        assertEquals(5, loggedLine.getStock());
        assertEquals(250.0, loggedLine.getTotalPriceLine());

        verify(clda).editCartLine(loggedLine);
        verify(session).removeAttribute("cart");
    }


    @Test
    void shouldAddGuestCartLineToLoggedCartWhenProductDoesNotExist() {

        CartLine guestLine = new CartLine();

        guestLine.setProduct(product);
        guestLine.setStock(2);
        guestLine.setTotalPriceLine(100.0);

        List<CartLine> guestLines =
                new ArrayList<>();

        guestLines.add(guestLine);

        when(session.getAttribute("cart"))
                .thenReturn(guestLines);

        when(cda.getCurrentCart(user.getId()))
                .thenReturn(cart);

        when(clda.findByCartIdAndProductId(
                cart.getId(),
                product.getId()
        )).thenReturn(null);

        cartService.mergeCarts(
                session,
                user
        );

        assertEquals(
                cart,
                guestLine.getCart()
        );

        verify(clda).addCartLine(guestLine);
        verify(session).removeAttribute("cart");
    }


    @Test
    void shouldNotMergeWhenGuestCartIsEmpty() {

        when(session.getAttribute("cart"))
                .thenReturn(null);

        when(cda.getCurrentCart(user.getId()))
                .thenReturn(cart);

        cartService.mergeCarts(
                session,
                user
        );

        verify(clda, never()).addCartLine(any());
        verify(clda, never()).editCartLine(any());

        verify(session, never())
                .removeAttribute("cart");
    }
}