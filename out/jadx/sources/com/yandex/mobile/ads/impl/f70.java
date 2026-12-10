package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class f70 implements InterfaceC22746xe<e70> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final pf0 f152311a;

    public f70(@NotNull pf0 imageValueParser) {
        Intrinsics.m151744j(imageValueParser, "imageValueParser");
        this.f152311a = imageValueParser;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22746xe
    /* JADX INFO: renamed from: a */
    public final e70 mo134745a(JSONObject jsonAsset) throws n11 {
        Intrinsics.m151744j(jsonAsset, "jsonAsset");
        if (jsonAsset.has("value")) {
            return new e70(!jsonAsset.isNull("value") ? this.f152311a.mo134745a(jsonAsset) : null);
        }
        dl0.m135497b(new Object[0]);
        throw new n11("Native Ad json has not required attributes");
    }
}
