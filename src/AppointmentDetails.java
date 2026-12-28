public class AppointmentDetails {

        private String date;
        private String time;
        private String room;

        public AppointmentDetails(String date, String time, String room) {
            this.date = isBlank(date) ? "Not assigned" : date.trim();
            this.time = isBlank(time) ? "Not assigned" : time.trim();
            this.room = isBlank(room) ? "Not assigned" : room.trim();
        }

        private boolean isBlank(String value) {
            return value == null || value.isBlank();
        }

        public String getDate() {
            return date;
        }

        public String getTime() {
            return time;
        }

        public String getRoom() {
            return room;
        }

        @Override
        public String toString() {
            return date + " " + time + ", room " + room;
        }
}


