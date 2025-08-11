package alarm.model;

import java.time.LocalDateTime;

public class Alarm {
    private LocalDateTime alarmTime;
    private String alarmMessage;
    private String alarmSound;
    private boolean enabled;

    public Alarm(AlarmBuilder builder) {
        alarmTime = builder.alarmTime;
        alarmMessage = builder.alarmMessage;
        alarmSound = builder.alarmSound;
        enabled = builder.enabled;
    }


    public LocalDateTime getAlarmTime() {
        return alarmTime;
    }

    public String getAlarmMessage() {
        return alarmMessage;
    }


    public String getAlarmSound() {
        return alarmSound;
    }

    public boolean isEnabled() {
        return enabled;
    }

    @Override
    public String toString() {
        return "Alarm{" +
                "alarmTime=" + alarmTime +
                ", alarmMessage='" + alarmMessage + '\'' +
                ", alarmSound='" + alarmSound + '\'' +
                ", enabled=" + enabled +
                '}';
    }

    public static class AlarmBuilder {
        private LocalDateTime alarmTime;
        private String alarmMessage = "";
        private String alarmSound = "default.mp3";
        private boolean enabled = true;

        public AlarmBuilder() {

        }

        public AlarmBuilder(LocalDateTime alarmTime) {
            this.alarmTime = alarmTime;
        }

        public AlarmBuilder setAlarmTime(LocalDateTime alarmTime) {

            if (alarmTime == null) {
                throw new IllegalArgumentException("alarmTime can't be null");
            }

            if (alarmTime.isBefore(LocalDateTime.now())) {
                throw new IllegalArgumentException("Alarm time cannot be in the past");
            }

            this.alarmTime = alarmTime;
            return this;
        }

        public AlarmBuilder setAlarmMessage(String alarmMessage) {

            if (alarmMessage == null) {
                throw new IllegalArgumentException("alarmMessage can't be null");
            }

            if (alarmMessage.isEmpty()) {
                throw new IllegalArgumentException("alarmMessage can't be empty");
            }

            this.alarmMessage = alarmMessage;
            return this;
        }

        public AlarmBuilder setAlarmSound(String alarmSound) {

            if (alarmSound == null) {
                throw new IllegalArgumentException("alarmSound can't be null");
            }

            if (alarmSound.isEmpty()) {
                alarmSound = "default.mp3";
            }

            this.alarmSound = alarmSound;
            return this;
        }

        public AlarmBuilder setEnabled(boolean enabled) {
            this.enabled = enabled;
            return this;
        }

        public Alarm build() {
            if (alarmTime == null) {
                throw new IllegalStateException("Alarm time must be set");
            }
            return new Alarm(this);
        }
    }
}

