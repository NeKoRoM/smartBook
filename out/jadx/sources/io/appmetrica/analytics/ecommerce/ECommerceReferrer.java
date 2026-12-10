package io.appmetrica.analytics.ecommerce;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes12.dex */
public class ECommerceReferrer {

    /* JADX INFO: renamed from: a */
    private String f162890a;

    /* JADX INFO: renamed from: b */
    private String f162891b;

    /* JADX INFO: renamed from: c */
    private ECommerceScreen f162892c;

    @Nullable
    public String getIdentifier() {
        return this.f162891b;
    }

    @Nullable
    public ECommerceScreen getScreen() {
        return this.f162892c;
    }

    @Nullable
    public String getType() {
        return this.f162890a;
    }

    @NonNull
    public ECommerceReferrer setIdentifier(@Nullable String str) {
        this.f162891b = str;
        return this;
    }

    @NonNull
    public ECommerceReferrer setScreen(@Nullable ECommerceScreen eCommerceScreen) {
        this.f162892c = eCommerceScreen;
        return this;
    }

    @NonNull
    public ECommerceReferrer setType(@Nullable String str) {
        this.f162890a = str;
        return this;
    }

    public String toString() {
        return "ECommerceReferrer{type='" + this.f162890a + "', identifier='" + this.f162891b + "', screen=" + this.f162892c + '}';
    }
}
