package com.crosschain.identify;


import lombok.Data;
import lombok.Getter;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Data
public class AccessRule {
    // Getters
    private String subject;
    private String blockchain; // 可为 "*"
    private String contract;
    private String asset;
    private List<String> operations;

    public Set<String> getOperationsSet() {
        return operations == null ? Set.of() : operations.stream().collect(Collectors.toSet());
    }

    /**
     * 判断是否匹配请求
     */
    public boolean matches(String subject, String blockchain, String contract, String asset, String operation) {
        return this.subject.equals(subject) &&
                (this.blockchain.equals("*") || this.blockchain.equals(blockchain)) &&
                this.contract.equals(contract) &&
                this.asset.equals(asset) &&
                getOperationsSet().contains(operation);
    }
}
