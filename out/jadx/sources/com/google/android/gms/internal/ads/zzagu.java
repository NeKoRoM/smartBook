package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.applovin.exoplayer2.common.base.Ascii;
import com.json.mediationsdk.logger.IronSourceError;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes8.dex */
public final class zzagu extends zzagl {
    public static final Parcelable.Creator<zzagu> CREATOR = new zzagt();

    @Nullable
    public final String zza;
    public final zzfzo zzb;

    /* JADX WARN: Multi-variable type inference failed */
    public zzagu(String str, @Nullable String str2, List list) {
        super(str);
        zzdb.zzd(!list.isEmpty());
        this.zza = str2;
        zzfzo zzfzoVarZzl = zzfzo.zzl(list);
        this.zzb = zzfzoVarZzl;
    }

    private static List zzb(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            if (str.length() >= 10) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(8, 10))));
            } else if (str.length() >= 7) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
            } else if (str.length() >= 4) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
            }
            return arrayList;
        } catch (NumberFormatException unused) {
            return new ArrayList();
        }
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzagu.class == obj.getClass()) {
            zzagu zzaguVar = (zzagu) obj;
            if (Objects.equals(this.zzf, zzaguVar.zzf) && Objects.equals(this.zza, zzaguVar.zza) && this.zzb.equals(zzaguVar.zzb)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.zzf.hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE;
        String str = this.zza;
        return (((iHashCode * 31) + (str != null ? str.hashCode() : 0)) * 31) + this.zzb.hashCode();
    }

    @Override // com.google.android.gms.internal.ads.zzagl
    public final String toString() {
        return this.zzf + ": description=" + this.zza + ": values=" + String.valueOf(this.zzb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.zzf);
        parcel.writeString(this.zza);
        parcel.writeStringArray((String[]) this.zzb.toArray(new String[0]));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:74:0x0115  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzagl, com.google.android.gms.internal.ads.zzbc
    public final void zza(zzay zzayVar) {
        byte b3;
        String str = this.zzf;
        switch (str.hashCode()) {
            case 82815:
                if (!str.equals("TAL")) {
                    b3 = -1;
                } else {
                    b3 = 6;
                }
                break;
            case 82878:
                if (!str.equals("TCM")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.DLE;
                }
                break;
            case 82897:
                if (!str.equals("TDA")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52482FF;
                }
                break;
            case 83253:
                if (!str.equals("TP1")) {
                    b3 = -1;
                } else {
                    b3 = 2;
                }
                break;
            case 83254:
                if (!str.equals("TP2")) {
                    b3 = -1;
                } else {
                    b3 = 4;
                }
                break;
            case 83255:
                if (!str.equals("TP3")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.DC2;
                }
                break;
            case 83341:
                if (!str.equals("TRK")) {
                    b3 = -1;
                } else {
                    b3 = 8;
                }
                break;
            case 83378:
                if (!str.equals("TT2")) {
                    b3 = -1;
                } else {
                    b3 = 0;
                }
                break;
            case 83536:
                if (!str.equals("TXT")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.DC4;
                }
                break;
            case 83552:
                if (!str.equals("TYE")) {
                    b3 = -1;
                } else {
                    b3 = 10;
                }
                break;
            case 2567331:
                if (!str.equals("TALB")) {
                    b3 = -1;
                } else {
                    b3 = 7;
                }
                break;
            case 2569357:
                if (!str.equals("TCOM")) {
                    b3 = -1;
                } else {
                    b3 = 17;
                }
                break;
            case 2569358:
                if (!str.equals("TCON")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.SYN;
                }
                break;
            case 2569891:
                if (!str.equals("TDAT")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52480CR;
                }
                break;
            case 2570401:
                if (!str.equals("TDRC")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52490SO;
                }
                break;
            case 2570410:
                if (!str.equals("TDRL")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52489SI;
                }
                break;
            case 2571565:
                if (!str.equals("TEXT")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.NAK;
                }
                break;
            case 2575251:
                if (!str.equals("TIT2")) {
                    b3 = -1;
                } else {
                    b3 = 1;
                }
                break;
            case 2581512:
                if (!str.equals("TPE1")) {
                    b3 = -1;
                } else {
                    b3 = 3;
                }
                break;
            case 2581513:
                if (!str.equals("TPE2")) {
                    b3 = -1;
                } else {
                    b3 = 5;
                }
                break;
            case 2581514:
                if (!str.equals("TPE3")) {
                    b3 = -1;
                } else {
                    b3 = 19;
                }
                break;
            case 2583398:
                if (!str.equals("TRCK")) {
                    b3 = -1;
                } else {
                    b3 = 9;
                }
                break;
            case 2590194:
                if (!str.equals("TYER")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52493VT;
                }
                break;
            default:
                b3 = -1;
                break;
        }
        switch (b3) {
            case 0:
            case 1:
                zzayVar.zzq((CharSequence) this.zzb.get(0));
                break;
            case 2:
            case 3:
                zzayVar.zze((CharSequence) this.zzb.get(0));
                break;
            case 4:
            case 5:
                zzayVar.zzc((CharSequence) this.zzb.get(0));
                break;
            case 6:
            case 7:
                zzayVar.zzd((CharSequence) this.zzb.get(0));
                break;
            case 8:
            case 9:
                String str2 = (String) this.zzb.get(0);
                int i3 = zzen.zza;
                String[] strArrSplit = str2.split(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH, -1);
                try {
                    int i4 = Integer.parseInt(strArrSplit[0]);
                    Integer numValueOf = strArrSplit.length > 1 ? Integer.valueOf(Integer.parseInt(strArrSplit[1])) : null;
                    zzayVar.zzs(Integer.valueOf(i4));
                    zzayVar.zzr(numValueOf);
                } catch (NumberFormatException unused) {
                    return;
                }
                break;
            case 10:
            case 11:
                try {
                    zzayVar.zzl(Integer.valueOf(Integer.parseInt((String) this.zzb.get(0))));
                } catch (NumberFormatException unused2) {
                    return;
                }
                break;
            case 12:
            case 13:
                try {
                    String str3 = (String) this.zzb.get(0);
                    int i5 = Integer.parseInt(str3.substring(2, 4));
                    int i6 = Integer.parseInt(str3.substring(0, 2));
                    zzayVar.zzk(Integer.valueOf(i5));
                    zzayVar.zzj(Integer.valueOf(i6));
                } catch (NumberFormatException | StringIndexOutOfBoundsException unused3) {
                    return;
                }
                break;
            case 14:
                List listZzb = zzb((String) this.zzb.get(0));
                int size = listZzb.size();
                if (size != 1) {
                    if (size != 2) {
                        if (size == 3) {
                            zzayVar.zzj((Integer) listZzb.get(2));
                        }
                    }
                    zzayVar.zzk((Integer) listZzb.get(1));
                }
                zzayVar.zzl((Integer) listZzb.get(0));
                break;
            case 15:
                List listZzb2 = zzb((String) this.zzb.get(0));
                int size2 = listZzb2.size();
                if (size2 != 1) {
                    if (size2 != 2) {
                        if (size2 == 3) {
                            zzayVar.zzm((Integer) listZzb2.get(2));
                        }
                    }
                    zzayVar.zzn((Integer) listZzb2.get(1));
                }
                zzayVar.zzo((Integer) listZzb2.get(0));
                break;
            case 16:
            case 17:
                zzayVar.zzf((CharSequence) this.zzb.get(0));
                break;
            case 18:
            case 19:
                zzayVar.zzg((CharSequence) this.zzb.get(0));
                break;
            case 20:
            case 21:
                zzayVar.zzt((CharSequence) this.zzb.get(0));
                break;
            case 22:
                Integer numZzf = zzgcr.zzf((String) this.zzb.get(0), 10);
                if (numZzf != null) {
                    String strZza = zzagm.zza(numZzf.intValue());
                    if (strZza != null) {
                        zzayVar.zzi(strZza);
                    }
                } else {
                    zzayVar.zzi((CharSequence) this.zzb.get(0));
                }
                break;
        }
    }
}
