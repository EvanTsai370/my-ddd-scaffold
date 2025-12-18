#set( $symbol_pound = '#' )
#set( $symbol_dollar = '$' )
#set( $symbol_escape = '\' )
package ${package};

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Spring Boot 启动类
 * * 关键点：
 * 1. 包名必须是 ${package} (父包)
 * 这样它能自动扫描到：
 * - ${package}.application (Service)
 * - ${package}.interfaces (Controller)
 * - ${package}.infrastructure (RepositoryImpl, Config)
 * * 2. @SpringBootApplication
 * 包含了 @ComponentScan, @EnableAutoConfiguration, @Configuration
 */
@SpringBootApplication
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
        System.out.println("(♥◠‿◠)ﾉﾞ  项目启动成功   ლ(´ڡ`ლ)ﾞ");
    }
}