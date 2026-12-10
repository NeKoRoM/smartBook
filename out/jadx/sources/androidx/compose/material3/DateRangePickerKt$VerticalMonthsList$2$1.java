package androidx.compose.material3;

import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.material3.internal.CalendarModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material3.DateRangePickerKt$VerticalMonthsList$2$1", m151441f = "DateRangePicker.kt", m151442l = {841}, m151443m = "invokeSuspend")
final class DateRangePickerKt$VerticalMonthsList$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f17700l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ LazyListState f17701m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Function1 f17702n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ CalendarModel f17703o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ IntRange f17704p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DateRangePickerKt$VerticalMonthsList$2$1(LazyListState lazyListState, Function1 function1, CalendarModel calendarModel, IntRange intRange, Continuation continuation) {
        super(2, continuation);
        this.f17701m = lazyListState;
        this.f17702n = function1;
        this.f17703o = calendarModel;
        this.f17704p = intRange;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DateRangePickerKt$VerticalMonthsList$2$1(this.f17701m, this.f17702n, this.f17703o, this.f17704p, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((DateRangePickerKt$VerticalMonthsList$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f17700l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            LazyListState lazyListState = this.f17701m;
            Function1 function1 = this.f17702n;
            CalendarModel calendarModel = this.f17703o;
            IntRange intRange = this.f17704p;
            this.f17700l = 1;
            if (DatePickerKt.m11432K(lazyListState, function1, calendarModel, intRange, this) == objF) {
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
