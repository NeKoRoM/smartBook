package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.ecommerce.ECommerceScreen;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.si */
/* JADX INFO: loaded from: classes.dex */
public final class C24451si {

    /* JADX INFO: renamed from: a */
    public final String f165708a;

    /* JADX INFO: renamed from: b */
    public final List f165709b;

    /* JADX INFO: renamed from: c */
    public final String f165710c;

    /* JADX INFO: renamed from: d */
    public final Map f165711d;

    public C24451si(ECommerceScreen eCommerceScreen) {
        this(eCommerceScreen.getName(), eCommerceScreen.getSearchQuery(), CollectionUtils.arrayListCopyOfNullableCollection(eCommerceScreen.getCategoriesPath()), CollectionUtils.mapCopyOfNullableMap(eCommerceScreen.getPayload()));
    }

    public C24451si(String str, String str2, List list, Map map) {
        this.f165708a = str;
        this.f165709b = list;
        this.f165710c = str2;
        this.f165711d = map;
    }

    public final String toString() {
        return "ScreenWrapper{name='" + this.f165708a + "', categoriesPath=" + this.f165709b + ", searchQuery='" + this.f165710c + "', payload=" + this.f165711d + '}';
    }
}
