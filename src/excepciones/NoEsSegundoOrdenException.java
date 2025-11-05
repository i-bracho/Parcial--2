package excepciones;

public class NoEsSegundoOrdenException extends ParcialException {
	private double num_a;
	public NoEsSegundoOrdenException( double num_a )
	    {
	        this.num_a = num_a;
	    }
	@Override
	    public String getMessage( )
	    {
	        return "El parámetro a es 0 por lo que no es una ecuación de segundo orden";
	    }


}
