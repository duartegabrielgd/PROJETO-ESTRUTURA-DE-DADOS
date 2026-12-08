
#include <stdio.h>
#include <string.h>

typedef union {
    int numeroConvenio;
    char observacao[100];
} DadosComplementares;

typedef struct {
    int id;
    char nome[50];
    int tipoDado;
    DadosComplementares dados;
} Paciente;

int main() {

    Paciente paciente;

    paciente.id = 1;
    strcpy(paciente.nome, "Gabriel");

    printf("--- DADOS DO PACIENTE ---\n");
    printf("ID: %d\n", paciente.id);
    printf("Nome: %s\n", paciente.nome);

    printf("\n1 - Informar numero do convenio\n");
    printf("2 - Informar observacao medica\n");
    printf("Escolha: ");

    scanf("%d", &paciente.tipoDado);
    getchar();

    if (paciente.tipoDado == 1) {

        printf("Numero do convenio: ");
        scanf("%d", &paciente.dados.numeroConvenio);

        printf("\nConvenio registrado: %d\n",
               paciente.dados.numeroConvenio);

    } else if (paciente.tipoDado == 2) {

        printf("Observacao medica: ");
        fgets(paciente.dados.observacao,
              sizeof(paciente.dados.observacao),
              stdin);

        paciente.dados.observacao[
            strcspn(paciente.dados.observacao, "\n")
        ] = '\0';

        printf("\nObservacao registrada: %s\n",
               paciente.dados.observacao);

    } else {
        printf("Opcao invalida!\n");
    }

    return 0;
}
