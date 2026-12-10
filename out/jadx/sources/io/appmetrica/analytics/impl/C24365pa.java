package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.pa */
/* JADX INFO: loaded from: classes10.dex */
public final class C24365pa extends AbstractC23552J2 {
    public C24365pa(int i3) {
        super(i3);
    }

    @Override // io.appmetrica.analytics.impl.AbstractC23552J2, io.appmetrica.analytics.impl.InterfaceC24391qa
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C23548Im mo144270a(@Nullable String str) {
        int length = 0;
        if (str != null) {
            int length2 = str.length();
            int i3 = this.f163426a;
            if (length2 > i3) {
                String strSubstring = str.substring(0, i3);
                length = str.getBytes().length - strSubstring.getBytes().length;
                str = strSubstring;
            }
        }
        return new C23548Im(str, new C24410r3(length));
    }
}
