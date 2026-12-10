package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@SafeParcelable.Class(creator = "SafeBrowsingConfigParcelCreator")
@SafeParcelable.Reserved({1})
public final class zzbye extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbye> CREATOR = new zzbyf();

    @SafeParcelable.Field(m74627id = 2)
    public final String zza;

    @SafeParcelable.Field(m74627id = 3)
    public final String zzb;

    @SafeParcelable.Field(m74627id = 4)
    public final boolean zzc;

    @SafeParcelable.Field(m74627id = 5)
    public final boolean zzd;

    @SafeParcelable.Field(m74627id = 6)
    public final List zze;

    @SafeParcelable.Field(m74627id = 7)
    public final boolean zzf;

    @SafeParcelable.Field(m74627id = 8)
    public final boolean zzg;

    @SafeParcelable.Field(m74627id = 9)
    public final List zzh;

    @SafeParcelable.Constructor
    public zzbye(@SafeParcelable.Param(m74628id = 2) String str, @SafeParcelable.Param(m74628id = 3) String str2, @SafeParcelable.Param(m74628id = 4) boolean z2, @SafeParcelable.Param(m74628id = 5) boolean z3, @SafeParcelable.Param(m74628id = 6) List list, @SafeParcelable.Param(m74628id = 7) boolean z4, @SafeParcelable.Param(m74628id = 8) boolean z5, @SafeParcelable.Param(m74628id = 9) List list2) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = z2;
        this.zzd = z3;
        this.zze = list;
        this.zzf = z4;
        this.zzg = z5;
        this.zzh = list2 == null ? new ArrayList() : list2;
    }

    @Nullable
    public static zzbye zza(JSONObject jSONObject) throws JSONException {
        return new zzbye(jSONObject.optString("click_string", ""), jSONObject.optString("report_url", ""), jSONObject.optBoolean("rendered_ad_enabled", false), jSONObject.optBoolean("non_malicious_reporting_enabled", false), com.google.android.gms.ads.internal.util.zzbr.zzc(jSONObject.optJSONArray("allowed_headers"), null), jSONObject.optBoolean("protection_enabled", false), jSONObject.optBoolean("malicious_reporting_enabled", false), com.google.android.gms.ads.internal.util.zzbr.zzc(jSONObject.optJSONArray("webview_permissions"), null));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        String str = this.zza;
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 2, str, false);
        SafeParcelWriter.writeString(parcel, 3, this.zzb, false);
        SafeParcelWriter.writeBoolean(parcel, 4, this.zzc);
        SafeParcelWriter.writeBoolean(parcel, 5, this.zzd);
        SafeParcelWriter.writeStringList(parcel, 6, this.zze, false);
        SafeParcelWriter.writeBoolean(parcel, 7, this.zzf);
        SafeParcelWriter.writeBoolean(parcel, 8, this.zzg);
        SafeParcelWriter.writeStringList(parcel, 9, this.zzh, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
