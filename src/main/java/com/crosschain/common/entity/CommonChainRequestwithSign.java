package com.crosschain.common.entity;

import lombok.Data;

@Data
public class CommonChainRequestwithSign {
    private String requestId;
    private String chainName;
    private String contract;
    private String function;
    private String args = "";
    private String message;
    private String Sigma; // 转换签名
    private String proofString; // 零知识证明
}
