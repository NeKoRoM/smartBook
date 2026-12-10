package com.bytedance.sdk.openadsdk.component.reward.YFl;

import android.webkit.DownloadListener;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.YoT.InterfaceC6321wN;
import com.bytedance.sdk.openadsdk.core.model.C6711Ne;
import com.bytedance.sdk.openadsdk.core.p165Sg.AbstractC6642wN;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes14.dex */
public class qsH {

    /* JADX INFO: renamed from: Sg */
    public static int f65878Sg = 1;
    public static int YFl = 0;

    /* JADX INFO: renamed from: tN */
    public static int f65879tN = 2;
    private final boolean AlY;

    /* JADX INFO: renamed from: vc */
    @Nullable
    private NjR f65880vc;

    /* JADX INFO: renamed from: wN */
    @Nullable
    private C6536nc f65881wN;

    public qsH(YFl yFl, com.bytedance.sdk.openadsdk.core.model.Wwa wwa) {
        boolean zJqV = wwa.jqV();
        this.AlY = zJqV;
        if (zJqV) {
            this.f65881wN = C6711Ne.m59220vc(wwa) ? new DSW(yFl) : new C6536nc(yFl);
        } else {
            this.f65880vc = new NjR(yFl);
        }
    }

    public com.bytedance.sdk.openadsdk.p185qO.qsH AlY() {
        NjR njR = this.f65880vc;
        if (njR != null) {
            return njR.Wwa();
        }
        return null;
    }

    public void AlY(boolean z2) {
        NjR njR = this.f65880vc;
        if (njR != null) {
            njR.AlY(z2);
        }
    }

    public boolean AlY(int i3) {
        if (this.AlY) {
            C6536nc c6536nc = this.f65881wN;
            if (c6536nc != null) {
                return c6536nc.NjR();
            }
        } else {
            NjR njR = this.f65880vc;
            if (njR != null && njR.NjR() - this.f65880vc.m58389nc() >= i3) {
                return true;
            }
        }
        return false;
    }

    public void DSW(int i3) {
        C6536nc c6536nc;
        if (this.AlY && i3 != f65879tN && (c6536nc = this.f65881wN) != null) {
            c6536nc.mo58355vc();
            return;
        }
        NjR njR = this.f65880vc;
        if (njR == null || i3 == f65878Sg) {
            return;
        }
        njR.m58390tN();
    }

    public boolean DSW() {
        NjR njR = this.f65880vc;
        if (njR != null) {
            return njR.m58381EH();
        }
        return false;
    }

    /* JADX INFO: renamed from: EH */
    public void m58507EH() {
        if (this.AlY) {
            C6536nc c6536nc = this.f65881wN;
            if (c6536nc != null) {
                c6536nc.YFl();
                return;
            }
            return;
        }
        NjR njR = this.f65880vc;
        if (njR != null) {
            njR.YFl();
        }
    }

    /* JADX INFO: renamed from: GA */
    public void m58508GA() {
        if (this.AlY) {
            C6536nc c6536nc = this.f65881wN;
            if (c6536nc != null) {
                c6536nc.AlY();
                return;
            }
            return;
        }
        NjR njR = this.f65880vc;
        if (njR != null) {
            njR.m58387eT();
        }
    }

    public long NjR() {
        NjR njR = this.f65880vc;
        if (njR != null) {
            return njR.NjR();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: Sg */
    public float m58509Sg() {
        NjR njR = this.f65880vc;
        if (njR != null) {
            return njR.m58389nc();
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: Sg */
    public int m58510Sg(int i3) {
        NjR njR = this.f65880vc;
        if (njR != null) {
            return njR.AlY(i3);
        }
        return 0;
    }

    /* JADX INFO: renamed from: Sg */
    public void m58511Sg(String str) {
        NjR njR = this.f65880vc;
        if (njR != null) {
            njR.m58385Sg(str);
        }
    }

    /* JADX INFO: renamed from: Sg */
    public void m58512Sg(boolean z2) {
        NjR njR = this.f65880vc;
        if (njR != null) {
            njR.m58396vc(z2);
        }
    }

    public void Wwa() {
        C6536nc c6536nc = this.f65881wN;
        if (c6536nc != null) {
            c6536nc.mo58354tN();
        }
    }

    public void YFl(int i3) {
        NjR njR = this.f65880vc;
        if (njR != null) {
            njR.m58384Sg(i3);
        }
    }

    public void YFl(int i3, com.bytedance.sdk.openadsdk.core.model.Wwa wwa, boolean z2) {
        NjR njR = this.f65880vc;
        if (njR != null) {
            njR.YFl(i3, wwa, z2);
        }
    }

    public void YFl(int i3, String str, String str2) {
        NjR njR = this.f65880vc;
        if (njR != null) {
            njR.YFl(i3, str, str2);
        }
    }

    public void YFl(DownloadListener downloadListener) {
        NjR njR = this.f65880vc;
        if (njR != null) {
            njR.YFl(downloadListener);
        }
    }

    public void YFl(InterfaceC6321wN interfaceC6321wN, boolean z2) {
        if (this.AlY) {
            C6536nc c6536nc = this.f65881wN;
            if (c6536nc != null) {
                c6536nc.YFl(z2);
                return;
            }
            return;
        }
        NjR njR = this.f65880vc;
        if (njR != null) {
            njR.YFl(interfaceC6321wN, z2);
        }
    }

    public void YFl(AbstractC6642wN abstractC6642wN) {
        if (this.AlY) {
            C6536nc c6536nc = this.f65881wN;
            if (c6536nc != null) {
                c6536nc.YFl(abstractC6642wN);
                return;
            }
            return;
        }
        NjR njR = this.f65880vc;
        if (njR != null) {
            njR.YFl(abstractC6642wN);
        }
    }

    public void YFl(String str) {
        NjR njR = this.f65880vc;
        if (njR != null) {
            njR.m58392tN(str);
        }
    }

    public void YFl(JSONObject jSONObject) {
        NjR njR = this.f65880vc;
        if (njR != null) {
            njR.YFl(jSONObject);
        }
    }

    public void YFl(boolean z2) {
        NjR njR = this.f65880vc;
        if (njR != null) {
            njR.m58386Sg(z2);
        }
    }

    public void YFl(boolean z2, String str, int i3) {
        NjR njR = this.f65880vc;
        if (njR != null) {
            njR.YFl(z2, str, i3);
        }
    }

    public boolean YFl() {
        NjR njR = this.f65880vc;
        return njR != null && njR.m58388lG();
    }

    public void YoT() {
        NjR njR = this.f65880vc;
        if (njR != null) {
            njR.AlY();
        }
    }

    /* JADX INFO: renamed from: eT */
    public com.bytedance.sdk.openadsdk.YoT.AlY m58513eT() {
        NjR njR = this.f65880vc;
        if (njR != null) {
            return njR.pDU();
        }
        return null;
    }

    /* JADX INFO: renamed from: lG */
    public void m58514lG() {
        C6536nc c6536nc = this.f65881wN;
        if (c6536nc != null) {
            c6536nc.m58494eT();
        }
    }

    /* JADX INFO: renamed from: nc */
    public void m58515nc() {
        NjR njR = this.f65880vc;
        if (njR != null) {
            njR.m58397wN();
        }
    }

    public void pDU() {
        if (this.AlY) {
            C6536nc c6536nc = this.f65881wN;
            if (c6536nc != null) {
                c6536nc.qsH();
                return;
            }
            return;
        }
        NjR njR = this.f65880vc;
        if (njR != null) {
            njR.m58382GA();
        }
    }

    public void qsH() {
        NjR njR = this.f65880vc;
        if (njR != null) {
            njR.m58383Sg();
        }
    }

    public boolean qsH(int i3) {
        if (this.AlY && i3 == f65878Sg) {
            C6536nc c6536nc = this.f65881wN;
            if (c6536nc != null) {
                return c6536nc.m58495nc();
            }
            return false;
        }
        NjR njR = this.f65880vc;
        if (njR != null) {
            return njR.qsH();
        }
        return false;
    }

    public void rkt() {
        if (this.AlY) {
            C6536nc c6536nc = this.f65881wN;
            if (c6536nc != null) {
                c6536nc.mo58356wN();
                return;
            }
            return;
        }
        NjR njR = this.f65880vc;
        if (njR != null) {
            njR.YoT();
        }
    }

    /* JADX INFO: renamed from: tN */
    public void m58516tN(int i3) {
        NjR njR = this.f65880vc;
        if (njR != null) {
            njR.m58391tN(i3);
        }
    }

    /* JADX INFO: renamed from: tN */
    public void m58517tN(String str) {
        NjR njR = this.f65880vc;
        if (njR != null) {
            njR.YFl(str);
        }
    }

    /* JADX INFO: renamed from: tN */
    public void m58518tN(boolean z2) {
        NjR njR = this.f65880vc;
        if (njR != null) {
            njR.YFl(z2);
        }
    }

    /* JADX INFO: renamed from: tN */
    public boolean m58519tN() {
        NjR njR = this.f65880vc;
        if (njR != null) {
            return njR.rkt();
        }
        return true;
    }

    /* JADX INFO: renamed from: vc */
    public void m58520vc() {
        NjR njR = this.f65880vc;
        if (njR != null) {
            njR.DSW();
        }
    }

    /* JADX INFO: renamed from: vc */
    public void m58521vc(int i3) {
        if (this.AlY) {
            C6536nc c6536nc = this.f65881wN;
            if (c6536nc != null) {
                c6536nc.mo58353Sg(i3);
                return;
            }
            return;
        }
        NjR njR = this.f65880vc;
        if (njR != null) {
            njR.m58395vc(i3);
        }
    }

    /* JADX INFO: renamed from: vc */
    public void m58522vc(boolean z2) {
        C6536nc c6536nc = this.f65881wN;
        if (c6536nc != null) {
            c6536nc.m58493Sg(z2);
        }
    }

    /* JADX INFO: renamed from: wN */
    public void m58523wN() {
        NjR njR = this.f65880vc;
        if (njR != null) {
            njR.m58394vc();
        }
    }

    /* JADX INFO: renamed from: wN */
    public void m58524wN(int i3) {
        if (this.AlY) {
            C6536nc c6536nc = this.f65881wN;
            if (c6536nc != null) {
                c6536nc.YFl(i3);
                return;
            }
            return;
        }
        NjR njR = this.f65880vc;
        if (njR != null) {
            njR.YFl(i3);
        }
    }

    /* JADX INFO: renamed from: wN */
    public void m58525wN(boolean z2) {
        NjR njR = this.f65880vc;
        if (njR != null) {
            njR.m58399wN(z2);
        }
    }
}
