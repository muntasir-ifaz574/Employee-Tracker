# Consumer ProGuard rules for the app module
# These rules will be applied to the app module when it consumes this library

# Keep all public classes and methods
-keep public class * {
    public <methods>;
}

# Keep all classes in the domain package
-keep class com.employeetracking.domain.** { *; }

# Keep all classes in the core package
-keep class com.employeetracking.core.** { *; }
