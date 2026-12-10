package com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl;

import com.bytedance.adsdk.YFl.p093Sg.AlY.EnumC5798tN;
import com.bytedance.adsdk.YFl.p093Sg.p096wN.YFl.C5824vc;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes11.dex */
public class YoT extends AbstractC5808lG {
    public YoT() {
        super(EnumC5798tN.MOD);
    }

    @Override // com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl
    public Object YFl(Map<String, JSONObject> map) {
        Object objYFl;
        Object objYFl2 = this.YFl.YFl(map);
        if (objYFl2 == null || (objYFl = this.f63402Sg.YFl(map)) == null) {
            return null;
        }
        return C5824vc.YFl((Number) objYFl2, (Number) objYFl);
    }
}
