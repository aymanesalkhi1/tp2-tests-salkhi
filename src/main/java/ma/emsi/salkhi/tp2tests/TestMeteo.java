package ma.emsi.salkhi.tp2tests;

public class TestMeteo {
    public static void main(String[] args) {
        MeteoTool meteo = new MeteoTool();
        boolean pluie = meteo.isPluiePrevue(34.02, -6.84, 0, 3);
        System.out.println("Pluie prévue à Rabat : " + pluie);
    }
}