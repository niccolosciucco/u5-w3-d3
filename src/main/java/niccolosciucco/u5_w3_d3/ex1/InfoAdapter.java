package niccolosciucco.u5_w3_d3.ex1;

import java.time.LocalDate;
import java.time.Period;
import java.time.ZoneId;
import java.util.Date;

public class InfoAdapter implements DataSource {

    private Info info;

    public InfoAdapter(Info info) {
        this.info = info;
    }

    @Override
    public String getNomeCompleto() {
        return info.getNome() + " " + info.getCognome();
    }

    @Override
    public int getEta() {
        Date dataNascita = info.getDataDiNascita();
        if (dataNascita == null) {
            return 0;
        }

        LocalDate nascita = dataNascita.toInstant()
                .atZone(ZoneId.systemDefault())
                .toLocalDate();
        LocalDate oggi = LocalDate.now();

        return Period.between(nascita, oggi).getYears();
    }
}
