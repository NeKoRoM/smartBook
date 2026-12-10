package com.yandex.metrica.ecommerce;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class ECommerceReferrer {

    /* JADX INFO: renamed from: a */
    private String f144722a;

    /* JADX INFO: renamed from: b */
    private String f144723b;

    /* JADX INFO: renamed from: c */
    private ECommerceScreen f144724c;

    @Nullable
    public String getIdentifier() {
        return this.f144723b;
    }

    @Nullable
    public ECommerceScreen getScreen() {
        return this.f144724c;
    }

    @Nullable
    public String getType() {
        return this.f144722a;
    }

    @NonNull
    public ECommerceReferrer setIdentifier(@Nullable String str) {
        this.f144723b = str;
        return this;
    }

    @NonNull
    public ECommerceReferrer setScreen(@Nullable ECommerceScreen eCommerceScreen) {
        this.f144724c = eCommerceScreen;
        return this;
    }

    @NonNull
    public ECommerceReferrer setType(@Nullable String str) {
        this.f144722a = str;
        return this;
    }

    public String toString() {
        return "ECommerceReferrer{type='" + this.f144722a + "', identifier='" + this.f144723b + "', screen=" + this.f144724c + '}';
    }
}
