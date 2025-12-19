package com.sumit.accounts.dto;

import lombok.Data;
import lombok.Getter;

@Data
public class AccountsDto {

    private Long accountNumber;
    private String branchAddress;
    private String accountType;
}
