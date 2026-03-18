//Oppgåve b

 class Node<T> {

    T data;
    Node<T> neste;

    public Node(T data) {
        this.data = data;
        this.neste = null;
    }
}

public class LenketMengde<T> implements MengdeADT<T> {

    private Node<T> start;
    private int antall;

    public LenketMengde() {
        start = null;
        antall = 0;
    }

    public boolean erTom() {
        return antall == 0;
    }

    public int antallElementer() {
        return antall;
    }

    public boolean inneholder(T element) {
        Node<T> current = start;

        while (current != null) {
            if (current.data.equals(element)) {
                return true;
            }
            current = current.neste;
        }
        return false;
    }

    public void leggTil(T element) {
        if (!inneholder(element)) {
            Node<T> ny = new Node<>(element);
            ny.neste = start;
            start = ny;
            antall++;
        }
    }

    public void leggTilAlleFra(MengdeADT<T> annenMengde) {
        T[] andre = annenMengde.tilTabell();

        for (int i = 0; i < andre.length; i++) {
            leggTil(andre[i]);
        }
    }

    public T fjern(T element) {
        Node<T> current = start;
        Node<T> forrige = null;

        while (current != null) {
            if (current.data.equals(element)) {

                if (forrige == null) {
                    start = current.neste;
                } else {
                    forrige.neste = current.neste;
                }

                antall--;
                return current.data;
            }

            forrige = current;
            current = current.neste;
        }

        return null;
    }

    public boolean erDelmengdeAv(MengdeADT<T> annenMengde) {
        Node<T> current = start;

        while (current != null) {
            if (!annenMengde.inneholder(current.data)) {
                return false;
            }
            current = current.neste;
        }
        return true;
    }

    public boolean erLik(MengdeADT<T> annenMengde) {
        if (antall != annenMengde.antallElementer()) {
            return false;
        }
        return this.erDelmengdeAv(annenMengde);
    }

    public boolean erDisjunkt(MengdeADT<T> annenMengde) {
        Node<T> current = start;

        while (current != null) {
            if (annenMengde.inneholder(current.data)) {
                return false;
            }
            current = current.neste;
        }
        return true;
    }

    public MengdeADT<T> snitt(MengdeADT<T> annenMengde) {
        MengdeADT<T> ny = new LenketMengde<>();

        Node<T> current = start;

        while (current != null) {
            if (annenMengde.inneholder(current.data)) {
                ny.leggTil(current.data);
            }
            current = current.neste;
        }

        return ny;
    }

    public MengdeADT<T> union(MengdeADT<T> annenMengde) {
        MengdeADT<T> ny = new LenketMengde<>();

        ny.leggTilAlleFra(annenMengde);

        Node<T> current = start;

        while (current != null) {
            ny.leggTil(current.data);
            current = current.neste;
        }

        return ny;
    }

    public MengdeADT<T> minus(MengdeADT<T> annenMengde) {
        MengdeADT<T> ny = new LenketMengde<>();

        Node<T> current = start;

        while (current != null) {
            if (!annenMengde.inneholder(current.data)) {
                ny.leggTil(current.data);
            }
            current = current.neste;
        }

        return ny;
    }

    public T[] tilTabell() {
        T[] arr = (T[]) new Object[antall];

        Node<T> current = start;
        int i = 0;

        while (current != null) {
            arr[i++] = current.data;
            current = current.neste;
        }

        return arr;
    }
}