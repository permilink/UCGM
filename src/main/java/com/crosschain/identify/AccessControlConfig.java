package com.crosschain.identify;

import org.yaml.snakeyaml.Yaml;
import org.yaml.snakeyaml.constructor.Constructor;

import java.io.InputStream;
import java.util.List;

public class AccessControlConfig {

    private List<AccessRule> rules;

    public AccessControlConfig(String configPath) {
        loadConfig(configPath);
    }

    private void loadConfig(String configPath) {
        try (InputStream input = getClass().getClassLoader().getResourceAsStream(configPath)) {
            if (input == null) {
                throw new RuntimeException("❌ 无法找到配置文件: " + configPath);
            }
            Yaml yaml = new Yaml(new Constructor(AccessControlConfigWrapper.class));
            AccessControlConfigWrapper wrapper = yaml.load(input);
            this.rules = wrapper.getRules();
            System.out.println("✅ 成功加载 " + rules.size() + " 条访问控制规则");
        } catch (Exception e) {
            throw new RuntimeException("❌ 加载访问控制配置失败: " + e.getMessage(), e);
        }
    }

    public List<AccessRule> getRules() {
        return rules;
    }

    // 辅助类：用于 YAML 映射
    public static class AccessControlConfigWrapper {
        private List<AccessRule> rules;

        public List<AccessRule> getRules() {
            return rules;
        }

        public void setRules(List<AccessRule> rules) {
            this.rules = rules;
        }
    }
}
