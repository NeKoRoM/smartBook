package androidx.view;

import android.app.Activity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: renamed from: androidx.activity.PipHintTrackerKt$trackPipAnimationHintView$2, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m150671d2 = {"Landroid/graphics/Rect;", "hint", "", "a", "(Landroid/graphics/Rect;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, m150672k = 3, m150673mv = {1, 8, 0})
final class Rect<T> implements FlowCollector {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Activity f1461b;

    @Override // kotlinx.coroutines.flow.FlowCollector
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object emit(android.graphics.Rect rect, Continuation continuation) {
        Api26Impl.f1388a.m248a(this.f1461b, rect);
        return Unit.f175455a;
    }
}
