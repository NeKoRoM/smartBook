package com.json;

import com.json.mediationsdk.C13748d;
import com.json.mediationsdk.impressionData.ImpressionData;
import com.json.mediationsdk.logger.IronLog;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.f5 */
/* JADX INFO: loaded from: classes.dex */
public class C13467f5 {

    /* JADX INFO: renamed from: n */
    public static final String f100127n = "adMarkup";

    /* JADX INFO: renamed from: o */
    public static final String f100128o = "instance";

    /* JADX INFO: renamed from: p */
    public static final String f100129p = "adData";

    /* JADX INFO: renamed from: q */
    public static final String f100130q = "price";

    /* JADX INFO: renamed from: r */
    public static final String f100131r = "serverData";

    /* JADX INFO: renamed from: s */
    public static final String f100132s = "loadTimeout";

    /* JADX INFO: renamed from: t */
    public static final String f100133t = "order";

    /* JADX INFO: renamed from: u */
    public static final String f100134u = "show";

    /* JADX INFO: renamed from: v */
    public static final String f100135v = "price";

    /* JADX INFO: renamed from: w */
    public static final String f100136w = "notifications";

    /* JADX INFO: renamed from: x */
    public static final String f100137x = "burl";

    /* JADX INFO: renamed from: y */
    public static final String f100138y = "lurl";

    /* JADX INFO: renamed from: z */
    public static final String f100139z = "nurl";

    /* JADX INFO: renamed from: a */
    private String f100140a;

    /* JADX INFO: renamed from: b */
    private String f100141b;

    /* JADX INFO: renamed from: c */
    private JSONObject f100142c;

    /* JADX INFO: renamed from: d */
    private String f100143d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private Integer f100144e;

    /* JADX INFO: renamed from: f */
    private int f100145f;

    /* JADX INFO: renamed from: g */
    private int f100146g;

    /* JADX INFO: renamed from: h */
    private int f100147h;

    /* JADX INFO: renamed from: i */
    private final List<String> f100148i;

    /* JADX INFO: renamed from: j */
    private final List<String> f100149j;

    /* JADX INFO: renamed from: k */
    private final List<String> f100150k;

    /* JADX INFO: renamed from: l */
    private ImpressionData f100151l;

    /* JADX INFO: renamed from: m */
    private boolean f100152m;

    public C13467f5(String str) {
        this.f100140a = null;
        this.f100141b = "";
        this.f100142c = null;
        this.f100143d = "";
        this.f100144e = null;
        this.f100145f = -1;
        this.f100146g = -1;
        this.f100147h = -1;
        this.f100148i = new ArrayList();
        this.f100149j = new ArrayList();
        this.f100150k = new ArrayList();
        this.f100151l = null;
        this.f100152m = true;
        this.f100140a = str;
    }

    public C13467f5(JSONObject jSONObject) {
        this(jSONObject, -1, null);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x007f A[Catch: Exception -> 0x0049, TryCatch #0 {Exception -> 0x0049, blocks: (B:3:0x003c, B:5:0x0042, B:8:0x004c, B:10:0x0052, B:14:0x0065, B:15:0x0067, B:17:0x007f, B:18:0x0092, B:20:0x00b0, B:21:0x00bf, B:11:0x0057, B:13:0x005d), top: B:25:0x003c }] */
    /* JADX WARN: Code duplicated, block: B:20:0x00b0 A[Catch: Exception -> 0x0049, TryCatch #0 {Exception -> 0x0049, blocks: (B:3:0x003c, B:5:0x0042, B:8:0x004c, B:10:0x0052, B:14:0x0065, B:15:0x0067, B:17:0x007f, B:18:0x0092, B:20:0x00b0, B:21:0x00bf, B:11:0x0057, B:13:0x005d), top: B:25:0x003c }] */
    public C13467f5(JSONObject jSONObject, int i3, JSONObject jSONObject2) {
        String string;
        this.f100140a = null;
        this.f100141b = "";
        this.f100142c = null;
        this.f100143d = "";
        this.f100144e = null;
        this.f100145f = -1;
        this.f100146g = -1;
        this.f100147h = -1;
        ArrayList arrayList = new ArrayList();
        this.f100148i = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f100149j = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        this.f100150k = arrayList3;
        this.f100151l = null;
        this.f100152m = true;
        try {
            if (jSONObject.has(f100128o)) {
                this.f100140a = jSONObject.getString(f100128o);
            }
            if (!jSONObject.has("adMarkup")) {
                string = jSONObject.has(f100131r) ? jSONObject.getJSONObject(f100131r).toString() : string;
                this.f100142c = jSONObject.optJSONObject("adData");
                this.f100143d = jSONObject.optString("price", "0");
                if (jSONObject.has(f100136w)) {
                    JSONObject jSONObject3 = jSONObject.getJSONObject(f100136w);
                    m94601a(jSONObject3, f100137x, arrayList);
                    m94601a(jSONObject3, f100138y, arrayList2);
                    m94601a(jSONObject3, f100139z, arrayList3);
                }
                this.f100151l = new ImpressionData(C13555hj.m95199a(jSONObject2, jSONObject.optJSONObject(C13748d.f101431d)));
                this.f100144e = jSONObject.has(f100132s) ? Integer.valueOf((int) TimeUnit.MILLISECONDS.toSeconds(jSONObject.getLong(f100132s))) : null;
                m94600a(jSONObject.optJSONObject(f100133t), i3);
            }
            string = jSONObject.getString("adMarkup");
            this.f100141b = string;
            this.f100142c = jSONObject.optJSONObject("adData");
            this.f100143d = jSONObject.optString("price", "0");
            if (jSONObject.has(f100136w)) {
                JSONObject jSONObject4 = jSONObject.getJSONObject(f100136w);
                m94601a(jSONObject4, f100137x, arrayList);
                m94601a(jSONObject4, f100138y, arrayList2);
                m94601a(jSONObject4, f100139z, arrayList3);
            }
            this.f100151l = new ImpressionData(C13555hj.m95199a(jSONObject2, jSONObject.optJSONObject(C13748d.f101431d)));
            this.f100144e = jSONObject.has(f100132s) ? Integer.valueOf((int) TimeUnit.MILLISECONDS.toSeconds(jSONObject.getLong(f100132s))) : null;
            m94600a(jSONObject.optJSONObject(f100133t), i3);
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            this.f100152m = false;
            IronLog.INTERNAL.error("exception " + e3.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    private void m94600a(@Nullable JSONObject jSONObject, int i3) {
        this.f100145f = i3;
        this.f100146g = i3;
        this.f100147h = i3;
        if (jSONObject != null) {
            int iOptInt = jSONObject.optInt(f100134u, i3);
            this.f100146g = iOptInt;
            this.f100147h = jSONObject.optInt("price", iOptInt);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m94601a(JSONObject jSONObject, String str, List<String> list) throws JSONException {
        if (jSONObject.has(str)) {
            list.addAll(C13555hj.m95202b(jSONObject.getJSONArray(str)));
        }
    }

    /* JADX INFO: renamed from: a */
    public ImpressionData m94602a(String str) {
        ImpressionData impressionData = this.f100151l;
        if (impressionData == null) {
            return null;
        }
        ImpressionData impressionData2 = new ImpressionData(impressionData);
        impressionData2.replaceMacroForPlacementWithValue(C13748d.f101444q, str);
        return impressionData2;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public JSONObject m94603a() {
        return this.f100142c;
    }

    /* JADX INFO: renamed from: b */
    public List<String> m94604b() {
        return this.f100148i;
    }

    /* JADX INFO: renamed from: c */
    public String m94605c() {
        return this.f100140a;
    }

    /* JADX INFO: renamed from: d */
    public int m94606d() {
        return this.f100145f;
    }

    @Nullable
    /* JADX INFO: renamed from: e */
    public Integer m94607e() {
        return this.f100144e;
    }

    /* JADX INFO: renamed from: f */
    public List<String> m94608f() {
        return this.f100149j;
    }

    /* JADX INFO: renamed from: g */
    public List<String> m94609g() {
        return this.f100150k;
    }

    /* JADX INFO: renamed from: h */
    public String m94610h() {
        return this.f100143d;
    }

    /* JADX INFO: renamed from: i */
    public int m94611i() {
        return this.f100147h;
    }

    /* JADX INFO: renamed from: j */
    public String m94612j() {
        return this.f100141b;
    }

    /* JADX INFO: renamed from: k */
    public int m94613k() {
        return this.f100146g;
    }

    /* JADX INFO: renamed from: l */
    public boolean m94614l() {
        return this.f100152m;
    }
}
