package ru.yoomoney.sdk.kassa.payments.extensions;

import android.content.Context;
import android.text.SpannableStringBuilder;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.Delegates;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.extensions.b */
/* JADX INFO: loaded from: classes11.dex */
@JvmName
@SourceDebugExtension
public final class C27261b {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ KProperty[] f192599a = {Reflection.m151770e(new MutablePropertyReference0Impl(C27261b.class, "roubleSign", "getRoubleSign()Ljava/lang/CharSequence;", 1))};

    /* JADX INFO: renamed from: b */
    public static final ReadWriteProperty f192600b = Delegates.f175996a.m151834a();

    /* JADX INFO: renamed from: a */
    public static final void m166996a(Context context) {
        Intrinsics.m151744j(context, "context");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((char) 8381);
        f192600b.setValue(null, f192599a[0], spannableStringBuilder);
    }
}
