# marketing-data-platform



## 目录

- [项目介绍](#项目介绍)
- [moudle的依赖关系](#moudle的依赖关系)
- [moudle的边界](#moudle的边界)
- [代码目录结构](#代码目录结构)

## moudle的依赖关系
![Alt text](projectdesc/dependency-relationships.jpg)
## moudle的边界
- marketing-data-nexus 规则管理系统服务
- marketing-domain     领域服务层
- marketing-cs-infrastructure 基础服务设施层
- marketing-data-common 通用工具层

## 代码目录结构
````
├─marketing-cs-infrastructure
│  ├─src                     
│  │  ├─main                 
│  │  │  ├─java              
│  │  │  │  └─com
│  │  │  │      └─br
│  │  │  │          └─marketing
│  │  │  │              └─cs
│  │  │  │                  ├─annotation
│  │  │  │                  ├─client
│  │  │  │                  ├─config
│  │  │  │                  ├─constant
│  │  │  │                  ├─context
│  │  │  │                  ├─db
│  │  │  │                  │  ├─mapper
│  │  │  │                  │  ├─po
│  │  │  │                  │  └─repository
│  │  │  │                  ├─enums
│  │  │  │                  ├─interceptor
│  │  │  │                  │  └─mybatis
│  │  │  │                  │      └─Impl
│  │  │  │                  └─service
│  │  │  │                      ├─grpc
│  │  │  │                      │  └─client
│  │  │  │                      │      ├─encode
│  │  │  │                      │      └─usercenter
│  │  │  │                      │          └─entity
│  │  │  │                      ├─mq
│  │  │  │                      ├─redis
│  │  │  │                      │  └─client
│  │  │  │                      └─speedconfig
│  │  │  └─resources
│  │  │      ├─dev
│  │  │      ├─mapper
│  │  │      ├─pre
│  │  │      ├─prod
│  │  │      ├─sim
│  │  │      └─test
│  │  └─test
│  │      └─java
│  └─target
│      ├─classes
│      │  ├─com
│      │  │  └─br
│      │  │      └─marketing
│      │  │          └─cs
│      │  │              ├─annotation
│      │  │              ├─constant
│      │  │              ├─context
│      │  │              ├─db
│      │  │              │  ├─mapper
│      │  │              │  ├─po
│      │  │              │  └─repository
│      │  │              ├─enums
│      │  │              ├─interceptor
│      │  │              │  └─mybatis
│      │  │              │      └─Impl
│      │  │              └─service
│      │  │                  ├─grpc
│      │  │                  │  └─client
│      │  │                  │      ├─encode
│      │  │                  │      └─usercenter
│      │  │                  │          └─entity
│      │  │                  ├─mq
│      │  │                  ├─redis
│      │  │                  │  └─client
│      │  │                  └─speedconfig
│      │  └─mapper
│      └─generated-sources
│          └─annotations
├─marketing-data-nexus
│  ├─speed
│  │  └─download
│  ├─src
│  │  ├─main
│  │  │  ├─java
│  │  │  │  └─com
│  │  │  │      └─br
│  │  │  │          └─marketing
│  │  │  │              └─datanexus
│  │  │  │                  ├─aviatorfunction
│  │  │  │                  ├─controller
│  │  │  │                  ├─rule
│  │  │  │                  │  ├─flow
│  │  │  │                  │  │  └─businessuser
│  │  │  │                  │  ├─none
│  │  │  │                  │  └─result
│  │  │  │                  └─trigger
│  │  │  └─resources
│  │  │      ├─dev
│  │  │      ├─pre
│  │  │      ├─prod
│  │  │      ├─sim
│  │  │      └─test
│  │  └─test
│  │      └─java
│  │          └─com
│  │              └─br
│  │                  └─marketing
│  │                      └─datanexus
│  └─target
│      ├─classes
│      │  └─com
│      │      └─br
│      │          └─marketing
│      │              └─datanexus
│      │                  ├─aviatorfunction
│      │                  ├─controller
│      │                  ├─rule
│      │                  │  ├─flow
│      │                  │  │  └─businessuser
│      │                  │  ├─none
│      │                  │  └─result
│      │                  └─trigger
│      ├─generated-sources
│      │  └─annotations
│      ├─generated-test-sources
│      │  └─test-annotations
│      └─test-classes
│          └─com
│              └─br
│                  └─marketing
│                      └─datanexus
├─marketing-domain
│  ├─src
│  │  └─main
│  │      └─java
│  │          └─com
│  │              └─br
│  │                  └─marketing
│  │                      └─domain
│  │                          ├─marketingsyncuser
│  │                          │  ├─model
│  │                          │  │  ├─aggregate
│  │                          │  │  ├─dto
│  │                          │  │  ├─entity
│  │                          │  │  └─valobj
│  │                          │  ├─repository
│  │                          │  └─service
│  │                          ├─marketingtransferuser
│  │                          │  ├─model
│  │                          │  │  ├─entity
│  │                          │  │  └─valobj
│  │                          │  └─repository
│  │                          ├─rulescene
│  │                          │  ├─model
│  │                          │  │  ├─entity
│  │                          │  │  └─valueobj
│  │                          │  └─service
│  │                          │      └─factory
│  │                          ├─service
│  │                          │  └─event
│  │                          └─validdate
│  │                              ├─model
│  │                              │  └─entity
│  │                              ├─repository
│  │                              └─service
│  └─target
│      ├─classes
│      │  └─com
│      │      └─br
│      │          └─marketing
│      │              └─domain
│      │                  ├─marketingsyncuser
│      │                  │  ├─model
│      │                  │  │  ├─aggregate
│      │                  │  │  ├─dto
│      │                  │  │  └─entity
│      │                  │  └─repository
│      │                  ├─marketingtransferuser
│      │                  │  ├─model
│      │                  │  │  └─entity
│      │                  │  └─repository
│      │                  ├─rulescene
│      │                  │  ├─model
│      │                  │  │  ├─entity
│      │                  │  │  └─valueobj
│      │                  │  └─service
│      │                  │      └─factory
│      │                  └─validdate
│      │                      ├─model
│      │                      │  └─entity
│      │                      └─repository
│      └─generated-sources
│          └─annotations
├─marketing-utils-infrastructure
│  ├─src
│  │  ├─main
│  │  │  ├─java
│  │  │  │  └─com
│  │  │  │      └─br
│  │  │  │          └─marketing
│  │  │  │              └─utils
│  │  │  └─resources
│  │  └─test
│  │      └─java
│  └─target
│      └─classes
├─mybatis-plus-generator
│  ├─src
│  │  ├─main
│  │  │  ├─java
│  │  │  │  └─com
│  │  │  │      └─br
│  │  │  │          └─marketing
│  │  │  └─resources
│  │  └─test
│  │      └─java
│  └─target
│      ├─classes
│      │  └─com
│      │      └─br
│      │          └─marketing
│      └─generated-sources
│          └─annotations
└─speed
    └─download
````

