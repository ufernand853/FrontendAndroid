package com.example.frontendandroid;

public class ChangeLogEntry {
    private String _id;
    private String deviceId;
    private Changes changes;
    private String timestamp;

    public static class Changes {
        private int trigger;
        private Integer battery;
        private Integer error;

        public Integer getTrigger() {
            return trigger;
        }

        public Integer getBattery() {
            return battery;
        }

        public Integer getError() {
            return error;
        }
    }

    public String get_id() {
        return _id;
    }

    public String getDeviceId() {
        return deviceId;
    }

    public Changes getChanges() {
        return changes;
    }

    public String getTimestamp() {
        return timestamp;
    }
}
