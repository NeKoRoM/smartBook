package com.mbridge.msdk.mbbanner.common.p280f;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.foundation.entity.AbstractC16378b;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.same.net.C16423c;
import com.mbridge.msdk.foundation.same.net.C16425d;
import com.mbridge.msdk.foundation.same.net.p261a.C16420a;
import com.mbridge.msdk.foundation.same.net.p265e.C16428a;
import com.mbridge.msdk.foundation.same.p259f.C16416a;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.tracker.network.C17152h;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.mbbanner.common.f.a */
/* JADX INFO: loaded from: classes11.dex */
public abstract class AbstractC16573a extends C16423c<JSONObject> {

    /* JADX INFO: renamed from: a */
    private static final String f123954a = "a";

    /* JADX INFO: renamed from: b */
    private String f123955b = "";

    /* JADX INFO: renamed from: a */
    public abstract void mo113324a(int i3, String str);

    /* JADX INFO: renamed from: a */
    public abstract void mo113325a(CampaignUnit campaignUnit);

    /* JADX INFO: renamed from: a */
    public final void m113404a(String str) {
        this.f123955b = str;
    }

    @Override // com.mbridge.msdk.foundation.same.net.C16423c, com.mbridge.msdk.foundation.same.net.InterfaceC16421b
    public void onError(C16420a c16420a) {
        C16489af.m112969c(f123954a, "onFailed errorCode = " + c16420a.f123200a);
        mo113324a(c16420a.f123200a, C16428a.m112577a(c16420a));
    }

    @Override // com.mbridge.msdk.foundation.same.net.C16423c, com.mbridge.msdk.foundation.same.net.InterfaceC16421b
    public void onSuccess(C16425d<JSONObject> c16425d) {
        super.onSuccess(c16425d);
        List<C17152h> list = c16425d.f123206b.f123209b;
        final JSONObject jSONObject = c16425d.f123207c;
        C16489af.m112969c(f123954a, "parseLoad content = " + jSONObject);
        final int iOptInt = jSONObject.optInt("status");
        if (1 != iOptInt) {
            mo113324a(iOptInt, jSONObject.optString(NotificationCompat.CATEGORY_MESSAGE));
            return;
        }
        calcRequestTime(System.currentTimeMillis());
        final String strOptString = jSONObject.optString("version");
        C16416a.m112553b().execute(new Runnable() { // from class: com.mbridge.msdk.mbbanner.common.f.a.1
            @Override // java.lang.Runnable
            public final void run() {
                final CampaignUnit v5CampaignUnit = "v5".equals(strOptString) ? AbstractC16378b.parseV5CampaignUnit(jSONObject.optJSONObject("data"), AbstractC16573a.this.f123955b) : AbstractC16378b.parseCampaignUnit(jSONObject.optJSONObject("data"), AbstractC16573a.this.f123955b);
                C16416a.m112554c().post(new Runnable() { // from class: com.mbridge.msdk.mbbanner.common.f.a.1.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        CampaignUnit campaignUnit = v5CampaignUnit;
                        if (campaignUnit != null && campaignUnit.getAds() != null && v5CampaignUnit.getAds().size() > 0) {
                            AbstractC16573a.this.mo113325a(v5CampaignUnit);
                            if (!TextUtils.isEmpty(AbstractC16573a.this.f123955b)) {
                                AbstractC16573a.this.saveHbState(1);
                            }
                            AbstractC16573a.this.saveRequestTime(v5CampaignUnit.getAds().size());
                            return;
                        }
                        CampaignUnit campaignUnit2 = v5CampaignUnit;
                        String msg = campaignUnit2 != null ? campaignUnit2.getMsg() : null;
                        if (TextUtils.isEmpty(msg)) {
                            msg = jSONObject.optString(NotificationCompat.CATEGORY_MESSAGE);
                        }
                        AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                        AbstractC16573a.this.mo113324a(iOptInt, msg);
                    }
                });
            }
        });
    }
}
