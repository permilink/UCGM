package com.crosschain.identify;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

public class AllowList {
    private final Set<String> allowlist;


    /**
     * 构造函数：从文件加载白名单
     *
     * @param allowlistPath 白名单文件路径
     * @throws IOException 文件读取失败时抛出
     */
    public AllowList(String allowlistPath) throws IOException {
        this.allowlist = loadIdSet(allowlistPath);
    }

    /**
     * 从文件加载 ID 集合（忽略空行和注释）
     */
    private Set<String> loadIdSet(String filePath) throws IOException {
        Path path = Paths.get(filePath);
        if (!Files.exists(path)) {
            System.err.println("⚠️ 警告：文件不存在，将视为空名单: " + filePath);
            return new HashSet<>();
        }

        return Files.lines(path)
                .map(String::trim)
                .filter(line -> !line.isEmpty() && !line.startsWith("#")) // 忽略空行和 # 注释
                .collect(Collectors.toSet());
    }

    /**
     * 判断 ID 是否在白名单中
     */
    public boolean isInWhitelist(String id) {
        return allowlist.contains(id);
    }


    // 可选：打印当前加载的名单（用于调试）
    public void printLists() {
        System.out.println("✅ 白名单: " + allowlist);
    }
}
