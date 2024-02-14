package com.example.piantalapianta3;

public enum TipoCarta {
    PALA("/path/to/pala_carta_finita.png"),
    SEME("/path/to/seme_carta_finita.png"),
    ACQUA("/path/to/acqua_carta_finita.png"),
    LUCE("/path/to/luce_carta_finita.png"),
    FERTILIZZANTE("/path/to/fertilizzante_carta_finita.png"),
    CASSA("/path/to/cassa_carta_finita.png"),
    CESOIE("/path/to/cesoie_carta_finita.png");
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

