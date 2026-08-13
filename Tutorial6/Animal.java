package Tutorial6;

class Animal {
    String species;
    Animal(String species) {
        this.species=species;
    }
    void displaySpecies() {
        System.out.println("Species: "+species);
    }
}