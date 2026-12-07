package ma.xelops.accountservice.web;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import ma.xelops.accountservice.domain.Account;
import ma.xelops.accountservice.domain.AccountTransaction;
import ma.xelops.accountservice.dto.AmountRequest;
import ma.xelops.accountservice.dto.ErrorResponse;
import ma.xelops.accountservice.dto.NewAccountRequest;
import ma.xelops.accountservice.dto.TransferDto;
import ma.xelops.accountservice.exception.BusinessException;
import ma.xelops.accountservice.service.EBankService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@Tag(name = "Accounts", description = "Account management and banking operations")
public class EBankRestController {
    private final EBankService eBankService;

    @Operation(summary = "Create a new account", responses = {
            @ApiResponse(responseCode = "201", description = "Account created"),
            @ApiResponse(responseCode = "400", description = "Invalid initial balance",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    @PostMapping("/accounts")
    @ResponseStatus(HttpStatus.CREATED)
    public Account saveNewAccount(@RequestBody NewAccountRequest request) throws BusinessException {
        return eBankService.saveNewAccount(request.initialBalance(), request.type(),
                request.currency(), request.customerId());
    }

    @Operation(summary = "List all accounts")
    @GetMapping("/accounts")
    public List<Account> getAllAccounts() {
        return eBankService.getAllAccounts();
    }

    @Operation(summary = "Get an account by its id", responses = {
            @ApiResponse(responseCode = "200", description = "Account found"),
            @ApiResponse(responseCode = "404", description = "Account not found",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    @GetMapping("/accounts/{accountId}")
    public Account getAccountById(@PathVariable String accountId) throws BusinessException {
        return eBankService.getAccountById(accountId);
    }

    @Operation(summary = "List the accounts of a customer")
    @GetMapping("/customers/{customerId}/accounts")
    public List<Account> getAccountsByCustomerId(@PathVariable Long customerId) throws BusinessException {
        return eBankService.getAccountsByCustomerId(customerId);
    }

    @Operation(summary = "Credit an account", responses = {
            @ApiResponse(responseCode = "200", description = "Account credited"),
            @ApiResponse(responseCode = "400", description = "Negative amount",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Account not found",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    @PostMapping("/accounts/{accountId}/credit")
    public AccountTransaction credit(@PathVariable String accountId, @RequestBody AmountRequest request) throws BusinessException {
        return eBankService.credit(accountId, request.amount());
    }

    @Operation(summary = "Debit an account", responses = {
            @ApiResponse(responseCode = "200", description = "Account debited"),
            @ApiResponse(responseCode = "400", description = "Negative amount or insufficient balance",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Account not found",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    @PostMapping("/accounts/{accountId}/debit")
    public AccountTransaction debit(@PathVariable String accountId, @RequestBody AmountRequest request) throws BusinessException {
        return eBankService.debit(accountId, request.amount());
    }

    @Operation(summary = "Transfer Amount From One Account To Another", responses = {
            @ApiResponse(responseCode = "200", description = "Transfer successful"),
            @ApiResponse(responseCode = "400", description = "Negative amount or insufficient balance",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Account not found",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    @PostMapping("/accounts/transfer")
    public void transfer(@RequestBody TransferDto transferDto) throws BusinessException {
        eBankService.transfer(transferDto.debitedAccountId(), transferDto.creditedAccountId(), transferDto.amount());
    }
}
