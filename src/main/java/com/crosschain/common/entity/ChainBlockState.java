package com.crosschain.common.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
public class ChainBlockState {
    private String blockchainID;
    private long blockHeight;
    private String blockHash;        // 当前区块哈希
    private String preBlockHash;     // 前一区块哈希
    private String stateMerkleRoot;  // 状态根（用于 Merkle 验证）
}
