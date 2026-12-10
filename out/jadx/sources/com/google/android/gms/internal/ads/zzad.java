package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.json.mediationsdk.logger.IronSourceError;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class zzad {
    public static final /* synthetic */ int zzK = 0;
    public final int zzA;

    @Nullable
    public final zzm zzB;
    public final int zzC;
    public final int zzD;
    public final int zzE;
    public final int zzF;
    public final int zzG;
    public final int zzH;
    public final int zzI;
    public final int zzJ;
    private int zzL;

    @Nullable
    public final String zza;

    @Nullable
    public final String zzb;
    public final List zzc;

    @Nullable
    public final String zzd;
    public final int zze;
    public final int zzf;
    public final int zzg;
    public final int zzh;
    public final int zzi;
    public final int zzj;

    @Nullable
    public final String zzk;

    @Nullable
    public final zzbd zzl;

    @Nullable
    public final Object zzm;

    @Nullable
    public final String zzn;

    @Nullable
    public final String zzo;
    public final int zzp;
    public final int zzq;
    public final List zzr;

    @Nullable
    public final zzw zzs;
    public final long zzt;
    public final int zzu;
    public final int zzv;
    public final float zzw;
    public final int zzx;
    public final float zzy;

    @Nullable
    public final byte[] zzz;

    static {
        new zzad(new zzab());
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
        Integer.toString(5, 36);
        Integer.toString(6, 36);
        Integer.toString(7, 36);
        Integer.toString(8, 36);
        Integer.toString(9, 36);
        Integer.toString(10, 36);
        Integer.toString(11, 36);
        Integer.toString(12, 36);
        Integer.toString(13, 36);
        Integer.toString(14, 36);
        Integer.toString(15, 36);
        Integer.toString(16, 36);
        Integer.toString(17, 36);
        Integer.toString(18, 36);
        Integer.toString(19, 36);
        Integer.toString(20, 36);
        Integer.toString(21, 36);
        Integer.toString(22, 36);
        Integer.toString(23, 36);
        Integer.toString(24, 36);
        Integer.toString(25, 36);
        Integer.toString(26, 36);
        Integer.toString(27, 36);
        Integer.toString(28, 36);
        Integer.toString(29, 36);
        Integer.toString(30, 36);
        Integer.toString(31, 36);
        Integer.toString(32, 36);
        Integer.toString(33, 36);
    }

    private zzad(zzab zzabVar) {
        boolean z2;
        String str;
        this.zza = zzabVar.zza;
        String strZzE = zzen.zzE(zzabVar.zzd);
        this.zzd = strZzE;
        if (zzabVar.zzc.isEmpty() && zzabVar.zzb != null) {
            this.zzc = zzfzo.zzo(new zzai(strZzE, zzabVar.zzb));
            this.zzb = zzabVar.zzb;
        } else if (zzabVar.zzc.isEmpty() || zzabVar.zzb != null) {
            if (!zzabVar.zzc.isEmpty() || zzabVar.zzb != null) {
                int i3 = 0;
                while (true) {
                    if (i3 >= zzabVar.zzc.size()) {
                        z2 = false;
                        break;
                    } else {
                        if (((zzai) zzabVar.zzc.get(i3)).zzb.equals(zzabVar.zzb)) {
                            z2 = true;
                            break;
                        }
                        i3++;
                    }
                }
            } else {
                z2 = true;
                break;
            }
            zzdb.zzf(z2);
            this.zzc = zzabVar.zzc;
            this.zzb = zzabVar.zzb;
        } else {
            this.zzc = zzabVar.zzc;
            List list = zzabVar.zzc;
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    str = ((zzai) list.get(0)).zzb;
                    break;
                }
                zzai zzaiVar = (zzai) it.next();
                if (TextUtils.equals(zzaiVar.zza, strZzE)) {
                    str = zzaiVar.zzb;
                    break;
                }
            }
            this.zzb = str;
        }
        this.zze = zzabVar.zze;
        zzdb.zzg(true, "Auxiliary track type must only be set to a value other than AUXILIARY_TRACK_TYPE_UNDEFINED only when ROLE_FLAG_AUXILIARY is set");
        this.zzf = zzabVar.zzf;
        this.zzg = 0;
        int i4 = zzabVar.zzh;
        this.zzh = i4;
        int i5 = zzabVar.zzi;
        this.zzi = i5;
        this.zzj = i5 != -1 ? i5 : i4;
        this.zzk = zzabVar.zzj;
        this.zzl = zzabVar.zzk;
        this.zzm = null;
        this.zzn = zzabVar.zzl;
        this.zzo = zzabVar.zzm;
        this.zzp = zzabVar.zzn;
        this.zzq = zzabVar.zzo;
        this.zzr = zzabVar.zzp == null ? Collections.emptyList() : zzabVar.zzp;
        zzw zzwVar = zzabVar.zzq;
        this.zzs = zzwVar;
        this.zzt = zzabVar.zzr;
        this.zzu = zzabVar.zzs;
        this.zzv = zzabVar.zzt;
        this.zzw = zzabVar.zzu;
        this.zzx = zzabVar.zzv == -1 ? 0 : zzabVar.zzv;
        this.zzy = zzabVar.zzw == -1.0f ? 1.0f : zzabVar.zzw;
        this.zzz = zzabVar.zzx;
        this.zzA = zzabVar.zzy;
        this.zzB = zzabVar.zzz;
        this.zzC = zzabVar.zzA;
        this.zzD = zzabVar.zzB;
        this.zzE = zzabVar.zzC;
        this.zzF = zzabVar.zzD == -1 ? 0 : zzabVar.zzD;
        this.zzG = zzabVar.zzE != -1 ? zzabVar.zzE : 0;
        this.zzH = zzabVar.zzF;
        this.zzI = zzabVar.zzG;
        if (zzabVar.zzH != 0 || zzwVar == null) {
            this.zzJ = zzabVar.zzH;
        } else {
            this.zzJ = 1;
        }
    }

    public final boolean equals(@Nullable Object obj) {
        int i3;
        if (this == obj) {
            return true;
        }
        if (obj != null && zzad.class == obj.getClass()) {
            zzad zzadVar = (zzad) obj;
            int i4 = this.zzL;
            if ((i4 == 0 || (i3 = zzadVar.zzL) == 0 || i4 == i3) && this.zze == zzadVar.zze && this.zzf == zzadVar.zzf && this.zzh == zzadVar.zzh && this.zzi == zzadVar.zzi && this.zzp == zzadVar.zzp && this.zzt == zzadVar.zzt && this.zzu == zzadVar.zzu && this.zzv == zzadVar.zzv && this.zzx == zzadVar.zzx && this.zzA == zzadVar.zzA && this.zzC == zzadVar.zzC && this.zzD == zzadVar.zzD && this.zzE == zzadVar.zzE && this.zzF == zzadVar.zzF && this.zzG == zzadVar.zzG && this.zzH == zzadVar.zzH && this.zzJ == zzadVar.zzJ && Float.compare(this.zzw, zzadVar.zzw) == 0 && Float.compare(this.zzy, zzadVar.zzy) == 0 && Objects.equals(this.zza, zzadVar.zza) && Objects.equals(this.zzb, zzadVar.zzb) && this.zzc.equals(zzadVar.zzc) && Objects.equals(this.zzk, zzadVar.zzk) && Objects.equals(this.zzn, zzadVar.zzn) && Objects.equals(this.zzo, zzadVar.zzo) && Objects.equals(this.zzd, zzadVar.zzd) && Arrays.equals(this.zzz, zzadVar.zzz) && Objects.equals(this.zzl, zzadVar.zzl) && Objects.equals(this.zzB, zzadVar.zzB) && Objects.equals(this.zzs, zzadVar.zzs) && zzd(zzadVar)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i3 = this.zzL;
        if (i3 != 0) {
            return i3;
        }
        String str = this.zza;
        int iHashCode = str == null ? 0 : str.hashCode();
        String str2 = this.zzb;
        int iHashCode2 = ((((iHashCode + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + (str2 == null ? 0 : str2.hashCode())) * 31) + this.zzc.hashCode();
        String str3 = this.zzd;
        int iHashCode3 = ((((((((((iHashCode2 * 31) + (str3 == null ? 0 : str3.hashCode())) * 31) + this.zze) * 31) + this.zzf) * 961) + this.zzh) * 31) + this.zzi) * 31;
        String str4 = this.zzk;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        zzbd zzbdVar = this.zzl;
        int iHashCode5 = (iHashCode4 + (zzbdVar == null ? 0 : zzbdVar.hashCode())) * 961;
        String str5 = this.zzn;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.zzo;
        int iHashCode7 = ((((((((((((((((((((((((((((((((((iHashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.zzp) * 31) + ((int) this.zzt)) * 31) + this.zzu) * 31) + this.zzv) * 31) + Float.floatToIntBits(this.zzw)) * 31) + this.zzx) * 31) + Float.floatToIntBits(this.zzy)) * 31) + this.zzA) * 31) + this.zzC) * 31) + this.zzD) * 31) + this.zzE) * 31) + this.zzF) * 31) + this.zzG) * 31) + this.zzH) * 31) - 1) * 31) - 1) * 31) + this.zzJ;
        this.zzL = iHashCode7;
        return iHashCode7;
    }

    public final String toString() {
        return "Format(" + this.zza + ", " + this.zzb + ", " + this.zzn + ", " + this.zzo + ", " + this.zzk + ", " + this.zzj + ", " + this.zzd + ", [" + this.zzu + ", " + this.zzv + ", " + this.zzw + ", " + String.valueOf(this.zzB) + "], [" + this.zzC + ", " + this.zzD + "])";
    }

    public final int zza() {
        int i3;
        int i4 = this.zzu;
        if (i4 == -1 || (i3 = this.zzv) == -1) {
            return -1;
        }
        return i4 * i3;
    }

    public final zzab zzb() {
        return new zzab(this, null);
    }

    public final zzad zzc(int i3) {
        zzab zzabVar = new zzab(this, null);
        zzabVar.zzD(i3);
        return new zzad(zzabVar);
    }

    public final boolean zzd(zzad zzadVar) {
        if (this.zzr.size() != zzadVar.zzr.size()) {
            return false;
        }
        for (int i3 = 0; i3 < this.zzr.size(); i3++) {
            if (!Arrays.equals((byte[]) this.zzr.get(i3), (byte[]) zzadVar.zzr.get(i3))) {
                return false;
            }
        }
        return true;
    }
}
