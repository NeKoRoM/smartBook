package ru.yoomoney.sdk.kassa.payments.utils;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.utils.f */
/* JADX INFO: loaded from: classes4.dex */
public final class C27871f {
    /* JADX INFO: renamed from: a */
    public static final boolean m167198a(Context context) {
        Intrinsics.m151744j(context, "<this>");
        return (context.getApplicationContext().getApplicationInfo().flags & 2) != 0;
    }
}
