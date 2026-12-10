package io.appmetrica.analytics.ecommerce;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.impl.AbstractC24168hn;
import java.math.BigDecimal;

/* JADX INFO: loaded from: classes7.dex */
public class ECommerceAmount {

    /* JADX INFO: renamed from: a */
    private final BigDecimal f162872a;

    /* JADX INFO: renamed from: b */
    private final String f162873b;

    public ECommerceAmount(double d3, @NonNull String str) {
        this(new BigDecimal(AbstractC24168hn.m145260a(d3)), str);
    }

    public ECommerceAmount(long j3, @NonNull String str) {
        this(AbstractC24168hn.m145261a(j3), str);
    }

    public ECommerceAmount(@NonNull BigDecimal bigDecimal, @NonNull String str) {
        this.f162872a = bigDecimal;
        this.f162873b = str;
    }

    @NonNull
    public BigDecimal getAmount() {
        return this.f162872a;
    }

    @NonNull
    public String getUnit() {
        return this.f162873b;
    }

    @NonNull
    public String toString() {
        return "ECommerceAmount{amount=" + this.f162872a + ", unit='" + this.f162873b + "'}";
    }
}
