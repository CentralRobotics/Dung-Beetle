# Team 37570 — BIOBUZZ (2026-2027) Robot Code

Welcome, Team 37570! This repository contains the **complete FTC SDK** for the 2026-2027 *FIRST* Tech Challenge season. This is your full robot control codebase, including everything you need to build, program, and upload your robot's OpMode software.

## What's in This Repository

This is not a partial example or snippet. This is the **entire robot code project** that runs on your Control Hub. It includes:

- The complete Android app that communicates with your robot
- The **RobotController** — the core software that manages hardware, sensors, and motors
- The **TeamCode** folder — where your team writes and organizes all robot programs (OpModes)
- Sample OpModes you can copy, modify, or learn from
- All dependencies and build tools needed to compile and deploy to your Control Hub

## Requirements

- **Android Studio Narwhal 3 Feature Drop** or later
- A physical Android device or Control Hub for testing
- USB or Wi-Fi connection to your robot

You do **not** need Android Studio if you plan to program using Blocks or OnBot Java in the browser.

## Step-by-Step: Download, Build, and Upload via Android Studio

### Step 1: Download the Project

**Option A — Clone with Git (recommended for teams):**

```text
git clone https://github.com/FIRST-Tech-Challenge/FtcRobotController.git
```

**Option B — Download ZIP:**
Click the green **"Download ZIP"** button on the main repository page, then extract the folder to your computer.

**Option C — Download from Releases:**
Visit the [Releases page](https://github.com/FIRST-Tech-Challenge/FtcRobotController/releases) to download a specific version or grab a prebuilt APK.

### Step 2: Open in Android Studio

1. Launch **Android Studio**
2. Click **"Import project (Eclipse ADT, Gradle, etc.)"** (or **"Open"** in newer versions)
3. Navigate to the folder you downloaded/cloned and select it
4. Click **OK** — Android Studio will begin syncing Gradle (this may take several minutes the first time)

### Step 3: Connect Your Control Hub

1. Power on your **Control Hub**
2. Connect it to your computer via **USB cable** (recommended) or ensure it's on the same **Wi-Fi network**
3. Android Studio should detect the Control Hub as an Android device in the toolbar at the top

### Step 4: Write or Copy Your Robot Code

- Your team's OpModes go in: `/TeamCode/src/main/java/org/firstinspires/ftc/teamcode/`
- Copy sample OpModes from `/FtcRobotController/src/main/java/org/firstinspires/ftc/robotcontroller/external/samples/` into your TeamCode folder and rename them as needed
- Read the `readme.md` in the TeamCode folder for naming conventions and guidance

### Step 5: Build the Project

1. In Android Studio, go to **Build → Make Project** (or press `Ctrl+F9` / `Cmd+F9`)
2. Wait for the build to complete — watch the bottom status bar for errors
3. Fix any compilation errors before proceeding

### Step 6: Upload to the Control Hub

1. Make sure your Control Hub is connected and shows in the device dropdown at the top of Android Studio
2. Click the green **Run ▶** button (or go to **Run → Run 'teamcode'**)
3. Android Studio will compile and deploy the app to your Control Hub
4. The app will launch automatically on the Control Hub screen

### Step 7: Run Your OpMode on the Robot

1. On the Control Hub, open the FTC SDK app
2. Select your OpMode from the list
3. Connect to your robot via the **Program & Manage** tab
4. Press **Play** to run your autonomous or tele-operated program

## Where to Get Help

| Resource | Link |
|---|---|
| FTC Documentation | [ftc-docs.firstinspires.org](https://ftc-docs.firstinspires.org/index.html) |
| FTC Community Forum | [ftc-community.firstinspires.org](https://ftc-community.firstinspires.org/) |
| Blocks Tutorial | [FTC Blocks Tutorial](https://ftc-docs.firstinspires.org/programming_resources/blocks/Blocks-Tutorial.html) |
| OnBot Java Tutorial | [OnBot Java Tutorial](https://ftc-docs.firstinspires.org/programming_resources/onbot_java/OnBot-Java-Tutorial.html) |
| SDK Javadoc Reference | [FTC Javadoc](https://javadoc.io/doc/org.firstinspires.ftc) |

## Quick Reminder

If you're new to FTC robotics, start with the [Blocks Tutorial](https://ftc-docs.firstinspires.org/programming_resources/blocks/Blocks-Tutorial.html) to understand the control system, then graduate to OnBot Java or Android Studio. This repository is your complete toolkit — use it, modify it, and make it your team's own.

**Go Team 37570!** 🤖

---