package ma.xelops.accountservice.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Builder
public record TransferDto(String debitedAccountId, String creditedAccountId, double amount) {
}
