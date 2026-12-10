package com.google.android.gms.internal.ads;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class zzbsk {
    private final zzcfk zza;
    private final String zzb;

    public zzbsk(zzcfk zzcfkVar, String str) {
        this.zza = zzcfkVar;
        this.zzb = str;
    }

    public final void zzg(int i3, int i4, int i5, int i6) {
        try {
            this.zza.zze("onDefaultPositionReceived", new JSONObject().put("x", i3).put("y", i4).put("width", i5).put("height", i6));
        } catch (JSONException e3) {
            com.google.android.gms.ads.internal.util.client.zzm.zzh("Error occurred while dispatching default position.", e3);
        }
    }

    public final void zzh(String str) {
        try {
            JSONObject jSONObjectPut = new JSONObject().put(PglCryptUtils.KEY_MESSAGE, str).put("action", this.zzb);
            zzcfk zzcfkVar = this.zza;
            if (zzcfkVar != null) {
                zzcfkVar.zze("onError", jSONObjectPut);
            }
        } catch (JSONException e3) {
            com.google.android.gms.ads.internal.util.client.zzm.zzh("Error occurred while dispatching error event.", e3);
        }
    }

    public final void zzi(String str) {
        try {
            this.zza.zze("onReadyEventReceived", new JSONObject().put("js", str));
        } catch (JSONException e3) {
            com.google.android.gms.ads.internal.util.client.zzm.zzh("Error occurred while dispatching ready Event.", e3);
        }
    }

    public final void zzj(int i3, int i4, int i5, int i6, float f3, int i7) {
        try {
            this.zza.zze("onScreenInfoChanged", new JSONObject().put("width", i3).put("height", i4).put("maxSizeWidth", i5).put("maxSizeHeight", i6).put("density", f3).put("rotation", i7));
        } catch (JSONException e3) {
            com.google.android.gms.ads.internal.util.client.zzm.zzh("Error occurred while obtaining screen information.", e3);
        }
    }

    public final void zzk(int i3, int i4, int i5, int i6) {
        try {
            this.zza.zze("onSizeChanged", new JSONObject().put("x", i3).put("y", i4).put("width", i5).put("height", i6));
        } catch (JSONException e3) {
            com.google.android.gms.ads.internal.util.client.zzm.zzh("Error occurred while dispatching size change.", e3);
        }
    }

    public final void zzl(String str) {
        try {
            this.zza.zze("onStateChanged", new JSONObject().put("state", str));
        } catch (JSONException e3) {
            com.google.android.gms.ads.internal.util.client.zzm.zzh("Error occurred while dispatching state change.", e3);
        }
    }
}
