public class BookDaoImpl implements BookDao {

    private String daoURL;

    public void setDaoURL(String daoURL) {
        this.daoURL = daoURL;
    }

    @Override
    public void save() {
        System.out.println("BookDaoImpl save ------" + daoURL);
    }
}
