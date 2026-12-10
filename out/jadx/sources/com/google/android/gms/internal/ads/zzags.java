package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.json.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.PrivFrame;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes14.dex */
public final class zzags extends zzagl {
    public static final Parcelable.Creator<zzags> CREATOR = new zzagr();
    public final String zza;
    public final byte[] zzb;

    zzags(Parcel parcel) {
        super(PrivFrame.f124985ID);
        String string = parcel.readString();
        int i3 = zzen.zza;
        this.zza = string;
        this.zzb = parcel.createByteArray();
    }

    public zzags(String str, byte[] bArr) {
        super(PrivFrame.f124985ID);
        this.zza = str;
        this.zzb = bArr;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzags.class == obj.getClass()) {
            zzags zzagsVar = (zzags) obj;
            if (Objects.equals(this.zza, zzagsVar.zza) && Arrays.equals(this.zzb, zzagsVar.zzb)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.zza;
        return (((str != null ? str.hashCode() : 0) + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + Arrays.hashCode(this.zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzagl
    public final String toString() {
        return this.zzf + ": owner=" + this.zza;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.zza);
        parcel.writeByteArray(this.zzb);
    }
}
