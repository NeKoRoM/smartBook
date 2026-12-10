package com.bytedance.sdk.openadsdk.core;

import android.text.TextUtils;
import com.unity3d.services.UnityAdsConstants;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes13.dex */
public class VOe {
    public static ConcurrentHashMap<Integer, VOe> YFl = new ConcurrentHashMap<>();
    private int AlY;

    /* JADX INFO: renamed from: Sg */
    private String f66321Sg = "";

    /* JADX INFO: renamed from: tN */
    private String f66322tN = "";

    /* JADX INFO: renamed from: vc */
    private String f66323vc;

    /* JADX INFO: renamed from: wN */
    private int f66324wN;

    /* JADX INFO: renamed from: Sg */
    public static void m58967Sg(com.bytedance.sdk.openadsdk.core.model.Wwa wwa) {
        if (wwa == null || TextUtils.isEmpty(wwa.uGS())) {
            return;
        }
        int iMo59319kU = wwa.mo59319kU();
        Integer numValueOf = Integer.valueOf(iMo59319kU);
        if (iMo59319kU == 0) {
            return;
        }
        if (YFl == null) {
            YFl = new ConcurrentHashMap<>();
        }
        VOe vOe = YFl.containsKey(numValueOf) ? YFl.get(numValueOf) : null;
        if (vOe == null) {
            vOe = new VOe();
        }
        String strIvp = wwa.ivp();
        if (TextUtils.isEmpty(strIvp) || !strIvp.equals(vOe.YFl())) {
            vOe.m58970vc();
            vOe.YFl(wwa);
            YFl.put(numValueOf, vOe);
        }
    }

    /* JADX INFO: renamed from: tN */
    public static void m58968tN(int i3) {
        VOe vOe;
        if (i3 == 0) {
            return;
        }
        if (YFl == null) {
            YFl = new ConcurrentHashMap<>();
        }
        if (!YFl.containsKey(Integer.valueOf(i3)) || (vOe = YFl.get(Integer.valueOf(i3))) == null) {
            return;
        }
        vOe.m58972Sg(1);
    }

    /* JADX INFO: renamed from: tN */
    public static void m58969tN(com.bytedance.sdk.openadsdk.core.model.Wwa wwa) {
        VOe vOe;
        if (wwa == null) {
            return;
        }
        int iMo59319kU = wwa.mo59319kU();
        Integer numValueOf = Integer.valueOf(iMo59319kU);
        if (iMo59319kU == 0) {
            return;
        }
        if (YFl == null) {
            YFl = new ConcurrentHashMap<>();
        }
        if (!YFl.containsKey(numValueOf) || (vOe = YFl.get(numValueOf)) == null) {
            return;
        }
        vOe.YFl(1);
    }

    /* JADX INFO: renamed from: vc */
    private void m58970vc() {
        this.f66321Sg = "";
        this.f66322tN = "";
        this.AlY = 0;
        this.f66324wN = 0;
    }

    public int AlY() {
        return this.AlY;
    }

    /* JADX INFO: renamed from: Sg */
    public String m58971Sg() {
        return this.f66321Sg;
    }

    /* JADX INFO: renamed from: Sg */
    public void m58972Sg(int i3) {
        this.f66324wN = i3;
    }

    public String YFl() {
        return this.f66323vc;
    }

    public void YFl(int i3) {
        this.AlY = i3;
    }

    public void YFl(com.bytedance.sdk.openadsdk.core.model.Wwa wwa) {
        if (wwa != null) {
            String strIvp = wwa.ivp();
            if (!TextUtils.isEmpty(strIvp)) {
                this.f66323vc = strIvp;
            }
            String strCqy = wwa.Cqy();
            if (TextUtils.isEmpty(strCqy) && wwa.mo59368yn()) {
                strCqy = wwa.mo59235Af().NjR();
            }
            if (!TextUtils.isEmpty(strCqy)) {
                String[] strArrSplit = strCqy.split(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH);
                if (strArrSplit.length >= 3) {
                    this.f66321Sg = strArrSplit[2];
                }
            }
            if (wwa.mo59314in() == null || TextUtils.isEmpty(wwa.mo59314in().m59505tN())) {
                return;
            }
            this.f66322tN = wwa.mo59314in().m59505tN();
        }
    }

    /* JADX INFO: renamed from: tN */
    public String m58973tN() {
        return this.f66322tN;
    }

    /* JADX INFO: renamed from: wN */
    public int m58974wN() {
        return this.f66324wN;
    }
}
