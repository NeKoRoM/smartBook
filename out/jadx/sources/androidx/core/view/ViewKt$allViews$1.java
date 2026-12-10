package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequenceScope;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlin/sequences/SequenceScope;", "Landroid/view/View;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.core.view.ViewKt$allViews$1", m151441f = "View.kt", m151442l = {409, 411}, m151443m = "invokeSuspend")
final class ViewKt$allViews$1 extends RestrictedSuspendLambda implements Function2<SequenceScope<? super View>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f36003l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f36004m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ View f36005n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ViewKt$allViews$1(View view, Continuation continuation) {
        super(2, continuation);
        this.f36005n = view;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ViewKt$allViews$1 viewKt$allViews$1 = new ViewKt$allViews$1(this.f36005n, continuation);
        viewKt$allViews$1.f36004m = obj;
        return viewKt$allViews$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(SequenceScope sequenceScope, Continuation continuation) {
        return ((ViewKt$allViews$1) create(sequenceScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SequenceScope sequenceScope;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f36003l;
        if (i3 != 0) {
            if (i3 == 1) {
                sequenceScope = (SequenceScope) this.f36004m;
                ResultKt.m150695b(obj);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        sequenceScope = (SequenceScope) this.f36004m;
        View view = this.f36005n;
        this.f36004m = sequenceScope;
        this.f36003l = 1;
        if (sequenceScope.mo157773a(view, this) == objF) {
            return objF;
        }
        View view2 = this.f36005n;
        if (view2 instanceof ViewGroup) {
            Sequence sequenceM28100c = ViewGroupKt.m28100c((ViewGroup) view2);
            this.f36004m = null;
            this.f36003l = 2;
            if (sequenceScope.m157776d(sequenceM28100c, this) == objF) {
                return objF;
            }
        }
        return Unit.f175455a;
    }
}
