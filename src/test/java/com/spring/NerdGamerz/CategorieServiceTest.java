package com.spring.NerdGamerz;

import com.spring.NerdGamerz.data_access.dao.CategorieDataAccess;
import com.spring.NerdGamerz.model.Categorie;
import com.spring.NerdGamerz.service.CategorieService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CategorieServiceTest {

    @Mock
    private CategorieDataAccess cda;

    private CategorieService categorieService;

    @BeforeEach
    void setUp() {
        categorieService = new CategorieService(cda);
    }

    @Test
    void getAllCategoriesTest() {

        Categorie categorie1 = new Categorie();
        Categorie categorie2 = new Categorie();

        List<Categorie> categories =
                Arrays.asList(categorie1, categorie2);

        when(cda.findAll())
                .thenReturn(categories);

        List<Categorie> result =
                categorieService.getAllCategories();

        assertEquals(
                categories,
                result
        );
    }
}