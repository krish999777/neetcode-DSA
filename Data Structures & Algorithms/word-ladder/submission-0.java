class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        int l=beginWord.length();
        Map<String,List<String>> nextPossibleChoices=new HashMap<>();
        for(int i=-1;i<wordList.size();i++){
            String word;
            if(i==-1){
                word=beginWord;
            }else{
                word=wordList.get(i);
            }
            nextPossibleChoices.put(word,new ArrayList<>());
            for(String next:wordList){
                int deviations=0;
                for(int j=0;j<l;j++){
                    if(word.charAt(j)!=next.charAt(j)){
                        deviations++;
                    }
                }
                if(deviations==1){
                    nextPossibleChoices.get(word).add(next);
                }
            }
        }
        System.out.println(nextPossibleChoices);
        Set<String> visited=new HashSet<>();
        Queue<String> queue=new ArrayDeque<>();
        for(String s:nextPossibleChoices.get(beginWord)){
            visited.add(s);
            queue.offer(s);
        }
        int count=2;
        while(queue.size()>0){
            int len=queue.size();
            for(int i=0;i<len;i++){
                String s=queue.poll();
                System.out.println("Visiting:"+s);
                if(s.equals(endWord)){
                    return count;
                }
                for(String next:nextPossibleChoices.get(s)){
                    if(!visited.contains(next)){
                        System.out.println("Next:"+next);
                        visited.add(next);
                        queue.offer(next);
                    }
                }
            }
            count++;
        }
        return 0;
    }
}