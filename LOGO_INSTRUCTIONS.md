# How to Add UVPCE / Ganpat University Logo to Login Screen

## Current Status
✅ Logo placeholder has been added to the login screen
✅ The login screen now displays a horizontal banner logo area at the top
✅ Logo is configured for horizontal banner layout (as shown in Figma)

## Your Logo Description
The logo is a horizontal banner with:
- **Left Section (1/3 width)**: Dark red/maroon background
  - Ganpat University logo icon
  - "GANPAT" text
  - "UNIVERSITY" text
  - Devanagari script: "॥ विद्यया समाजोन्नत्यै ॥"
- **Right Section (2/3 width)**: Golden yellow background
  - "U V PATEL"
  - "COLLEGE OF"
  - "ENGINEERING"

## Steps to Add Your Actual Logo from Figma:

### Method 1: Using PNG Image (Recommended)
1. **Export from Figma:**
   - Open your Figma design
   - Select the UVPCE logo
   - Right-click > Export
   - Choose PNG format
   - Select "Export" with transparent background (if available)
   - Recommended size: **512x512 pixels** or higher

2. **Add to Android Project:**
   - Copy the exported PNG file
   - Rename it to: `uvpce_logo.png`
   - Navigate to: `app/src/main/res/drawable/`
   - Paste the `uvpce_logo.png` file there
   - Delete the placeholder `uvpce_logo.xml` file

3. **For Better Quality (Optional - Different Densities):**
   Create different sized versions for different screen densities:
   - `app/src/main/res/drawable-mdpi/uvpce_logo.png` (72x72 dp)
   - `app/src/main/res/drawable-hdpi/uvpce_logo.png` (96x96 dp)
   - `app/src/main/res/drawable-xhdpi/uvpce_logo.png` (144x144 dp)
   - `app/src/main/res/drawable-xxhdpi/uvpce_logo.png` (192x192 dp)
   - `app/src/main/res/drawable-xxxhdpi/uvpce_logo.png` (256x256 dp)

### Method 2: Using SVG (Vector Drawable)
1. **Export SVG from Figma:**
   - Select the logo in Figma
   - Right-click > Export
   - Choose SVG format
   - Export the file

2. **Convert to Android Vector Drawable:**
   - Use Android Studio's built-in converter:
     - File > New > Vector Asset
     - Select "Local file (SVG, PSD)"
     - Choose your exported SVG file
     - Name it: `uvpce_logo`
     - Click Next > Finish
   - This will create/update `uvpce_logo.xml` in the drawable folder

## Current Logo Implementation
The logo is displayed at the top of the login screen with:
- Size: 140dp x 140dp
- Centered alignment
- Content scale: Fit (maintains aspect ratio)
- Padding: 8dp around the logo

## Location in Code
The logo is implemented in:
- `app/src/main/java/com/example/studentapp/ui/screens/login/LoginScreen.kt` (Lines 65-80)

## After Adding Your Logo
1. Sync Gradle Files (File > Sync Project with Gradle Files)
2. Rebuild the project (Build > Rebuild Project)
3. Run the app to see your logo on the login screen

## Notes
- The logo will automatically scale to fit the 140dp container
- Ensure the logo has a transparent background for best appearance
- For best quality, use high-resolution images (at least 512x512 px)
- The placeholder will work until you add your actual logo
