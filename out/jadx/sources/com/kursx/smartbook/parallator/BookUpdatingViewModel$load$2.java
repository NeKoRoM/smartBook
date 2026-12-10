package com.kursx.smartbook.parallator;

import android.content.Context;
import com.kursx.smartbook.p211db.table.BookEntity;
import java.io.File;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "Lcom/kursx/smartbook/db/table/BookEntity;", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.parallator.BookUpdatingViewModel$load$2", m151441f = "BookUpdatingViewModel.kt", m151442l = {69}, m151443m = "invokeSuspend")
final class BookUpdatingViewModel$load$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super BookEntity>, Object> {

    /* JADX INFO: renamed from: l */
    int f112247l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ BookUpdatingViewModel f112248m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Context f112249n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BookUpdatingViewModel$load$2(BookUpdatingViewModel bookUpdatingViewModel, Context context, Continuation continuation) {
        super(2, continuation);
        this.f112248m = bookUpdatingViewModel;
        this.f112249n = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BookUpdatingViewModel$load$2(this.f112248m, this.f112249n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((BookUpdatingViewModel$load$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f112247l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            BookUpdatingViewModel bookUpdatingViewModel = this.f112248m;
            bookUpdatingViewModel.m104693C(bookUpdatingViewModel.getBookEntity());
            BookUpdatingViewModel bookUpdatingViewModel2 = this.f112248m;
            File fileM101115k = bookUpdatingViewModel2.getFilesManager().m101115k(this.f112248m.getBookEntity().m101719x());
            Context context = this.f112249n;
            this.f112247l = 1;
            if (bookUpdatingViewModel2.m104833h(fileM101115k, context, this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        BookUpdatingViewModel bookUpdatingViewModel3 = this.f112248m;
        bookUpdatingViewModel3.m104846x(bookUpdatingViewModel3.getBookEntity().m101713r(), this.f112248m.mo104687q().getItems());
        return this.f112248m.getBookEntity();
    }
}
