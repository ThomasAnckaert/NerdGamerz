package com.spring.NerdGamerz.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.ResourceBundleMessageSource;
import org.springframework.web.servlet.LocaleResolver;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.i18n.CookieLocaleResolver;
import org.springframework.web.servlet.i18n.LocaleChangeInterceptor;

import java.time.Duration;
import java.util.Locale;

@Configuration
public class ThymeleafConfiguration implements WebMvcConfigurer {

    @Bean
    public ResourceBundleMessageSource messageSource(){
        ResourceBundleMessageSource r = new ResourceBundleMessageSource();
        r.setDefaultEncoding("UTF-8");
        r.setBasenames("translations/general");
        r.setUseCodeAsDefaultMessage(true);
        r.setDefaultLocale(Locale.ENGLISH);
        return r;
    }

    @Bean
    public LocaleResolver localeResolver(){
        CookieLocaleResolver c = new CookieLocaleResolver("languageCookie");
        c.setDefaultLocale(Locale.ENGLISH);
        c.setCookieMaxAge(Duration.ofMillis(-1));
        return c;
    }

    @Override
    public void addInterceptors(InterceptorRegistry i){
        LocaleChangeInterceptor l = new LocaleChangeInterceptor();
        l.setParamName("language");
        i.addInterceptor(l);
    }

}