package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class g60 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final q50 f152698a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.g60$a */
    /* JADX INFO: loaded from: classes6.dex */
    @DebugMetadata(m151440c = "com.monetization.ads.feed.data.preloader.FeedItemPreloadDataSource$prepareLoadedAd$2", m151441f = "FeedItemPreloadDataSource.kt", m151442l = {}, m151443m = "invokeSuspend")
    @SourceDebugExtension
    static final class C21654a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super s50>, Object> {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ qn0 f152699b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ g60 f152700c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C21654a(qn0 qn0Var, g60 g60Var, Continuation<? super C21654a> continuation) {
            super(2, continuation);
            this.f152699b = qn0Var;
            this.f152700c = g60Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C21654a(this.f152699b, this.f152700c, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return new C21654a(this.f152699b, this.f152700c, (Continuation) obj2).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.m151432f();
            ResultKt.m150695b(obj);
            ht1 ht1VarM140102b = this.f152699b.m140102b();
            List<d00> listMo135218c = ht1VarM140102b.mo135218c();
            if (listMo135218c == null) {
                listMo135218c = Collections.emptyList();
            }
            Intrinsics.m151741g(listMo135218c);
            g60 g60Var = this.f152700c;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = listMo135218c.iterator();
            while (it.hasNext()) {
                te1 te1VarM139959a = g60Var.f152698a.m139959a((d00) it.next(), ht1VarM140102b);
                if (te1VarM139959a != null) {
                    arrayList.add(te1VarM139959a);
                }
            }
            return new s50(this.f152699b.m140102b(), this.f152699b.m140101a(), arrayList);
        }
    }

    public g60(@NotNull q50 divKitViewPreloader) {
        Intrinsics.m151744j(divKitViewPreloader, "divKitViewPreloader");
        this.f152698a = divKitViewPreloader;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final Object m136611a(@NotNull qn0 qn0Var, @NotNull Continuation<? super s50> continuation) {
        return BuildersKt.m158288g(Dispatchers.m158453a(), new C21654a(qn0Var, this, null), continuation);
    }
}
