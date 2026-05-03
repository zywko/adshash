public class MyTestingClass {
    private int id;
    private String name;

    public MyTestingClass(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public int hashCode() {
        // Custom hashCode — no Objects.hash() allowed
        int result = 17;
        result = 31 * result + id;
        for (char c : name.toCharArray()) {
            result = 31 * result + c;
        }
        return result;
    }

    @Override
    public String toString() {
        return "MyTestingClass{id=" + id + ", name='" + name + "'}";
    }
}
