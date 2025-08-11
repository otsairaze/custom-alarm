package alarm.services;

import alarm.model.Alarm;

import java.util.ArrayList;

public class AlarmManager {
    ArrayList<Alarm> alarms =  new ArrayList<Alarm>();


    public void addAlarm(Alarm alarm) {
        alarms.add(alarm);
    }

    public void removeAlarm(Alarm alarm) {
        alarms.remove(alarm);
    }

    public ArrayList<Alarm> getAlarms() {
        return alarms;
    }

}
