class Solution {
    public String kthDistinct(String[] arr, int k) {
        int n = arr.length;
        Map<String,Integer> map = new HashMap<>();

        for(String str : arr){
            if(map.containsKey(str))
                map.put(str,map.get(str)+1);
            else
                map.put(str,1);
        }

        for(int i=0;i<n;i++){
            if(map.get(arr[i])==1)
                k--;
            if(k==0)
                return arr[i];
        }

        return "";

    }
}