package etiqa.com.my.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.hazelcast.config.Config;
import com.hazelcast.config.MapConfig;

@Configuration
public class CacheConfig {
    
    @Bean
    public Config hazelcastConfig() {
        return new Config()
                .setInstanceName("hazelcast-instance")
                .addMapConfig(new MapConfig()
                        .setName("customers")
                        .setTimeToLiveSeconds(3000)) // 50 minutes for customers
                .addMapConfig(new MapConfig()
                        .setName("products")
                        .setTimeToLiveSeconds(1800) // 30 minutes for products
                        .setMaxIdleSeconds(900));   // 15 minutes inactivity
    }
}
