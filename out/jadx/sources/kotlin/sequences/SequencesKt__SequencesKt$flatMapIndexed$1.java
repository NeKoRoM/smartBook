package kotlin.sequences;

import com.google.android.gms.ads.RequestConfiguration;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003\"\u0004\b\u0002\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u0005H\u008a@"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "C", "R", "Lkotlin/sequences/SequenceScope;"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlin.sequences.SequencesKt__SequencesKt$flatMapIndexed$1", m151441f = "Sequences.kt", m151442l = {350}, m151443m = "invokeSuspend")
final class SequencesKt__SequencesKt$flatMapIndexed$1 extends RestrictedSuspendLambda implements Function2<SequenceScope<Object>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f180296l;

    /* JADX INFO: renamed from: m */
    int f180297m;

    /* JADX INFO: renamed from: n */
    int f180298n;

    /* JADX INFO: renamed from: o */
    private /* synthetic */ Object f180299o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ Sequence f180300p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ Function2 f180301q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ Function1 f180302r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SequencesKt__SequencesKt$flatMapIndexed$1(Sequence sequence, Function2 function2, Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.f180300p = sequence;
        this.f180301q = function2;
        this.f180302r = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        SequencesKt__SequencesKt$flatMapIndexed$1 sequencesKt__SequencesKt$flatMapIndexed$1 = new SequencesKt__SequencesKt$flatMapIndexed$1(this.f180300p, this.f180301q, this.f180302r, continuation);
        sequencesKt__SequencesKt$flatMapIndexed$1.f180299o = obj;
        return sequencesKt__SequencesKt$flatMapIndexed$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(SequenceScope sequenceScope, Continuation continuation) {
        return ((SequencesKt__SequencesKt$flatMapIndexed$1) create(sequenceScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SequenceScope sequenceScope;
        Iterator f180295a;
        int i3;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = this.f180298n;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            sequenceScope = (SequenceScope) this.f180299o;
            f180295a = this.f180300p.getF180295a();
            i3 = 0;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i5 = this.f180297m;
            f180295a = (Iterator) this.f180296l;
            sequenceScope = (SequenceScope) this.f180299o;
            ResultKt.m150695b(obj);
            i3 = i5;
        }
        while (f180295a.hasNext()) {
            Object next = f180295a.next();
            Function2 function2 = this.f180301q;
            int i6 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.m151052x();
            }
            Iterator it = (Iterator) this.f180302r.invoke(function2.invoke(Boxing.m151437e(i3), next));
            this.f180299o = sequenceScope;
            this.f180296l = f180295a;
            this.f180297m = i6;
            this.f180298n = 1;
            if (sequenceScope.mo157774b(it, this) == objF) {
                return objF;
            }
            i3 = i6;
        }
        return Unit.f175455a;
    }
}
