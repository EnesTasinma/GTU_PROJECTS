#include "file.h"  /* Include the custom dictionary header file */

/* Include Libraries */
#include <stdio.h>       
#include <stdlib.h>      
#include <string.h>     

CustomDict* create_dict() {
    CustomDict* dict = (CustomDict*)malloc(sizeof(CustomDict));  /* Allocate memory for the dictionary */
    /* Initialize dictionary */
    dict->items = NULL; 
    dict->capacity = 0; 
    dict->size = 0;  
    return dict;        
}   

void resize_dict(CustomDict* dict) {
    if (dict->capacity == 0) {
        dict->capacity = 1;  /* Set initial capacity to 1 */
    } else {
        dict->capacity *= 2; /* Double the capacity */
    }
    dict->items = (Item*)realloc(dict->items, dict->capacity * sizeof(Item)); /* Reallocate memory for the items */
}



void delete_item(CustomDict* dict, const char* key) {
    int i, j;
    for (i = 0; i < dict->size; ++i) {
        if (strcmp(dict->items[i].key+1, key) == 0) {
            free(dict->items[i].key); /* Free the key */
            /* A loop to free values for each type */
            for (j = 0; j < dict->items[i].value_count; ++j) {
                switch (dict->items[i].type) {
                    case 'i':
                        free(dict->items[i].values[j].i); 
                        break;
                    case 'f':
                        free(dict->items[i].values[j].f); 
                        break;
                    case 'd':
                        free(dict->items[i].values[j].d); 
                        break;
                    case 'c':
                        free(dict->items[i].values[j].c); 
                        break;
                }
            }
            free(dict->items[i].values); /* Free the values array */

            for (j = i; j < dict->size - 1; ++j) {
                dict->items[j] = dict->items[j + 1]; /* Shift the items */
            }

            --dict->size; /* Change Size after deleting */
            return; 
        }
    }
}

void add_item(CustomDict* dict, const char* key, const Value* value, char type, int value_count) {
    int i;
    for (i = 0; i < dict->size; ++i) {
        if (strcmp(dict->items[i].key+1, key) == 0) {
            free(dict->items[i].values);  /* Free the existing values */
            dict->items[i].values = (Value*)malloc(value_count * sizeof(Value)); /* Allocate new memory  */
            memcpy(dict->items[i].values, value, value_count * sizeof(Value));   /* Copy  */
            
            dict->items[i].value_count = value_count; /* new value count */
            dict->items[i].type = type; /*  type */
            
            return; 
        }
    }

    if (dict->size == dict->capacity) { /* Check if dict is full if it is full resize */
        resize_dict(dict); 
    }

    dict->items[dict->size].key = (char*)strdup(key); /* Duplicate the key */
    dict->items[dict->size].values = (Value*)malloc(value_count * sizeof(Value)); /* Allocate memory for the values */
    for (i = 0; i < value_count; ++i) {
        switch (type) {
            case 'i':
                dict->items[dict->size].values[i].i = (int*)malloc(sizeof(int));
                *(dict->items[dict->size].values[i].i) = *(value[i].i); /*  integer  */
                break;
            case 'f':
                dict->items[dict->size].values[i].f = (float*)malloc(sizeof(float));
                *(dict->items[dict->size].values[i].f) = *(value[i].f); /*  float  */
                break;
            case 'd':
                dict->items[dict->size].values[i].d = (double*)malloc(sizeof(double));
                *(dict->items[dict->size].values[i].d) = *(value[i].d); /*  double  */
                break;
            case 'c':
                dict->items[dict->size].values[i].c = (char*)malloc(sizeof(char));
                *(dict->items[dict->size].values[i].c) = *(value[i].c); /*  char  */
                break;
        }
    }
    dict->items[dict->size].type = type; /*  type */
    dict->items[dict->size].value_count = value_count; /* value count */

    ++dict->size; /* Increment the dictionary size */
}

Value* search_item(CustomDict* dict, const char* key) {
    int i;
    for (i = 0; i < dict->size; ++i) {
        if (strcmp(dict->items[i].key+1, key) == 0) { /* If key is founded return it if not founded return NULL*/
            return dict->items[i].values; 
        }
    }
    return NULL; 
}



void print_dict(const CustomDict* dict) {
    int i,j;
    for (i = 0; i < dict->size; ++i) {
        printf("The Entered Key: %s, And Their Values: ", dict->items[i].key);
        for (j = 0; j < dict->items[i].value_count; ++j) {
            /* Printing Each type value */
            switch (dict->items[i].type) {
                case 'f':
                    printf("%f ", *(dict->items[i].values[j].f)); 
                    break;
                case 'i':
                    printf("%d ", *(dict->items[i].values[j].i)); 
                    break;
                case 'd':
                    printf("%lf ", *(dict->items[i].values[j].d)); 
                    break;
                case 'c':
                    printf("%c ", *(dict->items[i].values[j].c)); 
                    break;
            }
        }
        printf("\n");
    }
}

int compare_items(const void* a, const void* b) { /* Compare the keys with strcmp */
    Item* itemA = (Item*)a;
    Item* itemB = (Item*)b;
    return strcmp(itemA->key, itemB->key); 
}

void free_dict(CustomDict* dict) {
    int i , j;
    for (i = 0; i < dict->size; ++i) {
        free(dict->items[i].key); /* Free the key */

        /* A loop to free values for each type */
        for (j = 0; j < dict->items[i].value_count; ++j) {
            switch (dict->items[i].type) {
                case 'c':
                    free(dict->items[i].values[j].c); 
                break;
                case 'f':
                    free(dict->items[i].values[j].f); 
                    break;
                case 'd':
                    free(dict->items[i].values[j].d); 
                    break;
                case 'i':
                    free(dict->items[i].values[j].i); 
                    break;

            }
        }
        free(dict->items[i].values); /* Free the values array */
    }
    free(dict->items); /* Free the items array */
    free(dict); /* Free the dictionary */
}

void sort_dict(CustomDict* dict) {
    qsort(dict->items, dict->size, sizeof(Item), compare_items); /* Quick Sort to sort items */
}

int read_csv(CustomDict* dict, const char* csvfilename) {
    FILE* file = fopen(csvfilename, "r");
    if (!file) {
        return 0; /* Return 0 during the error */
    }

    char row[2000];
    while (fgets(row, sizeof(row), file)) {
        char* token = strtok(row, ",");
        char type = token[0]; /* Get the type from the first token */
        token = strtok(NULL, ",");
        char* key = (char*)strdup(token); /* Duplicate the key */

        Value* values = (Value*)malloc(sizeof(Value) * 10); /* Allocate memory for the values */
        int value_count = 0;

        /* Parsing and Storing values for each type */
        while ((token = strtok(NULL, ","))) {
            switch (type) {
                case 'i':
                    values[value_count].i = (int*)malloc(sizeof(int));
                    *(values[value_count].i) = atoi(token); 
                    break;
                case 'f':
                    values[value_count].f = (float*)malloc(sizeof(float));
                    *(values[value_count].f) = atof(token); 
                    break;
                case 'd':
                    values[value_count].d = (double*)malloc(sizeof(double));
                    *(values[value_count].d) = atof(token); 
                    break;
                case 'c':
                    values[value_count].c = (char*)malloc(sizeof(char));
                    *(values[value_count].c) = token[0]; 
                    break;
            }
            value_count++; /* Increment value count */
        }

        add_item(dict, key, values, type, value_count); /* Add the item to the dictionary */
        free(values); /* Free the temporary values array */
    }

    fclose(file); /* Close the file */
    return 1; /* Return 1 if the file was read successfully */
}
