package com.mbridge.msdk.newreward.function.command.receiver.showreceiver;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.mbridge.apt_anotation.ReceiverAction;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.C16500aq;
import com.mbridge.msdk.newreward.function.command.C16727c;
import com.mbridge.msdk.newreward.function.command.C16728d;
import com.mbridge.msdk.newreward.function.command.receiver.InterfaceC16737b;
import com.mbridge.msdk.newreward.p288a.C16673e;
import com.mbridge.msdk.newreward.player.model.MoreOfferModel;
import com.mbridge.msdk.newreward.player.redirect.MoreOfferRedirectModel;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@ReceiverAction(m111215id = "MoreOfferPreSendTrackingReceiver", type = InterfaceC16737b.class)
public class MoreOfferPreSendTrackingReceiver implements InterfaceC16737b {

    /* JADX INFO: renamed from: a */
    private C16673e f124777a;

    /* JADX INFO: renamed from: b */
    private CampaignEx f124778b;

    /* JADX INFO: renamed from: c */
    private List<CampaignEx> f124779c;

    /* JADX INFO: renamed from: d */
    private int f124780d;

    /* JADX INFO: renamed from: e */
    private int f124781e;

    /* JADX INFO: renamed from: f */
    private C16727c f124782f;

    /* JADX INFO: renamed from: g */
    private MoreOfferModel f124783g;

    /* JADX INFO: renamed from: h */
    private MoreOfferRedirectModel f124784h;

    /* JADX INFO: renamed from: i */
    private List<Integer> f124785i;

    /* JADX INFO: renamed from: a */
    public final void m114098a() {
        if (this.f124780d == 1) {
            try {
                int iMin = Math.min(this.f124781e, this.f124779c.size());
                for (int i3 = 0; i3 < iMin; i3++) {
                    this.f124784h.setItemPositionId(i3);
                    if (!this.f124785i.contains(Integer.valueOf(i3))) {
                        this.f124785i.add(Integer.valueOf(i3));
                        if (this.f124777a != null && this.f124784h != null) {
                            try {
                                String str = "117361";
                                CampaignEx campaignEx = this.f124779c.get(i3);
                                String strM113098a = "";
                                if (campaignEx != null) {
                                    this.f124784h.setCampaignEx(campaignEx);
                                    strM113098a = C16500aq.m113098a(campaignEx.getendcard_url(), "mof_testuid");
                                    if (TextUtils.isEmpty(strM113098a)) {
                                        strM113098a = C16500aq.m113098a(campaignEx.getendcard_url(), "mof_uid");
                                    }
                                }
                                if (!TextUtils.isEmpty(strM113098a)) {
                                    str = strM113098a;
                                }
                                this.f124784h.setUnitId(str);
                            } catch (Exception e3) {
                                if (MBridgeConstans.DEBUG) {
                                    e3.printStackTrace();
                                }
                            }
                        }
                        if (i3 == 0) {
                            this.f124783g.eventOnlyImpression(this.f124784h);
                        }
                        this.f124783g.eventImpression(this.f124784h);
                    }
                }
            } catch (Exception e4) {
                e4.printStackTrace();
            }
        }
    }

    @Override // com.mbridge.msdk.newreward.function.command.receiver.InterfaceC16737b
    /* JADX INFO: renamed from: a */
    public final void mo114062a(Object obj) {
        C16673e c16673e = (C16673e) obj;
        this.f124777a = c16673e;
        if (c16673e != null) {
            this.f124778b = c16673e.m113676U();
            try {
                JSONObject jSONObject = new JSONObject(this.f124778b.getMoreOfferJsonData()).getJSONObject(CampaignEx.ENDCARD_URL);
                if (jSONObject != null) {
                    if (jSONObject.has(MBridgeConstans.DYNAMIC_VIEW_MORE_OFFER_ADMFTM)) {
                        this.f124780d = jSONObject.getInt(MBridgeConstans.DYNAMIC_VIEW_MORE_OFFER_ADMFTM);
                    }
                    if (jSONObject.has(MBridgeConstans.DYNAMIC_VIEW_MORE_OFFER_ADMF)) {
                        this.f124781e = jSONObject.getInt(MBridgeConstans.DYNAMIC_VIEW_MORE_OFFER_ADMF);
                    }
                }
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    e3.printStackTrace();
                }
            }
            try {
                C16727c c16727cM114024b = C16728d.m114020a().m114024b();
                this.f124782f = c16727cM114024b;
                this.f124783g = new MoreOfferModel(c16727cM114024b);
                if (this.f124777a.m113660E() != null) {
                    this.f124785i = this.f124777a.m113660E().f124903a;
                }
                MoreOfferRedirectModel moreOfferRedirectModel = new MoreOfferRedirectModel();
                this.f124784h = moreOfferRedirectModel;
                moreOfferRedirectModel.setContext(C16315c.m112030m().m111984c());
                this.f124784h.setSettingModel(this.f124777a.m113764x());
                if (this.f124777a.m113660E() != null && this.f124777a.m113660E().m114156b() != null) {
                    this.f124779c = this.f124777a.m113660E().m114156b().m113856E();
                }
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.mbridge.msdk.newreward.function.command.receiver.showreceiver.MoreOfferPreSendTrackingReceiver.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        MoreOfferPreSendTrackingReceiver.this.m114098a();
                    }
                });
            } catch (Exception e4) {
                if (MBridgeConstans.DEBUG) {
                    e4.printStackTrace();
                }
            }
        }
    }
}
