package com.bytedance.sdk.component.p138wN.YFl;

import com.bytedance.sdk.component.p138wN.NjR;
import com.bytedance.sdk.component.p138wN.YoT;
import com.bytedance.sdk.component.p138wN.p140tN.p143tN.C6216tN;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: com.bytedance.sdk.component.wN.YFl.Sg */
/* JADX INFO: loaded from: classes6.dex */
public class C6195Sg {
    public static YoT YFl() {
        return new YoT() { // from class: com.bytedance.sdk.component.wN.YFl.Sg.1
            private WeakHashMap<String, String> YFl = new WeakHashMap<>();

            private String YFl(String str) {
                String str2 = this.YFl.get(str);
                if (str2 != null) {
                    return str2;
                }
                String strYFl = C6216tN.YFl(str);
                this.YFl.put(str, strYFl);
                return strYFl;
            }

            @Override // com.bytedance.sdk.component.p138wN.YoT
            /* JADX INFO: renamed from: Sg */
            public String mo57730Sg(NjR njR) {
                return YFl(njR.YFl());
            }

            @Override // com.bytedance.sdk.component.p138wN.YoT
            public String YFl(NjR njR) {
                return YFl(njR.YFl() + "#width=" + njR.mo57713Sg() + "#height=" + njR.mo57714tN() + "#scaletype=" + njR.AlY() + "#bitmapConfig=" + njR.mo57715vc());
            }
        };
    }
}
