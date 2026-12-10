package com.yandex.mobile.ads.impl;

import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class vh1 implements ReadWriteProperty<Object, Object> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private WeakReference<Object> f159879a;

    vh1(Object obj) {
        this.f159879a = new WeakReference<>(obj);
    }

    @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
    @Nullable
    public final Object getValue(@Nullable Object obj, @NotNull KProperty<?> property) {
        Intrinsics.m151744j(property, "property");
        return this.f159879a.get();
    }

    @Override // kotlin.properties.ReadWriteProperty
    public final void setValue(@Nullable Object obj, @NotNull KProperty<?> property, @Nullable Object obj2) {
        Intrinsics.m151744j(property, "property");
        this.f159879a = new WeakReference<>(obj2);
    }
}
