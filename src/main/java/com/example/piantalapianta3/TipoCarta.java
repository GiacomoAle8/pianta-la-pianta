package com.example.piantalapianta3;

public enum TipoCarta {
    PALA("pala_carta_finita.png"),
    SEME("seme_carta_finita.png"),
    ACQUA("acqua_carta_finita.png"),
    LUCE("luce_carta_finita.png"),
    FERTILIZZANTE("fertilizzante_carta_finita.png"),
    CASSA("cassa_carta_finita.png"),
    CESOIE("cesoie_carta_finita.png");
    /**
     IMPREVISTO1("/path/to/cesoie_carta_finita.png"),//solo perche se non metto niente mi da errore per adesso
     IMPREVISTO2("/path/to/cesoie_carta_finita.png");
     **/
    private final String imagePath;

    TipoCarta(String imagePath) {
        this.imagePath = imagePath;
    }

    public String getImagePath() {
        return imagePath;
    }
}
