#include<stdio.h>
void main()
{
    int b = 4;

    b += (b++ + ++b);
    printf("%d",b);
}