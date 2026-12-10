package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;
import com.mbridge.msdk.foundation.entity.AbstractC16378b;
import com.mbridge.msdk.newreward.function.common.MBridgeCommon;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public final class zzeon implements zzevy {
    public final com.google.android.gms.ads.internal.client.zzs zza;

    @Nullable
    public final String zzb;
    public final boolean zzc;
    public final String zzd;
    public final float zze;
    public final int zzf;
    public final int zzg;

    @Nullable
    public final String zzh;
    public final boolean zzi;

    public zzeon(com.google.android.gms.ads.internal.client.zzs zzsVar, @Nullable String str, boolean z2, String str2, float f3, int i3, int i4, @Nullable String str3, boolean z3) {
        Preconditions.checkNotNull(zzsVar, "the adSize must not be null");
        this.zza = zzsVar;
        this.zzb = str;
        this.zzc = z2;
        this.zzd = str2;
        this.zze = f3;
        this.zzf = i3;
        this.zzg = i4;
        this.zzh = str3;
        this.zzi = z3;
    }

    @Override // com.google.android.gms.internal.ads.zzevy
    public final /* bridge */ /* synthetic */ void zzj(Object obj) {
        Bundle bundle = (Bundle) obj;
        zzfgc.zzf(bundle, "smart_w", "full", this.zza.zze == -1);
        zzfgc.zzf(bundle, "smart_h", "auto", this.zza.zzb == -2);
        zzfgc.zzg(bundle, "ene", true, this.zza.zzj);
        zzfgc.zzf(bundle, "rafmt", MBridgeCommon.DYNAMIC_VIEW_TEMPLATE_VALUE, this.zza.zzm);
        zzfgc.zzf(bundle, "rafmt", "103", this.zza.zzn);
        zzfgc.zzf(bundle, "rafmt", "105", this.zza.zzo);
        zzfgc.zzg(bundle, "inline_adaptive_slot", true, this.zzi);
        zzfgc.zzg(bundle, "interscroller_slot", true, this.zza.zzo);
        zzfgc.zzc(bundle, "format", this.zzb);
        zzfgc.zzf(bundle, "fluid", "height", this.zzc);
        zzfgc.zzf(bundle, "sz", this.zzd, !TextUtils.isEmpty(this.zzd));
        bundle.putFloat("u_sd", this.zze);
        bundle.putInt("sw", this.zzf);
        bundle.putInt(AbstractC16378b.JSON_KEY_SH, this.zzg);
        zzfgc.zzf(bundle, "sc", this.zzh, !TextUtils.isEmpty(this.zzh));
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        com.google.android.gms.ads.internal.client.zzs[] zzsVarArr = this.zza.zzg;
        if (zzsVarArr == null) {
            Bundle bundle2 = new Bundle();
            bundle2.putInt("height", this.zza.zzb);
            bundle2.putInt("width", this.zza.zze);
            bundle2.putBoolean("is_fluid_height", this.zza.zzi);
            arrayList.add(bundle2);
        } else {
            for (com.google.android.gms.ads.internal.client.zzs zzsVar : zzsVarArr) {
                Bundle bundle3 = new Bundle();
                bundle3.putBoolean("is_fluid_height", zzsVar.zzi);
                bundle3.putInt("height", zzsVar.zzb);
                bundle3.putInt("width", zzsVar.zze);
                arrayList.add(bundle3);
            }
        }
        bundle.putParcelableArrayList("valid_ad_sizes", arrayList);
    }
}
