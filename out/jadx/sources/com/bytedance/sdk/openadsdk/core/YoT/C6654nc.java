package com.bytedance.sdk.openadsdk.core.YoT;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.YoT.nc */
/* JADX INFO: loaded from: classes9.dex */
public class C6654nc {
    private final String AlY;

    /* JADX INFO: renamed from: Sg */
    private final URL f66395Sg;
    private final String YFl;

    /* JADX INFO: renamed from: tN */
    private final String f66396tN;

    private C6654nc(String str, String str2, String str3, String str4) throws MalformedURLException {
        this.YFl = str2;
        this.f66395Sg = new URL(str);
        this.f66396tN = str3;
        this.AlY = str4;
    }

    public static C6654nc YFl(String str, String str2, String str3, String str4, String str5) {
        if (CampaignEx.KEY_OMID.equalsIgnoreCase(str) && !TextUtils.isEmpty(str2)) {
            try {
                return new C6654nc(str2, str3, str4, str5);
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public static C6654nc YFl(JSONObject jSONObject) {
        try {
            String strOptString = jSONObject.optString("apiFramework");
            String strOptString2 = jSONObject.optString("javascriptResourceUrl");
            if (CampaignEx.KEY_OMID.equalsIgnoreCase(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                return new C6654nc(strOptString2, jSONObject.optString("vendorKey"), jSONObject.optString("verificationParameters"), jSONObject.optString("verificationNotExecuted"));
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public static Set<C6654nc> YFl(JSONArray jSONArray) {
        HashSet hashSet = new HashSet();
        if (jSONArray == null) {
            return hashSet;
        }
        for (int i3 = 0; i3 < jSONArray.length(); i3++) {
            try {
                hashSet.add(YFl(jSONArray.getJSONObject(i3)));
            } catch (Throwable unused) {
            }
        }
        return hashSet;
    }

    private boolean YFl(Object obj, Object obj2) {
        return Objects.equals(obj, obj2);
    }

    public JSONObject AlY() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("apiFramework", CampaignEx.KEY_OMID);
            jSONObject.put("javascriptResourceUrl", this.f66395Sg.toString());
            if (!TextUtils.isEmpty(this.YFl)) {
                jSONObject.put("vendorKey", this.YFl);
            }
            if (!TextUtils.isEmpty(this.f66396tN)) {
                jSONObject.put("verificationParameters", this.f66396tN);
            }
            if (!TextUtils.isEmpty(this.AlY)) {
                jSONObject.put("verificationNotExecuted", this.AlY);
            }
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: Sg */
    public String m59029Sg() {
        return this.f66396tN;
    }

    public String YFl() {
        return this.YFl;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6654nc)) {
            return false;
        }
        C6654nc c6654nc = (C6654nc) obj;
        if (YFl(this.YFl, c6654nc.YFl) && YFl(this.f66395Sg, c6654nc.f66395Sg) && YFl(this.f66396tN, c6654nc.f66396tN)) {
            return YFl(this.AlY, c6654nc.AlY);
        }
        return false;
    }

    public int hashCode() {
        String str = this.YFl;
        int iHashCode = (((str != null ? str.hashCode() : 0) * 31) + this.f66395Sg.hashCode()) * 31;
        String str2 = this.f66396tN;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.AlY;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    /* JADX INFO: renamed from: tN */
    public URL m59030tN() {
        return this.f66395Sg;
    }
}
