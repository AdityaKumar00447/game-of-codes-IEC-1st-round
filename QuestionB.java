public class QuestionB {
    public static String timeConversion(String time){
        //time = 12:00:00AM
        String format = time.substring(8,10);
        int hour = Integer.parseInt(time.substring(0, 2));
        String remainingTime = time.substring(2, 8);
        if (format.equals("AM")) {
            if (hour == 12) {
                hour = 0;
            }
        }else{
            if (hour != 12) {
                hour+=12;
            }
        }
        String formattedHour = hour < 10?"0"+hour:String.valueOf(hour);
        return formattedHour+remainingTime;
    }
    public static void main(String[] args) {
        String time1 = "07:05:45PM";
        String time2 = "12:00:00AM";
        System.out.println(timeConversion(time1));
        System.out.println(timeConversion(time2));
    }
}
