package com.crosschain.datasource;

import com.crosschain.common.entity.ChainBlockState;
import org.springframework.jdbc.core.JdbcTemplate;

import javax.annotation.Resource;

public class ClientBlockHight {

    @Resource
    private JdbcTemplate sql;

    //read blockhight from mysql database by chainID
    public ChainBlockState getBlockInfo(String chainID) {
        //TODO: implement database read operation
        String readsql = "SELECT block_height FROM Chain_Info WHERE chain_id = ?";
        ChainBlockState chainBlockState = sql.queryForObject(readsql, Mappers.chainBlockStateRowMapper, chainID);
        return chainBlockState;
    }

    //set blockhight to mysql database by chainID
    public void setBlockHight(String chainID, ChainBlockState chainBlockState) {
        //TODO: implement database read operation
        String updatesql = "UPDATE Chain_Info SET block_height = ?,block_hash = ?, preBlock_hash = ?, state_merkleRoot = ?  WHERE chain_id = ?";
        int update = sql.update(updatesql, chainBlockState.getBlockHeight(), chainBlockState.getBlockHash(), chainBlockState.getPreBlockHash(), chainBlockState.getStateMerkleRoot(), chainID);
        System.out.println("Updated rows: " + update);
    }
}
