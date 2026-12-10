package kotlin.sequences;

import com.google.android.gms.ads.RequestConfiguration;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\b\b\u0001\u0010\u0003*\u0002H\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0004H\u008a@"}, m150671d2 = {"<anonymous>", "", "S", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlin/sequences/SequenceScope;"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlin.sequences.SequencesKt___SequencesKt$runningReduce$1", m151441f = "_Sequences.kt", m151442l = {2368, 2371}, m151443m = "invokeSuspend")
final class SequencesKt___SequencesKt$runningReduce$1 extends RestrictedSuspendLambda implements Function2<SequenceScope<Object>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f180362l;

    /* JADX INFO: renamed from: m */
    Object f180363m;

    /* JADX INFO: renamed from: n */
    int f180364n;

    /* JADX INFO: renamed from: o */
    private /* synthetic */ Object f180365o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ Sequence f180366p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ Function2 f180367q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SequencesKt___SequencesKt$runningReduce$1(Sequence sequence, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.f180366p = sequence;
        this.f180367q = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        SequencesKt___SequencesKt$runningReduce$1 sequencesKt___SequencesKt$runningReduce$1 = new SequencesKt___SequencesKt$runningReduce$1(this.f180366p, this.f180367q, continuation);
        sequencesKt___SequencesKt$runningReduce$1.f180365o = obj;
        return sequencesKt___SequencesKt$runningReduce$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(SequenceScope sequenceScope, Continuation continuation) {
        return ((SequencesKt___SequencesKt$runningReduce$1) create(sequenceScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SequenceScope sequenceScope;
        Object next;
        Iterator it;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f180364n;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            sequenceScope = (SequenceScope) this.f180365o;
            Iterator f180295a = this.f180366p.getF180295a();
            if (f180295a.hasNext()) {
                next = f180295a.next();
                this.f180365o = sequenceScope;
                this.f180362l = f180295a;
                this.f180363m = next;
                this.f180364n = 1;
                if (sequenceScope.mo157773a(next, this) == objF) {
                    return objF;
                }
                it = f180295a;
            }
            return Unit.f175455a;
        }
        if (i3 != 1 && i3 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        next = this.f180363m;
        it = (Iterator) this.f180362l;
        sequenceScope = (SequenceScope) this.f180365o;
        ResultKt.m150695b(obj);
        while (it.hasNext()) {
            next = this.f180367q.invoke(next, it.next());
            this.f180365o = sequenceScope;
            this.f180362l = it;
            this.f180363m = next;
            this.f180364n = 2;
            if (sequenceScope.mo157773a(next, this) == objF) {
                return objF;
            }
        }
        return Unit.f175455a;
    }
}
