class Solution {
public:
    bool possiblyEquals(string s1, string s2) {
        int n = s1.size(), m = s2.size();
        vector<vector<unordered_set<int>>> failed(n + 1, vector<unordered_set<int>>(m + 1));

        auto dfs = [&](auto& self, int i, int j, int diff) -> bool {
            if (i == n && j == m) return diff == 0;
            if (failed[i][j].count(diff)) return false;

            if (i < n && j < m && diff == 0 && !isdigit(s1[i]) && !isdigit(s2[j])) {
                if (s1[i] == s2[j] && self(self, i + 1, j + 1, 0)) {
                    return true;
                }
                failed[i][j].insert(diff);
                return false;
            }

            if (i < n && isdigit(s1[i])) {
                int val = 0;
                for (int k = i; k < n && k < i + 3 && isdigit(s1[k]); ++k) {
                    val = val * 10 + (s1[k] - '0');
                    if (self(self, k + 1, j, diff + val)) return true;
                }
                failed[i][j].insert(diff);
                return false;
            }

            if (j < m && isdigit(s2[j])) {
                int val = 0;
                for (int k = j; k < m && k < j + 3 && isdigit(s2[k]); ++k) {
                    val = val * 10 + (s2[k] - '0');
                    if (self(self, i, k + 1, diff - val)) return true;
                }
                failed[i][j].insert(diff);
                return false;
            }

            if (diff > 0) {
                if (j < m && self(self, i, j + 1, diff - 1)) return true;
            }
            else if (diff < 0) {
                if (i < n && self(self, i + 1, j, diff + 1)) return true;
            }

            failed[i][j].insert(diff);
            return false;
        };

        return dfs(dfs, 0, 0, 0);
    }
};