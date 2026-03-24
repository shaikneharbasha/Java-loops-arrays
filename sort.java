class Main{
public static void main(String[] args){
               Main m=new Main();
         int[] a=new int[]{10,20,15,29,30,73,8,17};
             int[] sortedarray= m.sorting(a);
            System.out.println();
               m.search(sortedarray);
              }  



        int[]  sorting(int[] b){
                    for(int y=0;y<b.length;y++){
                       
                    	int min=y;
                	for(int x=y+1;x<b.length;x++){

                     		if(b[min]>b[x]){
                        		min=x;
                                }
			}
                    	int temp=b[min];
                        b[min]=b[y];
                         b[y]=temp;
                     }
                  for(int t:b)
                System.out.print(t+" ");
                     return b;
                }   
         void search(int[] c){
                int searchelement=20;
                  int low=0,high=c.length-1,mid=0;
                    boolean status=false;
                 while(low<=high)
                 {
                     mid=(low+high)/2;
                     if(c[mid]==searchelement){
                            status=true;
                                break;
		     }
                     else if(c[mid]>searchelement)
                              high=mid-1;
                      else
                            low=mid+1;
                  }
                   if(status==true)
                    System.out.println("element found at"+(mid+1));
                    else
                     System.out.println("  not element found");

              

                            }
       }
                         
               
  
                   
   