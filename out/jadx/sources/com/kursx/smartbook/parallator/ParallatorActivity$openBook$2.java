package com.kursx.smartbook.parallator;

import androidx.core.os.BundleKt;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.shared.DestinationActivity;
import com.kursx.smartbook.shared.routing.Router;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.parallator.ParallatorActivity$openBook$2", m151441f = "ParallatorActivity.kt", m151442l = {}, m151443m = "invokeSuspend")
final class ParallatorActivity$openBook$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f112353l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ ParallatorActivity f112354m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ BookEntity f112355n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ParallatorActivity$openBook$2(ParallatorActivity parallatorActivity, BookEntity bookEntity, Continuation continuation) {
        super(2, continuation);
        this.f112354m = parallatorActivity;
        this.f112355n = bookEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ParallatorActivity$openBook$2(this.f112354m, this.f112355n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ParallatorActivity$openBook$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f112353l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        Router.DefaultImpls.m108934c(this.f112354m.m104795P0(), DestinationActivity.Chapters.f117274b, BundleKt.m27422b(TuplesKt.m150704a("BOOK_ID", Boxing.m151437e(this.f112355n.getId()))), true, false, null, 24, null);
        return Unit.f175455a;
    }
}
