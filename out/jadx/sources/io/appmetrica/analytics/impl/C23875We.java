package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.ecommerce.ECommerceProduct;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.We */
/* JADX INFO: loaded from: classes14.dex */
public final class C23875We {

    /* JADX INFO: renamed from: a */
    public final String f164077a;

    /* JADX INFO: renamed from: b */
    public final String f164078b;

    /* JADX INFO: renamed from: c */
    public final List f164079c;

    /* JADX INFO: renamed from: d */
    public final Map f164080d;

    /* JADX INFO: renamed from: e */
    public final C23708Pe f164081e;

    /* JADX INFO: renamed from: f */
    public final C23708Pe f164082f;

    /* JADX INFO: renamed from: g */
    public final List f164083g;

    public C23875We(ECommerceProduct eCommerceProduct) {
        this(eCommerceProduct.getSku(), eCommerceProduct.getName(), CollectionUtils.arrayListCopyOfNullableCollection(eCommerceProduct.getCategoriesPath()), CollectionUtils.mapCopyOfNullableMap(eCommerceProduct.getPayload()), eCommerceProduct.getActualPrice() == null ? null : new C23708Pe(eCommerceProduct.getActualPrice()), eCommerceProduct.getOriginalPrice() == null ? null : new C23708Pe(eCommerceProduct.getOriginalPrice()), CollectionUtils.arrayListCopyOfNullableCollection(eCommerceProduct.getPromocodes()));
    }

    public C23875We(String str, String str2, List list, Map map, C23708Pe c23708Pe, C23708Pe c23708Pe2, List list2) {
        this.f164077a = str;
        this.f164078b = str2;
        this.f164079c = list;
        this.f164080d = map;
        this.f164081e = c23708Pe;
        this.f164082f = c23708Pe2;
        this.f164083g = list2;
    }

    public final String toString() {
        return "ProductWrapper{sku='" + this.f164077a + "', name='" + this.f164078b + "', categoriesPath=" + this.f164079c + ", payload=" + this.f164080d + ", actualPrice=" + this.f164081e + ", originalPrice=" + this.f164082f + ", promocodes=" + this.f164083g + '}';
    }
}
