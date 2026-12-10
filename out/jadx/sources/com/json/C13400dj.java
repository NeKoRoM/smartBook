package com.json;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.json.mediationsdk.logger.IronLog;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.dj */
/* JADX INFO: loaded from: classes2.dex */
public class C13400dj {

    /* JADX INFO: renamed from: b */
    private static final String f99913b = "dj";

    /* JADX INFO: renamed from: c */
    private static final String f99914c = "supersonic_shared_preferen";

    /* JADX INFO: renamed from: d */
    private static final String f99915d = "version";

    /* JADX INFO: renamed from: e */
    private static final String f99916e = "back_button_state";

    /* JADX INFO: renamed from: f */
    private static final String f99917f = "search_keys";

    /* JADX INFO: renamed from: g */
    private static final String f99918g = "^\\d+_\\d+$";

    /* JADX INFO: renamed from: h */
    private static C13400dj f99919h;

    /* JADX INFO: renamed from: a */
    private SharedPreferences f99920a;

    private C13400dj(Context context) {
        this.f99920a = context.getSharedPreferences("supersonic_shared_preferen", 0);
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C13400dj m94286a(Context context) {
        try {
            if (f99919h == null) {
                f99919h = new C13400dj(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f99919h;
    }

    /* JADX INFO: renamed from: b */
    private boolean m94287b(String str) {
        return str.matches(f99918g);
    }

    /* JADX INFO: renamed from: e */
    public static synchronized C13400dj m94288e() {
        return f99919h;
    }

    /* JADX INFO: renamed from: a */
    public String m94289a(String str) {
        String string = this.f99920a.getString(str, null);
        return string != null ? string : JsonUtils.EMPTY_JSON;
    }

    /* JADX INFO: renamed from: a */
    public ArrayList<String> m94290a() {
        ArrayList<String> arrayList = new ArrayList<>();
        String[] strArr = (String[]) this.f99920a.getAll().keySet().toArray(new String[0]);
        SharedPreferences.Editor editorEdit = this.f99920a.edit();
        for (String str : strArr) {
            if (m94287b(str)) {
                arrayList.add(str);
                editorEdit.remove(str);
            }
        }
        editorEdit.apply();
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public void m94291a(String str, String str2) {
        SharedPreferences.Editor editorEdit = this.f99920a.edit();
        editorEdit.putString(str, str2);
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: a */
    public boolean m94292a(String str, String str2, String str3) {
        String string = this.f99920a.getString("ssaUserData", null);
        if (TextUtils.isEmpty(string)) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(string);
            if (jSONObject.isNull(str2)) {
                return false;
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject(str2);
            if (jSONObject2.isNull(str3)) {
                return false;
            }
            jSONObject2.getJSONObject(str3).put("timestamp", str);
            SharedPreferences.Editor editorEdit = this.f99920a.edit();
            editorEdit.putString("ssaUserData", jSONObject.toString());
            editorEdit.apply();
            return true;
        } catch (JSONException e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public C13947qf.a m94293b() {
        int i3 = Integer.parseInt(this.f99920a.getString(f99916e, "2"));
        if (i3 == 0) {
            return C13947qf.a.None;
        }
        if (i3 == 1) {
            return C13947qf.a.Device;
        }
        return i3 == 2 ? C13947qf.a.Controller : C13947qf.a.Controller;
    }

    /* JADX INFO: renamed from: c */
    public String m94294c() {
        return this.f99920a.getString("version", "-1");
    }

    /* JADX INFO: renamed from: c */
    public void m94295c(String str) {
        SharedPreferences.Editor editorEdit = this.f99920a.edit();
        editorEdit.putString(f99916e, str);
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: d */
    public List<String> m94296d() {
        String string = this.f99920a.getString(f99917f, null);
        ArrayList arrayList = new ArrayList();
        if (string != null) {
            C14224wp c14224wp = new C14224wp(string);
            if (c14224wp.m98793a(C14170v8.h.f104154R)) {
                try {
                    arrayList.addAll(c14224wp.m98790a((JSONArray) c14224wp.m98794b(C14170v8.h.f104154R)));
                } catch (JSONException e3) {
                    C13582i9.m95343d().m95345a(e3);
                    IronLog.INTERNAL.error(e3.toString());
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    public void m94297d(String str) {
        if (m94294c().equalsIgnoreCase(str)) {
            return;
        }
        SharedPreferences.Editor editorEdit = this.f99920a.edit();
        editorEdit.putString("version", str);
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: e */
    public void m94298e(String str) {
        SharedPreferences.Editor editorEdit = this.f99920a.edit();
        editorEdit.putString(f99917f, str);
        editorEdit.apply();
    }
}
