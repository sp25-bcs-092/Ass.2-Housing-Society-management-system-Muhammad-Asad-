public class HousingSociety {
    private String name;
    private Block[] blocks = new Block[3];
    private int size = 0;

    public HousingSociety(String name) {
        this.name = name;
        blocks[size++] = new Block("Block A");
        blocks[size++] = new Block("Block B");
        blocks[size++] = new Block("Block C");
    }

    public Block getBlock(String name) {
        for (int i = 0; i < size; i++)
            if (blocks[i].getName().equals(name)) return blocks[i];
        return null;
    }

    public String getName() {
        return name;
    }
}
