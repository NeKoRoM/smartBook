package androidx.constraintlayout.compose;

import android.os.Handler;
import android.os.Looper;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m150671d2 = {"Lkotlin/Function0;", "", "it", "c", "(Lkotlin/jvm/functions/Function0;)V"}, m150672k = 3, m150673mv = {1, 8, 0})
@SourceDebugExtension
final class ConstraintSetForInlineDsl$observer$1 extends Lambda implements Function1<Function0<? extends Unit>, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ ConstraintSetForInlineDsl f31161g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ConstraintSetForInlineDsl$observer$1(ConstraintSetForInlineDsl constraintSetForInlineDsl) {
        super(1);
        this.f31161g = constraintSetForInlineDsl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final void m24044f(Function0 function0) {
        function0.invoke();
    }

    /* JADX INFO: renamed from: c */
    public final void m24045c(final Function0 function0) {
        if (Intrinsics.m151739e(Looper.myLooper(), Looper.getMainLooper())) {
            function0.invoke();
            return;
        }
        Handler handler = this.f31161g.handler;
        if (handler == null) {
            handler = new Handler(Looper.getMainLooper());
            this.f31161g.handler = handler;
        }
        handler.post(new Runnable() { // from class: androidx.constraintlayout.compose.b
            @Override // java.lang.Runnable
            public final void run() {
                ConstraintSetForInlineDsl$observer$1.m24044f(function0);
            }
        });
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m24045c((Function0) obj);
        return Unit.f175455a;
    }
}
