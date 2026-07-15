package niccolosciucco.u5_w3_d3.ex1;

import java.util.Calendar;

public class Main {
    public static void main(String[] args) {
        Info info = new Info();
        info.setNome("Mario");
        info.setCognome("Rossi");

        Calendar cal = Calendar.getInstance();
        cal.set(1990, Calendar.JULY, 15);
        info.DataDiNascita(cal.getTime());

        DataSource adapter = new InfoAdapter(info);

        UserData userData = new UserData();
        userData.getData(adapter);
    }
}
