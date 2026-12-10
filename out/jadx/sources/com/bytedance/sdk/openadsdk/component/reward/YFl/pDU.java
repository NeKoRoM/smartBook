package com.bytedance.sdk.openadsdk.component.reward.YFl;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.component.reward.top.C6564tN;
import com.bytedance.sdk.openadsdk.component.reward.top.InterfaceC6558Sg;
import com.bytedance.sdk.openadsdk.utils.C6956GA;
import com.bytedance.sdk.openadsdk.utils.C6957GS;

/* JADX INFO: loaded from: classes9.dex */
public class pDU {
    private final YFl AlY;

    /* JADX INFO: renamed from: Sg */
    com.bytedance.sdk.component.adexpress.dynamic.AlY f65865Sg;
    C6564tN YFl;

    /* JADX INFO: renamed from: tN */
    private final Activity f65866tN;

    /* JADX INFO: renamed from: vc */
    private boolean f65867vc;

    /* JADX INFO: renamed from: wN */
    private boolean f65868wN = false;

    public pDU(YFl yFl) {
        this.f65866tN = yFl.f65810UI;
        this.AlY = yFl;
    }

    public void AlY() {
        C6564tN c6564tN = this.YFl;
        if (c6564tN != null) {
            c6564tN.clickSkip();
        }
    }

    public void AlY(boolean z2) {
        C6564tN c6564tN;
        if (this.f65867vc || (c6564tN = this.YFl) == null) {
            return;
        }
        c6564tN.setShowSkip(z2);
    }

    /* JADX INFO: renamed from: Sg */
    public void m58496Sg() {
        C6564tN c6564tN;
        if (this.f65867vc || (c6564tN = this.YFl) == null) {
            return;
        }
        c6564tN.showCountDownText();
    }

    /* JADX INFO: renamed from: Sg */
    public void m58497Sg(boolean z2) {
        C6564tN c6564tN = this.YFl;
        if (c6564tN != null) {
            c6564tN.setSoundMute(z2);
        }
        com.bytedance.sdk.component.adexpress.dynamic.AlY alY = this.f65865Sg;
        if (alY != null) {
            alY.setSoundMute(z2);
        }
    }

    public void YFl() {
        if (this.f65868wN) {
            return;
        }
        this.f65868wN = true;
        YFl yFl = this.AlY;
        C6564tN c6564tN = yFl.ZLB;
        if (c6564tN != null) {
            this.YFl = c6564tN;
            this.f65867vc = true;
        } else {
            this.YFl = (C6564tN) yFl.f65827mB.findViewById(C6956GA.f67498oc);
        }
        C6564tN c6564tN2 = this.YFl;
        if (c6564tN2 != null) {
            c6564tN2.YFl(this.AlY.f65809Sg);
            if (this.AlY.f65809Sg.mo59368yn()) {
                YFl(false);
            } else {
                YFl(this.AlY.f65809Sg.Gnp());
            }
        }
    }

    public void YFl(int i3) {
        View viewFindViewById;
        C6564tN c6564tN = this.YFl;
        if (c6564tN == null || c6564tN.getITopLayout() == null || i3 == 0 || (viewFindViewById = this.YFl.getITopLayout().findViewById(520093713)) == null || !(viewFindViewById.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) || viewFindViewById.getWidth() <= 0 || viewFindViewById.getVisibility() != 0) {
            return;
        }
        int[] iArr = new int[2];
        viewFindViewById.getLocationOnScreen(iArr);
        int width = i3 - (iArr[0] + viewFindViewById.getWidth());
        if (width < C6957GS.m60090tN(this.f65866tN, 16.0f)) {
            ((ViewGroup.MarginLayoutParams) viewFindViewById.getLayoutParams()).rightMargin += C6957GS.m60090tN(this.f65866tN, 16.0f) - width;
            viewFindViewById.requestLayout();
        }
    }

    public void YFl(com.bytedance.sdk.component.adexpress.dynamic.AlY alY) {
        this.f65865Sg = alY;
    }

    public void YFl(InterfaceC6558Sg interfaceC6558Sg) {
        C6564tN c6564tN = this.YFl;
        if (c6564tN != null) {
            c6564tN.setListener(interfaceC6558Sg);
        }
    }

    public void YFl(CharSequence charSequence) {
        C6564tN c6564tN;
        if (this.f65867vc || (c6564tN = this.YFl) == null) {
            return;
        }
        c6564tN.setSkipText(charSequence);
    }

    public void YFl(String str, CharSequence charSequence) {
        C6564tN c6564tN;
        if (this.f65867vc || (c6564tN = this.YFl) == null) {
            return;
        }
        c6564tN.setTime(String.valueOf(str), charSequence);
    }

    public void YFl(boolean z2) {
        C6564tN c6564tN;
        if (this.f65867vc || (c6564tN = this.YFl) == null) {
            return;
        }
        c6564tN.setShowDislike(z2);
    }

    /* JADX INFO: renamed from: tN */
    public void m58498tN() {
        C6564tN c6564tN;
        if (this.f65867vc || (c6564tN = this.YFl) == null) {
            return;
        }
        c6564tN.showSkipButton();
    }

    /* JADX INFO: renamed from: tN */
    public void m58499tN(boolean z2) {
        C6564tN c6564tN;
        if (this.f65867vc || (c6564tN = this.YFl) == null) {
            return;
        }
        c6564tN.setShowSound(z2);
    }

    /* JADX INFO: renamed from: vc */
    public void m58500vc() {
        C6564tN c6564tN;
        if (this.f65867vc || (c6564tN = this.YFl) == null) {
            return;
        }
        c6564tN.setSkipInvisiable();
    }

    /* JADX INFO: renamed from: wN */
    public void m58501wN() {
        C6564tN c6564tN = this.YFl;
        if (c6564tN != null) {
            c6564tN.clickSound();
        }
    }

    /* JADX INFO: renamed from: wN */
    public void m58502wN(boolean z2) {
        C6564tN c6564tN;
        if (this.f65867vc || (c6564tN = this.YFl) == null) {
            return;
        }
        c6564tN.setSkipEnable(z2);
    }
}
