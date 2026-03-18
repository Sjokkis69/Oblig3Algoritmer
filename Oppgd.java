public class Oppgd {
    /* 
    Analyse: Vi vil at dere skal se på et par av operasjonene/metodene, og angi kjøretid for
    TabellMengde og LenketMengde for disse metodene, gitt med O-notasjon. Svarene
    skal begrunnes. Ta med både best- og worst case der det er forskjell på disse.

    1. boolean inneholder(T element);
    TABELLMENGDE:
    Metoden går gjennom elementa ein etter ein og sjekker ved hjelp av equals.
    Best case: Me stopper etter første sjekk, køyretid O(1)
    Worst case: Elementet eksisterer ikkje eller er siste element, 
    ein må gjennom heile array'en. Køyretid O(n)

    LENKETMENGDE:
    Metoden går node for node, 
    Best case: Elementet ligg først, Køyretid O(1)
    Worst case: Elementet er siste node eller eksisterer ikkje
    må gjennom alle element, Køyretid: O(n)

    2. boolean erDelmengdeAv(MengdeADT<T> annenMengde);
    TABELLMENGDE:
    Ein sjekkar, for kvart element i denne mengda finst det også i den andre?
    Best case: Ein stoppar med eingang, Køyretid O(n)
    Worst case: Må gjennom alle n element og for kvar søka gjennom n element
    Køyretid O(n^2)

    LENKETMENGDE:
    Samme logikk
    Best case: Første element finst ikkje i annanMengde og den stopper
        Køyretid O(n)
    Worst case: elementet ligg sist eller finst ikkje, Køyretid O(n^2)

    3. boolean erLik(MengdeADT<T> annenMengde);
    TABELLMENGDE
    Sjekker om antall er lik som antallet til annenMengde
    Best case: antallet er ulikt og den stopper med eingang, Køyretid O(1)
    Worst case: antallet er likt og element blir sjekka, Køyretid O(n^2)

    LENKETMENGDE
    Samme logikk
    Samme grunn og køyretid på best og worst case

    4. MengdeADT<T> union(MengdeADT<T> annenMengde);
    TABELLMENGDE
    Best case: leggTil finn elementet med ein gong, Køyretid O(n+m)
    Worst case: ein køyrer O(n^2)

    LENKETMENGDE
    Samme analyse
    Best case: O(n+m)
    Worst case: O(n^2)


    5. T fjern(T element);
    TABELLMENGDE
    Best case: Elementet ligg først, Køyretid O(1) 
    Worst case: Elementet ligg bakerst i tabellen, Køyretid O(n)

    
*/
}
