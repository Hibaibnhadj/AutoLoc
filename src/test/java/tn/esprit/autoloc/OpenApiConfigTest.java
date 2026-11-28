package tn.esprit.autoloc;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class OpenApiConfigTest {
    @Test void autolocOpenAPI_hasExpectedTitle() {
        var openApi = new OpenApiConfig().autolocOpenAPI();
        assertNotNull(openApi);
        assertEquals("AutoLoc API", openApi.getInfo().getTitle());
    }
}
