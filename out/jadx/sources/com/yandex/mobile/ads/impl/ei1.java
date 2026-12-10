package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.serialization.SerializationException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@SourceDebugExtension
public final class ei1 implements di1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Context f151948a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final vj1<C21503dv> f151949b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C22585uv f151950c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final bh0 f151951d;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ei1$a */
    @DebugMetadata(m151440c = "com.yandex.mobile.ads.features.debugpanel.data.remote.RemoteDataSourceImpl", m151441f = "RemoteDataSourceImpl.kt", m151442l = {47}, m151443m = "getRemoteData-IoAF18A")
    static final class C21548a extends ContinuationImpl {

        /* JADX INFO: renamed from: b */
        /* synthetic */ Object f151952b;

        /* JADX INFO: renamed from: d */
        int f151954d;

        C21548a(Continuation<? super C21548a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f151952b = obj;
            this.f151954d |= Integer.MIN_VALUE;
            Object objMo135469a = ei1.this.mo135469a(this);
            return objMo135469a == IntrinsicsKt.m151432f() ? objMo135469a : Result.m150684a(objMo135469a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ei1$b */
    /* JADX INFO: loaded from: classes2.dex */
    static final class C21549b extends Lambda implements Function1<C21503dv, Unit> {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ CancellableContinuation<Result<C21503dv>> f151955b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C21549b(CancellableContinuationImpl cancellableContinuationImpl) {
            super(1);
            this.f151955b = cancellableContinuationImpl;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            C21503dv response = (C21503dv) obj;
            Intrinsics.m151744j(response, "response");
            this.f151955b.resumeWith(Result.m150685b(Result.m150684a(Result.m150685b(response))));
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ei1$c */
    /* JADX INFO: loaded from: classes6.dex */
    static final class C21550c extends Lambda implements Function1<sa2, Unit> {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ CancellableContinuation<Result<C21503dv>> f151956b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C21550c(CancellableContinuationImpl cancellableContinuationImpl) {
            super(1);
            this.f151956b = cancellableContinuationImpl;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) throws sa2 {
            sa2 error = (sa2) obj;
            Intrinsics.m151744j(error, "error");
            if (error.getCause() instanceof SerializationException) {
                throw error;
            }
            CancellableContinuation<Result<C21503dv>> cancellableContinuation = this.f151956b;
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuation.resumeWith(Result.m150685b(Result.m150684a(Result.m150685b(ResultKt.m150694a(error)))));
            return Unit.f175455a;
        }
    }

    public ei1(@NotNull Context context, @NotNull vj1<C21503dv> requestPolicy, @NotNull C22585uv urlConfigurator, @NotNull bh0 responseListenerCreator) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(requestPolicy, "requestPolicy");
        Intrinsics.m151744j(urlConfigurator, "urlConfigurator");
        Intrinsics.m151744j(responseListenerCreator, "responseListenerCreator");
        this.f151948a = context;
        this.f151949b = requestPolicy;
        this.f151950c = urlConfigurator;
        this.f151951d = responseListenerCreator;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.yandex.mobile.ads.impl.di1
    @Nullable
    /* JADX INFO: renamed from: a */
    public final Object mo135469a(@NotNull Continuation<? super Result<C21503dv>> continuation) {
        C21548a c21548a;
        if (continuation instanceof C21548a) {
            c21548a = (C21548a) continuation;
            int i3 = c21548a.f151954d;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c21548a.f151954d = i3 - Integer.MIN_VALUE;
            } else {
                c21548a = new C21548a(continuation);
            }
        } else {
            c21548a = new C21548a(continuation);
        }
        Object objM158345v = c21548a.f151952b;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c21548a.f151954d;
        if (i4 == 0) {
            ResultKt.m150695b(objM158345v);
            c21548a.f151954d = 1;
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.m151429c(c21548a), 1);
            cancellableContinuationImpl.m158328C();
            bh0 bh0Var = this.f151951d;
            C21549b onSuccess = new C21549b(cancellableContinuationImpl);
            C21550c onError = new C21550c(cancellableContinuationImpl);
            bh0Var.getClass();
            Intrinsics.m151744j(onSuccess, "onSuccess");
            Intrinsics.m151744j(onError, "onError");
            ok0 request = new ok0(this.f151948a, this.f151950c.m141789a(), this.f151949b, MapsKt.m151206k(), new ah0(onSuccess, onError));
            int i5 = uj1.f159247c;
            uj1 uj1VarM141448a = uj1.C22563a.m141448a();
            Context context = this.f151948a;
            synchronized (uj1VarM141448a) {
                Intrinsics.m151744j(context, "context");
                Intrinsics.m151744j(request, "request");
                n71.m139058a(context).m142443a(request);
            }
            objM158345v = cancellableContinuationImpl.m158345v();
            if (objM158345v == IntrinsicsKt.m151432f()) {
                DebugProbesKt.m151451c(c21548a);
            }
            if (objM158345v == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(objM158345v);
        }
        return ((Result) objM158345v).getValue();
    }
}
