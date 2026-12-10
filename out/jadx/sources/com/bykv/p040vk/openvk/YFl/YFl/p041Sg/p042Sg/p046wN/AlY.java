package com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.p046wN;

import android.text.TextUtils;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.C5499tN;
import com.bytedance.sdk.component.p114Sg.YFl.AbstractC5940EH;
import com.bytedance.sdk.component.p114Sg.YFl.AbstractC5941GA;
import com.bytedance.sdk.component.p114Sg.YFl.AbstractC5951eT;
import java.util.Map;

/* JADX INFO: loaded from: classes14.dex */
public class AlY implements InterfaceC5482Sg {

    /* JADX INFO: renamed from: a */
    private AbstractC5951eT f62214a;

    public AlY() {
        this.f62214a = null;
        this.f62214a = C5499tN.m55696a();
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.p046wN.InterfaceC5482Sg
    /* JADX INFO: renamed from: a */
    public YFl mo55552a(C5485wN c5485wN) {
        AbstractC5941GA.YFl yFl = new AbstractC5941GA.YFl();
        try {
            Map map = c5485wN.f62223e;
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    if (!TextUtils.isEmpty(str)) {
                        String str2 = (String) entry.getValue();
                        if (str2 == null) {
                            str2 = "";
                        }
                        yFl.m56830Sg(str, str2);
                    }
                }
            }
            AbstractC5940EH abstractC5940EHMo56832Sg = this.f62214a.YFl(yFl.m56829Sg(c5485wN.f62220b).YFl().YFl("videoPreloadLowVersion").YFl(6).m56831Sg()).mo56832Sg();
            abstractC5940EHMo56832Sg.mo56822tN();
            return new C5484vc(abstractC5940EHMo56832Sg, c5485wN);
        } catch (Throwable unused) {
            return null;
        }
    }
}
