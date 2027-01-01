public class Main {
    public static void main(String[] args) {
        Person student = new Student("Tangnur", "SE2607");
        student.introduce();

        Room room = new Room(412, "KEY-412");
        room.showInfo();

        Resident r1 = new Resident("Aruzhan");
        Resident r2 = new Resident("Dana");
        Dormitory dorm = new Dormitory();
        dorm.addResident(r1);
        dorm.addResident(r2);
        dorm.printResidents();
    }
}
