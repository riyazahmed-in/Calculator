
CALCULATOR
======================

A calculator application developed as a minor academic project to practice interface design, event handling, input validation, arithmetic logic, responsive layouts, and Android application development.

The project contains two versions:

1. Web Calculator using HTML, CSS, and JavaScript
2. Android Calculator using Kotlin and Android Studio


PROJECT DESCRIPTION
-------------------

Calculator | Minor Academic Project | September–December 2023

Developed a calculator application to practice user interface design, event handling, input validation, arithmetic operations, and application logic. The project was first created as a web application and later upgraded into an Android application.


FEATURES
--------

- Addition
- Subtraction
- Multiplication
- Division
- Decimal calculations
- Percentage calculations
- Negative numbers
- Operator precedence
- Clear button
- Delete button
- Error handling
- Division-by-zero protection
- Responsive user interface
- Dark theme
- Android status-bar and navigation-bar support
- Keyboard support in the web version

Example:

2 + 3 × 4 = 14

The calculator follows normal mathematical operator precedence.


PROJECT STRUCTURE
-----------------

Calculator/
|
|-- README.md
|
|-- web-calculator/
|   |-- index.html
|   |-- styles.css
|   |-- script.js
|   `-- README.md
|
`-- android-calculator/
    |-- app/
    |   |-- build.gradle
    |   `-- src/main/
    |       |-- AndroidManifest.xml
    |       |-- java/com/example/calculator/
    |       |   |-- MainActivity.kt
    |       |   `-- CalculatorEngine.kt
    |       `-- res/values/styles.xml
    |
    |-- build.gradle
    |-- settings.gradle
    |-- gradle.properties
    |-- gradlew
    |-- gradlew.bat
    `-- README.md


WEB VERSION
-----------

Technologies used:

- HTML5
- CSS3
- JavaScript
- DOM event handling
- Responsive design

How to run:

1. Open the web-calculator folder.
2. Double-click index.html.
3. The calculator will open in a modern web browser.

No installation is required.

Web version features:

- Responsive calculator layout
- Dark and light theme toggle
- Keyboard support
- Clear and delete controls
- Arithmetic validation
- Expression and result display

Keyboard shortcuts:

- 0–9: Enter numbers
- +: Addition
- -: Subtraction
- *: Multiplication
- /: Division
- Enter: Calculate
- Escape: Clear
- Backspace: Delete
- .: Decimal point


ANDROID VERSION
---------------

Technologies used:

- Kotlin
- Android SDK
- Android Studio
- Android Gradle Plugin 8.7.3
- Gradle 8.9
- JDK 21

The Android application uses only Android SDK classes and does not require external libraries.

Requirements:

- Android Studio
- Android SDK
- Android SDK Platform 34 or higher
- Android Emulator or Android device
- JDK 21


HOW TO RUN THE ANDROID APP
--------------------------

1. Open Android Studio.
2. Select Open.
3. Select the android-calculator folder.
4. Wait for Gradle synchronization to complete.
5. Set the Gradle JDK to JDK 21:

   Settings > Build, Execution, Deployment > Build Tools > Gradle > Gradle JDK

6. Start an Android emulator or connect a physical Android device.
7. Click the green Run button.
8. Select the app configuration.
9. The calculator will launch on the device.

Use Gradle 8.9 for this project. Do not use Gradle 9 for this project.


ANDROID CODE ARCHITECTURE
-------------------------

MainActivity.kt:

MainActivity.kt controls the user interface. It:

- Creates the calculator screen
- Creates the display area
- Creates calculator buttons
- Applies colors and rounded backgrounds
- Handles button click events
- Stores the current expression
- Updates the calculator display
- Handles Android system bars

CalculatorEngine.kt:

CalculatorEngine.kt contains the calculation logic. It is separated from the activity so the logic is easier to understand, test, reuse, and maintain.

The calculation engine supports:

- Addition
- Subtraction
- Multiplication
- Division
- Percentages
- Decimal values
- Negative values
- Operator precedence


CALCULATION EXAMPLES
--------------------

Expression             Result
--------------------   ------
2 + 3                  5
8 − 3                  5
4 × 5                  20
20 ÷ 4                5
2 + 3 × 4             14
50%                   0.5
−8 + 3                -5
2.5 × 4               10

Invalid expressions and division by zero display Error instead of crashing the app.


COMMAND-LINE BUILD
------------------

Open PowerShell inside the android-calculator folder and run:

    .\gradlew.bat assembleDebug

The generated APK will be available at:

    app/build/outputs/apk/debug/app-debug.apk

To clean the project:

    .\gradlew.bat clean

To rebuild the project:

    .\gradlew.bat assembleDebug


TESTING CHECKLIST
-----------------

Web version:

- Open the calculator in a browser.
- Test all number buttons.
- Test addition, subtraction, multiplication, and division.
- Test decimal values.
- Test the clear button.
- Test the delete button.
- Test keyboard input.
- Test the theme toggle.

Android version:

- Launch the application.
- Test every number button.
- Test addition, subtraction, multiplication, and division.
- Test decimal values.
- Test percentages.
- Test negative numbers.
- Test operator precedence.
- Test AC and DEL.
- Test division by zero.
- Confirm that the app does not crash.
- Confirm that buttons are not hidden by the system navigation bar.


INTERVIEW EXPLANATION
---------------------

I developed a calculator application as a minor academic project to practice interface design, event handling, input validation, and application logic. I first created the calculator using HTML, CSS, and JavaScript. Later, I upgraded the concept into a Kotlin Android application.

In the Android version, I separated the user interface from the calculation logic. MainActivity.kt controls the screen and button events, while CalculatorEngine.kt handles arithmetic evaluation. This separation makes the code easier to understand, test, and maintain.

The calculator supports decimal values, negative numbers, percentages, operator precedence, and error handling. I also handled Android system-bar insets so that the interface works correctly on modern edge-to-edge Android devices.


RESUME DESCRIPTION
------------------

Calculator | Minor Academic Project | September–December 2023

Developed a calculator application to practice interface design, event handling, input validation, arithmetic parsing, responsive layouts, and application logic. Built both a responsive web version using HTML, CSS, and JavaScript and a lightweight Android version using Kotlin.


FUTURE IMPROVEMENTS
-------------------

- Calculation history
- Scientific calculator functions
- Parentheses support in the user interface
- Memory buttons such as M+, M-, and MR
- Multiple themes
- Sound or vibration feedback
- Unit conversion
- Automated unit tests
- Publishing the Android application to the Google Play Store


LICENSE
-------

This project was created for educational and academic purposes.
