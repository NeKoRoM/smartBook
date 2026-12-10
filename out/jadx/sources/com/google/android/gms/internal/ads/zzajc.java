package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzajc {
    private static final zzfxd zza = zzfxd.zzb(zzfwf.zzc(':'));
    private static final zzfxd zzb = zzfxd.zzb(zzfwf.zzc('*'));
    private final List zzc = new ArrayList();
    private int zzd = 0;
    private int zze;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:29:0x009d  */
    public final int zza(zzacs zzacsVar, zzadn zzadnVar, List list) throws IOException {
        byte b3;
        char c3;
        int i3 = this.zzd;
        if (i3 == 0) {
            long jZzd = zzacsVar.zzd();
            zzadnVar.zza = (jZzd == -1 || jZzd < 8) ? 0L : jZzd - 8;
            this.zzd = 1;
            return 1;
        }
        int i4 = 2;
        if (i3 != 1) {
            short s2 = 2817;
            short s3 = 2816;
            short s4 = 2192;
            if (i3 != 2) {
                long jZzf = zzacsVar.zzf();
                int iZzd = (int) ((zzacsVar.zzd() - zzacsVar.zzf()) - ((long) this.zze));
                zzed zzedVar = new zzed(iZzd);
                zzacsVar.zzi(zzedVar.zzN(), 0, iZzd);
                for (int i5 = 0; i5 < this.zzc.size(); i5++) {
                    zzajb zzajbVar = (zzajb) this.zzc.get(i5);
                    zzedVar.zzL((int) (zzajbVar.zza - jZzf));
                    zzedVar.zzM(4);
                    int iZzi = zzedVar.zzi();
                    Charset charset = StandardCharsets.UTF_8;
                    switch (zzedVar.zzB(iZzi, charset)) {
                        case "SlowMotion_Data":
                            b3 = 0;
                            break;
                        case "Super_SlowMotion_Edit_Data":
                            b3 = 3;
                            break;
                        case "Super_SlowMotion_Data":
                            b3 = 1;
                            break;
                        case "Super_SlowMotion_Deflickering_On":
                            b3 = 4;
                            break;
                        case "Super_SlowMotion_BGM":
                            b3 = 2;
                            break;
                        default:
                            b3 = -1;
                            break;
                    }
                    if (b3 == 0) {
                        c3 = 2192;
                    } else if (b3 == 1) {
                        c3 = 2816;
                    } else if (b3 == 2) {
                        c3 = 2817;
                    } else if (b3 == 3) {
                        c3 = 2819;
                    } else {
                        if (b3 != 4) {
                            throw zzbh.zza("Invalid SEF name", null);
                        }
                        c3 = 2820;
                    }
                    int i6 = zzajbVar.zzb - (iZzi + 8);
                    if (c3 == 2192) {
                        ArrayList arrayList = new ArrayList();
                        List listZze = zzb.zze(zzedVar.zzB(i6, charset));
                        for (int i7 = 0; i7 < listZze.size(); i7++) {
                            List listZze2 = zza.zze((CharSequence) listZze.get(i7));
                            if (listZze2.size() != 3) {
                                throw zzbh.zza(null, null);
                            }
                            try {
                                arrayList.add(new zzahc(Long.parseLong((String) listZze2.get(0)), Long.parseLong((String) listZze2.get(1)), 1 << (Integer.parseInt((String) listZze2.get(2)) - 1)));
                            } catch (NumberFormatException e3) {
                                throw zzbh.zza(null, e3);
                            }
                        }
                        list.add(new zzahd(arrayList));
                    } else if (c3 != 2816 && c3 != 2817 && c3 != 2819 && c3 != 2820) {
                        throw new IllegalStateException();
                    }
                }
                zzadnVar.zza = 0L;
            } else {
                long jZzd2 = zzacsVar.zzd();
                int i8 = this.zze - 20;
                zzed zzedVar2 = new zzed(i8);
                zzacsVar.zzi(zzedVar2.zzN(), 0, i8);
                int i9 = 0;
                while (i9 < i8 / 12) {
                    zzedVar2.zzM(i4);
                    short sZzD = zzedVar2.zzD();
                    if (sZzD == s4 || sZzD == s3 || sZzD == s2 || sZzD == 2819 || sZzD == 2820) {
                        this.zzc.add(new zzajb(sZzD, (jZzd2 - ((long) this.zze)) - ((long) zzedVar2.zzi()), zzedVar2.zzi()));
                    } else {
                        zzedVar2.zzM(8);
                    }
                    i9++;
                    i8 = i8;
                    i4 = 2;
                    s2 = 2817;
                    s3 = 2816;
                    s4 = 2192;
                }
                if (this.zzc.isEmpty()) {
                    zzadnVar.zza = 0L;
                } else {
                    this.zzd = 3;
                    zzadnVar.zza = ((zzajb) this.zzc.get(0)).zza;
                }
            }
        } else {
            zzed zzedVar3 = new zzed(8);
            zzacsVar.zzi(zzedVar3.zzN(), 0, 8);
            this.zze = zzedVar3.zzi() + 8;
            if (zzedVar3.zzg() != 1397048916) {
                zzadnVar.zza = 0L;
            } else {
                zzadnVar.zza = zzacsVar.zzf() - ((long) (this.zze - 12));
                this.zzd = 2;
            }
        }
        return 1;
    }

    public final void zzb() {
        this.zzc.clear();
        this.zzd = 0;
    }
}
