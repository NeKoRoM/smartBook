package com.google.android.gms.internal.ads;

import android.util.Pair;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.applovin.exoplayer2.common.base.Ascii;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: loaded from: classes14.dex */
public final class zzait implements zzacr {
    private static final byte[] zza = {-94, 57, 79, 82, 90, -101, 79, Ascii.DC4, -94, 68, 108, 66, 124, 100, -115, -12};
    private static final zzad zzb;
    private long zzA;

    @Nullable
    private zzais zzB;
    private int zzC;
    private int zzD;
    private int zzE;
    private boolean zzF;
    private boolean zzG;
    private zzacu zzH;
    private zzadx[] zzI;
    private zzadx[] zzJ;
    private boolean zzK;
    private final zzakg zzc;
    private final int zzd;
    private final List zze;
    private final SparseArray zzf;
    private final zzed zzg;
    private final zzed zzh;
    private final zzed zzi;
    private final byte[] zzj;
    private final zzed zzk;
    private final zzafp zzl;
    private final zzed zzm;
    private final ArrayDeque zzn;
    private final ArrayDeque zzo;
    private final zzft zzp;
    private zzfzo zzq;
    private int zzr;
    private int zzs;
    private long zzt;
    private int zzu;

    @Nullable
    private zzed zzv;
    private long zzw;
    private int zzx;
    private long zzy;
    private long zzz;

    static {
        zzab zzabVar = new zzab();
        zzabVar.zzZ(MimeTypes.APPLICATION_EMSG);
        zzb = zzabVar.zzaf();
    }

    @Deprecated
    public zzait() {
        this(zzakg.zza, 32, null, null, zzfzo.zzn(), null);
    }

    public zzait(zzakg zzakgVar, int i3, @Nullable zzek zzekVar, @Nullable zzaje zzajeVar, List list, @Nullable zzadx zzadxVar) {
        this.zzc = zzakgVar;
        this.zzd = i3;
        this.zze = Collections.unmodifiableList(list);
        this.zzl = new zzafp();
        this.zzm = new zzed(16);
        this.zzg = new zzed(zzfp.zza);
        this.zzh = new zzed(5);
        this.zzi = new zzed();
        byte[] bArr = new byte[16];
        this.zzj = bArr;
        this.zzk = new zzed(bArr);
        this.zzn = new ArrayDeque();
        this.zzo = new ArrayDeque();
        this.zzf = new SparseArray();
        this.zzq = zzfzo.zzn();
        this.zzz = C16907C.TIME_UNSET;
        this.zzy = C16907C.TIME_UNSET;
        this.zzA = C16907C.TIME_UNSET;
        this.zzH = zzacu.zza;
        this.zzI = new zzadx[0];
        this.zzJ = new zzadx[0];
        this.zzp = new zzft(new zzfr() { // from class: com.google.android.gms.internal.ads.zzaiq
            @Override // com.google.android.gms.internal.ads.zzfr
            public final void zza(long j3, zzed zzedVar) {
                this.zza.zza(j3, zzedVar);
            }
        });
    }

    private static int zzg(int i3) throws zzbh {
        if (i3 >= 0) {
            return i3;
        }
        throw zzbh.zza("Unexpected negative value: " + i3, null);
    }

    @Nullable
    private static zzw zzh(List list) {
        int i3;
        ArrayList arrayList;
        UUID[] uuidArr;
        zzaja zzajaVar;
        int size = list.size();
        int i4 = 0;
        ArrayList arrayList2 = null;
        while (i4 < size) {
            zzet zzetVar = (zzet) list.get(i4);
            if (zzetVar.zzd == 1886614376) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                byte[] bArrZzN = zzetVar.zza.zzN();
                zzed zzedVar = new zzed(bArrZzN);
                if (zzedVar.zze() < 32) {
                    i3 = i4;
                    arrayList = arrayList2;
                    zzajaVar = null;
                } else {
                    zzedVar.zzL(0);
                    int iZzb = zzedVar.zzb();
                    int iZzg = zzedVar.zzg();
                    if (iZzg != iZzb) {
                        zzdt.zzf("PsshAtomUtil", "Advertised atom size (" + iZzg + ") does not match buffer size: " + iZzb);
                    } else {
                        int iZzg2 = zzedVar.zzg();
                        if (iZzg2 != 1886614376) {
                            zzdt.zzf("PsshAtomUtil", "Atom type is not pssh: " + iZzg2);
                        } else {
                            int iZza = zzain.zza(zzedVar.zzg());
                            if (iZza > 1) {
                                zzdt.zzf("PsshAtomUtil", "Unsupported pssh version: " + iZza);
                            } else {
                                UUID uuid = new UUID(zzedVar.zzt(), zzedVar.zzt());
                                if (iZza == 1) {
                                    int iZzp = zzedVar.zzp();
                                    uuidArr = new UUID[iZzp];
                                    int i5 = 0;
                                    while (i5 < iZzp) {
                                        uuidArr[i5] = new UUID(zzedVar.zzt(), zzedVar.zzt());
                                        i5++;
                                        i4 = i4;
                                        arrayList2 = arrayList2;
                                    }
                                    i3 = i4;
                                    arrayList = arrayList2;
                                } else {
                                    i3 = i4;
                                    arrayList = arrayList2;
                                    uuidArr = null;
                                }
                                int iZzp2 = zzedVar.zzp();
                                int iZzb2 = zzedVar.zzb();
                                if (iZzp2 != iZzb2) {
                                    zzdt.zzf("PsshAtomUtil", "Atom data size (" + iZzp2 + ") does not match the bytes left: " + iZzb2);
                                    zzajaVar = null;
                                } else {
                                    byte[] bArr = new byte[iZzp2];
                                    zzedVar.zzH(bArr, 0, iZzp2);
                                    zzajaVar = new zzaja(uuid, iZza, bArr, uuidArr);
                                }
                            }
                        }
                    }
                    i3 = i4;
                    arrayList = arrayList2;
                    zzajaVar = null;
                }
                UUID uuid2 = zzajaVar == null ? null : zzajaVar.zza;
                if (uuid2 == null) {
                    zzdt.zzf("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                    arrayList2 = arrayList;
                } else {
                    arrayList2 = arrayList;
                    arrayList2.add(new zzv(uuid2, null, MimeTypes.VIDEO_MP4, bArrZzN));
                }
                i4 = i3 + 1;
            } else {
                i3 = i4;
            }
            i4 = i3 + 1;
        }
        if (arrayList2 == null) {
            return null;
        }
        return new zzw(arrayList2);
    }

    private final void zzj() {
        this.zzr = 0;
        this.zzu = 0;
    }

    private static void zzk(zzed zzedVar, int i3, zzajg zzajgVar) throws zzbh {
        zzedVar.zzL(i3 + 8);
        int iZzg = zzedVar.zzg();
        int i4 = zzain.zza;
        if ((iZzg & 1) != 0) {
            throw zzbh.zzc("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z2 = (iZzg & 2) != 0;
        int iZzp = zzedVar.zzp();
        if (iZzp == 0) {
            Arrays.fill(zzajgVar.zzl, 0, zzajgVar.zze, false);
            return;
        }
        int i5 = zzajgVar.zze;
        if (iZzp != i5) {
            throw zzbh.zza("Senc sample count " + iZzp + " is different from fragment sample count" + i5, null);
        }
        Arrays.fill(zzajgVar.zzl, 0, iZzp, z2);
        zzajgVar.zza(zzedVar.zzb());
        zzed zzedVar2 = zzajgVar.zzn;
        zzedVar.zzH(zzedVar2.zzN(), 0, zzedVar2.zze());
        zzajgVar.zzn.zzL(0);
        zzajgVar.zzo = false;
    }

    /* JADX WARN: Code duplicated, block: B:165:0x0407  */
    /* JADX WARN: Code duplicated, block: B:71:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:90:0x0263  */
    private final void zzl(long j3) throws zzbh {
        zzes zzesVar;
        int i3;
        zzait zzaitVar;
        SparseArray sparseArray;
        int i4;
        int i5;
        int i6;
        zzes zzesVar2;
        byte[] bArr;
        int i7;
        byte[] bArr2;
        byte[] bArr3;
        int i8;
        boolean z2;
        int i9;
        int i10;
        zzajg zzajgVar;
        zzais zzaisVar;
        boolean z3;
        int i11;
        int i12;
        int iZzg;
        boolean z4;
        long[] jArr;
        int i13;
        final zzait zzaitVar2 = this;
        loop0: while (true) {
            int i14 = 8;
            while (true) {
                if (zzaitVar2.zzn.isEmpty() || ((zzes) zzaitVar2.zzn.peek()).zza != j3) {
                    break loop0;
                }
                zzesVar = (zzes) zzaitVar2.zzn.pop();
                i3 = zzesVar.zzd;
                int i15 = 12;
                if (i3 == 1836019574) {
                    zzw zzwVarZzh = zzh(zzesVar.zzb);
                    zzes zzesVarZza = zzesVar.zza(1836475768);
                    zzesVarZza.getClass();
                    SparseArray sparseArray2 = new SparseArray();
                    int size = zzesVarZza.zzb.size();
                    long jZzu = C16907C.TIME_UNSET;
                    int i16 = 0;
                    while (i16 < size) {
                        zzet zzetVar = (zzet) zzesVarZza.zzb.get(i16);
                        int i17 = zzetVar.zzd;
                        if (i17 == 1953654136) {
                            zzed zzedVar = zzetVar.zza;
                            zzedVar.zzL(i15);
                            Pair pairCreate = Pair.create(Integer.valueOf(zzedVar.zzg()), new zzaio(zzedVar.zzg() - 1, zzedVar.zzg(), zzedVar.zzg(), zzedVar.zzg()));
                            sparseArray2.put(((Integer) pairCreate.first).intValue(), (zzaio) pairCreate.second);
                        } else if (i17 == 1835362404) {
                            zzed zzedVar2 = zzetVar.zza;
                            zzedVar2.zzL(8);
                            jZzu = zzain.zza(zzedVar2.zzg()) == 0 ? zzedVar2.zzu() : zzedVar2.zzw();
                        }
                        i16++;
                        i15 = 12;
                    }
                    List listZzf = zzain.zzf(zzesVar, new zzadf(), jZzu, zzwVarZzh, (zzaitVar2.zzd & 16) != 0, false, new zzfwh(zzaitVar2) { // from class: com.google.android.gms.internal.ads.zzaip
                        @Override // com.google.android.gms.internal.ads.zzfwh
                        public final Object apply(Object obj) {
                            return (zzaje) obj;
                        }
                    });
                    int size2 = listZzf.size();
                    if (zzaitVar2.zzf.size() == 0) {
                        for (int i18 = 0; i18 < size2; i18++) {
                            zzajh zzajhVar = (zzajh) listZzf.get(i18);
                            zzaje zzajeVar = zzajhVar.zza;
                            zzaitVar2.zzf.put(zzajeVar.zza, new zzais(zzaitVar2.zzH.zzw(i18, zzajeVar.zzb), zzajhVar, zzm(sparseArray2, zzajeVar.zza)));
                            zzaitVar2.zzz = Math.max(zzaitVar2.zzz, zzajeVar.zze);
                        }
                        zzaitVar2.zzH.zzD();
                    } else {
                        zzdb.zzf(zzaitVar2.zzf.size() == size2);
                        for (int i19 = 0; i19 < size2; i19++) {
                            zzajh zzajhVar2 = (zzajh) listZzf.get(i19);
                            zzaje zzajeVar2 = zzajhVar2.zza;
                            ((zzais) zzaitVar2.zzf.get(zzajeVar2.zza)).zzh(zzajhVar2, zzm(sparseArray2, zzajeVar2.zza));
                        }
                    }
                }
            }
            if (i3 == 1836019558) {
                SparseArray sparseArray3 = zzaitVar2.zzf;
                int i20 = zzaitVar2.zzd;
                byte[] bArr4 = zzaitVar2.zzj;
                int size3 = zzesVar.zzc.size();
                int i21 = 0;
                while (i21 < size3) {
                    zzes zzesVar3 = (zzes) zzesVar.zzc.get(i21);
                    if (zzesVar3.zzd == 1953653094) {
                        zzet zzetVarZzb = zzesVar3.zzb(1952868452);
                        zzetVarZzb.getClass();
                        zzed zzedVar3 = zzetVarZzb.zza;
                        zzedVar3.zzL(i14);
                        int iZzg2 = zzedVar3.zzg();
                        int i22 = zzain.zza;
                        zzais zzaisVar2 = (zzais) sparseArray3.get(zzedVar3.zzg());
                        if (zzaisVar2 == null) {
                            zzaisVar2 = null;
                        } else {
                            if ((iZzg2 & 1) != 0) {
                                long jZzw = zzedVar3.zzw();
                                zzajg zzajgVar2 = zzaisVar2.zzb;
                                zzajgVar2.zzb = jZzw;
                                zzajgVar2.zzc = jZzw;
                            }
                            zzaio zzaioVar = zzaisVar2.zze;
                            zzaisVar2.zzb.zza = new zzaio((iZzg2 & 2) != 0 ? zzedVar3.zzg() - 1 : zzaioVar.zza, (iZzg2 & 8) != 0 ? zzedVar3.zzg() : zzaioVar.zzb, (iZzg2 & 16) != 0 ? zzedVar3.zzg() : zzaioVar.zzc, (iZzg2 & 32) != 0 ? zzedVar3.zzg() : zzaioVar.zzd);
                        }
                        if (zzaisVar2 == null) {
                            sparseArray = sparseArray3;
                            i4 = i20;
                            i5 = size3;
                            i6 = i21;
                            zzesVar2 = zzesVar;
                            bArr = bArr4;
                        } else {
                            zzajg zzajgVar3 = zzaisVar2.zzb;
                            long j4 = zzajgVar3.zzp;
                            boolean z5 = zzajgVar3.zzq;
                            zzaisVar2.zzi();
                            zzaisVar2.zzl = true;
                            zzet zzetVarZzb2 = zzesVar3.zzb(1952867444);
                            if (zzetVarZzb2 == null || (i20 & 2) != 0) {
                                zzajgVar3.zzp = j4;
                                zzajgVar3.zzq = z5;
                            } else {
                                zzed zzedVar4 = zzetVarZzb2.zza;
                                zzedVar4.zzL(i14);
                                zzajgVar3.zzp = zzain.zza(zzedVar4.zzg()) == 1 ? zzedVar4.zzw() : zzedVar4.zzu();
                                zzajgVar3.zzq = true;
                            }
                            List list = zzesVar3.zzb;
                            int size4 = list.size();
                            int i23 = 0;
                            int i24 = 0;
                            int i25 = 0;
                            while (true) {
                                i7 = 1953658222;
                                if (i23 >= size4) {
                                    break;
                                }
                                SparseArray sparseArray4 = sparseArray3;
                                zzet zzetVar2 = (zzet) list.get(i23);
                                int i26 = size3;
                                if (zzetVar2.zzd == 1953658222) {
                                    zzed zzedVar5 = zzetVar2.zza;
                                    zzedVar5.zzL(12);
                                    int iZzp = zzedVar5.zzp();
                                    if (iZzp > 0) {
                                        i25 += iZzp;
                                        i13 = 1;
                                        i24++;
                                    } else {
                                        i13 = 1;
                                    }
                                } else {
                                    i13 = 1;
                                }
                                i23 += i13;
                                size3 = i26;
                                sparseArray3 = sparseArray4;
                            }
                            sparseArray = sparseArray3;
                            i5 = size3;
                            zzaisVar2.zzh = 0;
                            zzaisVar2.zzg = 0;
                            zzaisVar2.zzf = 0;
                            zzajg zzajgVar4 = zzaisVar2.zzb;
                            zzajgVar4.zzd = i24;
                            zzajgVar4.zze = i25;
                            if (zzajgVar4.zzg.length < i24) {
                                zzajgVar4.zzf = new long[i24];
                                zzajgVar4.zzg = new int[i24];
                            }
                            if (zzajgVar4.zzh.length < i25) {
                                int i27 = (i25 * 125) / 100;
                                zzajgVar4.zzh = new int[i27];
                                zzajgVar4.zzi = new long[i27];
                                zzajgVar4.zzj = new boolean[i27];
                                zzajgVar4.zzl = new boolean[i27];
                            }
                            int i28 = 0;
                            int i29 = 0;
                            int i30 = 0;
                            while (true) {
                                long j5 = 0;
                                if (i28 >= size4) {
                                    break;
                                }
                                zzet zzetVar3 = (zzet) list.get(i28);
                                if (zzetVar3.zzd == i7) {
                                    int i31 = i29 + 1;
                                    zzed zzedVar6 = zzetVar3.zza;
                                    zzedVar6.zzL(8);
                                    int iZzg3 = zzedVar6.zzg();
                                    zzaje zzajeVar3 = zzaisVar2.zzd.zza;
                                    zzajg zzajgVar5 = zzaisVar2.zzb;
                                    zzaio zzaioVar2 = zzajgVar5.zza;
                                    int i32 = zzen.zza;
                                    zzajgVar5.zzg[i29] = zzedVar6.zzp();
                                    long[] jArr2 = zzajgVar5.zzf;
                                    long j6 = zzajgVar5.zzb;
                                    jArr2[i29] = j6;
                                    if ((iZzg3 & 1) != 0) {
                                        jArr2[i29] = j6 + ((long) zzedVar6.zzg());
                                    }
                                    boolean z6 = (iZzg3 & 4) != 0;
                                    int iZzg4 = zzaioVar2.zzd;
                                    if (z6) {
                                        iZzg4 = zzedVar6.zzg();
                                    }
                                    int i33 = iZzg3 & 256;
                                    int i34 = iZzg3 & 512;
                                    int i35 = iZzg3 & 1024;
                                    int i36 = iZzg3 & C13781a.f101803n;
                                    long[] jArr3 = zzajeVar3.zzh;
                                    if (jArr3 != null) {
                                        i11 = iZzg4;
                                        zzajgVar = zzajgVar3;
                                        if (jArr3.length != 1 || (jArr = zzajeVar3.zzi) == null) {
                                            z3 = z6;
                                            i12 = i28;
                                            zzaisVar = zzaisVar2;
                                        } else {
                                            long j7 = jArr3[0];
                                            if (j7 == 0) {
                                                z3 = z6;
                                                i12 = i28;
                                                zzaisVar = zzaisVar2;
                                            } else {
                                                long j8 = j7 + jArr[0];
                                                zzaisVar = zzaisVar2;
                                                z3 = z6;
                                                i12 = i28;
                                                if (zzen.zzu(j8, 1000000L, zzajeVar3.zzd, RoundingMode.FLOOR) >= zzajeVar3.zze) {
                                                }
                                            }
                                            j5 = zzajeVar3.zzi[0];
                                        }
                                    } else {
                                        z3 = z6;
                                        i11 = iZzg4;
                                        zzajgVar = zzajgVar3;
                                        zzaisVar = zzaisVar2;
                                        i12 = i28;
                                    }
                                    int[] iArr = zzajgVar5.zzh;
                                    long[] jArr4 = zzajgVar5.zzi;
                                    boolean[] zArr = zzajgVar5.zzj;
                                    i9 = i12;
                                    boolean z7 = zzajeVar3.zzb == 2 && (i20 & 1) != 0;
                                    int i37 = i30 + zzajgVar5.zzg[i29];
                                    long j9 = zzajeVar3.zzc;
                                    i10 = i20;
                                    long j10 = zzajgVar5.zzp;
                                    boolean z8 = z7;
                                    int i38 = i30;
                                    while (i38 < i37) {
                                        int iZzg5 = i33 != 0 ? zzedVar6.zzg() : zzaioVar2.zzb;
                                        zzg(iZzg5);
                                        int iZzg6 = i34 != 0 ? zzedVar6.zzg() : zzaioVar2.zzc;
                                        zzg(iZzg6);
                                        if (i35 != 0) {
                                            iZzg = zzedVar6.zzg();
                                        } else if (i38 != 0) {
                                            iZzg = zzaioVar2.zzd;
                                        } else if (z3) {
                                            iZzg = i11;
                                            i38 = 0;
                                        } else {
                                            i38 = 0;
                                            iZzg = zzaioVar2.zzd;
                                        }
                                        long jZzu2 = zzen.zzu((((long) (i36 != 0 ? zzedVar6.zzg() : 0)) + j10) - j5, 1000000L, j9, RoundingMode.FLOOR);
                                        jArr4[i38] = jZzu2;
                                        if (!zzajgVar5.zzq) {
                                            jArr4[i38] = jZzu2 + zzaisVar.zzd.zzh;
                                        }
                                        iArr[i38] = iZzg6;
                                        if (((iZzg >> 16) & 1) != 0) {
                                            z4 = false;
                                        } else if (!z8) {
                                            z4 = true;
                                        } else if (i38 == 0) {
                                            z4 = true;
                                            i38 = 0;
                                        } else {
                                            z4 = false;
                                        }
                                        zArr[i38] = z4;
                                        j10 += (long) iZzg5;
                                        i38++;
                                        j9 = j9;
                                        i37 = i37;
                                        i33 = i33;
                                        i34 = i34;
                                        zzaioVar2 = zzaioVar2;
                                        i35 = i35;
                                    }
                                    int i39 = i37;
                                    zzajgVar5.zzp = j10;
                                    i29 = i31;
                                    i30 = i39;
                                } else {
                                    i9 = i28;
                                    i10 = i20;
                                    bArr4 = bArr4;
                                    zzajgVar = zzajgVar3;
                                    zzesVar3 = zzesVar3;
                                    zzaisVar = zzaisVar2;
                                }
                                i28 = i9 + 1;
                                zzaisVar2 = zzaisVar;
                                list = list;
                                size4 = size4;
                                zzesVar = zzesVar;
                                i21 = i21;
                                bArr4 = bArr4;
                                zzesVar3 = zzesVar3;
                                zzajgVar3 = zzajgVar;
                                i20 = i10;
                                i7 = 1953658222;
                            }
                            i4 = i20;
                            byte[] bArr5 = bArr4;
                            i6 = i21;
                            zzesVar2 = zzesVar;
                            zzajg zzajgVar6 = zzajgVar3;
                            zzes zzesVar4 = zzesVar3;
                            zzaje zzajeVar4 = zzaisVar2.zzd.zza;
                            zzaio zzaioVar3 = zzajgVar6.zza;
                            zzaioVar3.getClass();
                            zzajf zzajfVarZza = zzajeVar4.zza(zzaioVar3.zza);
                            zzet zzetVarZzb3 = zzesVar4.zzb(1935763834);
                            if (zzetVarZzb3 != null) {
                                zzajfVarZza.getClass();
                                int i40 = zzajfVarZza.zzd;
                                zzed zzedVar7 = zzetVarZzb3.zza;
                                zzedVar7.zzL(8);
                                if ((zzedVar7.zzg() & 1) == 1) {
                                    zzedVar7.zzM(8);
                                }
                                int iZzm = zzedVar7.zzm();
                                int iZzp2 = zzedVar7.zzp();
                                int i41 = zzajgVar6.zze;
                                if (iZzp2 > i41) {
                                    throw zzbh.zza("Saiz sample count " + iZzp2 + " is greater than fragment sample count" + i41, null);
                                }
                                if (iZzm == 0) {
                                    boolean[] zArr2 = zzajgVar6.zzl;
                                    i8 = 0;
                                    for (int i42 = 0; i42 < iZzp2; i42++) {
                                        int iZzm2 = zzedVar7.zzm();
                                        i8 += iZzm2;
                                        zArr2[i42] = iZzm2 > i40;
                                    }
                                    z2 = false;
                                } else {
                                    boolean z9 = iZzm > i40;
                                    i8 = iZzm * iZzp2;
                                    z2 = false;
                                    Arrays.fill(zzajgVar6.zzl, 0, iZzp2, z9);
                                }
                                Arrays.fill(zzajgVar6.zzl, iZzp2, zzajgVar6.zze, z2);
                                if (i8 > 0) {
                                    zzajgVar6.zza(i8);
                                }
                            }
                            zzet zzetVarZzb4 = zzesVar4.zzb(1935763823);
                            if (zzetVarZzb4 != null) {
                                zzed zzedVar8 = zzetVarZzb4.zza;
                                zzedVar8.zzL(8);
                                int iZzg7 = zzedVar8.zzg();
                                if ((iZzg7 & 1) == 1) {
                                    zzedVar8.zzM(8);
                                }
                                int iZzp3 = zzedVar8.zzp();
                                if (iZzp3 != 1) {
                                    throw zzbh.zza("Unexpected saio entry count: " + iZzp3, null);
                                }
                                zzajgVar6.zzc += zzain.zza(iZzg7) == 0 ? zzedVar8.zzu() : zzedVar8.zzw();
                            }
                            zzet zzetVarZzb5 = zzesVar4.zzb(1936027235);
                            if (zzetVarZzb5 != null) {
                                zzk(zzetVarZzb5.zza, 0, zzajgVar6);
                            }
                            String str = zzajfVarZza != null ? zzajfVarZza.zzb : null;
                            zzed zzedVar9 = null;
                            zzed zzedVar10 = null;
                            for (int i43 = 0; i43 < zzesVar4.zzb.size(); i43++) {
                                zzet zzetVar4 = (zzet) zzesVar4.zzb.get(i43);
                                zzed zzedVar11 = zzetVar4.zza;
                                int i44 = zzetVar4.zzd;
                                if (i44 == 1935828848) {
                                    zzedVar11.zzL(12);
                                    if (zzedVar11.zzg() == 1936025959) {
                                        zzedVar9 = zzedVar11;
                                    }
                                } else if (i44 == 1936158820) {
                                    zzedVar11.zzL(12);
                                    if (zzedVar11.zzg() == 1936025959) {
                                        zzedVar10 = zzedVar11;
                                    }
                                }
                            }
                            if (zzedVar9 != null && zzedVar10 != null) {
                                zzedVar9.zzL(8);
                                int iZza = zzain.zza(zzedVar9.zzg());
                                zzedVar9.zzM(4);
                                if (iZza == 1) {
                                    zzedVar9.zzM(4);
                                }
                                if (zzedVar9.zzg() != 1) {
                                    throw zzbh.zzc("Entry count in sbgp != 1 (unsupported).");
                                }
                                zzedVar10.zzL(8);
                                int iZza2 = zzain.zza(zzedVar10.zzg());
                                zzedVar10.zzM(4);
                                if (iZza2 == 1) {
                                    if (zzedVar10.zzu() == 0) {
                                        throw zzbh.zzc("Variable length description in sgpd found (unsupported)");
                                    }
                                } else if (iZza2 >= 2) {
                                    zzedVar10.zzM(4);
                                }
                                if (zzedVar10.zzu() != 1) {
                                    throw zzbh.zzc("Entry count in sgpd != 1 (unsupported).");
                                }
                                zzedVar10.zzM(1);
                                int iZzm3 = zzedVar10.zzm();
                                int i45 = (iZzm3 & PsExtractor.VIDEO_STREAM_MASK) >> 4;
                                int i46 = iZzm3 & 15;
                                if (zzedVar10.zzm() == 1) {
                                    int iZzm4 = zzedVar10.zzm();
                                    byte[] bArr6 = new byte[16];
                                    zzedVar10.zzH(bArr6, 0, 16);
                                    if (iZzm4 == 0) {
                                        int iZzm5 = zzedVar10.zzm();
                                        byte[] bArr7 = new byte[iZzm5];
                                        zzedVar10.zzH(bArr7, 0, iZzm5);
                                        bArr3 = bArr7;
                                    } else {
                                        bArr3 = null;
                                    }
                                    zzajgVar6.zzk = true;
                                    zzajgVar6.zzm = new zzajf(true, str, iZzm4, bArr6, i45, i46, bArr3);
                                }
                            }
                            int size5 = zzesVar4.zzb.size();
                            int i47 = 0;
                            while (i47 < size5) {
                                zzet zzetVar5 = (zzet) zzesVar4.zzb.get(i47);
                                if (zzetVar5.zzd == 1970628964) {
                                    zzed zzedVar12 = zzetVar5.zza;
                                    zzedVar12.zzL(8);
                                    bArr2 = bArr5;
                                    zzedVar12.zzH(bArr2, 0, 16);
                                    if (Arrays.equals(bArr2, zza)) {
                                        zzk(zzedVar12, 16, zzajgVar6);
                                    }
                                } else {
                                    bArr2 = bArr5;
                                }
                                i47++;
                                bArr5 = bArr2;
                            }
                            bArr = bArr5;
                        }
                    } else {
                        sparseArray = sparseArray3;
                        i4 = i20;
                        i5 = size3;
                        i6 = i21;
                        zzesVar2 = zzesVar;
                        bArr = bArr4;
                    }
                    i14 = 8;
                    bArr4 = bArr;
                    size3 = i5;
                    sparseArray3 = sparseArray;
                    zzesVar = zzesVar2;
                    i20 = i4;
                    i21 = i6 + 1;
                }
                zzw zzwVarZzh2 = zzh(zzesVar.zzb);
                zzaitVar = this;
                if (zzwVarZzh2 != null) {
                    int size6 = zzaitVar.zzf.size();
                    for (int i48 = 0; i48 < size6; i48++) {
                        zzais zzaisVar3 = (zzais) zzaitVar.zzf.valueAt(i48);
                        zzaje zzajeVar5 = zzaisVar3.zzd.zza;
                        zzaio zzaioVar4 = zzaisVar3.zzb.zza;
                        int i49 = zzen.zza;
                        zzajf zzajfVarZza2 = zzajeVar5.zza(zzaioVar4.zza);
                        zzw zzwVarZzb = zzwVarZzh2.zzb(zzajfVarZza2 != null ? zzajfVarZza2.zzb : null);
                        zzab zzabVarZzb = zzaisVar3.zzd.zza.zzf.zzb();
                        zzabVarZzb.zzF(zzwVarZzb);
                        zzaisVar3.zza.zzl(zzabVarZzb.zzaf());
                    }
                }
                if (zzaitVar.zzy != C16907C.TIME_UNSET) {
                    int size7 = zzaitVar.zzf.size();
                    for (int i50 = 0; i50 < size7; i50++) {
                        zzais zzaisVar4 = (zzais) zzaitVar.zzf.valueAt(i50);
                        long j11 = zzaitVar.zzy;
                        int i51 = zzaisVar4.zzf;
                        while (true) {
                            zzajg zzajgVar7 = zzaisVar4.zzb;
                            if (i51 >= zzajgVar7.zze || zzajgVar7.zzi[i51] > j11) {
                                break;
                            }
                            if (zzajgVar7.zzj[i51]) {
                                zzaisVar4.zzi = i51;
                            }
                            i51++;
                        }
                    }
                    zzaitVar.zzy = C16907C.TIME_UNSET;
                }
            } else {
                zzaitVar = zzaitVar2;
                if (!zzaitVar.zzn.isEmpty()) {
                    ((zzes) zzaitVar.zzn.peek()).zzc(zzesVar);
                }
            }
            zzaitVar2 = zzaitVar;
        }
        zzj();
    }

    private static final zzaio zzm(SparseArray sparseArray, int i3) {
        if (sparseArray.size() == 1) {
            return (zzaio) sparseArray.valueAt(0);
        }
        zzaio zzaioVar = (zzaio) sparseArray.get(i3);
        zzaioVar.getClass();
        return zzaioVar;
    }

    final /* synthetic */ void zza(long j3, zzed zzedVar) {
        zzacd.zza(j3, zzedVar, this.zzJ);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:107:0x0252  */
    /* JADX WARN: Code duplicated, block: B:108:0x0258  */
    /* JADX WARN: Code duplicated, block: B:112:0x0274  */
    /* JADX WARN: Code duplicated, block: B:113:0x0279  */
    /* JADX WARN: Code duplicated, block: B:117:0x0290  */
    /* JADX WARN: Code duplicated, block: B:119:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:122:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:125:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:403:0x026a A[EDGE_INSN: B:403:0x026a->B:110:0x026a BREAK  A[LOOP:5: B:64:0x0136->B:66:0x013c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:409:0x01e5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x0136 A[LOOP:5: B:64:0x0136->B:66:0x013c, LOOP_START] */
    /* JADX WARN: Code duplicated, block: B:66:0x013c A[LOOP:5: B:64:0x0136->B:66:0x013c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:67:0x0147  */
    /* JADX WARN: Code duplicated, block: B:70:0x015f  */
    /* JADX WARN: Code duplicated, block: B:72:0x0165  */
    /* JADX WARN: Code duplicated, block: B:74:0x0175  */
    /* JADX WARN: Code duplicated, block: B:76:0x0192  */
    /* JADX WARN: Code duplicated, block: B:87:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:98:0x01ed  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.gms.internal.ads.zzacr
    public final int zzb(zzacs zzacsVar, zzadn zzadnVar) throws IOException {
        boolean z2;
        int i3;
        long jZzu;
        long jZzu2;
        String str;
        String str2;
        long jZzu3;
        long j3;
        long jZzw;
        long jZzw2;
        zzais zzaisVar;
        zzaje zzajeVar;
        zzadx zzadxVar;
        long jZze;
        int i4;
        byte[] bArrZzN;
        int i5;
        int i6;
        int i7;
        int iZzf;
        int i8;
        int iZzg;
        boolean z3;
        String str3;
        zzajf zzajfVarZzf;
        zzadw zzadwVar;
        zzair zzairVar;
        long j4;
        zzadx[] zzadxVarArr;
        int length;
        int i9;
        int i10;
        int i11;
        int iZzc;
        zzacs zzacsVar2 = zzacsVar;
        loop0: while (true) {
            z2 = true;
            while (true) {
                int i12 = this.zzr;
                i3 = 0;
                if (i12 == 0) {
                    if (this.zzu == 0) {
                        if (!zzacsVar2.zzn(this.zzm.zzN(), 0, 8, true)) {
                            this.zzp.zzc();
                            return -1;
                        }
                        this.zzu = 8;
                        this.zzm.zzL(0);
                        this.zzt = this.zzm.zzu();
                        this.zzs = this.zzm.zzg();
                    }
                    long j5 = this.zzt;
                    if (j5 == 1) {
                        zzacsVar2.zzi(this.zzm.zzN(), 8, 8);
                        this.zzu += 8;
                        this.zzt = this.zzm.zzw();
                    } else if (j5 == 0) {
                        long jZzd = zzacsVar.zzd();
                        if (jZzd == -1) {
                            jZzd = !this.zzn.isEmpty() ? ((zzes) this.zzn.peek()).zza : -1L;
                        }
                        if (jZzd != -1) {
                            this.zzt = (jZzd - zzacsVar.zzf()) + ((long) this.zzu);
                        }
                    }
                    long j6 = this.zzt;
                    long j7 = this.zzu;
                    if (j6 < j7) {
                        throw zzbh.zzc("Atom size less than header length (unsupported).");
                    }
                    long jZzf = zzacsVar.zzf() - j7;
                    int i13 = this.zzs;
                    if ((i13 == 1836019558 || i13 == 1835295092) && !this.zzK) {
                        this.zzH.zzO(new zzadp(this.zzz, jZzf));
                        this.zzK = true;
                    }
                    if (this.zzs == 1836019558) {
                        int size = this.zzf.size();
                        for (int i14 = 0; i14 < size; i14++) {
                            zzajg zzajgVar = ((zzais) this.zzf.valueAt(i14)).zzb;
                            zzajgVar.zzc = jZzf;
                            zzajgVar.zzb = jZzf;
                        }
                    }
                    int i15 = this.zzs;
                    if (i15 == 1835295092) {
                        this.zzB = null;
                        this.zzw = jZzf + this.zzt;
                        this.zzr = 2;
                        break;
                    }
                    if (i15 == 1836019574 || i15 == 1953653099 || i15 == 1835297121 || i15 == 1835626086 || i15 == 1937007212 || i15 == 1836019558 || i15 == 1953653094 || i15 == 1836475768 || i15 == 1701082227) {
                        z2 = true;
                        z2 = true;
                        long jZzf2 = (zzacsVar.zzf() + this.zzt) - 8;
                        this.zzn.push(new zzes(i15, jZzf2));
                        if (this.zzt == this.zzu) {
                            zzl(jZzf2);
                        } else {
                            zzj();
                        }
                    } else if (i15 == 1751411826 || i15 == 1835296868 || i15 == 1836476516 || i15 == 1936286840 || i15 == 1937011556 || i15 == 1937011827 || i15 == 1668576371 || i15 == 1937011555 || i15 == 1937011578 || i15 == 1937013298 || i15 == 1937007471 || i15 == 1668232756 || i15 == 1937011571 || i15 == 1952867444 || i15 == 1952868452 || i15 == 1953196132 || i15 == 1953654136 || i15 == 1953658222 || i15 == 1886614376 || i15 == 1935763834 || i15 == 1935763823 || i15 == 1936027235 || i15 == 1970628964 || i15 == 1935828848 || i15 == 1936158820 || i15 == 1701606260 || i15 == 1835362404 || i15 == 1701671783) {
                        if (this.zzu != 8) {
                            throw zzbh.zzc("Leaf atom defines extended atom size (unsupported).");
                        }
                        if (this.zzt > 2147483647L) {
                            throw zzbh.zzc("Leaf atom with length > 2147483647 (unsupported).");
                        }
                        zzed zzedVar = new zzed((int) this.zzt);
                        System.arraycopy(this.zzm.zzN(), 0, zzedVar.zzN(), 0, 8);
                        this.zzv = zzedVar;
                        z2 = true;
                        this.zzr = 1;
                    } else {
                        if (this.zzt > 2147483647L) {
                            throw zzbh.zzc("Skipping atom with length > 2147483647 (unsupported).");
                        }
                        this.zzv = null;
                        z2 = true;
                        this.zzr = 1;
                    }
                } else {
                    if (i12 == z2) {
                        int i16 = ((int) this.zzt) - this.zzu;
                        zzed zzedVar2 = this.zzv;
                        if (zzedVar2 != null) {
                            zzacsVar2.zzi(zzedVar2.zzN(), 8, i16);
                            zzet zzetVar = new zzet(this.zzs, zzedVar2);
                            long jZzf3 = zzacsVar.zzf();
                            if (this.zzn.isEmpty()) {
                                int i17 = zzetVar.zzd;
                                if (i17 == 1936286840) {
                                    zzed zzedVar3 = zzetVar.zza;
                                    zzedVar3.zzL(8);
                                    int iZza = zzain.zza(zzedVar3.zzg());
                                    zzedVar3.zzM(4);
                                    long jZzu4 = zzedVar3.zzu();
                                    if (iZza == 0) {
                                        jZzw = zzedVar3.zzu();
                                        jZzw2 = zzedVar3.zzu();
                                    } else {
                                        jZzw = zzedVar3.zzw();
                                        jZzw2 = zzedVar3.zzw();
                                    }
                                    long j8 = jZzf3 + jZzw2;
                                    long jZzu5 = zzen.zzu(jZzw, 1000000L, jZzu4, RoundingMode.FLOOR);
                                    zzedVar3.zzM(2);
                                    int iZzq = zzedVar3.zzq();
                                    int[] iArr = new int[iZzq];
                                    long[] jArr = new long[iZzq];
                                    long[] jArr2 = new long[iZzq];
                                    long[] jArr3 = new long[iZzq];
                                    long jZzu6 = jZzu5;
                                    int i18 = 0;
                                    while (i18 < iZzq) {
                                        int iZzg2 = zzedVar3.zzg();
                                        if ((iZzg2 & Integer.MIN_VALUE) != 0) {
                                            throw zzbh.zza("Unhandled indirect reference", null);
                                        }
                                        long jZzu7 = zzedVar3.zzu();
                                        iArr[i18] = iZzg2 & Integer.MAX_VALUE;
                                        jArr[i18] = j8;
                                        jArr3[i18] = jZzu6;
                                        jZzw += jZzu7;
                                        jZzu6 = zzen.zzu(jZzw, 1000000L, jZzu4, RoundingMode.FLOOR);
                                        jArr2[i18] = jZzu6 - jArr3[i18];
                                        zzedVar3.zzM(4);
                                        j8 += (long) iArr[i18];
                                        i18++;
                                        iZzq = iZzq;
                                        jZzu4 = jZzu4;
                                    }
                                    Pair pairCreate = Pair.create(Long.valueOf(jZzu5), new zzace(iArr, jArr, jArr2, jArr3));
                                    this.zzA = ((Long) pairCreate.first).longValue();
                                    this.zzH.zzO((zzadq) pairCreate.second);
                                    this.zzK = true;
                                } else if (i17 == 1701671783) {
                                    zzed zzedVar4 = zzetVar.zza;
                                    if (this.zzI.length != 0) {
                                        zzedVar4.zzL(8);
                                        int iZza2 = zzain.zza(zzedVar4.zzg());
                                        if (iZza2 == 0) {
                                            String strZzy = zzedVar4.zzy((char) 0);
                                            strZzy.getClass();
                                            String strZzy2 = zzedVar4.zzy((char) 0);
                                            strZzy2.getClass();
                                            long jZzu8 = zzedVar4.zzu();
                                            long jZzu9 = zzedVar4.zzu();
                                            RoundingMode roundingMode = RoundingMode.FLOOR;
                                            jZzu = zzen.zzu(jZzu9, 1000000L, jZzu8, roundingMode);
                                            long j9 = this.zzA;
                                            long j10 = j9 != C16907C.TIME_UNSET ? j9 + jZzu : -9223372036854775807L;
                                            jZzu2 = zzen.zzu(zzedVar4.zzu(), 1000L, jZzu8, roundingMode);
                                            str = strZzy;
                                            str2 = strZzy2;
                                            jZzu3 = zzedVar4.zzu();
                                            j3 = j10;
                                        } else if (iZza2 != 1) {
                                            zzdt.zzf("FragmentedMp4Extractor", "Skipping unsupported emsg version: " + iZza2);
                                        } else {
                                            long jZzu10 = zzedVar4.zzu();
                                            long jZzw3 = zzedVar4.zzw();
                                            RoundingMode roundingMode2 = RoundingMode.FLOOR;
                                            long jZzu11 = zzen.zzu(jZzw3, 1000000L, jZzu10, roundingMode2);
                                            long jZzu12 = zzen.zzu(zzedVar4.zzu(), 1000L, jZzu10, roundingMode2);
                                            long jZzu13 = zzedVar4.zzu();
                                            String strZzy3 = zzedVar4.zzy((char) 0);
                                            strZzy3.getClass();
                                            String strZzy4 = zzedVar4.zzy((char) 0);
                                            strZzy4.getClass();
                                            jZzu2 = jZzu12;
                                            jZzu3 = jZzu13;
                                            str = strZzy3;
                                            str2 = strZzy4;
                                            j3 = jZzu11;
                                            jZzu = -9223372036854775807L;
                                        }
                                        byte[] bArr = new byte[zzedVar4.zzb()];
                                        zzedVar4.zzH(bArr, 0, zzedVar4.zzb());
                                        zzed zzedVar5 = new zzed(this.zzl.zza(new zzafo(str, str2, jZzu2, jZzu3, bArr)));
                                        int iZzb = zzedVar5.zzb();
                                        for (zzadx zzadxVar2 : this.zzI) {
                                            zzedVar5.zzL(0);
                                            zzadxVar2.zzq(zzedVar5, iZzb);
                                        }
                                        if (j3 == C16907C.TIME_UNSET) {
                                            this.zzo.addLast(new zzair(jZzu, true, iZzb));
                                            this.zzx += iZzb;
                                        } else if (this.zzo.isEmpty()) {
                                            for (zzadx zzadxVar3 : this.zzI) {
                                                zzadxVar3.zzs(j3, 1, iZzb, 0, null);
                                            }
                                        } else {
                                            this.zzo.addLast(new zzair(j3, false, iZzb));
                                            this.zzx += iZzb;
                                        }
                                    }
                                }
                                zzacsVar2 = zzacsVar;
                            } else {
                                ((zzes) this.zzn.peek()).zzd(zzetVar);
                            }
                        } else {
                            zzacsVar2.zzk(i16);
                        }
                        zzl(zzacsVar.zzf());
                        break;
                    }
                    long j11 = Long.MAX_VALUE;
                    if (i12 != 2) {
                        zzaisVar = this.zzB;
                        if (zzaisVar != null) {
                            break loop0;
                        }
                        SparseArray sparseArray = this.zzf;
                        int size2 = sparseArray.size();
                        long j12 = Long.MAX_VALUE;
                        zzais zzaisVar2 = null;
                        for (int i19 = 0; i19 < size2; i19 += z2 ? 1 : 0) {
                            zzais zzaisVar3 = (zzais) sparseArray.valueAt(i19);
                            if ((zzaisVar3.zzl || zzaisVar3.zzf != zzaisVar3.zzd.zzb) && (!zzaisVar3.zzl || zzaisVar3.zzh != zzaisVar3.zzb.zzd)) {
                                long jZzd2 = zzaisVar3.zzd();
                                if (jZzd2 < j12) {
                                    zzaisVar2 = zzaisVar3;
                                    j12 = jZzd2;
                                }
                            }
                        }
                        if (zzaisVar2 != null) {
                            int iZzd = (int) (zzaisVar2.zzd() - zzacsVar.zzf());
                            if (iZzd < 0) {
                                zzdt.zzf("FragmentedMp4Extractor", "Ignoring negative offset to sample data.");
                                iZzd = 0;
                            }
                            zzacsVar2.zzk(iZzd);
                            this.zzB = zzaisVar2;
                            zzaisVar = zzaisVar2;
                            break loop0;
                        }
                        int iZzf2 = (int) (this.zzw - zzacsVar.zzf());
                        if (iZzf2 < 0) {
                            throw zzbh.zza("Offset to end of mdat was negative.", null);
                        }
                        zzacsVar2.zzk(iZzf2);
                        zzj();
                    } else {
                        int size3 = this.zzf.size();
                        zzais zzaisVar4 = null;
                        for (int i20 = 0; i20 < size3; i20 += z2 ? 1 : 0) {
                            zzajg zzajgVar2 = ((zzais) this.zzf.valueAt(i20)).zzb;
                            if (zzajgVar2.zzo) {
                                long j13 = zzajgVar2.zzc;
                                if (j13 < j11) {
                                    zzaisVar4 = (zzais) this.zzf.valueAt(i20);
                                    j11 = j13;
                                }
                            }
                        }
                        if (zzaisVar4 == null) {
                            this.zzr = 3;
                        } else {
                            int iZzf3 = (int) (j11 - zzacsVar.zzf());
                            if (iZzf3 < 0) {
                                throw zzbh.zza("Offset to encryption data was negative.", null);
                            }
                            zzacsVar2.zzk(iZzf3);
                            zzajg zzajgVar3 = zzaisVar4.zzb;
                            zzed zzedVar6 = zzajgVar3.zzn;
                            zzacsVar2.zzi(zzedVar6.zzN(), 0, zzedVar6.zze());
                            zzajgVar3.zzn.zzL(0);
                            zzajgVar3.zzo = false;
                        }
                    }
                }
            }
        }
        char c3 = 6;
        if (this.zzr == 3) {
            int iZzb2 = zzaisVar.zzb();
            this.zzC = iZzb2;
            this.zzF = z2;
            if (zzaisVar.zzf < zzaisVar.zzi) {
                zzacsVar2.zzk(iZzb2);
                zzajf zzajfVarZzf2 = zzaisVar.zzf();
                if (zzajfVarZzf2 != null) {
                    zzed zzedVar7 = zzaisVar.zzb.zzn;
                    int i21 = zzajfVarZzf2.zzd;
                    if (i21 != 0) {
                        zzedVar7.zzM(i21);
                    }
                    if (zzaisVar.zzb.zzb(zzaisVar.zzf)) {
                        zzedVar7.zzM(zzedVar7.zzq() * 6);
                    }
                }
                if (!zzaisVar.zzk()) {
                    this.zzB = null;
                }
            } else {
                if (zzaisVar.zzd.zza.zzg == z2) {
                    this.zzC = iZzb2 - 8;
                    zzacsVar2.zzk(8);
                }
                if ("audio/ac4".equals(zzaisVar.zzd.zza.zzf.zzo)) {
                    this.zzD = zzaisVar.zzc(this.zzC, 7);
                    zzabu.zzb(this.zzC, this.zzk);
                    zzaisVar.zza.zzq(this.zzk, 7);
                    iZzc = this.zzD + 7;
                    this.zzD = iZzc;
                } else {
                    iZzc = zzaisVar.zzc(this.zzC, 0);
                    this.zzD = iZzc;
                }
                this.zzC += iZzc;
                this.zzr = 4;
                this.zzE = 0;
                zzajeVar = zzaisVar.zzd.zza;
                zzadxVar = zzaisVar.zza;
                jZze = zzaisVar.zze();
                i4 = zzajeVar.zzj;
                if (i4 == 0) {
                    while (true) {
                        i10 = this.zzD;
                        i11 = this.zzC;
                        if (i10 < i11) {
                            break;
                        }
                        this.zzD += zzadxVar.zzf(zzacsVar2, i11 - i10, false);
                    }
                } else {
                    bArrZzN = this.zzh.zzN();
                    bArrZzN[0] = 0;
                    bArrZzN[z2 ? 1 : 0] = 0;
                    bArrZzN[2] = 0;
                    i5 = i4 + 1;
                    i6 = 4 - i4;
                    while (this.zzD < this.zzC) {
                        i7 = this.zzE;
                        if (i7 == 0) {
                            zzacsVar2.zzi(bArrZzN, i6, i5);
                            this.zzh.zzL(i3);
                            iZzg = this.zzh.zzg();
                            if (iZzg > 0) {
                                throw zzbh.zza("Invalid NAL length", null);
                            }
                            this.zzE = iZzg - 1;
                            this.zzg.zzL(i3);
                            zzadxVar.zzq(this.zzg, 4);
                            zzadxVar.zzq(this.zzh, z2 ? 1 : 0);
                            if (this.zzJ.length > 0) {
                                str3 = zzajeVar.zzf.zzo;
                                byte b3 = bArrZzN[4];
                                byte[] bArr2 = zzfp.zza;
                                if (("video/avc".equals(str3) || (b3 & Ascii.f52492US) != c3) && !("video/hevc".equals(str3) && ((b3 & 126) >> (z2 ? 1 : 0)) == 39)) {
                                    z3 = false;
                                } else {
                                    z3 = true;
                                }
                            } else {
                                z3 = false;
                            }
                            this.zzG = z3;
                            this.zzD += 5;
                            this.zzC += i6;
                            if (this.zzF && Objects.equals(zzaisVar.zzd.zza.zzf.zzo, "video/avc") && zzfp.zzi(bArrZzN[4])) {
                                this.zzF = z2;
                            }
                        } else {
                            if (this.zzG) {
                                this.zzi.zzI(i7);
                                zzacsVar2.zzi(this.zzi.zzN(), 0, this.zzE);
                                zzadxVar.zzq(this.zzi, this.zzE);
                                iZzf = this.zzE;
                                zzed zzedVar8 = this.zzi;
                                int iZzb3 = zzfp.zzb(zzedVar8.zzN(), zzedVar8.zze());
                                this.zzi.zzL("video/hevc".equals(zzajeVar.zzf.zzo) ? 1 : 0);
                                this.zzi.zzK(iZzb3);
                                i8 = zzajeVar.zzf.zzq;
                                if (i8 != -1 && i8 != this.zzp.zza()) {
                                    this.zzp.zzd(zzajeVar.zzf.zzq);
                                }
                                this.zzp.zzb(jZze, this.zzi);
                                if ((zzaisVar.zza() & 5) != 0) {
                                    this.zzp.zzc();
                                }
                            } else {
                                iZzf = zzadxVar.zzf(zzacsVar2, i7, false);
                            }
                            this.zzD += iZzf;
                            this.zzE -= iZzf;
                            c3 = 6;
                        }
                        i3 = 0;
                    }
                }
                int iZza3 = zzaisVar.zza();
                zzajfVarZzf = zzaisVar.zzf();
                if (zzajfVarZzf != null) {
                    zzadwVar = zzajfVarZzf.zzc;
                } else {
                    zzadwVar = null;
                }
                zzadxVar.zzs(jZze, iZza3, this.zzC, 0, zzadwVar);
                while (!this.zzo.isEmpty()) {
                    zzairVar = (zzair) this.zzo.removeFirst();
                    this.zzx -= zzairVar.zzc;
                    j4 = zzairVar.zza;
                    if (zzairVar.zzb) {
                        j4 += jZze;
                    }
                    zzadxVarArr = this.zzI;
                    i9 = 0;
                    for (length = zzadxVarArr.length; i9 < length; length = length) {
                        zzadxVarArr[i9].zzs(j4, 1, zzairVar.zzc, this.zzx, null);
                        i9++;
                    }
                }
                if (!zzaisVar.zzk()) {
                    this.zzB = null;
                }
            }
        } else {
            zzajeVar = zzaisVar.zzd.zza;
            zzadxVar = zzaisVar.zza;
            jZze = zzaisVar.zze();
            i4 = zzajeVar.zzj;
            if (i4 == 0) {
                while (true) {
                    i10 = this.zzD;
                    i11 = this.zzC;
                    if (i10 < i11) {
                        break;
                        break;
                    }
                    this.zzD += zzadxVar.zzf(zzacsVar2, i11 - i10, false);
                }
            } else {
                bArrZzN = this.zzh.zzN();
                bArrZzN[0] = 0;
                bArrZzN[z2 ? 1 : 0] = 0;
                bArrZzN[2] = 0;
                i5 = i4 + 1;
                i6 = 4 - i4;
                while (this.zzD < this.zzC) {
                    i7 = this.zzE;
                    if (i7 == 0) {
                        zzacsVar2.zzi(bArrZzN, i6, i5);
                        this.zzh.zzL(i3);
                        iZzg = this.zzh.zzg();
                        if (iZzg > 0) {
                            throw zzbh.zza("Invalid NAL length", null);
                        }
                        this.zzE = iZzg - 1;
                        this.zzg.zzL(i3);
                        zzadxVar.zzq(this.zzg, 4);
                        zzadxVar.zzq(this.zzh, z2 ? 1 : 0);
                        if (this.zzJ.length > 0) {
                            str3 = zzajeVar.zzf.zzo;
                            byte b4 = bArrZzN[4];
                            byte[] bArr3 = zzfp.zza;
                            if ("video/avc".equals(str3)) {
                                z3 = false;
                            } else {
                                z3 = false;
                            }
                        } else {
                            z3 = false;
                        }
                        this.zzG = z3;
                        this.zzD += 5;
                        this.zzC += i6;
                        if (this.zzF) {
                        }
                    } else {
                        if (this.zzG) {
                            this.zzi.zzI(i7);
                            zzacsVar2.zzi(this.zzi.zzN(), 0, this.zzE);
                            zzadxVar.zzq(this.zzi, this.zzE);
                            iZzf = this.zzE;
                            zzed zzedVar9 = this.zzi;
                            int iZzb4 = zzfp.zzb(zzedVar9.zzN(), zzedVar9.zze());
                            this.zzi.zzL("video/hevc".equals(zzajeVar.zzf.zzo) ? 1 : 0);
                            this.zzi.zzK(iZzb4);
                            i8 = zzajeVar.zzf.zzq;
                            if (i8 != -1) {
                                this.zzp.zzd(zzajeVar.zzf.zzq);
                            }
                            this.zzp.zzb(jZze, this.zzi);
                            if ((zzaisVar.zza() & 5) != 0) {
                                this.zzp.zzc();
                            }
                        } else {
                            iZzf = zzadxVar.zzf(zzacsVar2, i7, false);
                        }
                        this.zzD += iZzf;
                        this.zzE -= iZzf;
                        c3 = 6;
                    }
                    i3 = 0;
                }
            }
            int iZza4 = zzaisVar.zza();
            zzajfVarZzf = zzaisVar.zzf();
            if (zzajfVarZzf != null) {
                zzadwVar = zzajfVarZzf.zzc;
            } else {
                zzadwVar = null;
            }
            zzadxVar.zzs(jZze, iZza4, this.zzC, 0, zzadwVar);
            while (!this.zzo.isEmpty()) {
                zzairVar = (zzair) this.zzo.removeFirst();
                this.zzx -= zzairVar.zzc;
                j4 = zzairVar.zza;
                if (zzairVar.zzb) {
                    j4 += jZze;
                }
                zzadxVarArr = this.zzI;
                i9 = 0;
                while (i9 < length) {
                    zzadxVarArr[i9].zzs(j4, 1, zzairVar.zzc, this.zzx, null);
                    i9++;
                }
            }
            if (!zzaisVar.zzk()) {
                this.zzB = null;
            }
        }
        this.zzr = 3;
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzacr
    public final /* synthetic */ zzacr zzc() {
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzacr
    public final /* synthetic */ List zzd() {
        return this.zzq;
    }

    @Override // com.google.android.gms.internal.ads.zzacr
    public final void zze(zzacu zzacuVar) {
        int i3;
        if ((this.zzd & 32) == 0) {
            zzacuVar = new zzakj(zzacuVar, this.zzc);
        }
        this.zzH = zzacuVar;
        zzj();
        zzadx[] zzadxVarArr = new zzadx[2];
        this.zzI = zzadxVarArr;
        int i4 = 100;
        int i5 = 0;
        if ((this.zzd & 4) != 0) {
            zzadxVarArr[0] = this.zzH.zzw(100, 5);
            i3 = 1;
            i4 = 101;
        } else {
            i3 = 0;
        }
        zzadx[] zzadxVarArr2 = (zzadx[]) zzen.zzO(this.zzI, i3);
        this.zzI = zzadxVarArr2;
        for (zzadx zzadxVar : zzadxVarArr2) {
            zzadxVar.zzl(zzb);
        }
        this.zzJ = new zzadx[this.zze.size()];
        while (i5 < this.zzJ.length) {
            zzadx zzadxVarZzw = this.zzH.zzw(i4, 3);
            zzadxVarZzw.zzl((zzad) this.zze.get(i5));
            this.zzJ[i5] = zzadxVarZzw;
            i5++;
            i4++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzacr
    public final void zzf(long j3, long j4) {
        int size = this.zzf.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((zzais) this.zzf.valueAt(i3)).zzi();
        }
        this.zzo.clear();
        this.zzx = 0;
        this.zzp.zzc();
        this.zzy = j4;
        this.zzn.clear();
        zzj();
    }

    @Override // com.google.android.gms.internal.ads.zzacr
    public final boolean zzi(zzacs zzacsVar) throws IOException {
        zzadu zzaduVarZza = zzajd.zza(zzacsVar);
        this.zzq = zzaduVarZza != null ? zzfzo.zzo(zzaduVarZza) : zzfzo.zzn();
        return zzaduVarZza == null;
    }
}
