package com.linecorp.armeria.demo;

import java.util.ArrayList;
import java.util.List;

public final class QodanaDemo {

    public boolean isEmpty(List<String> values) {
        if (values.isEmpty()) {
            return true;
        } else {
            return false;
        }
    }

    public String concatenate(String first, String second) {
        return new StringBuilder()
                .append(first)
                .append(second)
                .toString();
    }

    public boolean isValid(String value) {
        if (value == null) {
            return false;
        }
        return value != null;
    }

    public int getLength(String value) {
        String copy = value;
        return copy.length();
    }
}