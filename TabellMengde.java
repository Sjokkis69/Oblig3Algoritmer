//Oppgåve a

public class TabellMengde<T> implements MengdeADT<T> {
    private T[] tabell;
    private int antall;

    public TabellMengde() {
    tabell = (T[]) new Object[100];
    antall = 0;
}

    public boolean erTom(){
        if (antall > 0) {
            return false;
        }
        return true;
    }

    public boolean inneholder(T element){
    for (int i = 0; i < antall; i++){
        if (tabell[i].equals(element)){
            return true;
        }
    }
    return false;
}

    public boolean erDelmengdeAv(MengdeADT<T> annenMengde){
        for (int i = 0; i < antall; i++){
            if (!annenMengde.inneholder(tabell[i]))
            return false;
        }
        return true;
    }

   public boolean erLik(MengdeADT<T> annenMengde){
        if (antall != annenMengde.antallElementer()){
            return false;
    }
            return this.erDelmengdeAv(annenMengde);
}

    public boolean erDisjunkt(MengdeADT<T> annenMengde){
        for (int i = 0; i < antall; i++){
            if (annenMengde.inneholder(tabell[i])){
                return false;
            }
        }
        return true;
    }

    public MengdeADT<T> snitt(MengdeADT<T> annenMengde){
        MengdeADT<T> nyMengde = new TabellMengde<>();
        for (int i = 0; i < antall; i++){
            if (annenMengde.inneholder(tabell[i])){
                nyMengde.leggTil(tabell[i]);
            }
        }
        return nyMengde;
    }

    public MengdeADT<T> minus(MengdeADT<T> annenMengde){
        MengdeADT<T> nyMengde = new TabellMengde<>();
        for (int i = 0; i < antall; i++){
            if (!annenMengde.inneholder(tabell[i])){
                nyMengde.leggTil(tabell[i]);
            }
        }
        return nyMengde;
    }

    public MengdeADT<T> union(MengdeADT<T> annenMengde){
        MengdeADT<T> nyMengde = new TabellMengde<>();
        nyMengde.leggTilAlleFra(annenMengde);
        for (int i = 0; i < antall; i++){
            nyMengde.leggTil(tabell[i]);
        }
        return nyMengde;
    }


    public void leggTil(T element){
        if (!inneholder(element)){
            tabell[antall] = element;
            antall++;
        }
    }

    public void leggTilAlleFra(MengdeADT<T> annenMengde) {
    T[] andre = annenMengde.tilTabell();

    for (int i = 0; i < andre.length; i++) {
        leggTil(andre[i]);
    }
}

    public int antallElementer() {
        return antall;
    }


    public T fjern(T element) {
        for (int i = 0; i < antall; i++) {
            if (tabell[i].equals(element)) {

            T fjernet = tabell[i];

            // flytt siste element inn her
            tabell[i] = tabell[antall - 1];

            // fjern referanse til siste
            tabell[antall - 1] = null;

            antall--;

            return fjernet;
        }
    }
    return null;
}

public T[] tilTabell() {
    T[] ny = (T[]) new Object[antall];

    for (int i = 0; i < antall; i++) {
        ny[i] = tabell[i];
    }

    return ny;
}
    
}
