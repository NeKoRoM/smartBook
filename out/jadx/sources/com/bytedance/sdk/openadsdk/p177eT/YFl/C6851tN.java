package com.bytedance.sdk.openadsdk.p177eT.YFl;

import androidx.annotation.NonNull;
import com.bytedance.sdk.component.YFl.AlY;
import com.bytedance.sdk.component.YFl.C5968lG;
import com.bytedance.sdk.component.YFl.C5973vc;
import com.bytedance.sdk.openadsdk.core.C6706hQ;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.eT.YFl.tN */
/* JADX INFO: loaded from: classes3.dex */
public class C6851tN extends AlY<JSONObject, JSONObject> {
    private final WeakReference<C6706hQ> YFl;

    public C6851tN(C6706hQ c6706hQ) {
        this.YFl = new WeakReference<>(c6706hQ);
    }

    public static void YFl(C5968lG c5968lG, final C6706hQ c6706hQ) {
        c5968lG.YFl("newClickEvent", new AlY.InterfaceC5957Sg() { // from class: com.bytedance.sdk.openadsdk.eT.YFl.tN.1
            @Override // com.bytedance.sdk.component.YFl.AlY.InterfaceC5957Sg
            public AlY YFl() {
                return new C6851tN(c6706hQ);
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
            c6706hQ.AlY(jSONObject);
        }
    }
}
