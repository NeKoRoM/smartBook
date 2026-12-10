package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.ecommerce.ECommerceReferrer;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Gb */
/* JADX INFO: loaded from: classes9.dex */
public class C20005Gb {

    /* JADX INFO: renamed from: a */
    @Nullable
    public final String f145260a;

    /* JADX INFO: renamed from: b */
    @Nullable
    public final String f145261b;

    /* JADX INFO: renamed from: c */
    @Nullable
    public final C20030Hb f145262c;

    public C20005Gb(@NonNull ECommerceReferrer eCommerceReferrer) {
        this(eCommerceReferrer.getType(), eCommerceReferrer.getIdentifier(), eCommerceReferrer.getScreen() == null ? null : new C20030Hb(eCommerceReferrer.getScreen()));
    }

    @VisibleForTesting
    public C20005Gb(@Nullable String str, @Nullable String str2, @Nullable C20030Hb c20030Hb) {
        this.f145260a = str;
        this.f145261b = str2;
        this.f145262c = c20030Hb;
    }

    public String toString() {
        return "ReferrerWrapper{type='" + this.f145260a + "', identifier='" + this.f145261b + "', screen=" + this.f145262c + '}';
    }
}
