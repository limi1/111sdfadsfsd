//package cn.xyg.comm.redis;
//
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.stereotype.Component;
//import redis.clients.jedis.Jedis;
//import redis.clients.jedis.JedisPool;
//import redis.clients.jedis.exceptions.JedisException;
//
//import java.io.IOException;
//
///**
// * @author xuanxu
// * @Description
// * @Date 2018-12-26 10:19
// */
////@Component
//public class RedisClient {
//    private static final Logger LOGGER = LoggerFactory.getLogger(RedisClient.class);
//
//    public <T> T invoke(JedisPool pool, RedisClientInvoker<T> clients) {
//        T obj = null;
//        Jedis jedis = null;
//        boolean broken = false;
//        try {
//            jedis = pool.getResource();
//            obj = clients.invoke(jedis);
//        } catch (JedisException | IOException ex) {
//            LOGGER.error(ex.getMessage(), ex);
//        } finally {
//            if (jedis != null) {
//                if (jedis.isConnected())
//                    jedis.close();
//            }
//        }
//        return obj;
//    }
//}
