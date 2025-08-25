package org.example.with_composition;


import org.example.with_composition.features.Processor;
import org.example.with_composition.features.Screen;
import org.example.with_composition.features.Storage;

public class Mobile implements Screen, Storage, Processor {

 Electronics electronics;

    public Mobile() {
        this.electronics = new Electronics();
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
         this.electronics.screen =screen;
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
    public String toString() {
        return "Mobile{" +
                "electronics=" + electronics +
                '}';
    }
}
