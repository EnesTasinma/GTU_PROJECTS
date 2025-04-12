#include <stdio.h>
#include <stdlib.h>
#include <string.h>

struct node {
    char Class[20];
    char Order[20];
    char Family[20];
    char Genus[20];
    char Species[20];
    struct node *next;
};

struct node *head = NULL;

void insert(char Class[], char Order[], char Family[], char Genus[], char Species[]) {
    struct node *new_node = (struct node*)malloc(sizeof(struct node));
    strcpy(new_node->Class, Class);
    strcpy(new_node->Order, Order);
    strcpy(new_node->Family, Family);
    strcpy(new_node->Genus, Genus);
    strcpy(new_node->Species, Species);
    new_node->next = NULL;

    if (head == NULL) {
        head = new_node;
    } else {
        struct node *temp = head;
        while (temp->next != NULL) {
            temp = temp->next;
        }
        temp->next = new_node;
    }
}

void display() {
     if (head == NULL) {
        printf("List is empty!\n");
        return;
    }

    struct node *temp = head;
    while (temp != NULL) {
        printf("Class: %s\n", temp->Class);
        printf("Order: %s\n", temp->Order);
        printf("Family: %s\n", temp->Family);
        printf("Genus: %s\n", temp->Genus);
        printf("Species: %s\n\n", temp->Species);
        temp = temp->next;
    }
}

void sort_by_species() {
    if (head == NULL || head->next == NULL) {
        return; // No need to sort if list is empty or has only one element
    }

    struct node *current = head, *index = NULL;
    char temp[5][20]; // Temporary array to store node data

    while (current != NULL) {
        index = current->next;

        while (index != NULL) {
            if (strcmp(current->Species, index->Species) > 0) {
                // Swap data of current and index nodes
                strcpy(temp[0], current->Class);
                strcpy(temp[1], current->Order);
                strcpy(temp[2], current->Family);
                strcpy(temp[3], current->Genus);
                strcpy(temp[4], current->Species);

                strcpy(current->Class, index->Class);
                strcpy(current->Order, index->Order);
                strcpy(current->Family, index->Family);
                strcpy(current->Genus, index->Genus);
                strcpy(current->Species, index->Species);

                strcpy(index->Class, temp[0]);
                strcpy(index->Order, temp[1]);
                strcpy(index->Family, temp[2]);
                strcpy(index->Genus, temp[3]);
                strcpy(index->Species, temp[4]);
            }
            index = index->next;
        }
        current = current->next;
    }
}

void sort_by_family() {
    if (head == NULL || head->next == NULL) {
        return; // No need to sort if list is empty or has only one element
    }

    struct node *current = head, *index = NULL;
    char temp[5][20]; // Temporary array to store node data

    while (current != NULL) {
        index = current->next;

        while (index != NULL) {
            if (strcmp(current->Family, index->Family) > 0) {
                // Swap data of current and index nodes
                strcpy(temp[0], current->Class);
                strcpy(temp[1], current->Order);
                strcpy(temp[2], current->Family);
                strcpy(temp[3], current->Genus);
                strcpy(temp[4], current->Species);

                strcpy(current->Class, index->Class);
                strcpy(current->Order, index->Order);
                strcpy(current->Family, index->Family);
                strcpy(current->Genus, index->Genus);
                strcpy(current->Species, index->Species);

                strcpy(index->Class, temp[0]);
                strcpy(index->Order, temp[1]);
                strcpy(index->Family, temp[2]);
                strcpy(index->Genus, temp[3]);
                strcpy(index->Species, temp[4]);
            }
            index = index->next;
        }
        current = current->next;
    }
}

void modify(char Species[]) {
    if (head == NULL) {
        printf("List is empty!\n");
        return;
    }

    struct node *temp = head;
    while (temp != NULL) {
        if (strcmp(temp->Species, Species) == 0) {
            printf("Enter new Class: ");
            scanf("%s", temp->Class);
            printf("Enter new Order: ");
            scanf("%s", temp->Order);
            printf("Enter new Family: ");
            scanf("%s", temp->Family);
            printf("Enter new Genus: ");
            scanf("%s", temp->Genus);
            printf("Species modified successfully!\n");
            return;
        }
        temp = temp->next;
    }

    printf("Species not found!\n");
}

void delete(char Species[]) {
    if (head == NULL) {
        printf("List is empty!\n");
        return;
    }

    struct node *temp = head, *prev = NULL;
    
    // If head node itself holds the Species to be deleted
    if (strcmp(temp->Species, Species) == 0) {
        head = temp->next;   
        free(temp);               
        printf("Species deleted successfully!\n");
        return;
    }

    // Search for the Species to be deleted, keep track of the previous node as well
    while (temp != NULL && strcmp(temp->Species, Species) != 0) {
        prev = temp;
        temp = temp->next;
    }

    // If Species was not present in linked list
    if (temp == NULL) { 
        printf("Species not found!\n");
        return;
    }

    // Unlink the node from linked list
    prev->next = temp->next;
    free(temp);  // Free memory
    printf("Species deleted successfully!\n");
}

int main() {
    int choice;
    char Class[20], Order[20], Family[20], Genus[20], Species[20];

    while (1) {
        printf("\nMenu:\n");
        printf("1. Insert\n");
        printf("2. Display\n");
        printf("3. Sort by species\n");
        printf("4. Sort by family\n");
        printf("5. Modify\n");
        printf("6. Delete\n");
        printf("7. Exit\n");
        printf("Enter your choice: ");
        scanf("%d", &choice);

        switch (choice) {
            case 1:
                printf("Enter Class: ");
                scanf("%s", Class);
                printf("Enter Order: ");
                scanf("%s", Order);
                printf("Enter Family: ");
                scanf("%s", Family);
                printf("Enter Genus: ");
                scanf("%s", Genus);
                printf("Enter Species: ");
                scanf("%s", Species);
                insert(Class, Order, Family, Genus, Species);
                break;
            case 2:
                display();
                break;
            case 3:
                sort_by_species();
                break;
            case 4:
                sort_by_family();
                break;
            case 5:
                printf("Enter Species to modify: ");
                scanf("%s", Species);
                modify(Species);
                break;
            case 6:
                printf("Enter Species to delete: ");
                scanf("%s", Species);
                delete(Species);
                break;
            case 7:
                exit(0);
            default:
                printf("Invalid choice!\n");
        }
    }

    return 0;
}
