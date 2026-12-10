package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzgwx;
import com.google.android.gms.internal.ads.zzgwy;
import java.io.IOException;
import java.io.OutputStream;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public abstract class zzgwy<MessageType extends zzgwy<MessageType, BuilderType>, BuilderType extends zzgwx<MessageType, BuilderType>> implements zzhai {
    protected int zzq = 0;

    protected static <T> void zzaQ(Iterable<T> iterable, List<? super T> list) {
        zzgwx.zzbd(iterable, list);
    }

    protected static void zzaR(zzgxp zzgxpVar) throws IllegalArgumentException {
        if (!zzgxpVar.zzp()) {
            throw new IllegalArgumentException("Byte string is not UTF-8.");
        }
    }

    private String zzdI(String str) {
        return "Serializing " + getClass().getName() + " to a " + str + " threw an IOException (should never happen).";
    }

    int zzaL() {
        throw new UnsupportedOperationException();
    }

    int zzaM(zzhbb zzhbbVar) {
        return zzaL();
    }

    @Override // com.google.android.gms.internal.ads.zzhai
    public zzgxp zzaN() {
        try {
            int iZzaY = zzaY();
            zzgxp zzgxpVar = zzgxp.zzb;
            byte[] bArr = new byte[iZzaY];
            zzgxy zzgxyVar = new zzgxy(bArr, 0, iZzaY);
            zzda(zzgxyVar);
            zzgxyVar.zzF();
            return new zzgxm(bArr);
        } catch (IOException e3) {
            throw new RuntimeException(zzdI("ByteString"), e3);
        }
    }

    public zzhan zzaO() {
        throw new UnsupportedOperationException("mutableCopy() is not implemented.");
    }

    zzhbm zzaP() {
        return new zzhbm(this);
    }

    void zzaS(int i3) {
        throw new UnsupportedOperationException();
    }

    public void zzaT(OutputStream outputStream) throws IOException {
        int iZzaY = zzaY();
        zzgya zzgyaVar = new zzgya(outputStream, zzgyc.zzB(zzgyc.zzD(iZzaY) + iZzaY));
        zzgyaVar.zzu(iZzaY);
        zzda(zzgyaVar);
        zzgyaVar.zzK();
    }

    public void zzaU(OutputStream outputStream) throws IOException {
        zzgya zzgyaVar = new zzgya(outputStream, zzgyc.zzB(zzaY()));
        zzda(zzgyaVar);
        zzgyaVar.zzK();
    }

    public byte[] zzaV() {
        try {
            int iZzaY = zzaY();
            byte[] bArr = new byte[iZzaY];
            zzgxy zzgxyVar = new zzgxy(bArr, 0, iZzaY);
            zzda(zzgxyVar);
            zzgxyVar.zzF();
            return bArr;
        } catch (IOException e3) {
            throw new RuntimeException(zzdI("byte array"), e3);
        }
    }
}
