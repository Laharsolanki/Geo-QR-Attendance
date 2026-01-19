# Step-by-Step Guide: Add UVPCE Logo to Login Screen

## ✅ Code is Ready!
The login screen is already set up to display your logo. You just need to add the actual logo image file.

## 📸 How to Export Logo from Figma:

### Step 1: Export from Figma
1. Open your Figma design: https://www.figma.com/make/EiyZEb3pPGYXKXKD6QC18Y/QR-Attendance-System
2. Find the **UVPCE / Ganpat University logo banner** (horizontal banner with red left section and yellow right section)
3. **Select the logo** frame or group
4. **Right-click** on the selected logo
5. Click **"Export"** or use the Export panel on the right
6. Choose **PNG** format
7. **Set export size**: 
   - For best quality: **1200x400 pixels** (or larger, maintaining 3:1 aspect ratio)
   - Minimum: **600x200 pixels**
8. Make sure **"Include id in filename"** is OFF
9. Click **"Export"** or **"Export uvpce_logo"**

### Step 2: Save the Logo File
1. The exported PNG file will be saved to your Downloads folder (or chosen location)
2. **Rename it to**: `uvpce_logo.png` (must be exactly this name)
3. Make sure it's a `.png` file (not `.png.png`)

### Step 3: Add to Android Project
1. **Open Android Studio**
2. **Navigate to the file**:
   ```
   app/src/main/res/drawable/
   ```
3. **Copy** your `uvpce_logo.png` file
4. **Paste** it into the `drawable` folder
5. You can either:
   - Drag and drop the file into Android Studio's Project view at `app/src/main/res/drawable/`
   - Or copy the file manually to `C:\Users\pc\AndroidStudioProjects\StudentApp\app\src\main\res\drawable\uvpce_logo.png`

### Step 4: Rebuild Project
1. In Android Studio, click **"Sync Project with Gradle Files"** (elephant icon) or go to **File > Sync Project with Gradle Files**
2. Wait for sync to complete
3. **Build > Clean Project**
4. **Build > Rebuild Project**

### Step 5: Run the App
1. Click the **Run** button (green play icon)
2. Your logo should now appear at the top of the login screen!

## 🎨 Logo Specifications (for best results):

- **Format**: PNG (recommended) or JPG
- **Size**: 1200x400 pixels (3:1 aspect ratio) or larger
- **Background**: Transparent (optional, but recommended)
- **File name**: `uvpce_logo.png` (exactly this name)
- **Location**: `app/src/main/res/drawable/uvpce_logo.png`

## 📁 Current File Structure:
```
StudentApp/
└── app/
    └── src/
        └── main/
            └── res/
                └── drawable/
                    ├── ic_launcher_background.xml
                    ├── ic_launcher_foreground.xml
                    └── uvpce_logo.png  ← ADD YOUR LOGO HERE
```

## ✅ What's Already Done:
- ✅ Login screen UI code is ready
- ✅ Logo display area is configured (horizontal banner, 90% width, 100dp height)
- ✅ Logo will automatically scale and center
- ✅ Code will automatically load `uvpce_logo.png` when you add it

## 🐛 If You Get Errors:

### Error: "Resource not found"
- Make sure file is named exactly: `uvpce_logo.png` (lowercase)
- Make sure it's in `app/src/main/res/drawable/` folder
- Rebuild the project after adding

### Logo looks blurry:
- Use a higher resolution image (at least 1200x400 px)
- Or create density-specific versions (see below)

### Optional: Multiple Density Versions (for best quality):
If you want the logo to look perfect on all devices, export at different sizes:

1. Export from Figma at these sizes:
   - **mdpi**: 360x120 px → save as `app/src/main/res/drawable-mdpi/uvpce_logo.png`
   - **hdpi**: 480x160 px → save as `app/src/main/res/drawable-hdpi/uvpce_logo.png`
   - **xhdpi**: 720x240 px → save as `app/src/main/res/drawable-xhdpi/uvpce_logo.png`
   - **xxhdpi**: 960x320 px → save as `app/src/main/res/drawable-xxhdpi/uvpce_logo.png`
   - **xxxhdpi**: 1440x480 px → save as `app/src/main/res/drawable-xxxhdpi/uvpce_logo.png`

2. Create the density folders in Android Studio:
   - Right-click `app/src/main/res/`
   - New > Android Resource Directory
   - Resource type: `drawable`
   - Available qualifiers: `Density` > Choose density (e.g., `mdpi`)
   - Repeat for each density

## 🎯 Quick Checklist:
- [ ] Exported logo from Figma as PNG
- [ ] Renamed file to `uvpce_logo.png`
- [ ] Placed file in `app/src/main/res/drawable/`
- [ ] Synced Gradle files
- [ ] Rebuilt project
- [ ] Ran the app - logo appears on login screen

Your logo will automatically appear on the login screen once you add the PNG file!
