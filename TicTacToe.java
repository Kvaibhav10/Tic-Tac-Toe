package miniproject;

class TicTacToe {
    char[][] board;

    // Correct constructor name to match the class name
    public TicTacToe() {
        board = new char[3][3];
        initBoard();
    }

    void initBoard() {
        // Initialize the board with empty spaces
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                board[i][j] = ' ';
            }
        }
    }
    

    void dispBoard() {

        // Display the Tic-Tac-Toe board
        System.out.println("--------------");
        for (int i = 0; i < board.length; i++) {
            System.out.print(" | ");
            for (int j = 0; j < board[i].length; j++) {
                System.out.print(board[i][j] + " | ");
            }
            System.out.println();
            System.out.println("--------------");
        }
    }
    
     
    void placeMark (int row,int col,char mark )
    {
    	if(row >=0 && row <=2 && col>=0 && col<=2)
    		
    	{
    		board [row][col]=mark;
    	}
    	else {
    		System.out.println("invalid postion");
    	}
    }

    boolean checkcolwin()
    {
    	for(int j=0;j<=2;j++)
    	{
    		if(  board[0][j] == board[1][j] && board [1][j]== board[2][j])
    		{
    			return true;
    		}
    	}
    	return false;
    }
    
    boolean checkRowwin()
    {
    	for(int i=0;i<=2;i++)
    	{
    		if(board[i][0] == board[i][1] && board[i][1] == board[i][2] )
    		{
    			return true;
    		}
    	}
    	return false;
    }
    
    boolean checkDiagWin()
    
    {
    	if (board[0][0] == board [1][1] && board[1][1] == board [2][2] 
    		|| board[0][2] == board [1][1] && board[1][1] == board [2][0] )
    
    {
    	return true;
    }
    else {
    	return false;
    }
}

    
public static class TicTacToeGame {
    public static void main(String[] args) { 
        TicTacToe t = new TicTacToe();
        t.dispBoard();
        t.placeMark(0, 1, 'x');
        t.placeMark(1, 0, 'o');
        t.placeMark(0, 1, 'x');
        t.placeMark(1, 1, 'o');
        t.placeMark(0, 2,'x');
        
        t.dispBoard();
       System.out.println(t.checkcolwin());
       System.out.println(t.checkcolwin());
    }
}
}
