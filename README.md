# Finer 进销存系统

[![AUR](https://img.shields.io/badge/license-Apache%20License%202.0-blue.svg)]()
[![](https://img.shields.io/badge/Author-FINER团队-orange.svg)]()
[![](https://img.shields.io/badge/version-2.0.10-brightgreen.svg)]()

## 介绍
Finer 进销存系统是一款面向中小企业的管理软件，基于二十多年的中小企业管理经验，由ERP领域的资深专家分析设计；
以jeecgboot(Vue2)为基础平台开发，前后端分离架构，采用SpringBoot2.x、Ant Design&Vue、Mybatis-plus、Shiro、JWT等主流技术；
具有方便快捷的定制和二次开发能力，在jeecgboot支撑下，利用其强大的代码生成器，无需写任何代码就可以快速实现大多功能，
也可手工加入复杂的业务逻辑，快速满足中小企业灵活多样的个性化需求！

### 社区版与商业版功能对比
- **社区版**：实现进销存业务的结果管理，直接出入库并自动生成应收应付，进行收付款并自动核销应收应付。社区版不包括采购管理、销售管理、扫码出入库、安卓App。
- **商业版**：实现进销存业务的全过程管理，包括申请、询价、报价、比价、订单、出入库、生产出入库、应收应付、收付款、发票登记等业务全过程，自动跟踪单据的处理情况，实时反映库存、客户欠款和欠供应商款等情况，集成钉钉等第三方审批系统；前端全面采用响应式布局，在PC浏览器、手机浏览器和安卓App中具有同样的风格；支持扫码出入库和库存盘点，在PC浏览器中可接扫描枪扫码，在安卓App中可使用相机扫码。

## 交流与支持
- 微信：cfm999-qq-com
- 邮件：cfm999@qq.com

## 商业版演示
访问地址：http://117.72.79.154  
- 用户名：psi  
- 密码：123456  
- 浏览器：Chrome、Edge、Firefox、360浏览器（不建议使用IE）  

### 说明
- App：在网页版登录页面右下角扫码下载。
- 演示用户未开放部分在线开发和系统管理功能，如需全功能或独立环境，请联系团队。
- 为保证演示正常，请勿删除已有或他人数据，或修改演示用户密码等影响演示的数据。

## 功能模块
Finer 进销存系统功能模块如下：

### App（商业版，仅支持安卓）
- 扫码出入库
- 移动审批

### 销售管理（商业版）
- 销售报价
- 销售订单
- 销售统计
  - 销售订单执行情况
  - 销售订单毛利润
  - 销售订单毛利润明细
  - 销售订单汇总（按部门、业务员、客户、物料）

### 采购管理（商业版）
- 采购申请
- 采购询价
- 采购报价
- 采购比价
- 采购订单
- 采购统计
  - 采购订单执行情况
  - 采购订单汇总（按部门、业务员、供应商、物料）

### 库存管理（商业版支持扫码出入库和盘点）
- 生产出入库（可按BOM领料、组装、拆卸）
- 入库管理（采购入库、退货出库、盘盈入库、涨吨入库、其他入库）
- 扫序列码入库
- 出库管理（销售出库、退货入库、盘亏出库、其他出库）
- 扫序列码出库
- 其他管理（库存调拨、成本调整、库存盘点）
- 扫序列码其他（库存调拨SN、成本调整SN、库存盘点SN）
- 即时库存（物料库存、批次库存、出库库存、详细库存、个体库存）
- 出入库统计（月汇总、日汇总、明细、个体出入库明细）

### 应收与收款
- 应收管理（销售应收、其他应收、应收核销）
- 预收管理（销售预收、其他预收）
- 收款管理（销售收款、退货退款、其他收款）
- 应收统计（对账、明细、月汇总、即时余额）

### 应付与付款
- 应付管理（采购应付、其他应付、应付核销）
- 预付管理（采购预付、其他预付）
- 付款管理（采购付款、退货退款、其他付款）
- 应付统计（对账、明细、月汇总）

### 发票登记
- 销售发票（含红冲、退货）
- 采购发票（含红冲、退货）

### 基础资料
- 客户、供应商
- 仓库、物料分类、物料、计量单位
- BOM（商业版）
- 银行账户、币种
- 审批定义

### 业务配置
- 单据选项（设置为需审核、审批、不核批）
- 审批定义
- 起用月度

### 业务监控
- 审批信息
- 月度结账

### 系统监控（JeecgBoot功能）
- 在线用户
- 定时任务
- 系统日志
- 数据日志（记录快照，可对比变更）
- 性能扫描监控（Redis、Tomcat、JVM、服务器信息、请求追踪、磁盘监控）
- SQL监控
- 在线接口文档（Swagger）

### 系统管理（JeecgBoot功能）
- 系统通告
- 数据字典
- 分类字典
- 菜单管理（权限设置：按钮权限、数据权限）
- 用户管理
- 角色管理
- 部门管理
- 职务管理
- 通讯录

### 消息中心（JeecgBoot功能）
- 消息管理
- 模板管理
- 我的消息

### 在线开发（JeecgBoot功能）
- 在线表单
- 在线报表
- 积木报表设计（打印设计器、数据报表设计、图形报表设计）
- 系统编码生成规则
- 系统编码校验规则
- 多数据源管理
- DEMO

## 系统效果
- 登录界面
- 首页
- 采购订单
- 采购订单编制与自定义列
- 采购订单源单
- 销售订单执行情况
- 销售订单毛利润
- 销售业务员业绩
- 单据审批（手机钉钉）
- 单据打印

## 技术架构
### 开发环境
- **语言**：Java 8+（小于17）
- **IDE**：IDEA（需安装Lombok插件）、Vscode、WebStorm
- **依赖管理**：Maven
- **缓存**：Redis
- **数据库脚本**：MySQL5.7（其他数据库需自行转换）

### 后端
- **基础框架**：Spring Boot 2.6.6
- **微服务框架**：Spring Cloud Alibaba 2021.0.1.0
- **持久层框架**：MybatisPlus 3.5.1
- **报表工具**：JimuReport 1.6.4
- **安全框架**：Apache Shiro 1.8.0，Jwt 3.11.0
- **微服务技术栈**：Spring Cloud Alibaba、Nacos、Gateway、Sentinel、Skywalking
- **数据库连接池**：Druid 1.1.22
- **日志打印**：logback
- **其他依赖**：autopoi、fastjson、poi、Swagger-ui、quartz、lombok等

### 前端
- **基础框架**：Ant Design Of Vue
- **JavaScript框架**：Vue2
- **Node版本**：12.13
- **构建工具**：@vue/cli 3.2.1
- **组件库**：vue-cropper、@antv/g2、Viser-vue、Axios、webpack、eslint等
- **打印支持**：vue-print-nb-jeecg

## 开发环境搭建
### 前端环境
#### 安装 Node.js
请确保已安装 Node.js 12.13：
```bash
# 验证安装
npm -v
node -v
```

#### 安装 yarn
```bash
npm i -g yarn
yarn -v
```

#### 配置镜像源
```bash
npm config set registry https://registry.npmmirror.com --global
npm config set disturl https://npm.taobao.org/dist --global

yarn config set registry https://registry.npmmirror.com --global
yarn config set disturl https://npm.taobao.org/dist --global
```

### 后端环境
- IDEA IU 2019.2.3
- JDK 8u191
- Maven 3.5.4
- Redis 3.0.501
- MySQL 5.7.26

## 项目下载与运行
### 获取项目
```bash
git clone https://gitee.com/FINERME/psi.git
cd psi/ant-design-vue-jeecg
```

### 安装依赖
```bash
yarn install
```

### 开发模式启动
```bash
yarn run serve
```

### 编译项目
```bash
yarn run build
```

### Lint 修复
```bash
yarn run lint
```

## 其他说明
- JeecgBoot 技术官网：http://www.jeecg.com
- JeecgBoot 开发文档：http://doc.jeecg.com

## 捐赠
如果您觉得本项目对您有帮助，请点个 Star 支持我们，也可以请作者喝杯咖啡 ^_^