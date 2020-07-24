//package cn.xyg.comm.redis.config;
//
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.beans.factory.annotation.Qualifier;
//import org.springframework.boot.context.properties.ConfigurationProperties;
//import org.springframework.cache.annotation.CachingConfigurerSupport;
//import org.springframework.cache.interceptor.KeyGenerator;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import redis.clients.jedis.JedisPool;
//import redis.clients.jedis.JedisPoolConfig;
//
//import java.lang.reflect.Method;
//
///**
// * @author xuanxu
// * @Description
// * @Date 2018-12-26 9:18
// */
////@Configuration
//public class JedisConfig extends CachingConfigurerSupport {
//    private Logger LOGGER = LoggerFactory.getLogger(JedisConfig.class);
//    @Autowired
//    private RedisConfigProperties redisConfigProperties;
//
//    @Bean(name = "jedisPoolConfig")
//    @ConfigurationProperties(prefix = "spring.redis.pool-config")
//    public JedisPoolConfig getRedisConfig() {
//        JedisPoolConfig config = new JedisPoolConfig();
//        return config;
//    }
//
//    @Bean(name = "jedisPool")
//    public JedisPool jedisPool(@Qualifier(value = "jedisPoolConfig") final JedisPoolConfig jedisPoolConfig) {
//        LOGGER.info("Jedis Pool build start ");
//        String host = redisConfigProperties.getHost();
//        Integer timeout = redisConfigProperties.getTimeout();
//        int port = redisConfigProperties.getPort();
//        String password = redisConfigProperties.getPassword();
//        int database = redisConfigProperties.getDatabase();
//        JedisPool jedisPool = new JedisPool(jedisPoolConfig, host, port, timeout, password, database);
//        LOGGER.info("Jedis Pool build success  host={} , port={}", host, port);
//        return jedisPool;
//    }
//
//    /*定义缓存数据 key 生成策略的bean
//   包名+类名+方法名+所有参数
//   */
//    @Bean
//    public KeyGenerator wiselyKeyGenerator() {
//        return new KeyGenerator() {
//            @Override
//            public Object generate(Object target, Method method, Object... params) {
//                StringBuilder sb = new StringBuilder();
//                sb.append(target.getClass().getName());
//                sb.append(method.getName());
//                for (Object obj : params) {
//                    sb.append(obj.toString());
//                }
//                return sb.toString();
//            }
//        };
//
//    }
//
////    /*要启用spring缓存支持,需创建一个 CacheManager的 bean，CacheManager 接口有很多实现，这里Redis 的集成，用 RedisCacheManager这个实现类
////    Redis 不是应用的共享内存，它只是一个内存服务器，就像 MySql 似的，
////    我们需要将应用连接到它并使用某种“语言”进行交互，因此我们还需要一个连接工厂以及一个 Spring 和 Redis 对话要用的 RedisTemplate，
////    这些都是 Redis 缓存所必需的配置，把它们都放在自定义的 CachingConfigurerSupport 中
////     */
////    @Bean
////    public CacheManager cacheManager(
////            @SuppressWarnings("rawtypes") RedisTemplate redisTemplate) {
////        RedisCacheManager cacheManager = new RedisCacheManager(redisTemplate);
////        cacheManager.setUsePrefix(true);
//////        RedisCachePrefix cachePrefix = new RedisPrefix("prefix");
//////        cacheManager.setCachePrefix(cachePrefix);
////        // 整体缓存过期时间
////        cacheManager.setDefaultExpiration(3600L);
////        // 设置缓存过期时间。key和缓存过期时间，单位秒
////        Map<String, Long> expiresMap = new HashMap<>();
////        expiresMap.put("user", 1000L);
////        cacheManager.setExpires(expiresMap);
////        return cacheManager;
////    }
////
////    //1.项目启动时此方法先被注册成bean被spring管理
////    @Bean
////    public RedisTemplate<String, String> redisTemplate(
////            RedisConnectionFactory factory) {StringRedisTemplate template = new StringRedisTemplate(factory);
////        Jackson2JsonRedisSerializer jackson2JsonRedisSerializer = new Jackson2JsonRedisSerializer(Object.class);
////        ObjectMapper om = new ObjectMapper();
////        om.setVisibility(PropertyAccessor.ALL, JsonAutoDetect.Visibility.ANY);
////        om.enableDefaultTyping(ObjectMapper.DefaultTyping.NON_FINAL);
////        jackson2JsonRedisSerializer.setObjectMapper(om);
////        template.setValueSerializer(jackson2JsonRedisSerializer);
////        template.afterPropertiesSet();
////        return template;
////    }
//}
