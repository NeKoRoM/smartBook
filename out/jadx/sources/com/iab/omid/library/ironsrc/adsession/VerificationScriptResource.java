package com.iab.omid.library.ironsrc.adsession;

import com.iab.omid.library.ironsrc.utils.C12786c;
import com.iab.omid.library.ironsrc.utils.C12790g;
import java.net.URL;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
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
        C12790g.m90056a(str, "VendorKey is null or empty");
        C12790g.m90054a(url, "ResourceURL is null");
        C12790g.m90056a(str2, "VerificationParameters is null or empty");
        return new VerificationScriptResource(str, url, str2);
    }

    public static VerificationScriptResource createVerificationScriptResourceWithoutParameters(URL url) {
        C12790g.m90054a(url, "ResourceURL is null");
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
        C12786c.m90031a(jSONObject, "vendorKey", this.vendorKey);
        C12786c.m90031a(jSONObject, "resourceUrl", this.resourceUrl.toString());
        C12786c.m90031a(jSONObject, "verificationParameters", this.verificationParameters);
        return jSONObject;
    }
}
