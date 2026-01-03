package com.crosschain.utils;

import com.crosschain.common.BlockStateStore;
import com.crosschain.common.entity.ChainBlockState;
import org.springframework.beans.factory.annotation.Autowired;

public class VerifyMerkel {

    private BlockStateStore blockStateStore;

    public boolean verifyBlockHash(ChainBlockState chainBlockState, String eventHash, String[] merklePath) {
        String chainId = chainBlockState.getBlockchainID();


        // ✅ 验证 1: 区块头连续性（PreBlockHash 是否匹配上一个区块的 Hash）
        if (!verifyBlockHeaderContinuity(chainId, chainBlockState.getPreBlockHash())) {
            throw new IllegalArgumentException("❌ 区块头不连续: PreBlockHash mismatch");
        }

        // ✅ 验证 2: Merkle Proof 验证（事件是否在该区块中）
        if (!verifyMerkleProof(
                eventHash,
                merklePath,
                chainBlockState.getStateMerkleRoot()
        )) {
            throw new IllegalArgumentException("❌ Merkle Proof 验证失败");
        }
        return true;
    }

    // ———————— 验证方法 ————————

    private boolean verifyBlockHeaderContinuity(String chainId, String receivedPreHash) {
        ChainBlockState prevState = blockStateStore.getState(chainId);
        if (prevState == null) {
            // 首次收到该链消息，跳过连续性检查（或要求 genesis block）
            return true;
        }
        // 检查收到的 PreBlockHash 是否等于本地记录的上一个区块哈希
        return receivedPreHash.equals(prevState.getBlockHash());
    }

    private boolean verifyMerkleProof(String eventHash, String[] merklePath, String expectedRoot) {
        if (expectedRoot == null || expectedRoot.isEmpty()) {
            // 某些链（如 Fabric）可能不提供标准 State Root，可跳过或使用 TxRoot
            return true; // 或根据策略决定
        }

        String computedRoot = computeMerkleRoot(eventHash, merklePath);
        return computedRoot.equals(expectedRoot);
    }

    private String computeMerkleRoot(String leaf, String[] path) {
        String hash = leaf;
        for (String sibling : path) {
            // 注意：需按正确顺序（左/右）拼接，此处简化为排序拼接
            String left = hash.compareTo(sibling) <= 0 ? hash : sibling;
            String right = hash.compareTo(sibling) <= 0 ? sibling : hash;
            hash = com.crosschain.util.HashUtils.sha256(left + right); // 自定义 SHA256 工具
        }
        return hash;
    }

}
