package com.mbridge.msdk.reward.p312d;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.foundation.entity.AbstractC16378b;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.p249c.C16308a;
import com.mbridge.msdk.foundation.p249c.C16309b;
import com.mbridge.msdk.foundation.same.net.C16423c;
import com.mbridge.msdk.foundation.same.net.C16425d;
import com.mbridge.msdk.foundation.same.net.p261a.C16420a;
import com.mbridge.msdk.foundation.same.net.p264d.C16426a;
import com.mbridge.msdk.foundation.same.net.p265e.C16428a;
import com.mbridge.msdk.foundation.same.p259f.C16416a;
import com.mbridge.msdk.foundation.same.report.p270d.C16456c;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.out.Frame;
import com.mbridge.msdk.tracker.network.C17152h;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.reward.d.c */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC17055c extends C16423c<JSONObject> {

    /* JADX INFO: renamed from: a */
    private static final String f125392a = "c";

    /* JADX INFO: renamed from: b */
    private int f125393b;

    /* JADX INFO: renamed from: c */
    private String f125394c;

    /* JADX INFO: renamed from: d */
    private C16456c f125395d;

    /* JADX INFO: renamed from: a */
    private void m114492a(List<C17152h> list, JSONObject jSONObject, int i3, C16456c c16456c) {
        String strM114673b = "";
        if (list != null && list.size() > 0) {
            for (C17152h c17152h : list) {
                if (c17152h != null) {
                    String strM114672a = c17152h.m114672a();
                    if (!TextUtils.isEmpty(strM114672a) && strM114672a.equals("data_res_type")) {
                        strM114673b = c17152h.m114673b();
                    }
                }
            }
        }
        String strM111952b = "errorCode: 3507 errorMessage: data load failed, errorMsg is " + jSONObject.optString(NotificationCompat.CATEGORY_MESSAGE);
        if (TextUtils.isEmpty(strM114673b) || !strM114673b.equals("1")) {
            C16309b c16309bM111942b = i3 == -1 ? C16308a.m111942b(880017, strM111952b) : C16308a.m111942b(880003, strM111952b);
            if (c16456c != null) {
                c16456c.m112683a(c16309bM111942b);
                c16456c.m112695b(false);
                if (TextUtils.isEmpty(strM111952b)) {
                    strM111952b = c16309bM111942b.m111952b();
                }
            }
            mo114490b(i3, strM111952b, c16456c);
            return;
        }
        C16309b c16309bM111942b2 = C16308a.m111942b(880018, strM111952b);
        if (c16456c != null) {
            c16456c.m112683a(c16309bM111942b2);
            c16456c.m112695b(true);
            if (TextUtils.isEmpty(strM111952b)) {
                strM111952b = c16309bM111942b2.m111952b();
            }
        }
        mo114490b(i3, strM111952b, c16456c);
    }

    /* JADX INFO: renamed from: a */
    public final void m114494a(C16456c c16456c) {
        this.f125395d = c16456c;
    }

    /* JADX INFO: renamed from: a */
    public final void m114495a(String str) {
        this.f125394c = str;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo114488a(List<Frame> list);

    /* JADX INFO: renamed from: a */
    public abstract void mo114489a(List<C17152h> list, CampaignUnit campaignUnit);

    /* JADX INFO: renamed from: b */
    public abstract void mo114490b(int i3, String str, C16456c c16456c);

    @Override // com.mbridge.msdk.foundation.same.net.C16423c, com.mbridge.msdk.foundation.same.net.InterfaceC16421b
    public void onError(C16420a c16420a) {
        C16489af.m112967b(f125392a, "errorCode = " + c16420a.f123200a);
        C16309b c16309b = new C16309b(c16420a.f123200a, C16428a.m112577a(c16420a));
        c16309b.m111948a("campaign_request_error", c16420a);
        c16309b.m111962f(c16420a.f123201b);
        this.f125395d.m112683a(c16309b);
        mo114490b(c16420a.f123200a, C16428a.m112577a(c16420a), this.f125395d);
    }

    @Override // com.mbridge.msdk.foundation.same.net.C16423c
    public void onPreExecute() {
        super.onPreExecute();
    }

    @Override // com.mbridge.msdk.foundation.same.net.C16423c, com.mbridge.msdk.foundation.same.net.InterfaceC16421b
    public void onSuccess(C16425d<JSONObject> c16425d) {
        C16426a c16426a;
        super.onSuccess(c16425d);
        if (c16425d == null || (c16426a = c16425d.f123206b) == null) {
            return;
        }
        int i3 = this.f125393b;
        if (i3 == 0) {
            final List<C17152h> list = c16426a.f123209b;
            final JSONObject jSONObject = c16425d.f123207c;
            final int iOptInt = jSONObject.optInt("status");
            if (1 != iOptInt) {
                m114492a(list, jSONObject, iOptInt, this.f125395d);
                return;
            }
            calcRequestTime(System.currentTimeMillis());
            final String strOptString = jSONObject.optString("version");
            C16416a.m112553b().execute(new Runnable() { // from class: com.mbridge.msdk.reward.d.c.1
                @Override // java.lang.Runnable
                public final void run() {
                    final CampaignUnit v5CampaignUnit = "v5".equals(strOptString) ? AbstractC16378b.parseV5CampaignUnit(jSONObject.optJSONObject("data"), AbstractC17055c.this.f125394c) : AbstractC16378b.parseCampaignUnit(jSONObject.optJSONObject("data"), AbstractC17055c.this.f125394c);
                    C16416a.m112554c().post(new Runnable() { // from class: com.mbridge.msdk.reward.d.c.1.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            CampaignUnit campaignUnit = v5CampaignUnit;
                            if (campaignUnit != null && campaignUnit.getAds() != null && v5CampaignUnit.getAds().size() > 0) {
                                v5CampaignUnit.setMetricsData(AbstractC17055c.this.f125395d);
                                AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                AbstractC17055c.this.mo114489a(list, v5CampaignUnit);
                                AbstractC17055c.this.saveRequestTime(v5CampaignUnit.getAds().size());
                                return;
                            }
                            CampaignUnit campaignUnit2 = v5CampaignUnit;
                            String msg = campaignUnit2 != null ? campaignUnit2.getMsg() : null;
                            if (TextUtils.isEmpty(msg)) {
                                msg = jSONObject.optString(NotificationCompat.CATEGORY_MESSAGE);
                            }
                            AnonymousClass1 anonymousClass2 = AnonymousClass1.this;
                            AbstractC17055c abstractC17055c = AbstractC17055c.this;
                            abstractC17055c.mo114490b(iOptInt, msg, abstractC17055c.f125395d);
                        }
                    });
                }
            });
            return;
        }
        if (i3 == 1) {
            List<C17152h> list2 = c16426a.f123209b;
            JSONObject jSONObject2 = c16425d.f123207c;
            int iOptInt2 = jSONObject2.optInt("status");
            if (1 != iOptInt2) {
                m114492a(list2, jSONObject2, iOptInt2, this.f125395d);
                return;
            }
            calcRequestTime(System.currentTimeMillis());
            CampaignUnit v5CampaignUnit = "v5".equals(jSONObject2.optString("version")) ? AbstractC16378b.parseV5CampaignUnit(jSONObject2.optJSONObject("data"), this.f125394c) : AbstractC16378b.parseCampaignUnit(jSONObject2.optJSONObject("data"), this.f125394c);
            if (v5CampaignUnit != null && v5CampaignUnit.getListFrames() != null && v5CampaignUnit.getListFrames().size() > 0) {
                List<Frame> listFrames = v5CampaignUnit.getListFrames();
                mo114488a(listFrames);
                saveRequestTime(listFrames.size());
            } else {
                String msg = v5CampaignUnit != null ? v5CampaignUnit.getMsg() : null;
                if (TextUtils.isEmpty(msg)) {
                    msg = jSONObject2.optString(NotificationCompat.CATEGORY_MESSAGE);
                }
                mo114490b(iOptInt2, msg, this.f125395d);
            }
        }
    }
}
