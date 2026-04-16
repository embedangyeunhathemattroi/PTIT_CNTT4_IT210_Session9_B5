package com.example.ss9b05.config;

import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.ResourceBundleMessageSource;
import org.springframework.web.servlet.LocaleResolver;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.i18n.CookieLocaleResolver;
import org.springframework.web.servlet.i18n.LocaleChangeInterceptor;
import java.time.Duration;

import java.util.Locale;

@Configuration
@EnableWebMvc
public class I18nConfig implements WebMvcConfigurer {

    // Load file messages
    @Bean
    public MessageSource messageSource() {
        ResourceBundleMessageSource ms = new ResourceBundleMessageSource();
        ms.setBasename("messages");
        ms.setDefaultEncoding("UTF-8");
        ms.setDefaultLocale(Locale.ENGLISH); // fallback
        return ms;
    }

    // Lưu ngôn ngữ = Cookie
    @Bean
    public LocaleResolver localeResolver() {
        CookieLocaleResolver resolver = new CookieLocaleResolver();
        resolver.setDefaultLocale(Locale.ENGLISH);
        resolver.setCookieName("lang");

        // FIX lỗi ở đây
        resolver.setCookieMaxAge(Duration.ofDays(7));

        return resolver;
    }

    // Chặn URL để đổi ngôn ngữ
    @Bean
    public LocaleChangeInterceptor interceptor() {
        LocaleChangeInterceptor lc = new LocaleChangeInterceptor();
        lc.setParamName("lang");
        return lc;
    }

    // Add interceptor
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(interceptor());
    }
}