package com.applovin.impl;

import android.net.Uri;
import android.webkit.URLUtil;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.iq */
/* JADX INFO: loaded from: classes4.dex */
public class C4483iq implements InterfaceC4437hh {

    /* JADX INFO: renamed from: a */
    private a f55291a;

    /* JADX INFO: renamed from: b */
    private Uri f55292b;

    /* JADX INFO: renamed from: c */
    private String f55293c;

    /* JADX INFO: renamed from: com.applovin.impl.iq$a */
    /* JADX INFO: loaded from: classes10.dex */
    public enum a {
        UNSPECIFIED,
        STATIC,
        IFRAME,
        HTML
    }

    private C4483iq() {
    }

    /* JADX INFO: renamed from: a */
    static C4483iq m48866a(C4337es c4337es, C4483iq c4483iq, C5018j c5018j) {
        if (c4337es == null) {
            throw new IllegalArgumentException("No node specified.");
        }
        if (c5018j == null) {
            throw new IllegalArgumentException("No sdk specified.");
        }
        if (c4483iq == null) {
            try {
                c4483iq = new C4483iq();
            } catch (Throwable th) {
                c5018j.m52003I();
                if (C5030n.m52216a()) {
                    c5018j.m52003I().m52228a("VastNonVideoResource", "Error occurred while initializing", th);
                }
                c5018j.m51997D().m49519a("VastNonVideoResource", th);
                return null;
            }
        }
        if (c4483iq.f55292b == null && !StringUtils.isValidString(c4483iq.f55293c)) {
            String strM48868a = m48868a(c4337es, "StaticResource");
            if (URLUtil.isValidUrl(strM48868a)) {
                c4483iq.f55292b = Uri.parse(strM48868a);
                c4483iq.f55291a = a.STATIC;
                return c4483iq;
            }
            String strM48868a2 = m48868a(c4337es, "IFrameResource");
            if (StringUtils.isValidString(strM48868a2)) {
                c4483iq.f55291a = a.IFRAME;
                if (URLUtil.isValidUrl(strM48868a2)) {
                    c4483iq.f55292b = Uri.parse(strM48868a2);
                } else {
                    c4483iq.f55293c = strM48868a2;
                }
                return c4483iq;
            }
            String strM48868a3 = m48868a(c4337es, "HTMLResource");
            if (StringUtils.isValidString(strM48868a3)) {
                c4483iq.f55291a = a.HTML;
                if (URLUtil.isValidUrl(strM48868a3)) {
                    c4483iq.f55292b = Uri.parse(strM48868a3);
                } else {
                    c4483iq.f55293c = strM48868a3;
                }
            }
        }
        return c4483iq;
    }

    /* JADX INFO: renamed from: a */
    public static C4483iq m48867a(JSONObject jSONObject, C5018j c5018j) {
        if (jSONObject == null) {
            return null;
        }
        String string = JsonUtils.getString(jSONObject, "type", null);
        a aVarValueOf = string == null ? null : a.valueOf(string);
        String string2 = JsonUtils.getString(jSONObject, "resource_uri", null);
        Uri uri = StringUtils.isValidString(string2) ? Uri.parse(string2) : null;
        C4483iq c4483iq = new C4483iq();
        c4483iq.f55291a = aVarValueOf;
        c4483iq.f55292b = uri;
        c4483iq.f55293c = JsonUtils.getString(jSONObject, "resource_contents", null);
        return c4483iq;
    }

    /* JADX INFO: renamed from: a */
    private static String m48868a(C4337es c4337es, String str) {
        C4337es c4337esM47707c = c4337es.m47707c(str);
        if (c4337esM47707c != null) {
            return c4337esM47707c.m47709d();
        }
        return null;
    }

    @Override // com.applovin.impl.InterfaceC4437hh
    /* JADX INFO: renamed from: a */
    public JSONObject mo46259a() {
        JSONObject jSONObject = new JSONObject();
        a aVar = this.f55291a;
        JsonUtils.putString(jSONObject, "type", aVar == null ? null : aVar.toString());
        Uri uri = this.f55292b;
        JsonUtils.putString(jSONObject, "resource_uri", uri != null ? uri.toString() : null);
        JsonUtils.putString(jSONObject, "resource_contents", this.f55293c);
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public void m48869a(Uri uri) {
        this.f55292b = uri;
    }

    /* JADX INFO: renamed from: a */
    public void m48870a(String str) {
        this.f55293c = str;
    }

    /* JADX INFO: renamed from: b */
    public String m48871b() {
        return this.f55293c;
    }

    /* JADX INFO: renamed from: c */
    public Uri m48872c() {
        return this.f55292b;
    }

    /* JADX INFO: renamed from: d */
    public a m48873d() {
        return this.f55291a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4483iq)) {
            return false;
        }
        C4483iq c4483iq = (C4483iq) obj;
        if (this.f55291a != c4483iq.f55291a) {
            return false;
        }
        Uri uri = this.f55292b;
        if (uri == null ? c4483iq.f55292b != null : !uri.equals(c4483iq.f55292b)) {
            return false;
        }
        String str = this.f55293c;
        String str2 = c4483iq.f55293c;
        if (str != null) {
            return str.equals(str2);
        }
        return str2 == null;
    }

    public int hashCode() {
        a aVar = this.f55291a;
        int iHashCode = (aVar != null ? aVar.hashCode() : 0) * 31;
        Uri uri = this.f55292b;
        int iHashCode2 = (iHashCode + (uri != null ? uri.hashCode() : 0)) * 31;
        String str = this.f55293c;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "VastNonVideoResource{type=" + this.f55291a + ", resourceUri=" + this.f55292b + ", resourceContents='" + this.f55293c + "'}";
    }
}
