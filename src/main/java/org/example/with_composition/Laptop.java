package org.example.with_composition;

import org.example.with_composition.features.*;


public class Laptop implements Screen, Storage, Processor, TrackPad, KeyPad {

    Electronics electronics;

    public Laptop() {
        this.electronics = new Electronics();
    }

    @Override
    public String getKeyPad() {
        return this.electronics.keyBoard;
    }

    @Override
    public void setKeyPad(String pad) {
            this.electronics.keyBoard = pad;
    }

    @Override
    public String getProcessor() {
        return this.electronics.processor;
    }

    @Override
    public void setProcessor(String processor) {
        this.electronics.processor = processor;
    }

    @Override
    public String getScreen() {
        return this.electronics.screen;
    }

    @Override
    public void setScreen(String screen) {
        this.electronics.screen = screen;
    }

    @Override
    public int getStorage() {
        return this.electronics.storage;
    }

    @Override
    public void setStorage(int storage) {
        this.electronics.storage = storage;
    }

    @Override
    public void setTrackPad(String trackPad) {
        this.electronics.trackPad = trackPad;
    }

    @Override
    public String getTrackPad() {
        return this.electronics.trackPad;
    }
}
