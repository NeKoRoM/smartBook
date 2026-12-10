package com.yandex.mobile.ads.impl;

import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class ka0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final InterfaceC21752hv f154561a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ka0$a */
    /* JADX INFO: loaded from: classes5.dex */
    @DebugMetadata(m151440c = "com.yandex.mobile.ads.features.debugpanel.domain.GetDebugPanelFeedDataUseCase", m151441f = "GetDebugPanelFeedDataUseCase.kt", m151442l = {15}, m151443m = "invoke")
    static final class C21917a extends ContinuationImpl {

        /* JADX INFO: renamed from: b */
        ka0 f154562b;

        /* JADX INFO: renamed from: c */
        /* synthetic */ Object f154563c;

        /* JADX INFO: renamed from: e */
        int f154565e;

        C21917a(Continuation<? super C21917a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f154563c = obj;
            this.f154565e |= Integer.MIN_VALUE;
            return ka0.this.m138108a(false, this);
        }
    }

    public ka0(@NotNull InterfaceC21752hv repo) {
        Intrinsics.m151744j(repo, "repo");
        this.f154561a = repo;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    /* JADX INFO: renamed from: a */
    public final Object m138108a(boolean z2, @NotNull Continuation<? super C22582uu> continuation) {
        C21917a c21917a;
        ka0 ka0Var;
        C22092mv.a aVar;
        if (continuation instanceof C21917a) {
            c21917a = (C21917a) continuation;
            int i3 = c21917a.f154565e;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c21917a.f154565e = i3 - Integer.MIN_VALUE;
            } else {
                c21917a = new C21917a(continuation);
            }
        } else {
            c21917a = new C21917a(continuation);
        }
        Object objMo137093a = c21917a.f154563c;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c21917a.f154565e;
        if (i4 == 0) {
            ResultKt.m150695b(objMo137093a);
            InterfaceC21752hv interfaceC21752hv = this.f154561a;
            c21917a.f154562b = this;
            c21917a.f154565e = 1;
            objMo137093a = interfaceC21752hv.mo137093a(z2, c21917a);
            if (objMo137093a == objF) {
                return objF;
            }
            ka0Var = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ka0Var = c21917a.f154562b;
            ResultKt.m150695b(objMo137093a);
        }
        C22146nu c22146nu = (C22146nu) objMo137093a;
        List<C21751hu> listM139233c = c22146nu.m139233c();
        C21885ju c21885juM139234d = c22146nu.m139234d();
        C21956kv c21956kvM139238h = c22146nu.m139238h();
        ka0Var.getClass();
        if (c21956kvM139238h.m138321d()) {
            aVar = c21956kvM139238h.m138319b().isEmpty() ? C22092mv.a.f155717b : C22092mv.a.f155718c;
        } else {
            aVar = C22092mv.a.f155719d;
        }
        return new C22582uu(listM139233c, c21885juM139234d, new C22022lv(c21956kvM139238h.m138320c(), new C22092mv(aVar, c21956kvM139238h.m138319b())), c22146nu.m139237g(), c22146nu.m139232b(), c22146nu.m139235e(), c22146nu.m139236f());
    }
}
