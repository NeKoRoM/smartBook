package com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl;

import com.bytedance.adsdk.YFl.p093Sg.AlY.EnumC5798tN;
import com.bytedance.adsdk.YFl.p093Sg.p096wN.YFl.qsH;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class Wwa extends AbstractC5808lG {
    private static final ThreadLocal<StringBuilder> AlY = new ThreadLocal<StringBuilder>() { // from class: com.bytedance.adsdk.YFl.Sg.Sg.YFl.Wwa.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
        public StringBuilder initialValue() {
            return new StringBuilder();
        }
    };

    public Wwa() {
        super(EnumC5798tN.PLUS);
    }

    @Override // com.bytedance.adsdk.YFl.p093Sg.p094Sg.YFl
    public Object YFl(Map<String, JSONObject> map) {
        Object objYFl;
        Object objYFl2 = this.YFl.YFl(map);
        if (objYFl2 == null || (objYFl = this.f63402Sg.YFl(map)) == null) {
            return null;
        }
        if (!(objYFl2 instanceof String) && !(objYFl instanceof String)) {
            return qsH.YFl((Number) objYFl2, (Number) objYFl);
        }
        StringBuilder sb = AlY.get();
        sb.append(objYFl2);
        sb.append(objYFl);
        String string = sb.toString();
        sb.setLength(0);
        return string;
    }
}
