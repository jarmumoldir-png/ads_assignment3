public class MyTestingClass {
    private int id;
    private String name;
    
    public MyTestingClass(int id, String name) {
        this.id = id;
        this.name = name;
    }
    
    // Custom hashCode implementation
    @Override
    public int hashCode() {
        int hash = 17;
        hash = 31 * hash + id;
        hash = 31 * hash + (name != null ? name.hashCode() : 0);
        // Mix the bits more to improve distribution
        hash = hash ^ (hash >>> 16);
        hash = hash * 31 + (hash << 3);
        return Math.abs(hash);
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        MyTestingClass other = (MyTestingClass) obj;
        return id == other.id && 
               (name != null ? name.equals(other.name) : other.name == null);
    }
    
    public int getId() {
        return id;
    }
    
    public String getName() {
        return name;
    }
}
