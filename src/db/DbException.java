package db;

public class DbException extends RuntimeException {

    // RunTimeException trata a exceção de forma n obrigatória
    public DbException(String msg) {
        super(msg);
    }
}
