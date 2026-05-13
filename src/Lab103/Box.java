package Lab103;

public class Box {
    private double lenth;
    private double width;
    private double height;

    public Box(double lenth, double width, double height){
        if(!isValid(lenth)) throw new NumberFormatException("Invalid lenth number");
        if(!isValid(width)) throw new NumberFormatException("Invalid width number");
        if(!isValid(height)) throw new NumberFormatException("Invalid height number");
        this.lenth = lenth;
        this.width = width;
        this.height = height;
    }

    private boolean isValid(double value) {
        if (value <= 0) {
            System.out.println("Height cannot be zero or negative");
            return false;
        } else {
            return true;
        }
    }




    public double calculateSurfaceArea() {
            return (2 * this.height * this.lenth + 2 * this.height * this.width + 2 * this.width * this.lenth);
        }
        public double calculateLateralSurfaceArea () {
                return (2 * this.height * this.lenth + 2 * this.height * this.width);
        }
        public double calculateVolume () {
                return (this.height * this.lenth * this.width);
        }

}