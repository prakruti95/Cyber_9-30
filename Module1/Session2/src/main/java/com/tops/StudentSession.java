package com.tops;

import java.util.HashMap;
import java.util.Map;

public class StudentSession {

    private final Map<String, Object> sessionData = new HashMap<>();

    public void setAttribute(String key, Object value) {
        sessionData.put(key, value);
    }

    public Object getAttribute(String key) {
        return sessionData.get(key);
    }

    public void removeAttribute(String key) {
        sessionData.remove(key);
    }

    public void destroySession() {
        sessionData.clear();
    }

    public boolean isSessionActive() {
        return !sessionData.isEmpty();
    }
}