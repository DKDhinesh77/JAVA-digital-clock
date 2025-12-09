public class ClockController {

    private final TimeService timeService;

    public ClockController(TimeService timeService) {
        this.timeService = timeService;
    }

    public String getCurrentTime() {
        return timeService.fetchCurrentTime();
    }
}