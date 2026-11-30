class TrieNode {
    constructor() {
        this.children = new Map()
        this.endOfWord = false
    }

    addWord(word) {
        let curr = this
        for(const c of word){
            if(!curr.children.has(c)) {
                curr.children.set(c, new TrieNode())
            }
            curr = curr.children.get(c)
        }
        curr.endOfWord = true
    } 
}
class Solution {
    /**
     * @param {character[][]} board
     * @param {string[]} words
     * @return {string[]}
     */
    findWords(board, words) {
        let root = new TrieNode()

        for(const w of words) {
            root.addWord(w)
        }
        let rows = board.length
        let cols = board[0].length
        let result = []

        const dfs = (r, c, parent, word) => {
            if(r < 0 || c < 0 || r === rows || c === cols) {
                return
            }
            
            const ch = board[r][c]
            if(ch === '#') return

            const node = parent.children.get(ch)

            if(!node) return

            word += ch

            if(node.endOfWord){
                result.push(word)
                node.endOfWord = false   //prevent duplicate during pruning from bottom up
            }

            board[r][c] = '#'

            dfs(r + 1, c, node, word)
            dfs(r - 1, c, node, word)
            dfs(r, c + 1, node, word)
            dfs(r, c - 1, node, word)

            board[r][c] = ch

            if(node.children.size === 0) {
                parent.children.delete(ch)  //pruning dead branch
            }
        }

        for(let r = 0; r < rows; r++){
            for( let c = 0; c < cols; c++) {
                dfs(r, c, root, "")
            }
        }

        return result;
    }
}
