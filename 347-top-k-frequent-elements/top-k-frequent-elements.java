//Using MinHeap . Time Complexity O(n log k)
class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int n = nums.length;
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i = 0 ; i < n ; i++)
        {
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }

        //MinHeap
        PriorityQueue<Pair> pq = new PriorityQueue<>(
            (a,b)->
            {
                if(a.first != b.first)
                {
                    return a.first - b.first;
                }
                else
                {
                    return a.second - b.second ;
                }
            }
        );

        for(Map.Entry<Integer,Integer> entry : map.entrySet())
        {
            int freq = entry.getValue();
            int ele = entry.getKey();
            if(pq.size() < k)
            {
                pq.add(new Pair(freq,ele));
            }
            else
            {
                int curr = pq.peek().first ;
                if(freq > curr)
                {
                    pq.poll();
                    pq.add(new Pair(freq,ele));
                }
            }
        }

        int[] ans = new int[k];

        for(int i= 0 ; i < k ; i++)
        {
            int val = pq.poll().second;
            ans[i] = val ; 
        }

    return ans ;
    }
}

class Pair
{
    int first;
    int second;
    Pair(int f,int s)
    {
        first = f;
        second = s;
    }
}



//Using MaxHeap . Time Complexity O(n log n)
// class Solution {
//     public int[] topKFrequent(int[] nums, int k) {
//         //HashMap
//         HashMap<Integer,Integer> map = new HashMap<>();
//         for(int i = 0 ; i < nums.length ; i++)
//         {
//             map.put(nums[i], map.getOrDefault(nums[i],0)+1);
//         }
        
//         //Heap
//         PriorityQueue<Pair> pq = new PriorityQueue<>(
//             (a,b)->
//             {
//                 // if(a.first != b.first)
//                 // {
//                     return b.first - a.first;
//                 // }
//                 // else
//                 // {
//                 //     return b.second - a.second;
//                 // }
//             }
//         );
//        for (Map.Entry<Integer, Integer> entry : map.entrySet())
//        {
//         int freq = entry.getValue();
//         int ele = entry.getKey();
//         pq.add(new Pair(freq,ele));
//        } 

//        //answer array
//        int[] ans = new int[k];

//        for(int i = 0 ; i < k ; i++)
//        {
//         int val = pq.poll().second;
//         ans[i] = val;
//        }
//         return ans ;
//     }
// }

// class Pair
// {
//     int first,second;
//     Pair(int f,int s)
//     {
//         first = f;
//         second = s;
//     }
// }

