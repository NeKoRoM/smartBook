package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.util.Base64;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.json.C14107tj;
import com.json.C14170v8;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes12.dex */
final class zzfrc implements zzfps {
    private final Object zza;
    private final zzfrd zzb;
    private final zzfro zzc;
    private final zzfpp zzd;

    zzfrc(@NonNull Object obj, @NonNull zzfrd zzfrdVar, @NonNull zzfro zzfroVar, @NonNull zzfpp zzfppVar) {
        this.zza = obj;
        this.zzb = zzfrdVar;
        this.zzc = zzfroVar;
        this.zzd = zzfppVar;
    }

    @Nullable
    private static String zzi(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        zzato zzatoVarZza = zzatp.zza();
        zzatoVarZza.zzc(5);
        zzatoVarZza.zza(zzgxp.zzv(bArr, 0, bArr.length));
        return Base64.encodeToString(((zzatp) zzatoVarZza.zzbr()).zzaV(), 11);
    }

    @Nullable
    private final synchronized byte[] zzj(Map map, Map map2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
        } catch (Exception e3) {
            this.zzd.zzc(2007, System.currentTimeMillis() - jCurrentTimeMillis, e3);
            return null;
        }
        return (byte[]) this.zza.getClass().getDeclaredMethod("xss", Map.class, Map.class).invoke(this.zza, null, map2);
    }

    @Override // com.google.android.gms.internal.ads.zzfps
    @Nullable
    public final synchronized String zza(Context context, String str, String str2, View view, Activity activity) {
        Map mapZza;
        mapZza = this.zzc.zza();
        mapZza.put("f", "c");
        mapZza.put("ctx", context);
        mapZza.put("cs", str2);
        mapZza.put(C14107tj.SESSION_HISTORY_KEY_AD_ID, null);
        mapZza.put(MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, view);
        mapZza.put("act", activity);
        return zzi(zzj(null, mapZza));
    }

    @Override // com.google.android.gms.internal.ads.zzfps
    @Nullable
    public final synchronized String zzb(Context context, String str, View view, Activity activity) {
        Map mapZzc;
        mapZzc = this.zzc.zzc();
        mapZzc.put("f", "v");
        mapZzc.put("ctx", context);
        mapZzc.put(C14107tj.SESSION_HISTORY_KEY_AD_ID, null);
        mapZzc.put(MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, view);
        mapZzc.put("act", activity);
        return zzi(zzj(null, mapZzc));
    }

    @Override // com.google.android.gms.internal.ads.zzfps
    @Nullable
    public final synchronized String zzc(Context context, String str) {
        Map mapZzb;
        mapZzb = this.zzc.zzb();
        mapZzb.put("f", CampaignEx.JSON_KEY_AD_Q);
        mapZzb.put("ctx", context);
        mapZzb.put(C14107tj.SESSION_HISTORY_KEY_AD_ID, null);
        return zzi(zzj(null, mapZzb));
    }

    @Override // com.google.android.gms.internal.ads.zzfps
    public final synchronized void zzd(String str, MotionEvent motionEvent) throws zzfrm {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            HashMap map = new HashMap();
            map.put("t", new Throwable());
            map.put(C14107tj.SESSION_HISTORY_KEY_AD_ID, null);
            map.put("evt", motionEvent);
            this.zza.getClass().getDeclaredMethod("he", Map.class).invoke(this.zza, map);
            this.zzd.zzd(3003, System.currentTimeMillis() - jCurrentTimeMillis);
        } catch (Exception e3) {
            throw new zzfrm(2005, e3);
        }
    }

    public final synchronized int zze() throws zzfrm {
        try {
        } catch (Exception e3) {
            throw new zzfrm(2006, e3);
        }
        return ((Integer) this.zza.getClass().getDeclaredMethod("lcs", null).invoke(this.zza, null)).intValue();
    }

    final zzfrd zzf() {
        return this.zzb;
    }

    public final synchronized void zzg() throws zzfrm {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.zza.getClass().getDeclaredMethod(CampaignEx.JSON_NATIVE_VIDEO_CLOSE, null).invoke(this.zza, null);
            this.zzd.zzd(3001, System.currentTimeMillis() - jCurrentTimeMillis);
        } catch (Exception e3) {
            throw new zzfrm(2003, e3);
        }
    }

    final synchronized boolean zzh() throws zzfrm {
        try {
        } catch (Exception e3) {
            throw new zzfrm(2001, e3);
        }
        return ((Boolean) this.zza.getClass().getDeclaredMethod(C14170v8.a.f103990e, null).invoke(this.zza, null)).booleanValue();
    }
}
