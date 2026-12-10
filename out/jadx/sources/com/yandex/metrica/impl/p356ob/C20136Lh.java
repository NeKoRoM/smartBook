package com.yandex.metrica.impl.p356ob;

import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.json.C13977r8;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Lh */
/* JADX INFO: loaded from: classes5.dex */
public class C20136Lh {

    /* JADX INFO: renamed from: a */
    private static final Map<C20809lg.e.b.a, String> f145615a = Collections.unmodifiableMap(new a());

    /* JADX INFO: renamed from: b */
    private static final Map<C20523b2.d, String> f145616b = Collections.unmodifiableMap(new b());

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Lh$a */
    class a extends HashMap<C20809lg.e.b.a, String> {
        a() {
            put(C20809lg.e.b.a.COMPLETE, CampaignEx.JSON_NATIVE_VIDEO_COMPLETE);
            put(C20809lg.e.b.a.ERROR, "error");
            put(C20809lg.e.b.a.OFFLINE, "offline");
            put(C20809lg.e.b.a.INCOMPATIBLE_NETWORK_TYPE, "incompatible_network_type");
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Lh$b */
    /* JADX INFO: loaded from: classes4.dex */
    class b extends HashMap<C20523b2.d, String> {
        b() {
            put(C20523b2.d.WIFI, C13977r8.f102826b);
            put(C20523b2.d.CELL, "cell");
            put(C20523b2.d.OFFLINE, "offline");
            put(C20523b2.d.UNDEFINED, "undefined");
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    private JSONObject m130716a(@Nullable Map<String, List<String>> map) throws JSONException {
        if (C20345U2.m131424b(map)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            String key = entry.getKey();
            if (!C20345U2.m131423b(entry.getValue())) {
                List<String> value = entry.getValue();
                if (value.size() > 10) {
                    ArrayList arrayList = new ArrayList(10);
                    for (int i3 = 0; i3 < 10; i3++) {
                        arrayList.add(value.get(i3));
                    }
                    value = arrayList;
                }
                ArrayList arrayList2 = new ArrayList();
                for (String str : value) {
                    if (!TextUtils.isEmpty(str)) {
                        arrayList2.add(C20345U2.m131406a(str, 100));
                    }
                }
                jSONObject.putOpt(key, TextUtils.join(StringUtils.COMMA, arrayList2));
            }
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public String m130717a(@NonNull C20809lg.e.b bVar) {
        String str;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("id", bVar.m132602d().f148167a);
            jSONObject.putOpt("url", bVar.m132602d().f148168b);
            jSONObject.putOpt("status", f145615a.get(bVar.m132606h()));
            jSONObject.putOpt("code", bVar.m132604f());
            if (!C20345U2.m131420a(bVar.m132603e())) {
                jSONObject.putOpt("body", Base64.encodeToString(bVar.m132603e(), 0));
            } else if (!C20345U2.m131420a(bVar.m132600b())) {
                jSONObject.putOpt("body", Base64.encodeToString(bVar.m132600b(), 0));
            }
            jSONObject.putOpt("headers", m130716a(bVar.m132605g()));
            Throwable thM132601c = bVar.m132601c();
            if (thM132601c != null) {
                str = thM132601c.toString() + "\n" + Log.getStackTraceString(thM132601c);
            } else {
                str = null;
            }
            jSONObject.putOpt("error", str);
            jSONObject.putOpt("network_type", f145616b.get(bVar.m132594a()));
            return jSONObject.toString();
        } catch (Throwable th) {
            return th.toString();
        }
    }
}
