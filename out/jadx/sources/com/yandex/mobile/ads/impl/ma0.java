package com.yandex.mobile.ads.impl;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@SourceDebugExtension
public final class ma0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final InterfaceC21752hv f155417a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ma0$a */
    @DebugMetadata(m151440c = "com.yandex.mobile.ads.features.debugpanel.domain.GetMediationNetworkDataUseCase", m151441f = "GetMediationNetworkDataUseCase.kt", m151442l = {12}, m151443m = "invoke")
    static final class C22049a extends ContinuationImpl {

        /* JADX INFO: renamed from: b */
        String f155418b;

        /* JADX INFO: renamed from: c */
        /* synthetic */ Object f155419c;

        /* JADX INFO: renamed from: e */
        int f155421e;

        C22049a(Continuation<? super C22049a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f155419c = obj;
            this.f155421e |= Integer.MIN_VALUE;
            return ma0.this.m138823a(null, false, this);
        }
    }

    public ma0(@NotNull InterfaceC21752hv repo) {
        Intrinsics.m151744j(repo, "repo");
        this.f155417a = repo;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    /* JADX INFO: renamed from: a */
    public final Object m138823a(@NotNull String str, boolean z2, @NotNull Continuation<? super C21502du> continuation) {
        C22049a c22049a;
        if (continuation instanceof C22049a) {
            c22049a = (C22049a) continuation;
            int i3 = c22049a.f155421e;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c22049a.f155421e = i3 - Integer.MIN_VALUE;
            } else {
                c22049a = new C22049a(continuation);
            }
        } else {
            c22049a = new C22049a(continuation);
        }
        Object objMo137093a = c22049a.f155419c;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c22049a.f155421e;
        if (i4 == 0) {
            ResultKt.m150695b(objMo137093a);
            InterfaceC21752hv interfaceC21752hv = this.f155417a;
            c22049a.f155418b = str;
            c22049a.f155421e = 1;
            objMo137093a = interfaceC21752hv.mo137093a(z2, c22049a);
            if (objMo137093a == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = c22049a.f155418b;
            ResultKt.m150695b(objMo137093a);
        }
        for (Object obj : ((C22146nu) objMo137093a).m139232b().m136463a()) {
            if (Intrinsics.m151739e(((C21502du) obj).m135568e(), str)) {
                return obj;
            }
        }
        return null;
    }
}
