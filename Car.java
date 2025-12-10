public class Car
{
    private String carId;

    //O(1)
    public Car(String carId){this.carId = carId;}

    //O(1)
    public String getCarId(){return carId;}

    //O(1)
    @Override
    public String toString() {return "CarID: " + carId;}
}