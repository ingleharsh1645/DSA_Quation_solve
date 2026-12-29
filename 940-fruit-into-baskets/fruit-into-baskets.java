class Solution {
    public int totalFruit(int[] fruits){
        // max length subarray which have at most 2 type of numbers 
        // used the set data structure : they take the unique element 
        // Approaches: 1 ==> used the Hashset
        // when ever quation realated to subarrays so used the sliding window concept 
        // in hashset used the .add(),.remove(),.contains(),.size(),isEmpty()
        
        // Bruteforce Approches:
        // using Hashset: T.c = O(N) square and s.c = O(n)
    //     int n = fruits.length;
    //     int length = 0;
    //     for(int i=0;i<n;i++){
    //       HashSet<Integer> set = new HashSet<>();
    //       for(int j=i;j<n;j++){
    //         if(set.size()<=2){
    //             set.add(fruits[j]);
    //             length=Math.max(length,j-i+1);
    //         }
    //         else{
    //             break;
    //         }

    //       }
             
    //     }

    //   return length;
        
    // }

    
    // Optimal Approaches : 
    // T.c = O(N+N)==> O(2N)
    // S.c = O(3)
    // used the HashMaps : 
    int r = 0;
    int l = 0;
    int max_length = 0;
    // create the HashMaps: 
    HashMap<Integer,Integer> map = new HashMap<>();
    while(r<fruits.length){
      if(map.size()<=2){
        int rightfruit = fruits[r];
        map.put(rightfruit,map.getOrDefault(rightfruit,0)+1);
        r++;
      }
      //shrink the window from  left 
      while(map.size()>2)
      {
        int leftfruit = fruits[l];
        map.put(leftfruit,map.getOrDefault(leftfruit,0)-1);
        if(map.get(leftfruit)==0){
            map.remove(leftfruit);
        }
        l++;
      }
         max_length=Math.max(max_length,r-l);
    }
    return max_length;
  }
}