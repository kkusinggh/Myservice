package com.kamal.MyProject.DatastructureProblems;

 class RemoveOccurence {
    public static void main(String[] args) {
        String input = "geeksforgeeks";
        char c = 'e';
        String result = input.replace(String.valueOf(c),"");
      /*  String result = removeOccurence(input,c);*/
        System.out.println(result);
    }

    private static String removeOccurence(String input, char c) {
       char[] charArray = input.toCharArray();
       for(int i = 0; i < charArray.length; i++) {
           if(charArray[i] == c) {
                   charArray[i] = ' ';
           }
       }
       return new String(charArray);
    }
}
