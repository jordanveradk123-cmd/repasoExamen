package model;

import java.util.Arrays;

import models.CarYear;

public class Brand {
    private String brandName;
    private CarModel[] models;

    public Brand(String brandName, CarModel[] models) {
        this.brandName = brandName;
        this.models = models;
    }

    public String getBrandName() {
        return brandName;
    }

    public void setBrandName(String brandName) {
        this.brandName = brandName;
    }

    public CarModel[] getModels() {
        return models;
    }

    public void setModels(CarModel[] models) {
        this.models = models;
    }
    public int getTotalValidYears(){
        int n=0;
        for (CarModel model : models) {
            for (CarYear carYear : model.getYears()) {
                if(carYear.isValid()){
                    n++;
                }
                
            }
            
        }
        return n;
    }

   
        
    

    @Override
    public String toString() {
        return "Brand [brandName=" + brandName + ", models=" + Arrays.toString(models) + "]";
    }


}
