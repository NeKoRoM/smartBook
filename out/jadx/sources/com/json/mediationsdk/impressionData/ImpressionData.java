package com.json.mediationsdk.impressionData;

import com.json.C13582i9;
import com.json.mediationsdk.logger.IronLog;
import java.text.DecimalFormat;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class ImpressionData {
    public static final String IMPRESSION_DATA_KEY_ABTEST = "ab";
    public static final String IMPRESSION_DATA_KEY_AD_FORMAT = "adFormat";
    public static final String IMPRESSION_DATA_KEY_AD_NETWORK = "adNetwork";
    public static final String IMPRESSION_DATA_KEY_AD_UNIT = "adUnit";
    public static final String IMPRESSION_DATA_KEY_AUCTION_ID = "auctionId";
    public static final String IMPRESSION_DATA_KEY_COUNTRY = "country";
    public static final String IMPRESSION_DATA_KEY_ENCRYPTED_CPM = "encryptedCPM";
    public static final String IMPRESSION_DATA_KEY_INSTANCE_ID = "instanceId";
    public static final String IMPRESSION_DATA_KEY_INSTANCE_NAME = "instanceName";
    public static final String IMPRESSION_DATA_KEY_LIFETIME_REVENUE = "lifetimeRevenue";
    public static final String IMPRESSION_DATA_KEY_MEDIATION_AD_UNIT_ID = "mediationAdUnitId";
    public static final String IMPRESSION_DATA_KEY_MEDIATION_AD_UNIT_NAME = "mediationAdUnitName";
    public static final String IMPRESSION_DATA_KEY_PLACEMENT = "placement";
    public static final String IMPRESSION_DATA_KEY_PRECISION = "precision";
    public static final String IMPRESSION_DATA_KEY_REVENUE = "revenue";
    public static final String IMPRESSION_DATA_KEY_SEGMENT_NAME = "segmentName";

    /* JADX INFO: renamed from: a */
    private JSONObject f101717a;

    /* JADX INFO: renamed from: b */
    private String f101718b;

    /* JADX INFO: renamed from: c */
    private String f101719c;

    /* JADX INFO: renamed from: d */
    private String f101720d;

    /* JADX INFO: renamed from: e */
    private String f101721e;

    /* JADX INFO: renamed from: f */
    private String f101722f;

    /* JADX INFO: renamed from: g */
    private String f101723g;

    /* JADX INFO: renamed from: h */
    private String f101724h;

    /* JADX INFO: renamed from: i */
    private String f101725i;

    /* JADX INFO: renamed from: j */
    private String f101726j;

    /* JADX INFO: renamed from: k */
    private String f101727k;

    /* JADX INFO: renamed from: l */
    private String f101728l;

    /* JADX INFO: renamed from: m */
    private String f101729m;

    /* JADX INFO: renamed from: n */
    private Double f101730n;

    /* JADX INFO: renamed from: o */
    private String f101731o;

    /* JADX INFO: renamed from: p */
    private Double f101732p;

    /* JADX INFO: renamed from: q */
    private String f101733q;

    /* JADX INFO: renamed from: r */
    private DecimalFormat f101734r = new DecimalFormat("#.#####");

    public ImpressionData(@NotNull ImpressionData impressionData) {
        this.f101718b = null;
        this.f101719c = null;
        this.f101720d = null;
        this.f101721e = null;
        this.f101722f = null;
        this.f101723g = null;
        this.f101724h = null;
        this.f101725i = null;
        this.f101726j = null;
        this.f101727k = null;
        this.f101728l = null;
        this.f101729m = null;
        this.f101730n = null;
        this.f101731o = null;
        this.f101732p = null;
        this.f101733q = null;
        this.f101717a = impressionData.f101717a;
        this.f101718b = impressionData.f101718b;
        this.f101719c = impressionData.f101719c;
        this.f101720d = impressionData.f101720d;
        this.f101721e = impressionData.f101721e;
        this.f101722f = impressionData.f101722f;
        this.f101723g = impressionData.f101723g;
        this.f101724h = impressionData.f101724h;
        this.f101725i = impressionData.f101725i;
        this.f101726j = impressionData.f101726j;
        this.f101727k = impressionData.f101727k;
        this.f101728l = impressionData.f101728l;
        this.f101729m = impressionData.f101729m;
        this.f101731o = impressionData.f101731o;
        this.f101733q = impressionData.f101733q;
        this.f101732p = impressionData.f101732p;
        this.f101730n = impressionData.f101730n;
    }

    public ImpressionData(JSONObject jSONObject) {
        Double dValueOf = null;
        this.f101718b = null;
        this.f101719c = null;
        this.f101720d = null;
        this.f101721e = null;
        this.f101722f = null;
        this.f101723g = null;
        this.f101724h = null;
        this.f101725i = null;
        this.f101726j = null;
        this.f101727k = null;
        this.f101728l = null;
        this.f101729m = null;
        this.f101730n = null;
        this.f101731o = null;
        this.f101732p = null;
        this.f101733q = null;
        if (jSONObject != null) {
            try {
                this.f101717a = jSONObject;
                this.f101718b = jSONObject.optString("auctionId", null);
                this.f101719c = jSONObject.optString("adUnit", null);
                this.f101720d = jSONObject.optString(IMPRESSION_DATA_KEY_MEDIATION_AD_UNIT_NAME, null);
                this.f101721e = jSONObject.optString("mediationAdUnitId", null);
                this.f101722f = jSONObject.optString(IMPRESSION_DATA_KEY_AD_FORMAT, null);
                this.f101723g = jSONObject.optString(IMPRESSION_DATA_KEY_COUNTRY, null);
                this.f101724h = jSONObject.optString(IMPRESSION_DATA_KEY_ABTEST, null);
                this.f101725i = jSONObject.optString(IMPRESSION_DATA_KEY_SEGMENT_NAME, null);
                this.f101726j = jSONObject.optString("placement", null);
                this.f101727k = jSONObject.optString(IMPRESSION_DATA_KEY_AD_NETWORK, null);
                this.f101728l = jSONObject.optString("instanceName", null);
                this.f101729m = jSONObject.optString("instanceId", null);
                this.f101731o = jSONObject.optString(IMPRESSION_DATA_KEY_PRECISION, null);
                this.f101733q = jSONObject.optString(IMPRESSION_DATA_KEY_ENCRYPTED_CPM, null);
                double dOptDouble = jSONObject.optDouble(IMPRESSION_DATA_KEY_LIFETIME_REVENUE);
                this.f101732p = Double.isNaN(dOptDouble) ? null : Double.valueOf(dOptDouble);
                double dOptDouble2 = jSONObject.optDouble(IMPRESSION_DATA_KEY_REVENUE);
                if (!Double.isNaN(dOptDouble2)) {
                    dValueOf = Double.valueOf(dOptDouble2);
                }
                this.f101730n = dValueOf;
            } catch (Exception e3) {
                C13582i9.m95343d().m95345a(e3);
                IronLog.INTERNAL.error("error parsing impression " + e3.getMessage());
            }
        }
    }

    public String getAb() {
        return this.f101724h;
    }

    public String getAdFormat() {
        return this.f101722f;
    }

    public String getAdNetwork() {
        return this.f101727k;
    }

    @Deprecated
    public String getAdUnit() {
        return this.f101719c;
    }

    public JSONObject getAllData() {
        return this.f101717a;
    }

    public String getAuctionId() {
        return this.f101718b;
    }

    public String getCountry() {
        return this.f101723g;
    }

    public String getEncryptedCPM() {
        return this.f101733q;
    }

    public String getInstanceId() {
        return this.f101729m;
    }

    public String getInstanceName() {
        return this.f101728l;
    }

    @Deprecated
    public Double getLifetimeRevenue() {
        return this.f101732p;
    }

    public String getMediationAdUnitId() {
        return this.f101721e;
    }

    public String getMediationAdUnitName() {
        return this.f101720d;
    }

    public String getPlacement() {
        return this.f101726j;
    }

    public String getPrecision() {
        return this.f101731o;
    }

    public Double getRevenue() {
        return this.f101730n;
    }

    public String getSegmentName() {
        return this.f101725i;
    }

    public void replaceMacroForPlacementWithValue(String str, String str2) {
        String str3 = this.f101726j;
        if (str3 != null) {
            String strReplace = str3.replace(str, str2);
            this.f101726j = strReplace;
            JSONObject jSONObject = this.f101717a;
            if (jSONObject != null) {
                try {
                    jSONObject.put("placement", strReplace);
                } catch (JSONException e3) {
                    C13582i9.m95343d().m95345a(e3);
                    IronLog.INTERNAL.error(e3.toString());
                }
            }
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("auctionId: '");
        sb.append(this.f101718b);
        sb.append('\'');
        sb.append(", adUnit: '");
        sb.append(this.f101719c);
        sb.append('\'');
        sb.append(", mediationAdUnitName: '");
        sb.append(this.f101720d);
        sb.append('\'');
        sb.append(", mediationAdUnitId: '");
        sb.append(this.f101721e);
        sb.append('\'');
        sb.append(", adFormat: '");
        sb.append(this.f101722f);
        sb.append('\'');
        sb.append(", country: '");
        sb.append(this.f101723g);
        sb.append('\'');
        sb.append(", ab: '");
        sb.append(this.f101724h);
        sb.append('\'');
        sb.append(", segmentName: '");
        sb.append(this.f101725i);
        sb.append('\'');
        sb.append(", placement: '");
        sb.append(this.f101726j);
        sb.append('\'');
        sb.append(", adNetwork: '");
        sb.append(this.f101727k);
        sb.append('\'');
        sb.append(", instanceName: '");
        sb.append(this.f101728l);
        sb.append('\'');
        sb.append(", instanceId: '");
        sb.append(this.f101729m);
        sb.append('\'');
        sb.append(", revenue: ");
        Double d3 = this.f101730n;
        sb.append(d3 == null ? null : this.f101734r.format(d3));
        sb.append(", precision: '");
        sb.append(this.f101731o);
        sb.append('\'');
        sb.append(", lifetimeRevenue: ");
        Double d4 = this.f101732p;
        sb.append(d4 != null ? this.f101734r.format(d4) : null);
        sb.append(", encryptedCPM: '");
        sb.append(this.f101733q);
        sb.append('\'');
        return sb.toString();
    }
}
