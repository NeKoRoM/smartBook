package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;
import com.json.mediationsdk.logger.IronSourceError;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ew */
/* JADX INFO: loaded from: classes6.dex */
public final class C21571ew {

    /* JADX INFO: renamed from: a */
    public final String f152155a;

    /* JADX INFO: renamed from: b */
    public final k80 f152156b;

    /* JADX INFO: renamed from: c */
    public final k80 f152157c;

    /* JADX INFO: renamed from: d */
    public final int f152158d;

    /* JADX INFO: renamed from: e */
    public final int f152159e;

    public C21571ew(String str, k80 k80Var, k80 k80Var2, int i3, int i4) {
        C21988le.m138531a(i3 == 0 || i4 == 0);
        this.f152155a = C21988le.m138528a(str);
        this.f152156b = (k80) C21988le.m138527a(k80Var);
        this.f152157c = (k80) C21988le.m138527a(k80Var2);
        this.f152158d = i3;
        this.f152159e = i4;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C21571ew.class != obj.getClass()) {
            return false;
        }
        C21571ew c21571ew = (C21571ew) obj;
        return this.f152158d == c21571ew.f152158d && this.f152159e == c21571ew.f152159e && this.f152155a.equals(c21571ew.f152155a) && this.f152156b.equals(c21571ew.f152156b) && this.f152157c.equals(c21571ew.f152157c);
    }

    public final int hashCode() {
        return this.f152157c.hashCode() + ((this.f152156b.hashCode() + C22159o3.m139341a(this.f152155a, (((this.f152158d + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + this.f152159e) * 31, 31)) * 31);
    }
}
