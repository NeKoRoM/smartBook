package com.google.android.gms.internal.ads;

import android.provider.Settings;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes11.dex */
public final class zzawr extends zzaxt {
    public zzawr(zzawf zzawfVar, String str, String str2, zzasf zzasfVar, int i3, int i4) {
        super(zzawfVar, "cASF9v3LVjFjcts3pzkxEpbZ/yZ0Z6rgUJw8wYZADCZYBHbsegUqurxqMOQQnwLa", "YV8d9qma0OL6XD+53oet9uRH00OzaYnpRo+iusl6DCM=", zzasfVar, i3, 49);
    }

    @Override // com.google.android.gms.internal.ads.zzaxt
    protected final void zza() throws IllegalAccessException, InvocationTargetException {
        int i3 = 1;
        this.zzd.zzaa(3);
        try {
            boolean zBooleanValue = ((Boolean) this.zze.invoke(null, this.zza.zzb())).booleanValue();
            zzasf zzasfVar = this.zzd;
            if (true == zBooleanValue) {
                i3 = 2;
            }
            zzasfVar.zzaa(i3);
        } catch (InvocationTargetException e3) {
            if (!(e3.getTargetException() instanceof Settings.SettingNotFoundException)) {
                throw e3;
            }
        }
    }
}
