package com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl;

import com.bytedance.adsdk.YFl.p093Sg.AlY.EnumC5799vc;
import com.bytedance.adsdk.YFl.p093Sg.AlY.InterfaceC5800wN;
import com.bytedance.adsdk.YFl.p093Sg.p094Sg.InterfaceC5801Sg;
import com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.adsdk.YFl.Sg.Sg.YFl.qO */
/* JADX INFO: loaded from: classes3.dex */
public class C5810qO implements InterfaceC5801Sg {

    /* JADX INFO: renamed from: Sg */
    private YFl f63406Sg;
    private YFl YFl;

    /* JADX INFO: renamed from: tN */
    private YFl f63407tN;

    @Override // com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl
    /* JADX INFO: renamed from: Sg */
    public String mo56451Sg() {
        return this.YFl.mo56451Sg() + "?" + this.f63406Sg.mo56451Sg() + StringUtils.PROCESS_POSTFIX_DELIMITER + this.f63407tN.mo56451Sg();
    }

    @Override // com.bytedance.adsdk.YFl.p093Sg.p094Sg.InterfaceC5801Sg
    /* JADX INFO: renamed from: Sg */
    public void mo56449Sg(YFl yFl) {
        this.f63406Sg = yFl;
    }

    @Override // com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl
    public InterfaceC5800wN YFl() {
        return EnumC5799vc.OPERATOR_RESULT;
    }

    @Override // com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl
    public Object YFl(Map<String, JSONObject> map) {
        Object objYFl = this.YFl.YFl(map);
        if (objYFl == null) {
            return null;
        }
        return ((Boolean) objYFl).booleanValue() ? this.f63406Sg.YFl(map) : this.f63407tN.YFl(map);
    }

    @Override // com.bytedance.adsdk.YFl.p093Sg.p094Sg.InterfaceC5801Sg
    public void YFl(YFl yFl) {
        this.YFl = yFl;
    }

    @Override // com.bytedance.adsdk.YFl.p093Sg.p094Sg.InterfaceC5801Sg
    /* JADX INFO: renamed from: tN */
    public void mo56450tN(YFl yFl) {
        this.f63407tN = yFl;
    }

    public String toString() {
        return mo56451Sg();
    }
}
