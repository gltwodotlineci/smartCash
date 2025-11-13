package com.example.smartcashout.wallet.dto;

import java.util.*;
import jakarta.validation.constraints.*;

public class WalletCreation {
    private WalletDTO wDTO;
    private BalanceDTO bDTO;

    public WalletDTO getWalletDTO() {
        return wDTO;
    }

    public BalanceDTO getBalanceDTO() {
        return bDTO;
    }

    public void setWalletDTO(WalletDTO wDTO) {
        this.wDTO = wDTO;
    }

    public void setBalanceDTO(BalanceDTO bDTO) {
        this.bDTO = bDTO;
    }
}
