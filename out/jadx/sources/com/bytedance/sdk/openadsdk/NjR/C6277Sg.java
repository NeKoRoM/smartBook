package com.bytedance.sdk.openadsdk.NjR;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.p138wN.InterfaceC6197eT;
import com.bytedance.sdk.component.p138wN.rkt;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.pDU.C6897tN;
import com.bytedance.sdk.openadsdk.pDU.InterfaceC6891Sg;
import com.bytedance.sdk.openadsdk.pDU.YFl.InterfaceC6895tN;
import com.bytedance.sdk.openadsdk.utils.Sco;
import com.json.mediationsdk.utils.IronSourceConstants;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.NjR.Sg */
/* JADX INFO: loaded from: classes8.dex */
public class C6277Sg<T> implements rkt<T> {
    private final Wwa AlY;

    /* JADX INFO: renamed from: Sg */
    private final String f65235Sg;
    private final long YFl = SystemClock.elapsedRealtime();

    /* JADX INFO: renamed from: tN */
    private final rkt<T> f65236tN;

    public C6277Sg(Wwa wwa, String str, rkt<T> rktVar) {
        this.f65236tN = rktVar;
        this.AlY = wwa;
        this.f65235Sg = str;
    }

    @Override // com.bytedance.sdk.component.p138wN.rkt
    public void YFl(final int i3, final String str, @Nullable Throwable th) {
        rkt<T> rktVar = this.f65236tN;
        if (rktVar != null) {
            rktVar.YFl(i3, str, th);
        }
        Wwa wwa = this.AlY;
        if (wwa == null || TextUtils.isEmpty(Sco.YFl(wwa))) {
            return;
        }
        final long jElapsedRealtime = SystemClock.elapsedRealtime() - this.YFl;
        C6897tN.YFl("load_image_error", false, new InterfaceC6891Sg() { // from class: com.bytedance.sdk.openadsdk.NjR.Sg.2
            @Override // com.bytedance.sdk.openadsdk.pDU.InterfaceC6891Sg
            @Nullable
            public InterfaceC6895tN getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(IronSourceConstants.EVENTS_DURATION, jElapsedRealtime);
                jSONObject.put("url", C6277Sg.this.f65235Sg);
                jSONObject.put("error_code", i3);
                jSONObject.put("error_message", str);
                jSONObject.put("image_mode", C6277Sg.this.AlY.ZLB());
                return com.bytedance.sdk.openadsdk.pDU.YFl.AlY.m59839Sg().YFl("load_image_error").YFl(C6277Sg.this.AlY.JGG()).m59842Sg(jSONObject.toString());
            }
        });
    }

    @Override // com.bytedance.sdk.component.p138wN.rkt
    public void YFl(InterfaceC6197eT<T> interfaceC6197eT) {
        rkt<T> rktVar = this.f65236tN;
        if (rktVar != null) {
            rktVar.YFl(interfaceC6197eT);
        }
        if (this.AlY != null) {
            final long jElapsedRealtime = SystemClock.elapsedRealtime() - this.YFl;
            final int iDSW = interfaceC6197eT.DSW() / 1024;
            final int i3 = interfaceC6197eT.mo57734vc() ? 1 : 0;
            C6897tN.YFl("load_image_success", false, new InterfaceC6891Sg() { // from class: com.bytedance.sdk.openadsdk.NjR.Sg.1
                @Override // com.bytedance.sdk.openadsdk.pDU.InterfaceC6891Sg
                @Nullable
                public InterfaceC6895tN getLogStats() throws Exception {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(IronSourceConstants.EVENTS_DURATION, jElapsedRealtime);
                    jSONObject.put("url", C6277Sg.this.f65235Sg);
                    jSONObject.put("preload_size", iDSW);
                    jSONObject.put("local_cache", i3);
                    jSONObject.put("image_mode", C6277Sg.this.AlY.ZLB());
                    return com.bytedance.sdk.openadsdk.pDU.YFl.AlY.m59839Sg().YFl("load_image_success").YFl(C6277Sg.this.AlY.JGG()).m59842Sg(jSONObject.toString());
                }
            });
        }
    }
}
