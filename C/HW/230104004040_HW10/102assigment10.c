#include <stdio.h>
#include <string.h>

/* Registers */
char A[9];
char B[9];

/* Instruction Register (IR) */
char IR[24];

/* Memory */
#define MEMORY_SIZE 256
char memory[MEMORY_SIZE][9];

/* Instruction Structure */
typedef struct {
    char opcode[9];
    char operand1[5];
    char operand2[5];
} ParsedInstruction;

/* 
 * Initialize Memory and Registers 
 * This function initializes the memory and registers A and B to all zeros.
 */
void initializeMemoryAndRegisters() {
    /* Initialize register A */
    int i , j;
    for (i = 0; i < 9; i++) {
        A[i] = '0';
    }
    A[9] = '\0';

    /* Initialize register B */
    for (i = 0; i < 9; i++) {
        B[i] = '0';
    }
    B[9] = '\0';

    /* Initialize memory */
    for (i = 0; i < MEMORY_SIZE; i++) {
        for (j = 0; j < 9; j++) {
            memory[i][j] = '0';
        }
        memory[i][9] = '\0';
    }
}

/* 
 * Convert Decimal to Binary 
 * This function converts a decimal number to an 8-bit binary string.
 */
void int_to_binary(int decimal_number, char binary_number[9]) {
    int i;
    for (i = 7; i >= 0; i--) {
        binary_number[i] = (decimal_number % 2) + '0';
        decimal_number /= 2;
    }
    binary_number[8] = '\0'; /* Null terminator */
}

/* 
 * Convert Binary to Decimal 
 * This function converts an 8-bit binary string to a decimal number.
 */
int int_to_decimal(const char binary_number[9]) {
    int decimal_number = 0;
    int i;
    int base = 1; /* 2^0 */

    /* Start from the rightmost bit and move left */
    for (i = 7; i >= 0; i--) {
        if (binary_number[i] == '1') {
            decimal_number += base;
        }
        base *= 2; /* Increment the base (2^0, 2^1, 2^2, ...) */
    }

    return decimal_number;
}


/* 
 * Read Assembly File 
 * This function reads an assembly file and parses its contents into an array of ParsedInstruction structures.
 */
void readAssemblyFile(char *filename, ParsedInstruction *program, int *programSize) {
    FILE *file = fopen(filename, "r");
    if (!file) {
        printf("Error opening file!\n");
        return;
    }

    char line[100];
    int i = 0;
    while (fgets(line, sizeof(line), file)) {
        /* Initialize the operands with empty strings */
        strcpy(program[i].operand1, "");
        strcpy(program[i].operand2, "");

        /* Adjusted sscanf to match the input format */
        sscanf(line, "%8s %4s %4s", program[i].opcode, program[i].operand1, program[i].operand2);

        /* Remove newline characters if present */
        program[i].opcode[strcspn(program[i].opcode, "\n")] = '\0';
        program[i].operand1[strcspn(program[i].operand1, "\n")] = '\0';
        program[i].operand2[strcspn(program[i].operand2, "\n")] = '\0';

        i++;
    }
    *programSize = i;
    fclose(file);
}

int main() {
    ParsedInstruction program[100];
    int programSize = 0;
    char filename[100];
    int continue_execution = 1;
    strcpy(memory[100], "00000101");
    strcpy(memory[101], "00000110");

    while (continue_execution) {
        printf("Enter the filename (type '0' to exit): ");
        scanf("%s", filename);

        initializeMemoryAndRegisters();
        readAssemblyFile(filename, program, &programSize);

        /* Start the simulation */
        int PC = 0;
        while (PC < programSize) {
            strcpy(IR, program[PC].opcode);
            strcat(IR, program[PC].operand1);
            strcat(IR, program[PC].operand2);
            PC++;
        }

        printf("Do you want to execute another assembly code? Press (1) for yes, Press (0) for exit: ");
        scanf("%d", &continue_execution);
    }

    return 0;
}
