// 自定义异常： 让异常信息更加的见名知意
public class AgeOutOfBoundsException extends RuntimeException{
    public AgeOutOfBoundsException(){
        super();
    }
    public AgeOutOfBoundsException(String message){
        super(message);
    }
}
