package com.json;

import androidx.annotation.Nullable;
import com.json.mediationsdk.logger.IronLog;
import com.json.sdk.utils.SDKUtils;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.ni */
/* JADX INFO: loaded from: classes2.dex */
public class C13839ni {

    /* JADX INFO: renamed from: a */
    private String f102310a;

    /* JADX INFO: renamed from: e */
    private String f102314e;

    /* JADX INFO: renamed from: f */
    private Map<String, String> f102315f;

    /* JADX INFO: renamed from: g */
    private final InterfaceC13294an f102316g;

    /* JADX INFO: renamed from: h */
    private boolean f102317h;

    /* JADX INFO: renamed from: b */
    private boolean f102311b = false;

    /* JADX INFO: renamed from: c */
    private boolean f102312c = false;

    /* JADX INFO: renamed from: d */
    private C13551hf f102313d = null;

    /* JADX INFO: renamed from: i */
    protected boolean f102318i = false;

    /* JADX INFO: renamed from: j */
    protected String f102319j = null;

    public C13839ni(String str, InterfaceC13294an interfaceC13294an) throws NullPointerException {
        this.f102310a = SDKUtils.requireNonEmptyOrNull(str, "Instance name can't be null");
        this.f102316g = (InterfaceC13294an) SDKUtils.requireNonNull(interfaceC13294an, "AdListener name can't be null");
    }

    /* JADX INFO: renamed from: a */
    public C13802mi m97104a() {
        return new C13802mi(m97111b(), this.f102310a, this.f102311b, this.f102312c, this.f102317h, this.f102318i, this.f102319j, this.f102315f, this.f102316g, this.f102313d);
    }

    /* JADX INFO: renamed from: a */
    public C13839ni m97105a(C13551hf c13551hf) {
        this.f102313d = c13551hf;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C13839ni m97106a(String str) {
        this.f102314e = str;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C13839ni m97107a(Map<String, String> map) {
        this.f102315f = map;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C13839ni m97108a(boolean z2) {
        this.f102312c = z2;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public C13839ni m97109b(@Nullable String str) {
        this.f102319j = str;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public C13839ni m97110b(boolean z2) {
        this.f102318i = z2;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public String m97111b() {
        String str = this.f102314e;
        if (str != null) {
            return str;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", this.f102310a);
            jSONObject.put("rewarded", this.f102311b);
        } catch (JSONException e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
        }
        return (this.f102312c || this.f102317h) ? C14254xi.m98944a() : C14254xi.m98946a(jSONObject);
    }

    /* JADX INFO: renamed from: c */
    public C13839ni m97112c() {
        this.f102311b = true;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public C13839ni m97113c(boolean z2) {
        this.f102317h = z2;
        return this;
    }
}
