package cn.itcast.redisdemo;

import io.lettuce.core.ReadFrom;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.data.redis.LettuceClientConfigurationBuilderCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.data.redis.connection.lettuce.LettuceClientConfiguration;

@SpringBootApplication
public class RedisDemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(RedisDemoApplication.class, args);
    }

    // 配置Bean,设置redis读的规则（默认情况下，写的规则就是master）
    @Bean
    public LettuceClientConfigurationBuilderCustomizer lettuceClientConfigurationBuilderCustomizer() {
        // Lambda表达式
        // 读的规则是slave（从）为主要，如果从有问题，再从主（master）中读
        /*
        *
        *     public static final ReadFrom MASTER = new ReadFromImpl.ReadFromMaster();  // 主
    public static final ReadFrom MASTER_PREFERRED = new ReadFromImpl.ReadFromMasterPreferred(); // 主优先
    public static final ReadFrom REPLICA_PREFERRED = new ReadFromImpl.ReadFromReplicaPreferred();
    /** @deprecated
        @Deprecated
        public static final ReadFrom SLAVE_PREFERRED;
        public static final ReadFrom REPLICA;
        /** @deprecated
        @Deprecated
        public static final ReadFrom SLAVE;
        public static final ReadFrom NEAREST;
        public static final ReadFrom ANY;
        *
        *
        * */
        return clientConfigurationBuilder -> clientConfigurationBuilder.readFrom(ReadFrom.REPLICA_PREFERRED);
    }
}
