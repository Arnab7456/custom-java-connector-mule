package org.mule.extension.test.internal;

import org.mule.runtime.extension.api.annotation.Extension;
import org.mule.runtime.extension.api.annotation.Configurations;
import org.mule.runtime.extension.api.annotation.dsl.xml.Xml;
import static org.mule.sdk.api.meta.JavaVersion.JAVA_17;
import org.mule.sdk.api.annotation.JavaVersionSupport;

/**
 * This is the main class of an extension, is the entry point from which configurations, connection providers, operations
 * and sources are going to be declared.
 */
@Xml(prefix = "custom-mule-app")
@Extension(name = "Custom-mule-app")
@JavaVersionSupport({JAVA_17})
@Configurations(CustommuleappConfiguration.class)
public class CustommuleappExtension {

}