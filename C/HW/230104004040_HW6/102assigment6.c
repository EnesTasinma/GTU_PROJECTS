#include <stdio.h>

#define MAX_VALUE 500
#define MAX_ADDITIONAL_NUMBERS 5

/* Function prototypes */
int countOccurrences(int arr[], int size, int target);
void drawHistogram(int counts[], int A, int B);
int arrayLength(int array[]);
void findMostFrequentInRange(int arr[], int size, int start, int end);
void findAndPrintMedianInRange(int arr[], int size, int start, int end);
void findAndPrintAverageInRange(int arr[], int size, int start, int end);

int main() {
    int number_array[MAX_VALUE] = { 
         45,  46,  47,  48,  49,  50,  133,  52,  53,  54,  55,  111,  57,  58,  59,  60, 
         61,  62,  63,  64,  65,  66,  55,  55,  69,  70,  55,  45,  73,  55,  75,  76,
         77,  78,  79,  80,  81,  82,  55,  55,  85,  86,  87,  88,  89,  90,  91,  92,
         93,  193, 95,   133,  76,  191,  55, 100, 101, 102, 76, 104, 105, 106, 107, 108,
        120, 110, 111, 112, 113, 114, 115, 116, 117, 118, 163, 120, 121, 122, 193, 124,
        125, 126, 127, 128, 129, 130, 131, 132, 133, 134, 135, 136, 137, 138, 139, 140,
        141, 193, 133, 144, 145, 146, 147, 148, 149, 150, 151, 193, 153, 154, 155, 156,
        157, 158, 111, 160, 120, 162, 163, 128, 165, 166, 167, 168, 169, 170, 171, 172,
        173, 174, 175, 176, 177, 111, 179, 180, 181, 111, 120, 184, 133, 186, 187, 188,
        125, 190, 191, 192, 193, 194, 195, 196, 197, 198, 199, 125, 201, 202, 203, 173,
        205,  61, 128, 173,  76, 111, 133, 45, -1};
    int user_input1, user_input2;
    int array_size = arrayLength(number_array);
    int temp;

    /* Get 2 integer values from the user */
    printf("Enter two integer values: ");
    scanf("%d %d", &user_input1, &user_input2);
    while(user_input1 < 50){
        printf("Invalid Value. Enter number bigger than 50! :");
        scanf("%d", &user_input1);
    }
    while(user_input2 > 200){
        printf("Invalid Value. Enter number less than 200! :");
        scanf("%d", &user_input2);
    }
    if (user_input1 > user_input2) {
        temp = user_input2;
        user_input2 = user_input1;
        user_input1 = temp;
    }

    /* Find occurrences again */
    int counts[MAX_VALUE] = {0}; /* Create an array to store occurrences */
    int i;
    for (i = 0; i < MAX_VALUE; i++) {
        int number = number_array[i];
        if (number >= user_input1 && number <= user_input2) {
            counts[number - user_input1] = countOccurrences(number_array, array_size, number);
        }
    }
    drawHistogram(counts, user_input1, user_input2);
    findMostFrequentInRange(number_array, array_size, user_input1, user_input2);
    findAndPrintMedianInRange(number_array, array_size, user_input1, user_input2);
    findAndPrintAverageInRange(number_array, array_size, user_input1, user_input2);

    /* Ask the user if they want to add additional numbers to the histogram */
    printf("Do you want to add additional numbers to the histogram? (Enter 1 for yes, 0 for no): ");
    int add_more;
    scanf("%d", &add_more);

    if (add_more == 1) {
        printf("Enter additional numbers (-1 to finish):\n");
        int num;
        int counter = 1;
        while ((scanf("%d", &num)) == 1) {
            if (num == -1) break;
            else {
                number_array[array_size + counter] = num;
            }
            counter++;
        }
        int counts2[MAX_VALUE] = {0};
        for (i = 0; i < MAX_VALUE; i++) {
            int number = number_array[i];
            if (number >= user_input1 && number <= user_input2) {
                counts2[number - user_input1] = countOccurrences(number_array, array_size + counter, number);
            }
        }
        drawHistogram(counts2, user_input1, user_input2);
        findMostFrequentInRange(number_array, array_size + counter, user_input1, user_input2);
        findAndPrintMedianInRange(number_array, array_size + counter, user_input1, user_input2);
        findAndPrintAverageInRange(number_array, array_size + counter, user_input1, user_input2);
    }

    return 0;
}

/* Function to count occurrences of a number in an array */
int countOccurrences(int arr[], int size, int target) {
    int count = 0;
    int i;
    for (i = 0; i < size; i++) {
        if (arr[i] == target) {
            count++;
        }
    }
    return count;
}

/* Function to draw a histogram */
void drawHistogram(int counts[], int A, int B) {
    int max_count = 0;
    /* Find the maximum occurrence count */
    int i;
    for (i = 0; i <= B - A; i++) {
        if (counts[i] > max_count) {
            max_count = counts[i];
        }
    }
    /* Draw the histogram */
    int row;
    int col;
    for (row = max_count; row > 0; row--) {
        for (col = 0; col <= B - A; col++) {
            if (counts[col] >= row) {
                printf("* ");
            } else {
                printf("  ");
            }
        }
        printf("\n");
    }
}

/* Function to find the length of an array */
int arrayLength(int array[]) {
    int length = 0;
    while (array[length] != -1) {
        length++;
    }
    return length;
}

/* Function to find the mode of numbers within a range */
void findMostFrequentInRange(int arr[], int size, int start, int end) {
    int maxCount = 0; /* Variable to store the maximum occurrence count */
    int i;
    int j;
    /* Find the occurrence count of numbers within the specified range */
    for (i = 0; i < size; i++) {
        /* Check numbers within the specified range */
        if (arr[i] >= start && arr[i] <= end) {
            int count = 1; /* Initialize occurrence count of the current element */

            /* Check for the same element */
            for (j = i + 1; j < size; j++) {
                if (arr[j] == arr[i])
                    count++;
            }

            /* Update the maximum occurrence count found so far */
            if (count > maxCount)
                maxCount = count;
        }
    }

    /* Print the most frequent number(s) */
    printf("Modes: ");
    for (i = 0; i < size; i++) {
        /* Check numbers within the specified range */
        if (arr[i] >= start && arr[i] <= end) {
            int count = 1; /* Initialize occurrence count of the current element */

            /* Check for the same element */
            for (j = i + 1; j < size; j++) {
                if (arr[j] == arr[i])
                    count++;
            }

            /* Print the most frequent number(s) */         
            if (count == maxCount)
                printf("%d ", arr[i]);
        }
    }
    printf("\n");
}

/* Function to find and print the median of numbers within a range */
void findAndPrintMedianInRange(int arr[], int size, int start, int end) {
    int count = 0; /* Counter to count the number of elements within the specified range */
    int i;
    int j;
    /* Find the number of elements within the specified range */
    for (i = 0; i < size; i++) {
        if (arr[i] >= start && arr[i] <= end)
            count++;
    }

    if (count == 0) {
        printf("No elements found within the specified range.\n");
        return;
    }

    /* Copy elements within the specified range to an array */
    int rangeArr[count];
    int index = 0;
    for (i = 0; i < size; i++) {
        if (arr[i] >= start && arr[i] <= end)
            rangeArr[index++] = arr[i];
    }
    /* Sort the array */
    for (i = 0; i < count; i++) {
        for (j = 0; j < count; j++) {
            if (rangeArr[j] > rangeArr[i]) {
                /* Swap operation */
                int temp = rangeArr[j];
                rangeArr[j] = rangeArr[i];
                rangeArr[i] = temp;
            }
        }
    }

    /* Check if the number of elements is even or odd and print the median */
    if (count % 2 == 0) {
        printf("Median: %.2f\n", (rangeArr[count / 2 - 1] + rangeArr[count / 2]) / 2.0); /* Average of the two middle elements */
    } else {
        printf("Median: %d\n", rangeArr[count / 2]); /* Print the single middle element as the median */
    }
}

/* Function to find and print the average of numbers within a range */
void findAndPrintAverageInRange(int arr[], int size, int start, int end) {
    int sum = 0; /* Variable to store the sum of elements */
    int count = 0; /* Counter to count the number of elements within the specified range */

    /* Find the sum of elements and count the number of elements within the specified range */
    int i;
    for (i = 0; i < size; i++) {
        if (arr[i] >= start && arr[i] <= end) {
            sum += arr[i];
            count++;
        }
    }

    /* Print an appropriate message if the number of elements is 0 */
    if (count == 0) {
        printf("No elements found within the specified range.\n");
    } else {
        /* Calculate the average and print it */
        float average = (float)sum / count;
        printf("Average: %.2f\n", average);
    }
}
