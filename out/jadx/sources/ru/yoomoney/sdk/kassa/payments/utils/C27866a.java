package ru.yoomoney.sdk.kassa.payments.utils;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.utils.a */
/* JADX INFO: loaded from: classes14.dex */
public final class C27866a {

    /* JADX INFO: renamed from: a */
    public final String f194140a;

    /* JADX INFO: renamed from: b */
    public final C27869d f194141b;

    /* JADX INFO: renamed from: c */
    public final List f194142c;

    /* JADX INFO: renamed from: d */
    public final int f194143d;

    public C27866a(String id, C27869d name, List bins, int i3) {
        Intrinsics.m151744j(id, "id");
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(bins, "bins");
        this.f194140a = id;
        this.f194141b = name;
        this.f194142c = bins;
        this.f194143d = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C27866a)) {
            return false;
        }
        C27866a c27866a = (C27866a) obj;
        return Intrinsics.m151739e(this.f194140a, c27866a.f194140a) && Intrinsics.m151739e(this.f194141b, c27866a.f194141b) && Intrinsics.m151739e(this.f194142c, c27866a.f194142c) && this.f194143d == c27866a.f194143d;
    }

    public final int hashCode() {
        return this.f194143d + ((this.f194142c.hashCode() + ((this.f194141b.hashCode() + (this.f194140a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Bank(id=" + this.f194140a + ", name=" + this.f194141b + ", bins=" + this.f194142c + ", icon=" + this.f194143d + ')';
    }
}
