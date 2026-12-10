package com.google.android.gms.internal.ads;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class zzaiy implements zzacr, zzadq {
    private int zzA;

    @Nullable
    private zzagz zzB;
    private final zzakg zza;
    private final int zzb;
    private final zzed zzc;
    private final zzed zzd;
    private final zzed zze;
    private final zzed zzf;
    private final ArrayDeque zzg;
    private final zzajc zzh;
    private final List zzi;
    private zzfzo zzj;
    private int zzk;
    private int zzl;
    private long zzm;
    private int zzn;

    @Nullable
    private zzed zzo;
    private int zzp;
    private int zzq;
    private int zzr;
    private int zzs;
    private boolean zzt;
    private boolean zzu;
    private zzacu zzv;
    private zzaix[] zzw;
    private long[][] zzx;
    private int zzy;
    private long zzz;

    @Deprecated
    public zzaiy() {
        this(zzakg.zza, 16);
    }

    public zzaiy(zzakg zzakgVar, int i3) {
        this.zza = zzakgVar;
        this.zzb = i3;
        this.zzj = zzfzo.zzn();
        this.zzk = (i3 & 4) != 0 ? 3 : 0;
        this.zzh = new zzajc();
        this.zzi = new ArrayList();
        this.zzf = new zzed(16);
        this.zzg = new ArrayDeque();
        this.zzc = new zzed(zzfp.zza);
        this.zzd = new zzed(5);
        this.zze = new zzed();
        this.zzp = -1;
        this.zzv = zzacu.zza;
        this.zzw = new zzaix[0];
        this.zzt = true;
    }

    private static int zzj(int i3) {
        if (i3 != 1751476579) {
            return i3 != 1903435808 ? 0 : 1;
        }
        return 2;
    }

    private static int zzk(zzajh zzajhVar, long j3) {
        int iZza = zzajhVar.zza(j3);
        return iZza == -1 ? zzajhVar.zzb(j3) : iZza;
    }

    private static long zzl(zzajh zzajhVar, long j3, long j4) {
        int iZzk = zzk(zzajhVar, j3);
        return iZzk == -1 ? j4 : Math.min(zzajhVar.zzc[iZzk], j4);
    }

    private final void zzm() {
        this.zzk = 0;
        this.zzn = 0;
    }

    /* JADX WARN: Code duplicated, block: B:77:0x01a8  */
    private final void zzn(long j3) throws zzbh {
        zzbd zzbdVar;
        long j4;
        zzadf zzadfVar;
        zzbd zzbdVar2;
        int i3;
        ArrayList arrayList;
        int i4;
        zzbd zzbdVarZzc;
        int i5;
        while (true) {
            int i6 = 2;
            int i7 = 1;
            if (this.zzg.isEmpty() || ((zzes) this.zzg.peek()).zza != j3) {
                break;
            }
            zzes zzesVar = (zzes) this.zzg.pop();
            if (zzesVar.zzd == 1836019574) {
                zzes zzesVarZza = zzesVar.zza(1835365473);
                new ArrayList();
                zzbd zzbdVarZzb = zzesVarZza != null ? zzain.zzb(zzesVarZza) : null;
                ArrayList arrayList2 = new ArrayList();
                boolean z2 = this.zzA == 1;
                zzadf zzadfVar2 = new zzadf();
                zzet zzetVarZzb = zzesVar.zzb(1969517665);
                if (zzetVarZzb != null) {
                    zzbd zzbdVarZzc2 = zzain.zzc(zzetVarZzb);
                    zzadfVar2.zzb(zzbdVarZzc2);
                    zzbdVar = zzbdVarZzc2;
                } else {
                    zzbdVar = null;
                }
                zzet zzetVarZzb2 = zzesVar.zzb(1836476516);
                zzetVarZzb2.getClass();
                zzbd zzbdVar3 = new zzbd(C16907C.TIME_UNSET, zzain.zzd(zzetVarZzb2.zza));
                ArrayList arrayList3 = arrayList2;
                long j5 = -9223372036854775807L;
                zzadf zzadfVar3 = zzadfVar2;
                List listZzf = zzain.zzf(zzesVar, zzadfVar2, C16907C.TIME_UNSET, null, 1 == (this.zzb & 1), z2, new zzfwh() { // from class: com.google.android.gms.internal.ads.zzaiw
                    @Override // com.google.android.gms.internal.ads.zzfwh
                    public final Object apply(Object obj) {
                        return (zzaje) obj;
                    }
                });
                long jMax = -9223372036854775807L;
                int i8 = 0;
                int size = -1;
                int i9 = 0;
                while (true) {
                    j4 = 0;
                    if (i8 >= listZzf.size()) {
                        break;
                    }
                    zzajh zzajhVar = (zzajh) listZzf.get(i8);
                    if (zzajhVar.zzb == 0) {
                        zzadfVar = zzadfVar3;
                        arrayList = arrayList3;
                    } else {
                        zzaje zzajeVar = zzajhVar.zza;
                        long j6 = zzajeVar.zze;
                        if (j6 == j5) {
                            j6 = zzajhVar.zzh;
                        }
                        jMax = Math.max(jMax, j6);
                        int i10 = i9 + 1;
                        zzaix zzaixVar = new zzaix(zzajeVar, zzajhVar, this.zzv.zzw(i9, zzajeVar.zzb));
                        int i11 = MimeTypes.AUDIO_TRUEHD.equals(zzajeVar.zzf.zzo) ? zzajhVar.zze * 16 : zzajhVar.zze + 30;
                        zzab zzabVarZzb = zzajeVar.zzf.zzb();
                        zzabVarZzb.zzQ(i11);
                        if (zzajeVar.zzb == i6) {
                            zzad zzadVar = zzajeVar.zzf;
                            int i12 = this.zzb;
                            int i13 = zzadVar.zzf;
                            if ((i12 & 8) != 0) {
                                i13 |= size == -1 ? 1 : 2;
                            }
                            if (j6 > 0 && (i5 = zzajhVar.zzb) > 0) {
                                zzabVarZzb.zzI(i5 / (j6 / 1000000.0f));
                            }
                            zzabVarZzb.zzX(i13);
                        }
                        if (zzajeVar.zzb == i7 && zzadfVar3.zza()) {
                            zzadfVar = zzadfVar3;
                            zzabVarZzb.zzG(zzadfVar.zza);
                            zzabVarZzb.zzH(zzadfVar.zzb);
                        } else {
                            zzadfVar = zzadfVar3;
                        }
                        int i14 = zzajeVar.zzb;
                        if (this.zzi.isEmpty()) {
                            i3 = 3;
                            zzbdVar2 = null;
                        } else {
                            zzbdVar2 = new zzbd(this.zzi);
                            i3 = 3;
                        }
                        zzbd[] zzbdVarArr = new zzbd[i3];
                        zzbdVarArr[0] = zzbdVar2;
                        zzbdVarArr[i7] = zzbdVar;
                        zzbdVarArr[i6] = zzbdVar3;
                        zzbd zzbdVar4 = new zzbd(C16907C.TIME_UNSET, new zzbc[0]);
                        if (zzbdVarZzb != null) {
                            int i15 = 0;
                            while (i15 < zzbdVarZzb.zza()) {
                                zzbc zzbcVarZzb = zzbdVarZzb.zzb(i15);
                                if (zzbcVarZzb instanceof zzer) {
                                    zzer zzerVar = (zzer) zzbcVarZzb;
                                    if (!zzerVar.zza.equals("com.android.capture.fps")) {
                                        i4 = 1;
                                        zzbdVarZzc = zzbdVar4.zzc(zzerVar);
                                    } else if (i14 == 2) {
                                        i4 = 1;
                                        zzbdVarZzc = zzbdVar4.zzc(zzerVar);
                                    } else {
                                        i4 = 1;
                                    }
                                    zzbdVar4 = zzbdVarZzc;
                                } else {
                                    i4 = 1;
                                }
                                i15 += i4;
                            }
                        }
                        for (int i16 = 0; i16 < 3; i16++) {
                            zzbdVar4 = zzbdVar4.zzd(zzbdVarArr[i16]);
                        }
                        if (zzbdVar4.zza() > 0) {
                            zzabVarZzb.zzS(zzbdVar4);
                        }
                        zzaixVar.zzc.zzl(zzabVarZzb.zzaf());
                        if (zzajeVar.zzb == 2 && size == -1) {
                            size = arrayList3.size();
                        }
                        arrayList = arrayList3;
                        arrayList.add(zzaixVar);
                        i9 = i10;
                    }
                    i8++;
                    zzadfVar3 = zzadfVar;
                    arrayList3 = arrayList;
                    i6 = 2;
                    i7 = 1;
                    j5 = C16907C.TIME_UNSET;
                }
                this.zzy = size;
                this.zzz = jMax;
                zzaix[] zzaixVarArr = (zzaix[]) arrayList3.toArray(new zzaix[0]);
                this.zzw = zzaixVarArr;
                int length = zzaixVarArr.length;
                long[][] jArr = new long[length][];
                int[] iArr = new int[length];
                long[] jArr2 = new long[length];
                boolean[] zArr = new boolean[length];
                for (int i17 = 0; i17 < zzaixVarArr.length; i17++) {
                    jArr[i17] = new long[zzaixVarArr[i17].zzb.zzb];
                    jArr2[i17] = zzaixVarArr[i17].zzb.zzf[0];
                }
                int i18 = 0;
                while (i18 < zzaixVarArr.length) {
                    long j7 = Long.MAX_VALUE;
                    int i19 = -1;
                    for (int i20 = 0; i20 < zzaixVarArr.length; i20++) {
                        if (!zArr[i20]) {
                            long j8 = jArr2[i20];
                            if (j8 <= j7) {
                                i19 = i20;
                                j7 = j8;
                            }
                        }
                    }
                    int i21 = iArr[i19];
                    long[] jArr3 = jArr[i19];
                    jArr3[i21] = j4;
                    zzajh zzajhVar2 = zzaixVarArr[i19].zzb;
                    j4 += (long) zzajhVar2.zzd[i21];
                    int i22 = i21 + 1;
                    iArr[i19] = i22;
                    if (i22 < jArr3.length) {
                        jArr2[i19] = zzajhVar2.zzf[i22];
                    } else {
                        zArr[i19] = true;
                        i18++;
                    }
                }
                this.zzx = jArr;
                this.zzv.zzD();
                this.zzv.zzO(this);
                this.zzg.clear();
                this.zzk = 2;
            } else if (!this.zzg.isEmpty()) {
                ((zzes) this.zzg.peek()).zzc(zzesVar);
            }
        }
        if (this.zzk != 2) {
            zzm();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzadq
    public final long zza() {
        return this.zzz;
    }

    /* JADX WARN: Code duplicated, block: B:293:0x0094 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x007f  */
    /* JADX WARN: Code duplicated, block: B:37:0x008e  */
    @Override // com.google.android.gms.internal.ads.zzacr
    public final int zzb(zzacs zzacsVar, zzadn zzadnVar) throws IOException {
        char c3;
        int i3;
        boolean z2;
        boolean z3;
        while (true) {
            int i4 = this.zzk;
            if (i4 == 0) {
                if (this.zzn == 0) {
                    if (!zzacsVar.zzn(this.zzf.zzN(), 0, 8, true)) {
                        if (this.zzA != 2 || (this.zzb & 2) == 0) {
                            return -1;
                        }
                        zzadx zzadxVarZzw = this.zzv.zzw(0, 4);
                        zzagz zzagzVar = this.zzB;
                        zzbd zzbdVar = zzagzVar == null ? null : new zzbd(C16907C.TIME_UNSET, zzagzVar);
                        zzab zzabVar = new zzab();
                        zzabVar.zzS(zzbdVar);
                        zzadxVarZzw.zzl(zzabVar.zzaf());
                        this.zzv.zzD();
                        this.zzv.zzO(new zzadp(C16907C.TIME_UNSET, 0L));
                        return -1;
                    }
                    this.zzn = 8;
                    this.zzf.zzL(0);
                    this.zzm = this.zzf.zzu();
                    this.zzl = this.zzf.zzg();
                }
                long j3 = this.zzm;
                if (j3 == 1) {
                    zzacsVar.zzi(this.zzf.zzN(), 8, 8);
                    this.zzn += 8;
                    this.zzm = this.zzf.zzw();
                } else if (j3 == 0) {
                    long jZzd = zzacsVar.zzd();
                    if (jZzd == -1) {
                        zzes zzesVar = (zzes) this.zzg.peek();
                        jZzd = zzesVar != null ? zzesVar.zza : -1L;
                    }
                    if (jZzd != -1) {
                        this.zzm = (jZzd - zzacsVar.zzf()) + ((long) this.zzn);
                    }
                }
                long j4 = this.zzm;
                int i5 = this.zzn;
                if (j4 < i5) {
                    throw zzbh.zzc("Atom size less than header length (unsupported).");
                }
                int i6 = this.zzl;
                if (i6 == 1836019574 || i6 == 1953653099 || i6 == 1835297121 || i6 == 1835626086 || i6 == 1937007212 || i6 == 1701082227 || i6 == 1835365473 || i6 == 1701082724) {
                    long jZzf = zzacsVar.zzf();
                    long j5 = this.zzm;
                    long j6 = jZzf + j5;
                    long j7 = this.zzn;
                    if (j5 != j7 && this.zzl == 1835365473) {
                        this.zze.zzI(8);
                        zzacsVar.zzh(this.zze.zzN(), 0, 8);
                        zzain.zzg(this.zze);
                        zzacsVar.zzk(this.zze.zzd());
                        zzacsVar.zzj();
                    }
                    long j8 = j6 - j7;
                    this.zzg.push(new zzes(this.zzl, j8));
                    if (this.zzm == this.zzn) {
                        zzn(j8);
                    } else {
                        zzm();
                    }
                } else if (i6 == 1835296868 || i6 == 1836476516 || i6 == 1751411826 || i6 == 1937011556 || i6 == 1937011827 || i6 == 1937011571 || i6 == 1668576371 || i6 == 1701606260 || i6 == 1937011555 || i6 == 1937011578 || i6 == 1937013298 || i6 == 1937007471 || i6 == 1668232756 || i6 == 1953196132 || i6 == 1718909296 || i6 == 1969517665 || i6 == 1801812339 || i6 == 1768715124) {
                    zzdb.zzf(i5 == 8);
                    zzdb.zzf(this.zzm <= 2147483647L);
                    zzed zzedVar = new zzed((int) this.zzm);
                    System.arraycopy(this.zzf.zzN(), 0, zzedVar.zzN(), 0, 8);
                    this.zzo = zzedVar;
                    this.zzk = 1;
                } else {
                    long jZzf2 = zzacsVar.zzf();
                    long j9 = this.zzn;
                    long j10 = jZzf2 - j9;
                    if (this.zzl == 1836086884) {
                        this.zzB = new zzagz(0L, j10, C16907C.TIME_UNSET, j10 + j9, this.zzm - j9);
                    }
                    this.zzo = null;
                    this.zzk = 1;
                }
            } else {
                if (i4 != 1) {
                    if (i4 != 2) {
                        this.zzh.zza(zzacsVar, zzadnVar, this.zzi);
                        if (zzadnVar.zza == 0) {
                            zzm();
                        }
                        return 1;
                    }
                    long jZzf3 = zzacsVar.zzf();
                    int i7 = this.zzp;
                    if (i7 == -1) {
                        long j11 = Long.MAX_VALUE;
                        long j12 = Long.MAX_VALUE;
                        long j13 = Long.MAX_VALUE;
                        int i8 = 0;
                        boolean z4 = true;
                        int i9 = -1;
                        int i10 = -1;
                        boolean z5 = true;
                        while (true) {
                            zzaix[] zzaixVarArr = this.zzw;
                            if (i8 >= zzaixVarArr.length) {
                                break;
                            }
                            zzaix zzaixVar = zzaixVarArr[i8];
                            int i11 = zzaixVar.zze;
                            zzajh zzajhVar = zzaixVar.zzb;
                            if (i11 != zzajhVar.zzb) {
                                long j14 = zzajhVar.zzc[i11];
                                long[][] jArr = this.zzx;
                                int i12 = zzen.zza;
                                long j15 = jArr[i8][i11];
                                long j16 = j14 - jZzf3;
                                boolean z6 = j16 < 0 || j16 >= PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
                                if (z6) {
                                    z2 = z5;
                                } else {
                                    if (z5) {
                                        z5 = z6;
                                        j12 = j15;
                                        i10 = i8;
                                        j13 = j16;
                                    } else {
                                        z2 = false;
                                    }
                                    if (j15 < j11) {
                                        z4 = z6;
                                        j11 = j15;
                                        i9 = i8;
                                    }
                                }
                                if (z6 != z2 || j16 >= j13) {
                                    z5 = z2;
                                } else {
                                    z5 = z6;
                                    j12 = j15;
                                    i10 = i8;
                                    j13 = j16;
                                }
                                if (j15 < j11) {
                                    z4 = z6;
                                    j11 = j15;
                                    i9 = i8;
                                }
                            }
                            i8++;
                        }
                        i7 = (j11 == Long.MAX_VALUE || !z4 || j12 < j11 + 10485760) ? i10 : i9;
                        this.zzp = i7;
                        if (i7 == -1) {
                            return -1;
                        }
                    }
                    zzaix zzaixVar2 = this.zzw[i7];
                    zzadx zzadxVar = zzaixVar2.zzc;
                    int i13 = zzaixVar2.zze;
                    zzajh zzajhVar2 = zzaixVar2.zzb;
                    long j17 = zzajhVar2.zzc[i13];
                    int i14 = zzajhVar2.zzd[i13];
                    zzady zzadyVar = zzaixVar2.zzd;
                    long j18 = (j17 - jZzf3) + ((long) this.zzq);
                    if (j18 < 0 || j18 >= PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
                        zzadnVar.zza = j17;
                        return 1;
                    }
                    if (zzaixVar2.zza.zzg == 1) {
                        j18 += 8;
                        i14 -= 8;
                    }
                    zzacsVar.zzk((int) j18);
                    if (Objects.equals(zzaixVar2.zza.zzf.zzo, "video/avc")) {
                        c3 = 1;
                    } else {
                        c3 = 1;
                        this.zzt = true;
                    }
                    zzaje zzajeVar = zzaixVar2.zza;
                    int i15 = zzajeVar.zzj;
                    if (i15 == 0) {
                        if ("audio/ac4".equals(zzajeVar.zzf.zzo)) {
                            if (this.zzr == 0) {
                                zzabu.zzb(i14, this.zze);
                                i3 = 7;
                                zzadxVar.zzq(this.zze, 7);
                                this.zzr += 7;
                            } else {
                                i3 = 7;
                            }
                            i14 += i3;
                        } else if (zzadyVar != null) {
                            zzadyVar.zzd(zzacsVar);
                        }
                        while (true) {
                            int i16 = this.zzr;
                            if (i16 >= i14) {
                                break;
                            }
                            int iZzf = zzadxVar.zzf(zzacsVar, i14 - i16, false);
                            this.zzq += iZzf;
                            this.zzr += iZzf;
                            this.zzs -= iZzf;
                        }
                    } else {
                        byte[] bArrZzN = this.zzd.zzN();
                        bArrZzN[0] = 0;
                        bArrZzN[c3] = 0;
                        bArrZzN[2] = 0;
                        int i17 = i15 + 1;
                        int i18 = 4 - i15;
                        while (this.zzr < i14) {
                            int i19 = this.zzs;
                            if (i19 == 0) {
                                zzacsVar.zzi(bArrZzN, i18, i17);
                                this.zzq += i17;
                                this.zzd.zzL(0);
                                int iZzg = this.zzd.zzg();
                                if (iZzg <= 0) {
                                    throw zzbh.zza("Invalid NAL length", null);
                                }
                                this.zzs = iZzg - 1;
                                this.zzc.zzL(0);
                                zzadxVar.zzq(this.zzc, 4);
                                zzadxVar.zzq(this.zzd, 1);
                                this.zzr += 5;
                                i14 += i18;
                                if (!this.zzt && zzfp.zzi(bArrZzN[4])) {
                                    this.zzt = true;
                                }
                            } else {
                                int iZzf2 = zzadxVar.zzf(zzacsVar, i19, false);
                                this.zzq += iZzf2;
                                this.zzr += iZzf2;
                                this.zzs -= iZzf2;
                            }
                        }
                    }
                    zzajh zzajhVar3 = zzaixVar2.zzb;
                    long j19 = zzajhVar3.zzf[i13];
                    int i20 = zzajhVar3.zzg[i13];
                    if (!this.zzt) {
                        i20 |= 67108864;
                    }
                    if (zzadyVar != null) {
                        zzadyVar.zzc(zzadxVar, j19, i20, i14, 0, null);
                        if (i13 + 1 == zzaixVar2.zzb.zzb) {
                            zzadyVar.zza(zzadxVar, null);
                        }
                    } else {
                        zzadxVar.zzs(j19, i20, i14, 0, null);
                    }
                    zzaixVar2.zze++;
                    this.zzp = -1;
                    this.zzq = 0;
                    this.zzr = 0;
                    this.zzs = 0;
                    this.zzt = true;
                    return 0;
                }
                long j20 = this.zzm - ((long) this.zzn);
                long jZzf4 = zzacsVar.zzf() + j20;
                zzed zzedVar2 = this.zzo;
                if (zzedVar2 != null) {
                    zzacsVar.zzi(zzedVar2.zzN(), this.zzn, (int) j20);
                    if (this.zzl == 1718909296) {
                        this.zzu = true;
                        zzedVar2.zzL(8);
                        int iZzj = zzj(zzedVar2.zzg());
                        if (iZzj == 0) {
                            zzedVar2.zzM(4);
                            do {
                                if (zzedVar2.zzb() <= 0) {
                                    iZzj = 0;
                                    break;
                                }
                                iZzj = zzj(zzedVar2.zzg());
                            } while (iZzj == 0);
                        }
                        this.zzA = iZzj;
                    } else if (!this.zzg.isEmpty()) {
                        ((zzes) this.zzg.peek()).zzd(new zzet(this.zzl, zzedVar2));
                    }
                } else {
                    if (!this.zzu && this.zzl == 1835295092) {
                        this.zzA = 1;
                    }
                    if (j20 < PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
                        zzacsVar.zzk((int) j20);
                    } else {
                        zzadnVar.zza = zzacsVar.zzf() + j20;
                        z3 = true;
                    }
                    zzn(jZzf4);
                    if (z3 && this.zzk != 2) {
                        return 1;
                    }
                }
                z3 = false;
                zzn(jZzf4);
                if (z3) {
                    continue;
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzacr
    public final /* synthetic */ zzacr zzc() {
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzacr
    public final /* synthetic */ List zzd() {
        return this.zzj;
    }

    @Override // com.google.android.gms.internal.ads.zzacr
    public final void zze(zzacu zzacuVar) {
        if ((this.zzb & 16) == 0) {
            zzacuVar = new zzakj(zzacuVar, this.zza);
        }
        this.zzv = zzacuVar;
    }

    @Override // com.google.android.gms.internal.ads.zzacr
    public final void zzf(long j3, long j4) {
        this.zzg.clear();
        this.zzn = 0;
        this.zzp = -1;
        this.zzq = 0;
        this.zzr = 0;
        this.zzs = 0;
        this.zzt = true;
        if (j3 == 0) {
            if (this.zzk != 3) {
                zzm();
                return;
            } else {
                this.zzh.zzb();
                this.zzi.clear();
                return;
            }
        }
        for (zzaix zzaixVar : this.zzw) {
            zzajh zzajhVar = zzaixVar.zzb;
            int iZza = zzajhVar.zza(j4);
            if (iZza == -1) {
                iZza = zzajhVar.zzb(j4);
            }
            zzaixVar.zze = iZza;
            zzady zzadyVar = zzaixVar.zzd;
            if (zzadyVar != null) {
                zzadyVar.zzb();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzadq
    public final zzado zzg(long j3) {
        long j4;
        long j5;
        int iZzb;
        zzaix[] zzaixVarArr = this.zzw;
        if (zzaixVarArr.length == 0) {
            zzadr zzadrVar = zzadr.zza;
            return new zzado(zzadrVar, zzadrVar);
        }
        int i3 = this.zzy;
        long jZzl = -1;
        if (i3 != -1) {
            zzajh zzajhVar = zzaixVarArr[i3].zzb;
            int iZzk = zzk(zzajhVar, j3);
            if (iZzk == -1) {
                zzadr zzadrVar2 = zzadr.zza;
                return new zzado(zzadrVar2, zzadrVar2);
            }
            long j6 = zzajhVar.zzf[iZzk];
            j4 = zzajhVar.zzc[iZzk];
            if (j6 >= j3 || iZzk >= zzajhVar.zzb - 1 || (iZzb = zzajhVar.zzb(j3)) == -1 || iZzb == iZzk) {
                j5 = -9223372036854775807L;
            } else {
                j5 = zzajhVar.zzf[iZzb];
                jZzl = zzajhVar.zzc[iZzb];
            }
            j3 = j6;
        } else {
            j4 = Long.MAX_VALUE;
            j5 = -9223372036854775807L;
        }
        int i4 = 0;
        while (true) {
            zzaix[] zzaixVarArr2 = this.zzw;
            if (i4 >= zzaixVarArr2.length) {
                break;
            }
            if (i4 != this.zzy) {
                zzajh zzajhVar2 = zzaixVarArr2[i4].zzb;
                long jZzl2 = zzl(zzajhVar2, j3, j4);
                if (j5 != C16907C.TIME_UNSET) {
                    jZzl = zzl(zzajhVar2, j5, jZzl);
                }
                j4 = jZzl2;
            }
            i4++;
        }
        zzadr zzadrVar3 = new zzadr(j3, j4);
        return j5 == C16907C.TIME_UNSET ? new zzado(zzadrVar3, zzadrVar3) : new zzado(zzadrVar3, new zzadr(j5, jZzl));
    }

    @Override // com.google.android.gms.internal.ads.zzadq
    public final boolean zzh() {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzacr
    public final boolean zzi(zzacs zzacsVar) throws IOException {
        zzadu zzaduVarZzb = zzajd.zzb(zzacsVar, (this.zzb & 2) != 0);
        this.zzj = zzaduVarZzb != null ? zzfzo.zzo(zzaduVarZzb) : zzfzo.zzn();
        return zzaduVarZzb == null;
    }
}
