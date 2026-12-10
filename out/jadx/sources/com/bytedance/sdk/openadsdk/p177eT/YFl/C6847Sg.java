package com.bytedance.sdk.openadsdk.p177eT.YFl;

import androidx.annotation.NonNull;
import com.bytedance.sdk.component.YFl.AlY;
import com.bytedance.sdk.component.YFl.C5968lG;
import com.bytedance.sdk.component.YFl.C5973vc;
import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.openadsdk.core.C6706hQ;
import com.bytedance.sdk.openadsdk.core.NjR;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.eT.YFl.Sg */
/* JADX INFO: loaded from: classes8.dex */
public class C6847Sg extends AlY<JSONObject, JSONObject> {
    private final WeakReference<C6706hQ> YFl;

    public C6847Sg(C6706hQ c6706hQ) {
        this.YFl = new WeakReference<>(c6706hQ);
    }

    public static void YFl(C5968lG c5968lG, final C6706hQ c6706hQ) {
        c5968lG.YFl("interstitial_webview_close", new AlY.InterfaceC5957Sg() { // from class: com.bytedance.sdk.openadsdk.eT.YFl.Sg.1
            @Override // com.bytedance.sdk.component.YFl.AlY.InterfaceC5957Sg
            public AlY YFl() {
                return new C6847Sg(c6706hQ);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.component.YFl.AlY
    public void YFl(@NonNull JSONObject jSONObject, @NonNull C5973vc c5973vc) throws Exception {
        NjR.m58904Sg().m58916lG();
        C6706hQ c6706hQ = this.YFl.get();
        if (c6706hQ != null) {
            c6706hQ.DSW();
        } else {
            YoT.YFl("DoInterstitialWebViewCloseMethod", "invoke error");
            m56863tN();
        }
    }
}
