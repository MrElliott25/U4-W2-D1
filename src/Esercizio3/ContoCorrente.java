package Esercizio3;

public class ContoCorrente {
    protected String titolare;
    protected int nMovimenti;
    protected final int maxMovimenti = 50;
    protected double saldo;

    public ContoCorrente(String titolare, double saldo) {
        this.titolare = titolare;
        this.saldo = saldo;
        this.nMovimenti = 0;
    }

    public void preleva(double x) throws BancaException {
        try {
            if (saldo - x < 0) {
                throw new BancaException("Operazione negata: il saldo diventerebbe negativo.");
            }
            if (nMovimenti < maxMovimenti) saldo = saldo - x;
            else saldo = saldo - x - 0.50;
        }
        catch(Exception e) {
            throw new BancaException("Il conto è in rosso.");
        }
        finally{
        nMovimenti++;
        }
    }

    public double restituisciSaldo() {
        return saldo;
    }
}
