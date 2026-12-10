package com.applovin.impl;

import android.net.Uri;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.dq */
/* JADX INFO: loaded from: classes13.dex */
public class C4298dq implements InterfaceC4437hh {

    /* JADX INFO: renamed from: a */
    private int f54037a;

    /* JADX INFO: renamed from: b */
    private int f54038b;

    /* JADX INFO: renamed from: c */
    private Uri f54039c;

    /* JADX INFO: renamed from: d */
    private C4483iq f54040d;

    /* JADX INFO: renamed from: f */
    private final Set f54041f = new HashSet();

    /* JADX INFO: renamed from: g */
    private final Map f54042g = new HashMap();

    private C4298dq() {
    }

    /* JADX INFO: renamed from: a */
    public static C4298dq m47386a(C4337es c4337es, C4298dq c4298dq, AbstractC4335eq abstractC4335eq, C5018j c5018j) {
        C4337es c4337esM47707c;
        if (c4337es == null) {
            throw new IllegalArgumentException("No node specified.");
        }
        if (c5018j == null) {
            throw new IllegalArgumentException("No sdk specified.");
        }
        if (c4298dq == null) {
            try {
                c4298dq = new C4298dq();
            } catch (Throwable th) {
                c5018j.m52003I();
                if (C5030n.m52216a()) {
                    c5018j.m52003I().m52228a("VastCompanionAd", "Error occurred while initializing", th);
                }
                c5018j.m51997D().m49519a("VastCompanionAd", th);
                return null;
            }
        }
        if (c4298dq.f54037a == 0 && c4298dq.f54038b == 0) {
            int i3 = StringUtils.parseInt((String) c4337es.m47704a().get("width"));
            int i4 = StringUtils.parseInt((String) c4337es.m47704a().get("height"));
            if (i3 > 0 && i4 > 0) {
                c4298dq.f54037a = i3;
                c4298dq.f54038b = i4;
            }
        }
        c4298dq.f54040d = C4483iq.m48866a(c4337es, c4298dq.f54040d, c5018j);
        if (c4298dq.f54039c == null && (c4337esM47707c = c4337es.m47707c("CompanionClickThrough")) != null) {
            String strM47709d = c4337esM47707c.m47709d();
            if (StringUtils.isValidString(strM47709d)) {
                c4298dq.f54039c = Uri.parse(strM47709d);
            }
        }
        AbstractC4731mq.m50173a(c4337es.m47703a("CompanionClickTracking"), c4298dq.f54041f, abstractC4335eq, c5018j);
        AbstractC4731mq.m50172a(c4337es, c4298dq.f54042g, abstractC4335eq, c5018j);
        return c4298dq;
    }

    /* JADX INFO: renamed from: a */
    public static C4298dq m47387a(JSONObject jSONObject, C5018j c5018j) {
        if (jSONObject == null) {
            return null;
        }
        int i3 = JsonUtils.getInt(jSONObject, "width", 0);
        int i4 = JsonUtils.getInt(jSONObject, "height", 0);
        String string = JsonUtils.getString(jSONObject, "destination_uri", null);
        Uri uri = StringUtils.isValidString(string) ? Uri.parse(string) : null;
        C4483iq c4483iqM48867a = C4483iq.m48867a(JsonUtils.getJSONObject(jSONObject, "non_video_resource", (JSONObject) null), c5018j);
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, "click_trackers", new JSONArray());
        HashSet hashSet = new HashSet();
        for (int i5 = 0; i5 < jSONArray.length(); i5++) {
            C4556kq c4556kqM49331a = C4556kq.m49331a(JsonUtils.getJSONObject(jSONArray, i5, (JSONObject) null), c5018j);
            if (c4556kqM49331a != null) {
                hashSet.add(c4556kqM49331a);
            }
        }
        C4298dq c4298dq = new C4298dq();
        c4298dq.f54037a = i3;
        c4298dq.f54038b = i4;
        c4298dq.f54039c = uri;
        c4298dq.f54040d = c4483iqM48867a;
        c4298dq.f54041f.addAll(hashSet);
        return c4298dq;
    }

    @Override // com.applovin.impl.InterfaceC4437hh
    /* JADX INFO: renamed from: a */
    public JSONObject mo46259a() {
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putInt(jSONObject, "width", this.f54037a);
        JsonUtils.putInt(jSONObject, "height", this.f54038b);
        Uri uri = this.f54039c;
        JsonUtils.putString(jSONObject, "destination_uri", uri == null ? null : uri.toString());
        C4483iq c4483iq = this.f54040d;
        JsonUtils.putJSONObject(jSONObject, "non_video_resource", c4483iq != null ? c4483iq.mo46259a() : null);
        JSONArray jSONArray = new JSONArray();
        Iterator it = this.f54041f.iterator();
        while (it.hasNext()) {
            jSONArray.put(((C4556kq) it.next()).mo46259a());
        }
        JsonUtils.putJsonArray(jSONObject, "click_trackers", jSONArray);
        return jSONObject;
    }

    /* JADX INFO: renamed from: b */
    public Set m47388b() {
        return this.f54041f;
    }

    /* JADX INFO: renamed from: c */
    public Uri m47389c() {
        return this.f54039c;
    }

    /* JADX INFO: renamed from: d */
    public Map m47390d() {
        return this.f54042g;
    }

    /* JADX INFO: renamed from: e */
    public C4483iq m47391e() {
        return this.f54040d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4298dq)) {
            return false;
        }
        C4298dq c4298dq = (C4298dq) obj;
        if (this.f54037a != c4298dq.f54037a || this.f54038b != c4298dq.f54038b) {
            return false;
        }
        Uri uri = this.f54039c;
        if (uri == null ? c4298dq.f54039c != null : !uri.equals(c4298dq.f54039c)) {
            return false;
        }
        C4483iq c4483iq = this.f54040d;
        if (c4483iq == null ? c4298dq.f54040d != null : !c4483iq.equals(c4298dq.f54040d)) {
            return false;
        }
        Set set = this.f54041f;
        if (set == null ? c4298dq.f54041f != null : !set.equals(c4298dq.f54041f)) {
            return false;
        }
        Map map = this.f54042g;
        Map map2 = c4298dq.f54042g;
        if (map != null) {
            return map.equals(map2);
        }
        return map2 == null;
    }

    public int hashCode() {
        int i3 = ((this.f54037a * 31) + this.f54038b) * 31;
        Uri uri = this.f54039c;
        int iHashCode = (i3 + (uri != null ? uri.hashCode() : 0)) * 31;
        C4483iq c4483iq = this.f54040d;
        int iHashCode2 = (iHashCode + (c4483iq != null ? c4483iq.hashCode() : 0)) * 31;
        Set set = this.f54041f;
        int iHashCode3 = (iHashCode2 + (set != null ? set.hashCode() : 0)) * 31;
        Map map = this.f54042g;
        return iHashCode3 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        return "VastCompanionAd{width=" + this.f54037a + ", height=" + this.f54038b + ", destinationUri=" + this.f54039c + ", nonVideoResource=" + this.f54040d + ", clickTrackers=" + this.f54041f + ", eventTrackers=" + this.f54042g + '}';
    }
}
