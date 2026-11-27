public class Shape3D extends Shape2D {
    private double depth;

    public Shape3D(double width, double height, double depth) {
        super(width, height);
        this.depth = depth;
    }

    @Override
    public void showDimensions() {
        super.showDimensions();
        System.out.println("Depth: " + depth);
    }
}