class Solution {
    public int calPoints(String[] ops) {
        int[] stack = new int[ops.length];
        int top = 0;
        for (String op : ops) {
            if (op.equals("+")) {
                stack[top] = stack[top - 1] + stack[top - 2];
                top++;
            } else if (op.equals("D")) {
                stack[top] = stack[top - 1] * 2;
                top++;
            } else if (op.equals("C")) {
                top--;
            } else {
                stack[top++] = Integer.parseInt(op);
            }
        }
        int sum = 0;
        while (top > 0) sum += stack[--top];
        return sum;
    }
}