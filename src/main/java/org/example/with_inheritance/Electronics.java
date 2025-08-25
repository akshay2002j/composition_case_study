package org.example.with_inheritance;

public class Electronics {

    String screen;
    String processor;
    int storage;

    public Electronics(String screen, String processor, int storage) {
        this.screen = screen;
        this.processor = processor;
        this.storage = storage;
    }

    public String getScreen() {
        return screen;
    }

    public void setScreen(String screen) {
        this.screen = screen;
    }

    public String getProcessor() {
        return processor;
    }

    public void setProcessor(String processor) {
        this.processor = processor;
    }

    public int getStorage() {
        return storage;
    }

    public void setStorage(int storage) {
        this.storage = storage;
    }
}
