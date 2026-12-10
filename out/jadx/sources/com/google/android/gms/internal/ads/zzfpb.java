package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class zzfpb implements zzfoc {
    private static final zzfpb zza = new zzfpb();
    private static final Handler zzb = new Handler(Looper.getMainLooper());
    private static Handler zzc = null;
    private static final Runnable zzd = new zzfox();
    private static final Runnable zze = new zzfoy();
    private int zzg;
    private long zzm;
    private final List zzf = new ArrayList();
    private boolean zzh = false;
    private final List zzi = new ArrayList();
    private final zzfou zzk = new zzfou();
    private final zzfoe zzj = new zzfoe();
    private final zzfov zzl = new zzfov(new zzfpe());

    zzfpb() {
    }

    public static zzfpb zzd() {
        return zza;
    }

    static /* bridge */ /* synthetic */ void zzg(zzfpb zzfpbVar) {
        zzfpbVar.zzg = 0;
        zzfpbVar.zzi.clear();
        zzfpbVar.zzh = false;
        for (zzfna zzfnaVar : zzfnr.zza().zzb()) {
        }
        zzfpbVar.zzm = System.nanoTime();
        zzfpbVar.zzk.zzi();
        long jNanoTime = System.nanoTime();
        zzfod zzfodVarZza = zzfpbVar.zzj.zza();
        if (zzfpbVar.zzk.zze().size() > 0) {
            for (String str : zzfpbVar.zzk.zze()) {
                JSONObject jSONObjectZza = zzfodVarZza.zza(null);
                View viewZza = zzfpbVar.zzk.zza(str);
                zzfod zzfodVarZzb = zzfpbVar.zzj.zzb();
                String strZzc = zzfpbVar.zzk.zzc(str);
                if (strZzc != null) {
                    JSONObject jSONObjectZza2 = zzfodVarZzb.zza(viewZza);
                    zzfon.zzb(jSONObjectZza2, str);
                    try {
                        jSONObjectZza2.put("notVisibleReason", strZzc);
                    } catch (JSONException e3) {
                        zzfoo.zza("Error with setting not visible reason", e3);
                    }
                    zzfon.zzc(jSONObjectZza, jSONObjectZza2);
                }
                zzfon.zzf(jSONObjectZza);
                HashSet hashSet = new HashSet();
                hashSet.add(str);
                zzfpbVar.zzl.zzc(jSONObjectZza, hashSet, jNanoTime);
            }
        }
        if (zzfpbVar.zzk.zzf().size() > 0) {
            JSONObject jSONObjectZza3 = zzfodVarZza.zza(null);
            zzfpbVar.zzk(null, zzfodVarZza, jSONObjectZza3, 1, false);
            zzfon.zzf(jSONObjectZza3);
            zzfpbVar.zzl.zzd(jSONObjectZza3, zzfpbVar.zzk.zzf(), jNanoTime);
        } else {
            zzfpbVar.zzl.zzb();
        }
        zzfpbVar.zzk.zzg();
        long jNanoTime2 = System.nanoTime() - zzfpbVar.zzm;
        if (zzfpbVar.zzf.size() > 0) {
            for (zzfpa zzfpaVar : zzfpbVar.zzf) {
                TimeUnit.NANOSECONDS.toMillis(jNanoTime2);
                zzfpaVar.zzb();
                if (zzfpaVar instanceof zzfoz) {
                    ((zzfoz) zzfpaVar).zza();
                }
            }
        }
        zzfob.zza().zzc();
    }

    private final void zzk(View view, zzfod zzfodVar, JSONObject jSONObject, int i3, boolean z2) {
        zzfodVar.zzb(view, jSONObject, this, i3 == 1, z2);
    }

    private static final void zzl() {
        Handler handler = zzc;
        if (handler != null) {
            handler.removeCallbacks(zze);
            zzc = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfoc
    public final void zza(View view, zzfod zzfodVar, JSONObject jSONObject, boolean z2) {
        int iZzl;
        boolean z3;
        if (zzfos.zza(view) != null || (iZzl = this.zzk.zzl(view)) == 3) {
            return;
        }
        JSONObject jSONObjectZza = zzfodVar.zza(view);
        zzfon.zzc(jSONObject, jSONObjectZza);
        String strZzd = this.zzk.zzd(view);
        if (strZzd != null) {
            zzfon.zzb(jSONObjectZza, strZzd);
            try {
                jSONObjectZza.put("hasWindowFocus", Boolean.valueOf(this.zzk.zzk(view)));
            } catch (JSONException e3) {
                zzfoo.zza("Error with setting has window focus", e3);
            }
            boolean zZzj = this.zzk.zzj(strZzd);
            Object objValueOf = Boolean.valueOf(zZzj);
            if (zZzj) {
                try {
                    jSONObjectZza.put("isPipActive", objValueOf);
                } catch (JSONException e4) {
                    zzfoo.zza("Error with setting is picture-in-picture active", e4);
                }
            }
            this.zzk.zzh();
        } else {
            zzfot zzfotVarZzb = this.zzk.zzb(view);
            if (zzfotVarZzb != null) {
                zzfnu zzfnuVarZza = zzfotVarZzb.zza();
                JSONArray jSONArray = new JSONArray();
                ArrayList arrayListZzb = zzfotVarZzb.zzb();
                int size = arrayListZzb.size();
                for (int i3 = 0; i3 < size; i3++) {
                    jSONArray.put((String) arrayListZzb.get(i3));
                }
                try {
                    jSONObjectZza.put("isFriendlyObstructionFor", jSONArray);
                    jSONObjectZza.put("friendlyObstructionClass", zzfnuVarZza.zzd());
                    jSONObjectZza.put("friendlyObstructionPurpose", zzfnuVarZza.zza());
                    jSONObjectZza.put("friendlyObstructionReason", zzfnuVarZza.zzc());
                } catch (JSONException e5) {
                    zzfoo.zza("Error with setting friendly obstruction", e5);
                }
                z3 = true;
            } else {
                z3 = false;
            }
            zzk(view, zzfodVar, jSONObjectZza, iZzl, z2 || z3);
        }
        this.zzg++;
    }

    public final void zzh() {
        zzl();
    }

    public final void zzi() {
        if (zzc == null) {
            Handler handler = new Handler(Looper.getMainLooper());
            zzc = handler;
            handler.post(zzd);
            zzc.postDelayed(zze, 200L);
        }
    }

    public final void zzj() {
        zzl();
        this.zzf.clear();
        zzb.post(new zzfow(this));
    }
}
