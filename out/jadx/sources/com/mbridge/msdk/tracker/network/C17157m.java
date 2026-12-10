package com.mbridge.msdk.tracker.network;

import com.mbridge.msdk.tracker.network.toolbox.C17166b;
import com.mbridge.msdk.tracker.network.toolbox.C17174j;
import com.mbridge.msdk.tracker.network.toolbox.C17175k;
import com.mbridge.msdk.tracker.network.toolbox.C17178n;

/* JADX INFO: renamed from: com.mbridge.msdk.tracker.network.m */
/* JADX INFO: loaded from: classes10.dex */
public class C17157m {

    /* JADX INFO: renamed from: a */
    private static final String f125585a = "m";

    /* JADX INFO: renamed from: b */
    private static volatile C17157m f125586b;

    /* JADX INFO: renamed from: c */
    private C17180v f125587c;

    private C17157m() {
    }

    /* JADX INFO: renamed from: a */
    public static C17157m m114680a() {
        if (f125586b == null) {
            synchronized (C17157m.class) {
                try {
                    if (f125586b == null) {
                        f125586b = new C17157m();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f125586b;
    }

    /* JADX INFO: renamed from: b */
    public final C17180v m114681b() {
        if (this.f125587c == null) {
            C17180v c17180vM114755a = C17178n.m114755a(new C17166b(new C17175k()), null, 10, new C17174j());
            this.f125587c = c17180vM114755a;
            c17180vM114755a.m114802a();
        }
        return this.f125587c;
    }
}
