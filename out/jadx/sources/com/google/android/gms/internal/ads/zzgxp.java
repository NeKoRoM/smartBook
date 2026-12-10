package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public abstract class zzgxp implements Iterable<Byte>, Serializable {
    public static final zzgxp zzb = new zzgxm(zzgzk.zzb);
    private int zza = 0;

    static {
        int i3 = zzgxc.zza;
    }

    zzgxp() {
    }

    private static zzgxp zzc(Iterator it, int i3) {
        if (i3 <= 0) {
            throw new IllegalArgumentException(String.format("length (%s) must be >= 1", Integer.valueOf(i3)));
        }
        if (i3 == 1) {
            return (zzgxp) it.next();
        }
        int i4 = i3 >>> 1;
        zzgxp zzgxpVarZzc = zzc(it, i4);
        zzgxp zzgxpVarZzc2 = zzc(it, i3 - i4);
        if (Integer.MAX_VALUE - zzgxpVarZzc.zzd() >= zzgxpVarZzc2.zzd()) {
            return zzhba.zzC(zzgxpVarZzc, zzgxpVarZzc2);
        }
        throw new IllegalArgumentException("ByteString would be too long: " + zzgxpVarZzc.zzd() + "+" + zzgxpVarZzc2.zzd());
    }

    static int zzq(int i3, int i4, int i5) {
        int i6 = i4 - i3;
        if ((i3 | i4 | i6 | (i5 - i4)) >= 0) {
            return i6;
        }
        if (i3 < 0) {
            throw new IndexOutOfBoundsException("Beginning index: " + i3 + " < 0");
        }
        if (i4 < i3) {
            throw new IndexOutOfBoundsException("Beginning index larger than ending index: " + i3 + ", " + i4);
        }
        throw new IndexOutOfBoundsException("End index: " + i4 + " >= " + i5);
    }

    public static zzgxn zzt() {
        return new zzgxn(128);
    }

    public static zzgxp zzu(Iterable iterable) {
        int size;
        if (iterable instanceof Collection) {
            size = ((Collection) iterable).size();
        } else {
            Iterator it = iterable.iterator();
            size = 0;
            while (it.hasNext()) {
                it.next();
                size++;
            }
        }
        return size == 0 ? zzb : zzc(iterable.iterator(), size);
    }

    public static zzgxp zzv(byte[] bArr, int i3, int i4) {
        zzq(i3, i3 + i4, bArr.length);
        byte[] bArr2 = new byte[i4];
        System.arraycopy(bArr, i3, bArr2, 0, i4);
        return new zzgxm(bArr2);
    }

    public static zzgxp zzw(String str) {
        return new zzgxm(str.getBytes(zzgzk.zza));
    }

    static void zzy(int i3, int i4) {
        if (((i4 - (i3 + 1)) | i3) < 0) {
            if (i3 < 0) {
                throw new ArrayIndexOutOfBoundsException("Index < 0: " + i3);
            }
            throw new ArrayIndexOutOfBoundsException("Index > length: " + i3 + ", " + i4);
        }
    }

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int iZzi = this.zza;
        if (iZzi == 0) {
            int iZzd = zzd();
            iZzi = zzi(iZzd, 0, iZzd);
            if (iZzi == 0) {
                iZzi = 1;
            }
            this.zza = iZzi;
        }
        return iZzi;
    }

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(zzd()), zzd() <= 50 ? zzhbl.zza(this) : zzhbl.zza(zzk(0, 47)).concat("..."));
    }

    public final byte[] zzA() {
        int iZzd = zzd();
        if (iZzd == 0) {
            return zzgzk.zzb;
        }
        byte[] bArr = new byte[iZzd];
        zze(bArr, 0, 0, iZzd);
        return bArr;
    }

    public abstract byte zza(int i3);

    abstract byte zzb(int i3);

    public abstract int zzd();

    protected abstract void zze(byte[] bArr, int i3, int i4, int i5);

    protected abstract int zzf();

    protected abstract boolean zzh();

    protected abstract int zzi(int i3, int i4, int i5);

    protected abstract int zzj(int i3, int i4, int i5);

    public abstract zzgxp zzk(int i3, int i4);

    public abstract zzgxv zzl();

    protected abstract String zzm(Charset charset);

    public abstract ByteBuffer zzn();

    abstract void zzo(zzgxg zzgxgVar) throws IOException;

    public abstract boolean zzp();

    protected final int zzr() {
        return this.zza;
    }

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: zzs, reason: merged with bridge method [inline-methods] */
    public zzgxk iterator() {
        return new zzgxh(this);
    }

    public final String zzx() {
        return zzd() == 0 ? "" : zzm(zzgzk.zza);
    }

    @Deprecated
    public final void zzz(byte[] bArr, int i3, int i4, int i5) {
        zzq(0, i5, zzd());
        zzq(i4, i4 + i5, bArr.length);
        if (i5 > 0) {
            zze(bArr, 0, i4, i5);
        }
    }
}
