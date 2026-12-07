package ma.xelops.accountservice.domain;

import jakarta.persistence.*;
import lombok.*;
import ma.xelops.accountservice.enums.AccountStatusEnum;
import ma.xelops.accountservice.enums.AccountTyeEnum;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Account {
    @Id
    private String id;
    private LocalDateTime createdAt;
    private  Double balance;
    @Enumerated(EnumType.STRING)
    private AccountTyeEnum type;
    @Enumerated(EnumType.STRING)
    private AccountStatusEnum status;
    private String currency;
    private Long customerId;
}
