package com.bytedance.adsdk.ugeno.core.YFl;

import android.util.Log;
import com.bytedance.adsdk.ugeno.AlY.C5831Sg;
import com.bytedance.adsdk.ugeno.core.C5879nc;
import com.bytedance.adsdk.ugeno.core.YoT;
import com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg;
import com.bytedance.sdk.component.uchain.action.EventChainAction;
import com.bytedance.sdk.component.uchain.listener.ICustomRouter;
import com.bytedance.sdk.component.uchain.listener.IEventChainLifeCycleListener;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class YFl implements YoT {
    private JSONObject AlY;

    /* JADX INFO: renamed from: Sg */
    private String f63647Sg;
    private YoT YFl;

    /* JADX INFO: renamed from: tN */
    private boolean f63648tN = true;

    /* JADX INFO: renamed from: vc */
    private boolean f63649vc = false;

    /* JADX INFO: renamed from: wN */
    private volatile C28267YFl f63650wN;

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.core.YFl.YFl$YFl, reason: collision with other inner class name */
    class C28267YFl implements ICustomRouter {
        private YoT.InterfaceC5877Sg AlY;
        YoT.YFl YFl;

        /* JADX INFO: renamed from: tN */
        private C5879nc f63652tN;

        C28267YFl() {
        }

        public void YFl(YoT.InterfaceC5877Sg interfaceC5877Sg) {
            this.AlY = interfaceC5877Sg;
        }

        public void YFl(YoT.YFl yFl) {
            this.YFl = yFl;
        }

        public void YFl(C5879nc c5879nc) {
            this.f63652tN = c5879nc;
        }
    }

    public YFl(YoT yoT) {
        this.YFl = yoT;
    }

    /* JADX INFO: renamed from: Sg */
    private C28267YFl m56591Sg() {
        if (this.f63650wN != null) {
            return this.f63650wN;
        }
        synchronized (C28267YFl.class) {
            try {
                if (this.f63650wN != null) {
                    return this.f63650wN;
                }
                this.f63650wN = new C28267YFl();
                return this.f63650wN;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: Sg */
    private void m56592Sg(C5879nc c5879nc, YoT.InterfaceC5877Sg interfaceC5877Sg, YoT.YFl yFl) {
        YoT yoT = this.YFl;
        if (yoT == null) {
            return;
        }
        yoT.YFl(c5879nc, interfaceC5877Sg, yFl);
    }

    /* JADX INFO: renamed from: tN */
    private void m56593tN(C5879nc c5879nc, YoT.InterfaceC5877Sg interfaceC5877Sg, YoT.YFl yFl) {
        if (this.f63650wN == null) {
            this.f63650wN = m56591Sg();
        }
        this.f63650wN.YFl(c5879nc);
        this.f63650wN.YFl(interfaceC5877Sg);
        this.f63650wN.YFl(yFl);
        JSONObject jSONObjectM56597tN = c5879nc.m56597tN();
        if (jSONObjectM56597tN == null) {
            return;
        }
        new EventChainAction.Builder(jSONObjectM56597tN.optString("type")).setChainData(this.AlY).setEventChainLifeCycleListener(new IEventChainLifeCycleListener() { // from class: com.bytedance.adsdk.ugeno.core.YFl.YFl.1
        }).build().run();
    }

    /* JADX INFO: renamed from: Sg */
    public void m56594Sg(boolean z2) {
        this.f63649vc = z2;
    }

    @Override // com.bytedance.adsdk.ugeno.core.YoT
    public void YFl(AbstractViewOnTouchListenerC5858Sg abstractViewOnTouchListenerC5858Sg, String str, C5831Sg.YFl yFl) {
        YoT yoT = this.YFl;
        if (yoT == null) {
            return;
        }
        yoT.YFl(abstractViewOnTouchListenerC5858Sg, str, yFl);
        Log.d("UGenEvent", "onUGenEvent: ");
    }

    @Override // com.bytedance.adsdk.ugeno.core.YoT
    public void YFl(C5879nc c5879nc, YoT.InterfaceC5877Sg interfaceC5877Sg, YoT.YFl yFl) {
        if (YFl()) {
            m56593tN(c5879nc, interfaceC5877Sg, yFl);
        } else {
            m56592Sg(c5879nc, interfaceC5877Sg, yFl);
        }
    }

    public void YFl(String str) {
        this.f63647Sg = str;
    }

    public void YFl(JSONObject jSONObject) {
        this.AlY = jSONObject;
    }

    public void YFl(boolean z2) {
        this.f63648tN = z2;
    }

    public boolean YFl() {
        String str;
        return this.f63648tN && (str = this.f63647Sg) != null && "3".compareTo(str) <= 0 && this.AlY != null;
    }
}
