class Solution {
    public ArrayList<Integer> getMinMax(int[] arr) {
    ArrayList<Integer> c = new ArrayList<>();
    int min = Integer.MAX_VALUE;
    int max = Integer.MIN_VALUE;
    for(int i =0;i<arr.length;i++){
        if(min>arr[i]){
            min = arr[i];
        }
    }
    for(int i =0;i<arr.length;i++){
        if(max<arr[i]){
            max = arr[i];
        }
    }
        c.add(min);
        c.add(max);
        return c;
    }
}
