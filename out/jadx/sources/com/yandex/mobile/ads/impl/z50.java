package com.yandex.mobile.ads.impl;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes11.dex */
@DebugMetadata(m151440c = "com.monetization.ads.feed.domain.FeedItemListUseCase", m151441f = "FeedItemListUseCase.kt", m151442l = {IronSourceConstants.REGISTER_TRIGGER}, m151443m = "loadMore")
final class z50 extends ContinuationImpl {

    /* JADX INFO: renamed from: b */
    y50 f161803b;

    /* JADX INFO: renamed from: c */
    /* synthetic */ Object f161804c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ y50 f161805d;

    /* JADX INFO: renamed from: e */
    int f161806e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    z50(y50 y50Var, Continuation<? super z50> continuation) {
        super(continuation);
        this.f161805d = y50Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f161804c = obj;
        this.f161806e |= Integer.MIN_VALUE;
        return y50.m143081a(this.f161805d, this);
    }
}
