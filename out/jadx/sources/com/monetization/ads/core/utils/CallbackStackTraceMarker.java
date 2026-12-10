package com.monetization.ads.core.utils;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, m150671d2 = {"Lcom/monetization/ads/core/utils/CallbackStackTraceMarker;", "", "block", "Lkotlin/Function0;", "", "(Lkotlin/jvm/functions/Function0;)V", "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class CallbackStackTraceMarker {
    public CallbackStackTraceMarker(@NotNull Function0<Unit> block) {
        Intrinsics.m151744j(block, "block");
        block.invoke();
    }
}
