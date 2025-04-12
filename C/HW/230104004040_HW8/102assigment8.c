#include <stdio.h>  /* Standard input/output library for basic functions */
#include <string.h>  /* Library for string manipulations */

/* Define maximums for a three-dimensional array */
#define MAX_ROWS 30  /* Maximum number of rows */
#define MAX_COLS 10  /* Maximum number of columns */
#define MAX_COL_LENGTH 20  /* Maximum length for each column */

/* Function to print sorted array */
void printSortedArray(char data[MAX_ROWS][MAX_COLS][MAX_COL_LENGTH], int num_rows) {
    int i, j;  /* Declare loop variables outside the loop */
    printf(" Name                  Surname              Age                  Branch              Branch\n");
    /* Iterate through each row to print the data */
    for (i = 0; i < num_rows; i++) {
        for (j = 0; j < MAX_COLS; j++) {
            if (strlen(data[i][j]) > 0) {  /* If there's data in this column */
                printf("%-20s", data[i][j]);  /* Print with proper alignment */
            }
        }
        printf("\n");  /* New line after each row */
    }
}

/* Function to convert strings to integers */
int custom_atoi(const char *str) {
    int result = 0;  /* Variable to hold the converted integer */
    /* Iterate through each character in the string */
    while (*str) {
        /* If the character is a digit, convert it to an integer */
        if (*str >= '0' && *str <= '9') {
            result = result * 10 + (*str - '0');  /* Build the integer */
        }
        str++;  /* Move to the next character */
    }
    return result;  /* Return the final integer value */
}

/* Function to sort people by age using Bubble Sort */
void sort_people_by_age(char data[MAX_ROWS][MAX_COLS][MAX_COL_LENGTH], int num_rows) {
    int i, j, k;  /* Declare variables outside the loop to comply with ANSI */
    char temp[MAX_COL_LENGTH];  /* Temporary variable for swapping */

    /* Perform Bubble Sort to order rows by age */
    for (i = 0; i < num_rows - 1; i++) {
        for (j = 0; j < num_rows - i - 1; j++) {
            int age1 = custom_atoi(data[j][2]);  /* Convert the age from the 3rd column */
            int age2 = custom_atoi(data[j + 1][2]);
            /* If the age in the first row is greater, swap the rows */
            if (age1 > age2) {
                /* Swap entire rows by iterating through all columns */
                for (k = 0; k < MAX_COLS; k++) {
                    strncpy(temp, data[j][k], MAX_COL_LENGTH);  /* Copy data to temp */
                    strncpy(data[j][k], data[j + 1][k], MAX_COL_LENGTH);  /* Swap rows */
                    strncpy(data[j + 1][k], temp, MAX_COL_LENGTH);  /* Complete the swap */
                }
            }
        }
    }
}

/* Function to sort by a specific column (e.g., branch) */
void sort_by_branch(char data[MAX_ROWS][MAX_COLS][MAX_COL_LENGTH], int num_rows, int column) {
    int i, j, k;  /* Declare variables outside the loop to comply with ANSI */
    char temp[MAX_COL_LENGTH];  /* Temporary variable for swapping */

    /* Bubble Sort to sort the rows alphabetically by the specified column */
    for (i = 0; i < num_rows - 1; i++) {
        for (j = 0; j < num_rows - i - 1; j++) {
            if (strncmp(data[j][column], data[j + 1][column], 4) > 0) {  /* Compare strings */
                /* If the first is lexicographically greater, swap the rows */
                for (k = 0; k < MAX_COLS; k++) {
                    /* Swap the data in the same way as before */
                    strncpy(temp, data[j][k], MAX_COL_LENGTH - 1);
                    temp[MAX_COL_LENGTH - 1] = '\0';  /* Ensure null-termination */
                    strncpy(data[j][k], data[j + 1][k], MAX_COL_LENGTH - 1);
                    data[j][k][MAX_COL_LENGTH - 1] = '\0';
                    strncpy(data[j + 1][k], temp, MAX_COL_LENGTH - 1);
                    data[j + 1][k][MAX_COL_LENGTH - 1] = '\0';
                }
            }
        }
    }
}

/* Function to filter and display people by a specific branch */
void filter_people_by_branch(char data[MAX_ROWS][MAX_COLS][MAX_COL_LENGTH], int num_rows, const char *branch) {
    int i, j, k;  /* Declare loop variables outside the loop */
    int found;  /* To check if branch is found */
    printf("People with the branch containing '%s':\n\n", branch);
    printf(" Name                  Surname              Age                  Branch              Branch\n");

    /* Iterate through each row to find those with the specified branch */
    for (i = 0; i < num_rows; i++) {
        found = 0;  /* Reset the flag for each row */
        /* Check all branch columns for the specified substring */
        for (j = 3; j < MAX_COLS; j++) {
            if (strlen(data[i][j]) > 0 && strstr(data[i][j], branch) != NULL) {  /* Check for substring */
                found = 1;  /* If found, set flag and break */
                break;
            }
        }

        if (found) {
            /* If the branch is found, print the entire row's information */
            printf("%-20s %-20s %-20s", data[i][0], data[i][1], data[i][2]);  /* Print name, surname, and age */
            /* Print all branches for the current person */
            for (k = 3; k < MAX_COLS; k++) {
                if (strlen(data[i][k]) > 0) {  /* If there's valid data */
                    printf(" %-20s", data[i][k]);  /* Proper alignment */
                }
            }
            printf("\n");
        }
    }
}

/* Function to filter and display computer scientists who are not mathematicians */
void filter_people_by_profession(char data[MAX_ROWS][MAX_COLS][MAX_COL_LENGTH], int num_rows) {
    int i, j, k;  /* Declare loop variables outside the loop */
    int is_computer_scientist, is_mathematician;  /* Flags for checking professions */

    printf("Computer scientists who are not mathematicians:\n");

    /* Iterate through each row */
    for (i = 0; i < num_rows; i++) {
        is_computer_scientist = 0;  /* Reset the flag for each row */
        is_mathematician = 0;  /* Reset the flag for each row */

        /* Check each branch to see if it's a computer scientist or mathematician */
        for (j = 3; j < MAX_COLS; j++) {
            if (strlen(data[i][j]) > 0) {  /* If there's valid data */
                if (strstr(data[i][j], "COMPUTER SCIENCE") != NULL) {  /* Found computer science */
                    is_computer_scientist = 1;  /* Set flag */
                }
                if (strstr(data[i][j], "MATHEMATICS") != NULL) {  /* Found mathematics */
                    is_mathematician = 1;  /* Set flag */
                }
            }
        }

        /* If it's a computer scientist but not a mathematician, print the information */
        if (is_computer_scientist && !is_mathematician) {
            printf("%-20s %-20s %-20s", data[i][0], data[i][1], data[i][2]);  /* Name, surname, and age */
            /* Print all branches for the current person */
            for (k = 3; k < MAX_COLS; k++) {
                if (strlen(data[i][k]) > 0) {  /* If there's valid data */
                    printf("%-20s", data[i][k]);  /* Proper alignment */
                }
            }
            printf("\n");
        }
    }
}

/* Main function to demonstrate various operations on the data */
int main() {
    FILE *file;  /* Declare the file pointer outside the loop */
    char line[200];  /* Buffer to read each line from the file */
    char data[MAX_ROWS][MAX_COLS][MAX_COL_LENGTH] = {0};  /* 3D array initialized to zeros */
    int row, col;  /* Declare counters outside the loop */

    row = 0;  /* Initialize row counter */

    /* Open the file containing input data */
    file = fopen("input1.txt", "r");  /* Open in read mode */
    if (file == NULL) {  /* Check if file opening failed */
        fprintf(stderr, "Failed to open file.\n");  /* Print error message */
        return 1;  /* Return non-zero to indicate error */
    }

    /* Read the file line by line */
    while (fgets(line, sizeof(line), file) != NULL && row < MAX_ROWS) {  /* While not end of file */
        col = 0;  /* Reset the column counter */
        char *token = strtok(line, ",");  /* Split line by commas into tokens */
        while (token != NULL && col < MAX_COLS) {  /* While there are more tokens and columns available */
            strncpy(data[row][col], token, MAX_COL_LENGTH - 1);  /* Copy token into data array */
            data[row][col][MAX_COL_LENGTH - 1] = '\0';  /* Ensure null-termination */
            token = strtok(NULL, ",");  /* Get the next token */
            col++;  /* Move to the next column */
        }
        row++;  /* Increment row counter */
    }

    fclose(file);  /* Close the file after reading */


    /* Print the parsed data in a formatted way */
    printf(" Name                  Surname              Age                  Branch              Branch\n");
    for (int i = 0; i < row; i++) {  /* Iterate through each row */
        for (int j = 0; j < MAX_COLS; j++) {  /* Iterate through each column */
            if (strlen(data[i][j]) > 0) {  /* If there's data in this column */
                printf("%-20s", data[i][j]);  /* Print with proper alignment */
            }
        }
        printf("\n");  /* New line after each row */
    }

    /* Branch to hold user input for filtering */
    char branch[MAX_COL_LENGTH];  /* Declare branch variable outside the loop */
    
    int user_choice;  /* Variable to store the user's menu choice */
    printf("\n");

    /* Loop for the menu until the user decides to exit */
    do {
        printf("**********************************\n");
        printf("          Menu                   \n");
        printf("**********************************\n");
        printf("1. Sort and display all individuals by age\n");
        printf("2. Sort and display individuals in the branch by age\n");
        printf("3. Show individuals with the branch\n");
        printf("4. Show computer scientists who are not mathematicians\n");
        printf("5. Exit\n");
        printf("Choice: ");  /* Prompt user for choice */
        scanf("%d", &user_choice);  /* Read the user choice */

        /* Switch-case to handle user choices */
        switch (user_choice) {
            case 1:  /* Sort by age */
                sort_people_by_age(data, row);  /* Sort by age */
                printSortedArray(data, row);  /* Print the sorted array */
                break;

            case 2:  /* Sort by age and branch */
                sort_people_by_age(data, row);  /* Sort by age */
                sort_by_branch(data, row, 3);  /* Sort by branch */
                printSortedArray(data, row);  /* Print the sorted data */
                break;

            case 3:  /* Filter by branch */
                printf("Enter branch to filter by: ");  /* Prompt user for input */
                scanf("%s", branch);  /* Get the user's input */
                filter_people_by_branch(data, row, branch);  /* Filter and display */
                break;

            case 4:  /* Display computer scientists who are not mathematicians */
                filter_people_by_profession(data, row);  /* Filter and display */
                break;

            case 5:  /* Exit the program */
                printf("Exiting... See you next time!\n");  /* Exit message */
                break;

            default:  /* If user entered an invalid option */
                printf("Invalid choice. Try again!\n");  /* Error message */
                break;
        }

    } while (user_choice != 5);  /* Continue until the user chooses to exit */
    
    return 0;  /* Return zero to indicate successful execution */
}
