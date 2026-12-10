package com.google.android.gms.internal.ads;

import com.applovin.exoplayer2.common.base.Ascii;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
final class zzgxr extends zzgxv {
    private final Iterable zze;
    private final Iterator zzf;
    private ByteBuffer zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private long zzm;
    private long zzn;
    private long zzo;

    /* synthetic */ zzgxr(Iterable iterable, int i3, boolean z2, zzgxu zzgxuVar) {
        super(null);
        this.zzj = Integer.MAX_VALUE;
        this.zzh = i3;
        this.zze = iterable;
        this.zzf = iterable.iterator();
        this.zzl = 0;
        if (i3 != 0) {
            zzM();
            return;
        }
        this.zzg = zzgzk.zzc;
        this.zzm = 0L;
        this.zzn = 0L;
        this.zzo = 0L;
    }

    private final int zzI() {
        return (int) ((((long) (this.zzh - this.zzl)) - this.zzm) + this.zzn);
    }

    private final void zzJ() throws zzgzm {
        if (!this.zzf.hasNext()) {
            throw new zzgzm("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        zzM();
    }

    private final void zzK(byte[] bArr, int i3, int i4) throws IOException {
        if (i4 > zzI()) {
            if (i4 > 0) {
                throw new zzgzm("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            return;
        }
        int i5 = i4;
        while (i5 > 0) {
            if (this.zzo - this.zzm == 0) {
                zzJ();
            }
            int iMin = Math.min(i5, (int) (this.zzo - this.zzm));
            long j3 = iMin;
            zzhbu.zzo(this.zzm, bArr, i4 - i5, j3);
            i5 -= iMin;
            this.zzm += j3;
        }
    }

    private final void zzL() {
        int i3 = this.zzh + this.zzi;
        this.zzh = i3;
        int i4 = this.zzj;
        if (i3 <= i4) {
            this.zzi = 0;
            return;
        }
        int i5 = i3 - i4;
        this.zzi = i5;
        this.zzh = i3 - i5;
    }

    private final void zzM() {
        ByteBuffer byteBuffer = (ByteBuffer) this.zzf.next();
        this.zzg = byteBuffer;
        this.zzl += (int) (this.zzm - this.zzn);
        long jPosition = byteBuffer.position();
        this.zzm = jPosition;
        this.zzn = jPosition;
        this.zzo = this.zzg.limit();
        long jZze = zzhbu.zze(this.zzg);
        this.zzm += jZze;
        this.zzn += jZze;
        this.zzo += jZze;
    }

    @Override // com.google.android.gms.internal.ads.zzgxv
    public final boolean zzA() throws IOException {
        return (((long) this.zzl) + this.zzm) - this.zzn == ((long) this.zzh);
    }

    @Override // com.google.android.gms.internal.ads.zzgxv
    public final boolean zzB() throws IOException {
        return zzr() != 0;
    }

    final long zzC() throws IOException {
        long j3 = 0;
        for (int i3 = 0; i3 < 64; i3 += 7) {
            byte bZzh = zzh();
            j3 |= ((long) (bZzh & Ascii.DEL)) << i3;
            if ((bZzh & 128) == 0) {
                return j3;
            }
        }
        throw new zzgzm("CodedInputStream encountered a malformed varint.");
    }

    @Override // com.google.android.gms.internal.ads.zzgxv
    public final double zza() throws IOException {
        return Double.longBitsToDouble(zzq());
    }

    @Override // com.google.android.gms.internal.ads.zzgxv
    public final float zzb() throws IOException {
        return Float.intBitsToFloat(zzi());
    }

    @Override // com.google.android.gms.internal.ads.zzgxv
    public final int zzc() {
        return (int) ((((long) this.zzl) + this.zzm) - this.zzn);
    }

    @Override // com.google.android.gms.internal.ads.zzgxv
    public final int zzd(int i3) throws zzgzm {
        if (i3 < 0) {
            throw new zzgzm("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int iZzc = i3 + zzc();
        int i4 = this.zzj;
        if (iZzc > i4) {
            throw new zzgzm("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.zzj = iZzc;
        zzL();
        return i4;
    }

    @Override // com.google.android.gms.internal.ads.zzgxv
    public final int zze() throws IOException {
        return zzp();
    }

    @Override // com.google.android.gms.internal.ads.zzgxv
    public final int zzf() throws IOException {
        return zzi();
    }

    @Override // com.google.android.gms.internal.ads.zzgxv
    public final int zzg() throws IOException {
        return zzp();
    }

    public final byte zzh() throws IOException {
        if (this.zzo - this.zzm == 0) {
            zzJ();
        }
        long j3 = this.zzm;
        this.zzm = 1 + j3;
        return zzhbu.zza(j3);
    }

    public final int zzi() throws IOException {
        long j3 = this.zzo;
        long j4 = this.zzm;
        if (j3 - j4 < 4) {
            int iZzh = zzh() & 255;
            int iZzh2 = (zzh() & 255) << 8;
            return iZzh | iZzh2 | ((zzh() & 255) << 16) | ((zzh() & 255) << 24);
        }
        this.zzm = 4 + j4;
        int iZza = zzhbu.zza(j4) & 255;
        int iZza2 = (zzhbu.zza(1 + j4) & 255) << 8;
        return iZza | iZza2 | ((zzhbu.zza(2 + j4) & 255) << 16) | ((zzhbu.zza(j4 + 3) & 255) << 24);
    }

    @Override // com.google.android.gms.internal.ads.zzgxv
    public final int zzj() throws IOException {
        return zzi();
    }

    @Override // com.google.android.gms.internal.ads.zzgxv
    public final int zzk() throws IOException {
        return zzgxv.zzD(zzp());
    }

    @Override // com.google.android.gms.internal.ads.zzgxv
    public final int zzl() throws IOException {
        if (zzA()) {
            this.zzk = 0;
            return 0;
        }
        int iZzp = zzp();
        this.zzk = iZzp;
        if ((iZzp >>> 3) != 0) {
            return iZzp;
        }
        throw new zzgzm("Protocol message contained an invalid tag (zero).");
    }

    @Override // com.google.android.gms.internal.ads.zzgxv
    public final int zzm() throws IOException {
        return zzp();
    }

    @Override // com.google.android.gms.internal.ads.zzgxv
    public final long zzn() throws IOException {
        return zzq();
    }

    @Override // com.google.android.gms.internal.ads.zzgxv
    public final long zzo() throws IOException {
        return zzr();
    }

    public final int zzp() throws IOException {
        int i3;
        long j3 = this.zzm;
        if (this.zzo != j3) {
            long j4 = j3 + 1;
            byte bZza = zzhbu.zza(j3);
            if (bZza >= 0) {
                this.zzm++;
                return bZza;
            }
            if (this.zzo - this.zzm >= 10) {
                long j5 = 2 + j3;
                int iZza = (zzhbu.zza(j4) << 7) ^ bZza;
                if (iZza < 0) {
                    i3 = iZza ^ (-128);
                } else {
                    long j6 = 3 + j3;
                    int iZza2 = (zzhbu.zza(j5) << Ascii.f52490SO) ^ iZza;
                    if (iZza2 >= 0) {
                        i3 = iZza2 ^ 16256;
                    } else {
                        long j7 = 4 + j3;
                        int iZza3 = iZza2 ^ (zzhbu.zza(j6) << Ascii.NAK);
                        if (iZza3 < 0) {
                            i3 = (-2080896) ^ iZza3;
                        } else {
                            j6 = 5 + j3;
                            byte bZza2 = zzhbu.zza(j7);
                            int i4 = (iZza3 ^ (bZza2 << Ascii.f52483FS)) ^ 266354560;
                            if (bZza2 < 0) {
                                j7 = 6 + j3;
                                if (zzhbu.zza(j6) < 0) {
                                    j6 = 7 + j3;
                                    if (zzhbu.zza(j7) < 0) {
                                        j7 = 8 + j3;
                                        if (zzhbu.zza(j6) < 0) {
                                            j6 = 9 + j3;
                                            if (zzhbu.zza(j7) < 0) {
                                                long j8 = j3 + 10;
                                                if (zzhbu.zza(j6) >= 0) {
                                                    i3 = i4;
                                                    j5 = j8;
                                                }
                                            }
                                        }
                                    }
                                }
                                i3 = i4;
                            }
                            i3 = i4;
                        }
                        j5 = j7;
                    }
                    j5 = j6;
                }
                this.zzm = j5;
                return i3;
            }
        }
        return (int) zzC();
    }

    public final long zzq() throws IOException {
        long j3 = this.zzo;
        long j4 = this.zzm;
        if (j3 - j4 < 8) {
            long jZzh = ((long) zzh()) & 255;
            long jZzh2 = (((long) zzh()) & 255) << 8;
            long jZzh3 = (((long) zzh()) & 255) << 16;
            long jZzh4 = (((long) zzh()) & 255) << 24;
            long jZzh5 = (((long) zzh()) & 255) << 32;
            long jZzh6 = (((long) zzh()) & 255) << 40;
            return jZzh | jZzh2 | jZzh3 | jZzh4 | jZzh5 | jZzh6 | ((((long) zzh()) & 255) << 48) | ((((long) zzh()) & 255) << 56);
        }
        this.zzm = 8 + j4;
        long jZza = ((long) zzhbu.zza(j4)) & 255;
        long jZza2 = (((long) zzhbu.zza(1 + j4)) & 255) << 8;
        long jZza3 = (((long) zzhbu.zza(j4 + 2)) & 255) << 16;
        long jZza4 = (((long) zzhbu.zza(3 + j4)) & 255) << 24;
        long jZza5 = (((long) zzhbu.zza(j4 + 4)) & 255) << 32;
        long jZza6 = (((long) zzhbu.zza(5 + j4)) & 255) << 40;
        return jZza | jZza2 | jZza3 | jZza4 | jZza5 | jZza6 | ((((long) zzhbu.zza(j4 + 6)) & 255) << 48) | ((((long) zzhbu.zza(j4 + 7)) & 255) << 56);
    }

    public final long zzr() throws IOException {
        long j3;
        long j4;
        long j5 = this.zzm;
        if (this.zzo != j5) {
            long j6 = j5 + 1;
            byte bZza = zzhbu.zza(j5);
            if (bZza >= 0) {
                this.zzm++;
                return bZza;
            }
            if (this.zzo - this.zzm >= 10) {
                long j7 = 2 + j5;
                int iZza = (zzhbu.zza(j6) << 7) ^ bZza;
                if (iZza < 0) {
                    j3 = iZza ^ (-128);
                } else {
                    long j8 = 3 + j5;
                    int iZza2 = (zzhbu.zza(j7) << Ascii.f52490SO) ^ iZza;
                    if (iZza2 >= 0) {
                        j3 = iZza2 ^ 16256;
                    } else {
                        long j9 = 4 + j5;
                        int iZza3 = iZza2 ^ (zzhbu.zza(j8) << Ascii.NAK);
                        if (iZza3 < 0) {
                            j3 = (-2080896) ^ iZza3;
                            j7 = j9;
                        } else {
                            j8 = 5 + j5;
                            long jZza = (((long) zzhbu.zza(j9)) << 28) ^ ((long) iZza3);
                            if (jZza >= 0) {
                                j3 = 266354560 ^ jZza;
                            } else {
                                long j10 = 6 + j5;
                                long jZza2 = jZza ^ (((long) zzhbu.zza(j8)) << 35);
                                if (jZza2 < 0) {
                                    j4 = -34093383808L;
                                } else {
                                    long j11 = 7 + j5;
                                    long jZza3 = jZza2 ^ (((long) zzhbu.zza(j10)) << 42);
                                    if (jZza3 >= 0) {
                                        j3 = 4363953127296L ^ jZza3;
                                    } else {
                                        j10 = 8 + j5;
                                        jZza2 = jZza3 ^ (((long) zzhbu.zza(j11)) << 49);
                                        if (jZza2 < 0) {
                                            j4 = -558586000294016L;
                                        } else {
                                            j11 = 9 + j5;
                                            long jZza4 = (jZza2 ^ (((long) zzhbu.zza(j10)) << 56)) ^ 71499008037633920L;
                                            if (jZza4 < 0) {
                                                long j12 = j5 + 10;
                                                if (zzhbu.zza(j11) >= 0) {
                                                    j3 = jZza4;
                                                    j7 = j12;
                                                }
                                            } else {
                                                j3 = jZza4;
                                            }
                                        }
                                    }
                                    j7 = j11;
                                }
                                j3 = j4 ^ jZza2;
                                j7 = j10;
                            }
                        }
                    }
                    j7 = j8;
                }
                this.zzm = j7;
                return j3;
            }
        }
        return zzC();
    }

    @Override // com.google.android.gms.internal.ads.zzgxv
    public final long zzs() throws IOException {
        return zzq();
    }

    @Override // com.google.android.gms.internal.ads.zzgxv
    public final long zzt() throws IOException {
        return zzgxv.zzF(zzr());
    }

    @Override // com.google.android.gms.internal.ads.zzgxv
    public final long zzu() throws IOException {
        return zzr();
    }

    @Override // com.google.android.gms.internal.ads.zzgxv
    public final zzgxp zzv() throws IOException {
        int iZzp = zzp();
        if (iZzp > 0) {
            long j3 = this.zzo;
            long j4 = this.zzm;
            long j5 = iZzp;
            if (j5 <= j3 - j4) {
                byte[] bArr = new byte[iZzp];
                zzhbu.zzo(j4, bArr, 0L, j5);
                this.zzm += j5;
                return new zzgxm(bArr);
            }
        }
        if (iZzp > 0 && iZzp <= zzI()) {
            byte[] bArr2 = new byte[iZzp];
            zzK(bArr2, 0, iZzp);
            return new zzgxm(bArr2);
        }
        if (iZzp == 0) {
            return zzgxp.zzb;
        }
        if (iZzp < 0) {
            throw new zzgzm("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        throw new zzgzm("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    @Override // com.google.android.gms.internal.ads.zzgxv
    public final String zzw() throws IOException {
        int iZzp = zzp();
        if (iZzp > 0) {
            long j3 = this.zzo;
            long j4 = this.zzm;
            long j5 = iZzp;
            if (j5 <= j3 - j4) {
                byte[] bArr = new byte[iZzp];
                zzhbu.zzo(j4, bArr, 0L, j5);
                String str = new String(bArr, zzgzk.zza);
                this.zzm += j5;
                return str;
            }
        }
        if (iZzp > 0 && iZzp <= zzI()) {
            byte[] bArr2 = new byte[iZzp];
            zzK(bArr2, 0, iZzp);
            return new String(bArr2, zzgzk.zza);
        }
        if (iZzp == 0) {
            return "";
        }
        if (iZzp < 0) {
            throw new zzgzm("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        throw new zzgzm("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    @Override // com.google.android.gms.internal.ads.zzgxv
    public final String zzx() throws IOException {
        int iZzp = zzp();
        if (iZzp > 0) {
            long j3 = this.zzo;
            long j4 = this.zzm;
            long j5 = iZzp;
            if (j5 <= j3 - j4) {
                String strZzg = zzhbz.zzg(this.zzg, (int) (j4 - this.zzn), iZzp);
                this.zzm += j5;
                return strZzg;
            }
        }
        if (iZzp >= 0 && iZzp <= zzI()) {
            byte[] bArr = new byte[iZzp];
            zzK(bArr, 0, iZzp);
            return zzhbz.zzh(bArr, 0, iZzp);
        }
        if (iZzp == 0) {
            return "";
        }
        if (iZzp <= 0) {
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
        this.zzj = i3;
        zzL();
    }
}
