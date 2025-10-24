package scenery;

import house.EuropeanHouse;
import house.House;
import plant.EuropeanPlant;
import plant.Plant;
import person.EuropeanPerson;
import person.Person;

// Concrete factory for European scenery
public class EuropeanSceneryFactory implements SceneryFactory {
    @Override
    public Person createPerson() {
        return new EuropeanPerson();
    }

    @Override
    public Plant createPlant() {
        return new EuropeanPlant();
    }

    @Override
    public House createHouse() {
        return new EuropeanHouse();
    }

    @Override
    public String draw() {
        return createHouse().build() + "\n" + createPlant().render() +"\n"+ createHouse().build();
    }
}
