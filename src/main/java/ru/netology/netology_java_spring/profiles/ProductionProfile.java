package ru.netology.netology_java_spring.profiles;

import ru.netology.netology_java_spring.interfaces.SystemProfile;

public class ProductionProfile implements SystemProfile {
    @Override
    public String getProfile() {
        return "Current profile is production";
    }
}
