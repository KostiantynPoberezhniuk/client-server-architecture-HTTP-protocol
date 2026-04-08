package httpcat;

public class Main {

    public static void main(String[]args) throws Exception {
        HttpStatusChecker checker = new HttpStatusChecker();
        HttpStatusImageDownloader statusImage = new HttpStatusImageDownloader();
        HttpImageStatusCli cli = new HttpImageStatusCli();

        //System.out.println(checker.getStatusImage(404));

        //statusImage.downloadStatusImage(202);

        cli.askStatus();


    }
}
