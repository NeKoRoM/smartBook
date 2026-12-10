package com.arkivanov.decompose.extensions.compose.stack.animation;

import androidx.compose.p005ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.p005ui.input.pointer.PointerInputScope;
import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003\"\b\b\u0001\u0010\u0004*\u00020\u0003*\u00020\u0005H\u008a@"}, m150671d2 = {"<anonymous>", "", "C", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.arkivanov.decompose.extensions.compose.stack.animation.AbstractStackAnimation$Overlay$1", m151441f = "AbstractStackAnimation.kt", m151442l = {66}, m151443m = "invokeSuspend")
final class AbstractStackAnimation$Overlay$1 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f61242l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f61243m;

    /* JADX INFO: renamed from: com.arkivanov.decompose.extensions.compose.stack.animation.AbstractStackAnimation$Overlay$1$1 */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003\"\b\b\u0001\u0010\u0004*\u00020\u0003*\u00020\u0005H\u008a@"}, m150671d2 = {"<anonymous>", "", "C", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.arkivanov.decompose.extensions.compose.stack.animation.AbstractStackAnimation$Overlay$1$1", m151441f = "AbstractStackAnimation.kt", m151442l = {68}, m151443m = "invokeSuspend")
    @SourceDebugExtension
    static final class C53941 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f61244l;

        /* JADX INFO: renamed from: m */
        private /* synthetic */ Object f61245m;

        C53941(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C53941 c53941 = new C53941(continuation);
            c53941.f61245m = obj;
            return c53941;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation continuation) {
            return ((C53941) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x002e A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:15:0x0041 A[LOOP:0: B:13:0x003b->B:15:0x0041, LOOP_END] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002c -> B:12:0x002f). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:0:?
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.m151432f()
                int r1 = r4.f61244l
                r2 = 1
                if (r1 == 0) goto L1b
                if (r1 != r2) goto L13
                java.lang.Object r1 = r4.f61245m
                androidx.compose.ui.input.pointer.AwaitPointerEventScope r1 = (androidx.compose.p005ui.input.pointer.AwaitPointerEventScope) r1
                kotlin.ResultKt.m150695b(r5)
                goto L2f
            L13:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L1b:
                kotlin.ResultKt.m150695b(r5)
                java.lang.Object r5 = r4.f61245m
                androidx.compose.ui.input.pointer.AwaitPointerEventScope r5 = (androidx.compose.p005ui.input.pointer.AwaitPointerEventScope) r5
                r1 = r5
            L23:
                r4.f61245m = r1
                r4.f61244l = r2
                r5 = 0
                java.lang.Object r5 = androidx.compose.p005ui.input.pointer.AbstractC1615b.m19519a(r1, r5, r4, r2, r5)
                if (r5 != r0) goto L2f
                return r0
            L2f:
                androidx.compose.ui.input.pointer.PointerEvent r5 = (androidx.compose.p005ui.input.pointer.PointerEvent) r5
                java.util.List r5 = r5.getChanges()
                java.lang.Iterable r5 = (java.lang.Iterable) r5
                java.util.Iterator r5 = r5.iterator()
            L3b:
                boolean r3 = r5.hasNext()
                if (r3 == 0) goto L23
                java.lang.Object r3 = r5.next()
                androidx.compose.ui.input.pointer.PointerInputChange r3 = (androidx.compose.p005ui.input.pointer.PointerInputChange) r3
                r3.m19396a()
                goto L3b
            */
            throw new UnsupportedOperationException("Method not decompiled: com.arkivanov.decompose.extensions.compose.stack.animation.AbstractStackAnimation$Overlay$1.C53941.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    AbstractStackAnimation$Overlay$1(Continuation continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        AbstractStackAnimation$Overlay$1 abstractStackAnimation$Overlay$1 = new AbstractStackAnimation$Overlay$1(continuation);
        abstractStackAnimation$Overlay$1.f61243m = obj;
        return abstractStackAnimation$Overlay$1;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
        return ((AbstractStackAnimation$Overlay$1) create(pointerInputScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f61242l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            PointerInputScope pointerInputScope = (PointerInputScope) this.f61243m;
            C53941 c53941 = new C53941(null);
            this.f61242l = 1;
            if (pointerInputScope.mo4387P0(c53941, this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return Unit.f175455a;
    }
}
