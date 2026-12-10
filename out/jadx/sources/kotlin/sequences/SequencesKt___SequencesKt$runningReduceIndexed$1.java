package kotlin.sequences;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.mediationsdk.utils.IronSourceConstants;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\b\b\u0001\u0010\u0003*\u0002H\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0004H\u008a@"}, m150671d2 = {"<anonymous>", "", "S", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlin/sequences/SequenceScope;"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlin.sequences.SequencesKt___SequencesKt$runningReduceIndexed$1", m151441f = "_Sequences.kt", m151442l = {2397, IronSourceConstants.IS_CAP_SESSION}, m151443m = "invokeSuspend")
final class SequencesKt___SequencesKt$runningReduceIndexed$1 extends RestrictedSuspendLambda implements Function2<SequenceScope<Object>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f180368l;

    /* JADX INFO: renamed from: m */
    Object f180369m;

    /* JADX INFO: renamed from: n */
    int f180370n;

    /* JADX INFO: renamed from: o */
    int f180371o;

    /* JADX INFO: renamed from: p */
    private /* synthetic */ Object f180372p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ Sequence f180373q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ Function3 f180374r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SequencesKt___SequencesKt$runningReduceIndexed$1(Sequence sequence, Function3 function3, Continuation continuation) {
        super(2, continuation);
        this.f180373q = sequence;
        this.f180374r = function3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        SequencesKt___SequencesKt$runningReduceIndexed$1 sequencesKt___SequencesKt$runningReduceIndexed$1 = new SequencesKt___SequencesKt$runningReduceIndexed$1(this.f180373q, this.f180374r, continuation);
        sequencesKt___SequencesKt$runningReduceIndexed$1.f180372p = obj;
        return sequencesKt___SequencesKt$runningReduceIndexed$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(SequenceScope sequenceScope, Continuation continuation) {
        return ((SequencesKt___SequencesKt$runningReduceIndexed$1) create(sequenceScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SequenceScope sequenceScope;
        Iterator f180295a;
        Object next;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f180371o;
        int i4 = 1;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            sequenceScope = (SequenceScope) this.f180372p;
            f180295a = this.f180373q.getF180295a();
            if (f180295a.hasNext()) {
                next = f180295a.next();
                this.f180372p = sequenceScope;
                this.f180368l = f180295a;
                this.f180369m = next;
                this.f180371o = 1;
                if (sequenceScope.mo157773a(next, this) == objF) {
                    return objF;
                }
            }
            return Unit.f175455a;
        }
        if (i3 == 1) {
            next = this.f180369m;
            f180295a = (Iterator) this.f180368l;
            sequenceScope = (SequenceScope) this.f180372p;
            ResultKt.m150695b(obj);
        } else {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i5 = this.f180370n;
            Object obj2 = this.f180369m;
            f180295a = (Iterator) this.f180368l;
            sequenceScope = (SequenceScope) this.f180372p;
            ResultKt.m150695b(obj);
            i4 = i5;
            next = obj2;
        }
        while (f180295a.hasNext()) {
            Function3 function3 = this.f180374r;
            int i6 = i4 + 1;
            if (i4 < 0) {
                CollectionsKt.m151052x();
            }
            Object objInvoke = function3.invoke(Boxing.m151437e(i4), next, f180295a.next());
            this.f180372p = sequenceScope;
            this.f180368l = f180295a;
            this.f180369m = objInvoke;
            this.f180370n = i6;
            this.f180371o = 2;
            if (sequenceScope.mo157773a(objInvoke, this) == objF) {
                return objF;
            }
            next = objInvoke;
            i4 = i6;
        }
        return Unit.f175455a;
    }
}
