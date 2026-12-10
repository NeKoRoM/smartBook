package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.networktasks.internal.ConfigProvider;
import kotlin.Lazy;
import kotlin.LazyKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.sb */
/* JADX INFO: loaded from: classes4.dex */
public final class C24444sb implements ConfigProvider {

    /* JADX INFO: renamed from: a */
    public final C24123g5 f165703a;

    /* JADX INFO: renamed from: b */
    public final Lazy f165704b = LazyKt.m150666b(new C24418rb(this));

    public C24444sb(@NotNull C24123g5 c24123g5) {
        this.f165703a = c24123g5;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.ConfigProvider
    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C23446Eg getConfig() {
        return (C23446Eg) this.f165704b.getValue();
    }
}
