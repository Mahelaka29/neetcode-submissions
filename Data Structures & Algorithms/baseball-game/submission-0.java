class Solution {
    public int calPoints(String[] operations) {
        
        ArrayList<Integer> record = new ArrayList<>();

        for(int i = 0; i<operations.length; i++){
            

            if (!operations[i].equals("+") &&
                !operations[i].equals("D") &&
                !operations[i].equals("C")) {

                record.add(Integer.parseInt(operations[i]));
            }
            else if("+".equals(operations[i])){

                int last = record.get(record.size() - 1);
                int secondLast = record.get(record.size() - 2);

                record.add(last + secondLast);
            }else if("D".equals(operations[i])){
                int last = record.get(record.size() - 1);

                record.add(last * 2);
            }
            else{
                record.remove(record.size() - 1);
            }
        }

        int sum = 0;
        for(int i = 0; i<record.size(); i++){
            sum += record.get(i);
        }

        return sum;
    }
}