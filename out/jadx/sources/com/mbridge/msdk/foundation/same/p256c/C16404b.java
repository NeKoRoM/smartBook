package com.mbridge.msdk.foundation.same.p256c;

import android.content.Context;
import android.graphics.Bitmap;
import com.mbridge.msdk.foundation.tools.C16494ak;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.c.b */
/* JADX INFO: loaded from: classes9.dex */
public final class C16404b {

    /* JADX INFO: renamed from: a */
    private static C16404b f123146a;

    private C16404b(Context context) {
    }

    /* JADX INFO: renamed from: a */
    public static C16404b m112516a(Context context) {
        if (f123146a == null) {
            f123146a = new C16404b(context);
        }
        return f123146a;
    }

    /* JADX INFO: renamed from: a */
    public final Bitmap m112517a(String str) {
        if (C16494ak.m113082k(str)) {
            return null;
        }
        return C16406d.a.f123155a.m112525a(str);
    }

    /* JADX INFO: renamed from: a */
    public final void m112518a(String str, InterfaceC16405c interfaceC16405c) {
        C16406d.a.f123155a.m112526a(str, null, interfaceC16405c);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m112519b(String str) {
        if (C16494ak.m113082k(str)) {
            return false;
        }
        return C16406d.a.f123155a.m112527b(str);
    }
}
