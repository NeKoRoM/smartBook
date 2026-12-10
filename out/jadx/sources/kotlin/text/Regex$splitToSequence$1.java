package kotlin.text;

import java.util.regex.Matcher;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.SequenceScope;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlin/sequences/SequenceScope;", ""}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlin.text.Regex$splitToSequence$1", m151441f = "Regex.kt", m151442l = {275, 283, 287}, m151443m = "invokeSuspend")
final class Regex$splitToSequence$1 extends RestrictedSuspendLambda implements Function2<SequenceScope<? super String>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f180543l;

    /* JADX INFO: renamed from: m */
    int f180544m;

    /* JADX INFO: renamed from: n */
    int f180545n;

    /* JADX INFO: renamed from: o */
    private /* synthetic */ Object f180546o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ Regex f180547p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ CharSequence f180548q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ int f180549r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    Regex$splitToSequence$1(Regex regex, CharSequence charSequence, int i3, Continuation continuation) {
        super(2, continuation);
        this.f180547p = regex;
        this.f180548q = charSequence;
        this.f180549r = i3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        Regex$splitToSequence$1 regex$splitToSequence$1 = new Regex$splitToSequence$1(this.f180547p, this.f180548q, this.f180549r, continuation);
        regex$splitToSequence$1.f180546o = obj;
        return regex$splitToSequence$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(SequenceScope sequenceScope, Continuation continuation) {
        return ((Regex$splitToSequence$1) create(sequenceScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0070 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x007b  */
    /* JADX WARN: Code duplicated, block: B:27:0x009c A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x006e -> B:21:0x0071). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SequenceScope sequenceScope;
        Matcher matcher;
        int i3;
        String string;
        String string2;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = this.f180545n;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            SequenceScope sequenceScope2 = (SequenceScope) this.f180546o;
            Matcher matcher2 = this.f180547p.nativePattern.matcher(this.f180548q);
            if (this.f180549r != 1 && matcher2.find()) {
                int iEnd = 0;
                sequenceScope = sequenceScope2;
                matcher = matcher2;
                i3 = 0;
                string = this.f180548q.subSequence(iEnd, matcher.start()).toString();
                this.f180546o = sequenceScope;
                this.f180543l = matcher;
                this.f180544m = i3;
                this.f180545n = 2;
                if (sequenceScope.mo157773a(string, this) == objF) {
                    return objF;
                }
                iEnd = matcher.end();
                i3++;
                if (i3 != this.f180549r - 1) {
                }
                CharSequence charSequence = this.f180548q;
                string2 = charSequence.subSequence(iEnd, charSequence.length()).toString();
                this.f180546o = null;
                this.f180543l = null;
                this.f180545n = 3;
                if (sequenceScope.mo157773a(string2, this) == objF) {
                    return objF;
                }
                return Unit.f175455a;
            }
            String string3 = this.f180548q.toString();
            this.f180545n = 1;
            if (sequenceScope2.mo157773a(string3, this) == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                if (i4 == 2) {
                    i3 = this.f180544m;
                    Matcher matcher3 = (Matcher) this.f180543l;
                    sequenceScope = (SequenceScope) this.f180546o;
                    ResultKt.m150695b(obj);
                    matcher = matcher3;
                    iEnd = matcher.end();
                    i3++;
                    if (i3 != this.f180549r - 1 || !matcher.find()) {
                        CharSequence charSequence2 = this.f180548q;
                        string2 = charSequence2.subSequence(iEnd, charSequence2.length()).toString();
                        this.f180546o = null;
                        this.f180543l = null;
                        this.f180545n = 3;
                        if (sequenceScope.mo157773a(string2, this) == objF) {
                            return objF;
                        }
                    }
                    string = this.f180548q.subSequence(iEnd, matcher.start()).toString();
                    this.f180546o = sequenceScope;
                    this.f180543l = matcher;
                    this.f180544m = i3;
                    this.f180545n = 2;
                    if (sequenceScope.mo157773a(string, this) == objF) {
                        return objF;
                    }
                    iEnd = matcher.end();
                    i3++;
                    if (i3 != this.f180549r - 1) {
                    }
                    CharSequence charSequence3 = this.f180548q;
                    string2 = charSequence3.subSequence(iEnd, charSequence3.length()).toString();
                    this.f180546o = null;
                    this.f180543l = null;
                    this.f180545n = 3;
                    if (sequenceScope.mo157773a(string2, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i4 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m150695b(obj);
                }
                return Unit.f175455a;
            }
            ResultKt.m150695b(obj);
        }
        return Unit.f175455a;
    }
}
