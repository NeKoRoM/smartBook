package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.billinginterface.internal.BillingInfo;
import io.appmetrica.analytics.billinginterface.internal.ProductType;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import java.util.ArrayList;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.s2 */
/* JADX INFO: loaded from: classes7.dex */
public final class C24435s2 implements ProtobufConverter {

    /* JADX INFO: renamed from: a */
    public final C23987b3 f165668a;

    public C24435s2() {
        this(new C23987b3());
    }

    public C24435s2(C23987b3 c23987b3) {
        this.f165668a = c23987b3;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24409r2 toModel(@NonNull C24487u2 c24487u2) {
        ArrayList arrayList = new ArrayList(c24487u2.f165808a.length);
        for (C24461t2 c24461t2 : c24487u2.f165808a) {
            this.f165668a.getClass();
            int i3 = c24461t2.f165749a;
            arrayList.add(new BillingInfo(i3 != 2 ? i3 != 3 ? ProductType.UNKNOWN : ProductType.SUBS : ProductType.INAPP, c24461t2.f165750b, c24461t2.f165751c, c24461t2.f165752d, c24461t2.f165753e));
        }
        return new C24409r2(arrayList, c24487u2.f165809b);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24487u2 fromModel(@NonNull C24409r2 c24409r2) {
        C24487u2 c24487u2 = new C24487u2();
        c24487u2.f165808a = new C24461t2[c24409r2.f165629a.size()];
        int i3 = 0;
        for (BillingInfo billingInfo : c24409r2.f165629a) {
            C24461t2[] c24461t2Arr = c24487u2.f165808a;
            this.f165668a.getClass();
            c24461t2Arr[i3] = C23987b3.m144888a(billingInfo);
            i3++;
        }
        c24487u2.f165809b = c24409r2.f165630b;
        return c24487u2;
    }
}
