package plant;

public class AfricanPlantCreator extends PlantCreator {
    @Override
    public Plant createPlant() {
        return new AfricanPlant();
    }
}
