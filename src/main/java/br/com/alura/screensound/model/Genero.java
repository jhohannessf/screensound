package br.com.alura.screensound.model;

public enum Genero {
    POP("pop"),
    ROCK("rock"),
    SERTANEJO("sertanejo"),
    FUNK("funk"),
    PAGODE("pagode"),
    SAMBA("samba"),
    MPB("mpb"),
    FORRO("forro"),
    TRAP("trap"),
    RAP("rap"),
    HIP_HOP("hip-hop"),
    ELETRONICA("eletronica"),
    GOSPEL("gospel"),
    JAZZ("jazz"),
    BLUES("blues"),
    CLASSICA("classica"),
    REGGAE("reggae"),
    K_POP("k pop"),
    INDIE("indie"),
    METAL("metal"),
    PUNK("punk"),
    COUNTRY("country"),
    LOFI("lofi"),
    RNB("rnb"),
    AXE("axe"),
    TECNO_BREGA("tecno brega"),
    OUTRO("outro");

    private String tipoGenero;

    Genero(String tipoGenero) {
        this.tipoGenero = tipoGenero;
    }

    public static Genero fromString (String text) {
        for (Genero genero : Genero.values()) {
            if (genero.tipoGenero.equalsIgnoreCase(text)) {
                return genero;
            }
        }
        throw new IllegalArgumentException("Nenhum gênero encontrada para a string fornecida");
    }



}
