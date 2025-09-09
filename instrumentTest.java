public class instrumentTest {
    public static void main(String[] args) {
        instrument piano = new instrument("piano", 2000000);
        instrument drum = new instrument("drum", 1500000);

        piano.display();
        System.out.println();
        drum.display();
        
    }
    
}
