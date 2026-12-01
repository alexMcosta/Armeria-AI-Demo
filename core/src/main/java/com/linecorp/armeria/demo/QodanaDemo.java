package com.linecorp.armeria.demo;

import java.util.List;

public final class QodanaDemo {

    public boolean isEmpty(List<String> values) {
        return values.isEmpty();
    }

    public String concatenate(String first, String second) {
        return first +
                second;
    }

    public boolean isValid(String value) {
        if (value == null) {
            return false;
        }
        return true;
    }

    public int getLength(String value) {
        return value.length();
    }
}