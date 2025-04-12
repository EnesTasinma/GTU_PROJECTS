#include <stdio.h>

int fnd_key(long int x); /* Declaration Function */


int main() {

    long int StdID = 230104004040; /* Declarations */
    int key, index, i, digit1, digit2, cmntindex, flag = 0, counter = 0;
    key = fnd_key(StdID); /* Finding Key */
    char alphabet[61] = {'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '(', '<', '=', '+', ')', '[', '*', '/', ']', '{', '>', '!', '-', '}', '?', '\\', '&', '|', '%', '_', ';', '"', '#', '.', '\'', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9'};
    char input;
    while (scanf("%c", &input) != EOF) {
        if (input == ' ') /* For White Spaces */
            printf(" ");
        else if (input == '\n')
            printf("\n");
        else if (input == '/' && scanf("%c", &input) == 1 && input == '*') {
            printf("@ ");
            flag = 1;

            while (flag) {
                if (input == '*' && scanf("%c", &input) == 1 && input == '/') {
                    flag = 0;
                    break;
                }
                else if(input != ' ' && input != '\n')  /*Ignore whitespace and newline*/
                    counter++;
                scanf("%c", &input);
            }

            digit1=counter/10;
            digit2=counter%10;
            for(i=0; i < 61; i++){
                if(alphabet[i] == '0' + digit1){
                    cmntindex = i;
                    break;
                }
            }
            printf("%c", alphabet[(cmntindex+key) % 61]);
            
            for(i=0; i < 61; i++){
                if(alphabet[i] == '0' + digit2){
                    cmntindex = i;
                    break;
                }
            }
            printf("%c", alphabet[(cmntindex+key) % 61]);

        } else {
            for (i = 0; i < 61; i++) {
                if (alphabet[i] == input) { /* Determine the inputTH element of array */
            
                    index = i;
                    break;
                }
            }

            index = (index + key) % 61; /* Encryptions */
            printf("%c", alphabet[index]);
        }
    }
    return 0;
}

int fnd_key(long int x) { /* Function */
    while(x > 9){
    int sum = 0;
    
    while (x != 0) {
        sum += x % 10;
        x /= 10;
    }
    x=sum;
}
    return x;
}
