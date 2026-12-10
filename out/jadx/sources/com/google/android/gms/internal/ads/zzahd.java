package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: loaded from: classes11.dex */
public final class zzahd implements zzbc {
    public static final Parcelable.Creator<zzahd> CREATOR = new zzaha();
    public final List zza;

    public zzahd(List list) {
        this.zza = list;
        boolean z2 = false;
        if (!list.isEmpty()) {
            long j3 = ((zzahc) list.get(0)).zzb;
            for (int i3 = 1; i3 < list.size(); i3++) {
                if (((zzahc) list.get(i3)).zza < j3) {
                    z2 = true;
                    break;
                }
                j3 = ((zzahc) list.get(i3)).zzb;
            }
        }
        zzdb.zzd(!z2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zzahd.class != obj.getClass()) {
            return false;
        }
        return this.zza.equals(((zzahd) obj).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        return "SlowMotion: segments=".concat(this.zza.toString());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeList(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzbc
    public final /* synthetic */ void zza(zzay zzayVar) {
    }
}
