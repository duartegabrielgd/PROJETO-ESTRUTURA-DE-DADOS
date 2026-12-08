
#include <stdio.h>
#include <stdlib.h>
#include <string.h>

typedef struct {
    int id;
    char nome[50];
    int idade;
} Paciente;

int main() {

    int capacidade = 2;
    int quantidade = 0;

    // Reserva memória para dois pacientes
    Paciente *pacientes = malloc(capacidade * sizeof(Paciente));

    if (pacientes == NULL) {
        printf("Erro ao alocar memoria!\n");
        return 1;
    }

    // Primeiro paciente
    pacientes[quantidade].id = 1;
    strcpy(pacientes[quantidade].nome, "Gabriel");
    pacientes[quantidade].idade = 18;
    quantidade++;

    // Segundo paciente
    pacientes[quantidade].id = 2;
    strcpy(pacientes[quantidade].nome, "Eduardo");
    pacientes[quantidade].idade = 20;
    quantidade++;

    printf("--- PACIENTES CADASTRADOS ---\n");

    for (int i = 0; i < quantidade; i++) {
        printf("ID: %d | Nome: %s | Idade: %d\n",
               pacientes[i].id,
               pacientes[i].nome,
               pacientes[i].idade);
    }

    // Aumenta a capacidade da memória
    capacidade = 4;

    Paciente *temporario = realloc(
        pacientes,
        capacidade * sizeof(Paciente)
    );

    if (temporario == NULL) {
        printf("Erro ao aumentar memoria!\n");
        free(pacientes);
        return 1;
    }

    pacientes = temporario;

    printf("\nMemoria aumentada para %d pacientes!\n", capacidade);

    // Libera a memória reservada
    free(pacientes);

    printf("Memoria liberada com sucesso!\n");

    return 0;
}
