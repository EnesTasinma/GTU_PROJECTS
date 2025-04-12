#include <stdio.h>

int main(){

    FILE *file=fopen("data.txt", "r");          /*Opening File*/
    if(file == NULL){
        printf("File 'Data' couldnt be opened\n");
        return 1;
    }

    int label,x,y,maxX,minX,maxY,minY,maxX2,minX2,maxY2,minY2;

    fscanf(file, "%d %d %d", &x, &y, &label);       /*First Values are checked*/
    maxX=maxX2=x;
    minX=minX2=x;
    maxY=maxY2=y;
    minY=minY2=y;
    fclose(file);

    file=fopen("data.txt", "r");
    if(file == NULL){
        printf("File 'Data' couldnt be opened\n");
        return 1;
    }

while(fscanf(file, "%d %d %d", &x ,&y ,&label) == 3){
    if(label == 1){
        if(x < minX) minX = x;              /*Checking condutions according to labels*/
        if(x >= maxX) maxX = x;
        if(y < minY) minY = y;
        if(y >= maxY) maxY = y;
    }
    if(label == 0){
        if(x < minX2) minX2 = x;
        if(x >= maxX2) maxX2 = x;
        if(y < minY2) minY2 = y;
        if(y >= maxY2) maxY2 = y;
    }
}

fclose(file);

int lastminX, lastmaxX, lastminY, lastmaxY;     /*Finding Last min and max Coordinates*/

if(maxX > maxX2) lastmaxX = maxX;
else lastmaxX = maxX2;

if(minX < minX2) lastminX = minX;
else lastminX = minX2;

if(maxY > maxY2) lastmaxY = maxY;
else lastmaxY = maxY2;

if(minY < minY2) lastminY = minY;
else lastminY = minY2;

int SEPX,SEPY;
int R1,R2,R3,R4;
int region1C0=0,region2C0=0,region3C0=0,region4C0=0,region1C1=0,region2C1=0,region3C1=0,region4C1=0;
int missR1, missR2, missR3, missR4, missclass, minerror=10000;
int perfectX, perfectY;
int PerfectR1, PerfectR2, PerfectR3, PerfectR4;

    for(SEPX = lastminX; SEPX <= lastmaxX; SEPX++){
        for(SEPY = lastminY; SEPY <= lastmaxY; SEPY++){         /*Starting AI Machine*/

            file = fopen("data.txt", "r");
            if(file == NULL) {
                printf("File 'Data' couldnt be opened\n");
                return 1;
            }

            while((fscanf(file , "%d %d %d", &x , &y , &label)) == 3){
            if(x <= SEPX && y <= SEPY){
                if(label == 0) region3C0++;
                if(label == 1) region3C1++;
            }
            else if(x <= SEPX && y > SEPY){
                if(label == 0) region1C0++;
                if(label == 1) region1C1++;
            }
            else if(x > SEPX && y > SEPY){
                if(label == 0) region2C0++;
                if(label == 1) region2C1++;
            }
            else if(x > SEPX && y <= SEPY){
                if(label == 0) region4C0++;
                if(label == 1) region4C1++;
            }
            }
            fclose(file);
                if(region1C0 >= region1C1){             /*Checking Eroors*/
                    R1 = 0;
                    missR1 = region1C1;
                }
                else{
                    R1 = 1;
                    missR1 = region1C0;
                }
                if(region2C0 >= region2C1){
                    R2 = 0;
                    missR2 = region2C1;
                }
                else{
                    R2 = 1;
                    missR2 = region2C0;
                }
                if(region3C0 >= region3C1){
                    R3 = 0;
                    missR3 = region3C1;
                }
                else {
                    R3 = 1;
                    missR3 = region3C0;
                }
                if(region4C0 >= region4C1){
                    R4 = 0;
                    missR4 = region4C1;
                }
                else{
                    R4 = 1;
                    missR4 = region4C0;
                }
                missclass = missR1 + missR2 + missR3 + missR4;
                if(missclass < minerror){               /*We found best values*/
                    minerror = missclass;
                    perfectX = SEPX;
                    perfectY = SEPY;
                    PerfectR1 = R1;
                    PerfectR2 = R2;
                    PerfectR3 = R3;
                    PerfectR4 = R4;
                }
                region1C0=0,region2C0=0,region3C0=0,region4C0=0,region1C1=0,region2C1=0,region3C1=0,region4C1=0;
            }
        }
    

    file=fopen("test.txt" , "r");
    if(file == NULL){
        printf("File 'Text' Couldnt Be Opened!\n");
        return 1;
    }

    int correctclass=0, wrongclass=0;
    float successrate;

    while(fscanf(file, "%d %d %d", &x, &y, &label) == 3){           /*Checking AI Success Rate*/
        if(x <= perfectX && y > perfectY){
            if(PerfectR1 == label) correctclass++;
            else wrongclass++;
        }
        else if( x > perfectX && y > perfectY){
            if(PerfectR2 == label) correctclass++;
            else wrongclass++;
        }
        else if(x <= perfectX && y <= perfectY){
            if(PerfectR3 == label) correctclass++;
            else wrongclass++;
        }
        else if(x > perfectX && y <= perfectY){
            if(PerfectR4 == label) correctclass++;
            else wrongclass++;
        }
    }
    fclose(file);
    successrate = (float)(correctclass * 100 / (float)(correctclass + wrongclass));

    int choice;
    while(1){           /*This is Menu for User's Choice*/
        printf("Welcome To Basic AI Model!\n");
        printf("Choose One of the Options Below.\n");
        printf("1-) Explore Data:\n");
        printf("2-) Train Model:\n");
        printf("3-) Test Model:\n");
        printf("4-) EXIT\n");
        printf("Choice: ");
        scanf("%d" , &choice);
        switch(choice){
            case 1:
                printf("Class 1: [MIN X MAX X] [MIN Y MAX Y] [%d %d] [%d %d]\n", minX, maxX, minY, maxY);           /*Printing Coordinates*/
                printf("Class 0: [MIN X MAX X] [MIN Y MAX Y] [%d %d] [%d %d]\n", minX2, maxX2, minY2, maxY2);

                break;

            case 2:
                printf("Class 1: [MIN X MAX X] [MIN Y MAX Y] [%d %d] [%d %d]\n", minX, maxX, minY, maxY);           /*Printing Coordinates*/
                printf("Seperator X: %d   Seperator Y: %d\n", perfectX, perfectY);
                printf("Traint Test Model Errors: %d\n", minerror);
                printf("Labels: \nR1-->%d \nR2-->%d \nR3-->%d \nR4-->%d\n", PerfectR1 , PerfectR2, PerfectR3, PerfectR4);
                printf("\n");
                break;

            case 3:
                file=fopen("test.txt", "r");
                if(file == NULL){
                    printf("File 'Text' couldnt be opened!\n");
                    return 1;
                }

                while(fscanf(file , "%d %d %d", &x , &y , &label) == 3){
                    printf("%d %d %d\n", x , y , label);
                }

                printf("Success Rate of AI: %.2f\n\n", successrate);            /*Printing Success Rate*/
                fclose(file);

                file=fopen("test-final.txt", "r");
                if(file == NULL){
                    printf("File 'Text-Final' couldnt be opened!\n");
                    return 1;
                }
                printf("\nResults for Test-Final\n\n");
                while(fscanf(file ,"%d %d", &x , &y) == 2){
                    if(x <= perfectX && y > perfectY) printf("%d %d %d\n", x , y , PerfectR1);      /*Guessing which Region*/
                    if(x <= perfectX && y <= perfectY) printf("%d %d %d\n", x , y ,PerfectR3);
                    if(x > perfectX && y <= perfectY) printf("%d %d %d\n", x , y , PerfectR4);
                    if(x > perfectX && y > perfectY) printf("%d %d %d\n", x , y , PerfectR2);
                }

                fclose(file);
                printf("\n");
                break;
            case 4:
                printf("Exiting Program...\n");
                return 0;
            default:
                printf("Invalid Choice! Please Try Again Between(1-4)\n");
                printf("\n");
        }
    }
    
    return 0;
}