package kivetelek;

public class Muvelet {

    public double osztasNemEllenorzottKivetellel(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("0-val nem oszthatunk");
        }
        return (double) a / b;
    }

    public double osztasEllenorzottKivetellel(int a, int b) throws Exception {
        if (b == 0) {
            throw new Exception("0-val nem oszthatunk");
        }
        return (double) a / b;
    }
}
