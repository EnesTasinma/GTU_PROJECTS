#include <stdio.h>
#include <stdlib.h>
#include <string.h>

/* Constants for max forest/map dimensions and number of flowers */
#define MAX_SIZE 100
#define MAX_FLOWER 100

/* Struct representing the forest and all the flowers within it */
typedef struct {
    char map[MAX_SIZE][MAX_SIZE];   /* Forest map as a grid */
    int width;                      /* Width of the forest */
    int height;                     /* Height of the forest */
    int flower_x[MAX_FLOWER];       /* Array holding x-coordinates of all flowers */
    int flower_y[MAX_FLOWER];       /* Array holding y-coordinates of all flowers */
} Forest;

/* Struct representing the botanist and their attributes */
typedef struct {
    int coord_x;              /* X-coordinate of the botanist on the forest map */
    int coord_y;              /* Y-coordinate of the botanist on the forest map */
    int water_bottle_size;    /* Remaining water available to the botanist */
} Botanist;

/* Function prototypes */
int init_game(Forest *forest, Botanist *botanist);
void display_forest(Forest *forest, Botanist *botanist);
void search(int flower, Forest *forest, Botanist *botanist, int *founded_flower_counter);
void save_last_state(Forest *forest, Botanist *botanist);

/* Recursive function to control the botanist's movement in search of flowers */
void search(int flower, Forest *forest, Botanist *botanist, int *founded_flower_counter) {
    
    display_forest(forest, botanist);

    /* Base case: if no flowers remain, display the forest and exit */
    if (flower == 0) {
        printf("Congratulations! You found all rare flowers.\n");
        save_last_state(forest, botanist);
        return;
    }

    /* Prompt for movement */
    char move;
    printf("Enter Your Move To Search Flower (d=right, a=left, w=up, s=down): ");
    scanf(" %c", &move);

    /* Calculate new coordinates */
    int new_x = botanist->coord_x;
    int new_y = botanist->coord_y;

    switch (move) {
        case 'd':
            new_y = botanist->coord_y + 2; /* Move right by 2 columns */
            break;
        case 'a':
            new_y = botanist->coord_y - 2; /* Move left by 2 columns */
            break;
        case 'w':
            new_x = botanist->coord_x - 1; /* Move up by 1 row */
            break;
        case 's':
            new_x = botanist->coord_x + 1; /* Move down by 1 row */
            break;
        default:
            printf("Invalid move! Try again.\n");


            search(flower, forest, botanist, founded_flower_counter);
            return;
    }

    /* Check for map boundaries */
    if (new_x < 0 || new_x >= forest->height || new_y < 0 || new_y >= forest->width * 2) {
        printf("Don't go over the borders! Try again.\n");
        search(flower, forest, botanist, founded_flower_counter);
        return;
    }

    /* Check for flower ('X') or empty space */
    char destination = forest->map[new_x][new_y];
    if (destination == 'X') {
        botanist->water_bottle_size--;
        flower--;
        (*founded_flower_counter)++;
        printf("I've found it!\n");
    } else if (destination != ' ') {
        printf("You can not pass through trees! Try again.\n");
        search(flower, forest, botanist, founded_flower_counter);
        return;
    }

    /* Update the map and botanist position */
    forest->map[botanist->coord_x][botanist->coord_y] = ' ';
    forest->map[new_x][new_y] = 'B';
    botanist->coord_x = new_x;
    botanist->coord_y = new_y;

    search(flower, forest, botanist, founded_flower_counter);
}

/* Initialize forest and botanist data by reading from a file */
int init_game(Forest *forest, Botanist *botanist) {
    FILE *file_pointer = fopen("init.txt", "r");
    if (file_pointer == NULL) {
        printf("File Couldn't Be Opened!\n");
        return 1;
    }

    int flower = 0;
    char character;

    fscanf(file_pointer, "%d,%d", &forest->height, &forest->width);
    fscanf(file_pointer, "%d,%d,%d", &botanist->coord_x, &botanist->coord_y, &botanist->water_bottle_size);

    /* Skip to the map data section */
    while ((character = fgetc(file_pointer)) != EOF && character != '\n');

    /* Read the forest map */
    for (int i = 0; i < forest->height; i++) {
        fgets(forest->map[i], forest->width * 2 + 1, file_pointer);
    }

    for (int i = 0; i < forest->height; i++) {
        for (int j = 0; j < forest->width * 2; j++) {
            if (forest->map[i][j] == 'X') {
                forest->flower_x[flower] = i;
                forest->flower_y[flower] = j;
                flower++;
            }
        }
    }
    forest->flower_x[flower] = -1;

    fclose(file_pointer);
    return flower;
}

/* Display the current state of the forest */
void display_forest(Forest *forest, Botanist *botanist) {
    
    int i, j;

    for (i = 0; i < forest->height; i++) {
        printf("%s", forest->map[i]);
    }
    i = 0;
    int flower = 0;
    /* Count the number of remaining flowers in the forest */
    while (forest->flower_x[i] != -1)
    {
        i++;
    }
    for (i = 0; i < forest->height; i++)
    {
        for (j = 0; j < forest->width * 2; j++)
        {
            if (forest->map[i][j] == 'X')
            {
                flower++;
            }
        }
    }

    printf("\nRemaining Flower Number: %d\n", flower);
    printf("Botanist coordinates: (%d, %d)\n", botanist->coord_x, botanist->coord_y / 2);
    printf("Water bottle size: %d\n", botanist->water_bottle_size);
}

/* Save the last state of the forest to a file */
void save_last_state(Forest *forest, Botanist *botanist) {
    FILE *file_pointer = fopen("last_location.txt", "w");
    if (file_pointer == NULL) {
        printf("File Couldn't Be Opened!\n");
        return;
    }

    for (int i = 0; i < forest-> height; i++) {
        fprintf(file_pointer, "%s", forest->map[i]);
    }

    int flower_count = 0;
    for (int i = 0; forest->flower_x[i] != -1; i++) {
        flower_count++;
    }

    fprintf(file_pointer, "\nThe Number of Flowers: %d\n", flower_count);
    fprintf(file_pointer, "Botanist coordinates: (%d, %d)\n", botanist->coord_x, botanist->coord_y / 2);
    fprintf(file_pointer, "Water bottle size: %d\n", botanist->water_bottle_size);

    fclose(file_pointer);
}

int main() {
    Forest forest;     /* Forest data structure */
    Botanist botanist; /* Botanist data structure */

    /* Initialize the game by loading forest data and botanist position */
    int flower = init_game(&forest, &botanist);

    /* Initialize the counter variable to track the number of flowers collected */
    int counter = 0;

    /* Begin the flower search starting with the total count */
    search(flower, &forest, &botanist, &counter);

    /* Print the collected flower count */
    printf("Collected Flower Number: %d\n", counter);

    return 0;
}