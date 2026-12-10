package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.ecommerce.ECommerceAmount;
import java.math.BigDecimal;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.yb */
/* JADX INFO: loaded from: classes11.dex */
public class C21155yb {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final BigDecimal f149259a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final String f149260b;

    public C21155yb(@NonNull ECommerceAmount eCommerceAmount) {
        this(eCommerceAmount.getAmount(), eCommerceAmount.getUnit());
    }

    @VisibleForTesting
    public C21155yb(@NonNull BigDecimal bigDecimal, @NonNull String str) {
        this.f149259a = bigDecimal;
        this.f149260b = str;
    }

    @NonNull
    public String toString() {
        return "AmountWrapper{amount=" + this.f149259a + ", unit='" + this.f149260b + "'}";
    }
}
