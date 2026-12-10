package com.bytedance.sdk.openadsdk.component.reward.view;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.Wwa.YFl.YFl.InterfaceC6291vc;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.qsH.pDU;
import com.bytedance.sdk.openadsdk.utils.C6957GS;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes11.dex */
public class qsH {
    private final Wwa DSW;
    private C6568Sg NjR;

    /* JADX INFO: renamed from: Sg */
    Handler f65971Sg;
    InterfaceC6291vc YFl;

    /* JADX INFO: renamed from: eT */
    private boolean f65972eT;

    /* JADX INFO: renamed from: nc */
    private final com.bytedance.sdk.openadsdk.component.reward.YFl.YFl f65973nc;
    private final String qsH;

    /* JADX INFO: renamed from: vc */
    private final Activity f65975vc;

    /* JADX INFO: renamed from: tN */
    boolean f65974tN = false;
    boolean AlY = false;

    /* JADX INFO: renamed from: wN */
    boolean f65976wN = false;

    public qsH(com.bytedance.sdk.openadsdk.component.reward.YFl.YFl yFl) {
        this.f65973nc = yFl;
        this.f65975vc = yFl.f65810UI;
        this.DSW = yFl.f65809Sg;
        this.qsH = yFl.f65835wN;
    }

    private InterfaceC6291vc YFl(Wwa wwa) {
        if (wwa.mo59320ko() == 4) {
            return com.bytedance.sdk.openadsdk.Wwa.YFl.YFl.DSW.YFl(this.f65975vc, wwa, this.qsH);
        }
        return null;
    }

    public boolean AlY() {
        return this.AlY;
    }

    public void DSW() {
        C6568Sg c6568Sg = this.NjR;
        if (c6568Sg != null) {
            c6568Sg.m59583nc();
        }
    }

    public int NjR() {
        C6568Sg c6568Sg = this.NjR;
        if (c6568Sg != null) {
            return c6568Sg.getDynamicShowType();
        }
        return 0;
    }

    /* JADX INFO: renamed from: Sg */
    public FrameLayout m58592Sg() {
        C6568Sg c6568Sg = this.NjR;
        if (c6568Sg == null) {
            return null;
        }
        FrameLayout videoFrameLayout = c6568Sg.getVideoFrameLayout();
        if (this.NjR.m59579GA()) {
            YoT();
        }
        return videoFrameLayout;
    }

    /* JADX INFO: renamed from: Sg */
    public void m58593Sg(boolean z2) {
        this.AlY = z2;
    }

    public C6568Sg YFl() {
        return this.NjR;
    }

    public JSONObject YFl(JSONObject jSONObject) {
        C6568Sg c6568Sg = this.NjR;
        if (c6568Sg != null) {
            return c6568Sg.YFl(jSONObject, this.f65973nc.f65809Sg);
        }
        return null;
    }

    public void YFl(int i3, String str) {
        C6568Sg c6568Sg = this.NjR;
        if (c6568Sg != null) {
            c6568Sg.m59581Sg(i3, str);
        }
    }

    public void YFl(int i3, boolean z2) {
        C6568Sg c6568Sg = this.NjR;
        if (c6568Sg != null) {
            c6568Sg.YFl(i3, z2, false);
        }
    }

    public void YFl(AdSlot adSlot) {
        if (this.f65976wN) {
            return;
        }
        this.f65976wN = true;
        this.NjR = new C6568Sg(this.f65973nc, adSlot, this.qsH);
    }

    public void YFl(PAGExpressAdWrapperListener pAGExpressAdWrapperListener) {
        C6568Sg c6568Sg = this.NjR;
        if (c6568Sg == null) {
            return;
        }
        c6568Sg.setExpressInteractionListener(pAGExpressAdWrapperListener);
    }

    public void YFl(com.bytedance.sdk.openadsdk.core.qsH.NjR njR, com.bytedance.sdk.openadsdk.core.qsH.qsH qsh) {
        Wwa wwa;
        if (this.NjR == null || (wwa = this.DSW) == null) {
            return;
        }
        this.YFl = YFl(wwa);
        njR.YFl(this.NjR);
        njR.YFl(this.YFl);
        this.NjR.setClickListener(njR);
        qsh.YFl((View) this.NjR);
        qsh.YFl(this.YFl);
        this.NjR.setClickCreativeListener(qsh);
    }

    public void YFl(pDU pdu) {
        C6568Sg c6568Sg = this.NjR;
        if (c6568Sg == null) {
            return;
        }
        c6568Sg.setExpressVideoListenerProxy(pdu);
    }

    public void YFl(boolean z2) {
        this.f65974tN = z2;
    }

    public void YoT() {
        if (Wwa.m59383wN(this.DSW) && this.DSW.dXO() == 3 && this.DSW.Cfr() == 0) {
            try {
                if (this.DSW.SVa() == 1) {
                    int iM60090tN = C6957GS.m60090tN(C6707lG.YFl(), 90.0f);
                    FrameLayout frameLayout = (FrameLayout) this.NjR.getBackupContainerBackgroundView();
                    if (frameLayout != null) {
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
                        layoutParams.bottomMargin = iM60090tN;
                        frameLayout.setLayoutParams(layoutParams);
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: eT */
    public void m58594eT() {
        C6568Sg c6568Sg = this.NjR;
        if (c6568Sg == null) {
            return;
        }
        c6568Sg.NjR();
        this.NjR.m59583nc();
    }

    /* JADX INFO: renamed from: nc */
    public void m58595nc() {
        C6568Sg c6568Sg = this.NjR;
        if (c6568Sg == null) {
            return;
        }
        c6568Sg.qsH();
    }

    public boolean qsH() {
        C6568Sg c6568Sg = this.NjR;
        if (c6568Sg == null) {
            return false;
        }
        return c6568Sg.m59579GA();
    }

    /* JADX INFO: renamed from: tN */
    public boolean m58596tN() {
        return this.f65974tN;
    }

    /* JADX INFO: renamed from: vc */
    public void m58597vc() {
        if (this.f65972eT) {
            return;
        }
        this.f65972eT = true;
        C6568Sg c6568Sg = this.NjR;
        if (c6568Sg != null) {
            c6568Sg.m59582eT();
        }
        Handler handler = this.f65971Sg;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    /* JADX INFO: renamed from: wN */
    public Handler m58598wN() {
        if (this.f65971Sg == null) {
            this.f65971Sg = new Handler(Looper.getMainLooper());
        }
        return this.f65971Sg;
    }
}
