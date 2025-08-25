package org.example.with_inheritance;

public class Laptop extends Electronics {

    String keyBoard;
    String trackPad;

    public Laptop(String screen,String processor,int storage,String keyBoard, String trackPad) {
        super(screen, processor, storage);
        this.keyBoard = keyBoard;
        this.trackPad = trackPad;
    }

    public String getKeyBoard() {

        return keyBoard;
    }

    public void setKeyBoard(String keyBoard) {
        this.keyBoard = keyBoard;
    }

    public String getTrackPad() {
        return trackPad;
    }

    public void setTrackPad(String trackPad) {
        this.trackPad = trackPad;
    }
}
