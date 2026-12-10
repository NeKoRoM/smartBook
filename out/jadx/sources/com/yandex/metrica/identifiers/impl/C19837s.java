package com.yandex.metrica.identifiers.impl;

import android.content.Intent;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.yandex.metrica.identifiers.impl.s */
/* JADX INFO: loaded from: classes11.dex */
public final class C19837s {

    /* JADX INFO: renamed from: a */
    private static final Intent f144774a;

    static {
        Intent intent = new Intent("com.uodis.opendevice.OPENIDS_SERVICE").setPackage("com.huawei.hwid");
        Intrinsics.m151743i(intent, "Intent(\"com.uodis.opende…ackage(\"com.huawei.hwid\")");
        f144774a = intent;
    }
}
