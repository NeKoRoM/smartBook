package com.kursx.smartbook.statistics;

import com.kursx.smartbook.shared.view.DropDown;
import java.util.Calendar;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.statistics.StatisticsPresenter$initSpinner$1$onItemSelected$1", m151441f = "StatisticsPresenter.kt", m151442l = {98, 101, 104}, m151443m = "invokeSuspend")
final class StatisticsPresenter$initSpinner$1$onItemSelected$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f118696l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ StatisticsPresenter f118697m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ int f118698n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ DropDown f118699o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StatisticsPresenter$initSpinner$1$onItemSelected$1(StatisticsPresenter statisticsPresenter, int i3, DropDown dropDown, Continuation continuation) {
        super(2, continuation);
        this.f118697m = statisticsPresenter;
        this.f118698n = i3;
        this.f118699o = dropDown;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new StatisticsPresenter$initSpinner$1$onItemSelected$1(this.f118697m, this.f118698n, this.f118699o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((StatisticsPresenter$initSpinner$1$onItemSelected$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List list;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f118696l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            int i4 = this.f118697m.currentPosition;
            int i5 = this.f118698n;
            if (i4 != i5) {
                this.f118697m.currentPosition = i5;
                String string = this.f118699o.getSpinner().getAdapter().getItem(this.f118698n).toString();
                if (this.f118697m.currentPosition == this.f118699o.getSpinner().getAdapter().getCount() - 1) {
                    StatisticsPresenter statisticsPresenter = this.f118697m;
                    this.f118696l = 1;
                    obj = statisticsPresenter.m109201L(this);
                    if (obj == objF) {
                        return objF;
                    }
                    list = (List) obj;
                    this.f118697m.m109209K(list);
                } else if (new Regex("20\\d{2}").m157911i(string)) {
                    StatisticsPresenter statisticsPresenter2 = this.f118697m;
                    int i6 = Integer.parseInt(string);
                    this.f118696l = 2;
                    obj = statisticsPresenter2.m109203N(i6, this);
                    if (obj == objF) {
                        return objF;
                    }
                    list = (List) obj;
                    this.f118697m.m109209K(list);
                } else {
                    StatisticsPresenter statisticsPresenter3 = this.f118697m;
                    boolean z2 = this.f118698n == Calendar.getInstance().get(2);
                    this.f118696l = 3;
                    obj = statisticsPresenter3.m109202M(z2, this);
                    if (obj == objF) {
                        return objF;
                    }
                    list = (List) obj;
                    this.f118697m.m109209K(list);
                }
            }
        } else if (i3 == 1) {
            ResultKt.m150695b(obj);
            list = (List) obj;
            this.f118697m.m109209K(list);
        } else if (i3 == 2) {
            ResultKt.m150695b(obj);
            list = (List) obj;
            this.f118697m.m109209K(list);
        } else {
            if (i3 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
            list = (List) obj;
            this.f118697m.m109209K(list);
        }
        return Unit.f175455a;
    }
}
