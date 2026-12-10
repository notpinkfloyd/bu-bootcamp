#include <stdio.h>

void swap(int *a, int *b) {
    int temp = *a;
    *a = *b;
    *b = temp;
}
void broken_swap(int a, int b) {
    // Receives copies of the values, not their addresses.
    // Changes do not affect the original variables.
    int temp = a;
    a = b;
    b = temp;
}

int main() {
    int x = 10;
    int y = 20;

    printf("Before swap: x = %d, y = %d\n", x, y);

    swap(&x, &y);

    printf("After swap: x = %d, y = %d\n", x, y);
    printf("\nBefore broken_swap: x = %d, y = %d\n", x, y);

    broken_swap(x, y);

    printf("After broken_swap: x = %d, y = %d\n", x, y);
    return 0;
}
