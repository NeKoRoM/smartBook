package io.appmetrica.analytics.impl;

import android.content.Context;
import java.util.HashMap;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.W9 */
/* JADX INFO: loaded from: classes6.dex */
public final class C23870W9 {

    /* JADX INFO: renamed from: c */
    public static volatile C23870W9 f164032c;

    /* JADX INFO: renamed from: a */
    public final Context f164033a;

    /* JADX INFO: renamed from: b */
    public final HashMap f164034b = new HashMap();

    public C23870W9(Context context) {
        this.f164033a = context;
    }

    /* JADX INFO: renamed from: a */
    public static C23870W9 m144695a(Context context) {
        if (f164032c == null) {
            synchronized (C23870W9.class) {
                try {
                    if (f164032c == null) {
                        f164032c = new C23870W9(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f164032c;
    }

    /* JADX INFO: renamed from: a */
    public final C24468t9 m144696a(String str) {
        if (!this.f164034b.containsKey(str)) {
            synchronized (this) {
                try {
                    if (!this.f164034b.containsKey(str)) {
                        this.f164034b.put(str, new C24468t9(this.f164033a, str));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return (C24468t9) this.f164034b.get(str);
    }
}
