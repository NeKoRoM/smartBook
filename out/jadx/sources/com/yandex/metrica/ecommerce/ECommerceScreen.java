package com.yandex.metrica.ecommerce;

import androidx.annotation.Nullable;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class ECommerceScreen {

    /* JADX INFO: renamed from: a */
    private String f144725a;

    /* JADX INFO: renamed from: b */
    private List f144726b;

    /* JADX INFO: renamed from: c */
    private String f144727c;

    /* JADX INFO: renamed from: d */
    private Map f144728d;

    @Nullable
    public List<String> getCategoriesPath() {
        return this.f144726b;
    }

    @Nullable
    public String getName() {
        return this.f144725a;
    }

    @Nullable
    public Map<String, String> getPayload() {
        return this.f144728d;
    }

    @Nullable
    public String getSearchQuery() {
        return this.f144727c;
    }

    public ECommerceScreen setCategoriesPath(@Nullable List<String> list) {
        this.f144726b = list;
        return this;
    }

    public ECommerceScreen setName(@Nullable String str) {
        this.f144725a = str;
        return this;
    }

    public ECommerceScreen setPayload(@Nullable Map<String, String> map) {
        this.f144728d = map;
        return this;
    }

    public ECommerceScreen setSearchQuery(@Nullable String str) {
        this.f144727c = str;
        return this;
    }

    public String toString() {
        return "ECommerceScreen{name='" + this.f144725a + "', categoriesPath=" + this.f144726b + ", searchQuery='" + this.f144727c + "', payload=" + this.f144728d + '}';
    }
}
