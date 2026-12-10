package com.caverock.androidsvg;

import android.graphics.Canvas;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
class CanvasLegacy {

    /* JADX INFO: renamed from: a */
    static final int f67703a;

    /* JADX INFO: renamed from: b */
    private static final Method f67704b;

    static {
        try {
            f67703a = ((Integer) Canvas.class.getField("MATRIX_SAVE_FLAG").get(null)).intValue();
            f67704b = Canvas.class.getMethod("save", Integer.TYPE);
        } catch (Throwable th) {
            throw m60279a(th);
        }
    }

    /* JADX INFO: renamed from: a */
    private static RuntimeException m60279a(Throwable th) {
        if (th != null) {
            return (RuntimeException) m60280b(th);
        }
        throw new NullPointerException("t");
    }

    /* JADX INFO: renamed from: b */
    private static Throwable m60280b(Throwable th) throws Throwable {
        throw th;
    }
}
