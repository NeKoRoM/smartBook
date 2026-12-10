package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.ecommerce.ECommerceAmount;
import com.yandex.metrica.ecommerce.ECommercePrice;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Db */
/* JADX INFO: loaded from: classes11.dex */
public class C19930Db {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final C21155yb f144973a;

    /* JADX INFO: renamed from: b */
    @Nullable
    public final List<C21155yb> f144974b;

    public C19930Db(@NonNull ECommercePrice eCommercePrice) {
        this(new C21155yb(eCommercePrice.getFiat()), m130167a(eCommercePrice.getInternalComponents()));
    }

    @VisibleForTesting
    public C19930Db(@NonNull C21155yb c21155yb, @Nullable List<C21155yb> list) {
        this.f144973a = c21155yb;
        this.f144974b = list;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public static List<C21155yb> m130167a(@Nullable List<ECommerceAmount> list) {
        if (list == null) {
            return null;
        }
        LinkedList linkedList = new LinkedList();
        for (ECommerceAmount eCommerceAmount : list) {
            linkedList.add(new C21155yb(eCommerceAmount.getAmount(), eCommerceAmount.getUnit()));
        }
        return linkedList;
    }

    public String toString() {
        return "PriceWrapper{fiat=" + this.f144973a + ", internalComponents=" + this.f144974b + '}';
    }
}
