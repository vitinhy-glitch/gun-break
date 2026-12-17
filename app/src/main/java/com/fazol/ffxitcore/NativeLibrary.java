package com.fazol.ffxitcore;

public class NativeLibrary {
    static { 
        System.loadLibrary("native-lib"); 
    }

    // Funções que o Java vai chamar
    public static native void setAimbotState(boolean state);
    public static native boolean isAimbotActive();
    public static native void setNoRecoilState(boolean state);
    public static native boolean isNoRecoilActive();
    
    // Retorna o endereço base da libUE4.so
    public static native long getGameBaseAddress(); 
}
