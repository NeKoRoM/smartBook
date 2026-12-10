package com.bytedance.adsdk.p085Sg;

import com.bytedance.component.sdk.annotation.RestrictTo;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class aIu {

    /* JADX INFO: renamed from: Sg */
    private boolean f63143Sg;
    private final Map<String, String> YFl;

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* JADX INFO: renamed from: Sg */
    public final String m56257Sg(String str, String str2) {
        if (this.f63143Sg && this.YFl.containsKey(str2)) {
            return this.YFl.get(str2);
        }
        String strYFl = YFl(str, str2);
        if (this.f63143Sg) {
            this.YFl.put(str2, strYFl);
        }
        return strYFl;
    }

    public String YFl(String str) {
        return str;
    }

    public String YFl(String str, String str2) {
        return YFl(str2);
    }
}
