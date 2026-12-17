package com.rdkm.tdkservice.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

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

    /**
     * Rejects a category that the deployment flavour does not serve. A null category is ignored.
     *
     * @throws UnsupportedFlavorException if the flavour does not serve the category
     */
    public void validateSupported(Category category) {
        if (category != null && !supports(category)) {
            LOGGER.error("Category {} is not served by the {} deployment", category.getName(), flavor);
            LOGGER.error("This is not a supported API");
            throw new UnsupportedFlavorException("Bad Request");
        }
    }
}
