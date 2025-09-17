package vn.iostar.configs;

import org.springframework.boot.web.embedded.tomcat.TomcatServletWebServerFactory;
import org.springframework.boot.web.server.WebServerFactory;
import org.springframework.boot.web.server.WebServerFactoryCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Cấu hình Tomcat để nhận diện các JSP trong META-INF
 * Đặt file: src/main/java/vn/iostar/configs/TomcatJSPConfiguration.java
 */
@Configuration
public class TomcatJSPConfiguration {

    @Bean
    public WebServerFactoryCustomizer<WebServerFactory> staticResourceCustomizer() {
        return factory -> {
            if (factory instanceof TomcatServletWebServerFactory tomcatFactory) {
                tomcatFactory.addContextCustomizers(
                        context -> context.addLifecycleListener(new JSPStaticResourceConfigurer(context))
                );
            }
        };
    }
}
