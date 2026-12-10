package com.mbridge.msdk.video.signal.p338a;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.json.C14170v8;
import com.mbridge.msdk.click.C16185a;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.C16393a;
import com.mbridge.msdk.foundation.tools.C16511i;
import com.mbridge.msdk.video.module.p336b.C17383b;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.video.signal.a.l */
/* JADX INFO: loaded from: classes10.dex */
public class C17398l extends C17390d {

    /* JADX INFO: renamed from: o */
    public boolean f126726o = true;

    /* JADX INFO: renamed from: q */
    private C16185a m115593q() {
        if (this.f126696l == null) {
            this.f126696l = new C16185a(C16315c.m112030m().m111984c(), this.f126694j);
        }
        return this.f126696l;
    }

    /* JADX INFO: renamed from: a */
    public final void m115594a(CampaignEx campaignEx, Context context) {
        String queryParameter;
        try {
            queryParameter = Uri.parse(campaignEx.getNoticeUrl()).getQueryParameter(C16393a.f123089m);
        } catch (Throwable unused) {
        }
        this.f126697m.mo115027a((!TextUtils.isEmpty(queryParameter) ? Integer.parseInt(queryParameter) : 0) == 2);
        m115593q().m111558a(this.f126697m);
        m115593q().m111555a(campaignEx);
        C17383b.m115511d(C16315c.m112030m().m111984c(), campaignEx);
    }

    /* JADX INFO: renamed from: a */
    public final void m115595a(JSONObject jSONObject) {
        try {
            jSONObject.put(C14170v8.h.f104137G, new C16511i(C16315c.m112030m().m111984c()).mo113126a());
        } catch (JSONException e3) {
            throw new RuntimeException(e3);
        }
    }
}
