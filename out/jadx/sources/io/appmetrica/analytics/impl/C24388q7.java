package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.q7 */
/* JADX INFO: loaded from: classes7.dex */
public final class C24388q7 implements ProtobufConverter {

    /* JADX INFO: renamed from: a */
    public final C23491Gd f165568a;

    /* JADX WARN: Multi-variable type inference failed */
    public C24388q7() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public C24388q7(@NotNull C23491Gd c23491Gd) {
        this.f165568a = c23491Gd;
    }

    public /* synthetic */ C24388q7(C23491Gd c23491Gd, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? new C23491Gd() : c23491Gd);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24362p7 fromModel(@NotNull C24440s7 c24440s7) {
        C24362p7 c24362p7 = new C24362p7();
        Long l2 = c24440s7.f165672a;
        if (l2 != null) {
            c24362p7.f165518a = l2.longValue();
        }
        Long l3 = c24440s7.f165673b;
        if (l3 != null) {
            c24362p7.f165519b = l3.longValue();
        }
        Boolean bool = c24440s7.f165674c;
        if (bool != null) {
            c24362p7.f165520c = this.f165568a.fromModel(bool).intValue();
        }
        return c24362p7;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24440s7 toModel(@NotNull C24362p7 c24362p7) {
        C24362p7 c24362p8 = new C24362p7();
        long j3 = c24362p7.f165518a;
        Long lValueOf = Long.valueOf(j3);
        if (j3 == c24362p8.f165518a) {
            lValueOf = null;
        }
        long j4 = c24362p7.f165519b;
        return new C24440s7(lValueOf, j4 != c24362p8.f165519b ? Long.valueOf(j4) : null, this.f165568a.m144191a(c24362p7.f165520c));
    }
}
