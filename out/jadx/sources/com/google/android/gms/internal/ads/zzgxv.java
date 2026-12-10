package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzgxv {
    public static final /* synthetic */ int zzd = 0;
    private static volatile int zze = 100;
    int zza;
    final int zzb = zze;
    zzgxw zzc;

    private zzgxv() {
    }

    /* synthetic */ zzgxv(zzgxu zzgxuVar) {
    }

    public static int zzD(int i3) {
        return (i3 >>> 1) ^ (-(i3 & 1));
    }

    public static int zzE(int i3, InputStream inputStream) throws IOException {
        if ((i3 & 128) == 0) {
            return i3;
        }
        int i4 = i3 & 127;
        int i5 = 7;
        while (i5 < 32) {
            int i6 = inputStream.read();
            if (i6 == -1) {
                throw new zzgzm("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            i4 |= (i6 & 127) << i5;
            if ((i6 & 128) == 0) {
                return i4;
            }
            i5 += 7;
        }
        while (i5 < 64) {
            int i7 = inputStream.read();
            if (i7 == -1) {
                throw new zzgzm("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            if ((i7 & 128) == 0) {
                return i4;
            }
            i5 += 7;
        }
        throw new zzgzm("CodedInputStream encountered a malformed varint.");
    }

    public static long zzF(long j3) {
        return (j3 >>> 1) ^ (-(1 & j3));
    }

    public static zzgxv zzG(InputStream inputStream, int i3) {
        if (inputStream != null) {
            return new zzgxs(inputStream, 4096, null);
        }
        byte[] bArr = zzgzk.zzb;
        int length = bArr.length;
        return zzH(bArr, 0, 0, false);
    }

    static zzgxv zzH(byte[] bArr, int i3, int i4, boolean z2) {
        zzgxq zzgxqVar = new zzgxq(bArr, i3, i4, z2, null);
        try {
            zzgxqVar.zzd(i4);
            return zzgxqVar;
        } catch (zzgzm e3) {
            throw new IllegalArgumentException(e3);
        }
    }

    public abstract boolean zzA() throws IOException;

    public abstract boolean zzB() throws IOException;

    public abstract double zza() throws IOException;

    public abstract float zzb() throws IOException;

    public abstract int zzc();

    public abstract int zzd(int i3) throws zzgzm;

    public abstract int zze() throws IOException;

    public abstract int zzf() throws IOException;

    public abstract int zzg() throws IOException;

    public abstract int zzj() throws IOException;

    public abstract int zzk() throws IOException;

    public abstract int zzl() throws IOException;

    public abstract int zzm() throws IOException;

    public abstract long zzn() throws IOException;

    public abstract long zzo() throws IOException;

    public abstract long zzs() throws IOException;

    public abstract long zzt() throws IOException;

    public abstract long zzu() throws IOException;

    public abstract zzgxp zzv() throws IOException;

    public abstract String zzw() throws IOException;

    public abstract String zzx() throws IOException;

    public abstract void zzy(int i3) throws zzgzm;

    public abstract void zzz(int i3);
}
