package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.ecommerce.ECommerceScreen;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Hb */
/* JADX INFO: loaded from: classes9.dex */
public class C20030Hb {

    /* JADX INFO: renamed from: a */
    @Nullable
    public final String f145313a;

    /* JADX INFO: renamed from: b */
    @Nullable
    public final List<String> f145314b;

    /* JADX INFO: renamed from: c */
    @Nullable
    public final String f145315c;

    /* JADX INFO: renamed from: d */
    @Nullable
    public final Map<String, String> f145316d;

    public C20030Hb(@NonNull ECommerceScreen eCommerceScreen) {
        this(eCommerceScreen.getName(), C20345U2.m131408a((Collection) eCommerceScreen.getCategoriesPath()), eCommerceScreen.getSearchQuery(), C20345U2.m131425c(eCommerceScreen.getPayload()));
    }

    @VisibleForTesting
    public C20030Hb(@Nullable String str, @Nullable List<String> list, @Nullable String str2, @Nullable Map<String, String> map) {
        this.f145313a = str;
        this.f145314b = list;
        this.f145315c = str2;
        this.f145316d = map;
    }

    @NonNull
    public String toString() {
        return "ScreenWrapper{name='" + this.f145313a + "', categoriesPath=" + this.f145314b + ", searchQuery='" + this.f145315c + "', payload=" + this.f145316d + '}';
    }
}
