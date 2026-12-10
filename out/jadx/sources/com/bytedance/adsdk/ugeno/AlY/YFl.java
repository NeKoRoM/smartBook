package com.bytedance.adsdk.ugeno.AlY;

import android.content.Context;
import com.bytedance.adsdk.ugeno.AlY.p098Sg.C5832Sg;
import com.bytedance.adsdk.ugeno.AlY.p098Sg.C5833tN;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class YFl implements AlY {
    @Override // com.bytedance.adsdk.ugeno.AlY.AlY
    public List<C5839tN> YFl() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C5839tN("slide") { // from class: com.bytedance.adsdk.ugeno.AlY.YFl.1
            @Override // com.bytedance.adsdk.ugeno.AlY.C5839tN
            public com.bytedance.adsdk.ugeno.AlY.p098Sg.YFl YFl(Context context) {
                return new C5832Sg(context);
            }
        });
        arrayList.add(new C5839tN("tap") { // from class: com.bytedance.adsdk.ugeno.AlY.YFl.2
            @Override // com.bytedance.adsdk.ugeno.AlY.C5839tN
            public com.bytedance.adsdk.ugeno.AlY.p098Sg.YFl YFl(Context context) {
                return new C5833tN(context);
            }
        });
        arrayList.add(new C5839tN("timer") { // from class: com.bytedance.adsdk.ugeno.AlY.YFl.3
            @Override // com.bytedance.adsdk.ugeno.AlY.C5839tN
            public com.bytedance.adsdk.ugeno.AlY.p098Sg.YFl YFl(Context context) {
                return new com.bytedance.adsdk.ugeno.AlY.p098Sg.AlY(context);
            }
        });
        return arrayList;
    }
}
