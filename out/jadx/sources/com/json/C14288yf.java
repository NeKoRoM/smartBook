package com.json;

import android.content.Context;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.yf */
/* JADX INFO: loaded from: classes3.dex */
public class C14288yf {
    /* JADX INFO: renamed from: a */
    public static C13906pb m99063a(JSONObject jSONObject) {
        return new C13906pb.a(jSONObject.optString(C13832nb.f102297r)).m97416b().m97417b(jSONObject.optBoolean("enabled")).m97412a(new C14214wf()).m97413a(m99066a()).m97414a(false).m97415a();
    }

    /* JADX INFO: renamed from: a */
    public static C13947qf.e m99064a(C13546ha c13546ha, C13947qf.e eVar) {
        if (c13546ha == null || c13546ha.m95106g() == null || c13546ha.m95106g().get("rewarded") == null) {
            return eVar;
        }
        return Boolean.parseBoolean(c13546ha.m95106g().get("rewarded")) ? C13947qf.e.RewardedVideo : C13947qf.e.Interstitial;
    }

    /* JADX INFO: renamed from: a */
    public static C14177vf m99065a(Context context, String str, String str2, Map<String, String> map) throws Exception {
        C14177vf.b bVar = new C14177vf.b();
        if (map != null && map.containsKey("sessionid")) {
            bVar.m98673c(map.get("sessionid"));
        }
        bVar.m98669a(context);
        return bVar.m98674d(str).m98670a(str2).m98671a();
    }

    /* JADX INFO: renamed from: a */
    private static ArrayList<Pair<String, String>> m99066a() {
        ArrayList<Pair<String, String>> arrayList = new ArrayList<>();
        arrayList.add(new Pair<>("Content-Type", C13832nb.f102270L));
        arrayList.add(new Pair<>(C13832nb.f102271M, C13832nb.f102272N));
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m99067a(C13546ha c13546ha) {
        if (c13546ha == null || c13546ha.m95106g().get("inAppBidding") == null) {
            return false;
        }
        return Boolean.parseBoolean(c13546ha.m95106g().get("inAppBidding"));
    }
}
