package com.google.android.gms.internal.ads;

import android.app.AlertDialog;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.google.android.gms.ads.impl.C10276R;
import java.util.Map;

/* JADX INFO: loaded from: classes13.dex */
public final class zzbsh extends zzbsk {
    private final Map zza;
    private final Context zzb;

    public zzbsh(zzcfk zzcfkVar, Map map) {
        super(zzcfkVar, "storePicture");
        this.zza = map;
        this.zzb = zzcfkVar.zzi();
    }

    public final void zzb() {
        if (this.zzb == null) {
            zzh("Activity context is not available");
            return;
        }
        com.google.android.gms.ads.internal.zzv.zzq();
        if (!new zzbbv(this.zzb).zzc()) {
            zzh("Feature is not supported by the device.");
            return;
        }
        String str = (String) this.zza.get("iurl");
        if (TextUtils.isEmpty(str)) {
            zzh("Image url cannot be empty.");
            return;
        }
        if (!URLUtil.isValidUrl(str)) {
            zzh("Invalid image url: ".concat(String.valueOf(str)));
            return;
        }
        String lastPathSegment = Uri.parse(str).getLastPathSegment();
        com.google.android.gms.ads.internal.zzv.zzq();
        if (TextUtils.isEmpty(lastPathSegment) || !lastPathSegment.matches("([^\\s]+(\\.(?i)(jpg|png|gif|bmp|webp))$)")) {
            zzh("Image type not recognized: ".concat(String.valueOf(lastPathSegment)));
            return;
        }
        Resources resourcesZze = com.google.android.gms.ads.internal.zzv.zzp().zze();
        com.google.android.gms.ads.internal.zzv.zzq();
        AlertDialog.Builder builderZzK = com.google.android.gms.ads.internal.util.zzs.zzK(this.zzb);
        builderZzK.setTitle(resourcesZze != null ? resourcesZze.getString(C10276R.string.f81138s1) : "Save image");
        builderZzK.setMessage(resourcesZze != null ? resourcesZze.getString(C10276R.string.f81139s2) : "Allow Ad to store image in Picture gallery?");
        builderZzK.setPositiveButton(resourcesZze != null ? resourcesZze.getString(C10276R.string.f81140s3) : "Accept", new zzbsf(this, str, lastPathSegment));
        builderZzK.setNegativeButton(resourcesZze != null ? resourcesZze.getString(C10276R.string.f81141s4) : "Decline", new zzbsg(this));
        builderZzK.create().show();
    }
}
