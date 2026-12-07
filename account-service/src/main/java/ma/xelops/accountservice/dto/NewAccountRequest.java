package ma.xelops.accountservice.dto;

import ma.xelops.accountservice.enums.AccountTyeEnum;

public record NewAccountRequest(double initialBalance, AccountTyeEnum type, String currency, Long customerId) {
}
