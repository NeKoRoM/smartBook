package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.gestures.ScrollScope;
import androidx.compose.p005ui.unit.Density;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/ScrollScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt$animateScrollToItem$2", m151441f = "LazyAnimateScroll.kt", m151442l = {174, 272}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class LazyAnimateScrollKt$animateScrollToItem$2 extends SuspendLambda implements Function2<ScrollScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f8545l;

    /* JADX INFO: renamed from: m */
    Object f8546m;

    /* JADX INFO: renamed from: n */
    Object f8547n;

    /* JADX INFO: renamed from: o */
    float f8548o;

    /* JADX INFO: renamed from: p */
    float f8549p;

    /* JADX INFO: renamed from: q */
    float f8550q;

    /* JADX INFO: renamed from: r */
    int f8551r;

    /* JADX INFO: renamed from: s */
    int f8552s;

    /* JADX INFO: renamed from: t */
    private /* synthetic */ Object f8553t;

    /* JADX INFO: renamed from: u */
    final /* synthetic */ int f8554u;

    /* JADX INFO: renamed from: v */
    final /* synthetic */ Density f8555v;

    /* JADX INFO: renamed from: w */
    final /* synthetic */ LazyLayoutAnimateScrollScope f8556w;

    /* JADX INFO: renamed from: x */
    final /* synthetic */ int f8557x;

    /* JADX INFO: renamed from: y */
    final /* synthetic */ int f8558y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LazyAnimateScrollKt$animateScrollToItem$2(int i3, Density density, LazyLayoutAnimateScrollScope lazyLayoutAnimateScrollScope, int i4, int i5, Continuation continuation) {
        super(2, continuation);
        this.f8554u = i3;
        this.f8555v = density;
        this.f8556w = lazyLayoutAnimateScrollScope;
        this.f8557x = i4;
        this.f8558y = i5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final boolean m6131k(boolean z2, LazyLayoutAnimateScrollScope lazyLayoutAnimateScrollScope, int i3, int i4) {
        if (z2) {
            if (lazyLayoutAnimateScrollScope.mo5736a() <= i3 && (lazyLayoutAnimateScrollScope.mo5736a() != i3 || lazyLayoutAnimateScrollScope.mo5741f() <= i4)) {
                return false;
            }
        } else if (lazyLayoutAnimateScrollScope.mo5736a() >= i3 && (lazyLayoutAnimateScrollScope.mo5736a() != i3 || lazyLayoutAnimateScrollScope.mo5741f() >= i4)) {
            return false;
        }
        return true;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        LazyAnimateScrollKt$animateScrollToItem$2 lazyAnimateScrollKt$animateScrollToItem$2 = new LazyAnimateScrollKt$animateScrollToItem$2(this.f8554u, this.f8555v, this.f8556w, this.f8557x, this.f8558y, continuation);
        lazyAnimateScrollKt$animateScrollToItem$2.f8553t = obj;
        return lazyAnimateScrollKt$animateScrollToItem$2;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public final Object invoke(ScrollScope scrollScope, Continuation continuation) {
        return ((LazyAnimateScrollKt$animateScrollToItem$2) create(scrollScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00ce A[Catch: ItemFoundInScroll -> 0x01bb, TryCatch #4 {ItemFoundInScroll -> 0x01bb, blocks: (B:28:0x00ca, B:30:0x00ce, B:32:0x00d6, B:44:0x0105, B:48:0x0141, B:52:0x014e), top: B:100:0x00ca }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00fe A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0100  */
    /* JADX WARN: Code duplicated, block: B:43:0x0103  */
    /* JADX WARN: Code duplicated, block: B:46:0x013e  */
    /* JADX WARN: Code duplicated, block: B:47:0x0140  */
    /* JADX WARN: Code duplicated, block: B:50:0x0149  */
    /* JADX WARN: Code duplicated, block: B:51:0x014c  */
    /* JADX WARN: Code duplicated, block: B:59:0x0199 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:60:0x019a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x019a -> B:98:0x01a2). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r35) {
        /*
            Method dump skipped, instruction units count: 615
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt$animateScrollToItem$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
