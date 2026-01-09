package ricardosornosa.a2025_2026dam2bpmdmsqlite.settings;

import java.text.NumberFormat;

public class Configuracion {
    public static final String DB_NAME = "tienda.db";
    public static final int DB_VERSION = 1;

    public static final NumberFormat NF;
    public static final NumberFormat NFM;

    static {
        NF = NumberFormat.getNumberInstance();
        NFM = NumberFormat.getCurrencyInstance();
    }
}
