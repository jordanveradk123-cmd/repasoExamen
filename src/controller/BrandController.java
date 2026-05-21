package controller;

import model.Brand;

public class BrandController {
    public Brand[] sortSelectionDesc(models.Brand[] brands) {
        int n=brands.length;
        for(int i =0; i<n-1;i++){
            int num =i;
            for(int j=num+1;j<n;j++){
                if(brands [num].getTotalValidYears()>brands[j].getTotalValidYears()){
                    brands aux = brands[j];
                    brands[j]=brands[num];
                    brands[num]= aux;
                }
            }

        }
        return brands;
    }
    public Brand binarySearchByValidYears(models.Brand[] brands, int validYears,boolean isAscending) {
     int inicio = 0;
     int fin=brands.length-1;
     while(inicio <=fin){
        int medio = inicio+(fin - inicio)/2;
        int aniosMedio = brands[medio].getTotalValidYears();
         if (isAscending){
            if(aniosMedio==validYears){
            return brands[medio];
         }
         if (aniosMedio>validYears){
            inicio=medio+1;
         }
         else{
            fin=medio-1;

         }
        }else{
             if (validYears < aniosMedio) {
                    inicio= medio + 1; 
                } else {
                    fin = medio - 1; 
                }
            }
        }
        return null;
    }
    
}
         
     





