package com.google.android.gms.internal.ads;

import com.applovin.exoplayer2.common.base.Ascii;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes9.dex */
final class zzgxt extends zzgxv {
    private final ByteBuffer zze;
    private final long zzf;
    private long zzg;
    private long zzh;
    private final long zzi;
    private int zzj;
    private int zzk;
    private int zzl;

    /* synthetic */ zzgxt(ByteBuffer byteBuffer, boolean z2, zzgxu zzgxuVar) {
        super(null);
        this.zzl = Integer.MAX_VALUE;
        this.zze = byteBuffer;
        long jZze = zzhbu.zze(byteBuffer);
        this.zzf = jZze;
        this.zzg = ((long) byteBuffer.limit()) + jZze;
        long jPosition = jZze + ((long) byteBuffer.position());
        this.zzh = jPosition;
        this.zzi = jPosition;
    }

    private final int zzC() {
        return (int) (this.zzg - this.zzh);
    }

    private final void zzI() {
        long j3 = this.zzg + ((long) this.zzj);
        this.zzg = j3;
        int i3 = (int) (j3 - this.zzi);
        int i4 = this.zzl;
        if (i3 <= i4) {
            this.zzj = 0;
            return;
        }
        int i5 = i3 - i4;
        this.zzj = i5;
        this.zzg = j3 - ((long) i5);
    }

    @Override // com.google.android.gms.internal.ads.zzgxv
    public final boolean zzA() throws IOException {
        return this.zzh == this.zzg;
    }

    @Override // com.google.android.gms.internal.ads.zzgxv
    public final boolean zzB() throws IOException {
        return zzq() != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzgxv
    public final double zza() throws IOException {
        return Double.longBitsToDouble(zzp());
    }

    @Override // com.google.android.gms.internal.ads.zzgxv
    public final float zzb() throws IOException {
        return Float.intBitsToFloat(zzh());
    }

    @Override // com.google.android.gms.internal.ads.zzgxv
    public final int zzc() {
        return (int) (this.zzh - this.zzi);
    }

    @Override // com.google.android.gms.internal.ads.zzgxv
    public final int zzd(int i3) throws zzgzm {
        if (i3 < 0) {
            throw new zzgzm("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int iZzc = i3 + zzc();
        int i4 = this.zzl;
        if (iZzc > i4) {
            throw new zzgzm("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.zzl = iZzc;
        zzI();
        return i4;
    }

    @Override // com.google.android.gms.internal.ads.zzgxv
    public final int zze() throws IOException {
        return zzi();
    }

    @Override // com.google.android.gms.internal.ads.zzgxv
    public final int zzf() throws IOException {
        return zzh();
    }

    @Override // com.google.android.gms.internal.ads.zzgxv
    public final int zzg() throws IOException {
        return zzi();
    }

    public final int zzh() throws IOException {
        long j3 = this.zzh;
        if (this.zzg - j3 < 4) {
            throw new zzgzm("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.zzh = 4 + j3;
        int iZza = zzhbu.zza(j3) & 255;
        int iZza2 = zzhbu.zza(1 + j3) & 255;
        int iZza3 = zzhbu.zza(2 + j3) & 255;
        return ((zzhbu.zza(j3 + 3) & 255) << 24) | (iZza2 << 8) | iZza | (iZza3 << 16);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0089, code lost:
    
        if (com.google.android.gms.internal.ads.zzhbu.zza(r3) >= 0) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int zzi() throws IOException {
        int i3;
        long j3 = this.zzh;
        if (this.zzg != j3) {
            long j4 = 1 + j3;
            byte bZza = zzhbu.zza(j3);
            if (bZza >= 0) {
                this.zzh = j4;
                return bZza;
            }
            if (this.zzg - j4 >= 9) {
                long j5 = 2 + j3;
                int iZza = (zzhbu.zza(j4) << 7) ^ bZza;
                if (iZza < 0) {
                    i3 = iZza ^ (-128);
                } else {
                    long j6 = 3 + j3;
                    int iZza2 = iZza ^ (zzhbu.zza(j5) << Ascii.f52490SO);
                    if (iZza2 >= 0) {
                        i3 = iZza2 ^ 16256;
                    } else {
                        j5 = 4 + j3;
                        int iZza3 = iZza2 ^ (zzhbu.zza(j6) << Ascii.NAK);
                        if (iZza3 < 0) {
                            i3 = (-2080896) ^ iZza3;
                        } else {
                            j6 = 5 + j3;
                            byte bZza2 = zzhbu.zza(j5);
                            int i4 = (iZza3 ^ (bZza2 << Ascii.f52483FS)) ^ 266354560;
                            if (bZza2 < 0) {
                                j5 = 6 + j3;
                                if (zzhbu.zza(j6) < 0) {
                                    j6 = 7 + j3;
                                    if (zzhbu.zza(j5) < 0) {
                                        j5 = 8 + j3;
                                        if (zzhbu.zza(j6) < 0) {
                                            j6 = j3 + 9;
                                            if (zzhbu.zza(j5) < 0) {
                                                j5 = 10 + j3;
                                            }
                                        }
                                    }
                                }
                                i3 = i4;
                            }
                            i3 = i4;
                        }
                    }
                    j5 = j6;
                }
                this.zzh = j5;
                return i3;
            }
        }
        return (int) zzr();
    }

    @Override // com.google.android.gms.internal.ads.zzgxv
    public final int zzj() throws IOException {
        return zzh();
    }

    @Override // com.google.android.gms.internal.ads.zzgxv
    public final int zzk() throws IOException {
        return zzgxv.zzD(zzi());
    }

    @Override // com.google.android.gms.internal.ads.zzgxv
    public final int zzl() throws IOException {
        if (zzA()) {
            this.zzk = 0;
            return 0;
        }
        int iZzi = zzi();
        this.zzk = iZzi;
        if ((iZzi >>> 3) != 0) {
            return iZzi;
        }
        throw new zzgzm("Protocol message contained an invalid tag (zero).");
    }

    @Override // com.google.android.gms.internal.ads.zzgxv
    public final int zzm() throws IOException {
        return zzi();
    }

    @Override // com.google.android.gms.internal.ads.zzgxv
    public final long zzn() throws IOException {
        return zzp();
    }

    @Override // com.google.android.gms.internal.ads.zzgxv
    public final long zzo() throws IOException {
        return zzq();
    }

    public final long zzp() throws IOException {
        long j3 = this.zzh;
        if (this.zzg - j3 < 8) {
            throw new zzgzm("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.zzh = 8 + j3;
        long jZza = zzhbu.zza(j3);
        long jZza2 = zzhbu.zza(1 + j3);
        long jZza3 = zzhbu.zza(2 + j3);
        long jZza4 = zzhbu.zza(3 + j3);
        long jZza5 = zzhbu.zza(4 + j3);
        return ((((long) zzhbu.zza(j3 + 7)) & 255) << 56) | (jZza & 255) | ((jZza2 & 255) << 8) | ((jZza3 & 255) << 16) | ((jZza4 & 255) << 24) | ((jZza5 & 255) << 32) | ((zzhbu.zza(5 + j3) & 255) << 40) | ((zzhbu.zza(6 + j3) & 255) << 48);
    }

    public final long zzq() throws IOException {
        long j3;
        long j4;
        int i3;
        long j5 = this.zzh;
        if (this.zzg != j5) {
            long j6 = 1 + j5;
            byte bZza = zzhbu.zza(j5);
            if (bZza >= 0) {
                this.zzh = j6;
                return bZza;
            }
            if (this.zzg - j6 >= 9) {
                long j7 = 2 + j5;
                int iZza = (zzhbu.zza(j6) << 7) ^ bZza;
                if (iZza >= 0) {
                    long j8 = 3 + j5;
                    int iZza2 = iZza ^ (zzhbu.zza(j7) << Ascii.f52490SO);
                    if (iZza2 < 0) {
                        j7 = 4 + j5;
                        int iZza3 = iZza2 ^ (zzhbu.zza(j8) << Ascii.NAK);
                        if (iZza3 < 0) {
                            i3 = (-2080896) ^ iZza3;
                        } else {
                            j8 = 5 + j5;
                            long jZza = (((long) zzhbu.zza(j7)) << 28) ^ ((long) iZza3);
                            if (jZza >= 0) {
                                j3 = 266354560 ^ jZza;
                            } else {
                                long j9 = 6 + j5;
                                long jZza2 = (((long) zzhbu.zza(j8)) << 35) ^ jZza;
                                if (jZza2 < 0) {
                                    j4 = -34093383808L;
                                } else {
                                    j7 = j5 + 7;
                                    long jZza3 = jZza2 ^ (((long) zzhbu.zza(j9)) << 42);
                                    if (jZza3 >= 0) {
                                        j3 = 4363953127296L ^ jZza3;
                                    } else {
                                        j9 = 8 + j5;
                                        jZza2 = jZza3 ^ (((long) zzhbu.zza(j7)) << 49);
                                        if (jZza2 < 0) {
                                            j4 = -558586000294016L;
                                        } else {
                                            j7 = j5 + 9;
                                            long jZza4 = (jZza2 ^ (((long) zzhbu.zza(j9)) << 56)) ^ 71499008037633920L;
                                            if (jZza4 < 0) {
                                                long j10 = j5 + 10;
                                                if (zzhbu.zza(j7) >= 0) {
                                                    j7 = j10;
                                                }
                                            }
                                            j3 = jZza4;
                                        }
                                    }
                                }
                                j3 = j4 ^ jZza2;
                                j7 = j9;
                            }
                        }
                        this.zzh = j7;
                        return j3;
                    }
                    j3 = iZza2 ^ 16256;
                    j7 = j8;
                    this.zzh = j7;
                    return j3;
                }
                i3 = iZza ^ (-128);
                j3 = i3;
                this.zzh = j7;
                return j3;
            }
        }
        return zzr();
    }

    final long zzr() throws IOException {
        long j3 = 0;
        for (int i3 = 0; i3 < 64; i3 += 7) {
            long j4 = this.zzh;
            if (j4 == this.zzg) {
                throw new zzgzm("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            this.zzh = 1 + j4;
            byte bZza = zzhbu.zza(j4);
            j3 |= ((long) (bZza & Ascii.DEL)) << i3;
            if ((bZza & 128) == 0) {
                return j3;
            }
        }
        throw new zzgzm("CodedInputStream encountered a malformed varint.");
    }

    @Override // com.google.android.gms.internal.ads.zzgxv
    public final long zzs() throws IOException {
        return zzp();
    }

    @Override // com.google.android.gms.internal.ads.zzgxv
    public final long zzt() throws IOException {
        return zzgxv.zzF(zzq());
    }

    @Override // com.google.android.gms.internal.ads.zzgxv
    public final long zzu() throws IOException {
        return zzq();
    }

    @Override // com.google.android.gms.internal.ads.zzgxv
    public final zzgxp zzv() throws IOException {
        int iZzi = zzi();
        if (iZzi <= 0 || iZzi > zzC()) {
            if (iZzi == 0) {
                return zzgxp.zzb;
            }
            if (iZzi < 0) {
                throw new zzgzm("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            throw new zzgzm("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        byte[] bArr = new byte[iZzi];
        long j3 = iZzi;
        zzhbu.zzo(this.zzh, bArr, 0L, j3);
        this.zzh += j3;
        return new zzgxm(bArr);
    }

    @Override // com.google.android.gms.internal.ads.zzgxv
    public final String zzw() throws IOException {
        int iZzi = zzi();
        if (iZzi <= 0 || iZzi > zzC()) {
            if (iZzi == 0) {
                return "";
            }
            if (iZzi < 0) {
                throw new zzgzm("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            throw new zzgzm("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        byte[] bArr = new byte[iZzi];
        long j3 = iZzi;
        zzhbu.zzo(this.zzh, bArr, 0L, j3);
        String str = new String(bArr, zzgzk.zza);
        this.zzh += j3;
        return str;
    }

    @Override // com.google.android.gms.internal.ads.zzgxv
    public final String zzx() throws IOException {
        int iZzi = zzi();
        if (iZzi > 0 && iZzi <= zzC()) {
            String strZzg = zzhbz.zzg(this.zze, (int) (this.zzh - this.zzf), iZzi);
            this.zzh += (long) iZzi;
            return strZzg;
        }
        if (iZzi == 0) {
            return "";
        }
        if (iZzi <= 0) {
            throw new zzgzm("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        throw new zzgzm("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    @Override // com.google.android.gms.internal.ads.zzgxv
    public final void zzy(int i3) throws zzgzm {
        if (this.zzk != i3) {
            throw new zzgzm("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgxv
    public final void zzz(int i3) {
        this.zzl = i3;
        zzI();
    }
}
