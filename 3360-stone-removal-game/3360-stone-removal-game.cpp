class Solution {
public:
    bool canAliceWin(int n) {
        int r = 10;
        bool turn = true;
        while(r>0 && n>=r){
            n-=r;
            r--;
            turn = !turn;

        }
        return !turn;
    }
};