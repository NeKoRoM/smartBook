package com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl;

import com.bytedance.adsdk.YFl.p093Sg.AlY.EnumC5798tN;
import com.bytedance.adsdk.YFl.p093Sg.p096wN.YFl.C5823tN;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public class qsH extends AbstractC5808lG {
    public qsH() {
        super(EnumC5798tN.LT_EQ);
    }

    @Override // com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl
    public Object YFl(Map<String, JSONObject> map) {
        Object objYFl;
        Object objYFl2 = this.YFl.YFl(map);
        if (objYFl2 == null || (objYFl = this.f63402Sg.YFl(map)) == null) {
            return null;
        }
        return Boolean.valueOf(!((Boolean) C5823tN.YFl(objYFl2, (Number) objYFl)).booleanValue());
    }
}
