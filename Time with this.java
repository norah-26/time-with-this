class Time1 { 
    private int hour;
    private int minute;
    private int second;

    public void setTime(int h, int m, int s) {
        if ((h >= 0 && h < 24) && (m >= 0 && m < 60) && (s >= 0 && s < 60)) {
            hour = h;
            minute = m;
            second = s;
        } else {
            throw new IllegalArgumentException("hour, minute or second was out of range");
        }
    }

    public String toUniversalString() {
        return String.format("%02d:%02d:%02d", hour, minute, second);
    }

    public String toString() {
        return String.format("%d:%02d:%02d %s",
                ((hour == 0 || hour == 12) ? 12 : hour % 12),
                minute, second, (hour < 12 ? "AM" : "PM"));
    }
}

class SimpleTimeTest {
    private int hour;
    private int minute;
    private int second;

    public SimpleTimeTest(int hour, int minute, int second) {
        this.hour = hour;
        this.minute = minute;
        this.second = second;
    }

    public String buildString() {
        return String.format("%24s : %s",
                "toUniversalString()", toUniversalString());
    }

    public String toUniversalString() {
        return String.format("%02d:%02d:%02d",
                this.hour, this.minute, this.second);
    }
}

public class Main { 
    public static void main(String[] args) {
        Time1 time = new Time1();

        System.out.println("time initial universal time is :");
        System.out.println(time.toUniversalString());

        System.out.println("time initial standard time is :");
        System.out.println(time.toString());

        System.out.println("===========");

        time.setTime(13, 20, 30);

        System.out.print("universal time after setTime is :");
        System.out.println(time.toUniversalString());

        System.out.print("standard time after setTime is :");
        System.out.println(time.toString());

        System.out.println("===========");

        try {
            time.setTime(99, 99, 99);
        } catch (IllegalArgumentException e) {
            System.out.printf("Exception: %s\n\n", e.getMessage());
        }

        System.out.println("After attempting invalid settings:");
        System.out.print("universal time is :");
        System.out.println(time.toUniversalString());

        System.out.print("standard time is :");
        System.out.println(time.toString());

        System.out.println("===========");

        SimpleTimeTest simpleTime = new SimpleTimeTest(15, 30, 19);
        System.out.println(simpleTime.buildString());
    }
}