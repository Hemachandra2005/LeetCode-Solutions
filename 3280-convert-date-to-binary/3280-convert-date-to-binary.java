class Solution {
    public String convertDateToBinary(String date) {
        String[] dates=date.split("-");
        int dat=Integer.parseInt(dates[0]);
        int mon=Integer.parseInt(dates[1]);
        int year=Integer.parseInt(dates[2]);
        String ans=Integer.toBinaryString(dat)+"-"+Integer.toBinaryString(mon)+"-"+Integer.toBinaryString(year);
        return ans;
        
    }
}