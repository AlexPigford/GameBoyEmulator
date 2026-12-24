public class Memory{
    int[] memory;
    public Memory(){
        memory = new int[65536];
    }
    
    public int read(int i){
        return memory[i];
    }
    
    public void write(int i, int num){
        memory[i] = num&0xFF;
    }
}