package com.chtrembl.petstore.order.config;

import com.azure.spring.data.cosmos.repository.config.EnableCosmosRepositories;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConditionalOnProperty(
        name = "spring.cloud.azure.cosmos.enabled",
        havingValue = "true",
        matchIfMissing = false
)
@EnableCosmosRepositories(
        basePackages = "com.chtrembl.petstore.order.repository"
)
public class CosmosDbConfig {
}
