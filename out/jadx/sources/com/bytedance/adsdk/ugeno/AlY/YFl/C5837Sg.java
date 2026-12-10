package com.bytedance.adsdk.ugeno.AlY.YFl;

import com.bytedance.adsdk.ugeno.AlY.C5831Sg;
import com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.AlY.YFl.Sg */
/* JADX INFO: loaded from: classes13.dex */
public class C5837Sg extends YFl {
    private List<Object> qsH;

    public C5837Sg(AbstractViewOnTouchListenerC5858Sg abstractViewOnTouchListenerC5858Sg, String str, C5831Sg.YFl yFl) {
        super(abstractViewOnTouchListenerC5858Sg, str, yFl);
        this.qsH = new CopyOnWriteArrayList();
    }

    @Override // com.bytedance.adsdk.ugeno.AlY.YFl.YFl
    public void YFl() {
        Map<String, String> map = this.f63439vc;
        if (map == null || map.size() <= 0) {
            return;
        }
        YFl(this.f63439vc.get("name"));
    }

    public void YFl(String str) {
        Iterator<Object> it = this.qsH.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }
}
