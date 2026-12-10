package com.google.android.gms.internal.ads;

import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.common.util.concurrent.ListenableFuture;
import com.json.C14170v8;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class zzeuc implements zzevz {
    private final zzges zza;
    private final zzffo zzb;

    @Nullable
    private final PackageInfo zzc;
    private final com.google.android.gms.ads.internal.util.zzg zzd;

    public zzeuc(zzges zzgesVar, zzffo zzffoVar, @Nullable PackageInfo packageInfo, com.google.android.gms.ads.internal.util.zzg zzgVar) {
        this.zza = zzgesVar;
        this.zzb = zzffoVar;
        this.zzc = packageInfo;
        this.zzd = zzgVar;
    }

    public static /* synthetic */ zzeud zzc(final zzeuc zzeucVar) {
        final ArrayList arrayList = zzeucVar.zzb.zzg;
        if (arrayList == null) {
            return new zzeud() { // from class: com.google.android.gms.internal.ads.zzetz
                @Override // com.google.android.gms.internal.ads.zzevy
                public final void zzj(Object obj) {
                }
            };
        }
        return arrayList.isEmpty() ? new zzeud() { // from class: com.google.android.gms.internal.ads.zzeua
            @Override // com.google.android.gms.internal.ads.zzevy
            public final void zzj(Object obj) {
                ((Bundle) obj).putInt("native_version", 0);
            }
        } : new zzeud() { // from class: com.google.android.gms.internal.ads.zzeub
            @Override // com.google.android.gms.internal.ads.zzevy
            public final void zzj(Object obj) {
                this.zza.zzd(arrayList, (Bundle) obj);
            }
        };
    }

    @Override // com.google.android.gms.internal.ads.zzevz
    public final int zza() {
        return 26;
    }

    @Override // com.google.android.gms.internal.ads.zzevz
    public final ListenableFuture zzb() {
        return this.zza.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzety
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return zzeuc.zzc(this.zza);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00fe  */
    final /* synthetic */ void zzd(ArrayList arrayList, Bundle bundle) {
        JSONArray jSONArrayOptJSONArray;
        String str;
        bundle.putInt("native_version", 3);
        bundle.putStringArrayList("native_templates", arrayList);
        bundle.putStringArrayList("native_custom_templates", this.zzb.zzh);
        String str2 = "any";
        if (this.zzb.zzi.zza > 3) {
            bundle.putBoolean("enable_native_media_orientation", true);
            int i3 = this.zzb.zzi.zzh;
            if (i3 == 1) {
                str = "any";
            } else if (i3 == 2) {
                str = C14170v8.h.f104129C;
            } else if (i3 != 3) {
                str = i3 != 4 ? "unknown" : "square";
            } else {
                str = C14170v8.h.f104131D;
            }
            if (!"unknown".equals(str)) {
                bundle.putString("native_media_orientation", str);
            }
        }
        int i4 = this.zzb.zzi.zzc;
        if (i4 != 0) {
            if (i4 != 1) {
                str2 = i4 != 2 ? "unknown" : C14170v8.h.f104129C;
            } else {
                str2 = C14170v8.h.f104131D;
            }
        }
        if (!"unknown".equals(str2)) {
            bundle.putString("native_image_orientation", str2);
        }
        bundle.putBoolean("native_multiple_images", this.zzb.zzi.zzd);
        bundle.putBoolean("use_custom_mute", this.zzb.zzi.zzg);
        zzbfn zzbfnVar = this.zzb.zzi;
        if (zzbfnVar.zzi != 0) {
            bundle.putBoolean("sccg_tap", zzbfnVar.zzj);
            bundle.putInt("sccg_dir", this.zzb.zzi.zzi);
        }
        PackageInfo packageInfo = this.zzc;
        int i5 = packageInfo == null ? 0 : packageInfo.versionCode;
        if (i5 > this.zzd.zza()) {
            this.zzd.zzq();
            this.zzd.zzt(i5);
        }
        JSONObject jSONObjectZzn = this.zzd.zzn();
        String string = null;
        if (jSONObjectZzn != null && (jSONArrayOptJSONArray = jSONObjectZzn.optJSONArray(this.zzb.zzf)) != null) {
            string = jSONArrayOptJSONArray.toString();
        }
        if (!TextUtils.isEmpty(string)) {
            bundle.putString("native_advanced_settings", string);
        }
        int i6 = this.zzb.zzk;
        if (i6 > 1) {
            bundle.putInt("max_num_ads", i6);
        }
        zzbmb zzbmbVar = this.zzb.zzb;
        if (zzbmbVar != null) {
            if (TextUtils.isEmpty(zzbmbVar.zzc)) {
                int i7 = zzbmbVar.zza;
                String str3 = TtmlNode.TAG_P;
                if (i7 >= 2) {
                    int i8 = zzbmbVar.zzd;
                    if (i8 == 2 || i8 != 3) {
                        str3 = "l";
                    }
                } else {
                    int i9 = zzbmbVar.zzb;
                    if (i9 == 1) {
                        str3 = "l";
                    } else if (i9 != 2) {
                        com.google.android.gms.ads.internal.util.client.zzm.zzg("Instream ad video aspect ratio " + i9 + " is wrong.");
                        str3 = "l";
                    }
                }
                bundle.putString("ia_var", str3);
            } else {
                bundle.putString("ad_tag", zzbmbVar.zzc);
            }
            bundle.putBoolean("instr", true);
        }
        if (this.zzb.zza() != null) {
            bundle.putBoolean("has_delayed_banner_listener", true);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzlA)).booleanValue()) {
            if (this.zzb.zzi.zzf != null) {
                Bundle bundle2 = new Bundle();
                bundle2.putBoolean("startMuted", this.zzb.zzi.zzf.zza);
                bundle2.putBoolean("clickToExpandRequested", this.zzb.zzi.zzf.zzc);
                bundle2.putBoolean("customControlsRequested", this.zzb.zzi.zzf.zzb);
                bundle.putBundle("video", bundle2);
            }
            bundle.putBoolean("disable_image_loading", this.zzb.zzi.zzb);
            bundle.putInt("preferred_ad_choices_position", this.zzb.zzi.zze);
        }
    }
}
