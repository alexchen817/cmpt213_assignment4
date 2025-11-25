package model;

public class GameEvent {
    private EventType type;
    private String source;
    private Object data;
    private int value;

    public GameEvent(EventType type, String source, Object data, int value) {
        this.type = type;
        this.source = source;
        this.data = data;
        this.value = value;
    }

    public EventType getType() {
        return type;
    }

    public String getSource() {
        return source;
    }

    public Object getData() {
        return data;
    }

    public int getValue() {
        return value;
    }
}
