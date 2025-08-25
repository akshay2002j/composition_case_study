package org.example.with_composition;

import org.example.with_composition.features.Processor;
import org.example.with_composition.features.Screen;


public class Television implements Screen, Processor {

    Electronics electronics;

    public Television() {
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
        this.electronics.screen = screen;
    }
}
