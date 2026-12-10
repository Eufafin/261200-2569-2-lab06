public class Shield {
    private String name;
    private int defense;

    /**
     * Creates a shield with the supplied name and Defense value.
     * @param name shield name
     * @param defense shield Defense value
     * effects: initializes the shield
     */
    public Shield(String name, int defense) {
        this.name = name;
        this.defense = defense;
    }

    /**
     * Returns this shield’s name.
     * @return shield name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns this shield’s Defense value.
     * @return Defense value
     */
    public int getDefense() {
        return defense;
    }
}