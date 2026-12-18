package interview;



public class Test11 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Input: "aabcccccaaa" → Output: "a2b1c5a3"
		
		String str="aabcccccaaa";
		
		int len=str.length();
		int count=1;
		StringBuilder st=new StringBuilder();
		boolean isRepeat=false;
		for(int i=0;i<len-1;i++) {
			
			if(str.charAt(i)==str.charAt(i+1)){
				count++;
				isRepeat=true;
			}else {
				st=st.append(str.charAt(i));
				st=st.append(count);
				count=1;
			}
			//System.out.println(i + "  "+ count);
		}
		if(count>0) {
			st.append(str.charAt(len-1));
			st.append(count);
		}
		
		System.out.println(st);
	}

}
