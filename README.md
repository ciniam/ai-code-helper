# 🤖 AI 编程助手 - LangChain4j 实战项目

> 基于 Spring Boot + LangChain4j 构建的 AI 智能编程学习与求职辅导应用

[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.3-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![Vue.js](https://img.shields.io/badge/Vue.js-3.3.4-4FC08D.svg)](https://vuejs.org/)
[![LangChain4j](https://img.shields.io/badge/LangChain4j-1.1.0-blue.svg)](https://github.com/langchain4j/langchain4j)
[![Java](https://img.shields.io/badge/Java-21-orange.svg)](https://www.oracle.com/java/)



## ✨ 项目介绍

### 功能定位
- **编程学习导师**: 提供清晰的学习路线规划和个性化建议
- **求职面试助手**: 涵盖简历优化、面试技巧、高频题目解析
- **代码答疑专家**: 实时解答编程技术问题，提供代码示例

### 技术亮点
- 基于 **LangChain4j** 的 AiServices 高阶 API 构建 AI 对话服务
- 集成**阿里云百炼（通义千问 Qwen-Max）** 与**智谱 BigModel** 双模型
- 实现 **RAG 检索增强生成**，结合本地知识库提供精准回答
- 支持 **Function Calling** 工具调用，AI 按需自动调用外部工具
- 接入 **MCP 模型上下文协议**，实现联网搜索等扩展能力
- 实现 **SSE 流式响应**，提供实时打字机式交互体验
- 集成**输入安全护轨（Guardrail）**、**滑动窗口会话记忆**、**全链路日志可观测性**等工程化实践



## 技术架构

```
┌─────────────────┐    ┌─────────────────┐
│   Vue.js 前端    │────│  Spring Boot   │
│   - 聊天界面     │    │    后端服务      │
│   - 实时流式     │    │   - RESTful API │
│   - Markdown    │    │   - SSE 推送     │
└─────────────────┘    └─────────────────┘
                              │
                    ┌─────────────────┐
                    │   LangChain4j   │
                    │   - AI 服务层   │
                    │   - 工具集成    │
                    │   - 安全防护    │
                    └─────────────────┘
                              │
        ┌─────────────────────┼─────────────────────┐
        │                     │                     │
┌───────────────┐    ┌───────────────┐    ┌───────────────┐
│  阿里云百炼    │    │   智谱 AI     │    │  本地知识库    │
│  (Qwen-Max)   │    │  (MCP Server) │    │  (RAG 文档)   │
└───────────────┘    └───────────────┘    └───────────────┘
```



## 🚀 快速开始

### 环境要求

- **Java**: JDK 21+
- **Node.js**: 16.0+
- **Maven**: 3.6+
- **阿里云百炼 API Key**: 需在 [百炼控制台](https://bailian.console.aliyun.com/) 申请
- **智谱 BigModel API Key**: 需在 [智谱开放平台](https://open.bigmodel.cn/) 申请

### 启动步骤

#### 1. 后端启动
```bash
# 克隆项目
git clone <repository-url>
cd ai-code-helper

# 配置 API Key
# 将 application-example.yml 复制为 src/main/resources/application.yml
cp application-example.yml src/main/resources/application.yml
# 编辑 application.yml，填入你的阿里云百炼和智谱 API Key

# 启动后端服务
mvn spring-boot:run
```

#### 2. 前端启动
```bash
# 进入前端目录
cd ai-code-helper-frontend

# 安装依赖
npm install

# 启动开发服务器
npm run dev
```

#### 3. 访问应用
- 前端地址: `http://localhost:3000`
- 后端 API: `http://localhost:8081/api`



## 核心模块

| 模块 | 说明 |
|------|------|
| `AiCodeHelperService` | AI 对话核心接口，定义多场景对话能力 |
| `AiCodeHelperServiceFactory` | 手动构建 AiServices，集成 RAG、Tools、MCP、Memory |
| `QwenChatModelConfig` | 阿里云百炼模型配置 |
| `RagConfig` | RAG 检索增强配置：文档加载 → 分割 → 嵌入 → 检索 |
| `McpConfig` | 智谱 MCP 客户端配置，实现联网搜索 |
| `InterviewQuestionTool` | 基于 Jsoup 的面试题爬取工具 |
| `SafeInputGuardrail` | 输入安全护轨，过滤敏感词 |
| `ChatModelListener` | 请求/响应/异常全链路日志监控 |
| `CorsConfig` | 全局跨域配置 |



## 致谢

- [LangChain4j](https://github.com/langchain4j/langchain4j) - 强大的 Java AI 应用开发框架
- [阿里云通义千问](https://dashscope.aliyun.com/) - 优秀的大语言模型
- [智谱 AI](https://open.bigmodel.cn/) - MCP 联网搜索服务
- [Spring Boot](https://spring.io/projects/spring-boot) - 简化的 Java 开发框架
- [Vue.js](https://vuejs.org/) - 渐进式 JavaScript 框架
