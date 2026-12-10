package com.google.android.gms.internal.play_billing;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes11.dex */
public abstract class zzgr extends zzgc {
    private static final Logger zzb = Logger.getLogger(zzgr.class.getName());
    private static final boolean zzc = zzjq.zzx();
    zzgs zza;

    private zzgr() {
        throw null;
    }

    /* synthetic */ zzgr(zzgq zzgqVar) {
    }

    public static int zzA(long j3) {
        return (640 - (Long.numberOfLeadingZeros(j3) * 9)) >>> 6;
    }

    @Deprecated
    static int zzw(int i3, zzim zzimVar, zzix zzixVar) {
        int iZzz = zzz(i3 << 3);
        return iZzz + iZzz + ((zzfv) zzimVar).zze(zzixVar);
    }

    static int zzx(zzim zzimVar, zzix zzixVar) {
        int iZze = ((zzfv) zzimVar).zze(zzixVar);
        return zzz(iZze) + iZze;
    }

    public static int zzy(String str) {
        int length;
        try {
            length = zzjt.zzc(str);
        } catch (zzjs unused) {
            length = str.getBytes(zzhp.zza).length;
        }
        return zzz(length) + length;
    }

    public static int zzz(int i3) {
        return (352 - (Integer.numberOfLeadingZeros(i3) * 9)) >>> 6;
    }

    public final void zzB() {
        if (zza() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    final void zzC(String str, zzjs zzjsVar) throws IOException {
        zzb.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) zzjsVar);
        byte[] bytes = str.getBytes(zzhp.zza);
        try {
            int length = bytes.length;
            zzt(length);
            zzl(bytes, 0, length);
        } catch (IndexOutOfBoundsException e3) {
            throw new zzgp(e3);
        }
    }

    public abstract int zza();

    public abstract void zzb(byte b3) throws IOException;

    public abstract void zzd(int i3, boolean z2) throws IOException;

    public abstract void zze(int i3, zzgk zzgkVar) throws IOException;

    public abstract void zzf(int i3, int i4) throws IOException;

    public abstract void zzg(int i3) throws IOException;

    public abstract void zzh(int i3, long j3) throws IOException;

    public abstract void zzi(long j3) throws IOException;

    public abstract void zzj(int i3, int i4) throws IOException;

    public abstract void zzk(int i3) throws IOException;

    public abstract void zzl(byte[] bArr, int i3, int i4) throws IOException;

    abstract void zzm(int i3, zzim zzimVar, zzix zzixVar) throws IOException;

    public abstract void zzn(int i3, zzim zzimVar) throws IOException;

    public abstract void zzo(int i3, zzgk zzgkVar) throws IOException;

    public abstract void zzp(int i3, String str) throws IOException;

    public abstract void zzr(int i3, int i4) throws IOException;

    public abstract void zzs(int i3, int i4) throws IOException;

    public abstract void zzt(int i3) throws IOException;

    public abstract void zzu(int i3, long j3) throws IOException;

    public abstract void zzv(long j3) throws IOException;
}
