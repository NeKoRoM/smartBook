package com.kursx.smartbook.load.epub;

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
import nl.siegmann.epublib.domain.EpubBook;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\n"}, m150671d2 = {"<anonymous>", "Lcom/kursx/smartbook/db/table/BookEntity;", "it", "Lkotlin/Function1;", "", ""}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.load.epub.EpubLoader$initView$1$1$1", m151441f = "EpubLoader.kt", m151442l = {}, m151443m = "invokeSuspend")
final class EpubLoader$initView$1$1$1 extends SuspendLambda implements Function2<Function1<? super Integer, ? extends Unit>, Continuation<? super BookEntity>, Object> {

    /* JADX INFO: renamed from: l */
    int f111114l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ EpubLoader f111115m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ LoadActivity f111116n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ EpubBook f111117o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ File f111118p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ EpubDescriptionView f111119q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    EpubLoader$initView$1$1$1(EpubLoader epubLoader, LoadActivity loadActivity, EpubBook epubBook, File file, EpubDescriptionView epubDescriptionView, Continuation continuation) {
        super(2, continuation);
        this.f111115m = epubLoader;
        this.f111116n = loadActivity;
        this.f111117o = epubBook;
        this.f111118p = file;
        this.f111119q = epubDescriptionView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new EpubLoader$initView$1$1$1(this.f111115m, this.f111116n, this.f111117o, this.f111118p, this.f111119q, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(Function1 function1, Continuation continuation) {
        return ((EpubLoader$initView$1$1$1) create(function1, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f111114l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        EpubLoader epubLoader = this.f111115m;
        LoadActivity loadActivity = this.f111116n;
        return epubLoader.m104029h(loadActivity, this.f111117o, this.f111118p, this.f111119q, loadActivity.m103976J0(), this.f111119q.getBookEntity());
    }
}
