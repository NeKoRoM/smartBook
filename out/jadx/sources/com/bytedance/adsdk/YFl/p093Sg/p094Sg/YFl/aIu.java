package com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl;

import com.bytedance.adsdk.YFl.p093Sg.AlY.EnumC5799vc;
import com.bytedance.adsdk.YFl.p093Sg.AlY.InterfaceC5800wN;
import com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class aIu implements YFl {
    private final String YFl;

    public aIu(String str) {
        this.YFl = str;
    }

    @Override // com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl
    /* JADX INFO: renamed from: Sg */
    public String mo56451Sg() {
        return "'" + this.YFl + "'";
    }

    @Override // com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl
    public InterfaceC5800wN YFl() {
        return EnumC5799vc.STRING;
    }

    @Override // com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl
    public Object YFl(Map<String, JSONObject> map) {
        return this.YFl;
    }

    public String toString() {
        return mo56451Sg();
    }
}
