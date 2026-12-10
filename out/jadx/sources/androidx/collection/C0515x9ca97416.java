package androidx.collection;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequenceScope;

/* JADX INFO: renamed from: androidx.collection.MutableScatterMap$MutableMapWrapper$values$1$iterator$1$iterator$1 */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u00020\u00050\u0004H\u008a@"}, m150671d2 = {"<anonymous>", "", "K", "V", "Lkotlin/sequences/SequenceScope;", ""}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.collection.MutableScatterMap$MutableMapWrapper$values$1$iterator$1$iterator$1", m151441f = "ScatterMap.kt", m151442l = {1595}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class C0515x9ca97416 extends RestrictedSuspendLambda implements Function2<SequenceScope<? super Integer>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f4092l;

    /* JADX INFO: renamed from: m */
    int f4093m;

    /* JADX INFO: renamed from: n */
    int f4094n;

    /* JADX INFO: renamed from: o */
    int f4095o;

    /* JADX INFO: renamed from: p */
    int f4096p;

    /* JADX INFO: renamed from: q */
    long f4097q;

    /* JADX INFO: renamed from: r */
    int f4098r;

    /* JADX INFO: renamed from: s */
    private /* synthetic */ Object f4099s;

    /* JADX INFO: renamed from: t */
    final /* synthetic */ MutableScatterMap f4100t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C0515x9ca97416(MutableScatterMap mutableScatterMap, Continuation continuation) {
        super(2, continuation);
        this.f4100t = mutableScatterMap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        C0515x9ca97416 c0515x9ca97416 = new C0515x9ca97416(this.f4100t, continuation);
        c0515x9ca97416.f4099s = obj;
        return c0515x9ca97416;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(SequenceScope sequenceScope, Continuation continuation) {
        return ((C0515x9ca97416) create(sequenceScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x004f  */
    /* JADX WARN: Code duplicated, block: B:21:0x008f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0091  */
    /* JADX WARN: Code duplicated, block: B:24:0x0097  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x004d -> B:23:0x0095). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x004f -> B:14:0x0063). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x006c -> B:20:0x008c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0089 -> B:20:0x008c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            r21 = this;
            r0 = r21
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.m151432f()
            int r2 = r0.f4098r
            r3 = 0
            r4 = 8
            r5 = 1
            if (r2 == 0) goto L2e
            if (r2 != r5) goto L26
            int r2 = r0.f4096p
            int r6 = r0.f4095o
            long r7 = r0.f4097q
            int r9 = r0.f4094n
            int r10 = r0.f4093m
            java.lang.Object r11 = r0.f4092l
            long[] r11 = (long[]) r11
            java.lang.Object r12 = r0.f4099s
            kotlin.sequences.SequenceScope r12 = (kotlin.sequences.SequenceScope) r12
            kotlin.ResultKt.m150695b(r22)
            goto L8c
        L26:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L2e:
            kotlin.ResultKt.m150695b(r22)
            java.lang.Object r2 = r0.f4099s
            kotlin.sequences.SequenceScope r2 = (kotlin.sequences.SequenceScope) r2
            androidx.collection.MutableScatterMap r6 = r0.f4100t
            long[] r6 = r6.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String
            int r7 = r6.length
            int r7 = r7 + (-2)
            if (r7 < 0) goto L9a
            r8 = 0
        L3f:
            r9 = r6[r8]
            long r11 = ~r9
            r13 = 7
            long r11 = r11 << r13
            long r11 = r11 & r9
            r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r11 = r11 & r13
            int r15 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r15 == 0) goto L95
            int r11 = r8 - r7
            int r11 = ~r11
            int r11 = r11 >>> 31
            int r11 = 8 - r11
            r12 = r2
            r2 = 0
            r18 = r11
            r11 = r6
            r6 = r18
            r19 = r9
            r10 = r7
            r9 = r8
            r7 = r19
        L63:
            if (r2 >= r6) goto L8f
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r7
            r15 = 128(0x80, double:6.3E-322)
            int r17 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r17 >= 0) goto L8c
            int r13 = r9 << 3
            int r13 = r13 + r2
            java.lang.Integer r13 = kotlin.coroutines.jvm.internal.Boxing.m151437e(r13)
            r0.f4099s = r12
            r0.f4092l = r11
            r0.f4093m = r10
            r0.f4094n = r9
            r0.f4097q = r7
            r0.f4095o = r6
            r0.f4096p = r2
            r0.f4098r = r5
            java.lang.Object r13 = r12.mo157773a(r13, r0)
            if (r13 != r1) goto L8c
            return r1
        L8c:
            long r7 = r7 >> r4
            int r2 = r2 + r5
            goto L63
        L8f:
            if (r6 != r4) goto L9a
            r8 = r9
            r7 = r10
            r6 = r11
            r2 = r12
        L95:
            if (r8 == r7) goto L9a
            int r8 = r8 + 1
            goto L3f
        L9a:
            kotlin.Unit r1 = kotlin.Unit.f175455a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.C0515x9ca97416.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
