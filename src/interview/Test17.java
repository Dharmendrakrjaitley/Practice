package interview;

public class Test17 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr=new int[]{1,2};
		if(arr.length!=3) {
			
		}
	      int sum=3;
	      boolean flag=false;
	     for(int i=0;i<arr.length;i++){
	      for(int j=i+1;j<arr.length;j++){
	        for(int k=j+1;k<arr.length;k++){
	          int tempSum=arr[i]+arr[j]+arr[k];
	          if(sum==tempSum){
	            System.out.println(arr[i]+ " "+arr[j]+ " "+ arr[k]);
	            flag=true;
	            break;
	          }
	        }
	        if(flag) break;
	      }
	      if(flag) break;
	     }

	}

}
