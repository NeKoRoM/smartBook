package com.bytedance.sdk.openadsdk.core.NjR;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import android.view.MotionEvent;
import com.bytedance.sdk.component.qsH.qsH;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.NjR;
import com.bytedance.sdk.openadsdk.core.YoT;
import com.bytedance.sdk.openadsdk.core.pDU;
import com.bytedance.sdk.openadsdk.pDU.InterfaceC6891Sg;
import com.bytedance.sdk.openadsdk.pDU.YFl.AlY;
import com.bytedance.sdk.openadsdk.pDU.YFl.InterfaceC6895tN;
import com.bytedance.sdk.openadsdk.utils.C6979mn;
import com.bytedance.sdk.openadsdk.utils.aIu;
import com.pgl.ssdk.ces.out.PglSSConfig;
import com.pgl.ssdk.ces.out.PglSSManager;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
class YFl {

    /* JADX INFO: renamed from: Sg */
    private volatile boolean f66264Sg;
    private PglSSManager YFl;

    /* JADX INFO: renamed from: tN */
    private volatile boolean f66265tN = true;
    private volatile boolean AlY = false;

    public YFl() {
        YFl();
    }

    private void AlY(final String str) {
        if (this.AlY || TextUtils.isEmpty(str)) {
            return;
        }
        C6707lG.m59193wN().YFl(new InterfaceC6891Sg() { // from class: com.bytedance.sdk.openadsdk.core.NjR.YFl.3
            @Override // com.bytedance.sdk.openadsdk.pDU.InterfaceC6891Sg
            public InterfaceC6895tN getLogStats() throws Exception {
                return AlY.m59839Sg().YFl("secsdk_init_error").m59842Sg(str);
            }
        }, false);
        this.AlY = true;
    }

    private void NjR() {
        if (this.YFl == null) {
            this.YFl = PglSSManager.getInstance();
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /* JADX INFO: renamed from: nc */
    private Class m58935nc() {
        try {
            this.f66265tN = true;
        } catch (Throwable unused) {
            this.f66265tN = false;
        }
        return PglSSManager.class;
    }

    private boolean qsH() {
        if (!this.f66264Sg && this.f66265tN) {
            YFl();
        }
        return this.f66264Sg;
    }

    public String AlY() {
        if (!qsH()) {
            return "";
        }
        NjR();
        PglSSManager pglSSManager = this.YFl;
        return pglSSManager != null ? pglSSManager.getToken() : "";
    }

    public int DSW() {
        if (this.f66265tN) {
            return PglSSManager.getInitStatus();
        }
        return 5;
    }

    /* JADX INFO: renamed from: Sg */
    public void m58936Sg(final String str) {
        if (qsH()) {
            NjR();
            if (this.YFl != null) {
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    C6979mn.m60174Sg(new qsH("updateDid") { // from class: com.bytedance.sdk.openadsdk.core.NjR.YFl.2
                        @Override // java.lang.Runnable
                        public void run() {
                            if (YFl.this.YFl != null) {
                                YFl.this.YFl.setDeviceId(str);
                            }
                        }
                    });
                } else {
                    this.YFl.setDeviceId(str);
                }
            }
        }
    }

    /* JADX INFO: renamed from: Sg */
    public boolean m58937Sg() {
        return this.f66264Sg;
    }

    public Map<String, String> YFl(String str, byte[] bArr) {
        Map<String, String> featureHash;
        return (!qsH() || (featureHash = this.YFl.getFeatureHash(str, bArr)) == null) ? new HashMap() : featureHash;
    }

    public synchronized void YFl() {
        if (!this.f66264Sg) {
            try {
                Context contextYFl = C6707lG.YFl();
                String strAlY = NjR.m58904Sg().AlY();
                if (TextUtils.isEmpty(strAlY)) {
                    strAlY = NjR.YFl("app_id", Long.MAX_VALUE);
                }
                if (TextUtils.isEmpty(strAlY)) {
                    return;
                }
                PglSSManager.init(contextYFl, PglSSConfig.builder().setAppId(strAlY).setOVRegionType(0).setAdsdkVersionCode(BuildConfig.VERSION_CODE).build(), null, null, YoT.YFl(contextYFl), com.bytedance.sdk.openadsdk.Wwa.YFl.p152Sg.YFl.YFl().m58006Sg());
                NjR();
                this.f66264Sg = true;
            } catch (Throwable unused) {
                m58935nc();
                this.f66264Sg = false;
            }
            try {
                if (this.f66265tN) {
                    AlY(PglSSManager.getLoadError());
                }
            } catch (Throwable th) {
                aIu.m60148Sg("mssdk", th.getMessage());
            }
        }
    }

    public void YFl(MotionEvent motionEvent) {
        if (m58937Sg()) {
            NjR();
            PglSSManager pglSSManager = this.YFl;
            if (pglSSManager != null) {
                pglSSManager.checkEventVirtual(motionEvent);
            }
        }
    }

    public void YFl(String str) {
        if (qsH()) {
            NjR();
            PglSSManager pglSSManager = this.YFl;
            if (pglSSManager != null) {
                pglSSManager.setGaid(str);
            }
        }
    }

    /* JADX INFO: renamed from: tN */
    public void m58938tN() {
        if (qsH()) {
            NjR();
            if (this.YFl != null) {
                pDU.m59522Sg().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.NjR.YFl.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            HashMap map = new HashMap();
                            map.put(PglSSConfig.CUSTOMINFO_KEY_CHECKCLAZZ, C6707lG.AlY().mo59684xg());
                            YFl.this.YFl.setCustomInfo(map);
                        } catch (Throwable th) {
                            aIu.m60149Sg("MSSdkImpl", "setCustomInfo", th.getMessage());
                        }
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: tN */
    public void m58939tN(String str) {
        if (qsH()) {
            NjR();
            PglSSManager pglSSManager = this.YFl;
            if (pglSSManager != null) {
                pglSSManager.reportNow(str);
            }
        }
    }

    /* JADX INFO: renamed from: vc */
    public long m58940vc() {
        if (!qsH()) {
            return 0L;
        }
        NjR();
        PglSSManager pglSSManager = this.YFl;
        if (pglSSManager != null) {
            return pglSSManager.getECForBidding();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: wN */
    public String m58941wN() {
        if (!qsH()) {
            return "";
        }
        NjR();
        PglSSManager pglSSManager = this.YFl;
        return pglSSManager != null ? pglSSManager.getSofChara() : "";
    }
}
