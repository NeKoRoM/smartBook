package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.coreutils.internal.ApiKeyUtils;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Z4 */
/* JADX INFO: loaded from: classes13.dex */
public class C23937Z4 {

    /* JADX INFO: renamed from: a */
    public final String f164241a;

    /* JADX INFO: renamed from: b */
    public final String f164242b;

    public C23937Z4(String str, String str2) {
        this.f164241a = str;
        this.f164242b = str2;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public final String m144805a() {
        return ApiKeyUtils.createPartialApiKey(this.f164242b);
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final String m144806b() {
        return this.f164242b;
    }

    /* JADX INFO: renamed from: c */
    public final String m144807c() {
        return this.f164241a;
    }

    /* JADX INFO: renamed from: d */
    public boolean mo144808d() {
        return false;
    }

    /* JADX INFO: renamed from: e */
    public String mo144809e() {
        return this.f164241a + "_" + ApiKeyUtils.createPartialApiKey(this.f164242b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C23937Z4 c23937z4 = (C23937Z4) obj;
        String str = this.f164241a;
        if (str == null ? c23937z4.f164241a != null : !str.equals(c23937z4.f164241a)) {
            return false;
        }
        String str2 = this.f164242b;
        String str3 = c23937z4.f164242b;
        if (str2 != null) {
            return str2.equals(str3);
        }
        return str3 == null;
    }

    public final int hashCode() {
        String str = this.f164241a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f164242b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return this.f164241a + "_" + this.f164242b;
    }
}
