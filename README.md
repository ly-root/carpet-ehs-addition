# Carpet EHS Addition

Carpet EHS Addition 是一个基于 [Fabric](https://fabricmc.net/) 的 Minecraft 服务器端 Mod，用来为 [Carpet](https://github.com/gnembon/fabric-carpet) 提供额外的规则和优化。

> 支持 Minecraft 版本：1.21.1  
> 依赖：Fabric Loader、Fabric API、Fabric Carpet

---

## 重要说明

- 本模组为**个人自用**项目。
- **不承诺长期维护或功能更新**，也不保证与未来 Minecraft / Fabric / Carpet 版本的兼容性。
- 功能仅经过**初步测试**，在实际服务器环境中可能会产生**意想不到的副作用或不稳定行为**。

---

## 功能简介

当前提供的规则：

- `highPearlOptimization`
  - **类型**：`boolean`
  - **默认值**：`false`
  - **类别**：`feature`
  - **简介**：在超过高度限制时优化末影珍珠行为，减少卡顿或异常情况。

---

## 安装

1. 确认环境：
   - 已安装 [Fabric Loader](https://fabricmc.net/use/)（对应 1.21.1）
   - 已安装 [Fabric API](https://modrinth.com/mod/fabric-api)
   - 已安装 [Fabric Carpet](https://github.com/gnembon/fabric-carpet)

2. 下载本 Mod 的 jar：
   - 从 GitHub Release 或 Actions 构建产物中获取 `carpet-ehs-addition-x.y.z.jar`

3. 将 jar 放入 `mods/` 目录并启动游戏/服务器。

---

## 使用

### 查看与修改规则

进入游戏后（需要 OP 或相应权限）：

- 查看所有 Carpet 规则：
  ```mcfunction
  /carpet
  ```
- 查看某条规则详情：
  ```mcfunction
  /carpet highPearlOptimization
  ```
- 启用高空末影珍珠优化：
  ```mcfunction
  /carpet highPearlOptimization true
  ```

---

## 许可证

本项目采用 MIT 许可证，详见 [LICENSE](LICENSE) 文件。

Copyright (c) 2026 ly
