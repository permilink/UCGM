package com.crosschain.identify;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;

@Component
public class AccessControl {

    private final AllowList allowList;
    private final DenyList denyList;
    private final AccessControlConfig config;

    @Autowired
    public AccessControl(AllowList allowList, DenyList denyList, AccessControlConfig config) {
        this.allowList = allowList;
        this.denyList = denyList;
        this.config = config;
    }

    public boolean isAllowed(String id) {
        if (denyList.isInBlacklist(id)) {
            return false;
        }
        if (!allowList.isInWhitelist(id)) {
            return false;
        }
        return true;
    }

    public boolean isACLAllowed(String subject, String blockchain, String contract, String asset, String operation) {
        for (AccessRule rule : config.getRules()) {
            if (rule.matches(subject, blockchain, contract, asset, operation)) {
                return true;
            }
        }
        return false;
    }

    @PostConstruct
    public void printLoadedData() {
        System.out.println("✅ AccessControl 已初始化");
        allowList.printLists();
        denyList.printLists();
        // 打印 ACL 规则（如果你在 AccessControlConfig 中加了 print 方法）
    }
}
