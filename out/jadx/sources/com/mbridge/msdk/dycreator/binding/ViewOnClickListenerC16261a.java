package com.mbridge.msdk.dycreator.binding;

import android.text.TextUtils;
import android.view.View;
import com.mbridge.msdk.dycreator.baseview.MBCountDownView;
import com.mbridge.msdk.dycreator.baseview.MBLinearLayout;
import com.mbridge.msdk.dycreator.baseview.MBRelativeLayout;
import com.mbridge.msdk.dycreator.baseview.inter.InterBase;
import com.mbridge.msdk.dycreator.binding.base.BaseStrategy;
import com.mbridge.msdk.dycreator.binding.p237a.C16262a;
import com.mbridge.msdk.dycreator.binding.p237a.C16263b;
import com.mbridge.msdk.dycreator.binding.p237a.C16264c;
import com.mbridge.msdk.dycreator.binding.p237a.C16265d;
import com.mbridge.msdk.dycreator.binding.p237a.C16266e;
import com.mbridge.msdk.dycreator.binding.p237a.C16267f;
import com.mbridge.msdk.dycreator.binding.p237a.C16268g;
import com.mbridge.msdk.dycreator.bridge.MBSplashData;
import com.mbridge.msdk.dycreator.p240e.C16279d;
import com.mbridge.msdk.dycreator.p241f.p242a.InterfaceC16284a;
import com.mbridge.msdk.foundation.entity.CampaignEx;

/* JADX INFO: renamed from: com.mbridge.msdk.dycreator.binding.a */
/* JADX INFO: loaded from: classes10.dex */
public final class ViewOnClickListenerC16261a implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    private InterfaceC16284a f122486a;

    public ViewOnClickListenerC16261a(InterfaceC16284a interfaceC16284a) {
        this.f122486a = interfaceC16284a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        InterfaceC16284a interfaceC16284a;
        if (view == 0 || !(view instanceof InterBase)) {
            return;
        }
        if (!(view instanceof MBCountDownView) || (interfaceC16284a = this.f122486a) == null || interfaceC16284a.getEffectData() == null || this.f122486a.getEffectData().isCanSkip()) {
            InterfaceC16284a interfaceC16284a2 = this.f122486a;
            if (interfaceC16284a2 != null && (view instanceof MBRelativeLayout) && C16279d.m111835a(view, interfaceC16284a2)) {
                InterfaceC16284a interfaceC16284a3 = this.f122486a;
                if (interfaceC16284a3 instanceof MBSplashData) {
                    MBRelativeLayout mBRelativeLayout = (MBRelativeLayout) view;
                    ((MBSplashData) interfaceC16284a3).setxInScreen(mBRelativeLayout.getxInScreen());
                    ((MBSplashData) this.f122486a).setyInScreen(mBRelativeLayout.getyInScreen());
                    ((MBSplashData) this.f122486a).setClickType(1);
                }
            }
            InterfaceC16284a interfaceC16284a4 = this.f122486a;
            if (interfaceC16284a4 != null && (view instanceof MBLinearLayout) && C16279d.m111835a(view, interfaceC16284a4)) {
                InterfaceC16284a interfaceC16284a5 = this.f122486a;
                if (interfaceC16284a5 instanceof MBSplashData) {
                    MBLinearLayout mBLinearLayout = (MBLinearLayout) view;
                    ((MBSplashData) interfaceC16284a5).setxInScreen(mBLinearLayout.getxInScreen());
                    ((MBSplashData) this.f122486a).setyInScreen(mBLinearLayout.getyInScreen());
                    ((MBSplashData) this.f122486a).setClickType(0);
                }
            }
            String strategyDes = ((InterBase) view).getStrategyDes();
            if (TextUtils.isEmpty(strategyDes)) {
                return;
            }
            C16270c.m111804a();
            BaseStrategy c16262a = null;
            if (!TextUtils.isEmpty(strategyDes)) {
                if (strategyDes.equals(CampaignEx.JSON_NATIVE_VIDEO_CLOSE)) {
                    c16262a = new C16264c();
                } else if (strategyDes.equals("download")) {
                    c16262a = new C16263b();
                } else if (!strategyDes.equals("deeplink") && strategyDes.equals("activity")) {
                    c16262a = new C16262a();
                }
                if (strategyDes.equals("feedback")) {
                    c16262a = new C16265d();
                }
                if (strategyDes.equals("notice")) {
                    c16262a = new C16266e();
                }
                if (strategyDes.equals("permissionInfo")) {
                    c16262a = new C16267f();
                }
                if (strategyDes.equals("privateAddress")) {
                    c16262a = new C16268g();
                }
            }
            if (c16262a != null) {
                c16262a.bindClickData(view, this.f122486a);
            }
        }
    }
}
