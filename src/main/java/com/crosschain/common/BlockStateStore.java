package com.crosschain.common;

import com.crosschain.common.entity.ChainBlockState;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class BlockStateStore {

    private final Map<String, ChainBlockState> stateMap = new ConcurrentHashMap<>();

    public void updateState(String chainId, long height, String blockHash, String preBlockHash, String stateRoot) {
        stateMap.put(chainId, new ChainBlockState(chainId, height, blockHash, preBlockHash, stateRoot));
    }

    public ChainBlockState getState(String chainId) {
        return stateMap.get(chainId);
    }

    public boolean hasState(String chainId) {
        return stateMap.containsKey(chainId);
    }
}
