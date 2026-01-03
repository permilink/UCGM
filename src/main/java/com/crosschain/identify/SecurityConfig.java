package com.crosschain.identify;

import lombok.var;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;

@Configuration
public class SecurityConfig {

    // 将 classpath 资源复制到临时文件（因为你的 DenyList/AllowList 需要文件路径）
    private String copyResourceToTempFile(Resource resource, String prefix) throws IOException {
        Path tempFile = Files.createTempFile(prefix, ".txt");
        try (InputStream istrue = resource.getInputStream()) {
            Files.copy(istrue, tempFile, java.nio.file.StandardCopyOption.REPLACE_EXISTING);
        }
        return tempFile.toAbsolutePath().toString();
    }

    @Bean
    public AllowList allowList(org.springframework.core.io.ResourceLoader resourceLoader) throws IOException {
        Resource resource = resourceLoader.getResource("classpath:allowlist.txt");
        String path = copyResourceToTempFile(resource, "allowlist");
        return new AllowList(path);
    }

    @Bean
    public DenyList denyList(org.springframework.core.io.ResourceLoader resourceLoader) throws IOException {
        Resource resource = resourceLoader.getResource("classpath:denylist.txt");
        String path = copyResourceToTempFile(resource, "denylist");
        return new DenyList(path);
    }

    @Bean
    public AccessControlConfig accessControlConfig() {
        return new AccessControlConfig("accesscontrol.yml");
    }
}
