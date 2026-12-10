package com.yandex.div.internal.util;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C14170v8;
import com.yandex.div.core.annotations.InternalApi;
import javax.inject.Provider;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@InternalApi
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00028\u00008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\b¨\u0006\f"}, m150671d2 = {"Lcom/yandex/div/internal/util/DoubleCheckProvider;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Ljavax/inject/Provider;", "Lkotlin/Function0;", C14170v8.a.f103990e, "<init>", "(Lkotlin/jvm/functions/Function0;)V", "get", "()Ljava/lang/Object;", "a", "Lkotlin/Lazy;", "value", "utils_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class DoubleCheckProvider<T> implements Provider<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Lazy value;

    public DoubleCheckProvider(Function0 init) {
        Intrinsics.m151744j(init, "init");
        this.value = LazyKt.m150666b(init);
    }

    /* JADX INFO: renamed from: a */
    private final Object m123531a() {
        return this.value.getValue();
    }

    @Override // javax.inject.Provider
    public Object get() {
        return m123531a();
    }
}
