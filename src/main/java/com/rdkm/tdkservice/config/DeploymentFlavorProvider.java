package com.rdkm.tdkservice.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import java.util.Locale;
import com.rdkm.tdkservice.enums.Category;
import com.rdkm.tdkservice.exception.UnsupportedFlavorException;
import com.rdkm.tdkservice.util.RDKFlavour;

/**
 * Exposes the deployment flavour as a Spring bean. The flavour is read once at startup,
 * so an invalid RDK_FLAVOUR value stops the application before it serves requests.
 */
@Component
public class DeploymentFlavorProvider {

    private static final Logger LOGGER = LoggerFactory.getLogger(DeploymentFlavorProvider.class);

    private final RDKFlavour flavor = RDKFlavour.fromEnvironment();

    public RDKFlavour getFlavor() {
        return flavor;
    }

    public boolean supports(Category category) {
        return flavor.supports(category);
    }

	public void validateSupported(String category) {
		Category parsed = (category == null || category.isBlank()) ? null
				: Category.getCategory(category.trim().toUpperCase(Locale.ROOT));
		if (parsed == null || !supports(parsed)) {
			LOGGER.error("Category {} is not served by the {} deployment", category, flavor);
			LOGGER.error("This is not a supported API");
			throw new UnsupportedFlavorException("Bad Request");
		}
    }
}
