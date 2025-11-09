plugins {
    id("com.android.application") version "8.12.0" apply false
    kotlin("android") version "1.9.24" apply false
    id("com.google.devtools.ksp") version "1.9.24-1.0.20" apply false
}


// <-- add this line
extra["roomVersion"] = "2.6.1"
