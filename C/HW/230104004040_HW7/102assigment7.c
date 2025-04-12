#include <stdio.h>

/* Constants: board dimensions */
#define board_Row 2
#define board_Colm 7

/* Function prototypes */
void initialize_Game(int arr[][board_Colm], int n);
void printBoard(int arr[][board_Colm]);
int isFinish(int arr[][board_Colm]);
int move(int arr[][board_Colm], int cup, int whosturn);
void playGame(int arr[][board_Colm]);

int main(){
    /* Game board */
    int board[board_Row][board_Colm];
    /* Start the game */
    initialize_Game(board, 1);
    /* Print the board */
    printBoard(board);
    /* Start the game */
    playGame(board);

    return 0;
}

/* Function to initialize the game board */
void initialize_Game(int arr[][board_Colm], int n){
    /* Initial setup of the board, placing n stones in each of the first six pits for each player */
    int i;
    for(i = 0; i < board_Colm - 1; i++){
        arr[0][i] = n;
        arr[1][i] = n;
    }
    /* Clear the last columns (representing the players' stores) */
    arr[0][6] = 0;
    arr[1][6] = 0;
    return;
}

/* Function to print the board */
void printBoard(int arr[][board_Colm]){
    /* Board drawing */
    printf("+-----+----+----+----+----+----+----+-----+\n");
    printf("|     | %2d | %2d | %2d | %2d | %2d | %2d |     |\n",
           arr[0][5], arr[0][4], arr[0][3], arr[0][2], arr[0][1], arr[0][0]);
    printf("| %2d  |----+----+----+----+----+----| %2d  |\n", arr[0][6], arr[1][6]);
    printf("|     | %2d | %2d | %2d | %2d | %2d | %2d |     |\n",
           arr[1][0], arr[1][1], arr[1][2], arr[1][3], arr[1][4], arr[1][5]);
    printf("+-----+----+----+----+----+----+----+-----+\n");
    return;
}

/* Function to play the game */
void playGame(int arr[][board_Colm]){
    /* Variable to keep track of the current player (1: Human, 0: Computer) */
    int current_Player = 1;
    /* Continue the game until it's finished */
    while(!isFinish(arr)){
        int chosen_cup;

        /* Is the current player human? */
        if(current_Player){
            /* Take the move of the human player until a valid move is made */
            while(1){
                printf("Please Enter Your Move(0-5):");
                scanf("%d", &chosen_cup);
                if(chosen_cup > 5 || chosen_cup < 0) printf("Invalid choice!\n");
                else if(arr[current_Player][chosen_cup] == 0) printf("Invalid choice! This Cup is Empty!\n");
                else break;
            }
        }
        /* Is the current player computer? */
        if(current_Player == 0){
            /* Computer's move */
            while(1){
                printf("This is Computer's Turn! Please Wait!");
                /* Find the pit with the maximum stones for the computer */
                int max_stone_for_pc = 0, column_of_max_stone = 0;
                int i;
                for(i = 0; i < 6; i++){
                    if(arr[current_Player][i] >= max_stone_for_pc){
                        max_stone_for_pc = arr[current_Player][i];
                        column_of_max_stone = i;
                    }
                }
                chosen_cup = column_of_max_stone;
                printf("Computer Choice is: %d\n", chosen_cup);
                break;
            }
        }

        /* Make the move and update the current player */
        current_Player = move(arr, chosen_cup, current_Player);
    }
    /* When the game is over, announce the result */
    printf("\n\nGAME IS OVER!\n");
    if(arr[1][6] > arr[0][6]) printf("Congratulations! You Won!\n");
    if(arr[1][6] < arr[0][6]) printf("Computer Won! Next will be better!\n");
    if(arr[1][6] == arr[0][6]) printf("It's Great! Friendship Won!\n");
}

/* Function to move the stones */
int move(int arr[][board_Colm], int cup, int whosturn){
    /* Determine the current row of the player */
    int current_row = whosturn;
    /* Number of stones in the selected pit */
    int number_of_stones = arr[current_row][cup];
    /* Empty the selected pit */
    arr[current_row][cup] = 0;
    /* Move the stones until they are finished */
    while(number_of_stones > 0){
        cup++;
        /* If not reached the last pit, place the stone */
        if(cup != 6){            
            arr[current_row][cup]++;
            number_of_stones--;
        }
        /* If reached the last pit */
        if(cup == 6){
            /* If the last pit is reached by the human player, leave a stone and change the turn */
            if(current_row == whosturn){
                arr[current_row][cup]++;
                number_of_stones--;
                if(number_of_stones == 0){
                    printBoard(arr);
                    return whosturn;
                }
            }
            /* If the last pit is reached by the computer, change the turn and leave a stone */
            current_row = 1 - current_row;
            cup = 0;
            arr[current_row][cup]++;
            number_of_stones--;
        }
        /* When the stones are finished, reprint the board and change the turn if necessary */
        if(number_of_stones == 0){
            printBoard(arr);
            if(arr[current_row][cup] == 1){
                whosturn = 1 - whosturn;
            }
            else{
                number_of_stones = arr[current_row][cup];
                arr[current_row][cup] = 0;
            }
        }
    }
    return whosturn;
}

/* Function to check if the game is finished */
int isFinish(int arr[][board_Colm]){
    /* Check all pits of both players */
    int checkPC = 0, checkPLAYER = 0;
    int i, j;
    for(i = 0; i < 6; i++){
        if(arr[0][i] == 0) checkPC++;
        if(arr[1][i] == 0) checkPLAYER++;
    }
    /* If all pits of one player are empty, the game is finished */
    if(checkPC == 6 || checkPLAYER == 6) return 1;
    else return 0;
}
