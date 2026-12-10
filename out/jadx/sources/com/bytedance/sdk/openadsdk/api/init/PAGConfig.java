package com.bytedance.sdk.openadsdk.api.init;

import android.text.TextUtils;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.C5499tN;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.DSW.C5496tN;
import com.bytedance.sdk.component.DSW.AlY.C5911tN;
import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.openadsdk.InitConfig;
import com.bytedance.sdk.openadsdk.api.PAGConstant;
import com.bytedance.sdk.openadsdk.core.dXO;
import com.bytedance.sdk.openadsdk.utils.Sco;
import com.bytedance.sdk.openadsdk.utils.aIu;

/* JADX INFO: loaded from: classes14.dex */
public final class PAGConfig implements InitConfig {

    /* JADX INFO: renamed from: eT */
    private static String f65571eT;
    private String NjR;

    /* JADX INFO: renamed from: Sg */
    private boolean f65572Sg;
    private String YFl;

    /* JADX INFO: renamed from: nc */
    private String f65573nc;
    private boolean qsH;

    /* JADX INFO: renamed from: tN */
    private int f65574tN;
    private int AlY = -1;

    /* JADX INFO: renamed from: wN */
    private int f65576wN = -1;

    /* JADX INFO: renamed from: vc */
    private int f65575vc = -1;
    private int DSW = 0;

    /* JADX INFO: loaded from: classes12.dex */
    public static class Builder {
        private String[] NjR;

        /* JADX INFO: renamed from: Sg */
        private boolean f65577Sg;
        private String YFl;

        /* JADX INFO: renamed from: eT */
        private String f65578eT;

        /* JADX INFO: renamed from: nc */
        private String f65579nc;

        /* JADX INFO: renamed from: tN */
        private int f65580tN;
        private int AlY = -1;

        /* JADX INFO: renamed from: wN */
        private int f65582wN = -1;

        /* JADX INFO: renamed from: vc */
        private int f65581vc = -1;
        private int DSW = 0;
        private boolean qsH = false;

        public Builder appIcon(int i3) {
            this.f65580tN = i3;
            return this;
        }

        public Builder appId(String str) {
            this.YFl = str;
            return this;
        }

        public PAGConfig build() {
            PAGConfig pAGConfig = new PAGConfig();
            pAGConfig.m58222Sg(this.YFl);
            pAGConfig.m58218Sg(this.AlY);
            pAGConfig.YFl(this.f65580tN);
            pAGConfig.m58228wN(this.DSW);
            pAGConfig.m58223Sg(this.qsH);
            pAGConfig.m58224tN(this.f65582wN);
            pAGConfig.AlY(this.f65581vc);
            pAGConfig.YFl(this.f65577Sg);
            pAGConfig.m58227tN(this.f65579nc);
            pAGConfig.YFl(this.f65578eT);
            return pAGConfig;
        }

        public Builder debugLog(boolean z2) {
            this.f65577Sg = z2;
            return this;
        }

        public Builder needClearTaskReset(String... strArr) {
            this.NjR = strArr;
            return this;
        }

        public Builder setChildDirected(@PAGConstant.PAGChildDirectedType int i3) {
            this.AlY = i3;
            return this;
        }

        public Builder setDoNotSell(@PAGConstant.PAGDoNotSellType int i3) {
            this.f65581vc = i3;
            return this;
        }

        public Builder setGDPRConsent(@PAGConstant.PAGGDPRConsentType int i3) {
            this.f65582wN = i3;
            return this;
        }

        public Builder setPackageName(String str) {
            this.f65579nc = str;
            return this;
        }

        public Builder setUserData(String str) {
            this.f65578eT = str;
            return this;
        }

        public Builder supportMultiProcess(boolean z2) {
            this.qsH = z2;
            return this;
        }

        public Builder titleBarTheme(int i3) {
            this.DSW = i3;
            return this;
        }

        public Builder useTextureView(boolean z2) {
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void AlY(int i3) {
        if (i3 < -1 || i3 > 1) {
            i3 = -1;
        }
        this.f65575vc = i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Sg */
    public void m58218Sg(int i3) {
        if (i3 < -1 || i3 > 1) {
            i3 = -1;
        }
        this.AlY = i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Sg */
    public void m58222Sg(String str) {
        this.YFl = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Sg */
    public void m58223Sg(boolean z2) {
        this.qsH = z2;
        C5499tN.m55702g(z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(int i3) {
        this.f65574tN = i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(String str) {
        this.f65573nc = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl(boolean z2) {
        this.f65572Sg = z2;
    }

    public static void debugLog(boolean z2) {
        if (dXO.YFl() != null) {
            if (z2) {
                dXO.YFl().mo58650wN(1);
                dXO.YFl().YFl();
                return;
            }
            dXO.YFl().mo58650wN(0);
            C5911tN.YFl(C5911tN.YFl.OFF);
            YoT.m57492tN();
            C5496tN.m55683a();
            aIu.m60147Sg();
        }
    }

    public static int getChildDirected() {
        if (Sco.NjR("getCoppa")) {
            return dXO.YFl().mo58641Sg();
        }
        return -1;
    }

    public static int getDoNotSell() {
        if (Sco.NjR("getCCPA")) {
            return dXO.YFl().mo58647vc();
        }
        return -1;
    }

    public static int getGDPRConsent() {
        if (!Sco.NjR("getGdpr")) {
            return -1;
        }
        int iMo58644tN = dXO.YFl().mo58644tN();
        if (iMo58644tN == 1) {
            return 0;
        }
        if (iMo58644tN == 0) {
            return 1;
        }
        return iMo58644tN;
    }

    public static void setAppIconId(int i3) {
        if (dXO.YFl() != null) {
            dXO.YFl().mo58648vc(i3);
        }
    }

    public static void setChildDirected(@PAGConstant.PAGChildDirectedType int i3) {
        if (Sco.NjR("setCoppa")) {
            if (i3 < -1 || i3 > 1) {
                i3 = -1;
            }
            dXO.YFl().mo58642Sg(i3);
        }
    }

    public static void setDoNotSell(@PAGConstant.PAGDoNotSellType int i3) {
        if (Sco.NjR("setCCPA")) {
            if (i3 < -1 || i3 > 1) {
                i3 = -1;
            }
            dXO.YFl().AlY(i3);
        }
    }

    public static void setGDPRConsent(@PAGConstant.PAGGDPRConsentType int i3) {
        Sco.NjR("setGdpr");
        if (i3 < -1 || i3 > 1) {
            i3 = -1;
        }
        dXO.YFl().mo58645tN(i3);
    }

    public static void setPackageName(String str) {
        f65571eT = str;
    }

    public static void setUserData(String str) {
        if (dXO.YFl() != null) {
            dXO.YFl().mo58643Sg(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: tN */
    public void m58224tN(int i3) {
        if (i3 < -1 || i3 > 1) {
            i3 = -1;
        }
        this.f65576wN = i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: tN */
    public void m58227tN(String str) {
        this.NjR = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Deprecated
    /* JADX INFO: renamed from: wN */
    public void m58228wN(int i3) {
        this.DSW = i3;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public int getAppIconId() {
        return this.f65574tN;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public String getAppId() {
        return this.YFl;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public int getCcpa() {
        return this.f65575vc;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public int getCoppa() {
        return this.AlY;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public String getData() {
        return this.f65573nc;
    }

    public boolean getDebugLog() {
        return this.f65572Sg;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public int getGdpr() {
        return this.f65576wN;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public String getPackageName() {
        return TextUtils.isEmpty(this.NjR) ? f65571eT : this.NjR;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public int getTitleBarTheme() {
        return this.DSW;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public boolean isSupportMultiProcess() {
        return this.qsH;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public boolean isUseTextureView() {
        return true;
    }
}
