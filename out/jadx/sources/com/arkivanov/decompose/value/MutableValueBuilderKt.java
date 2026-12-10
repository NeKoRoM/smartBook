package com.arkivanov.decompose.value;

import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a%\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00028\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m150671d2 = {"", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "initialValue", "Lcom/arkivanov/decompose/value/MutableValue;", "a", "(Ljava/lang/Object;)Lcom/arkivanov/decompose/value/MutableValue;", "decompose_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class MutableValueBuilderKt {
    /* JADX INFO: renamed from: a */
    public static final MutableValue m55064a(Object initialValue) {
        Intrinsics.m151744j(initialValue, "initialValue");
        return new MutableValueImpl(initialValue);
    }
}
