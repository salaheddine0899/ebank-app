package ma.xelops.accountservice.domain;

import jakarta.persistence.*;
import lombok.*;
import ma.xelops.accountservice.enums.TransactionTypeEnum;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AccountTransaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDateTime createdAt;
    private Double amount;
    @Enumerated(EnumType.STRING)
    private TransactionTypeEnum type;
    @ManyToOne
    private Account account;
}
