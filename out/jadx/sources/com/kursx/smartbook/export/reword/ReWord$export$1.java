package com.kursx.smartbook.export.reword;

import androidx.fragment.app.FragmentActivity;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\n"}, m150671d2 = {"<anonymous>", "Ljava/io/File;", "callback", "Lkotlin/Function1;", "", ""}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.export.reword.ReWord$export$1", m151441f = "ReWord.kt", m151442l = {}, m151443m = "invokeSuspend")
final class ReWord$export$1 extends SuspendLambda implements Function2<Function1<? super Integer, ? extends Unit>, Continuation<? super File>, Object> {

    /* JADX INFO: renamed from: l */
    int f109356l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f109357m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ FragmentActivity f109358n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ List f109359o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ReWord$export$1(FragmentActivity fragmentActivity, List list, Continuation continuation) {
        super(2, continuation);
        this.f109358n = fragmentActivity;
        this.f109359o = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ReWord$export$1 reWord$export$1 = new ReWord$export$1(this.f109358n, this.f109359o, continuation);
        reWord$export$1.f109357m = obj;
        return reWord$export$1;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(Function1 function1, Continuation continuation) {
        return ((ReWord$export$1) create(function1, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f109356l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        return ReWord.f109353a.m102742m(this.f109358n, this.f109359o, (Function1) this.f109357m);
    }
}
