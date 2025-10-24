package scenery;

import person.Person;
import house.House;
import plant.Plant;

// Abstract factory for creating scenery elements
public interface SceneryFactory {
    Person createPerson();
    Plant createPlant();
    House createHouse();
    String draw();
}
