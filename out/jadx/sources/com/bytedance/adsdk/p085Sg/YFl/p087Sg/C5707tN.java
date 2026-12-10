package com.bytedance.adsdk.p085Sg.YFl.p087Sg;

import android.graphics.Color;
import android.graphics.Paint;
import com.bytedance.adsdk.p085Sg.p088tN.p090tN.YFl;
import com.bytedance.adsdk.p085Sg.p092wN.C5788nc;

/* JADX INFO: renamed from: com.bytedance.adsdk.Sg.YFl.Sg.tN */
/* JADX INFO: loaded from: classes9.dex */
public class C5707tN implements YFl.InterfaceC28255YFl {
    private final YFl<Float, Float> AlY;
    private boolean DSW = true;

    /* JADX INFO: renamed from: Sg */
    private final YFl<Integer, Integer> f63061Sg;
    private final YFl.InterfaceC28255YFl YFl;

    /* JADX INFO: renamed from: tN */
    private final YFl<Float, Float> f63062tN;

    /* JADX INFO: renamed from: vc */
    private final YFl<Float, Float> f63063vc;

    /* JADX INFO: renamed from: wN */
    private final YFl<Float, Float> f63064wN;

    public C5707tN(YFl.InterfaceC28255YFl interfaceC28255YFl, YFl yFl, C5788nc c5788nc) {
        this.YFl = interfaceC28255YFl;
        YFl<Integer, Integer> YFl = c5788nc.YFl().YFl();
        this.f63061Sg = YFl;
        YFl.YFl(this);
        yFl.YFl(YFl);
        YFl<Float, Float> YFl2 = c5788nc.m56437Sg().YFl();
        this.f63062tN = YFl2;
        YFl2.YFl(this);
        yFl.YFl(YFl2);
        YFl<Float, Float> YFl3 = c5788nc.m56438tN().YFl();
        this.AlY = YFl3;
        YFl3.YFl(this);
        yFl.YFl(YFl3);
        YFl<Float, Float> YFl4 = c5788nc.AlY().YFl();
        this.f63064wN = YFl4;
        YFl4.YFl(this);
        yFl.YFl(YFl4);
        YFl<Float, Float> YFl5 = c5788nc.m56439wN().YFl();
        this.f63063vc = YFl5;
        YFl5.YFl(this);
        yFl.YFl(YFl5);
    }

    @Override // com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl.InterfaceC28255YFl
    public void YFl() {
        this.DSW = true;
        this.YFl.YFl();
    }

    public void YFl(Paint paint) {
        if (this.DSW) {
            this.DSW = false;
            double dFloatValue = ((double) this.AlY.DSW().floatValue()) * 0.017453292519943295d;
            float fFloatValue = this.f63064wN.DSW().floatValue();
            float fSin = ((float) Math.sin(dFloatValue)) * fFloatValue;
            float fCos = ((float) Math.cos(dFloatValue + 3.141592653589793d)) * fFloatValue;
            int iIntValue = this.f63061Sg.DSW().intValue();
            paint.setShadowLayer(this.f63063vc.DSW().floatValue(), fSin, fCos, Color.argb(Math.round(this.f63062tN.DSW().floatValue()), Color.red(iIntValue), Color.green(iIntValue), Color.blue(iIntValue)));
        }
    }
}
