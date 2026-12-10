package kotlin.sequences;

import com.google.android.gms.ads.RequestConfiguration;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.random.Random;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlin/sequences/SequenceScope;"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlin.sequences.SequencesKt__SequencesKt$shuffled$1", m151441f = "Sequences.kt", m151442l = {145}, m151443m = "invokeSuspend")
final class SequencesKt__SequencesKt$shuffled$1 extends RestrictedSuspendLambda implements Function2<SequenceScope<Object>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f180312l;

    /* JADX INFO: renamed from: m */
    int f180313m;

    /* JADX INFO: renamed from: n */
    private /* synthetic */ Object f180314n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Sequence f180315o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ Random f180316p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SequencesKt__SequencesKt$shuffled$1(Sequence sequence, Random random, Continuation continuation) {
        super(2, continuation);
        this.f180315o = sequence;
        this.f180316p = random;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        SequencesKt__SequencesKt$shuffled$1 sequencesKt__SequencesKt$shuffled$1 = new SequencesKt__SequencesKt$shuffled$1(this.f180315o, this.f180316p, continuation);
        sequencesKt__SequencesKt$shuffled$1.f180314n = obj;
        return sequencesKt__SequencesKt$shuffled$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(SequenceScope sequenceScope, Continuation continuation) {
        return ((SequencesKt__SequencesKt$shuffled$1) create(sequenceScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List listP;
        SequenceScope sequenceScope;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f180313m;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            SequenceScope sequenceScope2 = (SequenceScope) this.f180314n;
            listP = SequencesKt.m157808P(this.f180315o);
            sequenceScope = sequenceScope2;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            listP = (List) this.f180312l;
            sequenceScope = (SequenceScope) this.f180314n;
            ResultKt.m150695b(obj);
        }
        while (!listP.isEmpty()) {
            int iMo151841j = this.f180316p.mo151841j(listP.size());
            Object objP = CollectionsKt.m151071P(listP);
            if (iMo151841j < listP.size()) {
                objP = listP.set(iMo151841j, objP);
            }
            this.f180314n = sequenceScope;
            this.f180312l = listP;
            this.f180313m = 1;
            if (sequenceScope.mo157773a(objP, this) == objF) {
                return objF;
            }
        }
        return Unit.f175455a;
    }
}
