package com.yandex.mobile.ads.impl;

import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class b81 extends AbstractC22495te<String, String> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final el1 f150248a;

    public b81(@NotNull el1 reviewCountFormatter) {
        Intrinsics.m151744j(reviewCountFormatter, "reviewCountFormatter");
        this.f150248a = reviewCountFormatter;
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22495te
    /* JADX INFO: renamed from: a */
    public final C22061me mo134247a(Object obj, String name) throws IOException {
        String value = (String) obj;
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(value, "value");
        if (Intrinsics.m151739e("review_count", name)) {
            try {
                value = this.f150248a.m135873a(value);
            } catch (n11 unused) {
            }
        }
        return AbstractC22495te.m141067a(name, "string", value);
    }
}
