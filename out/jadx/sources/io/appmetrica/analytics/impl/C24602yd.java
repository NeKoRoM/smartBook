package io.appmetrica.analytics.impl;

import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.yd */
/* JADX INFO: loaded from: classes2.dex */
public final class C24602yd {
    /* JADX INFO: renamed from: a */
    public static final C24572x9 m145972a(C24602yd c24602yd, EnumC23487G9 enumC23487G9) {
        int i3;
        c24602yd.getClass();
        C24572x9 c24572x9 = new C24572x9();
        switch (enumC23487G9) {
            case UNKNOWN:
                i3 = 0;
                break;
            case APPSFLYER:
                i3 = 1;
                break;
            case ADJUST:
                i3 = 2;
                break;
            case KOCHAVA:
                i3 = 3;
                break;
            case TENJIN:
                i3 = 4;
                break;
            case AIRBRIDGE:
                i3 = 5;
                break;
            case SINGULAR:
                i3 = 6;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        c24572x9.f165956a = i3;
        return c24572x9;
    }
}
