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
            List<String> nextChoiceList=new ArrayList<>();
            for(String next:wordList){
                int deviations=0;
                for(int j=0;j<l;j++){
                    if(word.charAt(j)!=next.charAt(j)){
                        deviations++;
                    }
                }
                if(deviations==1){
                    nextChoiceList.add(next);
                }
            }
            nextPossibleChoices.put(word,nextChoiceList);
        }
        Set<String> visited=new HashSet<>();
        Queue<String> queue=new ArrayDeque<>();
        visited.add(beginWord);
        queue.offer(beginWord);
        int count=1;
        while(queue.size()>0){
            int len=queue.size();
            for(int i=0;i<len;i++){
                String s=queue.poll();
                if(s.equals(endWord)){
                    return count;
                }
                for(String next:nextPossibleChoices.get(s)){
                    if(!visited.contains(next)){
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