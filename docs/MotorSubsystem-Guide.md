# MotorSubsystem & MotorIO 使用指南

## 1. 架构概览

本系统采用 **硬件抽象层 (HAL)** 模式（源自 Mechanical Advantage / Team 6328），将电机子系统的逻辑与硬件实现解耦，使代码可以在真实硬件、仿真、日志回放三种模式下无缝切换。

```
┌─────────────────────────────────────────────────────────────┐
│                  你的子系统（如 Shooter）                      │
│              extends MotorSubsystem                         │
│              - 单例模式                                       │
│              - 根据运行模式选择 IO 实现                         │
└──────────────────────┬──────────────────────────────────────┘
                       │ 持有 (has-a)
                       ▼
┌─────────────────────────────────────────────────────────────┐
│                     MotorIO 接口                             │
│  - 定义统一的电机控制方法（电压/速度/位置）                      │
│  - 定义 MotorIOInputs 数据类（@AutoLog 自动记录）              │
└───────┬────────────────────────────────┬────────────────────┘
        │ 实现                            │ 实现
        ▼                                ▼
┌───────────────────┐           ┌───────────────────┐
│ MotorIOPhoenix6   │           │   MotorIOSim      │
│ (CTRE TalonFX)    │           │ (DCMotorSim 仿真) │
└───────────────────┘           └───────────────────┘
        │
        │ 还有第三种：
        ▼
┌───────────────────┐
│ new MotorIO() {}  │
│ (REPLAY 空实现)    │
└───────────────────┘
```

**核心设计原则：**
- 子系统永远不直接操作硬件，而是通过 `MotorIO` 接口
- 三种运行模式：`REAL`（真机）、`SIM`（仿真）、`REPLAY`（日志回放）
- `MotorSubsystem` 基类统一处理周期更新、日志记录、断连报警

---

## 2. 关键类说明

### 2.1 `MotorIO` 接口 (`frc.robot.lib.io.MotorIO`)

定义了电机硬件的统一抽象。所有方法都是 `default`（空实现），子类按需覆写。

#### 控制模式枚举

```java
public enum ControlMode {
    DISABLED,   // 禁用
    VOLTAGE,    // 电压控制
    VELOCITY,   // 速度闭环
    POSITION    // 位置闭环
}
```

#### 数据记录类 `MotorIOInputs`

带 `@AutoLog` 注解，AdvantageKit 会自动生成 `MotorIOInputsAutoLogged` 类用于日志记录：

| 字段 | 类型 | 说明 |
|------|------|------|
| `connected` | boolean | 电机是否在线 |
| `positionRad` | double | 当前位置（弧度） |
| `velocityRadPerSec` | double | 当前速度（弧度/秒） |
| `appliedVolts` | double | 施加电压 |
| `supplyCurrentAmps` | double | 供电电流 (A) |
| `statorCurrentAmps` | double | 定子电流 (A) |
| `tempCelsius` | double | 电机温度 (°C) |
| `controlMode` | ControlMode | 当前控制模式 |
| `voltageSetpoint` | double | 电压设定值 |
| `velocitySetpointRadPerSec` | double | 速度设定值 |
| `positionSetpointRad` | double | 位置设定值 |

#### 接口方法一览

**弧度制方法（内部/底层）：**

| 方法 | 说明 |
|------|------|
| `updateInputs(MotorIOInputs)` | 刷新输入数据，每个周期调用 |
| `setVoltage(double volts)` | 设置电压 |
| `setVelocity(double radPerSec)` | 速度闭环（弧度/秒） |
| `setPosition(double rad)` | 位置闭环（弧度） |
| `setEncoderPosition(double rad)` | 设置编码器位置（弧度） |

**圈数制方法（外部/便捷）：**

| 方法 | 说明 |
|------|------|
| `getPositionRot()` | 获取位置（圈数） |
| `getVelocityRotPerSec()` | 获取速度（圈数/秒） |
| `setVelocityRotPerSec(double)` | 速度闭环（圈数/秒） |
| `setPositionRot(double)` | 位置闭环（圈数） |
| `setEncoderPositionRot(double)` | 设置编码器位置（圈数） |

**其他方法：**

| 方法 | 说明 |
|------|------|
| `setNeutralMode(boolean brake)` | 设置空档模式（刹车/滑行） |
| `stop()` | 停止输出 |
| `setMotionMagicConstraints(...)` | 设置动态 Motion Magic 约束 |
| `setMotorTorqueCurrentLimit(double amps)` | 设置扭矩电流限制 |

---

### 2.2 `MotorSubsystem` 基类 (`frc.robot.lib.bases.MotorSubsystem`)

继承自 WPILib 的 `SubsystemBase`，提供：

- **自动周期更新**：每 20ms 调用 `io.updateInputs(inputs)` 并通过 AdvantageKit 记录
- **断连报警**：电机离线时自动在 Dashboard 显示错误
- **便捷方法**：所有方法使用**圈数 (rotations)** 作为单位

#### 构造器

```java
// 基本构造
MotorSubsystem(MotorIO io, String logKey, String disconnectedAlertText)

// 可选初始化归零
MotorSubsystem(MotorIO io, String logKey, String disconnectedAlertText, boolean zeroOnInit)
```

| 参数 | 说明 |
|------|------|
| `io` | MotorIO 实现（根据运行模式选择） |
| `logKey` | AdvantageKit 日志键名（如 `"Shooter"`） |
| `disconnectedAlertText` | 断连时显示的报警文本 |
| `zeroOnInit` | 是否在初始化时将编码器归零 |

#### 便捷方法

```java
double getPositionRot()              // 获取当前位置（圈数）
double getVelocityRotPerSec()        // 获取当前速度（圈数/秒）
double getStatorCurrentAmps()        // 获取定子电流

void setV(double volts)              // 电压控制
void setVelocityRotPerSec(double)    // 速度闭环（圈数/秒）
void setPositionRot(double)          // 位置闭环（圈数）
void setMotionMagicConstraints(...)  // 动态 Motion Magic 约束
void setEncoderPositionRot(double)   // 设置编码器位置
void stop()                          // 停止输出
void zeroPosition()                  // 编码器归零
```

---

### 2.3 `MotorIOPhoenix6` — CTRE TalonFX 实现 (`frc.robot.lib.io.MotorIOPhoenix6`)

用于真实硬件，通过 Phoenix 6 库驱动 TalonFX 电机控制器。

#### 配置类 `MotorIOPhoenix6Config`

使用 **Builder 模式**，链式调用配置所有参数：

```java
new MotorIOPhoenix6Config(canId, canBus)
    .withRotorToMechanismRatio(5.0)         // 齿轮比（转子:机构）
    .withInverted(false)                    // 是否反转
    .withNeutralMode(NeutralMode.BRAKE)     // 空档模式: COAST / BRAKE
    .withCurrentLimits(40.0, 80.0)          // (供电电流限制, 定子电流限制)
    .withSlot0(kP, kI, kD, kS, kV, kA, kG) // PID + 前馈增益
    .withClosedLoopOutput(ClosedLoopOutput.VOLTAGE)  // 闭环输出类型
    .withGravityMode(GravityMode.NONE)      // 重力补偿类型
    .withMotionMagic(cruiseVel, accel, jerk)       // 静态 Motion Magic
    .withDynamicMotionMagic(cruiseVel, accel, jerk) // 动态 Motion Magic（需 CAN FD）
    .withFollower(followerId, oppose)       // 添加跟随电机
    .withPeakTorqueLimit(forward, reverse); // 峰值扭矩限制
```

#### 枚举类型

| 枚举 | 值 | 说明 |
|------|------|------|
| `NeutralMode` | `COAST`, `BRAKE` | 空档模式 |
| `ClosedLoopOutput` | `VOLTAGE`, `TORQUE_CURRENT_FOC` | 闭环输出方式 |
| `GravityMode` | `NONE`, `ELEVATOR_STATIC`, `ARM_COSINE` | 重力补偿类型 |

#### 位置控制的 Motion Magic 策略

当调用 `setPositionRot()` 时，根据配置自动选择控制策略：

```
useDynamicMotionMagic = true ?
  → DynamicMotionMagic（可运行时修改约束，需 CAN FD / CANivore）
  : useMotionMagic = true ?
    → MotionMagic（固定约束）
    : → 普通 Position 控制
```

---

### 2.4 `MotorIOSim` — 仿真实现 (`frc.robot.lib.io.MotorIOSim`)

使用 WPILib 的 `DCMotorSim` 进行物理仿真，用于 Simulation 模式。

#### 配置类 `MotorIOSimConfig`

```java
new MotorIOSimConfig()
    .withGearbox(DCMotor.getKrakenX60Foc(2))  // 电机类型和数量
    .withGearing(5.0)                          // 齿轮比
    .withMomentOfInertia(0.003)                // 转动惯量 (kg·m²)
    .withVelocityGains(0.12, 0.0)              // 速度 PID (kP, kD)
    .withPositionGains(4.0, 0.0);              // 位置 PID (kP, kD)
```

---

## 3. 创建新子系统的步骤（以 Shooter 为参考）

### 步骤 1：创建常量类

在 `subsystems/<YourSubsystem>/` 下创建 `XxxConstants.java`，定义真机和仿真的配置：

```java
// ShooterConstants.java 示例
public final class ShooterConstants {
    public static final String CAN_BUS = "rio";
    public static final int Shooter_L_ID = 40;
    public static final int Shooter_R_ID = 41;
    public static final double Drum_ROTOR_TO_MECHANISM_RATIO = 1.0;
    public static final double StowVelocity = 47.5;

    // 真机配置（MotorIOPhoenix6Config）
    public static final MotorIOPhoenix6Config Shooter_CONFIG =
        new MotorIOPhoenix6Config(Shooter_L_ID, CAN_BUS)
            .withRotorToMechanismRatio(Drum_ROTOR_TO_MECHANISM_RATIO)
            .withInverted(false)
            .withNeutralMode(NeutralMode.COAST)
            .withCurrentLimits(60.0, 80.0)
            .withSlot0(20, 0.0, 0.0, 5, 0.2, 0.0, 0.0)
            .withClosedLoopOutput(ClosedLoopOutput.TORQUE_CURRENT_FOC)
            .withFollower(Shooter_R_ID, true)
            .withPeakTorqueLimit(800, 0);

    // 仿真配置（MotorIOSimConfig）
    public static final MotorIOSimConfig Shooter_SIM_CONFIG =
        new MotorIOSimConfig()
            .withGearbox(DCMotor.getKrakenX60Foc(2))
            .withGearing(Drum_ROTOR_TO_MECHANISM_RATIO)
            .withMomentOfInertia(0.003)
            .withVelocityGains(0.12, 0.0);

    private ShooterConstants() {}
}
```

### 步骤 2：创建子系统类

```java
// Shooter.java 示例
public class Shooter extends MotorSubsystem {
    public static final Shooter mInstance = new Shooter();  // 单例

    private Shooter() {
        super(
            switch (Constants.currentMode) {
                case REAL   -> new MotorIOPhoenix6(ShooterConstants.Shooter_CONFIG);
                case SIM    -> new MotorIOSim(ShooterConstants.Shooter_SIM_CONFIG);
                case REPLAY -> new MotorIO() {};  // 空实现，用于日志回放
            },
            "Shooter",                        // 日志键名
            "Disconnected SHooter motor.");   // 断连报警文本
    }
}
```

### 步骤 3：使用子系统

`MotorSubsystem` 已经提供了所有常用的电机控制方法，直接使用即可：

```java
// 电压控制
Shooter.mInstance.setV(12.0);

// 速度闭环（圈数/秒）
Shooter.mInstance.setVelocityRotPerSec(ShooterConstants.StowVelocity);

// 位置闭环（圈数）
Shooter.mInstance.setPositionRot(5.0);

// 读取状态
double pos = Shooter.mInstance.getPositionRot();
double vel = Shooter.mInstance.getVelocityRotPerSec();
double current = Shooter.mInstance.getStatorCurrentAmps();

// 停止
Shooter.mInstance.stop();
```

### 步骤 4：（可选）添加自定义方法

如果基类提供的便捷方法不够用，可以在子系统类中添加自定义方法，直接访问 `io` 和 `inputs`：

```java
public class Shooter extends MotorSubsystem {
    // ...构造器省略...

    // 自定义方法示例
    public boolean isAtTargetSpeed() {
        return Math.abs(getVelocityRotPerSec() - ShooterConstants.StowVelocity) < 1.0;
    }
}
```

---

## 4. 单位系统说明

| 层级 | 单位 | 说明 |
|------|------|------|
| `MotorIO` 内部存储 | 弧度 (rad) | `MotorIOInputs` 中记录的是弧度/弧度每秒 |
| `MotorIO` 弧度方法 | rad / rad/s | `setVelocity(rad/s)`, `setPosition(rad)` 等 |
| `MotorIO` 圈数方法 | rot / rot/s | `setVelocityRotPerSec()`, `setPositionRot()` 等 |
| `MotorSubsystem` 便捷方法 | rot / rot/s | 内部将弧度转换为圈数对外暴露 |
| `MotorIOPhoenix6` 配置 | rot / rot/s | Motion Magic 参数、齿轮比等均为圈数制 |

**建议**：子系统和 Command 层统一使用 `MotorSubsystem` 提供的圈数制方法（`Rot` 后缀），避免手动转换。

---

## 5. 运行模式切换

在 `Constants.java` 中定义当前模式：

```java
public class Constants {
    public enum Mode { REAL, SIM, REPLAY }
    public static final Mode currentMode = Mode.REAL;  // 切换模式
}
```

| 模式 | IO 实现 | 用途 |
|------|---------|------|
| `REAL` | `MotorIOPhoenix6` | 真机运行，连接实际电机 |
| `SIM` | `MotorIOSim` | 仿真运行，使用物理模型模拟 |
| `REPLAY` | `new MotorIO() {}` | 日志回放，所有方法为空实现 |

---

## 6. 高级功能

### 6.1 跟随电机 (Follower)

在配置中添加跟随电机，跟随电机会自动复制主电机的控制输出：

```java
.withFollower(41, true)  // CAN ID 41, 反向跟随
.withFollower(42, false) // CAN ID 42, 同向跟随
```

### 6.2 Motion Magic

**静态 Motion Magic**（参数在配置时固定）：
```java
.withMotionMagic(
    80.0,   // 巡航速度 (rot/s)
    160.0,  // 加速度 (rot/s²)
    0.0     // 加加速度 (rot/s³)，0 表示不限
)
```

**动态 Motion Magic**（参数可在运行时修改，需要 CAN FD / CANivore）：
```java
// 配置时
.withDynamicMotionMagic(80.0, 160.0, 0.0)

// 运行时修改约束
subsystem.setMotionMagicConstraints(newCruiseVel, newAccel, newJerk);
```

### 6.3 重力补偿

适用于有重力影响的机构（如手臂、升降器）：

```java
.withGravityMode(GravityMode.ARM_COSINE)      // 手臂机构（余弦补偿）
.withGravityMode(GravityMode.ELEVATOR_STATIC)  // 升降机构（恒定补偿）
```

### 6.4 扭矩电流 FOC 输出

使用 `TORQUE_CURRENT_FOC` 代替 `VOLTAGE` 可以获得更精确的磁场定向控制：

```java
.withClosedLoopOutput(ClosedLoopOutput.TORQUE_CURRENT_FOC)
```

### 6.5 峰值扭矩限制

限制电机的正/反向峰值扭矩，保护机械结构：

```java
.withPeakTorqueLimit(800, 0)  // 正向 800A，反向 0A（禁止反转）
```

---

## 7. 文件结构参考

```
src/main/java/frc/robot/
├── lib/
│   ├── bases/
│   │   └── MotorSubsystem.java       # 基类
│   ├── io/
│   │   ├── MotorIO.java              # 硬件抽象接口
│   │   ├── MotorIOPhoenix6.java      # CTRE TalonFX 实现
│   │   └── MotorIOSim.java           # 仿真实现
│   └── PhoenixUtil.java              # Phoenix 重试工具
└── subsystems/
    └── Shooter/
        ├── Shooter.java              # 子系统（extends MotorSubsystem）
        └── ShooterConstants.java     # 配置常量
```

每个新子系统按此结构创建独立文件夹，包含一个子系统类和一个常量类。
