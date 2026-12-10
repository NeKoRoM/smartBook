package com.mbridge.msdk.newreward.player.presenter;

import android.widget.FrameLayout;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.foundation.tools.C16526x;
import com.mbridge.msdk.newreward.function.p305g.C16784e;
import com.mbridge.msdk.newreward.player.iview.IECTempleView;
import com.mbridge.msdk.p244e.C16299b;
import com.mbridge.msdk.video.dynview.C17247a;
import com.mbridge.msdk.video.dynview.C17249b;
import com.mbridge.msdk.video.dynview.C17252c;
import com.mbridge.msdk.video.dynview.p321c.EnumC17253a;
import com.mbridge.msdk.video.dynview.p323e.InterfaceC17262h;
import com.mbridge.msdk.video.dynview.p332j.C17276c;
import java.lang.reflect.Proxy;

/* JADX INFO: loaded from: classes6.dex */
public class ECHalfPresenter extends ECTemplePresenter {
    IECTempleView iCusECTemplateView;

    public ECHalfPresenter(IECTempleView iECTempleView) {
        super(iECTempleView);
        this.iCusECTemplateView = (IECTempleView) Proxy.newProxyInstance(iECTempleView.getClass().getClassLoader(), new Class[]{IECTempleView.class}, new C16784e(iECTempleView, this.adapterModel, this.commandManager));
    }

    @Override // com.mbridge.msdk.newreward.player.presenter.ECTemplePresenter, com.mbridge.msdk.newreward.player.presenter.AbsPresenter
    public void getView() throws Throwable {
        C17252c c17252cM115274b = new C17276c().m115274b(this.context, this.campaignEx, -1, C16299b.m111872a() ? "cn_" : "en_");
        this.nLogo = c17252cM115274b.m115130n();
        C17249b.m115109a().m115110a(c17252cM115274b, new InterfaceC17262h() { // from class: com.mbridge.msdk.newreward.player.presenter.ECHalfPresenter.1
            @Override // com.mbridge.msdk.video.dynview.p323e.InterfaceC17262h
            public void viewInflaterFail(EnumC17253a enumC17253a) {
            }

            @Override // com.mbridge.msdk.video.dynview.p323e.InterfaceC17262h
            public void viewInflaterSuccess(C17247a c17247a) {
                ECHalfPresenter.this.initDataForView(c17247a);
            }
        });
    }

    public void setHalfWH() {
        int iM113064e;
        int iM113066f;
        try {
            this.data.getRootViewGroup().setBackgroundColor(-1728053248);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.data.getRootViewGroup().getLayoutParams();
            layoutParams.gravity = 17;
            if ((this.campaignEx.getRewardTemplateMode() != null ? this.campaignEx.getRewardTemplateMode().m112251b() : C16526x.m113182a(this.context).getConfiguration().orientation) == 1) {
                iM113064e = (int) (C16494ak.m113064e(this.context) * 0.55f);
                iM113066f = (int) (C16494ak.m113066f(this.context) * 0.65f);
            } else {
                iM113064e = (int) (C16494ak.m113064e(this.context) * 0.6f);
                iM113066f = (int) (C16494ak.m113066f(this.context) * 0.6f);
            }
            layoutParams.height = iM113064e;
            layoutParams.width = iM113066f;
            this.data.getRootViewGroup().setLayoutParams(layoutParams);
        } catch (Throwable th) {
            C16489af.m112967b("ECHalfPresenter", th.getMessage());
        }
    }
}
