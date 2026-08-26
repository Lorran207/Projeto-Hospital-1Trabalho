// record do paciente, ja validando no construtor pra nao deixar passar dado invalido
public record Paciente(String nome, int idade, NivelEmergencia nivel, boolean possuiPlano) {

    public Paciente {
        if (idade < 0) {
            throw new IllegalArgumentException("Idade não pode ser negativa.");
        }
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome não pode ser nulo ou vazio.");
        }
        nome = nome.trim(); // tira espaco sobrando
    }
}
