package com.json;

import android.content.Context;
import com.json.environment.ContextProvider;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.cd */
/* JADX INFO: loaded from: classes4.dex */
public class C13357cd {

    /* JADX INFO: renamed from: a */
    private static final String f99544a = "adunit_data";

    /* JADX INFO: renamed from: a */
    private JSONObject m93895a(Context context, @NotNull C12918ad.a aVar) throws JSONException {
        String strName = aVar.name();
        JSONObject jSONObjectM93678b = C13321bd.m93667a().m93678b(context);
        JSONObject jSONObjectOptJSONObject = jSONObjectM93678b.optJSONObject(f99544a);
        JSONObject jSONObjectM93897a = m93897a(jSONObjectM93678b);
        if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.optJSONObject(strName) != null) {
            JSONObject jSONObject = jSONObjectOptJSONObject.getJSONObject(strName);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObjectM93897a.putOpt(next, jSONObject.opt(next));
            }
        }
        return jSONObjectM93897a;
    }

    /* JADX INFO: renamed from: a */
    private JSONObject m93896a(Context context, List<String> list) throws JSONException {
        return m93898a(m93897a(C13321bd.m93667a().m93678b(context)), (String[]) list.toArray(new String[list.size()]));
    }

    /* JADX INFO: renamed from: a */
    private JSONObject m93897a(JSONObject jSONObject) {
        jSONObject.remove(f99544a);
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    private JSONObject m93898a(JSONObject jSONObject, String[] strArr) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        for (String str : strArr) {
            if (jSONObject.has(str)) {
                jSONObject2.put(str, jSONObject.opt(str));
            }
        }
        return jSONObject2;
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m93899a(Context context, String[] strArr) throws JSONException {
        return m93898a(m93897a(C13321bd.m93667a().m93678b(context)), strArr);
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m93900a(List<String> list) throws JSONException {
        return m93896a(ContextProvider.getInstance().getApplicationContext(), list);
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m93901a(List<String> list, C12918ad.a aVar) throws JSONException {
        return m93898a(m93895a(ContextProvider.getInstance().getApplicationContext(), aVar), (String[]) list.toArray(new String[list.size()]));
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m93902a(String[] strArr) throws JSONException {
        return m93898a(m93897a(C13321bd.m93667a().m93678b(ContextProvider.getInstance().getApplicationContext())), strArr);
    }
}
