package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes7.dex */
public abstract class zzgyc extends zzgxg {
    private static final Logger zza = Logger.getLogger(zzgyc.class.getName());
    private static final boolean zzb = zzhbu.zzA();
    public static final /* synthetic */ int zzf = 0;
    zzgyd zze;

    private zzgyc() {
        throw null;
    }

    /* synthetic */ zzgyc(zzgyb zzgybVar) {
    }

    static int zzA(zzhai zzhaiVar, zzhbb zzhbbVar) {
        int iZzaM = ((zzgwy) zzhaiVar).zzaM(zzhbbVar);
        return zzD(iZzaM) + iZzaM;
    }

    static int zzB(int i3) {
        if (i3 > 4096) {
            return 4096;
        }
        return i3;
    }

    public static int zzC(String str) {
        int length;
        try {
            length = zzhbz.zze(str);
        } catch (zzhby unused) {
            length = str.getBytes(zzgzk.zza).length;
        }
        return zzD(length) + length;
    }

    public static int zzD(int i3) {
        return (352 - (Integer.numberOfLeadingZeros(i3) * 9)) >>> 6;
    }

    public static int zzE(long j3) {
        return (640 - (Long.numberOfLeadingZeros(j3) * 9)) >>> 6;
    }

    @Deprecated
    static int zzy(int i3, zzhai zzhaiVar, zzhbb zzhbbVar) {
        int iZzD = zzD(i3 << 3);
        return iZzD + iZzD + ((zzgwy) zzhaiVar).zzaM(zzhbbVar);
    }

    public static int zzz(zzhai zzhaiVar) {
        int iZzaY = zzhaiVar.zzaY();
        return zzD(iZzaY) + iZzaY;
    }

    public final void zzF() {
        if (zzb() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    final void zzG(String str, zzhby zzhbyVar) throws IOException {
        zza.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) zzhbyVar);
        byte[] bytes = str.getBytes(zzgzk.zza);
        try {
            int length = bytes.length;
            zzu(length);
            zza(bytes, 0, length);
        } catch (IndexOutOfBoundsException e3) {
            throw new zzgxz(e3);
        }
    }

    public abstract void zzK() throws IOException;

    public abstract void zzL(byte b3) throws IOException;

    public abstract void zzM(int i3, boolean z2) throws IOException;

    public abstract void zzN(int i3, zzgxp zzgxpVar) throws IOException;

    @Override // com.google.android.gms.internal.ads.zzgxg
    public abstract void zza(byte[] bArr, int i3, int i4) throws IOException;

    public abstract int zzb();

    public abstract void zzh(int i3, int i4) throws IOException;

    public abstract void zzi(int i3) throws IOException;

    public abstract void zzj(int i3, long j3) throws IOException;

    public abstract void zzk(long j3) throws IOException;

    public abstract void zzl(int i3, int i4) throws IOException;

    public abstract void zzm(int i3) throws IOException;

    abstract void zzn(int i3, zzhai zzhaiVar, zzhbb zzhbbVar) throws IOException;

    public abstract void zzo(int i3, zzhai zzhaiVar) throws IOException;

    public abstract void zzp(int i3, zzgxp zzgxpVar) throws IOException;

    public abstract void zzq(int i3, String str) throws IOException;

    public abstract void zzs(int i3, int i4) throws IOException;

    public abstract void zzt(int i3, int i4) throws IOException;

    public abstract void zzu(int i3) throws IOException;

    public abstract void zzv(int i3, long j3) throws IOException;

    public abstract void zzw(long j3) throws IOException;
}
