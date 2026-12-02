// Ultimate Tris — Programmazione Orientata agli Oggetti e Laboratori, Udine, a.a. 2026-27
// Consegna 6: la Griglia<T>. Scadenza: domenica 29 novembre 2026. Il pezzo mancante: i campi e i corpi dei metodi.
package griglia;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Una griglia di righe × colonne caselle, per qualunque tipo di valore T. Ogni casella è vuota o
 * contiene un valore (mai null). Le righe e le colonne si contano da 0, dall'alto e da sinistra.
 *
 * IL PEZZO MANCANTE: i campi e i corpi dei metodi segnati «scrivete qui». I contratti sono nei commenti.
 * Non cambiate le intestazioni dei metodi (nome, parametri, tipo restituito) né quella della classe.
 */
public class Griglia<T> implements Iterable<T> {
    // scrivete qui i campi che vi servono
    private int righe, colonne;
    private List<T> caselle;

    /**
     * Una griglia con tutte le caselle vuote. Se righe < 1 o colonne < 1 lancia IllegalArgumentException.
     */
    public Griglia(int righe, int colonne) {
        if(righe < 1 || colonne < 1)
            throw new IllegalArgumentException();
        this.righe = righe;
        this.colonne = colonne;
        this.caselle = new ArrayList<>();

        int caselleTotali = righe * colonne;
        for(int i = 0; i < caselleTotali; i++){
            caselle.add(null);
        }   
    }

    /** Quante righe ha la griglia. */
    public int getRighe() {
        return righe;
    }

    /** Quante colonne ha la griglia. */
    public int getColonne() {
        return colonne;
    }

    /** Vero se la casella (riga, colonna) è dentro la griglia. */
    public boolean isDentro(int riga, int colonna) {
        return riga >= 0 && riga < this.righe && colonna >= 0 && colonna < this.colonne;
    }   

    /** Il valore nella casella, null se è vuota. Se la casella è fuori lancia IllegalArgumentException. */
    public T get(int riga, int colonna) {
        if(isDentro(riga, colonna))
            return caselle.get(riga * this.colonne + colonna);
        else    
            throw new IllegalArgumentException();
    }

    /**
     * Mette valore nella casella, al posto di quello che c'era. Se la casella è fuori, o valore è null,
     * lancia IllegalArgumentException e non cambia niente.
     */
    public void metti(int riga, int colonna, T valore) {
        if(!isDentro(riga, colonna) || valore == null)
            throw new IllegalArgumentException();
        else
            caselle.set(riga * this.colonne + colonna, valore);
    }

    /** Svuota la casella (se era già vuota non cambia niente). Se è fuori lancia IllegalArgumentException. */
    public void svuota(int riga, int colonna) {
        if(!isDentro(riga, colonna))
            throw new IllegalArgumentException();
        if(!isVuota(riga, colonna))
            caselle.set(riga * this.colonne + colonna, null);
    }

    /** Vero se la casella è vuota. Se è fuori lancia IllegalArgumentException. */
    public boolean isVuota(int riga, int colonna) {
        if(isDentro(riga, colonna)){
            if(caselle.get(riga * this.colonne + colonna) == null)
                return true;
            else
                return false;
        }else
            throw new IllegalArgumentException(); 
    }

    /** Vero se nessuna casella è vuota. */
    public boolean isPiena() {
        return !caselle.contains(null); //  la griglia è piena se e solo se la lista NON contiene null
    }

    /**
     * I valori della riga, da sinistra a destra, con null per le caselle vuote. È una lista nuova: se poi
     * cambia la griglia, la lista non cambia; e se la lista si lascia cambiare, cambiarla non cambia la
     * griglia. Se la riga è fuori lancia IllegalArgumentException.
     */
    public List<T> riga(int riga) {
        if(riga >= this.righe || riga < 0)// se hai 5 righe, gli indici validi sono 0, 1, 2, 3, 4, quindi dal 5 in su è fuori
            throw new IllegalArgumentException();

        List<T> valoriRiga = new ArrayList<>();

        for(int i = 0; i < this.colonne; i++){
            valoriRiga.add(this.get(riga, i));
        }

        return valoriRiga;
    }

    /**
     * I valori della colonna, dall'alto in basso, con null per le caselle vuote. È una lista nuova, come
     * per riga. Se la colonna è fuori lancia IllegalArgumentException.
     */
    public List<T> colonna(int colonna) {
        if(colonna >= this.colonne || colonna < 0)// se hai 5 righe, gli indici validi sono 0, 1, 2, 3, 4, quindi dal 5 in su è fuori
            throw new IllegalArgumentException();

        List<T> valoriColonna = new ArrayList<>();

        for(int i = 0; i < this.righe; i++){
            valoriColonna.add(this.get(i, colonna));
        }

        return valoriColonna;
    }

    /**
     * Tutte le linee della griglia, ognuna una lista nuova come per riga (con null per le caselle vuote):
     * prima le righe (dalla 0), poi le colonne (dalla 0); se la griglia è quadrata, poi la diagonale da (0, 0) a
     * (righe - 1, colonne - 1) e quella da (0, colonne - 1) a (righe - 1, 0).
     */
    public List<List<T>> linee() {
        List<List<T>> tutte = new ArrayList<>();

        //inserimento righe
        for(int i = 0; i < this.righe; i++){
            tutte.add(riga(i));
        }

        //inserimento colonne
        for(int i = 0; i < this.colonne; i++){
            tutte.add(colonna(i));
        }
        
        if(this.righe == this.colonne){
            //inserimento diagonale da (0,0) a (righe - 1, colonne - 1)
            List<T> diagonaleDx = new ArrayList<>();
            for(int i = 0, j = 0; i < this.righe; i++, j++){
                diagonaleDx.add(this.get(i, j));
            }
            //inserimento diagonale da (0, colonne - 1) a (righe - 1, 0)
            List<T> diagonaleSx = new ArrayList<>();
            for(int i = 0, j = this.colonne - 1; i < this.righe; i++, j--){
                diagonaleSx.add(this.get(i, j));
            }

            tutte.add(diagonaleDx);
            tutte.add(diagonaleSx);
        }
        return tutte; 
    }

    /**
     * Il tris: guarda le linee nell'ordine di linee() e restituisce il valore della prima linea piena di valori
     * uguali (equals): ogni casella della linea è piena, e il suo valore è uguale a quello della prima casella.
     * Se nessuna linea è così, restituisce null.
     * Promette: non cambia la griglia.
     * Esempio: in una Griglia<Segno>, tris() è il segno che ha fatto tris, o null se nessuno l'ha fatto.
     */
    public T tris() {
        List<List<T>> linee = linee();

        for (List<T> linea : linee) { //per ogni linea di linee
            if(!linea.contains(null)){ // se quella linea è piena ossia non contiene un null
                T valPrimaCasella = linea.get(0); //prendo val prima casella
                boolean tris = true; //setto un avar bool a true

                for (T casella : linea) { //per ogni casella
                    if(!valPrimaCasella.equals(casella)){ // se quella casella è diversa dalla prima significa che non ho un tris
                        tris = false; //tris quindi diventa falso
                        break; //stoppo tutto
                    }
                }
                if(tris) // se tris rimane true ossia tutte le casella erano uguali
                    return valPrimaCasella; //restituisco il val della prima
            }  
        }
        return null; //se nessuna linea ha un tris restituisco null
    }


    /** I valori delle caselle piene, riga per riga, da sinistra a destra (per il for). Ogni chiamata dà un iteratore
     *  nuovo, che parte dalla prima casella piena. */
    @Override
    public Iterator<T> iterator() {
        List<T> piene = new ArrayList<>();
        for (T valore : caselle) {   // caselle è già riga per riga, da sinistra a destra
            if (valore != null)      // le caselle vuote si saltano
                piene.add(valore);
        }
        return piene.iterator();     // una lista nuova a ogni chiamata: ogni for riparte dall'inizio
    }

    /** La griglia riga per riga, con un punto per le caselle vuote e i valori scritti con il loro toString. */
    @Override
    public String toString() {
        StringBuilder s = new StringBuilder();
        for (int r = 0; r < getRighe(); r++) {
            for (int c = 0; c < getColonne(); c++) {
                T x = get(r, c);
                s.append(c == 0 ? "" : " ").append(x == null ? "." : x.toString());
            }
            s.append("\n");
        }
        return s.toString();
    }
}