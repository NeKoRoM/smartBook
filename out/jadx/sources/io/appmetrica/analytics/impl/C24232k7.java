package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.k7 */
/* JADX INFO: loaded from: classes2.dex */
public final class C24232k7 implements Converter {

    /* JADX INFO: renamed from: a */
    public final C23491Gd f165156a;

    /* JADX WARN: Multi-variable type inference failed */
    public C24232k7() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public C24232k7(@NotNull C23491Gd c23491Gd) {
        this.f165156a = c23491Gd;
    }

    public /* synthetic */ C24232k7(C23491Gd c23491Gd, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? new C23491Gd() : c23491Gd);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24206j7 toModel(@Nullable C24336o7 c24336o7) {
        if (c24336o7 == null) {
            return new C24206j7(null, null, null, null, null, null, null, null, null, null);
        }
        C24336o7 c24336o8 = new C24336o7();
        Boolean boolM144191a = this.f165156a.m144191a(c24336o7.f165452a);
        double d3 = c24336o7.f165454c;
        Double dValueOf = !((d3 > c24336o8.f165454c ? 1 : (d3 == c24336o8.f165454c ? 0 : -1)) == 0) ? Double.valueOf(d3) : null;
        double d4 = c24336o7.f165453b;
        Double dValueOf2 = !(d4 == c24336o8.f165453b) ? Double.valueOf(d4) : null;
        long j3 = c24336o7.f165459h;
        Long lValueOf = j3 != c24336o8.f165459h ? Long.valueOf(j3) : null;
        int i3 = c24336o7.f165457f;
        Integer numValueOf = i3 != c24336o8.f165457f ? Integer.valueOf(i3) : null;
        int i4 = c24336o7.f165456e;
        Integer numValueOf2 = i4 != c24336o8.f165456e ? Integer.valueOf(i4) : null;
        int i5 = c24336o7.f165458g;
        Integer numValueOf3 = i5 != c24336o8.f165458g ? Integer.valueOf(i5) : null;
        int i6 = c24336o7.f165455d;
        Integer numValueOf4 = i6 != c24336o8.f165455d ? Integer.valueOf(i6) : null;
        String str = c24336o7.f165460i;
        String str2 = !Intrinsics.m151739e(str, c24336o8.f165460i) ? str : null;
        String str3 = c24336o7.f165461j;
        return new C24206j7(boolM144191a, dValueOf2, dValueOf, numValueOf4, numValueOf2, numValueOf, numValueOf3, lValueOf, str2, !Intrinsics.m151739e(str3, c24336o8.f165461j) ? str3 : null);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24336o7 fromModel(@NotNull C24206j7 c24206j7) {
        C24336o7 c24336o7 = new C24336o7();
        Boolean bool = c24206j7.f165082a;
        if (bool != null) {
            c24336o7.f165452a = this.f165156a.fromModel(bool).intValue();
        }
        Double d3 = c24206j7.f165084c;
        if (d3 != null) {
            c24336o7.f165454c = d3.doubleValue();
        }
        Double d4 = c24206j7.f165083b;
        if (d4 != null) {
            c24336o7.f165453b = d4.doubleValue();
        }
        Long l2 = c24206j7.f165089h;
        if (l2 != null) {
            c24336o7.f165459h = l2.longValue();
        }
        Integer num = c24206j7.f165087f;
        if (num != null) {
            c24336o7.f165457f = num.intValue();
        }
        Integer num2 = c24206j7.f165086e;
        if (num2 != null) {
            c24336o7.f165456e = num2.intValue();
        }
        Integer num3 = c24206j7.f165088g;
        if (num3 != null) {
            c24336o7.f165458g = num3.intValue();
        }
        Integer num4 = c24206j7.f165085d;
        if (num4 != null) {
            c24336o7.f165455d = num4.intValue();
        }
        String str = c24206j7.f165090i;
        if (str != null) {
            c24336o7.f165460i = str;
        }
        String str2 = c24206j7.f165091j;
        if (str2 != null) {
            c24336o7.f165461j = str2;
        }
        return c24336o7;
    }
}
