public class CPU{
    int a,b,c,d,e,h,l;
    int PC;
    int SP;
    int z, n, hc, ca;
    Memory mem;
    public CPU(){
        a = 1;
        z =1;
        h = 1;
        ca = 1;
        c = 0x13;
        e = 0xD8;
        hc = 1;
        l = 0x4D;
        SP = 0xFFFE;
        PC = 0x100;
        mem = new Memory();
    }

    public void cycle(){
        int code = fetchByte();

        execute(code);
    }

    public void execute(int code){
        if(code == 0x00){

        }
        else if(code == 0x76){
            
        }
        else if(code == 0x3E){
            int second = fetchByte();
            a = second;
        }
        else if(code == 6){
            int second = fetchByte();
            b= second;
        }
        else if(code == 0x0E){
            int second = fetchByte();
            c = second;
        }
        else if(code == 0x16){
            int second = fetchByte();
            d = second;
        }
        else if(code == 0x1E){
            int second = fetchByte();
            e = second;
        }
        else if(code == 0x26){
            int second = fetchByte();
            h = second;
        }
        else if(code == 0x2E){
            int second = fetchByte();
            l = second;
        }
        else if(code >= 0x40 && code <= 0x7F){
            setRegister(code>>3&7,getRegister(code&7));
        }
        else{
            System.out.println("unknown code: " + code);
        }
    }
    
    public void setRegister(int i, int other){
        
        if(i == 0){
            b = other;
        }
        else if(i == 1){
            c = other;
        }
        else if(i == 2){
             d = other;
        }
        else if(i == 3){
             e = other;
        }
        else if(i == 4){
             h = other;
        }
        else if(i == 5){
             l = other;
        }
        else if(i == 6){
             mem.write(HL(), other);
        }
        else if(i == 7){
             a = other;
        }
    }
    
    public int getRegister(int i){
        if(i == 0){
            return b;
        }
        else if(i == 1){
            return c;
        }
        else if(i == 2){
            return d;
        }
        else if(i == 3){
            return e;
        }
        else if(i == 4){
            return h;
        }
        else if(i == 5){
            return l;
        }
        else if(i == 6){
            return mem.read(HL());
        }
        else if(i == 7){
            return a;
        }
        return 0;
    }
    
    public int fetchByte(){
        return mem.read(PC++)&0xFF;
    }

    public int fetchShort(){
        return (mem.read(PC++) | mem.read(PC++)<<8)&0xFFFF;
    }

    public int F(){
        return z<<7 | n<<6 | hc<<5 | ca<<4;
    }

    public int AF(){
        return a<<8|F();
    }

    public int BC(){
        return b<<8|c;
    }

    public int DE(){
        return d<<8|e;
    }

    public int HL(){
        return h<<8 | l;
    }

    public void setAF(int num){
        a = num>>8 & 0xFF;
        z = num>>7&1;
        n = num>>6&1;
        hc = num>>5&1;
        ca = num>>4&1;
    }

    public void setBC(int num){
        b = num>>8 & 0xFF;
        c = num&0xFF;
    }

    public void setDE(int num){
        d = num>>8 & 0xFF;
        e = num&0xFF;
    }

    public void setHL(int num){
        h = num>>8 & 0xFF;
        l = num&0xFF;
    }
}