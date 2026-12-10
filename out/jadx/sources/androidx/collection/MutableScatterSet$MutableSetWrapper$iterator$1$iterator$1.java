package androidx.collection;

import com.json.mediationsdk.logger.IronSourceError;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequenceScope;

/* JADX INFO: Add missing generic type declarations: [E] */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", "E", "Lkotlin/sequences/SequenceScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.collection.MutableScatterSet$MutableSetWrapper$iterator$1$iterator$1", m151441f = "ScatterSet.kt", m151442l = {IronSourceError.ERROR_RV_EXPIRED_ADS}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class MutableScatterSet$MutableSetWrapper$iterator$1$iterator$1<E> extends RestrictedSuspendLambda implements Function2<SequenceScope<? super E>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f4106l;

    /* JADX INFO: renamed from: m */
    Object f4107m;

    /* JADX INFO: renamed from: n */
    Object f4108n;

    /* JADX INFO: renamed from: o */
    int f4109o;

    /* JADX INFO: renamed from: p */
    int f4110p;

    /* JADX INFO: renamed from: q */
    int f4111q;

    /* JADX INFO: renamed from: r */
    int f4112r;

    /* JADX INFO: renamed from: s */
    long f4113s;

    /* JADX INFO: renamed from: t */
    int f4114t;

    /* JADX INFO: renamed from: u */
    private /* synthetic */ Object f4115u;

    /* JADX INFO: renamed from: v */
    final /* synthetic */ MutableScatterSet f4116v;

    /* JADX INFO: renamed from: w */
    final /* synthetic */ MutableScatterSet$MutableSetWrapper$iterator$1 f4117w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MutableScatterSet$MutableSetWrapper$iterator$1$iterator$1(MutableScatterSet mutableScatterSet, MutableScatterSet$MutableSetWrapper$iterator$1 mutableScatterSet$MutableSetWrapper$iterator$1, Continuation continuation) {
        super(2, continuation);
        this.f4116v = mutableScatterSet;
        this.f4117w = mutableScatterSet$MutableSetWrapper$iterator$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        MutableScatterSet$MutableSetWrapper$iterator$1$iterator$1 mutableScatterSet$MutableSetWrapper$iterator$1$iterator$1 = new MutableScatterSet$MutableSetWrapper$iterator$1$iterator$1(this.f4116v, this.f4117w, continuation);
        mutableScatterSet$MutableSetWrapper$iterator$1$iterator$1.f4115u = obj;
        return mutableScatterSet$MutableSetWrapper$iterator$1$iterator$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(SequenceScope sequenceScope, Continuation continuation) {
        return ((MutableScatterSet$MutableSetWrapper$iterator$1$iterator$1) create(sequenceScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0059  */
    /* JADX WARN: Code duplicated, block: B:21:0x00a2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:24:0x00af  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0057 -> B:23:0x00ad). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0059 -> B:14:0x006f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0078 -> B:20:0x009f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x009c -> B:20:0x009f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r24) {
        /*
            r23 = this;
            r0 = r23
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.m151432f()
            int r2 = r0.f4114t
            r4 = 8
            r5 = 1
            if (r2 == 0) goto L36
            if (r2 != r5) goto L2e
            int r2 = r0.f4112r
            int r6 = r0.f4111q
            long r7 = r0.f4113s
            int r9 = r0.f4110p
            int r10 = r0.f4109o
            java.lang.Object r11 = r0.f4108n
            long[] r11 = (long[]) r11
            java.lang.Object r12 = r0.f4107m
            androidx.collection.MutableScatterSet r12 = (androidx.collection.MutableScatterSet) r12
            java.lang.Object r13 = r0.f4106l
            androidx.collection.MutableScatterSet$MutableSetWrapper$iterator$1 r13 = (androidx.collection.MutableScatterSet$MutableSetWrapper$iterator$1) r13
            java.lang.Object r14 = r0.f4115u
            kotlin.sequences.SequenceScope r14 = (kotlin.sequences.SequenceScope) r14
            kotlin.ResultKt.m150695b(r24)
            goto L9f
        L2e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L36:
            kotlin.ResultKt.m150695b(r24)
            java.lang.Object r2 = r0.f4115u
            kotlin.sequences.SequenceScope r2 = (kotlin.sequences.SequenceScope) r2
            androidx.collection.MutableScatterSet r6 = r0.f4116v
            androidx.collection.MutableScatterSet$MutableSetWrapper$iterator$1 r7 = r0.f4117w
            long[] r8 = r6.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String
            int r9 = r8.length
            int r9 = r9 + (-2)
            if (r9 < 0) goto Lb2
            r10 = 0
        L49:
            r11 = r8[r10]
            long r13 = ~r11
            r15 = 7
            long r13 = r13 << r15
            long r13 = r13 & r11
            r15 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r13 = r13 & r15
            int r17 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r17 == 0) goto Lad
            int r13 = r10 - r9
            int r13 = ~r13
            int r13 = r13 >>> 31
            int r13 = 8 - r13
            r14 = r2
            r2 = 0
            r20 = r11
            r12 = r6
            r11 = r8
            r6 = r13
            r13 = r7
            r7 = r20
            r22 = r10
            r10 = r9
            r9 = r22
        L6f:
            if (r2 >= r6) goto La2
            r15 = 255(0xff, double:1.26E-321)
            long r15 = r15 & r7
            r17 = 128(0x80, double:6.3E-322)
            int r19 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
            if (r19 >= 0) goto L9f
            int r15 = r9 << 3
            int r15 = r15 + r2
            r13.m2548a(r15)
            java.lang.Object[] r3 = r12.elements
            r3 = r3[r15]
            r0.f4115u = r14
            r0.f4106l = r13
            r0.f4107m = r12
            r0.f4108n = r11
            r0.f4109o = r10
            r0.f4110p = r9
            r0.f4113s = r7
            r0.f4111q = r6
            r0.f4112r = r2
            r0.f4114t = r5
            java.lang.Object r3 = r14.mo157773a(r3, r0)
            if (r3 != r1) goto L9f
            return r1
        L9f:
            long r7 = r7 >> r4
            int r2 = r2 + r5
            goto L6f
        La2:
            if (r6 != r4) goto Lb2
            r8 = r11
            r6 = r12
            r7 = r13
            r2 = r14
            r20 = r10
            r10 = r9
            r9 = r20
        Lad:
            if (r10 == r9) goto Lb2
            int r10 = r10 + 1
            goto L49
        Lb2:
            kotlin.Unit r1 = kotlin.Unit.f175455a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.MutableScatterSet$MutableSetWrapper$iterator$1$iterator$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
