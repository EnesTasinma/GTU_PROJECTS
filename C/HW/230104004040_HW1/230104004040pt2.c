#include <stdio.h>

int fnd_key(long int x);       /*Declaration Function*/

int main(){

    long int StdID=230104004040;        /*Declarations*/
    int key,index,i,cmntindex,cmntindex2;
    key=fnd_key(StdID);         /*Finding Key*/
    char alphabet[61] = {'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '(', '<', '=', '+', ')', '[', '*', '/', ']', '{', '>', '!', '-', '}', '?', '\\', '&', '|', '%', '_', ';', '"', '#', '.', '\'', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9'};
    char input,input2;
    while((scanf("%c", &input)) != EOF){
        if(input == ' ')                /*For White Spaces*/
            printf(" ");
        else if(input == '\n')
            printf("\n");
        else if(input == '@')
        {
            scanf("%c%c%c", &input,&input,&input2);
            printf(" ");
            for(i=0;i<61;i++){
                if(alphabet[i] == input){
                    cmntindex=i;
                }
                if(alphabet[i] == input2){
                    cmntindex2=i;
                }
            }
            if((cmntindex-key) < 0) cmntindex=(cmntindex+61-key);
            else cmntindex-=key;
            if((cmntindex2-key) < 0) cmntindex2=(cmntindex2+61-key);
            else cmntindex2-=key;
            printf("/* There are %c%c characters in commnent.*/", alphabet[cmntindex],alphabet[cmntindex2]);
        }
        else{
            for(i=0;i<61;i++){
                if(alphabet[i] == input){       /*Determine the inputTH element of array*/
                    index=i;
                    break;
                }
                
            }
            if((index-key) < 0) index=(index+61-key);   /*Decryptions*/
            else index-=key;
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
