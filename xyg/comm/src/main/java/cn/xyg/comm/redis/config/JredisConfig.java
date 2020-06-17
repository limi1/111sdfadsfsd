//package cn.xyg.comm.redis.config;
//
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.data.redis.connection.*;
//import org.springframework.data.redis.connection.jedis.JedisClientConfiguration;
//import org.springframework.data.redis.connection.jedis.JedisConnectionFactory;
//import redis.clients.jedis.JedisPoolConfig;
//
//import java.time.Duration;
//
////@ConditionalOnProperty(value = {"spring.redis.cluster.nodes"}, matchIfMissing = false)
////@Configuration
//public class JredisConfig {
//
//    @Value("${spring.redis.timeout}")
//    private int redisTimeout;
//
////    @Value("${spring.redis.jedis.pool.max-active}")
////    private int maxActive = 20;
////
////    @Value("${spring.redis.jedis.pool.max-wait}")
////    private int maxWait = -1;
////
////    @Value("${spring.redis.jedis.pool.max-idle}")
////    private int maxIdle = 10;
////
////    @Value("${spring.redis.jedis.pool.min-idle}")
////    private int minIdle = 10;
//
//    @Value("${spring.redis.cluster.nodes}")
//    private String nodes;
//    @Value("${spring.redis.password}")
//    private String password;
//
//    @Bean
//    public RedisConnectionFactory connectionFactory() {
//        RedisClusterConfiguration clusterConfig = new RedisClusterConfiguration();
//        String[] serverArray = nodes.split(",");//获取服务器数组(这里要相信自己的输入，所以没有考虑空指针问题)
//
//        for (String ipPort : serverArray) {
//            String[] ipPortPair = ipPort.split(":");
//            clusterConfig.addClusterNode(new RedisNode(ipPortPair[0].trim(), Integer.valueOf(ipPortPair[1].trim())));
////            nodes.add(new RedisNode(ipPortPair[0].trim(), Integer.valueOf(ipPortPair[1].trim())));
////            sentinelConfiguration.addSentinel(new RedisNode(ipPortPair[0].trim(), Integer.valueOf(ipPortPair[1].trim())));
//        }
//
//        clusterConfig.setMaxRedirects(6);
//        clusterConfig.setPassword(RedisPassword.of(password));
//
////        JedisPoolConfig config = new JedisPoolConfig();
////        config.setMaxTotal(200);
////        config.setMaxIdle(126);
////        config.setMinIdle(16);//设置最小空闲数
////        config.setMaxWaitMillis(10000);
////        config.setTestOnBorrow(true);
////        config.setBlockWhenExhausted(true);
////        config.setTestOnReturn(true);
////        //Idle时进行连接扫描
////        config.setTestWhileIdle(true);
////        //表示idle object evitor两次扫描之间要sleep的毫秒数
////        config.setTimeBetweenEvictionRunsMillis(30000);
////        //表示idle object evitor每次扫描的最多的对象数
////        config.setNumTestsPerEvictionRun(16);
////        //表示一个对象至少停留在idle状态的最短时间，然后才能被idle object evitor扫描并驱逐；这一项只有在timeBetweenEvictionRunsMillis大于0时才有意义
////        config.setMinEvictableIdleTimeMillis(60000);
////        config.setJmxEnabled(true);
////        config.setTimeBetweenEvictionRunsMillis(1000);
////
////
////        JedisClientConfiguration jedisClientConfiguration = JedisClientConfiguration.builder()
////                .usePooling()
////                .poolConfig(config)
////                .and()
////                .readTimeout(Duration.ofMillis(redisTimeout))
////                .build();
//
//        return new JedisConnectionFactory(clusterConfig);
//    }
//}
