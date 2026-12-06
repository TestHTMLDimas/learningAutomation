package projectConfiguration;

import org.aeonbits.owner.Config;
import org.aeonbits.owner.ConfigFactory;

@Config.Sources({
        "system:properties",
        "classpath:config.properties"
})

public interface TestConfig extends org.aeonbits.owner.Config {

    TestConfig INSTANCE = ConfigFactory.create(TestConfig.class);

    @Key("app.ui.url")
    @DefaultValue("http://localhost:8080/")
    String uiUrl();

    @Key("app.api.url")
    @DefaultValue("http://localhost:8080/")
    String apiUrl();

    @Key("selenide.element-search-timeout-ms")
    @DefaultValue("5000")
    long elementSearchTimeoutMs();

    @Key("logging.mode")
    @DefaultValue("INFO")
    String loggingMode();

    @Key("admin.username")
    @DefaultValue("admin")
    String adminUsername();

    @Key("admin.password")
    @DefaultValue("secret123")
    String adminPassword();

    @Key("product.starter.name")
    @DefaultValue("Новый год")
    String starterProductName();

    @Key("product.starter.price")
    @DefaultValue("25.0")
    double starterProductPrice();
}