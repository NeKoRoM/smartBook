package com.bytedance.sdk.openadsdk.component;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.RemoteException;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.qsH.qsH;
import com.bytedance.sdk.component.utils.C6125Sg;
import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.YFl.AlY.InterfaceC6293Sg;
import com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdInteractionListener;
import com.bytedance.sdk.openadsdk.core.C6679bZ;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.pDU;
import com.bytedance.sdk.openadsdk.core.settings.rkt;
import com.bytedance.sdk.openadsdk.multipro.C6863Sg;
import com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver;
import com.bytedance.sdk.openadsdk.utils.C6958Ne;
import com.bytedance.sdk.openadsdk.utils.C6979mn;
import com.bytedance.sdk.openadsdk.utils.dXO;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes7.dex */
public class AlY extends PAGAppOpenAd {
    private InterfaceC6293Sg AlY;
    private final boolean DSW;
    private boolean NjR;

    /* JADX INFO: renamed from: Sg */
    private final Wwa f65646Sg;
    private final Context YFl;
    private boolean qsH;

    /* JADX INFO: renamed from: tN */
    private final AdSlot f65647tN;

    /* JADX INFO: renamed from: wN */
    private final AtomicBoolean f65649wN = new AtomicBoolean(false);

    /* JADX INFO: renamed from: vc */
    private final String f65648vc = C6958Ne.YFl();

    public AlY(Context context, @NonNull Wwa wwa, boolean z2, AdSlot adSlot) {
        this.YFl = context;
        this.f65646Sg = wwa;
        this.DSW = z2;
        this.f65647tN = adSlot;
    }

    private void YFl() {
        if (C6863Sg.m59812tN()) {
            C6979mn.m60182tN(new qsH("AppOpenAd_registerMultiProcessListener") { // from class: com.bytedance.sdk.openadsdk.component.AlY.1
                @Override // java.lang.Runnable
                public void run() {
                    IListenerManager iListenerManagerAsInterface;
                    com.bytedance.sdk.openadsdk.multipro.aidl.YFl YFl = com.bytedance.sdk.openadsdk.multipro.aidl.YFl.YFl();
                    if (AlY.this.AlY == null || (iListenerManagerAsInterface = IListenerManager.Stub.asInterface(YFl.YFl(7))) == null) {
                        return;
                    }
                    try {
                        iListenerManagerAsInterface.registerAppOpenAdListener(AlY.this.f65648vc, new com.bytedance.sdk.openadsdk.multipro.aidl.p180Sg.YFl(AlY.this.AlY));
                        AlY.this.AlY = null;
                    } catch (RemoteException e3) {
                        YoT.YFl("TTAppOpenAdImpl", e3.getMessage());
                    }
                }
            }, 5);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Object getExtraInfo(String str) {
        Wwa wwa = this.f65646Sg;
        if (wwa == null || wwa.AfY() == null) {
            return null;
        }
        try {
            return this.f65646Sg.AfY().get(str);
        } catch (Throwable th) {
            YoT.YFl("TTAppOpenAdImpl", th.getMessage());
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Map<String, Object> getMediaExtraInfo() {
        Wwa wwa = this.f65646Sg;
        if (wwa != null) {
            return wwa.AfY();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void loss(Double d3, String str, String str2) {
        if (this.NjR) {
            return;
        }
        dXO.YFl(this.f65646Sg, d3, str, str2);
        this.NjR = true;
    }

    @Override // com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd
    public void setAdInteractionCallback(PAGAppOpenAdInteractionCallback pAGAppOpenAdInteractionCallback) {
        this.AlY = new C6581wN(pAGAppOpenAdInteractionCallback);
        YFl();
    }

    @Override // com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd
    public void setAdInteractionListener(PAGAppOpenAdInteractionListener pAGAppOpenAdInteractionListener) {
        this.AlY = new C6581wN(pAGAppOpenAdInteractionListener);
        YFl();
    }

    @Override // com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd
    public void show(Activity activity) {
        int rotation;
        if (activity != null && activity.isFinishing()) {
            activity = null;
        }
        if (this.f65649wN.getAndSet(true)) {
            return;
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            YoT.YFl("TTAppOpenAdImpl", "showTTAppOpenAd error: not main looper");
            throw new IllegalStateException("Cannot be called in a child thread ---- TTAppOpenAdImpl.showAppOpenAd");
        }
        IPMiBroadcastReceiver.YFl(this.YFl, this.f65646Sg);
        Context contextYFl = activity != null ? activity : this.YFl;
        if (contextYFl == null) {
            contextYFl = C6707lG.YFl();
        }
        try {
            rotation = activity.getWindowManager().getDefaultDisplay().getRotation();
        } catch (Exception unused) {
            rotation = 0;
        }
        Intent intent = new Intent(contextYFl, (Class<?>) TTAppOpenAdActivity.class);
        intent.putExtra("orientation_angle", rotation);
        intent.putExtra("ad_source", this.DSW ? 1 : 2);
        if (C6863Sg.m59812tN()) {
            intent.putExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA, this.f65646Sg.mo59336ni().toString());
            intent.putExtra(TTAdConstant.MULTI_PROCESS_META_MD5, this.f65648vc);
        } else {
            C6679bZ.YFl().m59086vc();
            C6679bZ.YFl().YFl(this.f65646Sg);
            C6679bZ.YFl().YFl(this.AlY);
            this.AlY = null;
        }
        intent.putExtra("start_show_time", SystemClock.elapsedRealtime());
        C6125Sg.YFl(contextYFl, intent, new C6125Sg.YFl() { // from class: com.bytedance.sdk.openadsdk.component.AlY.2
            @Override // com.bytedance.sdk.component.utils.C6125Sg.YFl
            public void YFl() {
            }

            @Override // com.bytedance.sdk.component.utils.C6125Sg.YFl
            public void YFl(Throwable th) {
            }
        });
        pDU.m59522Sg().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.AlY.3
            @Override // java.lang.Runnable
            public void run() {
                if (AlY.this.f65647tN != null) {
                    try {
                        if (rkt.JwO().UZM(AlY.this.f65647tN.getCodeId()) != 1 || Wwa.m59382vc(AlY.this.f65646Sg)) {
                            return;
                        }
                        C6579vc c6579vcYFl = C6579vc.YFl(AlY.this.YFl);
                        c6579vcYFl.DSW(Integer.parseInt(AlY.this.f65647tN.getCodeId()));
                        c6579vcYFl.YFl(AlY.this.f65647tN);
                    } catch (Throwable unused2) {
                    }
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void win(Double d3) {
        if (this.qsH) {
            return;
        }
        dXO.YFl(this.f65646Sg, d3);
        this.qsH = true;
    }
}
