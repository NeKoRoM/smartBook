package com.google.android.gms.internal.drive;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes10.dex */
public abstract class zzjr extends zzjb {
    private static final Logger logger = Logger.getLogger(zzjr.class.getName());
    private static final boolean zzog = zznd.zzfd();
    zzjt zzoh;

    /* JADX INFO: loaded from: classes2.dex */
    static class zza extends zzjr {
        private final byte[] buffer;
        private final int limit;
        private final int offset;
        private int position;

        zza(byte[] bArr, int i3, int i4) {
            super();
            if (bArr == null) {
                throw new NullPointerException("buffer");
            }
            if (((bArr.length - i4) | i4) < 0) {
                throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), 0, Integer.valueOf(i4)));
            }
            this.buffer = bArr;
            this.offset = 0;
            this.position = 0;
            this.limit = i4;
        }

        private final void write(byte[] bArr, int i3, int i4) throws IOException {
            try {
                System.arraycopy(bArr, i3, this.buffer, this.position, i4);
                this.position += i4;
            } catch (IndexOutOfBoundsException e3) {
                throw new zzb(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.position), Integer.valueOf(this.limit), Integer.valueOf(i4)), e3);
            }
        }

        @Override // com.google.android.gms.internal.drive.zzjr
        public final void zza(int i3, long j3) throws IOException {
            zzb(i3, 0);
            zzl(j3);
        }

        @Override // com.google.android.gms.internal.drive.zzjr
        public final void zza(int i3, zzjc zzjcVar) throws IOException {
            zzb(i3, 2);
            zza(zzjcVar);
        }

        @Override // com.google.android.gms.internal.drive.zzjr
        public final void zza(int i3, zzlq zzlqVar) throws IOException {
            zzb(1, 3);
            zzd(2, i3);
            zzb(3, 2);
            zzb(zzlqVar);
            zzb(1, 4);
        }

        @Override // com.google.android.gms.internal.drive.zzjr
        final void zza(int i3, zzlq zzlqVar, zzmf zzmfVar) throws IOException {
            zzb(i3, 2);
            zzit zzitVar = (zzit) zzlqVar;
            int iZzbm = zzitVar.zzbm();
            if (iZzbm == -1) {
                iZzbm = zzmfVar.zzn(zzitVar);
                zzitVar.zzo(iZzbm);
            }
            zzy(iZzbm);
            zzmfVar.zza(zzlqVar, this.zzoh);
        }

        @Override // com.google.android.gms.internal.drive.zzjr
        public final void zza(int i3, String str) throws IOException {
            zzb(i3, 2);
            zzl(str);
        }

        @Override // com.google.android.gms.internal.drive.zzjr
        public final void zza(zzjc zzjcVar) throws IOException {
            zzy(zzjcVar.size());
            zzjcVar.zza(this);
        }

        @Override // com.google.android.gms.internal.drive.zzjb
        public final void zza(byte[] bArr, int i3, int i4) throws IOException {
            write(bArr, i3, i4);
        }

        @Override // com.google.android.gms.internal.drive.zzjr
        public final void zzaa(int i3) throws IOException {
            try {
                byte[] bArr = this.buffer;
                int i4 = this.position;
                int i5 = i4 + 1;
                this.position = i5;
                bArr[i4] = (byte) i3;
                int i6 = i4 + 2;
                this.position = i6;
                bArr[i5] = (byte) (i3 >> 8);
                int i7 = i4 + 3;
                this.position = i7;
                bArr[i6] = (byte) (i3 >> 16);
                this.position = i4 + 4;
                bArr[i7] = (byte) (i3 >>> 24);
            } catch (IndexOutOfBoundsException e3) {
                throw new zzb(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.position), Integer.valueOf(this.limit), 1), e3);
            }
        }

        @Override // com.google.android.gms.internal.drive.zzjr
        public final void zzb(int i3, int i4) throws IOException {
            zzy((i3 << 3) | i4);
        }

        @Override // com.google.android.gms.internal.drive.zzjr
        public final void zzb(int i3, zzjc zzjcVar) throws IOException {
            zzb(1, 3);
            zzd(2, i3);
            zza(3, zzjcVar);
            zzb(1, 4);
        }

        @Override // com.google.android.gms.internal.drive.zzjr
        public final void zzb(int i3, boolean z2) throws IOException {
            zzb(i3, 0);
            zzc(z2 ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.android.gms.internal.drive.zzjr
        public final void zzb(zzlq zzlqVar) throws IOException {
            zzy(zzlqVar.zzcx());
            zzlqVar.zzb(this);
        }

        @Override // com.google.android.gms.internal.drive.zzjr
        public final void zzc(byte b3) throws IOException {
            try {
                byte[] bArr = this.buffer;
                int i3 = this.position;
                this.position = i3 + 1;
                bArr[i3] = b3;
            } catch (IndexOutOfBoundsException e3) {
                throw new zzb(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.position), Integer.valueOf(this.limit), 1), e3);
            }
        }

        @Override // com.google.android.gms.internal.drive.zzjr
        public final void zzc(int i3, int i4) throws IOException {
            zzb(i3, 0);
            zzx(i4);
        }

        @Override // com.google.android.gms.internal.drive.zzjr
        public final void zzc(int i3, long j3) throws IOException {
            zzb(i3, 1);
            zzn(j3);
        }

        @Override // com.google.android.gms.internal.drive.zzjr
        public final int zzca() {
            return this.limit - this.position;
        }

        @Override // com.google.android.gms.internal.drive.zzjr
        public final void zzd(int i3, int i4) throws IOException {
            zzb(i3, 0);
            zzy(i4);
        }

        @Override // com.google.android.gms.internal.drive.zzjr
        public final void zzd(byte[] bArr, int i3, int i4) throws IOException {
            zzy(i4);
            write(bArr, 0, i4);
        }

        @Override // com.google.android.gms.internal.drive.zzjr
        public final void zzf(int i3, int i4) throws IOException {
            zzb(i3, 5);
            zzaa(i4);
        }

        @Override // com.google.android.gms.internal.drive.zzjr
        public final void zzl(long j3) throws IOException {
            if (zzjr.zzog && zzca() >= 10) {
                while ((j3 & (-128)) != 0) {
                    byte[] bArr = this.buffer;
                    int i3 = this.position;
                    this.position = i3 + 1;
                    zznd.zza(bArr, i3, (byte) ((((int) j3) & 127) | 128));
                    j3 >>>= 7;
                }
                byte[] bArr2 = this.buffer;
                int i4 = this.position;
                this.position = 1 + i4;
                zznd.zza(bArr2, i4, (byte) j3);
                return;
            }
            while ((j3 & (-128)) != 0) {
                try {
                    byte[] bArr3 = this.buffer;
                    int i5 = this.position;
                    this.position = i5 + 1;
                    bArr3[i5] = (byte) ((((int) j3) & 127) | 128);
                    j3 >>>= 7;
                } catch (IndexOutOfBoundsException e3) {
                    throw new zzb(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.position), Integer.valueOf(this.limit), 1), e3);
                }
            }
            byte[] bArr4 = this.buffer;
            int i6 = this.position;
            this.position = i6 + 1;
            bArr4[i6] = (byte) j3;
        }

        @Override // com.google.android.gms.internal.drive.zzjr
        public final void zzl(String str) throws IOException {
            int i3 = this.position;
            try {
                int iZzad = zzjr.zzad(str.length() * 3);
                int iZzad2 = zzjr.zzad(str.length());
                if (iZzad2 != iZzad) {
                    zzy(zznf.zza(str));
                    this.position = zznf.zza(str, this.buffer, this.position, zzca());
                    return;
                }
                int i4 = i3 + iZzad2;
                this.position = i4;
                int iZza = zznf.zza(str, this.buffer, i4, zzca());
                this.position = i3;
                zzy((iZza - i3) - iZzad2);
                this.position = iZza;
            } catch (zznj e3) {
                this.position = i3;
                zza(str, e3);
            } catch (IndexOutOfBoundsException e4) {
                throw new zzb(e4);
            }
        }

        @Override // com.google.android.gms.internal.drive.zzjr
        public final void zzn(long j3) throws IOException {
            try {
                byte[] bArr = this.buffer;
                int i3 = this.position;
                int i4 = i3 + 1;
                this.position = i4;
                bArr[i3] = (byte) j3;
                int i5 = i3 + 2;
                this.position = i5;
                bArr[i4] = (byte) (j3 >> 8);
                int i6 = i3 + 3;
                this.position = i6;
                bArr[i5] = (byte) (j3 >> 16);
                int i7 = i3 + 4;
                this.position = i7;
                bArr[i6] = (byte) (j3 >> 24);
                int i8 = i3 + 5;
                this.position = i8;
                bArr[i7] = (byte) (j3 >> 32);
                int i9 = i3 + 6;
                this.position = i9;
                bArr[i8] = (byte) (j3 >> 40);
                int i10 = i3 + 7;
                this.position = i10;
                bArr[i9] = (byte) (j3 >> 48);
                this.position = i3 + 8;
                bArr[i10] = (byte) (j3 >> 56);
            } catch (IndexOutOfBoundsException e3) {
                throw new zzb(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.position), Integer.valueOf(this.limit), 1), e3);
            }
        }

        @Override // com.google.android.gms.internal.drive.zzjr
        public final void zzx(int i3) throws IOException {
            if (i3 >= 0) {
                zzy(i3);
            } else {
                zzl(i3);
            }
        }

        @Override // com.google.android.gms.internal.drive.zzjr
        public final void zzy(int i3) throws IOException {
            if (!zzjr.zzog || zzix.zzbr() || zzca() < 5) {
                while ((i3 & (-128)) != 0) {
                    try {
                        byte[] bArr = this.buffer;
                        int i4 = this.position;
                        this.position = i4 + 1;
                        bArr[i4] = (byte) ((i3 & 127) | 128);
                        i3 >>>= 7;
                    } catch (IndexOutOfBoundsException e3) {
                        throw new zzb(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.position), Integer.valueOf(this.limit), 1), e3);
                    }
                }
                byte[] bArr2 = this.buffer;
                int i5 = this.position;
                this.position = i5 + 1;
                bArr2[i5] = (byte) i3;
                return;
            }
            if ((i3 & (-128)) == 0) {
                byte[] bArr3 = this.buffer;
                int i6 = this.position;
                this.position = 1 + i6;
                zznd.zza(bArr3, i6, (byte) i3);
                return;
            }
            byte[] bArr4 = this.buffer;
            int i7 = this.position;
            this.position = i7 + 1;
            zznd.zza(bArr4, i7, (byte) (i3 | 128));
            int i8 = i3 >>> 7;
            if ((i8 & (-128)) == 0) {
                byte[] bArr5 = this.buffer;
                int i9 = this.position;
                this.position = 1 + i9;
                zznd.zza(bArr5, i9, (byte) i8);
                return;
            }
            byte[] bArr6 = this.buffer;
            int i10 = this.position;
            this.position = i10 + 1;
            zznd.zza(bArr6, i10, (byte) (i8 | 128));
            int i11 = i3 >>> 14;
            if ((i11 & (-128)) == 0) {
                byte[] bArr7 = this.buffer;
                int i12 = this.position;
                this.position = 1 + i12;
                zznd.zza(bArr7, i12, (byte) i11);
                return;
            }
            byte[] bArr8 = this.buffer;
            int i13 = this.position;
            this.position = i13 + 1;
            zznd.zza(bArr8, i13, (byte) (i11 | 128));
            int i14 = i3 >>> 21;
            if ((i14 & (-128)) == 0) {
                byte[] bArr9 = this.buffer;
                int i15 = this.position;
                this.position = 1 + i15;
                zznd.zza(bArr9, i15, (byte) i14);
                return;
            }
            byte[] bArr10 = this.buffer;
            int i16 = this.position;
            this.position = i16 + 1;
            zznd.zza(bArr10, i16, (byte) (i14 | 128));
            byte[] bArr11 = this.buffer;
            int i17 = this.position;
            this.position = 1 + i17;
            zznd.zza(bArr11, i17, (byte) (i3 >>> 28));
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    public static class zzb extends IOException {
        zzb() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }

        /* JADX WARN: Illegal instructions before constructor call */
        zzb(String str, Throwable th) {
            String strValueOf = String.valueOf(str);
            super(strValueOf.length() != 0 ? "CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(strValueOf) : new String("CodedOutputStream was writing to a flat byte array and ran out of space.: "), th);
        }

        zzb(Throwable th) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.", th);
        }
    }

    private zzjr() {
    }

    public static int zza(int i3, zzkx zzkxVar) {
        int iZzab = zzab(i3);
        int iZzcx = zzkxVar.zzcx();
        return iZzab + zzad(iZzcx) + iZzcx;
    }

    public static int zza(zzkx zzkxVar) {
        int iZzcx = zzkxVar.zzcx();
        return zzad(iZzcx) + iZzcx;
    }

    static int zza(zzlq zzlqVar, zzmf zzmfVar) {
        zzit zzitVar = (zzit) zzlqVar;
        int iZzbm = zzitVar.zzbm();
        if (iZzbm == -1) {
            iZzbm = zzmfVar.zzn(zzitVar);
            zzitVar.zzo(iZzbm);
        }
        return zzad(iZzbm) + iZzbm;
    }

    public static int zzab(int i3) {
        return zzad(i3 << 3);
    }

    public static int zzac(int i3) {
        if (i3 >= 0) {
            return zzad(i3);
        }
        return 10;
    }

    public static int zzad(int i3) {
        if ((i3 & (-128)) == 0) {
            return 1;
        }
        if ((i3 & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i3) == 0) {
            return 3;
        }
        return (i3 & (-268435456)) == 0 ? 4 : 5;
    }

    public static int zzae(int i3) {
        return zzad(zzai(i3));
    }

    public static int zzaf(int i3) {
        return 4;
    }

    public static int zzag(int i3) {
        return 4;
    }

    public static int zzah(int i3) {
        return zzac(i3);
    }

    private static int zzai(int i3) {
        return (i3 >> 31) ^ (i3 << 1);
    }

    @Deprecated
    public static int zzaj(int i3) {
        return zzad(i3);
    }

    public static int zzb(double d3) {
        return 8;
    }

    public static int zzb(float f3) {
        return 4;
    }

    public static int zzb(int i3, double d3) {
        return zzab(i3) + 8;
    }

    public static int zzb(int i3, float f3) {
        return zzab(i3) + 4;
    }

    public static int zzb(int i3, zzkx zzkxVar) {
        return (zzab(1) << 1) + zzh(2, i3) + zza(3, zzkxVar);
    }

    public static int zzb(int i3, zzlq zzlqVar) {
        return (zzab(1) << 1) + zzh(2, i3) + zzab(3) + zzc(zzlqVar);
    }

    static int zzb(int i3, zzlq zzlqVar, zzmf zzmfVar) {
        return zzab(i3) + zza(zzlqVar, zzmfVar);
    }

    public static int zzb(int i3, String str) {
        return zzab(i3) + zzm(str);
    }

    public static int zzb(zzjc zzjcVar) {
        int size = zzjcVar.size();
        return zzad(size) + size;
    }

    public static zzjr zzb(byte[] bArr) {
        return new zza(bArr, 0, bArr.length);
    }

    public static int zzc(int i3, zzjc zzjcVar) {
        int iZzab = zzab(i3);
        int size = zzjcVar.size();
        return iZzab + zzad(size) + size;
    }

    @Deprecated
    static int zzc(int i3, zzlq zzlqVar, zzmf zzmfVar) {
        int iZzab = zzab(i3) << 1;
        zzit zzitVar = (zzit) zzlqVar;
        int iZzbm = zzitVar.zzbm();
        if (iZzbm == -1) {
            iZzbm = zzmfVar.zzn(zzitVar);
            zzitVar.zzo(iZzbm);
        }
        return iZzab + iZzbm;
    }

    public static int zzc(int i3, boolean z2) {
        return zzab(i3) + 1;
    }

    public static int zzc(zzlq zzlqVar) {
        int iZzcx = zzlqVar.zzcx();
        return zzad(iZzcx) + iZzcx;
    }

    public static int zzc(byte[] bArr) {
        int length = bArr.length;
        return zzad(length) + length;
    }

    public static int zzd(int i3, long j3) {
        return zzab(i3) + zzp(j3);
    }

    public static int zzd(int i3, zzjc zzjcVar) {
        return (zzab(1) << 1) + zzh(2, i3) + zzc(3, zzjcVar);
    }

    @Deprecated
    public static int zzd(zzlq zzlqVar) {
        return zzlqVar.zzcx();
    }

    public static int zzd(boolean z2) {
        return 1;
    }

    public static int zze(int i3, long j3) {
        return zzab(i3) + zzp(j3);
    }

    public static int zzf(int i3, long j3) {
        return zzab(i3) + zzp(zzt(j3));
    }

    public static int zzg(int i3, int i4) {
        return zzab(i3) + zzac(i4);
    }

    public static int zzg(int i3, long j3) {
        return zzab(i3) + 8;
    }

    public static int zzh(int i3, int i4) {
        return zzab(i3) + zzad(i4);
    }

    public static int zzh(int i3, long j3) {
        return zzab(i3) + 8;
    }

    public static int zzi(int i3, int i4) {
        return zzab(i3) + zzad(zzai(i4));
    }

    public static int zzj(int i3, int i4) {
        return zzab(i3) + 4;
    }

    public static int zzk(int i3, int i4) {
        return zzab(i3) + 4;
    }

    public static int zzl(int i3, int i4) {
        return zzab(i3) + zzac(i4);
    }

    public static int zzm(String str) {
        int length;
        try {
            length = zznf.zza(str);
        } catch (zznj unused) {
            length = str.getBytes(zzkm.UTF_8).length;
        }
        return zzad(length) + length;
    }

    public static int zzo(long j3) {
        return zzp(j3);
    }

    public static int zzp(long j3) {
        int i3;
        if (((-128) & j3) == 0) {
            return 1;
        }
        if (j3 < 0) {
            return 10;
        }
        if (((-34359738368L) & j3) != 0) {
            j3 >>>= 28;
            i3 = 6;
        } else {
            i3 = 2;
        }
        if (((-2097152) & j3) != 0) {
            i3 += 2;
            j3 >>>= 14;
        }
        return (j3 & (-16384)) != 0 ? i3 + 1 : i3;
    }

    public static int zzq(long j3) {
        return zzp(zzt(j3));
    }

    public static int zzr(long j3) {
        return 8;
    }

    public static int zzs(long j3) {
        return 8;
    }

    private static long zzt(long j3) {
        return (j3 >> 63) ^ (j3 << 1);
    }

    public final void zza(double d3) throws IOException {
        zzn(Double.doubleToRawLongBits(d3));
    }

    public final void zza(float f3) throws IOException {
        zzaa(Float.floatToRawIntBits(f3));
    }

    public final void zza(int i3, double d3) throws IOException {
        zzc(i3, Double.doubleToRawLongBits(d3));
    }

    public final void zza(int i3, float f3) throws IOException {
        zzf(i3, Float.floatToRawIntBits(f3));
    }

    public abstract void zza(int i3, long j3) throws IOException;

    public abstract void zza(int i3, zzjc zzjcVar) throws IOException;

    public abstract void zza(int i3, zzlq zzlqVar) throws IOException;

    abstract void zza(int i3, zzlq zzlqVar, zzmf zzmfVar) throws IOException;

    public abstract void zza(int i3, String str) throws IOException;

    public abstract void zza(zzjc zzjcVar) throws IOException;

    final void zza(String str, zznj zznjVar) throws IOException {
        logger.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) zznjVar);
        byte[] bytes = str.getBytes(zzkm.UTF_8);
        try {
            zzy(bytes.length);
            zza(bytes, 0, bytes.length);
        } catch (zzb e3) {
            throw e3;
        } catch (IndexOutOfBoundsException e4) {
            throw new zzb(e4);
        }
    }

    public abstract void zzaa(int i3) throws IOException;

    public abstract void zzb(int i3, int i4) throws IOException;

    public final void zzb(int i3, long j3) throws IOException {
        zza(i3, zzt(j3));
    }

    public abstract void zzb(int i3, zzjc zzjcVar) throws IOException;

    public abstract void zzb(int i3, boolean z2) throws IOException;

    public abstract void zzb(zzlq zzlqVar) throws IOException;

    public abstract void zzc(byte b3) throws IOException;

    public abstract void zzc(int i3, int i4) throws IOException;

    public abstract void zzc(int i3, long j3) throws IOException;

    public final void zzc(boolean z2) throws IOException {
        zzc(z2 ? (byte) 1 : (byte) 0);
    }

    public abstract int zzca();

    public final void zzcb() {
        if (zzca() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    public abstract void zzd(int i3, int i4) throws IOException;

    abstract void zzd(byte[] bArr, int i3, int i4) throws IOException;

    public final void zze(int i3, int i4) throws IOException {
        zzd(i3, zzai(i4));
    }

    public abstract void zzf(int i3, int i4) throws IOException;

    public abstract void zzl(long j3) throws IOException;

    public abstract void zzl(String str) throws IOException;

    public final void zzm(long j3) throws IOException {
        zzl(zzt(j3));
    }

    public abstract void zzn(long j3) throws IOException;

    public abstract void zzx(int i3) throws IOException;

    public abstract void zzy(int i3) throws IOException;

    public final void zzz(int i3) throws IOException {
        zzy(zzai(i3));
    }
}
