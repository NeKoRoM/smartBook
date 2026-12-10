package com.bytedance.sdk.openadsdk.p189vc;

import com.bytedance.sdk.openadsdk.core.C6800tN;
import com.bytedance.sdk.openadsdk.core.pDU;
import com.json.C14170v8;
import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* JADX INFO: loaded from: classes11.dex */
public class YFl {
    private static volatile YFl YFl;
    private boolean AlY;
    private int[] DSW;

    /* JADX INFO: renamed from: EH */
    private int f67595EH;

    /* JADX INFO: renamed from: GA */
    private boolean f67596GA;
    private int[] NjR;

    /* JADX INFO: renamed from: Sg */
    private boolean f67597Sg;
    private int[] YoT;

    /* JADX INFO: renamed from: eT */
    private boolean f67598eT;

    /* JADX INFO: renamed from: lG */
    private boolean f67599lG;

    /* JADX INFO: renamed from: nc */
    private boolean f67600nc;
    private boolean pDU;
    private int[] qsH;
    private boolean rkt;

    /* JADX INFO: renamed from: tN */
    private boolean f67601tN;

    /* JADX INFO: renamed from: vc */
    private int[] f67602vc;

    /* JADX INFO: renamed from: wN */
    private int[] f67603wN;

    private YFl() {
        m60217Sg();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Sg */
    public int[] m60206Sg(String[] strArr) {
        return strArr.length > 0 ? m60210tN(strArr[0].split(StringUtils.COMMA)) : new int[0];
    }

    public static YFl YFl() {
        if (YFl == null) {
            synchronized (C6800tN.class) {
                try {
                    if (YFl == null) {
                        YFl = new YFl();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return YFl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean YFl(String[] strArr) {
        if (strArr.length == 2) {
            return "session".equals(strArr[1]);
        }
        if (strArr.length == 1) {
            return "session".equals(strArr[0]);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: tN */
    public int[] m60210tN(String[] strArr) {
        int length = strArr.length;
        int[] iArr = new int[length];
        int i3 = 0;
        for (String str : strArr) {
            try {
                int i4 = Integer.parseInt(str);
                iArr[i3] = i4;
                if (i4 > 0) {
                    i3++;
                }
            } catch (NumberFormatException unused) {
            }
        }
        if (i3 == length) {
            return iArr;
        }
        int[] iArr2 = new int[i3];
        System.arraycopy(iArr, 0, iArr2, 0, i3);
        return iArr2;
    }

    public int AlY() {
        return this.f67595EH;
    }

    public boolean DSW() {
        return this.f67601tN;
    }

    /* JADX INFO: renamed from: EH */
    public boolean m60215EH() {
        return this.f67598eT;
    }

    /* JADX INFO: renamed from: GA */
    public int[] m60216GA() {
        return this.NjR;
    }

    public int[] NjR() {
        return this.f67603wN;
    }

    /* JADX INFO: renamed from: Sg */
    public void m60217Sg() {
        pDU.m59522Sg().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.vc.YFl.1
            @Override // java.lang.Runnable
            public void run() {
                YFl.this.pDU = com.bytedance.sdk.openadsdk.aIu.YFl.YFl("feature_switch", false);
                if (YFl.this.pDU) {
                    try {
                        YFl.this.f67599lG = com.bytedance.sdk.openadsdk.aIu.YFl.YFl("exclude_banner_native", false);
                        YFl.this.f67595EH = com.bytedance.sdk.openadsdk.aIu.YFl.YFl("feature_timer_interval", 10000);
                        YFl.this.rkt = com.bytedance.sdk.openadsdk.aIu.YFl.YFl("enable_feature_cids", true);
                        String[] strArrSplit = com.bytedance.sdk.openadsdk.aIu.YFl.YFl("pag_ad_show_cnt", "1,3,5&session").split(C14170v8.i.f104244c);
                        String[] strArrSplit2 = com.bytedance.sdk.openadsdk.aIu.YFl.YFl("pag_ad_click_cnt", "1,3,5&session").split(C14170v8.i.f104244c);
                        String[] strArrSplit3 = com.bytedance.sdk.openadsdk.aIu.YFl.YFl("pag_video_play_cnt", "1,3,5&session").split(C14170v8.i.f104244c);
                        String[] strArrSplit4 = com.bytedance.sdk.openadsdk.aIu.YFl.YFl("pag_dislike_cnt", "1,3,5session").split(StringUtils.COMMA);
                        YFl yFl = YFl.this;
                        yFl.f67597Sg = yFl.YFl(strArrSplit);
                        YFl yFl2 = YFl.this;
                        yFl2.f67601tN = yFl2.YFl(strArrSplit2);
                        YFl yFl3 = YFl.this;
                        yFl3.AlY = yFl3.YFl(strArrSplit3);
                        YFl yFl4 = YFl.this;
                        yFl4.f67603wN = yFl4.m60206Sg(strArrSplit);
                        YFl yFl5 = YFl.this;
                        yFl5.f67602vc = yFl5.m60206Sg(strArrSplit2);
                        YFl yFl6 = YFl.this;
                        yFl6.DSW = yFl6.m60206Sg(strArrSplit3);
                        YFl yFl7 = YFl.this;
                        yFl7.YoT = yFl7.m60210tN(strArrSplit4);
                        String[] strArrSplit5 = com.bytedance.sdk.openadsdk.aIu.YFl.YFl("pag_landingPage_stay_time", "1,3,5&session").split(C14170v8.i.f104244c);
                        String[] strArrSplit6 = com.bytedance.sdk.openadsdk.aIu.YFl.YFl("pag_video_stay_time", "1,3,5&session").split(C14170v8.i.f104244c);
                        YFl yFl8 = YFl.this;
                        yFl8.f67600nc = yFl8.YFl(strArrSplit5);
                        YFl yFl9 = YFl.this;
                        yFl9.f67598eT = yFl9.YFl(strArrSplit6);
                        YFl yFl10 = YFl.this;
                        yFl10.qsH = yFl10.m60206Sg(strArrSplit5);
                        YFl yFl11 = YFl.this;
                        yFl11.NjR = yFl11.m60206Sg(strArrSplit6);
                        YFl.this.f67596GA = com.bytedance.sdk.openadsdk.aIu.YFl.YFl("pag_video_30p_session", true);
                    } catch (Throwable unused) {
                    }
                }
            }
        });
    }

    public boolean Wwa() {
        return this.f67599lG;
    }

    public int[] YoT() {
        return this.qsH;
    }

    /* JADX INFO: renamed from: eT */
    public int[] m60218eT() {
        return this.DSW;
    }

    /* JADX INFO: renamed from: lG */
    public boolean m60219lG() {
        return this.f67596GA;
    }

    /* JADX INFO: renamed from: nc */
    public int[] m60220nc() {
        return this.f67602vc;
    }

    public boolean pDU() {
        return this.f67600nc;
    }

    public boolean qsH() {
        return this.AlY;
    }

    public int[] rkt() {
        return this.YoT;
    }

    /* JADX INFO: renamed from: tN */
    public boolean m60221tN() {
        return this.pDU;
    }

    /* JADX INFO: renamed from: vc */
    public boolean m60222vc() {
        return this.f67597Sg;
    }

    /* JADX INFO: renamed from: wN */
    public boolean m60223wN() {
        return this.rkt;
    }
}
