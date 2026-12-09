# Sicam_appdevAY2627-
LabActivity0

Laboratory Discussion: Discuss the primary challenges you encountered while setting up your native Android Java development environment and executing your initial project build. Consider specific hurdles related to installing Android Studio, configuring JDK and platform path variables (JAVA_HOME, ANDROID_HOME), resolving Gradle sync failures, downloading missing Android SDK components or build tools, and accepting SDK licenses. Additionally, examine challenges faced when launching Android Virtual Devices (AVDs) or configuring physical Android devices with USB Debugging enabled.


Explain the troubleshooting steps, Gradle build logs, and documentation resources you utilized to diagnose and overcome these roadblocks. Detail how resolving these issues improved your understanding of the native Android build system, the Gradle lifecycle, dependency management, agind Android SDK architecture.


LabActivity1

During screen rotation, the Activity is usually destroyed and recreated, so lifecycle methods like onPause(), onStop(), onDestroy(), onCreate(), and onStart() are called. When pressing the Home button, the Activity goes to the background, triggering onPause() and onStop(), but it is not necessarily destroyed. Logcat helped me check the sequence of lifecycle methods and understand what happens during each action. I also experienced some setup issues, such as Gradle sync delays and configuration errors, but I was able to fix them and run the application successfully.


LabActivity2

ConstraintLayout is best used when creating complex layouts because it allows us to position elements based on their relationships with other views. LinearLayout is useful for arranging elements in a single row or column, while RelativeLayout is used to position elements in relation to other views or the parent layout.

In LabCheck, an explicit Intent is used when opening the StationDetailActivity from the MainActivity because we already know the specific Activity we want to open. An implicit Intent is used when sharing the station report or opening the phone dialer because it allows Android to choose an app that can perform the requested action.

LabActivity3

In Android development, an Activity and a Fragment have different responsibilities. An Activity manages the main screen of the application and handles important actions, such as navigation between screens. Meanwhile, a Fragment manages a specific part of the screen. In our LabCheck application, the Activity handles navigation, while the Fragment manages the workstation list, filters, and station information. Using Fragments helps keep the code organized and easier to manage.

Duplicating a Fragment in both XML using android:name and FragmentTransaction can cause problems because it creates two instances of the same Fragment. This may result in overlapping layouts, where one Fragment appears on top of another and blocks clicks or touch events. To avoid this issue, we should only use one method when adding a Fragment to the Activity.

Lastly, the applyCurrentFilter() method helps keep the application updated and consistent. When we return from StationDetailActivity, the workstation status or issue note may have changed. This method refreshes the workstation list based on the selected filter, such as All or Issues. It makes sure that the latest information is displayed without losing the selected filter. Overall, these concepts help make the LabCheck application more organized, responsive, and easier to use.