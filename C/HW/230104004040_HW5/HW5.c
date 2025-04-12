#include <stdio.h>
#include <math.h>

char file1[] = "1.txt";                 /*String Array Defined as Global To Use For Functions*/
char file2[] = "2.txt";
char file3[] = "3.txt";
char file4[] = "4.txt";
char readedFile[] = "Readed.txt";

void printNew(char arr[]);              /*Define Functions*/
void printNewTitle(char arr[]);
void keyFinder(char arr[]);
int checkReaded(char arr[], int x);
void menu();

int main() {

FILE *news;
FILE *readed;


char choice;            /*Define Needed Variables*/
int choicenew,cnt = 0;
int flag, readagain = 0, check_for_readed, decryptaNew;
do{                                             /*A Loop For Menu Until User Choices EXIT*/
flag = 0;
menu();

scanf(" %c", &choice);
switch(choice){                 /*Switch Case Condutions For Menu*/
    case 'a':
        printf("Which new do you want to read? : ");
        scanf("%d", &choicenew);            /*Input To Know Which New*/
        if(choicenew == 1){
            readed=fopen("Readed.txt", "a+");
            flag = checkReaded(readedFile, choicenew);      /*Check Readed*/
            if(flag) {                              /*If Readed*/
                printf("You have already read it\n");
                printf("Do you want to read again? YES(1) NO(0): ");
                scanf(" %d", &readagain);
                if(readagain)
                    printNew(file1);
            
            }
            if(flag == 0){                                  /*If Not Readed*/
            printNew(file1);
            fprintf(readed, "%d ", 1);
            }
            fclose(readed);
        }
        else if(choicenew == 2){
            readed=fopen("Readed.txt", "a+");
            flag = checkReaded(readedFile, choicenew);
            if(flag) {
                printf("You have already read it\n");
                printf("Do you want to read again? YES(1) NO(0): ");
                scanf(" %d", &readagain);
                if(readagain)
                    printNew(file1);
            
            }
            if(flag == 0){
            printNew(file1);
            fprintf(readed, "%d ", 2);
            }
            fclose(readed);
        }
        else if(choicenew == 3){
            readed=fopen("Readed.txt", "a+");
            flag = checkReaded(readedFile, choicenew);
            if(flag) {
                printf("You have already read it\n");
                printf("Do you want to read again? YES(1) NO(0): ");
                scanf(" %d", &readagain);
                if(readagain)
                    printNew(file1);
            
            }
            if(flag == 0){
            printNew(file1);
            fprintf(readed, "%d ", 3);
            }
            fclose(readed);
        }
        else if(choicenew == 4){
            readed=fopen("Readed.txt", "a+");
            flag = checkReaded(readedFile, choicenew);
            if(flag) {
                printf("You have already read it\n");
                printf("Do you want to read again? YES(1) NO(0): ");
                scanf(" %d", &readagain);
                if(readagain)
                    printNew(file1);
            
            }
            if(flag == 0){
            printNew(file1);
            fprintf(readed, "%d ", 4);
            }
            fclose(readed);
        }
            printf("\nDo you want to make a choice again? YES(1) NO(0): ");             
            scanf(" %d", &cnt);                     /*For do while loop*/
        break;

        case 'b':
            printf("Readed News are below:\n");
            readed=fopen("Readed.txt", "r");
            while(!feof(readed)){
                fscanf(readed, "%d ", &check_for_readed);               /*Checking If Number In File If In File Print Condutions*/
                if(check_for_readed == 1) printf("1. new readed.\n");
                else if(check_for_readed == 2) printf("2. new readed.\n");
                else if(check_for_readed == 3) printf("3. new readed.\n");
                else if(check_for_readed == 4) printf("4. new readed.\n");
            }
            printf("\nDo you want to make a choice again? YES(1) NO(0): ");
            scanf(" %d", &cnt);                 /*For do while loop*/
            fclose(readed);
        break;

        case 'c':
            printf("Which news would you like to decrypt?: ");
            scanf(" %d", &decryptaNew);             /*Input New ID*/
            if(decryptaNew == 1){
                printNew(file1);
                printf("\n\nFirst Experiment Key = ");
                keyFinder(file1);
            }
            else if(decryptaNew == 2){
                printNew(file2);
                printf("\n\nSecond Experiment Key = ");
                keyFinder(file2);
            }
            else if(decryptaNew == 3){
                printNew(file3);
                printf("\n\nThird Experiment Key = ");
                keyFinder(file3);
            }
            else if(decryptaNew == 4){
                printNew(file4);
                printf("\n\nFourth Experiment Key = ");
                keyFinder(file4);
            }
            printf("\nDo you want to make a choice again? YES(1) NO(0): ");
            scanf(" %d", &cnt);             /*For do while loop*/
        break;
        case 'e':
            cnt = 0;
            break;
        default:
            printf("Invalid Choice!!Please Try Again!\n\n");
            cnt = 1;
}

}while(cnt);

printf("\nGood Bye <3\n");

return 0;

}


void printNew(char arr[]){                  /*Function To Print Whole New*/
    FILE *aNew = fopen(arr, "r");
    if(aNew == NULL){
        printf("File Couldn't Be opened!\n");
        return;
    }
        int c;
        while((c = getc(aNew)) != EOF){
            putchar(c);
        }
        fclose(aNew);
}

void printNewTitle(char arr[]){         /*Function To Print Just Title*/
    FILE *aNew = fopen(arr, "r");
    if(aNew == NULL){
        printf("File Couldn't Be opened!\n");
        return;
    }
        int c;
        while((c = getc(aNew)) != '\n'){
            putchar(c);
        }
        fclose(aNew);
        printf("\n");
}

void keyFinder(char arr[]){     /*Function To Find and Print Key*/
    char magicNumber;
    int keyNumber;
    double keyPrint;

    FILE *aNew = fopen(arr, "r");
    if(aNew == NULL){
        printf("File Couldn't Be opened!\n");
        return;
    }
    while(!feof(aNew)){
        fscanf(aNew, "%c", &magicNumber);
        if(magicNumber == '#'){
            fscanf(aNew, "%c", &magicNumber);
            keyNumber = magicNumber - '0';
            keyNumber = pow(keyNumber,3) - pow(keyNumber,2) + 2;
            keyNumber = pow(keyNumber,2);
            keyPrint += (double)keyNumber;
        }
    }
    fclose(aNew);
    printf("%.2lf", keyPrint);
}

int checkReaded(char arr[], int x){         /*Check Readed News*/
    int check;
    FILE *aNew = fopen(arr, "r");
    if(aNew == NULL){
        printf("File Couldn't Be Opeened!\n");
        return;
    }
    if(aNew == NULL){
        printf("File Couldn't be opened!");
            return -1;
        }
    while(!feof(aNew)){
        fscanf(aNew,"%d ", &check);
        if(check == x) return 1;
        else return 0;
    }
    fclose(aNew);
}

void menu(){
printf("************DAILY Press************\n\n");      /*Menu*/
printf("Today's news are listed for you: \n\n");

printf("Title of 1. news:");
printNewTitle(file1);
printf("Title of 2. news:");
printNewTitle(file2);
printf("Title of 3. news:");
printNewTitle(file3);
printf("Title of 4. news:");
printNewTitle(file4);

printf("What do you want to do?\n");
printf("a.Read a new\n");
printf("b.List the readed news\n");
printf("c.Get decrypted information from the news\n");
printf("e.Exiting The program\n");
}