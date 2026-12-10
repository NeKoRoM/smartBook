package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.C2 */
/* JADX INFO: loaded from: classes3.dex */
public final class C23382C2 implements ProtobufConverter {
    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C23432E2 toModel(@NonNull C23862W1 c23862w1) {
        EnumC23407D2 enumC23407D2;
        int i3 = c23862w1.f163987a;
        Boolean bool = null;
        if (i3 == 1) {
            enumC23407D2 = EnumC23407D2.ACTIVE;
        } else if (i3 == 2) {
            enumC23407D2 = EnumC23407D2.WORKING_SET;
        } else if (i3 == 3) {
            enumC23407D2 = EnumC23407D2.FREQUENT;
        } else if (i3 != 4) {
            enumC23407D2 = i3 != 5 ? null : EnumC23407D2.RESTRICTED;
        } else {
            enumC23407D2 = EnumC23407D2.RARE;
        }
        int i4 = c23862w1.f163988b;
        if (i4 == 0) {
            bool = Boolean.FALSE;
        } else if (i4 == 1) {
            bool = Boolean.TRUE;
        }
        return new C23432E2(enumC23407D2, bool);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C23862W1 fromModel(@NonNull C23432E2 c23432e2) {
        C23862W1 c23862w1 = new C23862W1();
        EnumC23407D2 enumC23407D2 = c23432e2.f163145a;
        if (enumC23407D2 != null) {
            int iOrdinal = enumC23407D2.ordinal();
            if (iOrdinal == 0) {
                c23862w1.f163987a = 1;
            } else if (iOrdinal == 1) {
                c23862w1.f163987a = 2;
            } else if (iOrdinal == 2) {
                c23862w1.f163987a = 3;
            } else if (iOrdinal == 3) {
                c23862w1.f163987a = 4;
            } else if (iOrdinal == 4) {
                c23862w1.f163987a = 5;
            }
        }
        Boolean bool = c23432e2.f163146b;
        if (bool != null) {
            if (bool.booleanValue()) {
                c23862w1.f163988b = 1;
            } else {
                c23862w1.f163988b = 0;
            }
        }
        return c23862w1;
    }
}
