class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int n=position.length;
        double[][] cars=new double[n][2];

        for(int i=0; i<n; i++){
            cars[i][0]=position[i];
            cars[i][1]=(double)(target-position[i])/speed[i];
        }

        //int fleet=0;
        Stack<Double> max=new Stack<>();

        Arrays.sort(cars, (a,b)->Double.compare(b[0],a[0])); //compare 2 rows based on 1st col

        for(int i=0; i<n; i++){
            double time=cars[i][1];
            if(max.isEmpty() || time>max.peek()){
                //fleet++;
                max.push(cars[i][1]);
            }
        }
        return max.size();
        
    }
}
