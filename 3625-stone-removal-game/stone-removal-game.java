class Solution {
    public boolean canAliceWin(int n) {
        // Alice must remove 10 stones first.
        if (n < 10) {
            return false;
        }

        n -= 10;
        boolean aliceTurn = false; // Bob moves next.

        // Each move removes one fewer stone than the previous opponent.
        for (int remove = 9; remove >= 1; remove--) {
            if (n < remove) {
                return !aliceTurn;
            }

            n -= remove;
            aliceTurn = !aliceTurn;
        }

        // No more legal moves.
        return !aliceTurn;
    }
}