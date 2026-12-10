package com.yandex.mobile.ads.impl;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.k3 */
/* JADX INFO: loaded from: classes9.dex */
public final class C21898k3 extends sa2 {

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ int f154380d = 0;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final EnumC22288q3 f154381c;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.k3$a */
    /* JADX INFO: loaded from: classes.dex */
    public static final class a {
        /* JADX WARN: Code duplicated, block: B:14:0x0043  */
        /* JADX WARN: Code duplicated, block: B:16:0x0047  */
        /* JADX WARN: Code duplicated, block: B:17:0x004a  */
        /* JADX WARN: Code duplicated, block: B:19:0x004e  */
        /* JADX WARN: Code duplicated, block: B:20:0x0051  */
        /* JADX WARN: Code duplicated, block: B:25:0x005c  */
        @NotNull
        /* JADX INFO: renamed from: a */
        public static C21898k3 m137915a(@NotNull d71 networkResponse) {
            EnumC22288q3 enumC22288q3;
            Intrinsics.m151744j(networkResponse, "networkResponse");
            int i3 = networkResponse.f151316a;
            dl0.m135497b(Integer.valueOf(i3));
            if (204 == i3) {
                enumC22288q3 = EnumC22288q3.f157077d;
            } else {
                Map<String, String> responseHeaders = networkResponse.f151318c;
                if (400 == networkResponse.f151316a && responseHeaders != null) {
                    rd0 httpHeader = rd0.f157661Y;
                    int i4 = kb0.f154571b;
                    Intrinsics.m151744j(responseHeaders, "responseHeaders");
                    Intrinsics.m151744j(httpHeader, "httpHeader");
                    String strM138112a = kb0.m138112a(responseHeaders, httpHeader);
                    if (strM138112a != null && Boolean.parseBoolean(strM138112a)) {
                        enumC22288q3 = EnumC22288q3.f157081h;
                    } else if (403 == i3) {
                        enumC22288q3 = EnumC22288q3.f157080g;
                    } else if (404 == i3) {
                        enumC22288q3 = EnumC22288q3.f157075b;
                    } else if (500 <= i3) {
                        enumC22288q3 = EnumC22288q3.f157078e;
                    } else {
                        enumC22288q3 = EnumC22288q3.f157078e;
                    }
                } else if (403 == i3) {
                    enumC22288q3 = EnumC22288q3.f157080g;
                } else if (404 == i3) {
                    enumC22288q3 = EnumC22288q3.f157075b;
                } else if (500 <= i3 || i3 > 599) {
                    enumC22288q3 = EnumC22288q3.f157078e;
                } else {
                    enumC22288q3 = EnumC22288q3.f157079f;
                }
            }
            return new C21898k3(enumC22288q3, networkResponse);
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public static C21898k3 m137916a(@NotNull sa2 volleyError) {
            EnumC22288q3 enumC22288q3;
            Intrinsics.m151744j(volleyError, "volleyError");
            d71 d71Var = volleyError.f158277b;
            Integer numValueOf = d71Var != null ? Integer.valueOf(d71Var.f151316a) : null;
            if (numValueOf != null) {
                int iIntValue = numValueOf.intValue();
                enumC22288q3 = (500 > iIntValue || iIntValue > 599) ? EnumC22288q3.f157078e : EnumC22288q3.f157079f;
            } else if (volleyError instanceof s71) {
                enumC22288q3 = EnumC22288q3.f157083j;
            } else if (volleyError instanceof fy1) {
                enumC22288q3 = EnumC22288q3.f157084k;
            } else if (volleyError instanceof C21478dg) {
                enumC22288q3 = EnumC22288q3.f157085l;
            } else if (volleyError instanceof C22703wm) {
                enumC22288q3 = EnumC22288q3.f157086m;
            } else {
                enumC22288q3 = volleyError instanceof fa1 ? EnumC22288q3.f157087n : EnumC22288q3.f157088o;
            }
            dl0.m135497b(numValueOf);
            return new C21898k3(enumC22288q3, d71Var);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21898k3(@NotNull EnumC22288q3 reason, @Nullable d71 d71Var) {
        super(d71Var);
        Intrinsics.m151744j(reason, "reason");
        this.f154381c = reason;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final EnumC22288q3 m137914a() {
        return this.f154381c;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.m151739e(C21898k3.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type com.monetization.ads.base.AdFetchError");
        return this.f154381c == ((C21898k3) obj).f154381c;
    }

    public final int hashCode() {
        return this.f154381c.hashCode();
    }
}
