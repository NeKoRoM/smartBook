package androidx.compose.foundation.text.input.internal.selection;

import androidx.compose.p005ui.input.pointer.AwaitPointerEventScope;
import com.google.protobuf.DescriptorProtos;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.text.input.internal.selection.PressDownGestureKt$detectPressDownGesture$2", m151441f = "PressDownGesture.kt", m151442l = {33, DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class PressDownGestureKt$detectPressDownGesture$2 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f11076l;

    /* JADX INFO: renamed from: m */
    int f11077m;

    /* JADX INFO: renamed from: n */
    private /* synthetic */ Object f11078n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ TapOnPosition f11079o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ Function0 f11080p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PressDownGestureKt$detectPressDownGesture$2(TapOnPosition tapOnPosition, Function0 function0, Continuation continuation) {
        super(2, continuation);
        this.f11079o = tapOnPosition;
        this.f11080p = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        PressDownGestureKt$detectPressDownGesture$2 pressDownGestureKt$detectPressDownGesture$2 = new PressDownGestureKt$detectPressDownGesture$2(this.f11079o, this.f11080p, continuation);
        pressDownGestureKt$detectPressDownGesture$2.f11078n = obj;
        return pressDownGestureKt$detectPressDownGesture$2;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation continuation) {
        return ((PressDownGestureKt$detectPressDownGesture$2) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0061 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x006f  */
    /* JADX WARN: Code duplicated, block: B:23:0x0083  */
    /* JADX WARN: Code duplicated, block: B:30:0x008d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x008a A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x005f -> B:19:0x0062). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:21:0x006f
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.m151432f()
            int r1 = r12.f11077m
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L2a
            if (r1 == r3) goto L22
            if (r1 != r2) goto L1a
            java.lang.Object r1 = r12.f11076l
            androidx.compose.ui.input.pointer.PointerInputChange r1 = (androidx.compose.p005ui.input.pointer.PointerInputChange) r1
            java.lang.Object r4 = r12.f11078n
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r4 = (androidx.compose.p005ui.input.pointer.AwaitPointerEventScope) r4
            kotlin.ResultKt.m150695b(r13)
            goto L62
        L1a:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L22:
            java.lang.Object r1 = r12.f11078n
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r1 = (androidx.compose.p005ui.input.pointer.AwaitPointerEventScope) r1
            kotlin.ResultKt.m150695b(r13)
            goto L43
        L2a:
            kotlin.ResultKt.m150695b(r13)
            java.lang.Object r13 = r12.f11078n
            r1 = r13
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r1 = (androidx.compose.p005ui.input.pointer.AwaitPointerEventScope) r1
            r12.f11078n = r1
            r12.f11077m = r3
            r5 = 0
            r6 = 0
            r8 = 2
            r9 = 0
            r4 = r1
            r7 = r12
            java.lang.Object r13 = androidx.compose.foundation.gestures.TapGestureDetectorKt.m4801e(r4, r5, r6, r7, r8, r9)
            if (r13 != r0) goto L43
            return r0
        L43:
            androidx.compose.ui.input.pointer.PointerInputChange r13 = (androidx.compose.p005ui.input.pointer.PointerInputChange) r13
            androidx.compose.foundation.text.input.internal.selection.TapOnPosition r4 = r12.f11079o
            long r5 = r13.getPosition()
            r4.mo8132a(r5)
            kotlin.jvm.functions.Function0 r4 = r12.f11080p
            if (r4 == 0) goto L92
            r4 = r1
            r1 = r13
        L54:
            r12.f11078n = r4
            r12.f11076l = r1
            r12.f11077m = r2
            r13 = 0
            java.lang.Object r13 = androidx.compose.p005ui.input.pointer.AbstractC1615b.m19519a(r4, r13, r12, r3, r13)
            if (r13 != r0) goto L62
            return r0
        L62:
            androidx.compose.ui.input.pointer.PointerEvent r13 = (androidx.compose.p005ui.input.pointer.PointerEvent) r13
            java.util.List r13 = r13.getChanges()
            int r5 = r13.size()
            r6 = 0
        L6d:
            if (r6 >= r5) goto L8d
            java.lang.Object r7 = r13.get(r6)
            androidx.compose.ui.input.pointer.PointerInputChange r7 = (androidx.compose.p005ui.input.pointer.PointerInputChange) r7
            long r8 = r7.getId()
            long r10 = r1.getId()
            boolean r8 = androidx.compose.p005ui.input.pointer.PointerId.m19391d(r8, r10)
            if (r8 == 0) goto L8a
            boolean r7 = r7.getPressed()
            if (r7 == 0) goto L8a
            goto L54
        L8a:
            int r6 = r6 + 1
            goto L6d
        L8d:
            kotlin.jvm.functions.Function0 r13 = r12.f11080p
            r13.invoke()
        L92:
            kotlin.Unit r13 = kotlin.Unit.f175455a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.input.internal.selection.PressDownGestureKt$detectPressDownGesture$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
