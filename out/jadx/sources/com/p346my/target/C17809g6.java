package com.p346my.target;

import android.content.Context;
import android.text.TextUtils;
import com.p346my.target.common.MyTargetConfig;
import com.p346my.tracker.MyTracker;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.my.target.g6 */
/* JADX INFO: loaded from: classes8.dex */
public final class C17809g6 extends AbstractC17987q1 {

    /* JADX INFO: renamed from: com.my.target.g6$a */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final String f128142a;

        static {
            String id;
            try {
                id = MyTracker.getTrackerConfig().getId();
                if (TextUtils.isEmpty(id)) {
                    AbstractC17864ja.m117087a("MyTrackerHelper: myTracker id is empty");
                    id = null;
                }
            } catch (Throwable th) {
                AbstractC17864ja.m117087a("MyTrackerHelper: Error occurred while working with myTracker, " + th.getMessage());
            }
            f128142a = id;
        }
    }

    /* JADX INFO: renamed from: a */
    public Map m116850a(MyTargetConfig myTargetConfig, Context context) {
        HashMap map = new HashMap();
        String str = a.f128142a;
        if (str != null) {
            map.put("mtr_id", str);
        }
        return map;
    }
}
