#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <time.h>

/* Definition of the card structure */
struct card {
    const char *face;  /* Face value of the card (e.g., Ace, Deuce, etc.) */
    const char *suit;  /* Suit of the card (e.g., Hearts, Diamonds, etc.) */
};

/* Hospital struct definition */
typedef struct {
    char* name;            /* Hospital name */
    char citiesServed[4];  /* Cities served by the hospital */
} Hospital;

/* Function prototypes */
void shuffle(struct card *deck, int n);
void part1();
void part2();
void part3();

int main() {
    int choice;

while(1){
    printf("\nSelect the part to execute:\n");
    printf("1. Smart City Navigation\n");
    printf("2. Sustainable Health Services\n");
    printf("3. Virtual Card Game Mixer\n");
    printf("4. Exit\n");
    printf("Enter your choice (1, 2, 3 or 4): ");
    scanf("%d", &choice);

    switch (choice) {
        case 1:
            part1();
            break;
        case 2:
            part2();
            break;
        case 3:
            part3();
            break;
        case 4:
            printf("Exiting Program..!\n");
            return 0;
        default:
            printf("Invalid choice.\n");
        }
    }

    return 0;
}

/* Recursive Function to find number of the possible paths */
int numPathsHome(int street, int avenue) {
        /* Base case: if the robot is at the destination */
        if (street == 1 && avenue == 1) {
            return 1;
        }
        /* Recursive case: move left (decrease avenue) or move down (decrease street) */
        if (street == 1) {
            return numPathsHome(street, avenue - 1);
        }
        if (avenue == 1) {
            return numPathsHome(street - 1, avenue);
        }
        return numPathsHome(street - 1, avenue) + numPathsHome(street, avenue - 1);
    }

/* Part 1: Smart City Navigation */
void part1() {
    

    int street, avenue;
    printf("Enter the starting street number: ");
    scanf("%d", &street);
    printf("Enter the starting avenue number: ");
    scanf("%d", &avenue);

    int paths = numPathsHome(street, avenue);
    printf("Number of paths to home: %d\n", paths);
}

/* Part 2: Sustainable Health Services */
int coversAllCities(char requiredCities[], char citiesCovered[]) {
    int i;
    for (i = 0; i < strlen(requiredCities); i++) { /* Loop through each required city */
        if (strchr(citiesCovered, requiredCities[i]) == NULL) { /* Check if city is covered */
            return 0; /* If any city is not covered, return 0 */
        }
    }
    return 1; /* If all cities are covered, return 1 */
}

void printHospitals(Hospital array[], int indices[], int size) {
    int i;
    for (i = 0; i < size; i++) { /* Loop through the selected hospitals */
        printf("%s helped cities: %s\n", array[indices[i]].name, array[indices[i]].citiesServed);
    }
}

int constructHospitals(Hospital array[], int input, char requiredCities[], int start, int indices[], int size) {
    int i;
    if (size == input) {  /* Base case: if the number of selected hospitals equals the input */
        char combinedCities[100] = "";  /* String to hold combined cities served by selected hospitals */
        for (i = 0; i < size; i++) {  /* Combine cities served by selected hospitals */
            strcat(combinedCities, array[indices[i]].citiesServed);
        }
        if (coversAllCities(requiredCities, combinedCities)) {  /* Check if all required cities are covered */
            printHospitals(array, indices, size);  /* Print the selected hospitals */
            return 1;  /* Return 1 if all cities are covered */
        }
        return 0;  /* Return 0 if not all cities are covered */
    }

    for (i = start; i < 4; i++) {  /* Loop through hospitals to create combinations */
        indices[size] = i;  /* Add hospital index to the list of selected hospitals */
        if (constructHospitals(array, input, requiredCities, i + 1, indices, size + 1)) {  /* Recursive call */
            return 1;  /* Return 1 if a valid combination is found */
        }
    }
    return 0;  /* Return 0 if no valid combination is found */
}

void part2() {
    Hospital hospital[4];  /* Array of hospitals */
    int userinput;  /* Maximum number of hospitals that can be constructed */
    int i;

    /* Initializing hospitals with names and cities served */
    hospital[0].name = "Hospital1";
    hospital[1].name = "Hospital2";
    hospital[2].name = "Hospital3";
    hospital[3].name = "Hospital4";

    strcpy(hospital[0].citiesServed, "ABC");
    strcpy(hospital[1].citiesServed, "ACD");
    strcpy(hospital[2].citiesServed, "BF");
    strcpy(hospital[3].citiesServed, "CEF");

    /* Print the hospitals and the cities they serve */
    for (i = 0; i < 4; i++) {
        printf("Hospital Name: %s, Cities Served: %s\n", hospital[i].name, hospital[i].citiesServed);
    }

    /* Get user input for the maximum number of hospitals that can be constructed */
    printf("Enter the maximum number of hospitals that can be constructed: ");
    scanf("%d", &userinput);

    char requiredCities[] = "ABCDEF";  /* All required cities */
    int indices[4];  /* Array to hold indices of selected hospitals */
    if (constructHospitals(hospital, userinput, requiredCities, 0, indices, 0) == 0) {  /* Check if all cities can be covered */
        printf("It is not possible to cover all cities with %d hospitals.\n", userinput);
    }
}

/* Part 3: Virtual Card Game Mixer */
void shuffle(struct card *deck, int n) {
    int i, j;
    struct card temp;
    /* Fisher-Yates shuffle algorithm */
    for (i = n - 1; i > 0; i--) {
        j = rand() % (i + 1);  /* Generate a random index */
        /* Swap the cards at indices i and j */
        temp = deck[i];
        deck[i] = deck[j];
        deck[j] = temp;
    }
}

void part3() {
    /* Array of card face values */
    const char *faces[] = {"Ace", "Deuce", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine", "Ten", "Jack", "Queen", "King"};
    /* Array of card suits */
    const char *suits[] = {"Hearts", "Diamonds", "Clubs", "Spades"};

    /* Array to hold the deck of 52 cards */
    struct card deck[52];
    int i, j;

    /* Initialize the deck with face values and suits */
    for (i = 0; i < 4; i++) {  /* Loop through each suit */
        for (j = 0; j < 13; j++) {  /* Loop through each face value */
            deck[i * 13 + j].face = faces[j];  /* Assign face value */
            deck[i * 13 + j].suit = suits[i];  /* Assign suit */
        }
    }

    /* Seed the random number generator with the current time */
    srand(time(NULL));

    /* Shuffle the deck */
    shuffle(deck, 52);

    /* Print the shuffled deck */
    for (i = 0; i < 52; i++) {
        if (i % 2 == 0) { /* Add a newline every two cards for better readability */
            printf("\n");
        }
        printf("%15s of %-10s", deck[i].face, deck[i].suit);  /* Print the face value and suit of the card */
    }
}
