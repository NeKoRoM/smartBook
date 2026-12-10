package com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl;

import com.bytedance.adsdk.YFl.p093Sg.AlY.EnumC5798tN;
import com.bytedance.adsdk.YFl.p093Sg.AlY.InterfaceC5800wN;
import com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class rkt implements YFl {
    private final EnumC5798tN YFl;

    public rkt(EnumC5798tN enumC5798tN) {
        this.YFl = enumC5798tN;
    }

    @Override // com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl
    /* JADX INFO: renamed from: Sg */
    public String mo56451Sg() {
        return this.YFl.YFl();
    }

    @Override // com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl
    public InterfaceC5800wN YFl() {
        return this.YFl;
    }

    @Override // com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl
    public Object YFl(Map<String, JSONObject> map) {
        throw new UnsupportedOperationException();
    }

    public String toString() {
        return mo56451Sg();
    }
}
