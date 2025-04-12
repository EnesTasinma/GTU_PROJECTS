#ifndef CUSTOM_DICT_H
#define CUSTOM_DICT_H

/* Union to hold different types of values */
typedef union {
    int *i;      
    float *f;    
    double *d;   
    char *c;     
} Value;

/* Structure to hold an item in the dictionary */
typedef struct {
    char *key;               
    Value *values;           
    int value_count; 
    char type;               
} Item;

/* Structure to hold the custom dictionary */
typedef struct {
    Item *items;             
    int size;       
    int capacity;   
} CustomDict;


CustomDict* create_dict();

void set_value(CustomDict* dict, const char* key, const Value* value, int value_count);
void add_item(CustomDict* dict, const char* key, const Value* value, char type, int value_count);
void delete_item(CustomDict* dict, const char* key);
Value* search_item(CustomDict* dict, const char* key);
int read_csv(CustomDict* dict, const char* filename);
void sort_dict(CustomDict* dict);
void print_dict(const CustomDict* dict);
void resize_dict(CustomDict* dict);
void free_dict(CustomDict* dict);


#endif /* CUSTOM_DICT_H*/
