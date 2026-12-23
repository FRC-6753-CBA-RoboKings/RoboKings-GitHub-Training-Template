// Team 6753 | Straight-line simulation only. All times are in seconds.
public class Station12 {
    static final double TARGET_METERS = 12.0;
    static final double DEADLINE_SECONDS = 4.0;

    // Guided lap: change speed. Solo lap: also change the delay.
    static final double SPEED_MPS = 0.0;
    static final double START_DELAY_SECONDS = 0.0;

    public static void main(String[] args) {
        double driveTime = DEADLINE_SECONDS - START_DELAY_SECONDS;
        double distance = SPEED_MPS * driveTime;
        double error = distance - TARGET_METERS;
        String result = Math.abs(error) < 0.001 ? "ON TARGET" : error < 0 ? "SHORT" : "LONG";
        System.out.printf("Station 12 | %.2f s driving | %.2f m of %.2f m | %s%n",
                driveTime, distance, TARGET_METERS, result);
    }
}
