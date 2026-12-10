package com.yandex.mobile.ads.impl;

import com.google.protobuf.DescriptorProtos;
import java.util.Collection;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension
public final class i60 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22422s6 f153476a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final c60 f153477b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final g60 f153478c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final d60 f153479d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final MutableStateFlow<List<s50>> f153480e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final MutableStateFlow f153481f;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.i60$a */
    @DebugMetadata(m151440c = "com.monetization.ads.feed.data.FeedItemsRepository", m151441f = "FeedItemsRepository.kt", m151442l = {DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER, 37}, m151443m = "loadNewFeedItem")
    static final class C21773a extends ContinuationImpl {

        /* JADX INFO: renamed from: b */
        i60 f153482b;

        /* JADX INFO: renamed from: c */
        /* synthetic */ Object f153483c;

        /* JADX INFO: renamed from: e */
        int f153485e;

        C21773a(Continuation<? super C21773a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f153483c = obj;
            this.f153485e |= Integer.MIN_VALUE;
            return i60.this.m137236a(this);
        }
    }

    public i60(@NotNull C22422s6 adRequestData, @NotNull c60 loadDataSource, @NotNull g60 preloadDataSource, @NotNull d60 loadEnoughMemoryValidator) {
        Intrinsics.m151744j(adRequestData, "adRequestData");
        Intrinsics.m151744j(loadDataSource, "loadDataSource");
        Intrinsics.m151744j(preloadDataSource, "preloadDataSource");
        Intrinsics.m151744j(loadEnoughMemoryValidator, "loadEnoughMemoryValidator");
        this.f153476a = adRequestData;
        this.f153477b = loadDataSource;
        this.f153478c = preloadDataSource;
        this.f153479d = loadEnoughMemoryValidator;
        MutableStateFlow<List<s50>> mutableStateFlowM159308a = StateFlowKt.m159308a(CollectionsKt.m151042n());
        this.f153480e = mutableStateFlowM159308a;
        this.f153481f = mutableStateFlowM159308a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m137236a(Continuation<? super xe1> continuation) {
        C21773a c21773a;
        i60 i60Var;
        i60 i60Var2;
        s50 s50Var;
        MutableStateFlow<List<s50>> mutableStateFlow;
        Object value;
        if (continuation instanceof C21773a) {
            c21773a = (C21773a) continuation;
            int i3 = c21773a.f153485e;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c21773a.f153485e = i3 - Integer.MIN_VALUE;
            } else {
                c21773a = new C21773a(continuation);
            }
        } else {
            c21773a = new C21773a(continuation);
        }
        Object objM134723a = c21773a.f153483c;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c21773a.f153485e;
        if (i4 != 0) {
            if (i4 == 1) {
                i60Var = c21773a.f153482b;
                ResultKt.m150695b(objM134723a);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i60Var2 = c21773a.f153482b;
                ResultKt.m150695b(objM134723a);
            }
            s50Var = (s50) objM134723a;
            mutableStateFlow = i60Var2.f153480e;
            do {
                value = mutableStateFlow.getValue();
            } while (!mutableStateFlow.compareAndSet(value, CollectionsKt.m151107U0((Collection) i60Var2.f153480e.getValue(), s50Var)));
            return new xe1.C22748b(s50Var);
        }
        ResultKt.m150695b(objM134723a);
        c60 c60Var = this.f153477b;
        C22422s6 c22422s6 = this.f153476a;
        List<s50> list = (List) this.f153481f.getValue();
        c21773a.f153482b = this;
        c21773a.f153485e = 1;
        objM134723a = c60Var.m134723a(c22422s6, list, c21773a);
        if (objM134723a == objF) {
            return objF;
        }
        i60Var = this;
        f60 f60Var = (f60) objM134723a;
        if (!(f60Var instanceof f60.C21588b)) {
            if (f60Var instanceof f60.C21587a) {
                return new xe1.C22747a(((f60.C21587a) f60Var).m136103a());
            }
            throw new NoWhenBranchMatchedException();
        }
        g60 g60Var = i60Var.f153478c;
        qn0 qn0VarM136104a = ((f60.C21588b) f60Var).m136104a();
        c21773a.f153482b = i60Var;
        c21773a.f153485e = 2;
        objM134723a = g60Var.m136611a(qn0VarM136104a, c21773a);
        if (objM134723a == objF) {
            return objF;
        }
        i60Var2 = i60Var;
        s50Var = (s50) objM134723a;
        mutableStateFlow = i60Var2.f153480e;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, CollectionsKt.m151107U0((Collection) i60Var2.f153480e.getValue(), s50Var)));
        return new xe1.C22748b(s50Var);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final MutableStateFlow m137237a() {
        return this.f153481f;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final Object m137238b(@NotNull Continuation<? super xe1> continuation) {
        return this.f153479d.m135235a() ? m137236a(continuation) : new xe1.C22747a(C22485t6.m141005m());
    }
}
