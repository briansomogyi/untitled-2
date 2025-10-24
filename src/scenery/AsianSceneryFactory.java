package scenery;

import house.AsianHouse;
import house.House;
import plant.AsianPlant;
import plant.Plant;
import person.AsianPerson;
import person.Person;

// Concrete factory for Asian scenery
public class AsianSceneryFactory implements SceneryFactory {
    @Override
    public Person createPerson() {
        return new AsianPerson();
    }

    @Override
    public Plant createPlant() {
        return new AsianPlant();
    }

    @Override
    public House createHouse() {
        return new AsianHouse();
    }

    @Override
    public String draw() {
        return createHouse().build() + "\n" + createPlant().render() +"\n"+ createHouse().build();
    }
}
