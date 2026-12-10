package com.iab.omid.library.mmadbridge.adsession;

import com.iab.omid.library.mmadbridge.utils.C12836c;
import com.iab.omid.library.mmadbridge.utils.C12840g;
import java.net.URL;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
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
        C12840g.m90304a(str, "VendorKey is null or empty");
        C12840g.m90302a(url, "ResourceURL is null");
        C12840g.m90304a(str2, "VerificationParameters is null or empty");
        return new VerificationScriptResource(str, url, str2);
    }

    public static VerificationScriptResource createVerificationScriptResourceWithoutParameters(URL url) {
        C12840g.m90302a(url, "ResourceURL is null");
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
        C12836c.m90277a(jSONObject, "vendorKey", this.vendorKey);
        C12836c.m90277a(jSONObject, "resourceUrl", this.resourceUrl.toString());
        C12836c.m90277a(jSONObject, "verificationParameters", this.verificationParameters);
        return jSONObject;
    }
}
