package org.example.with_composition;

public class MainCompsition {

    public static void main(String[] args) {

        Mobile samsung = new Mobile();
        samsung.setScreen("FHD");
        samsung.setStorage(250);
        samsung.setProcessor("Exynos");
        System.out.println(samsung);

        FeaturePhone feature = new FeaturePhone();
        feature.setScreen("FHD");
        feature.setProcessor("mediatek");
        feature.setKeyPad("Numpad");
        System.out.println(feature);
    }
}
