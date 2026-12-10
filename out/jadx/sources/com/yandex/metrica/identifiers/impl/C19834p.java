package com.yandex.metrica.identifiers.impl;

import android.content.Intent;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.yandex.metrica.identifiers.impl.p */
/* JADX INFO: loaded from: classes4.dex */
public final class C19834p {

    /* JADX INFO: renamed from: a */
    private static final Intent f144771a;

    static {
        Intent intent = new Intent("com.yandex.android.advid.IDENTIFIER_SERVICE").setPackage("com.yandex.android.advid");
        Intrinsics.m151743i(intent, "Intent(\"com.yandex.andro…om.yandex.android.advid\")");
        f144771a = intent;
    }
}
