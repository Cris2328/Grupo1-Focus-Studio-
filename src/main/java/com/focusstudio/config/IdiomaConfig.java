package com.focusstudio.config;

import java.util.Locale;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.LocaleResolver;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.i18n.CookieLocaleResolver;
import org.springframework.web.servlet.i18n.LocaleChangeInterceptor;

@Configuration
public class IdiomaConfig implements WebMvcConfigurer {

    private static final Locale ESPANOL_COSTA_RICA = Locale.forLanguageTag("es-CR");

    @Bean
    LocaleResolver localeResolver() {
        var resolver = new CookieLocaleResolver("focus-locale");
        resolver.setDefaultLocale(ESPANOL_COSTA_RICA);
        return resolver;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        var idioma = new LocaleChangeInterceptor() {
            @Override
            protected Locale parseLocaleValue(String valor) {
                return switch (valor) {
                    case "es-CR" -> ESPANOL_COSTA_RICA;
                    case "en" -> Locale.ENGLISH;
                    default -> throw new IllegalArgumentException("Idioma no disponible");
                };
            }
        };
        idioma.setParamName("lang");
        idioma.setHttpMethods("GET");
        idioma.setIgnoreInvalidLocale(true);
        registry.addInterceptor(idioma).excludePathPatterns("/css/**", "/js/**", "/img/**");
    }
}
