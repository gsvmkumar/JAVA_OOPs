class EqualsHashCodeInterviewDemo {
    static final class StudentId {
        private final int id;

        StudentId(int id) {
            this.id = id;
        }

        @Override
        public boolean equals(Object obj) {
            return obj instanceof StudentId other && id == other.id;
        }

        @Override
        public int hashCode() {
            return id;
        }
    }

    public static void main(String[] args) {
        StudentId first = new StudentId(10);
        StudentId second = new StudentId(10);
        System.out.println(first.equals(second));
        System.out.println(first.hashCode() == second.hashCode());
    }
}