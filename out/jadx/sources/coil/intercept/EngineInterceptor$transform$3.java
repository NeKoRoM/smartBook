package coil.intercept;

import coil.EventListener;
import coil.request.ImageRequest;
import coil.request.Options;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "Lcoil/intercept/EngineInterceptor$ExecuteResult;", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "coil.intercept.EngineInterceptor$transform$3", m151441f = "EngineInterceptor.kt", m151442l = {246}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class EngineInterceptor$transform$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super EngineInterceptor.ExecuteResult>, Object> {

    /* JADX INFO: renamed from: l */
    Object f50154l;

    /* JADX INFO: renamed from: m */
    Object f50155m;

    /* JADX INFO: renamed from: n */
    int f50156n;

    /* JADX INFO: renamed from: o */
    int f50157o;

    /* JADX INFO: renamed from: p */
    int f50158p;

    /* JADX INFO: renamed from: q */
    private /* synthetic */ Object f50159q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ EngineInterceptor f50160r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ EngineInterceptor.ExecuteResult f50161s;

    /* JADX INFO: renamed from: t */
    final /* synthetic */ Options f50162t;

    /* JADX INFO: renamed from: u */
    final /* synthetic */ List f50163u;

    /* JADX INFO: renamed from: v */
    final /* synthetic */ EventListener f50164v;

    /* JADX INFO: renamed from: w */
    final /* synthetic */ ImageRequest f50165w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    EngineInterceptor$transform$3(EngineInterceptor engineInterceptor, EngineInterceptor.ExecuteResult executeResult, Options options, List list, EventListener eventListener, ImageRequest imageRequest, Continuation continuation) {
        super(2, continuation);
        this.f50160r = engineInterceptor;
        this.f50161s = executeResult;
        this.f50162t = options;
        this.f50163u = list;
        this.f50164v = eventListener;
        this.f50165w = imageRequest;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        EngineInterceptor$transform$3 engineInterceptor$transform$3 = new EngineInterceptor$transform$3(this.f50160r, this.f50161s, this.f50162t, this.f50163u, this.f50164v, this.f50165w, continuation);
        engineInterceptor$transform$3.f50159q = obj;
        return engineInterceptor$transform$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((EngineInterceptor$transform$3) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0055  */
    /* JADX WARN: Code duplicated, block: B:12:0x0071 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x006f -> B:13:0x0072). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.m151432f()
            int r1 = r9.f50158p
            r2 = 1
            if (r1 == 0) goto L27
            if (r1 != r2) goto L1f
            int r1 = r9.f50157o
            int r3 = r9.f50156n
            java.lang.Object r4 = r9.f50155m
            coil.request.Options r4 = (coil.request.Options) r4
            java.lang.Object r5 = r9.f50154l
            java.util.List r5 = (java.util.List) r5
            java.lang.Object r6 = r9.f50159q
            kotlinx.coroutines.CoroutineScope r6 = (kotlinx.coroutines.CoroutineScope) r6
            kotlin.ResultKt.m150695b(r10)
            goto L72
        L1f:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L27:
            kotlin.ResultKt.m150695b(r10)
            java.lang.Object r10 = r9.f50159q
            kotlinx.coroutines.CoroutineScope r10 = (kotlinx.coroutines.CoroutineScope) r10
            coil.intercept.EngineInterceptor r1 = r9.f50160r
            coil.intercept.EngineInterceptor$ExecuteResult r3 = r9.f50161s
            android.graphics.drawable.Drawable r3 = r3.getDrawable()
            coil.request.Options r4 = r9.f50162t
            java.util.List r5 = r9.f50163u
            android.graphics.Bitmap r1 = coil.intercept.EngineInterceptor.m43021b(r1, r3, r4, r5)
            coil.EventListener r3 = r9.f50164v
            coil.request.ImageRequest r4 = r9.f50165w
            r3.mo42817j(r4, r1)
            java.util.List r3 = r9.f50163u
            coil.request.Options r4 = r9.f50162t
            int r5 = r3.size()
            r6 = 0
            r6 = r10
            r10 = r1
            r1 = r5
            r5 = r3
            r3 = 0
        L53:
            if (r3 >= r1) goto L79
            java.lang.Object r7 = r5.get(r3)
            coil.transform.Transformation r7 = (coil.transform.Transformation) r7
            coil.size.Size r8 = r4.getSize()
            r9.f50159q = r6
            r9.f50154l = r5
            r9.f50155m = r4
            r9.f50156n = r3
            r9.f50157o = r1
            r9.f50158p = r2
            java.lang.Object r10 = r7.mo43309b(r10, r8, r9)
            if (r10 != r0) goto L72
            return r0
        L72:
            android.graphics.Bitmap r10 = (android.graphics.Bitmap) r10
            kotlinx.coroutines.CoroutineScopeKt.m158414h(r6)
            int r3 = r3 + r2
            goto L53
        L79:
            coil.EventListener r0 = r9.f50164v
            coil.request.ImageRequest r1 = r9.f50165w
            r0.mo42819l(r1, r10)
            coil.intercept.EngineInterceptor$ExecuteResult r2 = r9.f50161s
            coil.request.ImageRequest r0 = r9.f50165w
            android.content.Context r0 = r0.getContext()
            android.content.res.Resources r0 = r0.getResources()
            android.graphics.drawable.BitmapDrawable r3 = new android.graphics.drawable.BitmapDrawable
            r3.<init>(r0, r10)
            r7 = 14
            r8 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            coil.intercept.EngineInterceptor$ExecuteResult r10 = coil.intercept.EngineInterceptor.ExecuteResult.m43033b(r2, r3, r4, r5, r6, r7, r8)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: coil.intercept.EngineInterceptor$transform$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
