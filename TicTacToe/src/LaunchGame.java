
public class LaunchGame {
	public static void main(String[] args) {
		TicTacToe t = new TicTacToe();
		
		HumanPlayer p1 = new HumanPlayer("You", 'X');
		AIPlayer p2 = new AIPlayer("AI", 'O');
		
		Player cp;
		cp = p1;
		
		while(true) {
			System.out.println(cp.name + " Turn");
			cp.makeMove();
			TicTacToe.dispBoard();
			
			if(TicTacToe.checkRowWin() || TicTacToe.checkColWin() || TicTacToe.checkDiagWin()) {
				System.out.println(cp.name + " has Won");
				break;
			}
			
			else if(TicTacToe.checkDraw()) {
				System.out.println("Draw the Match");
				break;
			}
			else {
				
				if(cp == p1) {
					
					cp = p2;
				}
				else {
					cp = p1;
				}
				
			}
		}
		
	}

}
