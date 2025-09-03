package vn.f19.truecaller.fw.config.property;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "spring.redis")
public class RedisProperties {
    
    private String host = "localhost";
    private int port = 6379;
    private String password;
    private int database = 0;
    private int timeout = 2000;
    private int ttl = 15;
    private int longTermTtl = 7; // 7 days
    
    private Lettuce lettuce = new Lettuce();
    private String addresses;
    
    @Data
    public static class Lettuce {
        private Pool pool = new Pool();
        
        @Data
        public static class Pool {
            private int maxActive = 8;
            private int maxIdle = 8;
            private int minIdle = 0;
            private long maxWait = -1;
        }
    }
} 