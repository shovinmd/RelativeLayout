# RelativeLayout Practical Report

## Aim
To develop an Android application using `RelativeLayout` to align UI components dynamically.

## Theory
`RelativeLayout` is a ViewGroup that positions UI elements relative to the parent screen or relative to other views.  
It is useful when we want to place components like labels, input boxes, buttons, and output text in a flexible layout without hardcoding exact positions.

## Procedure
1. Open the Android project.
2. Add a layout file using `RelativeLayout`.
3. Place a title, two input fields, a button, and an output text view.
4. Connect the button in `MainActivity.kt`.
5. When the button is clicked, show the entered name and course as output.
6. Run the app to verify the screen layout.

## Code

### Gradle Setup
`app/build.gradle.kts`

```kotlin
plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
}

dependencies {
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
}
```

`gradle.properties`

```properties
org.gradle.java.home=C:\\Program Files\\Java\\jdk-23
```

### MainActivity.kt

```kotlin
package com.example.relativelayout

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val nameInput = findViewById<EditText>(R.id.etName)
        val courseInput = findViewById<EditText>(R.id.etCourse)
        val resultText = findViewById<TextView>(R.id.tvResult)
        val showButton = findViewById<Button>(R.id.btnShow)

        showButton.setOnClickListener {
            val name = nameInput.text.toString().trim().ifEmpty { "Student" }
            val course = courseInput.text.toString().trim().ifEmpty { "Android" }
            resultText.text = "Hello $name, you selected $course."
        }
    }
}
```

### activity_main.xml

```xml
<RelativeLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:padding="24dp">

    <TextView
        android:id="@+id/tvTitle"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:layout_centerHorizontal="true"
        android:text="RelativeLayout Demo" />

    <TextView
        android:id="@+id/tvNameLabel"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:layout_below="@id/tvTitle"
        android:layout_marginTop="28dp"
        android:text="Name:" />

    <EditText
        android:id="@+id/etName"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:layout_below="@id/tvNameLabel"
        android:layout_marginTop="8dp"
        android:hint="Enter your name" />

    <TextView
        android:id="@+id/tvCourseLabel"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:layout_below="@id/tvNameLabel"
        android:layout_marginTop="22dp"
        android:text="Course:" />

    <EditText
        android:id="@+id/etCourse"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:layout_below="@id/tvCourseLabel"
        android:layout_marginTop="8dp"
        android:hint="Enter course name" />

    <Button
        android:id="@+id/btnShow"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:layout_below="@id/etCourse"
        android:layout_centerHorizontal="true"
        android:layout_marginTop="24dp"
        android:text="Show Output" />

    <TextView
        android:id="@+id/tvResult"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:layout_below="@id/btnShow"
        android:layout_centerHorizontal="true"
        android:layout_marginTop="24dp"
        android:text="Output will appear here" />

</RelativeLayout>
```

## Output
The app displays:
- A title at the top
- Name and course input fields
- A centered button
- A result message below the button after click

Example output text:

`Hello Student, you selected Android.`

## Result
An Android application using `RelativeLayout` was successfully created.  
The UI components are aligned dynamically and the button displays the entered values as output.
