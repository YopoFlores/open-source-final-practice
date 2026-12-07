package com.apuwinery.platform.u202412124.shared.infrastructure.i18n.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.LocaleResolver;
import org.springframework.web.servlet.i18n.AcceptHeaderLocaleResolver;

import java.util.List;
import java.util.Locale;

/**
 * Configures the locale resolution from the {@code Accept-Language} request header.
 * Supported languages: English (en, en-US) by default and Spanish (es, es-PE).
 *
 * @author Juan Diego Flores Rios
 */
@Configuration
public class LocaleConfiguration {

    /**
     * Creates the locale resolver based on the Accept-Language header.
     *
     * @return the locale resolver
     */
    @Bean
    public LocaleResolver localeResolver() {
        var resolver = new AcceptHeaderLocaleResolver();
        resolver.setSupportedLocales(List.of(
                Locale.ENGLISH, Locale.US,
                Locale.forLanguageTag("es"), Locale.forLanguageTag("es-PE")));
        resolver.setDefaultLocale(Locale.ENGLISH);
        return resolver;
    }
}
