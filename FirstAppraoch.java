package com.interviewprep.leetcode.medium.lettercombinationsofphonenumber;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class FirstAppraoch {

	public static void main(String[] args) {
		
		
		String digits = "234";
		
		FirstAppraoch fa = new FirstAppraoch();
		List<String> output = fa.letterCombinations(digits);
		
		System.out.println(output);
	}
	
	public List<String> letterCombinations(String digits) {

		List<String> tempList = new ArrayList<String>();
		List<String> combinationsList = new ArrayList<String>();

		String[] phoneMap = {
				"",     "",     "abc", "def", "ghi",
				"jkl",  "mno",  "pqrs", "tuv", "wxyz"
		};

		for(int i=0; i<digits.length(); i++) {
			
			// extract digits one by one
			Integer curDigit = Integer.parseInt(String.valueOf(digits.charAt(i)));
			
			// get the corresponding string from phoneMap
			String str = phoneMap[curDigit];
			
			// add the chars to the list
			if(combinationsList.isEmpty()) {
				for(int j=0; j<str.length(); j++) {

					combinationsList.add(String.valueOf(str.charAt(j)));				

				}				 
			}
			else {
				
				// now build out the combinations
				Iterator<String> iter = combinationsList.iterator();
				while(iter.hasNext()) {

					String curChar = (String)iter.next();

					for(int k=0; k<str.length(); k++) {

						String repl = curChar+String.valueOf(str.charAt(k));
						tempList.add(repl);
					}
					
				}// endWhile

				combinationsList.clear();
				combinationsList.addAll(tempList);
				tempList.clear();

			}		 
		}	 
		return combinationsList;
	}

}
