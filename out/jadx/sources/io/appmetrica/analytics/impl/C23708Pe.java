package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ecommerce.ECommerceAmount;
import io.appmetrica.analytics.ecommerce.ECommercePrice;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Pe */
/* JADX INFO: loaded from: classes6.dex */
public final class C23708Pe {

    /* JADX INFO: renamed from: a */
    public final C23860W f163715a;

    /* JADX INFO: renamed from: b */
    public final List f163716b;

    public C23708Pe(ECommercePrice eCommercePrice) {
        this(new C23860W(eCommercePrice.getFiat()), m144457a(eCommercePrice.getInternalComponents()));
    }

    public C23708Pe(C23860W c23860w, LinkedList linkedList) {
        this.f163715a = c23860w;
        this.f163716b = linkedList;
    }

    /* JADX INFO: renamed from: a */
    public static LinkedList m144457a(List list) {
        if (list == null) {
            return null;
        }
        LinkedList linkedList = new LinkedList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ECommerceAmount eCommerceAmount = (ECommerceAmount) it.next();
            linkedList.add(new C23860W(eCommerceAmount.getAmount(), eCommerceAmount.getUnit()));
        }
        return linkedList;
    }

    public final String toString() {
        return "PriceWrapper{fiat=" + this.f163715a + ", internalComponents=" + this.f163716b + '}';
    }
}
