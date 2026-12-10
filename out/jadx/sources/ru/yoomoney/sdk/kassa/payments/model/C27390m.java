package ru.yoomoney.sdk.kassa.payments.model;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.model.m */
/* JADX INFO: loaded from: classes14.dex */
public final class C27390m {

    /* JADX INFO: renamed from: a */
    public final EnumC27401n f192766a;

    /* JADX INFO: renamed from: b */
    public final String f192767b;

    /* JADX INFO: renamed from: c */
    public final String f192768c;

    /* JADX INFO: renamed from: d */
    public final String f192769d;

    /* JADX INFO: renamed from: e */
    public final Integer f192770e;

    public /* synthetic */ C27390m(EnumC27401n enumC27401n, String str, int i3) {
        this(enumC27401n, null, null, (i3 & 8) != 0 ? null : str, null);
    }

    public C27390m(EnumC27401n errorCode, String str, String str2, String str3, Integer num) {
        Intrinsics.m151744j(errorCode, "errorCode");
        this.f192766a = errorCode;
        this.f192767b = str;
        this.f192768c = str2;
        this.f192769d = str3;
        this.f192770e = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C27390m)) {
            return false;
        }
        C27390m c27390m = (C27390m) obj;
        return this.f192766a == c27390m.f192766a && Intrinsics.m151739e(this.f192767b, c27390m.f192767b) && Intrinsics.m151739e(this.f192768c, c27390m.f192768c) && Intrinsics.m151739e(this.f192769d, c27390m.f192769d) && Intrinsics.m151739e(this.f192770e, c27390m.f192770e);
    }

    public final int hashCode() {
        int iHashCode = this.f192766a.hashCode() * 31;
        String str = this.f192767b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f192768c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f192769d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.f192770e;
        return iHashCode4 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return "Error(errorCode=" + this.f192766a + ", id=" + this.f192767b + ", description=" + this.f192768c + ", parameter=" + this.f192769d + ", retryAfter=" + this.f192770e + ')';
    }
}
