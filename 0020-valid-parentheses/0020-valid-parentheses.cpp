#include <string>
#include <stack>

class Solution { 
private:
    char getVal(char ch) { 
        switch (ch) { 
            case ']': return '['; 
            case ')': return '('; 
            case '}': return '{'; 
            default: return ' '; 
        } 
    } 

public: 
    bool isValid(std::string s) { 
        std::string opening = "({["; 
        std::stack<char> st; 

        for (char ch : s) { 
            if (opening.find(ch) != std::string::npos) { 
                st.push(ch); 
            } 
            else { 
                if (st.empty()) { 
                    return false; 
                } 
                char temp = st.top(); 
                st.pop(); 
                if (getVal(ch) != temp) { 
                    return false; 
                } 
            } 
        } 
        return st.empty(); 
    } 
};
