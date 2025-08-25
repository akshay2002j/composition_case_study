package org.example.with_composition;

import org.example.with_composition.features.KeyPad;
import org.example.with_composition.features.Processor;
import org.example.with_composition.features.Screen;


public class FeaturePhone implements Screen, Processor,KeyPad {
    Electronics electronics;

    public FeaturePhone() {
        this.electronics = new Electronics();
    }

    @Override
    public  String getKeyPad() {
        return  this.electronics.keyBoard;
    }

    @Override
    public void setKeyPad(String pad) {
        this.electronics.keyBoard = pad;
    }


    @Override
    public String getProcessor() {
        return  this.electronics.processor;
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
    public String toString() {
        return "FeaturePhone{" +
                "electronics=" + electronics +
                '}';
    }
}
