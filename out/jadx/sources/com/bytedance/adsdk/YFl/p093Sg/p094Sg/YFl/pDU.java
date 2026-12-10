package com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl;

import com.bytedance.adsdk.YFl.p093Sg.AlY.EnumC5798tN;
import com.bytedance.adsdk.YFl.p093Sg.p096wN.YFl.C5822Sg;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class pDU extends AbstractC5808lG {
    public pDU() {
        super(EnumC5798tN.NOT_EQ);
    }

    @Override // com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl
    public Object YFl(Map<String, JSONObject> map) {
        Object objYFl = this.YFl.YFl(map);
        Object objYFl2 = this.f63402Sg.YFl(map);
        if (objYFl == null && objYFl2 == null) {
            return Boolean.FALSE;
        }
        if (objYFl == null && objYFl2 != null) {
            return Boolean.TRUE;
        }
        if (objYFl == null || objYFl2 != null) {
            return ((objYFl instanceof Number) && (objYFl2 instanceof Number)) ? Boolean.valueOf(!C5822Sg.YFl((Number) objYFl, (Number) objYFl2)) : Boolean.valueOf(!objYFl.equals(objYFl2));
        }
        return Boolean.TRUE;
    }
}
