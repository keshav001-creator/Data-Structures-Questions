class Solution {

    public boolean detectCycle(int src , ArrayList<Boolean>vis , ArrayList<Boolean>recPath, int[][] prerequisites){

        vis.set(src, true);
        recPath.set(src, true);

        for(int i=0; i<prerequisites.length; i++){

            int u = prerequisites[i][1];
            int v = prerequisites[i][0];

            if(src == u){

                if(!vis.get(v)){
                    if(detectCycle(v,vis,recPath,prerequisites)){
                        return true;
                    }
                }else if(recPath.get(v)){
                    return true;
                }
            }
        }

        recPath.set(src,false);
        return false;

    }
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        
        ArrayList<Boolean> vis = new ArrayList<>();
        ArrayList<Boolean> recPath = new ArrayList<>();

        for (int i = 0; i < numCourses; i++) {
            vis.add(false);
            recPath.add(false);
        }

        for(int i=0 ; i<numCourses ; i++){
            if(!vis.get(i)){
                if(detectCycle(i , vis, recPath, prerequisites)){
                    return false;
                }
            }
        }

        return true;
    }
}