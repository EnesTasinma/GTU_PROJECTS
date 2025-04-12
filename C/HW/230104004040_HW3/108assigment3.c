#include <stdio.h>
#include <stdlib.h>
#include <time.h>

#define MAP_SIZE 16

int flag = 0;           /*For Points*/
int flag_2 = 0;
int tpx=1000, tpy=1000;         /*It means temporary position x and y for handle when we on wall*/
int px = 0, py = 0;;            /*It means position x and y for next move*/         
int ppx = 0, ppy = 0;           /*It means previos position x and y to compare new position*/
int Total=0;                    /*Variable for Total ECTS*/
int Total_moves=0;              /*Total Move counter*/

void wallMaker(char map[]) {
    int squareSize1 = 9;        /*It means First wall 9x9*/
    int squareSize2 = 5;        /*It means Second wall 5x5*/
    int i,j;
    int startRow1 = ((MAP_SIZE - squareSize1) / 2) + 1;         /*To find where walls are start from*/
    int startCol1 = ((MAP_SIZE - squareSize1) / 2) + 1;         
    for (i = startRow1; i < startRow1 + squareSize1; i++) {     /*With loop adding Walls according to Conditions*/
        for (j = startCol1; j < startCol1 + squareSize1; j++) {
            if (i == startRow1 || i == startRow1 + squareSize1 - 1 || j == startCol1        /*Checking Conditions*/
                || j == startCol1 + squareSize1 - 1) {
                map[i * MAP_SIZE + j] = '#';
            }
        }
    }

    int startRow2 = ((MAP_SIZE - squareSize2) / 2) + 1;         /*Same things for Second Wall*/
    int startCol2 = ((MAP_SIZE - squareSize2) / 2) + 1;
    for (i = startRow2; i < startRow2 + squareSize2; i++) {
        for (j = startCol2; j < startCol2 + squareSize2; j++) {
            if (i == startRow2 || i == startRow2 + squareSize2 - 1 || j == startCol2
                || j == startCol2 + squareSize2 - 1) {
                map[i * MAP_SIZE + j] = '#';
            }
        }
    }
}

void pointMaker(char map[]) {
    srand(time(NULL));
    int random1_3, random1_32, random1_7, random1_72;       /*It means 1s will be placed on 3x3 and 2s will be placed on 7x7 and x and y coordinates*/
    int i;
    for (i = 0; i < 4;) {                   /*Finding 1s Places on 3x3*/
        random1_3 = rand() % 3 + 1;
        random1_32 = rand() % 3 + 1;
        if (random1_3 == 2 && random1_32 == 2) continue;
        if (map[(6 + random1_3) * MAP_SIZE + (6 + random1_32)] == '.') {        /*Finding x and y coordinates for Points*/
            map[(6 + random1_3) * MAP_SIZE + (6 + random1_32)] = '1';
            i++;
        }
    }

    for (i = 0; i < 3;) {               /*Finding 2s Places on 7x7*/
        random1_7 = rand() % 7 + 1;
        random1_72 = rand() % 7 + 1;
        if (random1_7 == 2 && random1_72 == 2) continue;            /*Same things for 2s*/
        if (map[(4 + random1_7) * MAP_SIZE + (4 + random1_72)] == '.') {
            if (random1_7 == 1 || random1_7 == 1 + 7 - 1 || random1_72 == 1
                || random1_72 == 1 + 7 - 1) {
                map[(4 + random1_7) * MAP_SIZE + (4 + random1_72)] = '2';
                i++;
            }
        }
    }
}

void drawmap(char map[]) {
    int i;
    for (i = 0; i < MAP_SIZE * MAP_SIZE; i++) {             /*Drawing Map*/
        map[i] = '.';
    }

    wallMaker(map);
    pointMaker(map);
    map[(MAP_SIZE * 8) + 8] = 'P';                  /*Finding P Location*/
    map[(MAP_SIZE * MAP_SIZE) - 1] = 'X';           /*Finding X Location*/
}


void updateMap(char map[]) {
    int new_position = (MAP_SIZE * (8 + py)) + (8 + px);               /*Updating Map and P places according to user move*/
    int current_position = (MAP_SIZE * (8 + ppy)) + (8 + ppx);
    if (map[new_position] == '1') flag++;               /*İncreament flag when collect 1s and 2s*/
    else if (map[new_position] == '2') flag_2++;
    
    if(tpx == ppx && tpy == ppy) map[current_position] = '#';           /*Checking conditions if we on wall or no and where will we go*/
    else map[current_position] = '.';
    if(map[new_position] == '#'){
        tpx = px;
        tpy = py;
    }
    map[new_position] = 'P';
}

void print_board(char map[]) {
    int i;
    for (i = 0; i < MAP_SIZE * MAP_SIZE; i++) {             /*Printing Map according to wallmaker/ pointmaker / drawmap functions*/
        printf("%c ", map[i]);
        if ((i + 1) % MAP_SIZE == 0) {
            printf("\n");               /*New Line when column = 16*/
        }
    }
}

void move_player(char map[], char move){

    if(move == 'W' || move == 'w'){
            Total_moves++;
            if (flag == 4 && map[(MAP_SIZE * (8 + py - 1)) + (8 + px)] == '#' && py >= -2) {
                py--;
            }
            else if (flag_2 == 3 && map[(MAP_SIZE * (8 + py - 1)) + (8 + px)] == '#') {
                py--;
            }
            else if (map[(MAP_SIZE * (8 + py - 1)) + (8 + px)] != '#') {
                py--;
            }
            else {
                printf("Warning! You can't pass!\n");
                Total_moves--;
            }
    }
    else if(move == 'a' || move == 'A'){
            Total_moves++;
            if (flag == 4 && map[(MAP_SIZE * (8 + py)) + (8 + px - 1)] == '#' && px >= -2) {
                px--;
            }
            else if (flag_2 == 3 && map[(MAP_SIZE * (8 + py)) + (8 + px - 1)] == '#') {
                px--;
            }
            else if (map[(MAP_SIZE * (8 + py)) + (8 + px - 1)] != '#') {
                px--;
            }
            else {
                printf("Warning! You can't pass!\n");
                Total_moves--;
            }
    }
    else if(move == 's' || move == 'S'){
            Total_moves++;
            if (flag == 4 && map[(MAP_SIZE * (8 + py + 1)) + (8 + px)] == '#' && py <= 2) {
                py++;
            }
            else if (flag_2 == 3 && map[(MAP_SIZE * (8 + py + 1)) + (8 + px)] == '#') {
                py++;
            }
            else if (map[(MAP_SIZE * (8 + py + 1)) + (8 + px)] != '#') {
                py++;
            }
            else {
                printf("Warning! You can't pass!\n");
                Total_moves--;
            }
    }
    else if(move == 'd' || move == 'D'){
            Total_moves++;
            if (flag == 4 && map[(MAP_SIZE * (8 + py)) + (8 + px + 1)] == '#' && px <= 2) {
                px++;
            }
            else if (flag_2 == 3 && map[(MAP_SIZE * (8 + py)) + (8 + px + 1)] == '#') {
                px++;
            }
            else if (map[(MAP_SIZE * (8 + py)) + (8 + px + 1)] != '#') {
                px++;
            }
            else {
                printf("Warning! You can't pass!\n");
                Total_moves--;
            }
    }

}

void initialize_game(char map[]){
    while(1) {
        print_board(map);

        Total=flag*8 + flag_2 * 8;          /*Calculation for ects*/
        if (px == 7 && py == 7) {           /*When P on X*/
            printf("Total ECTS: %d\n", Total);
            printf("Total Moves: %d\n", Total_moves);
            break;
        }
        printf("Total ECTS: %d\n", Total);
        printf("Enter Your Move W/A/S/D: ");
        char move;              /*Geting Input*/
        scanf(" %c", &move);

        ppx = px;                   /*Getting Previous Location to check old position and compare*/
        ppy = py;                   
        move_player(map,move);
        
        
        if (px <= -8) px = -8;              /*Checking Borders. If we out makes us inside the board*/
        if (py <= -8) py = -8;
        if (px >= 7) px = 7;
        if (py >= 7) py = 7;

        updateMap(map);   /*Updating map*/
    }
}

int main() {
    char map[MAP_SIZE * MAP_SIZE];

    drawmap(map);

    initialize_game(map);

    return 0;
}


