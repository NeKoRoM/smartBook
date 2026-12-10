package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.json.C14170v8;
import com.json.mediationsdk.logger.IronSourceError;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public class zzaft implements zzbc {
    public static final Parcelable.Creator<zzaft> CREATOR = new zzafs();
    public final String zza;
    public final String zzb;

    protected zzaft(Parcel parcel) {
        String string = parcel.readString();
        int i3 = zzen.zza;
        this.zza = string;
        this.zzb = parcel.readString();
    }

    public zzaft(String str, String str2) {
        this.zza = zzfwa.zzb(str);
        this.zzb = str2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            zzaft zzaftVar = (zzaft) obj;
            if (this.zza.equals(zzaftVar.zza) && this.zzb.equals(zzaftVar.zzb)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.zza.hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + this.zzb.hashCode();
    }

    public final String toString() {
        return "VC: " + this.zza + C14170v8.i.f104242b + this.zzb;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.zza);
        parcel.writeString(this.zzb);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:20:0x0040  */
    @Override // com.google.android.gms.internal.ads.zzbc
    public final void zza(zzay zzayVar) {
        byte b3;
        switch (this.zza) {
            case "ALBUM":
                b3 = 2;
                break;
            case "TITLE":
                b3 = 0;
                break;
            case "DESCRIPTION":
                b3 = 4;
                break;
            case "ALBUMARTIST":
                b3 = 3;
                break;
            case "ARTIST":
                b3 = 1;
                break;
            default:
                b3 = -1;
                break;
        }
        if (b3 == 0) {
            zzayVar.zzq(this.zzb);
            return;
        }
        if (b3 == 1) {
            zzayVar.zze(this.zzb);
            return;
        }
        if (b3 == 2) {
            zzayVar.zzd(this.zzb);
        } else if (b3 == 3) {
            zzayVar.zzc(this.zzb);
        } else {
            if (b3 != 4) {
                return;
            }
            zzayVar.zzh(this.zzb);
        }
    }
}
