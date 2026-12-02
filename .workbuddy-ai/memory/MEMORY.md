# 项目约定（长期）

## 代码改动权限：只读 + 人工通道（2026-10-30 用户明确要求）

- 本工程（C:/Users/slee1/Desktop/shixi，FRC 10711 2026 Swerve Template）源码**默认只读**：
  允许阅读、分析、解释、给出 patch 建议；**禁止**直接 Edit/Write 任何 src 下代码，
  也不得用脚本（sed/格式化/重构工具）批量改。
- 如需真正改动，必须走人工通道：
  打开「2026 WPILib VS Code」→ 左上角 File → Open Folder →
  选择工程根目录 → 在该窗口中完成修改。
- 结论：改动前先征得用户同意，且通过 VS Code 窗口进行；未经确认的 diff 不落盘。
