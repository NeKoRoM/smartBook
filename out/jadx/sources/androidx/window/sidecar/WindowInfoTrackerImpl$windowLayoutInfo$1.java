package androidx.window.sidecar;

import android.app.Activity;
import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Landroidx/window/layout/WindowLayoutInfo;"}, m150672k = 3, m150673mv = {1, 6, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.window.layout.WindowInfoTrackerImpl$windowLayoutInfo$1", m151441f = "WindowInfoTrackerImpl.kt", m151442l = {IronSourceConstants.REGISTER_TRIGGER, IronSourceConstants.REGISTER_TRIGGER_SUCCESS}, m151443m = "invokeSuspend")
final class WindowInfoTrackerImpl$windowLayoutInfo$1 extends SuspendLambda implements Function2<FlowCollector<? super WindowLayoutInfo>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f48617l;

    /* JADX INFO: renamed from: m */
    Object f48618m;

    /* JADX INFO: renamed from: n */
    int f48619n;

    /* JADX INFO: renamed from: o */
    private /* synthetic */ Object f48620o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ WindowInfoTrackerImpl f48621p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ Activity f48622q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WindowInfoTrackerImpl$windowLayoutInfo$1(WindowInfoTrackerImpl windowInfoTrackerImpl, Activity activity, Continuation continuation) {
        super(2, continuation);
        this.f48621p = windowInfoTrackerImpl;
        this.f48622q = activity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final void m41785i(Channel channel, WindowLayoutInfo info) {
        Intrinsics.m151743i(info, "info");
        channel.mo147629A(info);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        WindowInfoTrackerImpl$windowLayoutInfo$1 windowInfoTrackerImpl$windowLayoutInfo$1 = new WindowInfoTrackerImpl$windowLayoutInfo$1(this.f48621p, this.f48622q, continuation);
        windowInfoTrackerImpl$windowLayoutInfo$1.f48620o = obj;
        return windowInfoTrackerImpl$windowLayoutInfo$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector flowCollector, Continuation continuation) {
        return ((WindowInfoTrackerImpl$windowLayoutInfo$1) create(flowCollector, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0072 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x0073  */
    /* JADX WARN: Code duplicated, block: B:24:0x007e A[Catch: all -> 0x001f, TRY_LEAVE, TryCatch #0 {all -> 0x001f, blocks: (B:7:0x001a, B:18:0x0064, B:22:0x0076, B:24:0x007e, B:14:0x0036, B:17:0x0060), top: B:31:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x0092 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x0093  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0090 -> B:8:0x001d). Please report as a decompilation issue!!! */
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
            int r1 = r9.f48619n
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L3a
            if (r1 == r3) goto L2a
            if (r1 != r2) goto L22
            java.lang.Object r1 = r9.f48618m
            kotlinx.coroutines.channels.ChannelIterator r1 = (kotlinx.coroutines.channels.ChannelIterator) r1
            java.lang.Object r4 = r9.f48617l
            androidx.core.util.Consumer r4 = (androidx.core.util.Consumer) r4
            java.lang.Object r5 = r9.f48620o
            kotlinx.coroutines.flow.FlowCollector r5 = (kotlinx.coroutines.flow.FlowCollector) r5
            kotlin.ResultKt.m150695b(r10)     // Catch: java.lang.Throwable -> L1f
        L1d:
            r10 = r5
            goto L64
        L1f:
            r10 = move-exception
            goto L9f
        L22:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L2a:
            java.lang.Object r1 = r9.f48618m
            kotlinx.coroutines.channels.ChannelIterator r1 = (kotlinx.coroutines.channels.ChannelIterator) r1
            java.lang.Object r4 = r9.f48617l
            androidx.core.util.Consumer r4 = (androidx.core.util.Consumer) r4
            java.lang.Object r5 = r9.f48620o
            kotlinx.coroutines.flow.FlowCollector r5 = (kotlinx.coroutines.flow.FlowCollector) r5
            kotlin.ResultKt.m150695b(r10)     // Catch: java.lang.Throwable -> L1f
            goto L76
        L3a:
            kotlin.ResultKt.m150695b(r10)
            java.lang.Object r10 = r9.f48620o
            kotlinx.coroutines.flow.FlowCollector r10 = (kotlinx.coroutines.flow.FlowCollector) r10
            kotlinx.coroutines.channels.BufferOverflow r1 = kotlinx.coroutines.channels.BufferOverflow.DROP_OLDEST
            r4 = 4
            r5 = 10
            r6 = 0
            kotlinx.coroutines.channels.Channel r1 = kotlinx.coroutines.channels.ChannelKt.m158891b(r5, r1, r6, r4, r6)
            androidx.window.layout.l r4 = new androidx.window.layout.l
            r4.<init>()
            androidx.window.layout.WindowInfoTrackerImpl r5 = r9.f48621p
            androidx.window.layout.WindowBackend r5 = androidx.window.sidecar.WindowInfoTrackerImpl.m41783b(r5)
            android.app.Activity r6 = r9.f48622q
            androidx.privacysandbox.ads.adservices.adid.e r7 = new androidx.privacysandbox.ads.adservices.adid.e
            r7.<init>()
            r5.mo41698a(r6, r7, r4)
            kotlinx.coroutines.channels.ChannelIterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L1f
        L64:
            r9.f48620o = r10     // Catch: java.lang.Throwable -> L1f
            r9.f48617l = r4     // Catch: java.lang.Throwable -> L1f
            r9.f48618m = r1     // Catch: java.lang.Throwable -> L1f
            r9.f48619n = r3     // Catch: java.lang.Throwable -> L1f
            java.lang.Object r5 = r1.mo158840a(r9)     // Catch: java.lang.Throwable -> L1f
            if (r5 != r0) goto L73
            return r0
        L73:
            r8 = r5
            r5 = r10
            r10 = r8
        L76:
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: java.lang.Throwable -> L1f
            boolean r10 = r10.booleanValue()     // Catch: java.lang.Throwable -> L1f
            if (r10 == 0) goto L93
            java.lang.Object r10 = r1.next()     // Catch: java.lang.Throwable -> L1f
            androidx.window.layout.WindowLayoutInfo r10 = (androidx.window.sidecar.WindowLayoutInfo) r10     // Catch: java.lang.Throwable -> L1f
            r9.f48620o = r5     // Catch: java.lang.Throwable -> L1f
            r9.f48617l = r4     // Catch: java.lang.Throwable -> L1f
            r9.f48618m = r1     // Catch: java.lang.Throwable -> L1f
            r9.f48619n = r2     // Catch: java.lang.Throwable -> L1f
            java.lang.Object r10 = r5.emit(r10, r9)     // Catch: java.lang.Throwable -> L1f
            if (r10 != r0) goto L1d
            return r0
        L93:
            androidx.window.layout.WindowInfoTrackerImpl r10 = r9.f48621p
            androidx.window.layout.WindowBackend r10 = androidx.window.sidecar.WindowInfoTrackerImpl.m41783b(r10)
            r10.mo41699b(r4)
            kotlin.Unit r10 = kotlin.Unit.f175455a
            return r10
        L9f:
            androidx.window.layout.WindowInfoTrackerImpl r0 = r9.f48621p
            androidx.window.layout.WindowBackend r0 = androidx.window.sidecar.WindowInfoTrackerImpl.m41783b(r0)
            r0.mo41699b(r4)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.window.sidecar.WindowInfoTrackerImpl$windowLayoutInfo$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
