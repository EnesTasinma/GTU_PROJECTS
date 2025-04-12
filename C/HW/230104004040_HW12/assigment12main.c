#include "createdDict.h"  /* Include the custom dictionary header file */
#include <stdio.h>       
#include <stdlib.h>      
#include "102assigment12.c"  /* Include the custom dictionary implementation file */
#include <string.h>     

int main() {
    CustomDict* dict = create_dict();  /* Create a new dictionary */
    int user_choice;  
    char csvfile[256];  
    char key[256]={' '}; 
    char type;  
    int value_count;  
    int i;
        printf("Enter the CSV csvfile: ");
            scanf("%s", csvfile);
            if (!read_csv(dict, csvfile)) {  /* Reading CSV FILE*/
                printf("File couldn't be opened!\n");  
            } else {
                    printf("Mission Succesfull :) \n");  
                }
            
    while (1) {  /* Infinite loop for the menu */
        printf("\n****__Menu__****\n");
        printf("1. Sort Dict.\n");
        printf("2. Search item in dict\n");
        printf("3. Add item to dict.\n");
        printf("4. Delete item from dict.\n");
        printf("5. Print the created dict.\n");
        printf("6. Exit\n");
        printf("Enter your choice: ");
        scanf("%d", &user_choice);  /* Get the user's choice */

        switch (user_choice) {
            case 1:
                sort_dict(dict);  /* Sort the dictionary */
                printf("Mission Succesfull :)\n");
                break;

            case 2:
                printf("Enter the key to search: ");
                scanf("%s", key);
                Value* found = search_item(dict, key);  /* Search in the dictionary */
                if (found) {
                    printf("Items Founded with key '%s': ", key);
                    int found_index = 0;
                    for ( i = 0; i < dict->size; i++) {
                        if (strcmp(dict->items[i].key+1, key) == 0) {
                            found_index = i;
                            break;
                        }
                    }
                    for (i = 0; i < dict->items[found_index].value_count; i++) {
                        switch (dict->items[found_index].type) {
                            case 'i':
                                printf("%d ", found[i].i[0]);
                                break;
                            case 'f':
                                printf("%f ", found[i].f[0]);
                                break;
                            case 'd':
                                printf("%lf ", found[i].d[0]);
                                break;
                            case 'c':
                                printf("%c ", found[i].c[0]);
                                break;
                        }
                    }
                    printf("\n");
                } else {
                    printf("Item with key '%s' not found\n", key);  /* Error Msg if key not founded */
                }
                break;

            case 3:
                printf("Enter the key: ");
                scanf("%s", key+1);
                printf("Enter the type (i for int, f for float, d for double, c for char): ");
                scanf(" %c", &type);
                printf("Enter the number of values: ");
                scanf("%u", &value_count);

                Value* values = (Value*)malloc(value_count * sizeof(Value));  /* Allocate memory for the values */
                printf("Enter the values: ");
                for (i = 0; i < value_count; i++) {
                    switch (type) {
                        case 'i':
                            values[i].i = (int*)malloc(sizeof(int));
                            scanf("%d", values[i].i); 
                            break;
                        case 'f':
                            values[i].f = (float*)malloc(sizeof(float));
                            scanf("%f", values[i].f);  
                            break;
                        case 'd':
                            values[i].d = (double*)malloc(sizeof(double));
                            scanf("%lf", values[i].d);  
                            break;
                        case 'c':
                            values[i].c = (char*)malloc(sizeof(char));
                            scanf(" %c", values[i].c);  
                            break;
                        default:
                            printf("Invalid type\n");
                            break;
                    }
                }
                
                add_item(dict, key, values, type, value_count); 
                printf("Mission Succesfull :)\n");

                /* Free the temporary values array */
                for (i = 0; i < value_count; i++) {
                    switch (type) {
                        case 'i':
                            free(values[i].i);
                            break;
                        case 'f':
                            free(values[i].f);
                            break;
                        case 'd':
                            free(values[i].d);
                            break;
                        case 'c':
                            free(values[i].c);
                            break;
                    }
                }
                free(values);  /* Free the values array */
                break;
            case 4:
                printf("Enter the key to delete: ");
                scanf("%s", key);
                delete_item(dict, key);  /* Delete the item from the dictionary */
                printf("Mission Succesfull :)\n");
                break;

            case 5:
                print_dict(dict);  
                break;

            case 6:
                free_dict(dict);  /* Free the dictionary memory */
                printf("Exiting...\n");
                return 0;  /* Exit the program */

            default:
                printf("Invalid choice\n");
                break;
        }
    }

    return 0;  
}
