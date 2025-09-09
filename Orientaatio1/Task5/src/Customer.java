public class Customer {
        private static int nextId = 1;
        private int id;
        private long startTime;
        private long endTime;

        Customer() {
            this.id = nextId++;
            this.startTime = System.nanoTime();
        }

        public int getId() {
            return id;
        }

        public long getStartTime() {
            return startTime;
        }

        public long getEndTime() {
            return endTime;
        }

        public void setEndTime(long endTime) {
            this.endTime = endTime;
        }

        public void setStartTime(long StartTime) {
            this.startTime = startTime;
        }

        public long getTimeSpent() {
            return ((endTime - startTime) / 1000000);
        }
}