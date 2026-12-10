package kotlin.sequences;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlin/sequences/SequenceScope;"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlin.sequences.SequencesKt__SequencesKt$ifEmpty$1", m151441f = "Sequences.kt", m151442l = {69, IronSourceConstants.TEST_SUITE_OPENED_SUCCESSFULLY}, m151443m = "invokeSuspend")
final class SequencesKt__SequencesKt$ifEmpty$1 extends RestrictedSuspendLambda implements Function2<SequenceScope<Object>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f180308l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f180309m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Sequence f180310n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Function0 f180311o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SequencesKt__SequencesKt$ifEmpty$1(Sequence sequence, Function0 function0, Continuation continuation) {
        super(2, continuation);
        this.f180310n = sequence;
        this.f180311o = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        SequencesKt__SequencesKt$ifEmpty$1 sequencesKt__SequencesKt$ifEmpty$1 = new SequencesKt__SequencesKt$ifEmpty$1(this.f180310n, this.f180311o, continuation);
        sequencesKt__SequencesKt$ifEmpty$1.f180309m = obj;
        return sequencesKt__SequencesKt$ifEmpty$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(SequenceScope sequenceScope, Continuation continuation) {
        return ((SequencesKt__SequencesKt$ifEmpty$1) create(sequenceScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f180308l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            SequenceScope sequenceScope = (SequenceScope) this.f180309m;
            Iterator f180295a = this.f180310n.getF180295a();
            if (f180295a.hasNext()) {
                this.f180308l = 1;
                if (sequenceScope.mo157774b(f180295a, this) == objF) {
                    return objF;
                }
            } else {
                Sequence sequence = (Sequence) this.f180311o.invoke();
                this.f180308l = 2;
                if (sequenceScope.m157776d(sequence, this) == objF) {
                    return objF;
                }
            }
        } else {
            if (i3 != 1 && i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return Unit.f175455a;
    }
}
