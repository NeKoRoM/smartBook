package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes10.dex */
final class zzbjh implements zzbjr {
    zzbjh() {
    }

    @Override // com.google.android.gms.internal.ads.zzbjr
    public final /* bridge */ /* synthetic */ void zza(Object obj, Map map) {
        zzcfk zzcfkVar = (zzcfk) obj;
        try {
            JSONArray jSONArray = new JSONArray((String) map.get("args"));
            SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(zzcfkVar.getContext()).edit();
            for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                editorEdit.remove(jSONArray.getString(i3));
            }
            editorEdit.apply();
        } catch (JSONException e3) {
            com.google.android.gms.ads.internal.zzv.zzp().zzw(e3, "GMSG clear local storage keys handler");
        }
    }
}
