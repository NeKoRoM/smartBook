package io.appmetrica.analytics.impl;

import kotlin.text.Charsets;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.D9 */
/* JADX INFO: loaded from: classes10.dex */
public abstract class AbstractC23414D9 {
    /* JADX INFO: renamed from: a */
    public static final C24572x9 m144071a(int i3, String str) {
        byte[] bytes;
        C24572x9 c24572x9 = new C24572x9();
        c24572x9.f165956a = i3;
        if (str == null || (bytes = str.getBytes(Charsets.UTF_8)) == null) {
            bytes = c24572x9.f165957b;
        }
        c24572x9.f165957b = bytes;
        return c24572x9;
    }
}
