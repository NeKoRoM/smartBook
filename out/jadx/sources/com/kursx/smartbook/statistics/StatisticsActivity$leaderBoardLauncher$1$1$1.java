package com.kursx.smartbook.statistics;

import com.kursx.smartbook.statistics.usecase.SendTimeStatisticsToGooglePlay;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003H\n"}, m150671d2 = {"<anonymous>", "", "it", "Lkotlin/Function1;", ""}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.statistics.StatisticsActivity$leaderBoardLauncher$1$1$1", m151441f = "StatisticsActivity.kt", m151442l = {TsExtractor.TS_STREAM_TYPE_DVBSUBS}, m151443m = "invokeSuspend")
final class StatisticsActivity$leaderBoardLauncher$1$1$1 extends SuspendLambda implements Function2<Function1<? super Integer, ? extends Unit>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f118620l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ StatisticsActivity f118621m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StatisticsActivity$leaderBoardLauncher$1$1$1(StatisticsActivity statisticsActivity, Continuation continuation) {
        super(2, continuation);
        this.f118621m = statisticsActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new StatisticsActivity$leaderBoardLauncher$1$1$1(this.f118621m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(Function1 function1, Continuation continuation) {
        return ((StatisticsActivity$leaderBoardLauncher$1$1$1) create(function1, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f118620l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            SendTimeStatisticsToGooglePlay sendTimeStatisticsToGooglePlayM109159T0 = this.f118621m.m109159T0();
            StatisticsActivity statisticsActivity = this.f118621m;
            this.f118620l = 1;
            if (sendTimeStatisticsToGooglePlayM109159T0.invoke(statisticsActivity, this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return Unit.f175455a;
    }
}
