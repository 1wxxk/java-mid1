package time;

import java.time.ZoneId;

public class ZoneIdMain {
    public static void main(String[] args) {
        for (String availableZoneId : ZoneId.getAvailableZoneIds()) {
            ZoneId zonId = ZoneId.of(availableZoneId);
            System.out.println(zonId + "|" + zonId.getRules());
        }

        ZoneId zoneId = ZoneId.systemDefault();
        System.out.println("ZonId.systemDefault = " + zoneId);

        ZoneId seoulZoneId = ZoneId.of("Asia/Seoul");
        System.out.println("seoulZoneId = " + seoulZoneId);
    }
}
