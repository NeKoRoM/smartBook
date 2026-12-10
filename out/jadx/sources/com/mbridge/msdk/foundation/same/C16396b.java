package com.mbridge.msdk.foundation.same;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.tools.C16491ah;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.b */
/* JADX INFO: loaded from: classes2.dex */
public class C16396b {

    /* JADX INFO: renamed from: a */
    private static volatile C16396b f123120a;

    /* JADX INFO: renamed from: b */
    private Boolean f123121b = null;

    private C16396b() {
    }

    /* JADX INFO: renamed from: a */
    public static C16396b m112487a() {
        if (f123120a == null) {
            synchronized (C16396b.class) {
                try {
                    if (f123120a == null) {
                        f123120a = new C16396b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f123120a;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m112488a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (str.equals("new_bridge_reward_video")) {
            boolean zM112989a = C16491ah.m112977a().m112989a("new_bridge_reward_video", false, false);
            this.f123121b = Boolean.valueOf(zM112989a);
            return zM112989a;
        }
        if (str.equals("new_bridge_reward_show")) {
            return C16491ah.m112977a().m112989a("new_bridge_reward_show", false, false);
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final Boolean m112489b() {
        return this.f123121b;
    }
}
