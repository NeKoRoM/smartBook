package com.google.android.exoplayer2.source.dash.manifest;

import com.google.common.base.Objects;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class BaseUrl {

    /* JADX INFO: renamed from: a */
    public final String f77673a;

    /* JADX INFO: renamed from: b */
    public final String f77674b;

    /* JADX INFO: renamed from: c */
    public final int f77675c;

    /* JADX INFO: renamed from: d */
    public final int f77676d;

    public BaseUrl(String str, String str2, int i3, int i4) {
        this.f77673a = str;
        this.f77674b = str2;
        this.f77675c = i3;
        this.f77676d = i4;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BaseUrl)) {
            return false;
        }
        BaseUrl baseUrl = (BaseUrl) obj;
        return this.f77675c == baseUrl.f77675c && this.f77676d == baseUrl.f77676d && Objects.m79272a(this.f77673a, baseUrl.f77673a) && Objects.m79272a(this.f77674b, baseUrl.f77674b);
    }

    public int hashCode() {
        return Objects.m79273b(this.f77673a, this.f77674b, Integer.valueOf(this.f77675c), Integer.valueOf(this.f77676d));
    }
}
