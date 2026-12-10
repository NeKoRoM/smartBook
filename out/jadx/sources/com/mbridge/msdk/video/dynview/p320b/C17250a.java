package com.mbridge.msdk.video.dynview.p320b;

import android.view.View;
import com.mbridge.msdk.video.dynview.C17252c;
import com.mbridge.msdk.video.dynview.p322d.InterfaceC17254a;
import com.mbridge.msdk.video.dynview.p323e.InterfaceC17259e;
import com.mbridge.msdk.video.dynview.p332j.C17274a;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: renamed from: com.mbridge.msdk.video.dynview.b.a */
/* JADX INFO: loaded from: classes8.dex */
public class C17250a {

    /* JADX INFO: renamed from: b */
    private static volatile C17250a f126040b;

    /* JADX INFO: renamed from: a */
    public InterfaceC17254a f126041a;

    private C17250a() {
    }

    /* JADX INFO: renamed from: a */
    public static C17250a m115112a() {
        C17250a c17250a;
        if (f126040b != null) {
            return f126040b;
        }
        synchronized (C17250a.class) {
            try {
                if (f126040b == null) {
                    f126040b = new C17250a();
                }
                c17250a = f126040b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c17250a;
    }

    /* JADX INFO: renamed from: a */
    public final void m115113a(View view, C17252c c17252c, Map map, InterfaceC17259e interfaceC17259e) {
        int iM115124h = c17252c.m115124h();
        if (iM115124h == 1) {
            C17274a c17274a = new C17274a();
            c17274a.m115261a(c17252c, view, map, interfaceC17259e);
            this.f126041a = c17274a.f126141a;
        } else {
            if (iM115124h == 2) {
                new C17274a().m115262b(c17252c, view, map, interfaceC17259e);
                return;
            }
            if (iM115124h == 4) {
                new C17274a().m115260a(c17252c, view, interfaceC17259e);
            } else if (iM115124h != 5) {
                interfaceC17259e.mo115176a(view, new ArrayList());
            } else {
                new C17274a().m115263c(c17252c, view, map, interfaceC17259e);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m115114b() {
        InterfaceC17254a interfaceC17254a = this.f126041a;
        if (interfaceC17254a != null) {
            interfaceC17254a.mo115171c();
        }
    }
}
