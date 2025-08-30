import java.util.Random;

public class Main {
    public static void main(String[] args) {

        Random randomGenerat = new Random();
        User user = new User();
        Board board = new Board();

        for(int i=1;i<5;i++){
            int dice = randomGenerat.nextInt(6)+1;
//            System.out.println(dice);
            int newIndex = user.getPosition() + dice;
            user.setPosition(newIndex);
            Cell currentCell = board.getCellAt(newIndex);
//            System.out.println(currentCell);
            int updatedWallet = currentCell.updateWallet(user.getWallet());
            user.setWallet(updatedWallet);

            System.out.println("dice "+dice+" and current position is "+newIndex+" remaining wallet "+updatedWallet);
        }


    }
}

class User{
    private int wallet;
    private int position;
    public User(){
        this.wallet = 1000;
        this.position = 0;
    }
//wallet
    public int getWallet() {
        return wallet;
    }

    public void setWallet(int wallet) {
        this.wallet = wallet;
    }
    //position
    public int getPosition(){
        return position;
    }
    public void setPosition(int position){
        this.position = position;
    }
}

     class Board {
        private Cell[] cells;

        public Board() {
            cells = new Cell[] {
                    // Initialize cells here
                    new EmptyCell(),
                    new TresureCell(),
                    new StartCell(),
                    new JailCell(),
                    new EmptyCell(),
                    new HouseCell(),
                    new EmptyCell(),
                    new EmptyCell(),
                    new HouseCell(),
                    new JailCell(),
                    new TresureCell(),
                    new HouseCell(),
                    new EmptyCell()

            };
        }
        public Cell getCellAt(int index){
            int position = index % cells.length;
            return cells[position];
        }
    }


// interface should be declared properly (not 'Interfaces')
interface Cell {
    public String getName();
    public int updateWallet(int wallet);
}

 class EmptyCell implements Cell{
    @Override
    public String getName() {
        return "Empty Cell";
    }

    @Override
    public int updateWallet(int wallet) {
        return wallet;
    }
}

class StartCell implements Cell{
    @Override
    public String getName() {
        return "Start Cell";
    }

    @Override
    public int updateWallet(int wallet) {
        return wallet;
    }
}

class HouseCell implements Cell{
    @Override
    public String getName() {
        return "House Cell";
    }

    @Override
    public int updateWallet(int wallet) {
        return wallet-50;
    }
}

class TresureCell implements Cell{
    @Override
    public String getName() {
        return "Treasure Cell";
    }

    @Override
    public int updateWallet(int wallet) {
        return wallet+1000;
    }
}
class JailCell implements Cell{
    @Override
    public String getName() {
        return "Jail Cell";
    }

    @Override
    public int updateWallet(int wallet) {
        return wallet-200;
    }
}
