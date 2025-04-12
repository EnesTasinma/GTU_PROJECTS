#include <stdio.h>
#include <string.h>

#define MAX_ROW_COUNT 50  /* Maximum row count */
#define MAX_COL_COUNT 50  /* Maximum column count */

/* Searches for pattern P1 in the rows */
void search_p1(char strs[MAX_ROW_COUNT][MAX_COL_COUNT], int num_rows, int matches[][2], int *num_matches) {
    const char *pattern = "***++++***++++***";  /* The pattern to search for */
    *num_matches = 0;  /* Initialize the match count */

    /* Search each row for the pattern */
    int row;  /* Variable for loop iteration over rows */
    for (row = 0; row < num_rows; row++) {
        char *pos = strstr(strs[row], pattern);  /* Find the pattern in the row */
        if (pos) {  /* If the pattern is found */
            int col = pos - strs[row];  /* Get the starting column index */
            matches[*num_matches][0] = row;  /* Store the row index */
            matches[*num_matches][1] = col;  /* Store the column index */
            (*num_matches)++;  /* Increment the match count */
        }
    }
}

/* Searches for pattern P2 in the columns */
void search_p2(char strs[MAX_ROW_COUNT][MAX_COL_COUNT], int num_rows, int matches[][2], int *num_matches) {
    const char *pattern = "+*+*+";  /* The pattern to search for */
    *num_matches = 0;  /* Initialize the match count */

    /* Search each column for the pattern */
    int col;  /* Variable for loop iteration over columns */
    int row;  /* Variable for loop iteration over rows */
    int i;  /* Variable for inner loop iteration */
    for (col = 0; col < MAX_COL_COUNT - 4; col++) {  /* Adjust for pattern length */
        for (row = 0; row < num_rows - 4; row++) {
            int match = 1;  /* Flag for pattern matching */
            for (i = 0; i < 5; i++) {  /* Check the pattern */
                if (strs[row + i][col] != pattern[i]) {  /* If it doesn't match */
                    match = 0;  /* Reset the match flag */
                    break;
                }
            }
            if (match) {  /* If the pattern matches */
                matches[*num_matches][0] = row;  /* Store the row index */
                matches[*num_matches][1] = col;  /* Store the column index */
                (*num_matches)++;  /* Increment the match count */
            }
        }
    }
}

/* Searches for pattern P3 diagonally */
void search_p3(char strs[MAX_ROW_COUNT][MAX_COL_COUNT], int num_rows, int matches[][2], int *num_matches) {
    const char *pattern = "+**+++****+++**+";  /* The pattern to search for */
    *num_matches = 0;  /* Initialize the match count */
    int length = strlen(pattern);

    /* Search for the diagonal pattern */
    int row;  /* Variable for loop iteration over rows */
    int col;  /* Variable for loop iteration over columns */
    int i;  /* Variable for inner loop iteration */
    for (row = 0; row < num_rows; row++) {  /* Adjust for pattern length */
        for (col = 0; col < MAX_COL_COUNT; col++) {
            int match = 1;  /* Flag for pattern matching */
            for (i = 0; i < length; i++) {  /* Check the pattern */
                if (strs[row + i][col + i] != pattern[i]) {  /* If it doesn't match */
                    match = 0;  /* Reset the match flag */
                    break;
                }
            }
            if (match) {  /* If the pattern matches */
                matches[*num_matches][0] = row;  /* Store the row index */
                matches[*num_matches][1] = col;  /* Store the column index */
                (*num_matches)++;  /* Increment the match count */
            }
        }
    }
}

/* Main function for the program */
int main() {
    /* Open the input file */
    FILE *file = fopen("input2.txt", "r");
    if (file == NULL) {  /* If the file can't be opened */
        printf("File couldn't be opened!\n");
        return 1;  /* Exit with an error code */
    }

    /* Read the content of the text file */
    char strs[MAX_ROW_COUNT][MAX_COL_COUNT] = {0};  /* Initialize with zeros */
    int num_rows = 0;  /* Initialize the row count */
    while (fgets(strs[num_rows], MAX_COL_COUNT, file) && num_rows < MAX_ROW_COUNT) {  /* Read each line */
        num_rows++;  /* Increment the row count */
    }
    fclose(file);  /* Close the file */

    /* Search for pattern P1 */
    int matches_p1[MAX_ROW_COUNT][2];  /* Store matches for pattern P1 */
    int num_matches_p1 = 0;  /* Initialize the match count */
    search_p1(strs, num_rows, matches_p1, &num_matches_p1);  /* Search for pattern P1 */

    /* Print the results for pattern P1 */
    printf("P1 matches:\n");
    int i;  /* Variable for loop iteration */
    for (i = 0; i < num_matches_p1; i++) {  /* Loop through matches */
        printf("P1 @ (%d, %d)\n", matches_p1[i][0] + 1, matches_p1[i][1] + 1);  /* Print row and column indices */
    }

    /* Search for pattern P2 */
    int matches_p2[MAX_ROW_COUNT][2];  /* Store matches for pattern P2 */
    int num_matches_p2 = 0;  /* Initialize the match count */
    search_p2(strs, num_rows, matches_p2, &num_matches_p2);  /* Search for pattern P2 */

    /* Print the results for pattern P2 */
    printf("P2 matches:\n");
    for (i = 0; i < num_matches_p2; i++) {  /* Loop through matches */
        printf("P2 @ (%d, %d)\n", matches_p2[i][0] + 1, matches_p2[i][1] + 1);  /* Print row and column indices */
    }

    /* Search for pattern P3 */
    int matches_p3[MAX_ROW_COUNT][2];  /* Store matches for pattern P3 */
    int num_matches_p3 = 0;  /* Initialize the match count */
    search_p3(strs, num_rows, matches_p3, &num_matches_p3);  /* Search for pattern P3 */

    /* Print the results for pattern P3 */
    printf("P3 matches:\n");
    for (i = 0; i < num_matches_p3; i++) {  /* Loop through matches */
        printf("P3 @ (%d, %d)\n", matches_p3[i][0] + 1, matches_p3[i][1] + 1);  /* Print row and column indices */
    }

    return 0;  /* End of the program */
}
