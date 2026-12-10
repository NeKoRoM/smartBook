package com.mbridge.msdk.tracker.network.toolbox;

import android.os.Handler;
import android.os.Looper;
import com.mbridge.msdk.tracker.network.C17151g;
import com.mbridge.msdk.tracker.network.C17180v;
import com.mbridge.msdk.tracker.network.InterfaceC17146b;
import com.mbridge.msdk.tracker.network.InterfaceC17158n;
import com.mbridge.msdk.tracker.network.InterfaceC17182x;

/* JADX INFO: renamed from: com.mbridge.msdk.tracker.network.toolbox.n */
/* JADX INFO: loaded from: classes3.dex */
public final class C17178n {
    /* JADX INFO: renamed from: a */
    public static C17180v m114755a(InterfaceC17158n interfaceC17158n, InterfaceC17182x interfaceC17182x, int i3, InterfaceC17146b interfaceC17146b) {
        if (interfaceC17158n == null) {
            interfaceC17158n = new C17166b(new C17172h());
        }
        if (interfaceC17182x == null) {
            interfaceC17182x = new C17151g(new Handler(Looper.getMainLooper()));
        }
        if (i3 <= 0) {
            i3 = 4;
        }
        if (interfaceC17146b == null) {
            interfaceC17146b = new C17174j();
        }
        return new C17180v(interfaceC17158n, interfaceC17182x, i3, interfaceC17146b);
    }
}
