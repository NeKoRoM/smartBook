package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.ecommerce.ECommerceCartItem;
import com.yandex.metrica.ecommerce.ECommerceOrder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Cb */
/* JADX INFO: loaded from: classes4.dex */
public class C19905Cb {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final String f144934a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final String f144935b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final List<C19855Ab> f144936c;

    /* JADX INFO: renamed from: d */
    @Nullable
    public final Map<String, String> f144937d;

    public C19905Cb(@NonNull ECommerceOrder eCommerceOrder) {
        this(UUID.randomUUID().toString(), eCommerceOrder.getIdentifier(), m130136a(eCommerceOrder.getCartItems()), C20345U2.m131425c(eCommerceOrder.getPayload()));
    }

    @VisibleForTesting
    public C19905Cb(@NonNull String str, @NonNull String str2, @NonNull List<C19855Ab> list, @Nullable Map<String, String> map) {
        this.f144934a = str;
        this.f144935b = str2;
        this.f144936c = list;
        this.f144937d = map;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    private static List<C19855Ab> m130136a(@NonNull List<ECommerceCartItem> list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<ECommerceCartItem> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new C19855Ab(it.next()));
        }
        return arrayList;
    }

    @NonNull
    public String toString() {
        return "OrderWrapper{uuid='" + this.f144934a + "', identifier='" + this.f144935b + "', cartItems=" + this.f144936c + ", payload=" + this.f144937d + '}';
    }
}
