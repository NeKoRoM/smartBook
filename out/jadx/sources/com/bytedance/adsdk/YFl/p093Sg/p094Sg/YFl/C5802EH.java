package com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl;

import com.bytedance.adsdk.YFl.p093Sg.AlY.EnumC5799vc;
import com.bytedance.adsdk.YFl.p093Sg.AlY.InterfaceC5800wN;
import com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.adsdk.YFl.Sg.Sg.YFl.EH */
/* JADX INFO: loaded from: classes7.dex */
public class C5802EH implements YFl {
    private Number YFl;

    public C5802EH(String str) {
        if (str.indexOf(46) < 0) {
            try {
                this.YFl = Integer.valueOf(str);
            } catch (NumberFormatException unused) {
                this.YFl = Long.valueOf(str);
            }
        } else {
            Float fValueOf = Float.valueOf(str);
            this.YFl = fValueOf;
            if (Float.isInfinite(fValueOf.floatValue())) {
                this.YFl = Double.valueOf(str);
            }
        }
    }

    @Override // com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl
    /* JADX INFO: renamed from: Sg */
    public String mo56451Sg() {
        return this.YFl.toString();
    }

    @Override // com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl
    public InterfaceC5800wN YFl() {
        return EnumC5799vc.NUMBER;
    }

    @Override // com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl
    public Object YFl(Map<String, JSONObject> map) {
        return this.YFl;
    }

    public String toString() {
        return mo56451Sg();
    }
}
