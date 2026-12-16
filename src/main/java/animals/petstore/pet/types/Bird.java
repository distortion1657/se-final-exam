package animals.petstore.pet.types;

import animals.AnimalType;
import animals.petstore.pet.Pet;
import animals.petstore.pet.attributes.Breed;
import animals.petstore.pet.attributes.Gender;
import animals.petstore.pet.attributes.PetType;
import animals.petstore.pet.attributes.Skin;

import java.math.BigDecimal;

public class Bird extends Pet implements PetImpl {
    private int numberOfLegs = 2;
    private Breed breed;

    /**
     * Constructor
     * @param animalType {@link AnimalType} that defines if it domesticated or wild dog
     * @param skinType The {@link Skin} of the dog
     * @param gender The {@link Gender} of the dog
     * @param breed The type of dog {@link Breed}
     */
    public Bird(AnimalType animalType, Skin skinType, Gender gender, Breed breed)
    {
        this(animalType, skinType, gender, breed, new BigDecimal(0));
    }

    /**
     * Constructor
     * @param animalType {@link AnimalType} that defines if it domesticated or wild dog
     * @param skinType The {@link Skin} of the dog
     * @param gender The {@link Gender} of the dog
     * @param breed The type of dog {@link Breed}
     * @param cost The cost of the dog
     */
    public Bird(AnimalType animalType, Skin skinType, Gender gender, Breed breed, BigDecimal cost)
    {
        this(animalType, skinType, gender, breed, cost, 0);
    }

    /**
     * Constructor
     * @param animalType {@link AnimalType} that defines if it domesticated or wild cat
     * @param skinType The {@link Skin} of the cat
     * @param gender The {@link Gender} of the cat
     * @param breed The type of cat {@link Breed}
     * @param cost The cost of the cat
     * @param petStoreId The pet store id
     */
    public Bird(AnimalType animalType, Skin skinType, Gender gender, Breed breed, BigDecimal cost, int petStoreId){
        super(PetType.BIRD, cost, gender, petStoreId);
        super.animalType = animalType;
        super.skinType = skinType;
        this.numberOfLegs = 2;
        this.breed = breed;
    }

    /**
     * Is the bird allergy friendly determined by skin type
     * @return A message that tells if the bird is hypoallergenic
     */
    public String birdHypoallergenic(){ return super.petHypoallergenic(this.skinType).replaceAll("pet", "bird");}

    /**
     * Depending on if the bird is domestic, wild, or neither what can the say
     * @return what birds would speak
     */
    public String speak(){
        String language;
        switch (this.animalType){
            case DOMESTIC:
                language = "This bird goes chirp! chirp!";
                break;
            case WILD:
                language = "This bird goes CHIRP! CHIRP!";
                break;
            default:
                language = "This bird goes " + super.getPetType().speak + "! " + super.getPetType().speak + "!";
        }
        return language;
    }

    private String numberOfLegs(){
        return "Birds have " + numberOfLegs + " legs!";
    }

    public int getNumberOfLegs(){ return numberOfLegs;}

    public void setNumberOfLegs(int numberOfLegs){ this.numberOfLegs = numberOfLegs; }

    /**
     * {@inheritDoc}
     */
    @Override
    public Breed getBreed() {
        return this.breed;
    }

    public AnimalType getAnimalType() {
        return this.animalType;
    }

    @Override
    public String toString()
    {
        return super.toString() +
                "The bird is " +  super.animalType + "!\n" +
                "The bird's breed is " + this.getBreed() + "!\n" +
                this.birdHypoallergenic() + "!\n" +
                this.speak() + "\n" +
                this.numberOfLegs();
    }


}
