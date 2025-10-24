package scenery;

import house.AfricanHouse;
import house.House;
import plant.AfricanPlant;
import plant.Plant;
import person.AfricanPerson;
import person.Person;

// Concrete factory for African scenery
public class AfricanSceneryFactory implements SceneryFactory {
    @Override
    public Person createPerson() {
        return new AfricanPerson();
    }

    @Override
    public Plant createPlant() {
        return new AfricanPlant();
    }

    @Override
    public House createHouse() {
        return new AfricanHouse();
    }

    @Override
    public String draw() {
        return createHouse().build() + "\n" + createPlant().render() +"\n"+ createHouse().build();
    }
}
