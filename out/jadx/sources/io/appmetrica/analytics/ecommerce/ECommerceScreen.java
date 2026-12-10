package io.appmetrica.analytics.ecommerce;

import androidx.annotation.Nullable;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ECommerceScreen {

    /* JADX INFO: renamed from: a */
    private String f162893a;

    /* JADX INFO: renamed from: b */
    private List f162894b;

    /* JADX INFO: renamed from: c */
    private String f162895c;

    /* JADX INFO: renamed from: d */
    private Map f162896d;

    @Nullable
    public List<String> getCategoriesPath() {
        return this.f162894b;
    }

    @Nullable
    public String getName() {
        return this.f162893a;
    }

    @Nullable
    public Map<String, String> getPayload() {
        return this.f162896d;
    }

    @Nullable
    public String getSearchQuery() {
        return this.f162895c;
    }

    public ECommerceScreen setCategoriesPath(@Nullable List<String> list) {
        this.f162894b = list;
        return this;
    }

    public ECommerceScreen setName(@Nullable String str) {
        this.f162893a = str;
        return this;
    }

    public ECommerceScreen setPayload(@Nullable Map<String, String> map) {
        this.f162896d = map;
        return this;
    }

    public ECommerceScreen setSearchQuery(@Nullable String str) {
        this.f162895c = str;
        return this;
    }

    public String toString() {
        return "ECommerceScreen{name='" + this.f162893a + "', categoriesPath=" + this.f162894b + ", searchQuery='" + this.f162895c + "', payload=" + this.f162896d + '}';
    }
}
