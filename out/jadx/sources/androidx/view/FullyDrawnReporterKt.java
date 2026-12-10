package androidx.view;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.InlineMarker;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a5\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u001c\u0010\u0005\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0001H\u0086Hø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\b"}, m150671d2 = {"Landroidx/activity/FullyDrawnReporter;", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "", "reporter", "a", "(Landroidx/activity/FullyDrawnReporter;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "activity_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class FullyDrawnReporterKt {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Object, kotlin.Unit] */
    /* JADX INFO: renamed from: a */
    public static final Object m287a(FullyDrawnReporter fullyDrawnReporter, Function1 function1, Continuation continuation) {
        FullyDrawnReporterKt$reportWhenComplete$1 fullyDrawnReporterKt$reportWhenComplete$1;
        FullyDrawnReporter fullyDrawnReporter2;
        if (continuation instanceof FullyDrawnReporterKt$reportWhenComplete$1) {
            fullyDrawnReporterKt$reportWhenComplete$1 = (FullyDrawnReporterKt$reportWhenComplete$1) continuation;
            int i3 = fullyDrawnReporterKt$reportWhenComplete$1.f1426n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                fullyDrawnReporterKt$reportWhenComplete$1.f1426n = i3 - Integer.MIN_VALUE;
            } else {
                fullyDrawnReporterKt$reportWhenComplete$1 = new FullyDrawnReporterKt$reportWhenComplete$1(continuation);
            }
        } else {
            fullyDrawnReporterKt$reportWhenComplete$1 = new FullyDrawnReporterKt$reportWhenComplete$1(continuation);
        }
        Object obj = fullyDrawnReporterKt$reportWhenComplete$1.f1425m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = fullyDrawnReporterKt$reportWhenComplete$1.f1426n;
        try {
            if (i4 == 0) {
                ResultKt.m150695b(obj);
                fullyDrawnReporter.m283c();
                if (fullyDrawnReporter.m285e()) {
                    return Unit.f175455a;
                }
                fullyDrawnReporterKt$reportWhenComplete$1.f1424l = fullyDrawnReporter;
                fullyDrawnReporterKt$reportWhenComplete$1.f1426n = 1;
                fullyDrawnReporter2 = fullyDrawnReporter;
                if (function1.invoke(fullyDrawnReporterKt$reportWhenComplete$1) == objF) {
                    return objF;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                FullyDrawnReporter fullyDrawnReporter3 = (FullyDrawnReporter) fullyDrawnReporterKt$reportWhenComplete$1.f1424l;
                ResultKt.m150695b(obj);
                fullyDrawnReporter2 = fullyDrawnReporter3;
            }
            InlineMarker.m151731b(1);
            fullyDrawnReporter2.m286g();
            InlineMarker.m151730a(1);
            fullyDrawnReporter = Unit.f175455a;
            return fullyDrawnReporter;
        } catch (Throwable th) {
            InlineMarker.m151731b(1);
            fullyDrawnReporter.m286g();
            InlineMarker.m151730a(1);
            throw th;
        }
    }
}
