package com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl;

import com.bytedance.adsdk.YFl.p093Sg.AlY.EnumC5799vc;
import com.bytedance.adsdk.YFl.p093Sg.AlY.InterfaceC5800wN;
import com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl;
import com.json.C14170v8;
import com.json.mediationsdk.metadata.C13781a;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class DSW implements YFl {
    private final Object YFl;

    public DSW(String str) {
        if (str.equalsIgnoreCase(C13781a.f101796g)) {
            this.YFl = Boolean.TRUE;
        } else if (str.equalsIgnoreCase("false")) {
            this.YFl = Boolean.FALSE;
        } else {
            if (!str.equalsIgnoreCase("null")) {
                throw new IllegalArgumentException();
            }
            this.YFl = null;
        }
    }

    @Override // com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl
    /* JADX INFO: renamed from: Sg */
    public String mo56451Sg() {
        Object obj = this.YFl;
        return obj != null ? obj.toString() : "NULL";
    }

    @Override // com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl
    public InterfaceC5800wN YFl() {
        return EnumC5799vc.CONSTANT;
    }

    @Override // com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl
    public Object YFl(Map<String, JSONObject> map) {
        return this.YFl;
    }

    public String toString() {
        return "KeywordNode [keywordValue=" + this.YFl + C14170v8.i.f104248e;
    }
}
