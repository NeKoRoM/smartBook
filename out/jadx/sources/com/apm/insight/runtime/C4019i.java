package com.apm.insight.runtime;

import android.content.Context;
import com.apm.insight.ICommonParams;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.apm.insight.runtime.i */
/* JADX INFO: loaded from: classes13.dex */
public class C4019i {
    /* JADX INFO: renamed from: a */
    public static C4014d m45345a(Context context) {
        return new C4014d(context, new ICommonParams() { // from class: com.apm.insight.runtime.i.1
            @Override // com.apm.insight.ICommonParams
            public Map<String, Object> getCommonParams() {
                return new HashMap();
            }

            @Override // com.apm.insight.ICommonParams
            public String getDeviceId() {
                return null;
            }

            @Override // com.apm.insight.ICommonParams
            public List<String> getPatchInfo() {
                return null;
            }

            @Override // com.apm.insight.ICommonParams
            public Map<String, Integer> getPluginInfo() {
                return null;
            }

            @Override // com.apm.insight.ICommonParams
            public String getSessionId() {
                return null;
            }

            @Override // com.apm.insight.ICommonParams
            public long getUserId() {
                return 0L;
            }
        });
    }
}
