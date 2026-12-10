package com.bytedance.sdk.openadsdk.AlY.YFl;

import android.content.Context;
import com.bytedance.sdk.component.p129vc.YFl.InterfaceC6173vc;
import com.bytedance.sdk.component.p129vc.YFl.InterfaceC6178wN;
import com.bytedance.sdk.component.p129vc.YFl.p137wN.InterfaceC6180tN;
import com.bytedance.sdk.component.utils.C6122EH;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.settings.rkt;
import com.bytedance.sdk.openadsdk.multipro.aidl.BinderPoolService;
import com.bytedance.sdk.openadsdk.pDU.C6897tN;
import com.bytedance.sdk.openadsdk.pDU.InterfaceC6891Sg;
import com.bytedance.sdk.openadsdk.utils.C6979mn;
import com.bytedance.sdk.openadsdk.utils.Sco;
import com.unity3d.services.UnityAdsConstants;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.AlY.YFl.eT */
/* JADX INFO: loaded from: classes10.dex */
public class C6237eT implements InterfaceC6178wN {
    private final String YFl = "[6304]";

    @Override // com.bytedance.sdk.component.p129vc.YFl.InterfaceC6178wN
    public Executor AlY() {
        return C6979mn.m60180tN();
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.InterfaceC6178wN
    public boolean DSW() {
        return false;
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.InterfaceC6178wN
    /* JADX INFO: renamed from: EH */
    public long mo57691EH() {
        long jYFl = com.bytedance.sdk.openadsdk.aIu.YFl.YFl("log_queue_timeout", 40000);
        if (jYFl < 30000 || jYFl > UnityAdsConstants.Timeout.INIT_TIMEOUT_MS) {
            return 40000L;
        }
        return jYFl;
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.InterfaceC6178wN
    /* JADX INFO: renamed from: GA */
    public void mo57692GA() {
        YFl.YFl(YFl.f64977vc);
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.InterfaceC6178wN
    public String NjR() {
        return Sco.m60122tN();
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.InterfaceC6178wN
    /* JADX INFO: renamed from: Sg */
    public String mo57693Sg(String str) {
        return com.bytedance.sdk.component.AlY.YFl.YFl(str, com.bytedance.sdk.openadsdk.core.YFl.YFl());
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.InterfaceC6178wN
    /* JADX INFO: renamed from: Sg */
    public boolean mo57694Sg() {
        return false;
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.InterfaceC6178wN
    public com.bytedance.sdk.component.p129vc.YFl.AlY.YFl YFl(JSONObject jSONObject) {
        return null;
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.InterfaceC6178wN
    public String YFl(String str) {
        return com.bytedance.sdk.component.AlY.YFl.m56717Sg(str, com.bytedance.sdk.openadsdk.core.YFl.YFl());
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.InterfaceC6178wN
    public void YFl(boolean z2) {
        YFl.YFl(YFl.f64977vc, z2);
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.InterfaceC6178wN
    public void YFl(boolean z2, int i3, long j3, com.bytedance.sdk.component.p129vc.YFl.p136vc.AlY alY) {
        Runnable runnableYFl;
        if (alY == null) {
            return;
        }
        YFl.YFl(YFl.f64976tN, z2, i3, j3);
        if (z2) {
            C6897tN.YFl("track_link_result", false, (InterfaceC6891Sg) new C6234GA(true, alY));
            return;
        }
        pDU pduGnp = rkt.JwO().Gnp();
        if (pduGnp == null || alY.AlY() >= pduGnp.YFl(alY.m57682vc())) {
            C6897tN.YFl("track_link_result", false, (InterfaceC6891Sg) new C6234GA(false, alY));
        } else {
            if (!pduGnp.YFl() || (runnableYFl = alY.YFl(com.bytedance.sdk.openadsdk.core.YoT.YFl(C6707lG.YFl()), null)) == null) {
                return;
            }
            C6979mn.YFl().schedule(runnableYFl, pduGnp.m57868Sg(alY.m57682vc()), TimeUnit.SECONDS);
        }
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.InterfaceC6178wN
    public boolean YFl() {
        return false;
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.InterfaceC6178wN
    public boolean YFl(Context context) {
        return C6122EH.YFl(context);
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.InterfaceC6178wN
    public com.bytedance.sdk.component.p129vc.YFl.DSW YoT() {
        return null;
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.InterfaceC6178wN
    /* JADX INFO: renamed from: eT */
    public InterfaceC6173vc mo57695eT() {
        InterfaceC6173vc interfaceC6173vcYFl;
        synchronized (this) {
            interfaceC6173vcYFl = com.bytedance.sdk.openadsdk.multipro.YFl.YFl.YFl(C6707lG.YFl());
        }
        return interfaceC6173vcYFl;
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.InterfaceC6178wN
    /* JADX INFO: renamed from: nc */
    public InterfaceC6180tN mo57696nc() {
        return new DSW();
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.InterfaceC6178wN
    public boolean pDU() {
        return BinderPoolService.YFl;
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.InterfaceC6178wN
    public boolean qsH() {
        return true;
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.InterfaceC6178wN
    /* JADX INFO: renamed from: tN */
    public int mo57697tN(String str) {
        return rkt.JwO().Gnp().YFl(str);
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.InterfaceC6178wN
    /* JADX INFO: renamed from: tN */
    public boolean mo57698tN() {
        return true;
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.InterfaceC6178wN
    /* JADX INFO: renamed from: vc */
    public int mo57699vc() {
        return 1;
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.InterfaceC6178wN
    /* JADX INFO: renamed from: wN */
    public Executor mo57700wN() {
        return C6979mn.DSW();
    }
}
