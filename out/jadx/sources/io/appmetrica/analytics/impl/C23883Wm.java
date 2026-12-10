package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Wm */
/* JADX INFO: loaded from: classes4.dex */
public final class C23883Wm extends AbstractC24188ig {
    public C23883Wm(C24123g5 c24123g5) {
        super(c24123g5);
    }

    @Override // io.appmetrica.analytics.impl.AbstractC24188ig
    /* JADX INFO: renamed from: a */
    public final boolean mo144091a(@NonNull C23794T5 c23794t5) {
        String strM145586i = this.f165063a.f164839c.m145586i();
        String str = c23794t5.f163865h;
        this.f165063a.f164839c.m145587j(str).m145629b();
        if (TextUtils.equals(strM145586i, str)) {
            return false;
        }
        this.f165063a.mo144385a(C23988b4.m144894o());
        return false;
    }
}
