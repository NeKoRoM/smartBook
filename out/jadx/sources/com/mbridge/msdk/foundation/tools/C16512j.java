package com.mbridge.msdk.foundation.tools;

import android.content.Context;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.authoritycontroller.C16313c;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.tools.j */
/* JADX INFO: loaded from: classes11.dex */
public class C16512j extends C16506d {

    /* JADX INFO: renamed from: w */
    public int f123626w;

    /* JADX INFO: renamed from: x */
    public int f123627x;

    public C16512j(Context context) {
        super(context);
        this.f123627x = C16485ab.m112918o();
        this.f123626w = C16485ab.m112900f();
    }

    @Override // com.mbridge.msdk.foundation.tools.C16506d
    /* JADX INFO: renamed from: a */
    public JSONObject mo113126a() {
        JSONObject jSONObjectMo113126a = super.mo113126a();
        try {
            if (C16313c.m112025j().m112027c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("dmt", this.f123627x + "");
                jSONObject.put("dmf", this.f123626w);
            }
        } catch (JSONException e3) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112967b("DomainDeviceInfo", e3.getMessage());
            }
        }
        return jSONObjectMo113126a;
    }
}
