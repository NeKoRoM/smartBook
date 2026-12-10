package com.applovin.impl;

import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinErrorCodes;
import com.mbridge.msdk.foundation.entity.AbstractC16378b;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.um */
/* JADX INFO: loaded from: classes7.dex */
public class C5174um extends AbstractRunnableC5321yl implements InterfaceC4870qb {

    /* JADX INFO: renamed from: h */
    private final JSONObject f59694h;

    /* JADX INFO: renamed from: i */
    private final C4420h0 f59695i;

    /* JADX INFO: renamed from: j */
    private final AppLovinAdLoadListener f59696j;

    /* JADX INFO: renamed from: k */
    private final boolean f59697k;

    public C5174um(JSONObject jSONObject, C4420h0 c4420h0, AppLovinAdLoadListener appLovinAdLoadListener, C5018j c5018j) {
        this(jSONObject, c4420h0, false, appLovinAdLoadListener, c5018j);
    }

    public C5174um(JSONObject jSONObject, C4420h0 c4420h0, boolean z2, AppLovinAdLoadListener appLovinAdLoadListener, C5018j c5018j) {
        super("TaskProcessAdResponse", c5018j);
        if (jSONObject == null) {
            throw new IllegalArgumentException("No response specified");
        }
        if (c4420h0 == null) {
            throw new IllegalArgumentException("No zone specified");
        }
        this.f59694h = jSONObject;
        this.f59695i = c4420h0;
        this.f59696j = appLovinAdLoadListener;
        this.f59697k = z2;
    }

    /* JADX INFO: renamed from: a */
    private void m53016a(JSONObject jSONObject) {
        String string = JsonUtils.getString(jSONObject, "type", "undefined");
        if ("applovin".equalsIgnoreCase(string)) {
            if (C5030n.m52216a()) {
                this.f60698c.m52227a(this.f60697b, "Starting task for AppLovin ad...");
            }
            this.f60696a.m52066i0().m52697a(new C4220bn(jSONObject, this.f59694h, this, this.f60696a));
            return;
        }
        if ("vast".equalsIgnoreCase(string)) {
            if (C5030n.m52216a()) {
                this.f60698c.m52227a(this.f60697b, "Starting task for VAST ad...");
            }
            this.f60696a.m52066i0().m52697a(AbstractC5359zm.m54516a(jSONObject, this.f59694h, this, this.f60696a));
            return;
        }
        if ("js_tag".equalsIgnoreCase(string)) {
            if (C5030n.m52216a()) {
                this.f60698c.m52227a(this.f60697b, "Starting task for JS tag ad...");
            }
            this.f60696a.m52066i0().m52697a(new C5211vm(jSONObject, this.f59694h, this, this.f60696a));
            return;
        }
        if (C5030n.m52216a()) {
            this.f60698c.m52230b(this.f60697b, "Unable to process ad of unknown type: " + string);
        }
        failedToReceiveAdV2(new AppLovinError(AppLovinErrorCodes.INVALID_RESPONSE, "Unknown ad type: " + string));
    }

    @Override // com.applovin.sdk.AppLovinAdLoadListener
    public void adReceived(AppLovinAd appLovinAd) {
    }

    @Override // com.applovin.sdk.AppLovinAdLoadListener
    public void failedToReceiveAd(int i3) {
        failedToReceiveAdV2(new AppLovinError(i3, ""));
    }

    @Override // com.applovin.impl.InterfaceC4870qb
    public void failedToReceiveAdV2(AppLovinError appLovinError) {
        AppLovinAdLoadListener appLovinAdLoadListener = this.f59696j;
        if (appLovinAdLoadListener == null) {
            return;
        }
        if (appLovinAdLoadListener instanceof InterfaceC4870qb) {
            ((InterfaceC4870qb) appLovinAdLoadListener).failedToReceiveAdV2(appLovinError);
        } else {
            appLovinAdLoadListener.failedToReceiveAd(appLovinError.getCode());
        }
        if (this.f59697k) {
            return;
        }
        this.f60696a.m51997D().m49504a(C4540ka.f55770j, this.f59695i, appLovinError);
    }

    @Override // java.lang.Runnable
    public void run() {
        JSONArray jSONArray = JsonUtils.getJSONArray(this.f59694h, AbstractC16378b.JSON_KEY_ADS, new JSONArray());
        if (jSONArray.length() > 0) {
            if (C5030n.m52216a()) {
                this.f60698c.m52227a(this.f60697b, "Processing ad...");
            }
            m53016a(JsonUtils.getJSONObject(jSONArray, 0, new JSONObject()));
        } else {
            if (C5030n.m52216a()) {
                this.f60698c.m52234k(this.f60697b, "No ads were returned from the server");
            }
            AbstractC5325yp.m54228a(this.f59695i.m48378e(), this.f59695i.m48377d(), this.f59694h, this.f60696a);
            failedToReceiveAdV2(AppLovinError.NO_FILL);
        }
    }
}
