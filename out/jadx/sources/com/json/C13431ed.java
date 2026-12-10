package com.json;

import android.content.Context;
import com.json.environment.ContextProvider;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.ed */
/* JADX INFO: loaded from: classes6.dex */
public class C13431ed {

    /* JADX INFO: renamed from: a */
    private static final String f99990a = "adunit_data";

    /* JADX INFO: renamed from: a */
    public void m94387a(Context context) {
        C13321bd.m93667a().m93681c(context);
    }

    /* JADX INFO: renamed from: a */
    public void m94388a(@NotNull String str, @NotNull C12918ad.a aVar) {
        JSONObject jSONObjectOptJSONObject;
        try {
            String strName = aVar.name();
            C13321bd c13321bdM93667a = C13321bd.m93667a();
            JSONObject jSONObjectOptJSONObject2 = c13321bdM93667a.m93678b(ContextProvider.getInstance().getApplicationContext()).optJSONObject(f99990a);
            if (jSONObjectOptJSONObject2 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject(strName)) == null || jSONObjectOptJSONObject.remove(str) == null) {
                return;
            }
            c13321bdM93667a.m93680b(f99990a, jSONObjectOptJSONObject2.put(strName, jSONObjectOptJSONObject));
        } catch (JSONException e3) {
            C13582i9.m95343d().m95345a(e3);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m94389a(String str, Object obj) {
        C13321bd.m93667a().m93680b(str, obj);
    }

    /* JADX INFO: renamed from: a */
    public void m94390a(@NotNull String str, @NotNull Object obj, @NotNull C12918ad.a aVar) {
        try {
            String strName = aVar.name();
            C13321bd c13321bdM93667a = C13321bd.m93667a();
            JSONObject jSONObjectOptJSONObject = c13321bdM93667a.m93678b(ContextProvider.getInstance().getApplicationContext()).optJSONObject(f99990a);
            if (jSONObjectOptJSONObject == null) {
                c13321bdM93667a.m93680b(f99990a, new JSONObject().put(strName, new JSONObject().put(str, obj)));
                return;
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(strName);
            if (jSONObjectOptJSONObject2 == null) {
                c13321bdM93667a.m93680b(f99990a, jSONObjectOptJSONObject.put(strName, new JSONObject().put(str, obj)));
            } else {
                c13321bdM93667a.m93680b(f99990a, jSONObjectOptJSONObject.put(strName, jSONObjectOptJSONObject2.put(str, obj)));
            }
        } catch (JSONException e3) {
            C13582i9.m95343d().m95345a(e3);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m94391a(String str, JSONObject jSONObject) {
        C13321bd.m93667a().m93676a(str, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public void m94392a(Map<String, Object> map) {
        C13321bd.m93667a().m93677a(map);
    }
}
