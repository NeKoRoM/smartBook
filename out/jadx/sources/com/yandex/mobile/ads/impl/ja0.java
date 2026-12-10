package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class ja0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final InterfaceC21752hv f154116a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ja0$a */
    /* JADX INFO: loaded from: classes3.dex */
    @DebugMetadata(m151440c = "com.yandex.mobile.ads.features.debugpanel.domain.GetAdUnitsDataUseCase", m151441f = "GetAdUnitsDataUseCase.kt", m151442l = {12}, m151443m = "invoke")
    static final class C21852a extends ContinuationImpl {

        /* JADX INFO: renamed from: b */
        /* synthetic */ Object f154117b;

        /* JADX INFO: renamed from: d */
        int f154119d;

        C21852a(Continuation<? super C21852a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f154117b = obj;
            this.f154119d |= Integer.MIN_VALUE;
            return ja0.this.m137718a(false, this);
        }
    }

    public ja0(@NotNull InterfaceC21752hv repo) {
        Intrinsics.m151744j(repo, "repo");
        this.f154116a = repo;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    /* JADX INFO: renamed from: a */
    public final Object m137718a(boolean z2, @NotNull Continuation<? super C21371bu> continuation) {
        C21852a c21852a;
        if (continuation instanceof C21852a) {
            c21852a = (C21852a) continuation;
            int i3 = c21852a.f154119d;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c21852a.f154119d = i3 - Integer.MIN_VALUE;
            } else {
                c21852a = new C21852a(continuation);
            }
        } else {
            c21852a = new C21852a(continuation);
        }
        Object objMo137093a = c21852a.f154117b;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c21852a.f154119d;
        if (i4 == 0) {
            ResultKt.m150695b(objMo137093a);
            InterfaceC21752hv interfaceC21752hv = this.f154116a;
            c21852a.f154119d = 1;
            objMo137093a = interfaceC21752hv.mo137093a(z2, c21852a);
            if (objMo137093a == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(objMo137093a);
        }
        List<C22521tt> listM139231a = ((C22146nu) objMo137093a).m139231a();
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(listM139231a, 10));
        for (C22521tt c22521tt : listM139231a) {
            arrayList.add(new C22654vt(c22521tt.m141175d(), c22521tt.m141173b(), c22521tt.m141172a()));
        }
        return new C21371bu(arrayList);
    }
}
