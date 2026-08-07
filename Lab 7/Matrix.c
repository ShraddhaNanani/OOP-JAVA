#include <stdio.h>

void main(){
    
    int row;
    printf("Enter number of row = ");
    scanf("%d",&row);

    int column;
    printf("Enter number of column = ");
    scanf("%d",&column);

    int matrix[row][column];
    int ans_matrix[row][column];

    
    // Get matrix from user
    for(int i=0;i<row;i++){
        for(int j=0;j<column;j++){
            printf("Enter number for matrix[%d][%d] = ",i,j);
            scanf("%d",&matrix[i][j]);
        }
    }

    // Logic for convert row and column into zero.
    for(int i=0;i<row;i++){
        for(int j=0;j<column;j++){
            if(matrix[i][j] == 0){
                for(int k=0;k<column;k++){
                    ans_matrix[i][k] = 0;
                }
                for(int k=0;k<row;k++){
                    ans_matrix[k][j] = 0;
                }
            }
        }
    }

    // Logic for store remaining numbers from matrix array to ans_matrix array which is non zero.
    for(int i=0;i<row;i++){
        for(int j=0;j<column;j++){
            if(ans_matrix[i][j] == 0){
                continue;
            }
            ans_matrix[i][j] = matrix[i][j];
        }
    }
    
    printf("<-----Given matrix by user----->\n");

    for(int i=0;i<row;i++){
        for(int j=0;j<column;j++){
            printf("%d ",matrix[i][j]);
        }
        printf("\n");
    }

    printf("\n");
    printf("\n");

    printf("<-----Ans Matrix----->\n");
    for(int i=0;i<row;i++){
        for(int j=0;j<column;j++){
            printf("%d ",ans_matrix[i][j]);
        }
        printf("\n");
    }
    

}