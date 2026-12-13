package com.spring.NerdGamerz.service;

import com.paypal.api.payments.*;
import com.paypal.base.rest.APIContext;
import com.paypal.base.rest.PayPalRESTException;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

@Service
public class PaypalService {
    private final APIContext context;
    public PaypalService(APIContext c){
        this.context = c;
    }

    public Payment createPayment(Double total, String currency, String methode, String intent, String description, String cancelUrl, String successUrl, Integer userId) throws PayPalRESTException {
        Amount amount = new Amount();
        amount.setCurrency(currency);
        amount.setTotal(BigDecimal.valueOf(total).setScale(2, RoundingMode.HALF_UP).toPlainString());

        Transaction t = new Transaction();
        t.setDescription(description);
        t.setAmount(amount);
        t.setCustom("CLIENT_ID=" + userId + ";TOTAL_PAID=" + total);

        List<Transaction> transactions = new ArrayList<>();
        transactions.add(t);

        Payer client = new Payer();
        client.setPaymentMethod(methode);

        RedirectUrls urls = new RedirectUrls();
        urls.setCancelUrl(cancelUrl);
        urls.setReturnUrl(successUrl);

        Payment payment = new Payment();
        payment.setIntent(intent);
        payment.setPayer(client);
        payment.setTransactions(transactions);
        payment.setRedirectUrls(urls);
        return payment.create(context);
    }

    public Payment executePayment(String paymentId, String payerId) throws PayPalRESTException{
        Payment p = new Payment();
        p.setId(paymentId);
        PaymentExecution pe = new PaymentExecution();
        pe.setPayerId(payerId);
        return p.execute(context, pe);
    }
}
