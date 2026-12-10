package com.mbridge.msdk.newreward.function.command.receiver.tagreceiver;

import android.text.TextUtils;
import com.mbridge.apt_anotation.ReceiverAction;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p252db.C16329g;
import com.mbridge.msdk.foundation.p252db.C16332j;
import com.mbridge.msdk.foundation.same.p254a.C16395b;
import com.mbridge.msdk.newreward.function.command.receiver.InterfaceC16737b;
import com.mbridge.msdk.newreward.p288a.C16673e;

/* JADX INFO: loaded from: classes5.dex */
@ReceiverAction(m111215id = "PlayFrequenceReceiver", type = InterfaceC16737b.class)
public class PlayFrequenceReceiver implements InterfaceC16737b {

    /* JADX INFO: renamed from: a */
    C16673e f124825a;

    /* JADX INFO: renamed from: b */
    CampaignEx f124826b;

    @Override // com.mbridge.msdk.newreward.function.command.receiver.InterfaceC16737b
    /* JADX INFO: renamed from: a */
    public final void mo114062a(Object obj) {
        if (obj instanceof C16673e) {
            C16673e c16673e = (C16673e) obj;
            this.f124825a = c16673e;
            this.f124826b = c16673e.m113676U();
        }
        if (this.f124825a != null) {
            if (this.f124826b != null) {
                new Thread(new Runnable() { // from class: com.mbridge.msdk.newreward.function.command.receiver.tagreceiver.PlayFrequenceReceiver.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            if (PlayFrequenceReceiver.this.f124826b != null) {
                                C16332j.m112201a(C16329g.m112189a(C16315c.m112030m().m111984c())).m112205a(PlayFrequenceReceiver.this.f124826b.getId());
                            }
                        } catch (Throwable th) {
                            if (MBridgeConstans.DEBUG) {
                                th.printStackTrace();
                            }
                        }
                    }
                }).start();
            }
            CampaignEx campaignEx = this.f124826b;
            if (campaignEx == null) {
                return;
            }
            try {
                if (C16395b.f123115j == null || TextUtils.isEmpty(campaignEx.getId())) {
                    return;
                }
                C16395b.m112477a(this.f124826b.getCampaignUnitId(), this.f124826b, "reward");
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    e3.printStackTrace();
                }
            }
        }
    }
}
