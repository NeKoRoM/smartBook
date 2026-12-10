package com.applovin.impl;

import android.text.TextUtils;
import android.util.Base64;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.utils.StringUtils;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.UnsupportedEncodingException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.w */
/* JADX INFO: loaded from: classes4.dex */
public class C5225w {

    /* JADX INFO: renamed from: a */
    private final C5018j f59927a;

    /* JADX INFO: renamed from: b */
    private final String f59928b;

    /* JADX INFO: renamed from: com.applovin.impl.w$a */
    /* JADX INFO: loaded from: classes5.dex */
    public enum a {
        UNSPECIFIED("UNSPECIFIED"),
        REGULAR("REGULAR"),
        AD_RESPONSE_JSON("AD_RESPONSE_JSON");


        /* JADX INFO: renamed from: a */
        private final String f59933a;

        a(String str) {
            this.f59933a = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.f59933a;
        }
    }

    public C5225w(String str, C5018j c5018j) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Identifier is empty");
        }
        if (c5018j == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        this.f59928b = str;
        this.f59927a = c5018j;
    }

    /* JADX INFO: renamed from: a */
    private String m53287a(C5097sj c5097sj) {
        for (String str : this.f59927a.m52049c(c5097sj)) {
            if (this.f59928b.startsWith(str)) {
                return str;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m53288a() {
        if (m53290c() != a.AD_RESPONSE_JSON) {
            return null;
        }
        try {
            try {
                JSONObject jSONObject = new JSONObject(new String(Base64.decode(this.f59928b.substring(m53291d().length()), 0), C16907C.UTF8_NAME));
                this.f59927a.m52003I();
                if (C5030n.m52216a()) {
                    this.f59927a.m52003I().m52227a("AdToken", "Decoded token into ad response: " + jSONObject);
                }
                return jSONObject;
            } catch (JSONException e3) {
                this.f59927a.m52003I();
                if (C5030n.m52216a()) {
                    this.f59927a.m52003I().m52228a("AdToken", "Unable to decode token '" + this.f59928b + "' into JSON", e3);
                }
                this.f59927a.m51997D().m49517a("AdToken", "decodeFullAdResponseStr", e3);
                return null;
            }
        } catch (UnsupportedEncodingException e4) {
            this.f59927a.m52003I();
            if (C5030n.m52216a()) {
                this.f59927a.m52003I().m52228a("AdToken", "Unable to process ad response from token '" + this.f59928b + "'", e4);
            }
            this.f59927a.m51997D().m49517a("AdToken", "decodeFullAdResponse", e4);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public String m53289b() {
        return this.f59928b;
    }

    /* JADX INFO: renamed from: c */
    public a m53290c() {
        if (m53287a(C5097sj.f59095y0) != null) {
            return a.REGULAR;
        }
        return m53287a(C5097sj.f59103z0) != null ? a.AD_RESPONSE_JSON : a.UNSPECIFIED;
    }

    /* JADX INFO: renamed from: d */
    public String m53291d() {
        String strM53287a = m53287a(C5097sj.f59095y0);
        if (!TextUtils.isEmpty(strM53287a)) {
            return strM53287a;
        }
        String strM53287a2 = m53287a(C5097sj.f59103z0);
        if (TextUtils.isEmpty(strM53287a2)) {
            return null;
        }
        return strM53287a2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5225w)) {
            return false;
        }
        String str = this.f59928b;
        String str2 = ((C5225w) obj).f59928b;
        if (str != null) {
            return str.equals(str2);
        }
        return str2 == null;
    }

    public int hashCode() {
        String str = this.f59928b;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "AdToken{id=" + StringUtils.prefixToIndex(32, this.f59928b) + ", type=" + m53290c() + '}';
    }
}
