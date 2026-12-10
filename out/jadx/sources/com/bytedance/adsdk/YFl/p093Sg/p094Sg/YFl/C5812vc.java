package com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl;

import com.bytedance.adsdk.YFl.p093Sg.AlY.EnumC5798tN;
import com.bytedance.adsdk.YFl.p093Sg.p096wN.YFl.C5823tN;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.adsdk.YFl.Sg.Sg.YFl.vc */
/* JADX INFO: loaded from: classes5.dex */
public class C5812vc extends AbstractC5808lG {
    public C5812vc() {
        super(EnumC5798tN.GT);
    }

    @Override // com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl
    public Object YFl(Map<String, JSONObject> map) {
        Object objYFl;
        Object objYFl2 = this.YFl.YFl(map);
        if (objYFl2 == null || (objYFl = this.f63402Sg.YFl(map)) == null) {
            return null;
        }
        return C5823tN.YFl(objYFl2, (Number) objYFl);
    }
}
