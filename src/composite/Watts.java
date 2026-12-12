package composite;

public final class Watts {

    private Watts() {
    }

    public static String formatar(double valor) {
        if (valor == Math.rint(valor)) {
            return String.valueOf((long) valor);
        }
        return String.valueOf(valor);
    }
}
