package WeekOne.PartFour.HomeworkTwo;

import java.io.Serializable;

public class DataEntry implements Serializable { // Dosya okunabilir hale gelmesi için yapıyoruz
    private static final long serialVersionUID = 1L;

    private String value;
    private long expiryTime;

    public DataEntry(String value, long expiryTime) {
        this.value = value;
        this.expiryTime = expiryTime;
    }

    public String getValue() {
        return value;
    }

    public long getExpiryTime() {
        return expiryTime;
    }
}

