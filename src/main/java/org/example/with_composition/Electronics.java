package org.example.with_composition;


public class Electronics {

   protected String screen;
   protected String processor;
   protected int storage;
   protected String keyBoard;
   protected String trackPad;

    @Override
    public String toString() {
        return "Electronics{" +
                "screen='" + screen + '\'' +
                ", processor='" + processor + '\'' +
                ", storage=" + storage +
                ", keyBoard='" + keyBoard + '\'' +
                ", trackPad='" + trackPad + '\'' +
                '}';
    }
}
