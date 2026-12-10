package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.applovin.exoplayer2.common.base.Ascii;
import com.json.mediationsdk.logger.IronSourceError;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class zzer implements zzbc {
    public static final Parcelable.Creator<zzer> CREATOR = new zzep();
    public final String zza;
    public final byte[] zzb;
    public final int zzc;
    public final int zzd;

    /* synthetic */ zzer(Parcel parcel, zzeq zzeqVar) {
        String string = parcel.readString();
        int i3 = zzen.zza;
        this.zza = string;
        byte[] bArrCreateByteArray = parcel.createByteArray();
        this.zzb = bArrCreateByteArray;
        this.zzc = parcel.readInt();
        int i4 = parcel.readInt();
        this.zzd = i4;
        zzb(string, bArrCreateByteArray, i4);
    }

    public zzer(String str, byte[] bArr, int i3, int i4) {
        zzb(str, bArr, i4);
        this.zza = str;
        this.zzb = bArr;
        this.zzc = i3;
        this.zzd = i4;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:20:0x003f  */
    private static void zzb(String str, byte[] bArr, int i3) {
        byte b3;
        byte b4;
        boolean z2 = true;
        switch (str) {
            case "com.android.capture.fps":
                b3 = 0;
                break;
            case "editable.tracks.samples.location":
                b3 = 4;
                break;
            case "editable.tracks.length":
                b3 = 2;
                break;
            case "editable.tracks.offset":
                b3 = 1;
                break;
            case "editable.tracks.map":
                b3 = 3;
                break;
            default:
                b3 = -1;
                break;
        }
        if (b3 == 0) {
            zzdb.zzd(i3 == 23 && bArr.length == 4);
            return;
        }
        if (b3 == 1 || b3 == 2) {
            zzdb.zzd(i3 == 78 && bArr.length == 8);
            return;
        }
        if (b3 == 3) {
            zzdb.zzd(i3 == 0);
            return;
        }
        if (b3 != 4) {
            return;
        }
        if (i3 != 75 || bArr.length != 1 || ((b4 = bArr[0]) != 0 && b4 != 1)) {
            z2 = false;
        }
        zzdb.zzd(z2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzer.class == obj.getClass()) {
            zzer zzerVar = (zzer) obj;
            if (this.zza.equals(zzerVar.zza) && Arrays.equals(this.zzb, zzerVar.zzb) && this.zzc == zzerVar.zzc && this.zzd == zzerVar.zzd) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((this.zza.hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + Arrays.hashCode(this.zzb)) * 31) + this.zzc) * 31) + this.zzd;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x009e  */
    /* JADX WARN: Code duplicated, block: B:28:0x00aa A[LOOP:0: B:26:0x00a7->B:28:0x00aa, LOOP_END] */
    public final String toString() {
        String string;
        byte[] bArr;
        StringBuilder sb;
        int i3 = this.zzd;
        int i4 = 0;
        if (i3 != 0) {
            if (i3 == 1) {
                string = zzen.zzB(this.zzb);
            } else if (i3 == 23) {
                string = String.valueOf(Float.intBitsToFloat(zzgcr.zzd(this.zzb)));
            } else if (i3 == 67) {
                string = String.valueOf(zzgcr.zzd(this.zzb));
            } else if (i3 == 75) {
                string = String.valueOf(this.zzb[0] & 255);
            } else if (i3 != 78) {
                bArr = this.zzb;
                int length = bArr.length;
                sb = new StringBuilder(length + length);
                while (i4 < bArr.length) {
                    sb.append(Character.forDigit((bArr[i4] >> 4) & 15, 16));
                    sb.append(Character.forDigit(bArr[i4] & Ascii.f52489SI, 16));
                    i4++;
                }
                string = sb.toString();
            } else {
                string = String.valueOf(new zzed(this.zzb).zzw());
            }
        } else if (this.zza.equals("editable.tracks.map")) {
            zzdb.zzg(this.zza.equals("editable.tracks.map"), "Metadata is not an editable tracks map");
            byte b3 = this.zzb[1];
            ArrayList arrayList = new ArrayList();
            while (i4 < b3) {
                arrayList.add(Integer.valueOf(this.zzb[i4 + 2]));
                i4++;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("track types = ");
            zzfwi.zzb(sb2, arrayList, StringUtils.COMMA);
            string = sb2.toString();
        } else {
            bArr = this.zzb;
            int length2 = bArr.length;
            sb = new StringBuilder(length2 + length2);
            while (i4 < bArr.length) {
                sb.append(Character.forDigit((bArr[i4] >> 4) & 15, 16));
                sb.append(Character.forDigit(bArr[i4] & Ascii.f52489SI, 16));
                i4++;
            }
            string = sb.toString();
        }
        return "mdta: key=" + this.zza + ", value=" + string;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.zza);
        parcel.writeByteArray(this.zzb);
        parcel.writeInt(this.zzc);
        parcel.writeInt(this.zzd);
    }

    @Override // com.google.android.gms.internal.ads.zzbc
    public final /* synthetic */ void zza(zzay zzayVar) {
    }
}
