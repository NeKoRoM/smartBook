package com.mbridge.msdk.dycreator.p239d;

import com.mbridge.msdk.dycreator.p243g.AbstractC16285a;
import com.mbridge.msdk.dycreator.p243g.C16287c;
import com.mbridge.msdk.dycreator.p243g.C16288d;
import com.mbridge.msdk.dycreator.p243g.C16290f;
import com.mbridge.msdk.dycreator.p243g.C16292h;

/* JADX INFO: renamed from: com.mbridge.msdk.dycreator.d.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C16275a {

    /* JADX INFO: renamed from: a */
    private static volatile C16275a f122573a;

    /* JADX INFO: renamed from: com.mbridge.msdk.dycreator.d.a$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes6.dex */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f122574a;

        static {
            int[] iArr = new int[a.values().length];
            f122574a = iArr;
            try {
                iArr[a.VIEW_OBSERVER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f122574a[a.CLICK_OBSERVER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f122574a[a.EFFECT_OBSERVER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f122574a[a.REPORT_OBSERVER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.dycreator.d.a$a */
    /* JADX INFO: loaded from: classes8.dex */
    public enum a {
        VIEW_OBSERVER,
        CLICK_OBSERVER,
        EFFECT_OBSERVER,
        REPORT_OBSERVER
    }

    private C16275a() {
    }

    /* JADX INFO: renamed from: a */
    public static C16275a m111824a() {
        if (f122573a == null) {
            synchronized (C16275a.class) {
                try {
                    if (f122573a == null) {
                        f122573a = new C16275a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f122573a;
    }

    /* JADX INFO: renamed from: a */
    public final <T extends AbstractC16285a> T m111825a(a aVar) {
        int i3 = AnonymousClass1.f122574a[aVar.ordinal()];
        if (i3 == 1) {
            return new C16288d();
        }
        if (i3 == 2) {
            return new C16287c();
        }
        if (i3 == 3) {
            return new C16290f();
        }
        if (i3 != 4) {
            return null;
        }
        return new C16292h();
    }
}
