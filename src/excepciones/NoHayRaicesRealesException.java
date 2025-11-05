package excepciones;

public class NoHayRaicesRealesException extends ParcialException {
	
	@Override
    public String getMessage( )
    {
        return "La ecuación no tiene soluciones reales pues el discriminante es menor a 0";
    }

}
