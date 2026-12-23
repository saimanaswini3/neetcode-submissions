class Solution {
    public int[][] mergeArrays(int[][] nums1, int[][] nums2) 
    {
        List<int[]> merge = new ArrayList<>();
        int i=0,j=0;
        while(i < nums1.length && j < nums2.length)
        {
            int id1 = nums1[i][0];
            int id2 = nums2[j][0];
            if( id1 == id2){
                merge.add(new int[]{id1, nums1[i][1] + nums2[j][1]});
                i++;
                j++;
            } else if(id1 < id2){
                merge.add(new int[]{id1, nums1[i][1]});
                i++;
            } else {
                merge.add(new int[]{id2, nums2[j][1]});
                j++;
            }
        }
        while (i < nums1.length) {
            merge.add(new int[]{nums1[i][0], nums1[i][1]});
            i++;
        }

        while (j < nums2.length) {
            merge.add(new int[]{nums2[j][0], nums2[j][1]});
            j++;
        }

        return merge.toArray(new int[merge.size()][]);

    }
}
