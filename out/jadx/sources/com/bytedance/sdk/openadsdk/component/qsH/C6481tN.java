package com.bytedance.sdk.openadsdk.component.qsH;

import android.content.Context;
import android.os.Build;
import android.widget.FrameLayout;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.AlY.InterfaceC5494tN;
import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg.C6250EH;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.p161GA.YFl.C6613Sg;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.qsH.tN */
/* JADX INFO: loaded from: classes7.dex */
public class C6481tN implements com.bytedance.sdk.openadsdk.core.p165Sg.YFl.InterfaceC28300YFl {
    private C6480Sg AlY;

    /* JADX INFO: renamed from: Sg */
    private FrameLayout f65692Sg;
    private Context YFl;

    /* JADX INFO: renamed from: tN */
    private Wwa f65693tN;

    public C6481tN(Context context) {
        this.YFl = context.getApplicationContext();
    }

    public void AlY() {
        try {
            if (m58315Sg()) {
                this.AlY.YFl();
            }
        } catch (Throwable th) {
            YoT.YFl("TTAppOpenVideoManager", "open_ad", "AppOpenVideoManager onPause throw Exception :" + th.getMessage());
        }
    }

    public long DSW() {
        C6480Sg c6480Sg = this.AlY;
        if (c6480Sg != null) {
            return c6480Sg.mo55672wN();
        }
        return 0L;
    }

    public long NjR() {
        C6480Sg c6480Sg = this.AlY;
        if (c6480Sg != null) {
            return c6480Sg.qsH() + this.AlY.mo55671vc();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: Sg */
    public boolean m58315Sg() {
        C6480Sg c6480Sg = this.AlY;
        return (c6480Sg == null || c6480Sg.YoT() == null || !this.AlY.YoT().mo55361vc()) ? false : true;
    }

    public void YFl(int i3) {
        if (this.AlY != null) {
            C6250EH.YFl yFl = new C6250EH.YFl();
            yFl.YFl(DSW());
            yFl.m57933tN(NjR());
            yFl.m57928Sg(qsH());
            yFl.m57932tN(i3);
            yFl.AlY(this.AlY.DSW());
            this.AlY.YFl(yFl);
        }
    }

    public void YFl(FrameLayout frameLayout, Wwa wwa) {
        this.f65692Sg = frameLayout;
        this.f65693tN = wwa;
        this.AlY = new C6480Sg(this.YFl, frameLayout, wwa);
    }

    public void YFl(InterfaceC5494tN.YFl yFl) {
        C6480Sg c6480Sg = this.AlY;
        if (c6480Sg != null) {
            c6480Sg.YFl(yFl);
        }
    }

    public boolean YFl() {
        String strYFl;
        if (Build.VERSION.SDK_INT >= 23) {
            strYFl = CacheDirFactory.getICacheDir(0).mo55621Sg();
        } else {
            try {
                strYFl = com.bytedance.sdk.openadsdk.component.DSW.YFl.YFl();
            } catch (Throwable unused) {
                strYFl = "";
            }
        }
        C6613Sg c6613SgYFl = Wwa.YFl(strYFl, this.f65693tN);
        c6613SgYFl.m55754Sg(this.f65693tN.mo59374zz());
        c6613SgYFl.YFl(this.f65692Sg.getWidth());
        c6613SgYFl.m55753Sg(this.f65692Sg.getHeight());
        c6613SgYFl.m55761tN(this.f65693tN.uGS());
        c6613SgYFl.YFl(0L);
        c6613SgYFl.YFl(true);
        return this.AlY.YFl(c6613SgYFl);
    }

    @Override // com.bytedance.sdk.openadsdk.core.p165Sg.YFl.InterfaceC28300YFl
    public long getVideoProgress() {
        return DSW();
    }

    public long qsH() {
        C6480Sg c6480Sg = this.AlY;
        if (c6480Sg != null) {
            return c6480Sg.mo55671vc();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: tN */
    public boolean m58316tN() {
        C6480Sg c6480Sg = this.AlY;
        return (c6480Sg == null || c6480Sg.YoT() == null || !this.AlY.YoT().DSW()) ? false : true;
    }

    /* JADX INFO: renamed from: vc */
    public void m58317vc() {
        C6480Sg c6480Sg = this.AlY;
        if (c6480Sg == null) {
            return;
        }
        this.YFl = null;
        c6480Sg.mo55668tN();
        this.AlY = null;
    }

    /* JADX INFO: renamed from: wN */
    public void m58318wN() {
        C6480Sg c6480Sg = this.AlY;
        if (c6480Sg != null) {
            c6480Sg.mo55661Sg();
        }
    }
}
