package ma.xelops.ebankaiagent.web;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import ma.xelops.ebankaiagent.agents.EBankAIAgent;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/ebank-ai-agent/chat")
@Tag(name = "E-Bank AI Agent", description = "Chat with the E-Bank AI agent")
public class EbankAgentRestController {

    private final EBankAIAgent ebankAIAgent;

    @GetMapping
    @Operation(summary = "Send a question to the AI agent",
            description = "The agent uses the account-service MCP tools to answer")
    public String chat(@Parameter(description = "User question", example = "give me accounts list")
                       @RequestParam String query) {
        return ebankAIAgent.chat(query);
    }
}
