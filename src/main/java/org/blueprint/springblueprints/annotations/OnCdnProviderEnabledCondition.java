package org.blueprint.springblueprints.annotations;

import org.springframework.boot.autoconfigure.condition.ConditionOutcome;
import org.springframework.boot.autoconfigure.condition.SpringBootCondition;
import org.springframework.context.annotation.ConditionContext;
import org.springframework.core.type.AnnotatedTypeMetadata;

public class OnCdnProviderEnabledCondition extends SpringBootCondition {

    @Override
    public ConditionOutcome getMatchOutcome(ConditionContext context, AnnotatedTypeMetadata metadata) {
        String cdnProvider = (String) metadata.getAnnotationAttributes(ConditionalOnEnabledCdnProvider.class.getName()).get("value");
        String propertyKey = "blueprint-config.cdn-providers." + cdnProvider + ".enabled";
        boolean enabled = context.getEnvironment().getProperty(propertyKey, Boolean.class, false);
        
        return enabled 
            ? ConditionOutcome.match("CDN provider " + cdnProvider + " is enabled")
            : ConditionOutcome.noMatch("CDN provider " + cdnProvider + " is not enabled");
    }
}