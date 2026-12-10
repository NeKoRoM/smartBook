package com.yandex.metrica.ecommerce;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.p356ob.C20345U2;
import java.math.BigDecimal;

/* JADX INFO: loaded from: classes11.dex */
public class ECommerceAmount {

    /* JADX INFO: renamed from: a */
    private final BigDecimal f144703a;

    /* JADX INFO: renamed from: b */
    private final String f144704b;

    public ECommerceAmount(double d3, @NonNull String str) {
        this(new BigDecimal(C20345U2.m131401a(d3, 0.0d)), str);
    }

    public ECommerceAmount(long j3, @NonNull String str) {
        this(C20345U2.m131407a(j3), str);
    }

    public ECommerceAmount(@NonNull BigDecimal bigDecimal, @NonNull String str) {
        this.f144703a = bigDecimal;
        this.f144704b = str;
    }

    @NonNull
    public BigDecimal getAmount() {
        return this.f144703a;
    }

    @NonNull
    public String getUnit() {
        return this.f144704b;
    }

    @NonNull
    public String toString() {
        return "ECommerceAmount{amount=" + this.f144703a + ", unit='" + this.f144704b + "'}";
    }
}
