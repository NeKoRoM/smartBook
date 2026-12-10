package com.google.android.gms.internal.ads;

import android.util.SparseArray;
import android.util.SparseIntArray;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import okio.Segment;

/* JADX INFO: loaded from: classes6.dex */
final class zzanv implements zzann {
    final /* synthetic */ zzanw zza;
    private final zzec zzb = new zzec(new byte[5], 5);
    private final SparseArray zzc = new SparseArray();
    private final SparseIntArray zzd = new SparseIntArray();
    private final int zze;

    public zzanv(zzanw zzanwVar, int i3) {
        this.zza = zzanwVar;
        this.zze = i3;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:22:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:25:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:29:0x00fb  */
    @Override // com.google.android.gms.internal.ads.zzann
    public final void zza(zzed zzedVar) {
        zzek zzekVar;
        zzek zzekVar2;
        if (zzedVar.zzm() != 2) {
            return;
        }
        zzek zzekVar3 = (zzek) this.zza.zzb.get(0);
        if ((zzedVar.zzm() & 128) != 0) {
            zzedVar.zzM(1);
            int iZzq = zzedVar.zzq();
            int i3 = 3;
            zzedVar.zzM(3);
            zzedVar.zzG(this.zzb, 2);
            this.zzb.zzn(3);
            int i4 = 13;
            this.zza.zzr = this.zzb.zzd(13);
            zzedVar.zzG(this.zzb, 2);
            int i5 = 4;
            this.zzb.zzn(4);
            int i6 = 12;
            zzedVar.zzM(this.zzb.zzd(12));
            this.zzc.clear();
            this.zzd.clear();
            int iZzb = zzedVar.zzb();
            while (iZzb > 0) {
                int i7 = 5;
                zzedVar.zzG(this.zzb, 5);
                zzec zzecVar = this.zzb;
                int iZzd = zzecVar.zzd(8);
                zzecVar.zzn(i3);
                int iZzd2 = this.zzb.zzd(i4);
                this.zzb.zzn(i5);
                int iZzd3 = this.zzb.zzd(i6);
                int iZzd4 = zzedVar.zzd();
                int i8 = iZzd4 + iZzd3;
                String str = null;
                ArrayList arrayList = null;
                int i9 = -1;
                int iZzm = 0;
                while (zzedVar.zzd() < i8) {
                    int iZzm2 = zzedVar.zzm();
                    int iZzd5 = zzedVar.zzd() + zzedVar.zzm();
                    if (iZzd5 > i8) {
                        break;
                    }
                    if (iZzm2 == i7) {
                        long jZzu = zzedVar.zzu();
                        if (jZzu == 1094921523) {
                            zzekVar2 = zzekVar3;
                            i9 = TsExtractor.TS_STREAM_TYPE_AC3;
                        } else if (jZzu == 1161904947) {
                            zzekVar2 = zzekVar3;
                            i9 = TsExtractor.TS_STREAM_TYPE_E_AC3;
                        } else if (jZzu == 1094921524) {
                            zzekVar2 = zzekVar3;
                            i9 = 172;
                        } else if (jZzu == 1212503619) {
                            zzekVar2 = zzekVar3;
                            i9 = 36;
                        } else {
                            zzekVar2 = zzekVar3;
                        }
                    } else if (iZzm2 == 106) {
                        zzekVar2 = zzekVar3;
                        i9 = TsExtractor.TS_STREAM_TYPE_AC3;
                    } else if (iZzm2 == 122) {
                        zzekVar2 = zzekVar3;
                        i9 = TsExtractor.TS_STREAM_TYPE_E_AC3;
                    } else if (iZzm2 == 127) {
                        int iZzm3 = zzedVar.zzm();
                        if (iZzm3 == 21) {
                            zzekVar2 = zzekVar3;
                            i9 = 172;
                        } else if (iZzm3 == 14) {
                            zzekVar2 = zzekVar3;
                            i9 = 136;
                        } else if (iZzm3 == 33) {
                            zzekVar2 = zzekVar3;
                            i9 = 139;
                        } else {
                            zzekVar2 = zzekVar3;
                        }
                    } else if (iZzm2 == 123) {
                        zzekVar2 = zzekVar3;
                        i9 = TsExtractor.TS_STREAM_TYPE_DTS;
                    } else if (iZzm2 == 10) {
                        String strTrim = zzedVar.zzB(i3, StandardCharsets.UTF_8).trim();
                        iZzm = zzedVar.zzm();
                        zzekVar2 = zzekVar3;
                        str = strTrim;
                    } else if (iZzm2 == 89) {
                        ArrayList arrayList2 = new ArrayList();
                        while (zzedVar.zzd() < iZzd5) {
                            String strTrim2 = zzedVar.zzB(i3, StandardCharsets.UTF_8).trim();
                            int iZzm4 = zzedVar.zzm();
                            zzek zzekVar4 = zzekVar3;
                            byte[] bArr = new byte[i5];
                            zzedVar.zzH(bArr, 0, i5);
                            arrayList2.add(new zzanx(strTrim2, iZzm4, bArr));
                            zzekVar3 = zzekVar4;
                            i3 = 3;
                            i5 = 4;
                        }
                        zzekVar2 = zzekVar3;
                        arrayList = arrayList2;
                        i9 = 89;
                    } else {
                        zzekVar2 = zzekVar3;
                        if (iZzm2 == 111) {
                            i9 = 257;
                        }
                    }
                    zzedVar.zzM(iZzd5 - zzedVar.zzd());
                    zzekVar3 = zzekVar2;
                    i3 = 3;
                    i5 = 4;
                    i7 = 5;
                }
                zzek zzekVar5 = zzekVar3;
                zzedVar.zzL(i8);
                zzany zzanyVar = new zzany(i9, str, iZzm, arrayList, Arrays.copyOfRange(zzedVar.zzN(), iZzd4, i8));
                if (iZzd == 6 || iZzd == 5) {
                    iZzd = zzanyVar.zza;
                }
                iZzb -= iZzd3 + 5;
                if (!this.zza.zzh.get(iZzd2)) {
                    zzaob zzaobVarZzb = this.zza.zze.zzb(iZzd, zzanyVar);
                    this.zzd.put(iZzd2, iZzd2);
                    this.zzc.put(iZzd2, zzaobVarZzb);
                }
                zzekVar3 = zzekVar5;
                i3 = 3;
                i5 = 4;
                i6 = 12;
                i4 = 13;
            }
            zzek zzekVar6 = zzekVar3;
            int size = this.zzd.size();
            int i10 = 0;
            while (i10 < size) {
                SparseIntArray sparseIntArray = this.zzd;
                zzanw zzanwVar = this.zza;
                int iKeyAt = sparseIntArray.keyAt(i10);
                int iValueAt = sparseIntArray.valueAt(i10);
                zzanwVar.zzh.put(iKeyAt, true);
                this.zza.zzi.put(iValueAt, true);
                zzaob zzaobVar = (zzaob) this.zzc.valueAt(i10);
                if (zzaobVar != null) {
                    zzacu zzacuVar = this.zza.zzl;
                    zzaoa zzaoaVar = new zzaoa(iZzq, iKeyAt, Segment.SIZE);
                    zzekVar = zzekVar6;
                    zzaobVar.zzb(zzekVar, zzacuVar, zzaoaVar);
                    this.zza.zzg.put(iValueAt, zzaobVar);
                } else {
                    zzekVar = zzekVar6;
                }
                i10++;
                zzekVar6 = zzekVar;
            }
            this.zza.zzg.remove(this.zze);
            this.zza.zzm = 0;
            zzanw zzanwVar2 = this.zza;
            if (zzanwVar2.zzm == 0) {
                zzanwVar2.zzl.zzD();
                this.zza.zzn = true;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzann
    public final void zzb(zzek zzekVar, zzacu zzacuVar, zzaoa zzaoaVar) {
    }
}
