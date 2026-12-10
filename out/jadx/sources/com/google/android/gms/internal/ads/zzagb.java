package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.json.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.ChapterFrame;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class zzagb extends zzagl {
    public static final Parcelable.Creator<zzagb> CREATOR = new zzaga();
    public final String zza;
    public final int zzb;
    public final int zzc;
    public final long zzd;
    public final long zze;
    private final zzagl[] zzg;

    zzagb(Parcel parcel) {
        super(ChapterFrame.f124979ID);
        String string = parcel.readString();
        int i3 = zzen.zza;
        this.zza = string;
        this.zzb = parcel.readInt();
        this.zzc = parcel.readInt();
        this.zzd = parcel.readLong();
        this.zze = parcel.readLong();
        int i4 = parcel.readInt();
        this.zzg = new zzagl[i4];
        for (int i5 = 0; i5 < i4; i5++) {
            this.zzg[i5] = (zzagl) parcel.readParcelable(zzagl.class.getClassLoader());
        }
    }

    public zzagb(String str, int i3, int i4, long j3, long j4, zzagl[] zzaglVarArr) {
        super(ChapterFrame.f124979ID);
        this.zza = str;
        this.zzb = i3;
        this.zzc = i4;
        this.zzd = j3;
        this.zze = j4;
        this.zzg = zzaglVarArr;
    }

    @Override // com.google.android.gms.internal.ads.zzagl, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzagb.class == obj.getClass()) {
            zzagb zzagbVar = (zzagb) obj;
            if (this.zzb == zzagbVar.zzb && this.zzc == zzagbVar.zzc && this.zzd == zzagbVar.zzd && this.zze == zzagbVar.zze && Objects.equals(this.zza, zzagbVar.zza) && Arrays.equals(this.zzg, zzagbVar.zzg)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.zza;
        return ((((((((this.zzb + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + this.zzc) * 31) + ((int) this.zzd)) * 31) + ((int) this.zze)) * 31) + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.zza);
        parcel.writeInt(this.zzb);
        parcel.writeInt(this.zzc);
        parcel.writeLong(this.zzd);
        parcel.writeLong(this.zze);
        parcel.writeInt(this.zzg.length);
        for (zzagl zzaglVar : this.zzg) {
            parcel.writeParcelable(zzaglVar, 0);
        }
    }
}
