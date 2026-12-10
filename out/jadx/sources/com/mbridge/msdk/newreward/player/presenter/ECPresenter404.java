package com.mbridge.msdk.newreward.player.presenter;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.p249c.C16309b;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.foundation.tools.C16500aq;
import com.mbridge.msdk.newreward.function.command.C16727c;
import com.mbridge.msdk.newreward.function.command.EnumC16730f;
import com.mbridge.msdk.newreward.function.p305g.C16784e;
import com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b;
import com.mbridge.msdk.newreward.player.iview.ICusECTemplateView;
import com.mbridge.msdk.newreward.player.iview.IECTempleView;
import com.mbridge.msdk.video.dynview.p327h.C17268b;
import java.lang.reflect.Proxy;

/* JADX INFO: loaded from: classes3.dex */
public class ECPresenter404 extends ECTemplePresenter {
    ICusECTemplateView iCusECTemplateView;

    public ECPresenter404(IECTempleView iECTempleView) {
        super(iECTempleView);
        this.iCusECTemplateView = (ICusECTemplateView) Proxy.newProxyInstance(iECTempleView.getClass().getClassLoader(), new Class[]{ICusECTemplateView.class}, new C16784e(iECTempleView, this.adapterModel, this.commandManager));
    }

    public void addMoreOfferView(ViewGroup viewGroup) {
        try {
            String strM113098a = C16500aq.m113098a(this.campaignEx.getendcard_url(), "mof");
            if (!TextUtils.isEmpty(strM113098a) && Integer.parseInt(strM113098a) == 1) {
                C16727c c16727c = this.commandManager;
                c16727c.m114011d(c16727c.m113995a("add_temple", 295, "parent_temple", viewGroup, "more_offer_type", 2, "command_type", EnumC16730f.SHOW_ADD_TEMPLE), new InterfaceC16657b() { // from class: com.mbridge.msdk.newreward.player.presenter.ECPresenter404.1
                    @Override // com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b
                    public void reqFailed(C16309b c16309b) {
                    }

                    @Override // com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b
                    public void reqSuccessful(Object obj) {
                        try {
                            if (obj instanceof View) {
                                ((View) obj).setVisibility(0);
                                new C17268b().m115210a((View) obj, 0, C16494ak.m113066f(C16315c.m112030m().m111984c()), 0, C16494ak.m113019a(C16315c.m112030m().m111984c(), 100.0f), 500L);
                            }
                            ICusECTemplateView iCusECTemplateView = ECPresenter404.this.iCusECTemplateView;
                            if (iCusECTemplateView != null) {
                                iCusECTemplateView.reSetEndCardWidthAndHeight(C16494ak.m113019a(C16315c.m112030m().m111984c(), 100.0f));
                            }
                        } catch (Exception e3) {
                            if (MBridgeConstans.DEBUG) {
                                e3.printStackTrace();
                            }
                        }
                    }
                });
            }
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }
}
