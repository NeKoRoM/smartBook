package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;

/* JADX INFO: loaded from: classes8.dex */
final class zzajy extends zzajw {

    @Nullable
    private zzajx zza;
    private int zzb;
    private boolean zzc;

    @Nullable
    private zzaec zzd;

    @Nullable
    private zzaea zze;

    zzajy() {
    }

    @Override // com.google.android.gms.internal.ads.zzajw
    protected final long zza(zzed zzedVar) {
        if ((zzedVar.zzN()[0] & 1) == 1) {
            return -1L;
        }
        byte b3 = zzedVar.zzN()[0];
        zzajx zzajxVar = this.zza;
        zzdb.zzb(zzajxVar);
        int i3 = !zzajxVar.zzd[(b3 >> 1) & (255 >>> (8 - zzajxVar.zze))].zza ? zzajxVar.zza.zze : zzajxVar.zza.zzf;
        int i4 = this.zzc ? (this.zzb + i3) / 4 : 0;
        if (zzedVar.zzc() < zzedVar.zze() + 4) {
            byte[] bArrCopyOf = Arrays.copyOf(zzedVar.zzN(), zzedVar.zze() + 4);
            zzedVar.zzJ(bArrCopyOf, bArrCopyOf.length);
        } else {
            zzedVar.zzK(zzedVar.zze() + 4);
        }
        long j3 = i4;
        byte[] bArrZzN = zzedVar.zzN();
        bArrZzN[zzedVar.zze() - 4] = (byte) (j3 & 255);
        bArrZzN[zzedVar.zze() - 3] = (byte) ((j3 >>> 8) & 255);
        bArrZzN[zzedVar.zze() - 2] = (byte) ((j3 >>> 16) & 255);
        bArrZzN[zzedVar.zze() - 1] = (byte) ((j3 >>> 24) & 255);
        this.zzc = true;
        this.zzb = i3;
        return j3;
    }

    @Override // com.google.android.gms.internal.ads.zzajw
    protected final void zzb(boolean z2) {
        super.zzb(z2);
        if (z2) {
            this.zza = null;
            this.zzd = null;
            this.zze = null;
        }
        this.zzb = 0;
        this.zzc = false;
    }

    /* JADX WARN: Code duplicated, block: B:167:0x03c7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:169:0x03c9  */
    @Override // com.google.android.gms.internal.ads.zzajw
    @EnsuresNonNullIf
    protected final boolean zzc(zzed zzedVar, long j3, zzajt zzajtVar) throws IOException {
        zzajx zzajxVar;
        int i3;
        int iZzb;
        int i4;
        int i5;
        if (this.zza != null) {
            zzajtVar.zza.getClass();
            return false;
        }
        zzaec zzaecVar = this.zzd;
        int i6 = 4;
        if (zzaecVar != null) {
            zzaea zzaeaVar = this.zze;
            if (zzaeaVar == null) {
                this.zze = zzaed.zzc(zzedVar, true, true);
            } else {
                byte[] bArr = new byte[zzedVar.zze()];
                System.arraycopy(zzedVar.zzN(), 0, bArr, 0, zzedVar.zze());
                int i7 = zzaecVar.zza;
                int i8 = 5;
                zzaed.zzd(5, zzedVar, false);
                int iZzm = zzedVar.zzm() + 1;
                zzadz zzadzVar = new zzadz(zzedVar.zzN());
                zzadzVar.zzc(zzedVar.zzd() * 8);
                int i9 = 0;
                while (true) {
                    int i10 = 2;
                    int i11 = 16;
                    if (i9 >= iZzm) {
                        zzaec zzaecVar2 = zzaecVar;
                        int i12 = 6;
                        int iZzb2 = zzadzVar.zzb(6) + 1;
                        for (int i13 = 0; i13 < iZzb2; i13++) {
                            if (zzadzVar.zzb(16) != 0) {
                                throw zzbh.zza("placeholder of time domain transforms not zeroed out", null);
                            }
                        }
                        int i14 = 1;
                        int iZzb3 = zzadzVar.zzb(6) + 1;
                        int i15 = 0;
                        while (true) {
                            int i16 = 3;
                            if (i15 >= iZzb3) {
                                int i17 = 1;
                                int iZzb4 = zzadzVar.zzb(i12) + 1;
                                int i18 = 0;
                                while (i18 < iZzb4) {
                                    if (zzadzVar.zzb(16) > 2) {
                                        throw zzbh.zza("residueType greater than 2 is not decodable", null);
                                    }
                                    zzadzVar.zzc(24);
                                    zzadzVar.zzc(24);
                                    zzadzVar.zzc(24);
                                    int iZzb5 = zzadzVar.zzb(i12) + i17;
                                    int i19 = 8;
                                    zzadzVar.zzc(8);
                                    int[] iArr = new int[iZzb5];
                                    for (int i20 = 0; i20 < iZzb5; i20++) {
                                        iArr[i20] = ((zzadzVar.zzd() ? zzadzVar.zzb(5) : 0) * 8) + zzadzVar.zzb(3);
                                    }
                                    int i21 = 0;
                                    while (i21 < iZzb5) {
                                        int i22 = 0;
                                        while (i22 < i19) {
                                            if ((iArr[i21] & (1 << i22)) != 0) {
                                                zzadzVar.zzc(i19);
                                            }
                                            i22++;
                                            i19 = 8;
                                        }
                                        i21++;
                                        i19 = 8;
                                    }
                                    i18++;
                                    i12 = 6;
                                    i17 = 1;
                                }
                                int iZzb6 = zzadzVar.zzb(i12) + 1;
                                for (int i23 = 0; i23 < iZzb6; i23++) {
                                    int iZzb7 = zzadzVar.zzb(16);
                                    if (iZzb7 != 0) {
                                        zzdt.zzc("VorbisUtil", "mapping type other than 0 not supported: " + iZzb7);
                                    } else {
                                        if (zzadzVar.zzd()) {
                                            i3 = 1;
                                            iZzb = zzadzVar.zzb(4) + 1;
                                        } else {
                                            i3 = 1;
                                            iZzb = 1;
                                        }
                                        if (zzadzVar.zzd()) {
                                            int iZzb8 = zzadzVar.zzb(8) + i3;
                                            for (int i24 = 0; i24 < iZzb8; i24++) {
                                                int i25 = i7 - 1;
                                                zzadzVar.zzc(zzaed.zza(i25));
                                                zzadzVar.zzc(zzaed.zza(i25));
                                            }
                                        }
                                        if (zzadzVar.zzb(2) != 0) {
                                            throw zzbh.zza("to reserved bits must be zero after mapping coupling steps", null);
                                        }
                                        if (iZzb > 1) {
                                            for (int i26 = 0; i26 < i7; i26++) {
                                                zzadzVar.zzc(4);
                                            }
                                        }
                                        for (int i27 = 0; i27 < iZzb; i27++) {
                                            zzadzVar.zzc(8);
                                            zzadzVar.zzc(8);
                                            zzadzVar.zzc(8);
                                        }
                                    }
                                }
                                int iZzb9 = zzadzVar.zzb(6);
                                int i28 = iZzb9 + 1;
                                zzaeb[] zzaebVarArr = new zzaeb[i28];
                                for (int i29 = 0; i29 < i28; i29++) {
                                    zzaebVarArr[i29] = new zzaeb(zzadzVar.zzd(), zzadzVar.zzb(16), zzadzVar.zzb(16), zzadzVar.zzb(8));
                                }
                                if (!zzadzVar.zzd()) {
                                    throw zzbh.zza("framing bit after modes not set as expected", null);
                                }
                                zzajxVar = new zzajx(zzaecVar2, zzaeaVar, bArr, zzaebVarArr, zzaed.zza(iZzb9));
                                break;
                            }
                            int iZzb10 = zzadzVar.zzb(i11);
                            if (iZzb10 == 0) {
                                i4 = iZzb3;
                                int i30 = 8;
                                zzadzVar.zzc(8);
                                zzadzVar.zzc(16);
                                zzadzVar.zzc(16);
                                zzadzVar.zzc(6);
                                zzadzVar.zzc(8);
                                int iZzb11 = zzadzVar.zzb(4) + 1;
                                int i31 = 0;
                                while (i31 < iZzb11) {
                                    zzadzVar.zzc(i30);
                                    i31++;
                                    i30 = 8;
                                }
                            } else {
                                if (iZzb10 != i14) {
                                    throw zzbh.zza("floor type greater than 1 not decodable: " + iZzb10, null);
                                }
                                int iZzb12 = zzadzVar.zzb(i8);
                                int[] iArr2 = new int[iZzb12];
                                int i32 = -1;
                                for (int i33 = 0; i33 < iZzb12; i33++) {
                                    int iZzb13 = zzadzVar.zzb(4);
                                    iArr2[i33] = iZzb13;
                                    if (iZzb13 > i32) {
                                        i32 = iZzb13;
                                    }
                                }
                                int i34 = i32 + 1;
                                int[] iArr3 = new int[i34];
                                int i35 = 0;
                                while (i35 < i34) {
                                    iArr3[i35] = zzadzVar.zzb(i16) + 1;
                                    int iZzb14 = zzadzVar.zzb(i10);
                                    if (iZzb14 > 0) {
                                        i5 = 8;
                                        zzadzVar.zzc(8);
                                    } else {
                                        i5 = 8;
                                    }
                                    int i36 = iZzb3;
                                    int i37 = 0;
                                    for (int i38 = 1; i37 < (i38 << iZzb14); i38 = 1) {
                                        zzadzVar.zzc(i5);
                                        i37++;
                                        i5 = 8;
                                    }
                                    i35++;
                                    iZzb3 = i36;
                                    i10 = 2;
                                    i16 = 3;
                                }
                                i4 = iZzb3;
                                zzadzVar.zzc(i10);
                                int iZzb15 = zzadzVar.zzb(4);
                                int i39 = 0;
                                int i40 = 0;
                                for (int i41 = 0; i41 < iZzb12; i41++) {
                                    i39 += iArr3[iArr2[i41]];
                                    while (i40 < i39) {
                                        zzadzVar.zzc(iZzb15);
                                        i40++;
                                    }
                                }
                            }
                            i15++;
                            iZzb3 = i4;
                            i12 = 6;
                            i10 = 2;
                            i11 = 16;
                            i14 = 1;
                            i8 = 5;
                        }
                    } else {
                        if (zzadzVar.zzb(24) != 5653314) {
                            throw zzbh.zza("expected code book to start with [0x56, 0x43, 0x42] at " + zzadzVar.zza(), null);
                        }
                        int iZzb16 = zzadzVar.zzb(16);
                        int iZzb17 = zzadzVar.zzb(24);
                        if (zzadzVar.zzd()) {
                            zzadzVar.zzc(5);
                            for (int iZzb18 = 0; iZzb18 < iZzb17; iZzb18 += zzadzVar.zzb(zzaed.zza(iZzb17 - iZzb18))) {
                            }
                        } else {
                            boolean zZzd = zzadzVar.zzd();
                            for (int i42 = 0; i42 < iZzb17; i42++) {
                                if (!zZzd) {
                                    zzadzVar.zzc(5);
                                } else if (zzadzVar.zzd()) {
                                    zzadzVar.zzc(5);
                                }
                            }
                        }
                        int iZzb19 = zzadzVar.zzb(i6);
                        if (iZzb19 > 2) {
                            throw zzbh.zza("lookup type greater than 2 not decodable: " + iZzb19, null);
                        }
                        if (iZzb19 != 1) {
                            if (iZzb19 != 2) {
                                zzaecVar = zzaecVar;
                            }
                            i9++;
                            zzaecVar = zzaecVar;
                            i6 = 4;
                        } else {
                            i10 = iZzb19;
                        }
                        zzadzVar.zzc(32);
                        zzadzVar.zzc(32);
                        int iZzb20 = zzadzVar.zzb(i6) + 1;
                        zzadzVar.zzc(1);
                        zzadzVar.zzc((int) ((i10 == 1 ? iZzb16 != 0 ? (long) Math.floor(Math.pow(iZzb17, 1.0d / ((double) iZzb16))) : 0L : ((long) iZzb16) * ((long) iZzb17)) * ((long) iZzb20)));
                        i9++;
                        zzaecVar = zzaecVar;
                        i6 = 4;
                    }
                }
            }
            this.zza = zzajxVar;
            if (zzajxVar == null) {
                return true;
            }
            ArrayList arrayList = new ArrayList();
            zzaec zzaecVar3 = zzajxVar.zza;
            arrayList.add(zzaecVar3.zzg);
            arrayList.add(zzajxVar.zzc);
            zzbd zzbdVarZzb = zzaed.zzb(zzfzo.zzm(zzajxVar.zzb.zza));
            zzab zzabVar = new zzab();
            zzabVar.zzZ(MimeTypes.AUDIO_VORBIS);
            zzabVar.zzy(zzaecVar3.zzd);
            zzabVar.zzU(zzaecVar3.zzc);
            zzabVar.zzz(zzaecVar3.zza);
            zzabVar.zzaa(zzaecVar3.zzb);
            zzabVar.zzM(arrayList);
            zzabVar.zzS(zzbdVarZzb);
            zzajtVar.zza = zzabVar.zzaf();
            return true;
        }
        zzaed.zzd(1, zzedVar, false);
        int iZzj = zzedVar.zzj();
        int iZzm2 = zzedVar.zzm();
        int iZzj2 = zzedVar.zzj();
        int iZzi = zzedVar.zzi();
        int i43 = iZzi <= 0 ? -1 : iZzi;
        int iZzi2 = zzedVar.zzi();
        int i44 = iZzi2 <= 0 ? -1 : iZzi2;
        int iZzi3 = zzedVar.zzi();
        int i45 = iZzi3 <= 0 ? -1 : iZzi3;
        int iZzm3 = zzedVar.zzm();
        this.zzd = new zzaec(iZzj, iZzm2, iZzj2, i43, i44, i45, (int) Math.pow(2.0d, iZzm3 & 15), (int) Math.pow(2.0d, (iZzm3 & PsExtractor.VIDEO_STREAM_MASK) >> 4), 1 == (zzedVar.zzm() & 1), Arrays.copyOf(zzedVar.zzN(), zzedVar.zze()));
        zzajxVar = null;
        this.zza = zzajxVar;
        if (zzajxVar == null) {
            return true;
        }
        ArrayList arrayList2 = new ArrayList();
        zzaec zzaecVar4 = zzajxVar.zza;
        arrayList2.add(zzaecVar4.zzg);
        arrayList2.add(zzajxVar.zzc);
        zzbd zzbdVarZzb2 = zzaed.zzb(zzfzo.zzm(zzajxVar.zzb.zza));
        zzab zzabVar2 = new zzab();
        zzabVar2.zzZ(MimeTypes.AUDIO_VORBIS);
        zzabVar2.zzy(zzaecVar4.zzd);
        zzabVar2.zzU(zzaecVar4.zzc);
        zzabVar2.zzz(zzaecVar4.zza);
        zzabVar2.zzaa(zzaecVar4.zzb);
        zzabVar2.zzM(arrayList2);
        zzabVar2.zzS(zzbdVarZzb2);
        zzajtVar.zza = zzabVar2.zzaf();
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzajw
    protected final void zzi(long j3) {
        super.zzi(j3);
        this.zzc = j3 != 0;
        zzaec zzaecVar = this.zzd;
        this.zzb = zzaecVar != null ? zzaecVar.zze : 0;
    }
}
