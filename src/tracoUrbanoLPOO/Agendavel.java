package tracoUrbanoLPOO;

import java.time.Duration;
import java.time.LocalDateTime;

public interface Agendavel {
    LocalDateTime getInicio();

    Duration getDuracao();

    void cancelar();
}
