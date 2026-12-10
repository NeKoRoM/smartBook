package com.mbridge.msdk.video.dynview;

import android.view.View;
import com.mbridge.msdk.video.dynview.p323e.InterfaceC17262h;
import com.mbridge.msdk.video.dynview.p327h.C17267a;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.mbridge.msdk.video.dynview.b */
/* JADX INFO: loaded from: classes10.dex */
public class C17249b {

    /* JADX INFO: renamed from: b */
    private static volatile C17249b f126038b;

    /* JADX INFO: renamed from: a */
    public Map<String, SoftReference<View>> f126039a = new HashMap();

    private C17249b() {
    }

    /* JADX INFO: renamed from: a */
    public static C17249b m115109a() {
        C17249b c17249b;
        if (f126038b != null) {
            return f126038b;
        }
        synchronized (C17249b.class) {
            try {
                if (f126038b == null) {
                    f126038b = new C17249b();
                }
                c17249b = f126038b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c17249b;
    }

    /* JADX INFO: renamed from: a */
    public final void m115110a(C17252c c17252c, InterfaceC17262h interfaceC17262h) {
        new C17267a(c17252c, interfaceC17262h, new HashMap());
    }

    /* JADX INFO: renamed from: a */
    public final void m115111a(C17252c c17252c, InterfaceC17262h interfaceC17262h, Map<String, Object> map) {
        new C17267a(c17252c, interfaceC17262h, map);
    }
}
