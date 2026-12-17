/*
* If not stated otherwise in this file or this component's LICENSE file the
* following copyright and licenses apply:
*
* Copyright 2025 RDK Management
*
* Licensed under the Apache License, Version 2.0 (the "License");
* you may not use this file except in compliance with the License.
* You may obtain a copy of the License at
*
*
http://www.apache.org/licenses/LICENSE-2.0
*
* Unless required by applicable law or agreed to in writing, software
* distributed under the License is distributed on an "AS IS" BASIS,
* WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
* See the License for the specific language governing permissions and
* limitations under the License.
*/
package com.rdkm.tdkservice.util;

import java.util.Locale;

import com.rdkm.tdkservice.enums.Category;

/**
 * Deployment flavour of this TDK Test Manager instance, read from the RDK_FLAVOUR environment variable.
 */
public enum RDKFlavour {
    RDKV("RDKV") {
        @Override
        public boolean supports(Category category) {
            return category != Category.RDKB;
        }
    },
    RDKB("RDKB") {
        @Override
        public boolean supports(Category category) {
            return category != Category.RDKV && category != Category.RDKV_RDKSERVICE;
        }
    },
    RDKV_RDKB("RDKV,RDKB") {
        @Override
        public boolean supports(Category category) {
            return true;
        }
    };

    public static final String ENV_VARIABLE = "RDK_FLAVOUR";

    private final String value;

    RDKFlavour(String value) {
        this.value = value;
    }

    /**
     * Returns the value used in RDK_FLAVOUR and passed to deployment scripts.
     *
     * @return the flavour value, for example RDKV,RDKB
     */
    public String getValue() {
        return value;
    }

    /**
     * Resolves the flavour from the environment. A missing value means the combined RDKV,RDKB deployment.
     *
     * @return the configured flavour
     * @throws IllegalStateException if the value is not RDKV, RDKB or RDKV,RDKB
     */
    public static RDKFlavour fromEnvironment() {
        return parse(System.getenv(ENV_VARIABLE));
    }

    /**
     * Parses a flavour value. A null or blank value means RDKV,RDKB.
     *
     * @param value the raw flavour value
     * @return the parsed flavour
     * @throws IllegalStateException if the value is not RDKV, RDKB or RDKV,RDKB
     */
    public static RDKFlavour parse(String value) {
        if (value == null || value.isBlank()) {
            return RDKV_RDKB;
        }
        String normalized = value.trim().toUpperCase(Locale.ROOT);
        for (RDKFlavour flavour : values()) {
            if (flavour.value.equals(normalized)) {
                return flavour;
            }
        }
        throw new IllegalStateException(
                "Invalid " + ENV_VARIABLE + " value '" + value + "'. Expected RDKV, RDKB or RDKV,RDKB");
    }

    /**
     * Checks whether this deployment serves content for the given category.
     * RDKV,RDKB serves every category. RDKC is shared by all deployments.
     *
     * @param category the category to check
     * @return true if this deployment serves the category
     */
    public abstract boolean supports(Category category);
}
