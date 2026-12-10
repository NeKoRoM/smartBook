package com.yandex.metrica.ecommerce;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class ECommerceProduct {

    /* JADX INFO: renamed from: a */
    private final String f144715a;

    /* JADX INFO: renamed from: b */
    private String f144716b;

    /* JADX INFO: renamed from: c */
    private List f144717c;

    /* JADX INFO: renamed from: d */
    private Map f144718d;

    /* JADX INFO: renamed from: e */
    private ECommercePrice f144719e;

    /* JADX INFO: renamed from: f */
    private ECommercePrice f144720f;

    /* JADX INFO: renamed from: g */
    private List f144721g;

    public ECommerceProduct(@NonNull String str) {
        this.f144715a = str;
    }

    @Nullable
    public ECommercePrice getActualPrice() {
        return this.f144719e;
    }

    @Nullable
    public List<String> getCategoriesPath() {
        return this.f144717c;
    }

    @Nullable
    public String getName() {
        return this.f144716b;
    }

    @Nullable
    public ECommercePrice getOriginalPrice() {
        return this.f144720f;
    }

    @Nullable
    public Map<String, String> getPayload() {
        return this.f144718d;
    }

    @Nullable
    public List<String> getPromocodes() {
        return this.f144721g;
    }

    @NonNull
    public String getSku() {
        return this.f144715a;
    }

    @NonNull
    public ECommerceProduct setActualPrice(@Nullable ECommercePrice eCommercePrice) {
        this.f144719e = eCommercePrice;
        return this;
    }

    @NonNull
    public ECommerceProduct setCategoriesPath(@Nullable List<String> list) {
        this.f144717c = list;
        return this;
    }

    @NonNull
    public ECommerceProduct setName(@Nullable String str) {
        this.f144716b = str;
        return this;
    }

    @NonNull
    public ECommerceProduct setOriginalPrice(@Nullable ECommercePrice eCommercePrice) {
        this.f144720f = eCommercePrice;
        return this;
    }

    @NonNull
    public ECommerceProduct setPayload(@Nullable Map<String, String> map) {
        this.f144718d = map;
        return this;
    }

    @NonNull
    public ECommerceProduct setPromocodes(@Nullable List<String> list) {
        this.f144721g = list;
        return this;
    }

    public String toString() {
        return "ECommerceProduct{sku='" + this.f144715a + "', name='" + this.f144716b + "', categoriesPath=" + this.f144717c + ", payload=" + this.f144718d + ", actualPrice=" + this.f144719e + ", originalPrice=" + this.f144720f + ", promocodes=" + this.f144721g + '}';
    }
}
