class Solution {
    public int maximumPopulation(int[][] logs) {
        int[] year = new int[101];
        for(int[] y : logs){
            int birth = y[0];
            int death = y[1];
            year[birth - 1950]++;
            year[death - 1950]--;
        }
        int maxPopulation = 0;
        int maxYear = 1950;
        int population = 0;
        for(int i=0; i<year.length; i++){
            population += year[i];
            if(population > maxPopulation){
                maxPopulation = population;
                maxYear = 1950 + i;
            }
        }
        return maxYear;
    }
}