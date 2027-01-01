class KeyCard {
    private final String code;

    public KeyCard(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }
}

public class Room {
    private final int number;
    private final KeyCard keyCard;

    public Room(int number, String keyCode) {
        this.number = number;
        this.keyCard = new KeyCard(keyCode);
    }

    public void showInfo() {
        System.out.println("Room " + number + " uses key " + keyCard.getCode());
    }
}
