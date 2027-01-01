import java.util.ArrayList;
import java.util.List;

class Resident {
    private final String fullName;

    public Resident(String fullName) {
        this.fullName = fullName;
    }

    public String getFullName() {
        return fullName;
    }
}

public class Dormitory {
    private final List<Resident> residents = new ArrayList<>();

    public void addResident(Resident resident) {
        residents.add(resident);
    }

    public void printResidents() {
        for (Resident r : residents) {
            System.out.println("Resident: " + r.getFullName());
        }
    }
}
