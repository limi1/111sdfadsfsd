//package cn.xyg.config.mybatis;
//
//import cn.xyg.comm.base.MySqlCrudServiceImpl;
//import org.mybatis.spring.boot.autoconfigure.MybatisAutoConfiguration;
//import org.springframework.boot.autoconfigure.AutoConfigureAfter;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import tk.mybatis.spring.mapper.MapperScannerConfigurer;
//
//import java.util.Properties;
//
//@Configuration
//@AutoConfigureAfter(MybatisAutoConfiguration.class)
//public class MyBatisConfig {
//
//	@Bean
//	public MapperScannerConfigurer mapperScannerConfigurer() {
//		MapperScannerConfigurer mapperScannerConfigurer = new MapperScannerConfigurer();
//		mapperScannerConfigurer.setSqlSessionFactoryBeanName("sqlSessionFactory");
//		mapperScannerConfigurer.setBasePackage("cn.xyg.comm.base");
//
//		Properties properties = new Properties();
//		properties.setProperty("mappers", MySqlCrudServiceImpl.class.getName());
//		properties.setProperty("notEmpty", "false");
//		properties.setProperty("IDENTITY", "MYSQL");
//		mapperScannerConfigurer.setProperties(properties);
//		return mapperScannerConfigurer;
//	}
//
//}
