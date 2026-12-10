package androidx.view.contextaware;

import android.content.Context;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuation;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m150671d2 = {"androidx/activity/contextaware/ContextAwareKt$withContextAvailable$2$listener$1", "Landroidx/activity/contextaware/OnContextAvailableListener;", "Landroid/content/Context;", "context", "", "a", "(Landroid/content/Context;)V", "activity_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 176)
@SourceDebugExtension
public final class ContextAwareKt$withContextAvailable$2$listener$1 implements OnContextAvailableListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ CancellableContinuation f1571a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Function1 f1572b;

    @Override // androidx.view.contextaware.OnContextAvailableListener
    /* JADX INFO: renamed from: a */
    public void mo404a(Context context) {
        Object objM150685b;
        Intrinsics.m151744j(context, "context");
        CancellableContinuation cancellableContinuation = this.f1571a;
        Function1 function1 = this.f1572b;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM150685b = Result.m150685b(function1.invoke(context));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM150685b = Result.m150685b(ResultKt.m150694a(th));
        }
        cancellableContinuation.resumeWith(objM150685b);
    }
}
