package com.iab.omid.library.applovin.adsession;

import com.iab.omid.library.applovin.utils.C12651c;
import com.iab.omid.library.applovin.utils.C12655g;
import java.net.URL;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public final class VerificationScriptResource {
    private final URL resourceUrl;
    private final String vendorKey;
    private final String verificationParameters;

    private VerificationScriptResource(String str, URL url, String str2) {
        this.vendorKey = str;
        this.resourceUrl = url;
        this.verificationParameters = str2;
    }

    public static VerificationScriptResource createVerificationScriptResourceWithParameters(String str, URL url, String str2) {
        C12655g.m89375a(str, "VendorKey is null or empty");
        C12655g.m89373a(url, "ResourceURL is null");
        C12655g.m89375a(str2, "VerificationParameters is null or empty");
        return new VerificationScriptResource(str, url, str2);
    }

    public static VerificationScriptResource createVerificationScriptResourceWithoutParameters(URL url) {
        C12655g.m89373a(url, "ResourceURL is null");
        return new VerificationScriptResource(null, url, null);
    }

    public URL getResourceUrl() {
        return this.resourceUrl;
    }

    public String getVendorKey() {
        return this.vendorKey;
    }

    public String getVerificationParameters() {
        return this.verificationParameters;
    }

    public JSONObject toJsonObject() {
        JSONObject jSONObject = new JSONObject();
        C12651c.m89349a(jSONObject, "vendorKey", this.vendorKey);
        C12651c.m89349a(jSONObject, "resourceUrl", this.resourceUrl.toString());
        C12651c.m89349a(jSONObject, "verificationParameters", this.verificationParameters);
        return jSONObject;
    }
}
