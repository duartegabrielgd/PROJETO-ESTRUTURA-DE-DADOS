
#include <stdio.h>

typedef struct {
    int id;
    char nome[50];
    int idade;
} Paciente;

// Recebe um ponteiro e altera a idade do paciente
void atualizarIdade(Paciente *p, int novaIdade) {
    p->idade = novaIdade;
}

// Recebe um ponteiro para exibir os dados
void exibirPaciente(const Paciente *p) {
    printf("\n--- DADOS DO PACIENTE ---\n");
    printf("ID: %d\n", p->id);
    printf("Nome: %s\n", p->nome);
    printf("Idade: %d\n", p->idade);
}

int main() {

    Paciente paciente = {1, "Gabriel", 18};

    // Ponteiro recebe o endereço do paciente
    Paciente *ponteiro = &paciente;

    printf("Endereco do paciente: %p\n", (void *)ponteiro);

    exibirPaciente(ponteiro);

    atualizarIdade(ponteiro, 19);

    printf("\nIdade atualizada usando ponteiro!\n");

    exibirPaciente(ponteiro);

    return 0;
}
