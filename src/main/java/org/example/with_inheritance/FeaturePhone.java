package org.example.with_inheritance;

public class FeaturePhone extends Electronics  {

    String keyBoard;

    public FeaturePhone(String screen,String processor,String keyBoard){
        super(screen,processor,0);
        this.keyBoard=keyBoard;
    }
}
