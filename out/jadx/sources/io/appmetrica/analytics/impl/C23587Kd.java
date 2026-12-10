package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.ecommerce.ECommerceCartItem;
import io.appmetrica.analytics.ecommerce.ECommerceOrder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Kd */
/* JADX INFO: loaded from: classes11.dex */
public final class C23587Kd {

    /* JADX INFO: renamed from: a */
    public final String f163497a;

    /* JADX INFO: renamed from: b */
    public final String f163498b;

    /* JADX INFO: renamed from: c */
    public final List f163499c;

    /* JADX INFO: renamed from: d */
    public final Map f163500d;

    public C23587Kd(ECommerceOrder eCommerceOrder) {
        this(UUID.randomUUID().toString(), eCommerceOrder.getIdentifier(), m144307a(eCommerceOrder.getCartItems()), CollectionUtils.mapCopyOfNullableMap(eCommerceOrder.getPayload()));
    }

    public C23587Kd(String str, String str2, ArrayList arrayList, Map map) {
        this.f163497a = str;
        this.f163498b = str2;
        this.f163499c = arrayList;
        this.f163500d = map;
    }

    /* JADX INFO: renamed from: a */
    public static ArrayList m144307a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new C23358B3((ECommerceCartItem) it.next()));
        }
        return arrayList;
    }

    public final String toString() {
        return "OrderWrapper{uuid='" + this.f163497a + "', identifier='" + this.f163498b + "', cartItems=" + this.f163499c + ", payload=" + this.f163500d + '}';
    }
}
