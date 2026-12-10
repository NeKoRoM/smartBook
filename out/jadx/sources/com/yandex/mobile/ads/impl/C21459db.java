package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.db */
/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class C21459db {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final CoroutineDispatcher f151362a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final Object f151363b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final CopyOnWriteArrayList f151364c;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.db$a */
    /* JADX INFO: loaded from: classes9.dex */
    @DebugMetadata(m151440c = "com.monetization.ads.core.identifiers.ad.AdvertisingInfoLoader$requestAdvertisingInfo$2", m151441f = "AdvertisingInfoLoader.kt", m151442l = {IronSourceConstants.REGISTER_TRIGGER_SUCCESS}, m151443m = "invokeSuspend")
    @SourceDebugExtension
    static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C21320bb>, Object> {

        /* JADX INFO: renamed from: b */
        int f151365b;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ Context f151367d;

        /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.db$a$a, reason: collision with other inner class name */
        /* JADX INFO: loaded from: classes13.dex */
        static final class C28393a extends Lambda implements Function1<Throwable, Unit> {

            /* JADX INFO: renamed from: b */
            final /* synthetic */ C21459db f151368b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ Context f151369c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C28393a(C21459db c21459db, Context context) {
                super(1);
                this.f151368b = c21459db;
                this.f151369c = context;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                C21459db.m135310a(this.f151368b, this.f151369c);
                return Unit.f175455a;
            }
        }

        /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.db$a$b */
        /* JADX INFO: loaded from: classes12.dex */
        static final class b implements InterfaceC21853jb {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ CancellableContinuation<C21320bb> f151370a;

            b(CancellableContinuationImpl cancellableContinuationImpl) {
                this.f151370a = cancellableContinuationImpl;
            }

            @Override // com.yandex.mobile.ads.impl.InterfaceC21853jb
            /* JADX INFO: renamed from: a */
            public final void mo135313a(@Nullable C21320bb c21320bb) {
                if (this.f151370a.isActive()) {
                    this.f151370a.resumeWith(Result.m150685b(c21320bb));
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Context context, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f151367d = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return C21459db.this.new a(this.f151367d, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return C21459db.this.new a(this.f151367d, (Continuation) obj2).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f151365b;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                C21459db c21459db = C21459db.this;
                Context context = this.f151367d;
                this.f151365b = 1;
                CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.m151429c(this), 1);
                cancellableContinuationImpl.m158328C();
                cancellableContinuationImpl.mo158298O(new C28393a(c21459db, context));
                C21459db.m135311a(c21459db, context, new b(cancellableContinuationImpl));
                obj = cancellableContinuationImpl.m158345v();
                if (obj == IntrinsicsKt.m151432f()) {
                    DebugProbesKt.m151451c(this);
                }
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return obj;
        }
    }

    public C21459db(@NotNull CoroutineDispatcher coroutineDispatcher) {
        Intrinsics.m151744j(coroutineDispatcher, "coroutineDispatcher");
        this.f151362a = coroutineDispatcher;
        this.f151363b = new Object();
        this.f151364c = new CopyOnWriteArrayList();
    }

    /* JADX INFO: renamed from: a */
    public static final void m135310a(C21459db c21459db, Context context) {
        ArrayList arrayList;
        synchronized (c21459db.f151363b) {
            arrayList = new ArrayList(c21459db.f151364c);
            c21459db.f151364c.clear();
            Unit unit = Unit.f175455a;
        }
        int i3 = C21398cb.f150868h;
        C21398cb c21398cbM134801a = C21398cb.a.m134801a(context);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            c21398cbM134801a.m134799a((InterfaceC21853jb) it.next());
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m135311a(C21459db c21459db, Context context, InterfaceC21853jb interfaceC21853jb) {
        synchronized (c21459db.f151363b) {
            c21459db.f151364c.add(interfaceC21853jb);
            int i3 = C21398cb.f150868h;
            C21398cb.a.m134801a(context).m134800b(interfaceC21853jb);
            Unit unit = Unit.f175455a;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final Object m135312a(@NotNull Context context, @NotNull Continuation<? super C21320bb> continuation) {
        return BuildersKt.m158288g(this.f151362a, new a(context, null), continuation);
    }
}
