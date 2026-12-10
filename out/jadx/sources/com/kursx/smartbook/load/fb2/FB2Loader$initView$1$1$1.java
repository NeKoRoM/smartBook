package com.kursx.smartbook.load.fb2;

import com.kursx.fb2.FictionBook;
import com.kursx.smartbook.load.LoadActivity;
import com.kursx.smartbook.p211db.table.BookEntity;
import java.io.File;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\n"}, m150671d2 = {"<anonymous>", "Lcom/kursx/smartbook/db/table/BookEntity;", "it", "Lkotlin/Function1;", "", ""}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.load.fb2.FB2Loader$initView$1$1$1", m151441f = "FB2Loader.kt", m151442l = {}, m151443m = "invokeSuspend")
final class FB2Loader$initView$1$1$1 extends SuspendLambda implements Function2<Function1<? super Integer, ? extends Unit>, Continuation<? super BookEntity>, Object> {

    /* JADX INFO: renamed from: l */
    int f111147l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ FB2Loader f111148m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ LoadActivity f111149n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ FictionBook f111150o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ File f111151p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ Fb2DescriptionView f111152q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FB2Loader$initView$1$1$1(FB2Loader fB2Loader, LoadActivity loadActivity, FictionBook fictionBook, File file, Fb2DescriptionView fb2DescriptionView, Continuation continuation) {
        super(2, continuation);
        this.f111148m = fB2Loader;
        this.f111149n = loadActivity;
        this.f111150o = fictionBook;
        this.f111151p = file;
        this.f111152q = fb2DescriptionView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new FB2Loader$initView$1$1$1(this.f111148m, this.f111149n, this.f111150o, this.f111151p, this.f111152q, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(Function1 function1, Continuation continuation) {
        return ((FB2Loader$initView$1$1$1) create(function1, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f111147l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        FB2Loader fB2Loader = this.f111148m;
        LoadActivity loadActivity = this.f111149n;
        return fB2Loader.m104043h(loadActivity, this.f111150o, this.f111151p, this.f111152q, loadActivity.m103976J0(), this.f111152q.getBookEntity());
    }
}
