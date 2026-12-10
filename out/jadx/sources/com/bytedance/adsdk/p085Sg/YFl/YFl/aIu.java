package com.bytedance.adsdk.p085Sg.YFl.YFl;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import com.bytedance.adsdk.p085Sg.NjR;
import com.bytedance.adsdk.p085Sg.YFl.p087Sg.C5699Sg;
import com.bytedance.adsdk.p085Sg.p088tN.p089Sg.Wwa;
import com.bytedance.adsdk.p085Sg.p088tN.p090tN.YFl;

/* JADX INFO: loaded from: classes13.dex */
public class aIu extends YFl {
    private final YFl AlY;
    private final com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl<Integer, Integer> DSW;
    private com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl<ColorFilter, ColorFilter> qsH;

    /* JADX INFO: renamed from: vc */
    private final boolean f63107vc;

    /* JADX INFO: renamed from: wN */
    private final String f63108wN;

    public aIu(NjR njR, YFl yFl, Wwa wwa) {
        super(njR, yFl, wwa.DSW().YFl(), wwa.qsH().YFl(), wwa.NjR(), wwa.m56293tN(), wwa.AlY(), wwa.m56295wN(), wwa.m56294vc());
        this.AlY = yFl;
        this.f63108wN = wwa.YFl();
        this.f63107vc = wwa.m56292nc();
        com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl<Integer, Integer> YFl = wwa.m56291Sg().YFl();
        this.DSW = YFl;
        YFl.YFl(this);
        yFl.YFl(YFl);
    }

    @Override // com.bytedance.adsdk.p085Sg.YFl.YFl.YFl, com.bytedance.adsdk.p085Sg.YFl.YFl.InterfaceC5722wN
    public void YFl(Canvas canvas, Matrix matrix, int i3) {
        if (this.f63107vc) {
            return;
        }
        this.f63095Sg.setColor(((C5699Sg) this.DSW).NjR());
        com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl<ColorFilter, ColorFilter> yFl = this.qsH;
        if (yFl != null) {
            this.f63095Sg.setColorFilter(yFl.DSW());
        }
        super.YFl(canvas, matrix, i3);
    }
}
