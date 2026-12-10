package com.json;

import android.text.TextUtils;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.utils.IronSourceUtils;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.e */
/* JADX INFO: loaded from: classes11.dex */
abstract class AbstractC13417e {

    /* JADX INFO: renamed from: a */
    private final String f99951a = "eventId";

    /* JADX INFO: renamed from: b */
    private final String f99952b = "timestamp";

    /* JADX INFO: renamed from: c */
    private final String f99953c = "InterstitialEvents";

    /* JADX INFO: renamed from: d */
    private final String f99954d = "events";

    /* JADX INFO: renamed from: e */
    private final String f99955e = "events";

    /* JADX INFO: renamed from: f */
    JSONObject f99956f;

    /* JADX INFO: renamed from: g */
    int f99957g;

    /* JADX INFO: renamed from: h */
    private String f99958h;

    AbstractC13417e() {
    }

    /* JADX INFO: renamed from: a */
    private String m94339a(int i3) {
        return i3 != 2 ? "events" : "InterstitialEvents";
    }

    /* JADX INFO: renamed from: a */
    protected abstract String mo94340a();

    /* JADX INFO: renamed from: a */
    public abstract String mo94341a(ArrayList<C13657kb> arrayList, JSONObject jSONObject);

    /* JADX INFO: renamed from: a */
    String m94342a(JSONArray jSONArray) {
        try {
            if (this.f99956f != null) {
                JSONObject jSONObject = new JSONObject(this.f99956f.toString());
                jSONObject.put("timestamp", IronSourceUtils.getTimestamp());
                jSONObject.put(m94339a(this.f99957g), jSONArray);
                return jSONObject.toString();
            }
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
        }
        return "";
    }

    /* JADX INFO: renamed from: a */
    JSONObject m94343a(C13657kb c13657kb) {
        try {
            String strM95692a = c13657kb.m95692a();
            JSONObject jSONObject = !TextUtils.isEmpty(strM95692a) ? new JSONObject(strM95692a) : new JSONObject();
            jSONObject.put("eventId", c13657kb.m95697c());
            jSONObject.put("timestamp", c13657kb.m95698d());
            return jSONObject;
        } catch (JSONException e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    void m94344a(String str) {
        this.f99958h = str;
    }

    /* JADX INFO: renamed from: b */
    String m94345b() {
        return TextUtils.isEmpty(this.f99958h) ? mo94340a() : this.f99958h;
    }

    /* JADX INFO: renamed from: c */
    public abstract String mo94346c();
}
