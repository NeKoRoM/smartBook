package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.foundation.text.TextDragObserver;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.p005ui.input.pointer.PointerEvent;
import androidx.compose.p005ui.input.pointer.PointerEventKt;
import androidx.compose.p005ui.input.pointer.PointerInputChange;
import androidx.compose.p005ui.input.pointer.PointerInputScope;
import androidx.compose.p005ui.input.pointer.PointerType;
import androidx.compose.p005ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.p005ui.platform.ViewConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u001a'\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a#\u0010\u000b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a$\u0010\u0011\u001a\u00020\u0003*\u00020\r2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000fH\u0082@¢\u0006\u0004\b\u0011\u0010\u0012\u001a,\u0010\u0015\u001a\u00020\u0003*\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000fH\u0082@¢\u0006\u0004\b\u0015\u0010\u0016\u001a$\u0010\u0018\u001a\u00020\u0003*\u00020\u00172\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0080@¢\u0006\u0004\b\u0018\u0010\u0019\u001a$\u0010\u001b\u001a\u00020\u0003*\u00020\r2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u000fH\u0082@¢\u0006\u0004\b\u001b\u0010\u0012\u001a$\u0010\u001c\u001a\u00020\u0003*\u00020\r2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u000fH\u0082@¢\u0006\u0004\b\u001c\u0010\u0012\u001a,\u0010\u001d\u001a\u00020\u0003*\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000fH\u0082@¢\u0006\u0004\b\u001d\u0010\u0016\u001a\u0014\u0010\u001e\u001a\u00020\u000f*\u00020\rH\u0082@¢\u0006\u0004\b\u001e\u0010\u001f\u001a'\u0010%\u001a\u00020\u00022\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"H\u0002¢\u0006\u0004\b%\u0010&\"\u0018\u0010)\u001a\u00020\u0002*\u00020\u000f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(¨\u0006*"}, m150671d2 = {"Landroidx/compose/ui/Modifier;", "Lkotlin/Function1;", "", "", "updateTouchMode", "r", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/Modifier;", "Landroidx/compose/foundation/text/selection/MouseSelectionObserver;", "mouseSelectionObserver", "Landroidx/compose/foundation/text/TextDragObserver;", "textDragObserver", "m", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/text/selection/MouseSelectionObserver;Landroidx/compose/foundation/text/TextDragObserver;)Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;", "observer", "Landroidx/compose/ui/input/pointer/PointerEvent;", "down", "o", "(Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;Landroidx/compose/foundation/text/TextDragObserver;Landroidx/compose/ui/input/pointer/PointerEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/foundation/text/selection/ClicksCounter;", "clicksCounter", CampaignEx.JSON_KEY_AD_K, "(Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;Landroidx/compose/foundation/text/selection/MouseSelectionObserver;Landroidx/compose/foundation/text/selection/ClicksCounter;Landroidx/compose/ui/input/pointer/PointerEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/input/pointer/PointerInputScope;", C13832nb.f102296q, "(Landroidx/compose/ui/input/pointer/PointerInputScope;Landroidx/compose/foundation/text/selection/MouseSelectionObserver;Landroidx/compose/foundation/text/TextDragObserver;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "downEvent", TtmlNode.TAG_P, CampaignEx.JSON_KEY_AD_Q, "l", "h", "(Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/platform/ViewConfiguration;", "viewConfiguration", "Landroidx/compose/ui/input/pointer/PointerInputChange;", "change1", "change2", "i", "(Landroidx/compose/ui/platform/ViewConfiguration;Landroidx/compose/ui/input/pointer/PointerInputChange;Landroidx/compose/ui/input/pointer/PointerInputChange;)Z", "j", "(Landroidx/compose/ui/input/pointer/PointerEvent;)Z", "isPrecisePointer", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SelectionGesturesKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0044 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0052  */
    /* JADX WARN: Code duplicated, block: B:23:0x005f A[LOOP:0: B:19:0x0050->B:23:0x005f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x0038 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0042 -> B:18:0x0045). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: h */
    public static final java.lang.Object m8720h(androidx.compose.p005ui.input.pointer.AwaitPointerEventScope r7, kotlin.coroutines.Continuation r8) {
        /*
            boolean r0 = r8 instanceof androidx.compose.foundation.text.selection.SelectionGesturesKt$awaitDown$1
            if (r0 == 0) goto L13
            r0 = r8
            androidx.compose.foundation.text.selection.SelectionGesturesKt$awaitDown$1 r0 = (androidx.compose.foundation.text.selection.SelectionGesturesKt$awaitDown$1) r0
            int r1 = r0.f11639n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f11639n = r1
            goto L18
        L13:
            androidx.compose.foundation.text.selection.SelectionGesturesKt$awaitDown$1 r0 = new androidx.compose.foundation.text.selection.SelectionGesturesKt$awaitDown$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f11638m
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.m151432f()
            int r2 = r0.f11639n
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r7 = r0.f11637l
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r7 = (androidx.compose.p005ui.input.pointer.AwaitPointerEventScope) r7
            kotlin.ResultKt.m150695b(r8)
            goto L45
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L35:
            kotlin.ResultKt.m150695b(r8)
        L38:
            androidx.compose.ui.input.pointer.PointerEventPass r8 = androidx.compose.p005ui.input.pointer.PointerEventPass.Main
            r0.f11637l = r7
            r0.f11639n = r3
            java.lang.Object r8 = r7.mo19267k1(r8, r0)
            if (r8 != r1) goto L45
            return r1
        L45:
            androidx.compose.ui.input.pointer.PointerEvent r8 = (androidx.compose.p005ui.input.pointer.PointerEvent) r8
            java.util.List r2 = r8.getChanges()
            int r4 = r2.size()
            r5 = 0
        L50:
            if (r5 >= r4) goto L62
            java.lang.Object r6 = r2.get(r5)
            androidx.compose.ui.input.pointer.PointerInputChange r6 = (androidx.compose.p005ui.input.pointer.PointerInputChange) r6
            boolean r6 = androidx.compose.p005ui.input.pointer.PointerEventKt.m19323b(r6)
            if (r6 != 0) goto L5f
            goto L38
        L5f:
            int r5 = r5 + 1
            goto L50
        L62:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.SelectionGesturesKt.m8720h(androidx.compose.ui.input.pointer.AwaitPointerEventScope, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final boolean m8721i(ViewConfiguration viewConfiguration, PointerInputChange pointerInputChange, PointerInputChange pointerInputChange2) {
        return Offset.m17460k(Offset.m17466q(pointerInputChange.getPosition(), pointerInputChange2.getPosition())) < DragGestureDetectorKt.m4596r(viewConfiguration, pointerInputChange.getType());
    }

    /* JADX INFO: renamed from: j */
    public static final boolean m8722j(PointerEvent pointerEvent) {
        List changes = pointerEvent.getChanges();
        int size = changes.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (!PointerType.m19475h(((PointerInputChange) changes.get(i3)).getType(), PointerType.INSTANCE.m19480b())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:25:0x008a  */
    /* JADX WARN: Code duplicated, block: B:27:0x0098  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:47:0x0100  */
    /* JADX WARN: Code duplicated, block: B:49:0x010c  */
    /* JADX WARN: Code duplicated, block: B:56:0x010f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x00a7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: k */
    public static final Object m8723k(AwaitPointerEventScope awaitPointerEventScope, final MouseSelectionObserver mouseSelectionObserver, ClicksCounter clicksCounter, PointerEvent pointerEvent, Continuation continuation) {
        SelectionGesturesKt$mouseSelection$1 selectionGesturesKt$mouseSelection$1;
        final SelectionAdjustment selectionAdjustmentM8676m;
        List changes;
        int size;
        PointerInputChange pointerInputChange;
        List changes2;
        int size2;
        PointerInputChange pointerInputChange2;
        if (continuation instanceof SelectionGesturesKt$mouseSelection$1) {
            selectionGesturesKt$mouseSelection$1 = (SelectionGesturesKt$mouseSelection$1) continuation;
            int i3 = selectionGesturesKt$mouseSelection$1.f11643o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                selectionGesturesKt$mouseSelection$1.f11643o = i3 - Integer.MIN_VALUE;
            } else {
                selectionGesturesKt$mouseSelection$1 = new SelectionGesturesKt$mouseSelection$1(continuation);
            }
        } else {
            selectionGesturesKt$mouseSelection$1 = new SelectionGesturesKt$mouseSelection$1(continuation);
        }
        Object objM4593o = selectionGesturesKt$mouseSelection$1.f11642n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = selectionGesturesKt$mouseSelection$1.f11643o;
        int i5 = 0;
        if (i4 == 0) {
            ResultKt.m150695b(objM4593o);
            clicksCounter.m8586d(pointerEvent);
            PointerInputChange pointerInputChange3 = (PointerInputChange) pointerEvent.getChanges().get(0);
            if (!TextFieldSelectionManager_androidKt.m9006b(pointerEvent)) {
                int iM8583a = clicksCounter.m8583a();
                if (iM8583a != 1) {
                    selectionAdjustmentM8676m = iM8583a != 2 ? SelectionAdjustment.INSTANCE.m8677n() : SelectionAdjustment.INSTANCE.m8678o();
                } else {
                    selectionAdjustmentM8676m = SelectionAdjustment.INSTANCE.m8676m();
                }
                if (mouseSelectionObserver.mo8299d(pointerInputChange3.getPosition(), selectionAdjustmentM8676m)) {
                    long id = pointerInputChange3.getId();
                    Function1<PointerInputChange, Unit> function1 = new Function1<PointerInputChange, Unit>() { // from class: androidx.compose.foundation.text.selection.SelectionGesturesKt$mouseSelection$shouldConsumeUp$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m8732b(PointerInputChange pointerInputChange4) {
                            if (mouseSelectionObserver.mo8296a(pointerInputChange4.getPosition(), selectionAdjustmentM8676m)) {
                                pointerInputChange4.m19396a();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m8732b((PointerInputChange) obj);
                            return Unit.f175455a;
                        }
                    };
                    selectionGesturesKt$mouseSelection$1.f11640l = awaitPointerEventScope;
                    selectionGesturesKt$mouseSelection$1.f11641m = mouseSelectionObserver;
                    selectionGesturesKt$mouseSelection$1.f11643o = 2;
                    objM4593o = DragGestureDetectorKt.m4593o(awaitPointerEventScope, id, function1, selectionGesturesKt$mouseSelection$1);
                    if (objM4593o == objF) {
                        return objF;
                    }
                    if (((Boolean) objM4593o).booleanValue()) {
                        changes2 = awaitPointerEventScope.mo19268l1().getChanges();
                        size2 = changes2.size();
                        while (i5 < size2) {
                            pointerInputChange2 = (PointerInputChange) changes2.get(i5);
                            if (PointerEventKt.m19324c(pointerInputChange2)) {
                                pointerInputChange2.m19396a();
                            }
                            i5++;
                        }
                    }
                    mouseSelectionObserver.mo8297b();
                }
            } else if (mouseSelectionObserver.mo8300e(pointerInputChange3.getPosition())) {
                long id2 = pointerInputChange3.getId();
                Function1<PointerInputChange, Unit> function2 = new Function1<PointerInputChange, Unit>() { // from class: androidx.compose.foundation.text.selection.SelectionGesturesKt$mouseSelection$shouldConsumeUp$1
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m8731b(PointerInputChange pointerInputChange4) {
                        if (mouseSelectionObserver.mo8298c(pointerInputChange4.getPosition())) {
                            pointerInputChange4.m19396a();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m8731b((PointerInputChange) obj);
                        return Unit.f175455a;
                    }
                };
                selectionGesturesKt$mouseSelection$1.f11640l = awaitPointerEventScope;
                selectionGesturesKt$mouseSelection$1.f11641m = mouseSelectionObserver;
                selectionGesturesKt$mouseSelection$1.f11643o = 1;
                objM4593o = DragGestureDetectorKt.m4593o(awaitPointerEventScope, id2, function2, selectionGesturesKt$mouseSelection$1);
                if (objM4593o == objF) {
                    return objF;
                }
                if (((Boolean) objM4593o).booleanValue()) {
                    changes = awaitPointerEventScope.mo19268l1().getChanges();
                    size = changes.size();
                    while (i5 < size) {
                        pointerInputChange = (PointerInputChange) changes.get(i5);
                        if (PointerEventKt.m19324c(pointerInputChange)) {
                            pointerInputChange.m19396a();
                        }
                        i5++;
                    }
                }
                mouseSelectionObserver.mo8297b();
            }
        } else if (i4 == 1) {
            mouseSelectionObserver = (MouseSelectionObserver) selectionGesturesKt$mouseSelection$1.f11641m;
            awaitPointerEventScope = (AwaitPointerEventScope) selectionGesturesKt$mouseSelection$1.f11640l;
            ResultKt.m150695b(objM4593o);
            if (((Boolean) objM4593o).booleanValue()) {
                changes = awaitPointerEventScope.mo19268l1().getChanges();
                size = changes.size();
                while (i5 < size) {
                    pointerInputChange = (PointerInputChange) changes.get(i5);
                    if (PointerEventKt.m19324c(pointerInputChange)) {
                        pointerInputChange.m19396a();
                    }
                    i5++;
                }
            }
            mouseSelectionObserver.mo8297b();
        } else {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mouseSelectionObserver = (MouseSelectionObserver) selectionGesturesKt$mouseSelection$1.f11641m;
            awaitPointerEventScope = (AwaitPointerEventScope) selectionGesturesKt$mouseSelection$1.f11640l;
            ResultKt.m150695b(objM4593o);
            if (((Boolean) objM4593o).booleanValue()) {
                changes2 = awaitPointerEventScope.mo19268l1().getChanges();
                size2 = changes2.size();
                while (i5 < size2) {
                    pointerInputChange2 = (PointerInputChange) changes2.get(i5);
                    if (PointerEventKt.m19324c(pointerInputChange2)) {
                        pointerInputChange2.m19396a();
                    }
                    i5++;
                }
            }
            mouseSelectionObserver.mo8297b();
        }
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:33:0x008f A[Catch: all -> 0x004f, TryCatch #1 {all -> 0x004f, blocks: (B:20:0x004b, B:31:0x0087, B:33:0x008f, B:35:0x009d, B:37:0x00a9, B:28:0x006e), top: B:66:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x009d A[Catch: all -> 0x004f, TryCatch #1 {all -> 0x004f, blocks: (B:20:0x004b, B:31:0x0087, B:33:0x008f, B:35:0x009d, B:37:0x00a9, B:28:0x006e), top: B:66:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00a9 A[Catch: all -> 0x004f, TRY_LEAVE, TryCatch #1 {all -> 0x004f, blocks: (B:20:0x004b, B:31:0x0087, B:33:0x008f, B:35:0x009d, B:37:0x00a9, B:28:0x006e), top: B:66:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00ff A[Catch: all -> 0x0037, TryCatch #0 {all -> 0x0037, blocks: (B:13:0x0032, B:53:0x00f7, B:55:0x00ff, B:57:0x010d, B:59:0x0119, B:50:0x00de), top: B:66:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x010d A[Catch: all -> 0x0037, TryCatch #0 {all -> 0x0037, blocks: (B:13:0x0032, B:53:0x00f7, B:55:0x00ff, B:57:0x010d, B:59:0x0119, B:50:0x00de), top: B:66:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0119 A[Catch: all -> 0x0037, TRY_LEAVE, TryCatch #0 {all -> 0x0037, blocks: (B:13:0x0032, B:53:0x00f7, B:55:0x00ff, B:57:0x010d, B:59:0x0119, B:50:0x00de), top: B:66:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x011c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x00ac A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: l */
    public static final Object m8724l(AwaitPointerEventScope awaitPointerEventScope, final MouseSelectionObserver mouseSelectionObserver, ClicksCounter clicksCounter, PointerEvent pointerEvent, Continuation continuation) {
        SelectionGesturesKt$mouseSelectionBtf2$1 selectionGesturesKt$mouseSelectionBtf2$1;
        final SelectionAdjustment selectionAdjustmentM8676m;
        List changes;
        int size;
        PointerInputChange pointerInputChange;
        List changes2;
        int size2;
        PointerInputChange pointerInputChange2;
        if (continuation instanceof SelectionGesturesKt$mouseSelectionBtf2$1) {
            selectionGesturesKt$mouseSelectionBtf2$1 = (SelectionGesturesKt$mouseSelectionBtf2$1) continuation;
            int i3 = selectionGesturesKt$mouseSelectionBtf2$1.f11650o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                selectionGesturesKt$mouseSelectionBtf2$1.f11650o = i3 - Integer.MIN_VALUE;
            } else {
                selectionGesturesKt$mouseSelectionBtf2$1 = new SelectionGesturesKt$mouseSelectionBtf2$1(continuation);
            }
        } else {
            selectionGesturesKt$mouseSelectionBtf2$1 = new SelectionGesturesKt$mouseSelectionBtf2$1(continuation);
        }
        Object objM4593o = selectionGesturesKt$mouseSelectionBtf2$1.f11649n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = selectionGesturesKt$mouseSelectionBtf2$1.f11650o;
        int i5 = 0;
        try {
            try {
                if (i4 == 0) {
                    ResultKt.m150695b(objM4593o);
                    PointerInputChange pointerInputChange3 = (PointerInputChange) pointerEvent.getChanges().get(0);
                    if (!TextFieldSelectionManager_androidKt.m9006b(pointerEvent)) {
                        int iM8583a = clicksCounter.m8583a();
                        if (iM8583a != 1) {
                            selectionAdjustmentM8676m = iM8583a != 2 ? SelectionAdjustment.INSTANCE.m8677n() : SelectionAdjustment.INSTANCE.m8678o();
                        } else {
                            selectionAdjustmentM8676m = SelectionAdjustment.INSTANCE.m8676m();
                        }
                        if (mouseSelectionObserver.mo8299d(pointerInputChange3.getPosition(), selectionAdjustmentM8676m)) {
                            pointerInputChange3.m19396a();
                            long id = pointerInputChange3.getId();
                            Function1<PointerInputChange, Unit> function1 = new Function1<PointerInputChange, Unit>() { // from class: androidx.compose.foundation.text.selection.SelectionGesturesKt$mouseSelectionBtf2$shouldConsumeUp$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m8734b(PointerInputChange pointerInputChange4) {
                                    if (mouseSelectionObserver.mo8296a(pointerInputChange4.getPosition(), selectionAdjustmentM8676m)) {
                                        pointerInputChange4.m19396a();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m8734b((PointerInputChange) obj);
                                    return Unit.f175455a;
                                }
                            };
                            selectionGesturesKt$mouseSelectionBtf2$1.f11647l = awaitPointerEventScope;
                            selectionGesturesKt$mouseSelectionBtf2$1.f11648m = mouseSelectionObserver;
                            selectionGesturesKt$mouseSelectionBtf2$1.f11650o = 2;
                            objM4593o = DragGestureDetectorKt.m4593o(awaitPointerEventScope, id, function1, selectionGesturesKt$mouseSelectionBtf2$1);
                            if (objM4593o == objF) {
                                return objF;
                            }
                            if (((Boolean) objM4593o).booleanValue()) {
                                changes2 = awaitPointerEventScope.mo19268l1().getChanges();
                                size2 = changes2.size();
                                while (i5 < size2) {
                                    pointerInputChange2 = (PointerInputChange) changes2.get(i5);
                                    if (PointerEventKt.m19324c(pointerInputChange2)) {
                                        pointerInputChange2.m19396a();
                                    }
                                    i5++;
                                }
                            }
                            mouseSelectionObserver.mo8297b();
                        }
                    } else if (mouseSelectionObserver.mo8300e(pointerInputChange3.getPosition())) {
                        pointerInputChange3.m19396a();
                        long id2 = pointerInputChange3.getId();
                        Function1<PointerInputChange, Unit> function2 = new Function1<PointerInputChange, Unit>() { // from class: androidx.compose.foundation.text.selection.SelectionGesturesKt$mouseSelectionBtf2$shouldConsumeUp$1
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m8733b(PointerInputChange pointerInputChange4) {
                                if (mouseSelectionObserver.mo8298c(pointerInputChange4.getPosition())) {
                                    pointerInputChange4.m19396a();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m8733b((PointerInputChange) obj);
                                return Unit.f175455a;
                            }
                        };
                        selectionGesturesKt$mouseSelectionBtf2$1.f11647l = awaitPointerEventScope;
                        selectionGesturesKt$mouseSelectionBtf2$1.f11648m = mouseSelectionObserver;
                        selectionGesturesKt$mouseSelectionBtf2$1.f11650o = 1;
                        objM4593o = DragGestureDetectorKt.m4593o(awaitPointerEventScope, id2, function2, selectionGesturesKt$mouseSelectionBtf2$1);
                        if (objM4593o == objF) {
                            return objF;
                        }
                        if (((Boolean) objM4593o).booleanValue()) {
                            changes = awaitPointerEventScope.mo19268l1().getChanges();
                            size = changes.size();
                            while (i5 < size) {
                                pointerInputChange = (PointerInputChange) changes.get(i5);
                                if (PointerEventKt.m19324c(pointerInputChange)) {
                                    pointerInputChange.m19396a();
                                }
                                i5++;
                            }
                        }
                        mouseSelectionObserver.mo8297b();
                    }
                } else if (i4 == 1) {
                    mouseSelectionObserver = (MouseSelectionObserver) selectionGesturesKt$mouseSelectionBtf2$1.f11648m;
                    awaitPointerEventScope = (AwaitPointerEventScope) selectionGesturesKt$mouseSelectionBtf2$1.f11647l;
                    ResultKt.m150695b(objM4593o);
                    if (((Boolean) objM4593o).booleanValue()) {
                        changes = awaitPointerEventScope.mo19268l1().getChanges();
                        size = changes.size();
                        while (i5 < size) {
                            pointerInputChange = (PointerInputChange) changes.get(i5);
                            if (PointerEventKt.m19324c(pointerInputChange)) {
                                pointerInputChange.m19396a();
                            }
                            i5++;
                        }
                    }
                    mouseSelectionObserver.mo8297b();
                } else {
                    if (i4 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mouseSelectionObserver = (MouseSelectionObserver) selectionGesturesKt$mouseSelectionBtf2$1.f11648m;
                    awaitPointerEventScope = (AwaitPointerEventScope) selectionGesturesKt$mouseSelectionBtf2$1.f11647l;
                    ResultKt.m150695b(objM4593o);
                    if (((Boolean) objM4593o).booleanValue()) {
                        changes2 = awaitPointerEventScope.mo19268l1().getChanges();
                        size2 = changes2.size();
                        while (i5 < size2) {
                            pointerInputChange2 = (PointerInputChange) changes2.get(i5);
                            if (PointerEventKt.m19324c(pointerInputChange2)) {
                                pointerInputChange2.m19396a();
                            }
                            i5++;
                        }
                    }
                    mouseSelectionObserver.mo8297b();
                }
                return Unit.f175455a;
            } catch (Throwable th) {
                mouseSelectionObserver.mo8297b();
                throw th;
            }
        } catch (Throwable th2) {
            mouseSelectionObserver.mo8297b();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: m */
    public static final Modifier m8725m(Modifier modifier, MouseSelectionObserver mouseSelectionObserver, TextDragObserver textDragObserver) {
        return SuspendingPointerInputFilterKt.m19500c(modifier, mouseSelectionObserver, textDragObserver, new SelectionGesturesKt$selectionGestureInput$1(mouseSelectionObserver, textDragObserver, null));
    }

    /* JADX INFO: renamed from: n */
    public static final Object m8726n(PointerInputScope pointerInputScope, MouseSelectionObserver mouseSelectionObserver, TextDragObserver textDragObserver, Continuation continuation) {
        Object objM4700d = ForEachGestureKt.m4700d(pointerInputScope, new SelectionGesturesKt$selectionGesturePointerInputBtf2$2(new ClicksCounter(pointerInputScope.getViewConfiguration()), mouseSelectionObserver, textDragObserver, null), continuation);
        return objM4700d == IntrinsicsKt.m151432f() ? objM4700d : Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:35:0x00a9 A[Catch: CancellationException -> 0x0035, TryCatch #0 {CancellationException -> 0x0035, blocks: (B:13:0x0031, B:33:0x00a1, B:35:0x00a9, B:37:0x00b8, B:39:0x00c4, B:40:0x00c7, B:41:0x00ca, B:42:0x00ce, B:20:0x004c, B:26:0x0073, B:28:0x0077, B:30:0x0081, B:23:0x0056), top: B:47:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00b8 A[Catch: CancellationException -> 0x0035, TryCatch #0 {CancellationException -> 0x0035, blocks: (B:13:0x0031, B:33:0x00a1, B:35:0x00a9, B:37:0x00b8, B:39:0x00c4, B:40:0x00c7, B:41:0x00ca, B:42:0x00ce, B:20:0x004c, B:26:0x0073, B:28:0x0077, B:30:0x0081, B:23:0x0056), top: B:47:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00c4 A[Catch: CancellationException -> 0x0035, TryCatch #0 {CancellationException -> 0x0035, blocks: (B:13:0x0031, B:33:0x00a1, B:35:0x00a9, B:37:0x00b8, B:39:0x00c4, B:40:0x00c7, B:41:0x00ca, B:42:0x00ce, B:20:0x004c, B:26:0x0073, B:28:0x0077, B:30:0x0081, B:23:0x0056), top: B:47:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00ce A[Catch: CancellationException -> 0x0035, TRY_LEAVE, TryCatch #0 {CancellationException -> 0x0035, blocks: (B:13:0x0031, B:33:0x00a1, B:35:0x00a9, B:37:0x00b8, B:39:0x00c4, B:40:0x00c7, B:41:0x00ca, B:42:0x00ce, B:20:0x004c, B:26:0x0073, B:28:0x0077, B:30:0x0081, B:23:0x0056), top: B:47:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00c7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: o */
    public static final Object m8727o(AwaitPointerEventScope awaitPointerEventScope, final TextDragObserver textDragObserver, PointerEvent pointerEvent, Continuation continuation) {
        SelectionGesturesKt$touchSelection$1 selectionGesturesKt$touchSelection$1;
        PointerInputChange pointerInputChange;
        List changes;
        int size;
        int i3;
        PointerInputChange pointerInputChange2;
        if (continuation instanceof SelectionGesturesKt$touchSelection$1) {
            selectionGesturesKt$touchSelection$1 = (SelectionGesturesKt$touchSelection$1) continuation;
            int i4 = selectionGesturesKt$touchSelection$1.f11672p;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                selectionGesturesKt$touchSelection$1.f11672p = i4 - Integer.MIN_VALUE;
            } else {
                selectionGesturesKt$touchSelection$1 = new SelectionGesturesKt$touchSelection$1(continuation);
            }
        } else {
            selectionGesturesKt$touchSelection$1 = new SelectionGesturesKt$touchSelection$1(continuation);
        }
        Object objM4584f = selectionGesturesKt$touchSelection$1.f11671o;
        Object objF = IntrinsicsKt.m151432f();
        int i5 = selectionGesturesKt$touchSelection$1.f11672p;
        try {
            if (i5 != 0) {
                if (i5 == 1) {
                    PointerInputChange pointerInputChange3 = (PointerInputChange) selectionGesturesKt$touchSelection$1.f11670n;
                    textDragObserver = (TextDragObserver) selectionGesturesKt$touchSelection$1.f11669m;
                    AwaitPointerEventScope awaitPointerEventScope2 = (AwaitPointerEventScope) selectionGesturesKt$touchSelection$1.f11668l;
                    ResultKt.m150695b(objM4584f);
                    pointerInputChange = pointerInputChange3;
                    awaitPointerEventScope = awaitPointerEventScope2;
                } else {
                    if (i5 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    textDragObserver = (TextDragObserver) selectionGesturesKt$touchSelection$1.f11669m;
                    awaitPointerEventScope = (AwaitPointerEventScope) selectionGesturesKt$touchSelection$1.f11668l;
                    ResultKt.m150695b(objM4584f);
                }
                if (((Boolean) objM4584f).booleanValue()) {
                    changes = awaitPointerEventScope.mo19268l1().getChanges();
                    size = changes.size();
                    for (i3 = 0; i3 < size; i3++) {
                        pointerInputChange2 = (PointerInputChange) changes.get(i3);
                        if (PointerEventKt.m19324c(pointerInputChange2)) {
                            pointerInputChange2.m19396a();
                        }
                    }
                    textDragObserver.onStop();
                } else {
                    textDragObserver.onCancel();
                }
                return Unit.f175455a;
            }
            ResultKt.m150695b(objM4584f);
            pointerInputChange = (PointerInputChange) CollectionsKt.m151148u0(pointerEvent.getChanges());
            long id = pointerInputChange.getId();
            selectionGesturesKt$touchSelection$1.f11668l = awaitPointerEventScope;
            selectionGesturesKt$touchSelection$1.f11669m = textDragObserver;
            selectionGesturesKt$touchSelection$1.f11670n = pointerInputChange;
            selectionGesturesKt$touchSelection$1.f11672p = 1;
            objM4584f = DragGestureDetectorKt.m4584f(awaitPointerEventScope, id, selectionGesturesKt$touchSelection$1);
            if (objM4584f == objF) {
                return objF;
            }
            PointerInputChange pointerInputChange4 = (PointerInputChange) objM4584f;
            if (pointerInputChange4 != null && m8721i(awaitPointerEventScope.getViewConfiguration(), pointerInputChange, pointerInputChange4)) {
                textDragObserver.mo7250c(pointerInputChange4.getPosition());
                long id2 = pointerInputChange4.getId();
                Function1<PointerInputChange, Unit> function1 = new Function1<PointerInputChange, Unit>() { // from class: androidx.compose.foundation.text.selection.SelectionGesturesKt$touchSelection$2
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m8738b(PointerInputChange pointerInputChange5) {
                        textDragObserver.mo7249b(PointerEventKt.m19328g(pointerInputChange5));
                        pointerInputChange5.m19396a();
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m8738b((PointerInputChange) obj);
                        return Unit.f175455a;
                    }
                };
                selectionGesturesKt$touchSelection$1.f11668l = awaitPointerEventScope;
                selectionGesturesKt$touchSelection$1.f11669m = textDragObserver;
                selectionGesturesKt$touchSelection$1.f11670n = null;
                selectionGesturesKt$touchSelection$1.f11672p = 2;
                objM4584f = DragGestureDetectorKt.m4593o(awaitPointerEventScope, id2, function1, selectionGesturesKt$touchSelection$1);
                if (objM4584f == objF) {
                    return objF;
                }
                if (((Boolean) objM4584f).booleanValue()) {
                    changes = awaitPointerEventScope.mo19268l1().getChanges();
                    size = changes.size();
                    while (i3 < size) {
                        pointerInputChange2 = (PointerInputChange) changes.get(i3);
                        if (PointerEventKt.m19324c(pointerInputChange2)) {
                            pointerInputChange2.m19396a();
                        }
                    }
                    textDragObserver.onStop();
                } else {
                    textDragObserver.onCancel();
                }
            }
            return Unit.f175455a;
        } catch (CancellationException e3) {
            textDragObserver.onCancel();
            throw e3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:35:0x00a9 A[Catch: CancellationException -> 0x0035, TryCatch #0 {CancellationException -> 0x0035, blocks: (B:13:0x0031, B:33:0x00a1, B:35:0x00a9, B:37:0x00b8, B:39:0x00c4, B:40:0x00c7, B:41:0x00ca, B:42:0x00ce, B:20:0x004c, B:26:0x0073, B:28:0x0077, B:30:0x0081, B:23:0x0056), top: B:47:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00b8 A[Catch: CancellationException -> 0x0035, TryCatch #0 {CancellationException -> 0x0035, blocks: (B:13:0x0031, B:33:0x00a1, B:35:0x00a9, B:37:0x00b8, B:39:0x00c4, B:40:0x00c7, B:41:0x00ca, B:42:0x00ce, B:20:0x004c, B:26:0x0073, B:28:0x0077, B:30:0x0081, B:23:0x0056), top: B:47:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00c4 A[Catch: CancellationException -> 0x0035, TryCatch #0 {CancellationException -> 0x0035, blocks: (B:13:0x0031, B:33:0x00a1, B:35:0x00a9, B:37:0x00b8, B:39:0x00c4, B:40:0x00c7, B:41:0x00ca, B:42:0x00ce, B:20:0x004c, B:26:0x0073, B:28:0x0077, B:30:0x0081, B:23:0x0056), top: B:47:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00ce A[Catch: CancellationException -> 0x0035, TRY_LEAVE, TryCatch #0 {CancellationException -> 0x0035, blocks: (B:13:0x0031, B:33:0x00a1, B:35:0x00a9, B:37:0x00b8, B:39:0x00c4, B:40:0x00c7, B:41:0x00ca, B:42:0x00ce, B:20:0x004c, B:26:0x0073, B:28:0x0077, B:30:0x0081, B:23:0x0056), top: B:47:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00c7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: p */
    public static final Object m8728p(AwaitPointerEventScope awaitPointerEventScope, final TextDragObserver textDragObserver, PointerEvent pointerEvent, Continuation continuation) {
        SelectionGesturesKt$touchSelectionFirstPress$1 selectionGesturesKt$touchSelectionFirstPress$1;
        PointerInputChange pointerInputChange;
        List changes;
        int size;
        int i3;
        PointerInputChange pointerInputChange2;
        if (continuation instanceof SelectionGesturesKt$touchSelectionFirstPress$1) {
            selectionGesturesKt$touchSelectionFirstPress$1 = (SelectionGesturesKt$touchSelectionFirstPress$1) continuation;
            int i4 = selectionGesturesKt$touchSelectionFirstPress$1.f11678p;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                selectionGesturesKt$touchSelectionFirstPress$1.f11678p = i4 - Integer.MIN_VALUE;
            } else {
                selectionGesturesKt$touchSelectionFirstPress$1 = new SelectionGesturesKt$touchSelectionFirstPress$1(continuation);
            }
        } else {
            selectionGesturesKt$touchSelectionFirstPress$1 = new SelectionGesturesKt$touchSelectionFirstPress$1(continuation);
        }
        Object objM4584f = selectionGesturesKt$touchSelectionFirstPress$1.f11677o;
        Object objF = IntrinsicsKt.m151432f();
        int i5 = selectionGesturesKt$touchSelectionFirstPress$1.f11678p;
        try {
            if (i5 != 0) {
                if (i5 == 1) {
                    PointerInputChange pointerInputChange3 = (PointerInputChange) selectionGesturesKt$touchSelectionFirstPress$1.f11676n;
                    textDragObserver = (TextDragObserver) selectionGesturesKt$touchSelectionFirstPress$1.f11675m;
                    AwaitPointerEventScope awaitPointerEventScope2 = (AwaitPointerEventScope) selectionGesturesKt$touchSelectionFirstPress$1.f11674l;
                    ResultKt.m150695b(objM4584f);
                    pointerInputChange = pointerInputChange3;
                    awaitPointerEventScope = awaitPointerEventScope2;
                } else {
                    if (i5 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    textDragObserver = (TextDragObserver) selectionGesturesKt$touchSelectionFirstPress$1.f11675m;
                    awaitPointerEventScope = (AwaitPointerEventScope) selectionGesturesKt$touchSelectionFirstPress$1.f11674l;
                    ResultKt.m150695b(objM4584f);
                }
                if (((Boolean) objM4584f).booleanValue()) {
                    changes = awaitPointerEventScope.mo19268l1().getChanges();
                    size = changes.size();
                    for (i3 = 0; i3 < size; i3++) {
                        pointerInputChange2 = (PointerInputChange) changes.get(i3);
                        if (PointerEventKt.m19324c(pointerInputChange2)) {
                            pointerInputChange2.m19396a();
                        }
                    }
                    textDragObserver.onStop();
                } else {
                    textDragObserver.onCancel();
                }
                return Unit.f175455a;
            }
            ResultKt.m150695b(objM4584f);
            pointerInputChange = (PointerInputChange) CollectionsKt.m151148u0(pointerEvent.getChanges());
            long id = pointerInputChange.getId();
            selectionGesturesKt$touchSelectionFirstPress$1.f11674l = awaitPointerEventScope;
            selectionGesturesKt$touchSelectionFirstPress$1.f11675m = textDragObserver;
            selectionGesturesKt$touchSelectionFirstPress$1.f11676n = pointerInputChange;
            selectionGesturesKt$touchSelectionFirstPress$1.f11678p = 1;
            objM4584f = DragGestureDetectorKt.m4584f(awaitPointerEventScope, id, selectionGesturesKt$touchSelectionFirstPress$1);
            if (objM4584f == objF) {
                return objF;
            }
            PointerInputChange pointerInputChange4 = (PointerInputChange) objM4584f;
            if (pointerInputChange4 != null && m8721i(awaitPointerEventScope.getViewConfiguration(), pointerInputChange, pointerInputChange4)) {
                textDragObserver.mo7250c(pointerInputChange4.getPosition());
                long id2 = pointerInputChange4.getId();
                Function1<PointerInputChange, Unit> function1 = new Function1<PointerInputChange, Unit>() { // from class: androidx.compose.foundation.text.selection.SelectionGesturesKt$touchSelectionFirstPress$dragCompletedWithUp$1
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m8739b(PointerInputChange pointerInputChange5) {
                        textDragObserver.mo7249b(PointerEventKt.m19328g(pointerInputChange5));
                        pointerInputChange5.m19396a();
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m8739b((PointerInputChange) obj);
                        return Unit.f175455a;
                    }
                };
                selectionGesturesKt$touchSelectionFirstPress$1.f11674l = awaitPointerEventScope;
                selectionGesturesKt$touchSelectionFirstPress$1.f11675m = textDragObserver;
                selectionGesturesKt$touchSelectionFirstPress$1.f11676n = null;
                selectionGesturesKt$touchSelectionFirstPress$1.f11678p = 2;
                objM4584f = DragGestureDetectorKt.m4593o(awaitPointerEventScope, id2, function1, selectionGesturesKt$touchSelectionFirstPress$1);
                if (objM4584f == objF) {
                    return objF;
                }
                if (((Boolean) objM4584f).booleanValue()) {
                    changes = awaitPointerEventScope.mo19268l1().getChanges();
                    size = changes.size();
                    while (i3 < size) {
                        pointerInputChange2 = (PointerInputChange) changes.get(i3);
                        if (PointerEventKt.m19324c(pointerInputChange2)) {
                            pointerInputChange2.m19396a();
                        }
                    }
                    textDragObserver.onStop();
                } else {
                    textDragObserver.onCancel();
                }
            }
            return Unit.f175455a;
        } catch (CancellationException e3) {
            textDragObserver.onCancel();
            throw e3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:47:0x00e7 A[Catch: CancellationException -> 0x0037, TryCatch #1 {CancellationException -> 0x0037, blocks: (B:13:0x0032, B:45:0x00df, B:47:0x00e7, B:49:0x00f6, B:51:0x0102, B:52:0x0105, B:53:0x0108, B:54:0x010c, B:28:0x00a2, B:30:0x00a6, B:31:0x00a8, B:33:0x00ac, B:35:0x00af, B:37:0x00ba, B:39:0x00c0, B:41:0x00c4, B:42:0x00c9, B:25:0x0066), top: B:61:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00f6 A[Catch: CancellationException -> 0x0037, TryCatch #1 {CancellationException -> 0x0037, blocks: (B:13:0x0032, B:45:0x00df, B:47:0x00e7, B:49:0x00f6, B:51:0x0102, B:52:0x0105, B:53:0x0108, B:54:0x010c, B:28:0x00a2, B:30:0x00a6, B:31:0x00a8, B:33:0x00ac, B:35:0x00af, B:37:0x00ba, B:39:0x00c0, B:41:0x00c4, B:42:0x00c9, B:25:0x0066), top: B:61:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0102 A[Catch: CancellationException -> 0x0037, TryCatch #1 {CancellationException -> 0x0037, blocks: (B:13:0x0032, B:45:0x00df, B:47:0x00e7, B:49:0x00f6, B:51:0x0102, B:52:0x0105, B:53:0x0108, B:54:0x010c, B:28:0x00a2, B:30:0x00a6, B:31:0x00a8, B:33:0x00ac, B:35:0x00af, B:37:0x00ba, B:39:0x00c0, B:41:0x00c4, B:42:0x00c9, B:25:0x0066), top: B:61:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x010c A[Catch: CancellationException -> 0x0037, TRY_LEAVE, TryCatch #1 {CancellationException -> 0x0037, blocks: (B:13:0x0032, B:45:0x00df, B:47:0x00e7, B:49:0x00f6, B:51:0x0102, B:52:0x0105, B:53:0x0108, B:54:0x010c, B:28:0x00a2, B:30:0x00a6, B:31:0x00a8, B:33:0x00ac, B:35:0x00af, B:37:0x00ba, B:39:0x00c0, B:41:0x00c4, B:42:0x00c9, B:25:0x0066), top: B:61:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0105 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: q */
    public static final Object m8729q(AwaitPointerEventScope awaitPointerEventScope, final TextDragObserver textDragObserver, PointerEvent pointerEvent, Continuation continuation) {
        SelectionGesturesKt$touchSelectionSubsequentPress$1 selectionGesturesKt$touchSelectionSubsequentPress$1;
        PointerInputChange pointerInputChange;
        long id;
        Ref.LongRef longRef;
        Object objMo19263S0;
        List changes;
        int size;
        int i3;
        PointerInputChange pointerInputChange2;
        if (continuation instanceof SelectionGesturesKt$touchSelectionSubsequentPress$1) {
            selectionGesturesKt$touchSelectionSubsequentPress$1 = (SelectionGesturesKt$touchSelectionSubsequentPress$1) continuation;
            int i4 = selectionGesturesKt$touchSelectionSubsequentPress$1.f11686r;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                selectionGesturesKt$touchSelectionSubsequentPress$1.f11686r = i4 - Integer.MIN_VALUE;
            } else {
                selectionGesturesKt$touchSelectionSubsequentPress$1 = new SelectionGesturesKt$touchSelectionSubsequentPress$1(continuation);
            }
        } else {
            selectionGesturesKt$touchSelectionSubsequentPress$1 = new SelectionGesturesKt$touchSelectionSubsequentPress$1(continuation);
        }
        Object objM4593o = selectionGesturesKt$touchSelectionSubsequentPress$1.f11685q;
        Object objF = IntrinsicsKt.m151432f();
        int i5 = selectionGesturesKt$touchSelectionSubsequentPress$1.f11686r;
        try {
            if (i5 != 0) {
                if (i5 == 1) {
                    long j3 = selectionGesturesKt$touchSelectionSubsequentPress$1.f11684p;
                    Ref.LongRef longRef2 = (Ref.LongRef) selectionGesturesKt$touchSelectionSubsequentPress$1.f11683o;
                    pointerInputChange = (PointerInputChange) selectionGesturesKt$touchSelectionSubsequentPress$1.f11682n;
                    TextDragObserver textDragObserver2 = (TextDragObserver) selectionGesturesKt$touchSelectionSubsequentPress$1.f11681m;
                    AwaitPointerEventScope awaitPointerEventScope2 = (AwaitPointerEventScope) selectionGesturesKt$touchSelectionSubsequentPress$1.f11680l;
                    try {
                        ResultKt.m150695b(objM4593o);
                        longRef = longRef2;
                        objMo19263S0 = objM4593o;
                        id = j3;
                        textDragObserver = textDragObserver2;
                        awaitPointerEventScope = awaitPointerEventScope2;
                    } catch (CancellationException e3) {
                        e = e3;
                        textDragObserver = textDragObserver2;
                        textDragObserver.onCancel();
                        throw e;
                    }
                } else {
                    if (i5 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    textDragObserver = (TextDragObserver) selectionGesturesKt$touchSelectionSubsequentPress$1.f11681m;
                    awaitPointerEventScope = (AwaitPointerEventScope) selectionGesturesKt$touchSelectionSubsequentPress$1.f11680l;
                    ResultKt.m150695b(objM4593o);
                }
                if (((Boolean) objM4593o).booleanValue()) {
                    changes = awaitPointerEventScope.mo19268l1().getChanges();
                    size = changes.size();
                    for (i3 = 0; i3 < size; i3++) {
                        pointerInputChange2 = (PointerInputChange) changes.get(i3);
                        if (PointerEventKt.m19324c(pointerInputChange2)) {
                            pointerInputChange2.m19396a();
                        }
                    }
                    textDragObserver.onStop();
                } else {
                    textDragObserver.onCancel();
                }
                return Unit.f175455a;
            }
            ResultKt.m150695b(objM4593o);
            pointerInputChange = (PointerInputChange) CollectionsKt.m151148u0(pointerEvent.getChanges());
            id = pointerInputChange.getId();
            longRef = new Ref.LongRef();
            longRef.f175968b = Offset.INSTANCE.m17473b();
            long jMo20250f = awaitPointerEventScope.getViewConfiguration().mo20250f();
            C0970xcb1d223 c0970xcb1d223 = new C0970xcb1d223(id, longRef, null);
            selectionGesturesKt$touchSelectionSubsequentPress$1.f11680l = awaitPointerEventScope;
            selectionGesturesKt$touchSelectionSubsequentPress$1.f11681m = textDragObserver;
            selectionGesturesKt$touchSelectionSubsequentPress$1.f11682n = pointerInputChange;
            selectionGesturesKt$touchSelectionSubsequentPress$1.f11683o = longRef;
            selectionGesturesKt$touchSelectionSubsequentPress$1.f11684p = id;
            selectionGesturesKt$touchSelectionSubsequentPress$1.f11686r = 1;
            objMo19263S0 = awaitPointerEventScope.mo19263S0(jMo20250f, c0970xcb1d223, selectionGesturesKt$touchSelectionSubsequentPress$1);
            if (objMo19263S0 == objF) {
                return objF;
            }
            DownResolution downResolution = (DownResolution) objMo19263S0;
            if (downResolution == null) {
                downResolution = DownResolution.Timeout;
            }
            if (downResolution == DownResolution.Cancel) {
                return Unit.f175455a;
            }
            textDragObserver.mo7250c(pointerInputChange.getPosition());
            if (downResolution == DownResolution.Up) {
                textDragObserver.onStop();
                return Unit.f175455a;
            }
            if (downResolution == DownResolution.Drag) {
                textDragObserver.mo7249b(longRef.f175968b);
            }
            Function1<PointerInputChange, Unit> function1 = new Function1<PointerInputChange, Unit>() { // from class: androidx.compose.foundation.text.selection.SelectionGesturesKt$touchSelectionSubsequentPress$dragCompletedWithUp$1
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m8742b(PointerInputChange pointerInputChange3) {
                    textDragObserver.mo7249b(PointerEventKt.m19328g(pointerInputChange3));
                    pointerInputChange3.m19396a();
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m8742b((PointerInputChange) obj);
                    return Unit.f175455a;
                }
            };
            selectionGesturesKt$touchSelectionSubsequentPress$1.f11680l = awaitPointerEventScope;
            selectionGesturesKt$touchSelectionSubsequentPress$1.f11681m = textDragObserver;
            selectionGesturesKt$touchSelectionSubsequentPress$1.f11682n = null;
            selectionGesturesKt$touchSelectionSubsequentPress$1.f11683o = null;
            selectionGesturesKt$touchSelectionSubsequentPress$1.f11686r = 2;
            objM4593o = DragGestureDetectorKt.m4593o(awaitPointerEventScope, id, function1, selectionGesturesKt$touchSelectionSubsequentPress$1);
            if (objM4593o == objF) {
                return objF;
            }
            if (((Boolean) objM4593o).booleanValue()) {
                changes = awaitPointerEventScope.mo19268l1().getChanges();
                size = changes.size();
                while (i3 < size) {
                    pointerInputChange2 = (PointerInputChange) changes.get(i3);
                    if (PointerEventKt.m19324c(pointerInputChange2)) {
                        pointerInputChange2.m19396a();
                    }
                }
                textDragObserver.onStop();
            } else {
                textDragObserver.onCancel();
            }
            return Unit.f175455a;
        } catch (CancellationException e4) {
            e = e4;
        }
    }

    /* JADX INFO: renamed from: r */
    public static final Modifier m8730r(Modifier modifier, Function1 function1) {
        return SuspendingPointerInputFilterKt.m19501d(modifier, 8675309, new SelectionGesturesKt$updateSelectionTouchMode$1(function1, null));
    }
}
