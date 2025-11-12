package exception;

public class MaterialDoesntExists extends RuntimeException{
	public MaterialDoesntExists(String message){
		super(message);
	}
}
