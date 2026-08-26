import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;

// regra de negocio do hospital, tudo com stream (sem for/while nas colecoes)
public class Hospital {

    private final List<Paciente> pacientes = new ArrayList<>();

    public void admitir(Paciente p) {
        pacientes.add(p);
    }

    // urgente/critico ordenado por idade, do mais velho pro mais novo
    public List<Paciente> listarEmergenciais() {
        return pacientes.stream()
                .filter(p -> EnumSet.of(NivelEmergencia.URGENTE, NivelEmergencia.CRITICO).contains(p.nivel()))
                .sorted(Comparator.comparingInt(Paciente::idade).reversed())
                .toList();
    }

    // media de idade so dos criticos, OptionalDouble pra nao dar problema se a lista tiver vazia
    public OptionalDouble calcularMediaIdadeCriticos() {
        return pacientes.stream()
                .filter(p -> p.nivel() == NivelEmergencia.CRITICO)
                .mapToInt(Paciente::idade)
                .average();
    }

    public Optional<Paciente> buscarPacienteMaisIdoso() {
        return pacientes.stream()
                .max(Comparator.comparingInt(Paciente::idade));
    }

    public long contarSegurados() {
        return pacientes.stream()
                .filter(Paciente::possuiPlano)
                .count();
    }
}
