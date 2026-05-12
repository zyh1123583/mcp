package cn.xfg.ai.mcp.server.test;

import cn.xfg.ai.mcp.server.test.service.TestService;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

/**
 * http://localhost:8701/sse
 * http://127.0.0.1:8701/sse
 */
@SpringBootApplication
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
///解决
    @Bean
    public ToolCallbackProvider testTools(TestService testService){
        return MethodToolCallbackProvider.builder()
                .toolObjects(testService).build();
    }
}
