package ma.xelops.ebankaiagent.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI ebankAiAgentOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("E-Bank AI Agent API")
                        .description("AI agent that manages E-Bank accounts through MCP tools")
                        .version("v1"));
    }
}
