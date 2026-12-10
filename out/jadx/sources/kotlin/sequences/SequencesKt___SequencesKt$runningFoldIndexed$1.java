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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00030\u0004H\u008a@"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "Lkotlin/sequences/SequenceScope;"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlin.sequences.SequencesKt___SequencesKt$runningFoldIndexed$1", m151441f = "_Sequences.kt", m151442l = {2339, 2344}, m151443m = "invokeSuspend")
final class SequencesKt___SequencesKt$runningFoldIndexed$1 extends RestrictedSuspendLambda implements Function2<SequenceScope<Object>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f180354l;

    /* JADX INFO: renamed from: m */
    Object f180355m;

    /* JADX INFO: renamed from: n */
    int f180356n;

    /* JADX INFO: renamed from: o */
    int f180357o;

    /* JADX INFO: renamed from: p */
    private /* synthetic */ Object f180358p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ Object f180359q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ Sequence f180360r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ Function3 f180361s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SequencesKt___SequencesKt$runningFoldIndexed$1(Object obj, Sequence sequence, Function3 function3, Continuation continuation) {
        super(2, continuation);
        this.f180359q = obj;
        this.f180360r = sequence;
        this.f180361s = function3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        SequencesKt___SequencesKt$runningFoldIndexed$1 sequencesKt___SequencesKt$runningFoldIndexed$1 = new SequencesKt___SequencesKt$runningFoldIndexed$1(this.f180359q, this.f180360r, this.f180361s, continuation);
        sequencesKt___SequencesKt$runningFoldIndexed$1.f180358p = obj;
        return sequencesKt___SequencesKt$runningFoldIndexed$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(SequenceScope sequenceScope, Continuation continuation) {
        return ((SequencesKt___SequencesKt$runningFoldIndexed$1) create(sequenceScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0055  */
    /* JADX WARN: Code duplicated, block: B:18:0x005f  */
    /* JADX WARN: Code duplicated, block: B:22:0x007b A[LOOP:0: B:14:0x004f->B:22:0x007b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:25:0x007a A[SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SequenceScope sequenceScope;
        Object obj2;
        Iterator f180295a;
        int i3;
        SequenceScope sequenceScope2;
        int i4;
        Object objInvoke;
        Object objF = IntrinsicsKt.m151432f();
        int i5 = this.f180357o;
        if (i5 != 0) {
            if (i5 == 1) {
                sequenceScope = (SequenceScope) this.f180358p;
                ResultKt.m150695b(obj);
            } else {
                if (i5 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i6 = this.f180356n;
                f180295a = (Iterator) this.f180355m;
                Object obj3 = this.f180354l;
                sequenceScope2 = (SequenceScope) this.f180358p;
                ResultKt.m150695b(obj);
                obj2 = obj3;
                i3 = i6;
            }
            while (f180295a.hasNext()) {
                Object next = f180295a.next();
                Function3 function3 = this.f180361s;
                i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt.m151052x();
                }
                objInvoke = function3.invoke(Boxing.m151437e(i3), obj2, next);
                this.f180358p = sequenceScope2;
                this.f180354l = objInvoke;
                this.f180355m = f180295a;
                this.f180356n = i4;
                this.f180357o = 2;
                if (sequenceScope2.mo157773a(objInvoke, this) == objF) {
                    return objF;
                }
                obj2 = objInvoke;
                i3 = i4;
            }
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        sequenceScope = (SequenceScope) this.f180358p;
        Object obj4 = this.f180359q;
        this.f180358p = sequenceScope;
        this.f180357o = 1;
        if (sequenceScope.mo157773a(obj4, this) == objF) {
            return objF;
        }
        obj2 = this.f180359q;
        f180295a = this.f180360r.getF180295a();
        i3 = 0;
        sequenceScope2 = sequenceScope;
        while (f180295a.hasNext()) {
            Object next2 = f180295a.next();
            Function3 function4 = this.f180361s;
            i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.m151052x();
            }
            objInvoke = function4.invoke(Boxing.m151437e(i3), obj2, next2);
            this.f180358p = sequenceScope2;
            this.f180354l = objInvoke;
            this.f180355m = f180295a;
            this.f180356n = i4;
            this.f180357o = 2;
            if (sequenceScope2.mo157773a(objInvoke, this) == objF) {
                return objF;
            }
            obj2 = objInvoke;
            i3 = i4;
        }
        return Unit.f175455a;
    }
}
