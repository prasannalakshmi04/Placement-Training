//Number of Questions = 4

//NUMBER THEORY
public class Main{
//PROBLEM-42 (Trapping Rain Water)-[Minimum(leftmax,rightmax)-height[i]]
public int trap(int[] height) {
        int water = 0;
        int l = height.length;
        int leftmax[] = new int[l];
        leftmax[0] = height[0];
        int rightmax[] = new int[l];
        rightmax[l-1] = height[l-1];
        for(int i = 1;i<l;i++){
            leftmax[i] = Math.max(height[i],leftmax[i-1]);
        }
        for(int i = l-2;i>=0;i--){
            rightmax[i] = Math.max(height[i],rightmax[i+1]);
        }
        for(int i = 0;i<l;i++){
            water = water + (Math.min(leftmax[i],rightmax[i])-height[i]);
        }
        return water;
        
    }
    //PROBLEM-1095 (Find in Mountain Array)
    //Given:
    interface MountainArray {
        public int get(int index) {}
        public int length() {}
    }
    public int peakind(MountainArray mountainArr,int len){
        int l = 0;
        int r = len-1;
        while(l<r){
            int m = (l+r)/2;
            if(mountainArr.get(m)<mountainArr.get(m+1)){
                l = m+1;
            }
            else{
                r = m;
            }
        }
        return r;
    }
    public int binarysearch(MountainArray mountainArr,int l, int r,int t,boolean ord){
        while(l<=r){
            int m = (l+r)/2;
            int v = mountainArr.get(m);
            if(v == t)return m;
            if(ord){
                if(v<t)l = m+1;
                else r = m-1;
            }
            else{
                if(v>t) l = m+1;
                else r = m-1;
            }
        }
        return -1;
    }
    public int findInMountainArray(int target, MountainArray mountainArr) {
        int len = mountainArr.length();
        int peak = peakind(mountainArr,len);
        int asc = binarysearch(mountainArr,0,peak,target, true);
        if(asc!=-1) return asc;
        return binarysearch(mountainArr,peak+1,len-1,target,false);
    
    }
    //PROBLEM-54

    //PROBLEM-2344
    public static void main(String[] args) {
        
    }
}
