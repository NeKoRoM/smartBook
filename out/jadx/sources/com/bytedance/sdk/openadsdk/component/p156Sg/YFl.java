package com.bytedance.sdk.openadsdk.component.p156Sg;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.YFl.p153Sg.C6299Sg;
import com.bytedance.sdk.openadsdk.YFl.p153Sg.YFl.C6305Sg;
import com.bytedance.sdk.openadsdk.YFl.p153Sg.YFl.C6306tN;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdLoadListener;
import com.bytedance.sdk.openadsdk.common.InterfaceC6463wN;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.InterfaceC6741qO;
import com.bytedance.sdk.openadsdk.core.model.C6712Sg;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.model.aIu;
import com.bytedance.sdk.openadsdk.core.p161GA.YFl.C6613Sg;
import com.bytedance.sdk.openadsdk.core.qsH;
import com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver;
import com.bytedance.sdk.openadsdk.pDU.C6897tN;
import com.bytedance.sdk.openadsdk.utils.C6987zB;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class YFl {
    private static volatile YFl YFl;

    /* JADX INFO: renamed from: Sg */
    private final InterfaceC6741qO f65687Sg = C6707lG.m59192tN();

    private YFl() {
    }

    public static YFl YFl() {
        if (YFl == null) {
            synchronized (YFl.class) {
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

    public void YFl(final Context context, final AdSlot adSlot, final InterfaceC6463wN interfaceC6463wN) {
        final C6987zB c6987zBYFl = C6987zB.YFl();
        this.f65687Sg.YFl(adSlot, new aIu(), 5, new InterfaceC6741qO.YFl() { // from class: com.bytedance.sdk.openadsdk.component.Sg.YFl.1
            private PAGNativeAd YFl(Context context2, Wwa wwa, AdSlot adSlot2) {
                if (wwa.mo59266Ne() != 2) {
                    return new C6299Sg(context2, wwa, 5, adSlot2);
                }
                return wwa.BPI() != null ? new C6305Sg(context2, wwa, adSlot2) : new C6306tN(context2, wwa, adSlot2);
            }

            @Override // com.bytedance.sdk.openadsdk.core.InterfaceC6741qO.YFl
            public void YFl(int i3, String str) {
                interfaceC6463wN.onError(i3, str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.InterfaceC6741qO.YFl
            public void YFl(com.bytedance.sdk.openadsdk.core.model.YFl yFl, C6712Sg c6712Sg) {
                if (yFl.m59407tN() == null || yFl.m59407tN().isEmpty()) {
                    interfaceC6463wN.onError(-3, qsH.YFl(-3));
                    c6712Sg.YFl(-3);
                    C6712Sg.YFl(c6712Sg);
                    return;
                }
                List<Wwa> listM59407tN = yFl.m59407tN();
                ArrayList arrayList = new ArrayList(listM59407tN.size());
                for (Wwa wwa : listM59407tN) {
                    if (Wwa.m59383wN(wwa) || (wwa != null && wwa.mo59317jz())) {
                        PAGNativeAd pAGNativeAdYFl = YFl(context, wwa, adSlot);
                        if (interfaceC6463wN instanceof PAGNativeAdLoadListener) {
                            arrayList.add(pAGNativeAdYFl);
                        }
                    }
                    if (Wwa.m59383wN(wwa) && wwa.BPI() != null && wwa.BPI().m55741v() != null) {
                        if (C6707lG.AlY().mo59683wN(String.valueOf(wwa.mo59319kU())) && C6707lG.AlY().Cqy()) {
                            if (wwa.BPI() != null) {
                                wwa.BPI().m55714I(1);
                            }
                            if (wwa.mo59301dc() != null) {
                                wwa.mo59301dc().m55714I(1);
                            }
                            C6613Sg c6613SgYFl = Wwa.YFl(CacheDirFactory.getICacheDir(wwa.dBO()).mo55623tN(), wwa);
                            c6613SgYFl.YFl("material_meta", wwa);
                            c6613SgYFl.YFl("ad_slot", adSlot);
                            com.bytedance.sdk.openadsdk.core.p161GA.p164wN.YFl.YFl(c6613SgYFl, null);
                        }
                        IPMiBroadcastReceiver.YFl(context, wwa);
                    }
                }
                if (!(interfaceC6463wN instanceof PAGNativeAdLoadListener) || arrayList.isEmpty()) {
                    interfaceC6463wN.onError(-4, qsH.YFl(-4));
                    c6712Sg.YFl(-4);
                    C6712Sg.YFl(c6712Sg);
                    return;
                }
                AdSlot adSlot2 = adSlot;
                if (adSlot2 != null && !TextUtils.isEmpty(adSlot2.getBidAdm())) {
                    C6897tN.YFl(listM59407tN.get(0), c6987zBYFl.m60195tN());
                }
                InterfaceC6463wN interfaceC6463wN2 = interfaceC6463wN;
                if (interfaceC6463wN2 instanceof PAGNativeAdLoadListener) {
                    ((PAGNativeAdLoadListener) interfaceC6463wN2).onAdLoaded(arrayList.get(0));
                }
                if (c6712Sg.m59227wN() == null || c6712Sg.m59227wN().isEmpty()) {
                    return;
                }
                C6712Sg.YFl(c6712Sg);
            }
        });
    }
}
