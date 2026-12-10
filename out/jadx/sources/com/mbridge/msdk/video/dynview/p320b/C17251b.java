package com.mbridge.msdk.video.dynview.p320b;

import android.view.View;
import com.mbridge.msdk.video.dynview.C17252c;
import com.mbridge.msdk.video.dynview.p332j.C17275b;
import java.util.Map;

/* JADX INFO: renamed from: com.mbridge.msdk.video.dynview.b.b */
/* JADX INFO: loaded from: classes9.dex */
public class C17251b {

    /* JADX INFO: renamed from: a */
    private static volatile C17251b f126042a;

    private C17251b() {
    }

    /* JADX INFO: renamed from: a */
    public static C17251b m115115a() {
        C17251b c17251b;
        if (f126042a != null) {
            return f126042a;
        }
        synchronized (C17251b.class) {
            try {
                if (f126042a == null) {
                    f126042a = new C17251b();
                }
                c17251b = f126042a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c17251b;
    }

    /* JADX INFO: renamed from: a */
    public final void m115116a(View view, C17252c c17252c, Map<String, Object> map) {
        if (c17252c == null) {
            return;
        }
        int iM115124h = c17252c.m115124h();
        if (iM115124h == 1) {
            new C17275b().m115268a(view, map);
            return;
        }
        if (iM115124h == 2) {
            new C17275b().m115267a(view, c17252c, map);
            return;
        }
        if (iM115124h == 3) {
            new C17275b().m115266a(view, c17252c);
        } else if (iM115124h == 4) {
            new C17275b().m115269b(view, c17252c, map);
        } else {
            if (iM115124h != 5) {
                return;
            }
            new C17275b();
        }
    }
}
