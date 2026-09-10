class Solution {
public:
    int averageOfSubtree(TreeNode* root) {
        int ans = 0;
        dfs(root, ans);
        return ans;
    }

private:
    pair<int, int> dfs(TreeNode* root, int& ans) {
        if (root == nullptr) {
            return {0, 0};
        }

        auto [leftSum, leftCount] = dfs(root->left, ans);
        auto [rightSum, rightCount] = dfs(root->right, ans);

        int sum = root->val + leftSum + rightSum;
        int count = 1 + leftCount + rightCount;

        if (sum / count == root->val) {
            ans++;
        }

        return {sum, count};
    }
};