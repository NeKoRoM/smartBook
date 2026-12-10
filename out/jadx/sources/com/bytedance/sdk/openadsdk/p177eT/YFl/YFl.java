package com.bytedance.sdk.openadsdk.p177eT.YFl;

import androidx.annotation.NonNull;
import com.bytedance.sdk.component.YFl.AlY;
import com.bytedance.sdk.component.YFl.C5968lG;
import com.bytedance.sdk.component.YFl.C5973vc;
import com.bytedance.sdk.openadsdk.YoT.InterfaceC6319tN;
import com.bytedance.sdk.openadsdk.core.C6706hQ;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import java.lang.ref.WeakReference;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes14.dex */
public class YFl extends AlY<JSONObject, JSONObject> {
    private final WeakReference<C6706hQ> YFl;

    public YFl(C6706hQ c6706hQ) {
        this.YFl = new WeakReference<>(c6706hQ);
    }

    public static void YFl(C5968lG c5968lG, final C6706hQ c6706hQ) {
        c5968lG.YFl("getNetworkData", new AlY.InterfaceC5957Sg() { // from class: com.bytedance.sdk.openadsdk.eT.YFl.YFl.1
            @Override // com.bytedance.sdk.component.YFl.AlY.InterfaceC5957Sg
            public AlY YFl() {
                return new YFl(c6706hQ);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.component.YFl.AlY
    public void YFl(@NonNull JSONObject jSONObject, @NonNull C5973vc c5973vc) throws Exception {
        C6706hQ c6706hQ = this.YFl.get();
        if (c6706hQ == null) {
            m56863tN();
        } else {
            c6706hQ.YFl(jSONObject, new InterfaceC6319tN() { // from class: com.bytedance.sdk.openadsdk.eT.YFl.YFl.2
                @Override // com.bytedance.sdk.openadsdk.YoT.InterfaceC6319tN
                public void YFl(boolean z2, List<Wwa> list) {
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        if (!z2) {
                            YFl.this.YFl(jSONObject2);
                        } else {
                            jSONObject2.put("creatives", C6706hQ.m59152Sg(list));
                            YFl.this.YFl(jSONObject2);
                        }
                    } catch (Throwable unused) {
                    }
                }
            });
        }
    }
}
