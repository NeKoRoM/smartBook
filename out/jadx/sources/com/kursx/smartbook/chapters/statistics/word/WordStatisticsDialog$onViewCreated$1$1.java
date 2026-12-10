package com.kursx.smartbook.chapters.statistics.word;

import com.json.InterfaceC13347c3;
import com.kursx.smartbook.shared.DestinationActivity;
import com.kursx.smartbook.shared.Product;
import com.kursx.smartbook.shared.routing.Router;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.chapters.statistics.word.WordStatisticsDialog$onViewCreated$1$1", m151441f = "WordStatisticsDialog.kt", m151442l = {InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR}, m151443m = "invokeSuspend")
final class WordStatisticsDialog$onViewCreated$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f106978l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ WordStatisticsDialog f106979m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WordStatisticsDialog$onViewCreated$1$1(WordStatisticsDialog wordStatisticsDialog, Continuation continuation) {
        super(2, continuation);
        this.f106979m = wordStatisticsDialog;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new WordStatisticsDialog$onViewCreated$1$1(this.f106979m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((WordStatisticsDialog$onViewCreated$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f106978l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Duration.Companion companion = Duration.INSTANCE;
            long jM158179s = DurationKt.m158179s(3, DurationUnit.SECONDS);
            this.f106978l = 1;
            if (DelayKt.m158439c(jM158179s, this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        Router.DefaultImpls.m108934c(this.f106979m.m100959A0(), new DestinationActivity.Store(Product.WORDS_STATISTICS), null, false, false, null, 30, null);
        this.f106979m.m100958v0().f106839o.setChecked(true);
        return Unit.f175455a;
    }
}
