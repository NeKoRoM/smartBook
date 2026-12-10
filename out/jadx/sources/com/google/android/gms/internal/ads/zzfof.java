package com.google.android.gms.internal.ads;

import android.view.View;
import java.util.ArrayList;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes11.dex */
public final class zzfof implements zzfod {
    private final zzfod zza;

    public zzfof(zzfod zzfodVar) {
        this.zza = zzfodVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfod
    public final JSONObject zza(View view) {
        JSONObject jSONObjectZza = zzfon.zza(0, 0, 0, 0);
        int iZzb = zzfoq.zzb();
        int i3 = iZzb - 1;
        if (iZzb == 0) {
            throw null;
        }
        try {
            jSONObjectZza.put("noOutputDevice", i3 == 0);
        } catch (JSONException e3) {
            zzfoo.zza("Error with setting output device status", e3);
        }
        return jSONObjectZza;
    }

    @Override // com.google.android.gms.internal.ads.zzfod
    public final void zzb(View view, JSONObject jSONObject, zzfoc zzfocVar, boolean z2, boolean z3) {
        ArrayList arrayList = new ArrayList();
        zzfnr zzfnrVarZza = zzfnr.zza();
        if (zzfnrVarZza != null) {
            Collection collectionZzb = zzfnrVarZza.zzb();
            int size = collectionZzb.size();
            IdentityHashMap identityHashMap = new IdentityHashMap(size + size + 3);
            Iterator it = collectionZzb.iterator();
            while (it.hasNext()) {
                View viewZzf = ((zzfna) it.next()).zzf();
                if (viewZzf != null && viewZzf.isAttachedToWindow() && viewZzf.isShown()) {
                    View view2 = viewZzf;
                    while (true) {
                        if (view2 == null) {
                            View rootView = viewZzf.getRootView();
                            if (rootView != null && !identityHashMap.containsKey(rootView)) {
                                identityHashMap.put(rootView, rootView);
                                float z4 = rootView.getZ();
                                int size2 = arrayList.size();
                                while (size2 > 0) {
                                    int i3 = size2 - 1;
                                    if (((View) arrayList.get(i3)).getZ() <= z4) {
                                        break;
                                    } else {
                                        size2 = i3;
                                    }
                                }
                                arrayList.add(size2, rootView);
                                break;
                            }
                            break;
                        }
                        if (view2.getAlpha() == 0.0f) {
                            break;
                        }
                        Object parent = view2.getParent();
                        view2 = parent instanceof View ? (View) parent : null;
                    }
                }
            }
        }
        int size3 = arrayList.size();
        for (int i4 = 0; i4 < size3; i4++) {
            zzfocVar.zza((View) arrayList.get(i4), this.zza, jSONObject, z3);
        }
    }
}
