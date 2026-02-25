## 1. 架构设计

```mermaid
graph TD
    A[用户界面层] --> B[ViewModel层]
    B --> C[业务逻辑层]
    C --> D[数据访问层]
    D --> E[(Room数据库)]
    C --> F[DeepSeek API服务]
    
    subgraph "Android应用层"
        A
    end
    
    subgraph "业务逻辑层"
        B
        C
    end
    
    subgraph "数据层"
        D
        E
    end
    
    subgraph "外部服务"
        F
    end
```

## 2. 技术描述

- **开发语言**：Kotlin
- **UI框架**：Jetpack Compose
- **架构模式**：MVVM + Clean Architecture
- **依赖注入**：Hilt
- **本地数据库**：Room (SQLite)
- **网络通信**：Retrofit + OkHttp
- **JSON解析**：Kotlin Serialization
- **协程**：Kotlin Coroutines
- **构建工具**：Gradle Kotlin DSL

## 3. 模块划分

### 3.1 核心模块
| 模块名称 | 职责描述 |
|----------|----------|
| presentation | UI层，包含所有Compose界面和ViewModel |
| domain | 业务逻辑层，包含用例、实体和仓库接口 |
| data | 数据层，实现仓库接口，处理本地存储和网络请求 |
| di | 依赖注入模块，提供Hilt模块配置 |

### 3.2 路由定义
| 路由 | 目的 |
|------|------|
| /home | 主页面，包含记账和报表Tab |
| /add-record | 添加记账记录页面，支持AI输入 |
| /statistics | 统计报表页面，展示收支分析 |
| /settings | 设置页面，包含API配置和数据管理 |
| /backup | 数据备份和恢复页面 |

## 4. 数据模型定义

### 4.1 数据库实体
```mermaid
erDiagram
    RECORD ||--o{ RECORD_CATEGORY : has
    RECORD {
        int id PK
        string amount
        string description
        datetime date
        string merchant
        string type
        string ai_raw_input
        datetime created_at
        datetime updated_at
    }
    RECORD_CATEGORY {
        int id PK
        int record_id FK
        string category_name
        float confidence
        string ai_reasoning
    }
    AI_API_CONFIG {
        int id PK
        string api_key
        string api_url
        string model_name
        boolean is_active
        datetime last_tested
    }
    BACKUP_METADATA {
        int id PK
        string file_name
        string file_path
        int record_count
        datetime backup_date
        string backup_type
    }
```

### 4.2 数据表定义

记账记录表 (records)
```sql
CREATE TABLE records (
    id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
    amount DECIMAL(10,2) NOT NULL,
    description TEXT,
    date DATETIME NOT NULL,
    merchant TEXT,
    type TEXT NOT NULL CHECK (type IN ('expense', 'income')),
    ai_raw_input TEXT,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_records_date ON records(date);
CREATE INDEX idx_records_type ON records(type);
```

记录分类表 (record_categories)
```sql
CREATE TABLE record_categories (
    id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
    record_id INTEGER NOT NULL,
    category_name TEXT NOT NULL,
    confidence FLOAT,
    ai_reasoning TEXT,
    FOREIGN KEY (record_id) REFERENCES records(id) ON DELETE CASCADE
);

CREATE INDEX idx_record_categories_record_id ON record_categories(record_id);
```

AI配置表 (ai_api_configs)
```sql
CREATE TABLE ai_api_configs (
    id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
    api_key TEXT NOT NULL,
    api_url TEXT DEFAULT 'https://api.deepseek.com/v1',
    model_name TEXT DEFAULT 'deepseek-chat',
    is_active BOOLEAN DEFAULT true,
    last_tested DATETIME
);
```

## 5. API接口定义

### 5.1 DeepSeek API集成

请求接口：
```
POST https://api.deepseek.com/v1/chat/completions
```

请求头：
```
Authorization: Bearer {api_key}
Content-Type: application/json
```

请求体：
```json
{
    "model": "deepseek-chat",
    "messages": [
        {
            "role": "system",
            "content": "你是一个智能记账助手，请从用户的消费描述中提取以下信息：1. 金额（数字）2. 分类（如：餐饮、交通、购物等）3. 商户名称 4. 消费时间。请以JSON格式返回：{\"amount\": 金额, \"category\": \"分类\", \"merchant\": \"商户\", \"date\": \"YYYY-MM-DD\"}"
        },
        {
            "role": "user",
            "content": "今天中午在肯德基吃了30元"
        }
    ],
    "temperature": 0.1,
    "max_tokens": 150
}
```

响应格式：
```json
{
    "choices": [
        {
            "message": {
                "content": "{\"amount\": 30, \"category\": \"餐饮\", \"merchant\": \"肯德基\", \"date\": \"2024-01-15\"}"
            }
        }
    ]
}
```

### 5.2 数据备份格式

备份JSON结构：
```json
{
    "version": "1.0",
    "backup_date": "2024-01-15T12:00:00Z",
    "record_count": 100,
    "records": [
        {
            "id": 1,
            "amount": 30.00,
            "description": "午餐",
            "date": "2024-01-15T12:00:00Z",
            "merchant": "肯德基",
            "type": "expense",
            "category": "餐饮",
            "created_at": "2024-01-15T12:00:00Z"
        }
    ]
}
```

## 6. 关键技术实现

### 6.1 语音识别集成
- 使用Android原生SpeechRecognizer API
- 支持中文语音识别
- 提供语音输入可视化反馈

### 6.2 本地数据加密
- 对敏感数据（如API密钥）使用Android Keystore加密存储
- 数据库支持SQLCipher加密（可选）

### 6.3 错误处理机制
- 网络请求超时设置：30秒
- API调用失败时提供友好的错误提示
- 本地数据操作异常捕获和处理

### 6.4 性能优化
- 使用Room的Paging 3库处理大量数据
- 图片和图标使用WebP格式
- 数据库查询优化，建立适当索引