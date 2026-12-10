package androidx.compose.foundation.gestures;

import androidx.compose.foundation.relocation.BringIntoViewResponder;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.geometry.Size;
import androidx.compose.p005ui.layout.LayoutCoordinates;
import androidx.compose.p005ui.node.AbstractC1641b;
import androidx.compose.p005ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.p005ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.p005ui.node.DelegatableNodeKt;
import androidx.compose.p005ui.node.LayoutAwareModifierNode;
import androidx.compose.p005ui.unit.IntSize;
import androidx.compose.p005ui.unit.IntSizeKt;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001ZB)\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0011\u0010\u001a\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u001a\u0010\u0013J\"\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u001cH\u0002ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ \u0010!\u001a\u00020\t*\u00020\u00112\b\b\u0002\u0010 \u001a\u00020\u001cH\u0002ø\u0001\u0000¢\u0006\u0004\b!\u0010\"J\"\u0010$\u001a\u00020#2\u0006\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u001cH\u0002ø\u0001\u0000¢\u0006\u0004\b$\u0010%J\u001f\u0010(\u001a\u00020'*\u00020\u001c2\u0006\u0010&\u001a\u00020\u001cH\u0082\u0002ø\u0001\u0000¢\u0006\u0004\b(\u0010)J\u001f\u0010+\u001a\u00020'*\u00020*2\u0006\u0010&\u001a\u00020*H\u0082\u0002ø\u0001\u0000¢\u0006\u0004\b+\u0010)J\u0017\u0010-\u001a\u00020\u00112\u0006\u0010,\u001a\u00020\u0011H\u0016¢\u0006\u0004\b-\u0010.J \u00100\u001a\u00020\u00142\u000e\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110/H\u0096@¢\u0006\u0004\b0\u00101J\u0017\u00104\u001a\u00020\u00142\b\u00103\u001a\u0004\u0018\u000102¢\u0006\u0004\b4\u00105J\u001a\u00106\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u001cH\u0016ø\u0001\u0000¢\u0006\u0004\b6\u00107J'\u00108\u001a\u00020\u00142\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b8\u00109R\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u001a\u0010E\u001a\u00020\t8\u0016X\u0096D¢\u0006\f\n\u0004\bB\u0010?\u001a\u0004\bC\u0010DR\u0014\u0010I\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010L\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0018\u0010O\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0016\u0010Q\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010?R*\u0010W\u001a\u00020\u001c2\u0006\u0010R\u001a\u00020\u001c8\u0000@BX\u0080\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010VR\u0016\u0010Y\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010?\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006["}, m150671d2 = {"Landroidx/compose/foundation/gestures/ContentInViewNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/foundation/relocation/BringIntoViewResponder;", "Landroidx/compose/ui/node/LayoutAwareModifierNode;", "Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;", "Landroidx/compose/foundation/gestures/Orientation;", "orientation", "Landroidx/compose/foundation/gestures/ScrollingLogic;", "scrollingLogic", "", "reverseDirection", "Landroidx/compose/foundation/gestures/BringIntoViewSpec;", "bringIntoViewSpec", "<init>", "(Landroidx/compose/foundation/gestures/Orientation;Landroidx/compose/foundation/gestures/ScrollingLogic;ZLandroidx/compose/foundation/gestures/BringIntoViewSpec;)V", "N2", "()Landroidx/compose/foundation/gestures/BringIntoViewSpec;", "Landroidx/compose/ui/geometry/Rect;", "G2", "()Landroidx/compose/ui/geometry/Rect;", "", "K2", "()V", "", "B2", "(Landroidx/compose/foundation/gestures/BringIntoViewSpec;)F", "F2", "childBounds", "Landroidx/compose/ui/unit/IntSize;", "containerSize", "E2", "(Landroidx/compose/ui/geometry/Rect;J)Landroidx/compose/ui/geometry/Rect;", "size", "I2", "(Landroidx/compose/ui/geometry/Rect;J)Z", "Landroidx/compose/ui/geometry/Offset;", "M2", "(Landroidx/compose/ui/geometry/Rect;J)J", "other", "", "C2", "(JJ)I", "Landroidx/compose/ui/geometry/Size;", "D2", "localRect", "w1", "(Landroidx/compose/ui/geometry/Rect;)Landroidx/compose/ui/geometry/Rect;", "Lkotlin/Function0;", "E1", "(Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/layout/LayoutCoordinates;", "newBounds", "L2", "(Landroidx/compose/ui/layout/LayoutCoordinates;)V", "C", "(J)V", "O2", "(Landroidx/compose/foundation/gestures/Orientation;ZLandroidx/compose/foundation/gestures/BringIntoViewSpec;)V", TtmlNode.TAG_P, "Landroidx/compose/foundation/gestures/Orientation;", CampaignEx.JSON_KEY_AD_Q, "Landroidx/compose/foundation/gestures/ScrollingLogic;", "r", "Z", "s", "Landroidx/compose/foundation/gestures/BringIntoViewSpec;", "t", "W1", "()Z", "shouldAutoInvalidate", "Landroidx/compose/foundation/gestures/BringIntoViewRequestPriorityQueue;", "u", "Landroidx/compose/foundation/gestures/BringIntoViewRequestPriorityQueue;", "bringIntoViewRequests", "v", "Landroidx/compose/ui/layout/LayoutCoordinates;", "focusedChild", "w", "Landroidx/compose/ui/geometry/Rect;", "focusedChildBoundsFromPreviousRemeasure", "x", "trackingFocusedChild", "<set-?>", "y", "J", "H2", "()J", "viewportSize", "z", "isAnimationRunning", "Request", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ContentInViewNode extends Modifier.Node implements BringIntoViewResponder, LayoutAwareModifierNode, CompositionLocalConsumerModifierNode {

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private Orientation orientation;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final ScrollingLogic scrollingLogic;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private boolean reverseDirection;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private BringIntoViewSpec bringIntoViewSpec;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final boolean shouldAutoInvalidate;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private LayoutCoordinates focusedChild;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private Rect focusedChildBoundsFromPreviousRemeasure;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private boolean trackingFocusedChild;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private boolean isAnimationRunning;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final BringIntoViewRequestPriorityQueue bringIntoViewRequests = new BringIntoViewRequestPriorityQueue();

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private long viewportSize = IntSize.INSTANCE.m23641a();

    /* JADX INFO: loaded from: classes12.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B%\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\r\u0010\u0012¨\u0006\u0013"}, m150671d2 = {"Landroidx/compose/foundation/gestures/ContentInViewNode$Request;", "", "Lkotlin/Function0;", "Landroidx/compose/ui/geometry/Rect;", "currentBounds", "Lkotlinx/coroutines/CancellableContinuation;", "", "continuation", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlinx/coroutines/CancellableContinuation;)V", "", "toString", "()Ljava/lang/String;", "a", "Lkotlin/jvm/functions/Function0;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lkotlin/jvm/functions/Function0;", "Lkotlinx/coroutines/CancellableContinuation;", "()Lkotlinx/coroutines/CancellableContinuation;", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @SourceDebugExtension
    public static final class Request {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final Function0 currentBounds;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final CancellableContinuation continuation;

        public Request(Function0 function0, CancellableContinuation cancellableContinuation) {
            this.currentBounds = function0;
            this.continuation = cancellableContinuation;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final CancellableContinuation getContinuation() {
            return this.continuation;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Function0 getCurrentBounds() {
            return this.currentBounds;
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0050  */
        public String toString() {
            String str;
            CoroutineName coroutineName = (CoroutineName) this.continuation.getContext().get(CoroutineName.INSTANCE);
            String name = coroutineName != null ? coroutineName.getName() : null;
            StringBuilder sb = new StringBuilder();
            sb.append("Request@");
            String string = Integer.toString(hashCode(), CharsKt.m157860a(16));
            Intrinsics.m151743i(string, "toString(this, checkRadix(radix))");
            sb.append(string);
            if (name != null) {
                str = '[' + name + "](";
                if (str == null) {
                    str = "(";
                }
            } else {
                str = "(";
            }
            sb.append(str);
            sb.append("currentBounds()=");
            sb.append(this.currentBounds.invoke());
            sb.append(", continuation=");
            sb.append(this.continuation);
            sb.append(')');
            return sb.toString();
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f6356a;

        static {
            int[] iArr = new int[Orientation.values().length];
            try {
                iArr[Orientation.Vertical.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Orientation.Horizontal.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f6356a = iArr;
        }
    }

    public ContentInViewNode(Orientation orientation, ScrollingLogic scrollingLogic, boolean z2, BringIntoViewSpec bringIntoViewSpec) {
        this.orientation = orientation;
        this.scrollingLogic = scrollingLogic;
        this.reverseDirection = z2;
        this.bringIntoViewSpec = bringIntoViewSpec;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B2 */
    public final float m4515B2(BringIntoViewSpec bringIntoViewSpec) {
        if (IntSize.m23635e(this.viewportSize, IntSize.INSTANCE.m23641a())) {
            return 0.0f;
        }
        Rect rectM4519F2 = m4519F2();
        if (rectM4519F2 == null) {
            rectM4519F2 = this.trackingFocusedChild ? m4520G2() : null;
            if (rectM4519F2 == null) {
                return 0.0f;
            }
        }
        long jM23646e = IntSizeKt.m23646e(this.viewportSize);
        int i3 = WhenMappings.f6356a[this.orientation.ordinal()];
        if (i3 == 1) {
            return bringIntoViewSpec.mo4507b(rectM4519F2.m17499r(), rectM4519F2.m17490i() - rectM4519F2.m17499r(), Size.m17535g(jM23646e));
        }
        if (i3 == 2) {
            return bringIntoViewSpec.mo4507b(rectM4519F2.m17496o(), rectM4519F2.m17497p() - rectM4519F2.m17496o(), Size.m17537i(jM23646e));
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: C2 */
    private final int m4516C2(long j3, long j4) {
        int i3 = WhenMappings.f6356a[this.orientation.ordinal()];
        if (i3 == 1) {
            return Intrinsics.m151746l(IntSize.m23636f(j3), IntSize.m23636f(j4));
        }
        if (i3 == 2) {
            return Intrinsics.m151746l(IntSize.m23637g(j3), IntSize.m23637g(j4));
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: D2 */
    private final int m4517D2(long j3, long j4) {
        int i3 = WhenMappings.f6356a[this.orientation.ordinal()];
        if (i3 == 1) {
            return Float.compare(Size.m17535g(j3), Size.m17535g(j4));
        }
        if (i3 == 2) {
            return Float.compare(Size.m17537i(j3), Size.m17537i(j4));
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: E2 */
    private final Rect m4518E2(Rect childBounds, long containerSize) {
        return childBounds.m17483B(Offset.m17470u(m4524M2(childBounds, containerSize)));
    }

    /* JADX INFO: renamed from: F2 */
    private final Rect m4519F2() {
        MutableVector mutableVector = this.bringIntoViewRequests.requests;
        int size = mutableVector.getSize();
        Rect rect = null;
        if (size > 0) {
            int i3 = size - 1;
            Object[] content = mutableVector.getContent();
            do {
                Rect rect2 = (Rect) ((Request) content[i3]).getCurrentBounds().invoke();
                if (rect2 != null) {
                    if (m4517D2(rect2.m17498q(), IntSizeKt.m23646e(this.viewportSize)) > 0) {
                        return rect == null ? rect2 : rect;
                    }
                    rect = rect2;
                }
                i3--;
            } while (i3 >= 0);
        }
        return rect;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G2 */
    public final Rect m4520G2() {
        if (!getIsAttached()) {
            return null;
        }
        LayoutCoordinates layoutCoordinatesM19994k = DelegatableNodeKt.m19994k(this);
        LayoutCoordinates layoutCoordinates = this.focusedChild;
        if (layoutCoordinates != null) {
            if (!layoutCoordinates.mo19647P()) {
                layoutCoordinates = null;
            }
            if (layoutCoordinates != null) {
                return layoutCoordinatesM19994k.mo19655y(layoutCoordinates, false);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: I2 */
    private final boolean m4521I2(Rect rect, long j3) {
        long jM4524M2 = m4524M2(rect, j3);
        return Math.abs(Offset.m17462m(jM4524M2)) <= 0.5f && Math.abs(Offset.m17463n(jM4524M2)) <= 0.5f;
    }

    /* JADX INFO: renamed from: J2 */
    static /* synthetic */ boolean m4522J2(ContentInViewNode contentInViewNode, Rect rect, long j3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            j3 = contentInViewNode.viewportSize;
        }
        return contentInViewNode.m4521I2(rect, j3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K2 */
    public final void m4523K2() {
        BringIntoViewSpec bringIntoViewSpecM4525N2 = m4525N2();
        if (this.isAnimationRunning) {
            throw new IllegalStateException("launchAnimation called when previous animation was running");
        }
        BuildersKt__Builders_commonKt.m158294d(m16944R1(), null, CoroutineStart.UNDISPATCHED, new ContentInViewNode$launchAnimation$2(this, new UpdatableAnimationState(bringIntoViewSpecM4525N2.getScrollAnimationSpec()), bringIntoViewSpecM4525N2, null), 1, null);
    }

    /* JADX INFO: renamed from: M2 */
    private final long m4524M2(Rect childBounds, long containerSize) {
        long jM23646e = IntSizeKt.m23646e(containerSize);
        int i3 = WhenMappings.f6356a[this.orientation.ordinal()];
        if (i3 == 1) {
            return OffsetKt.m17475a(0.0f, m4525N2().mo4507b(childBounds.m17499r(), childBounds.m17490i() - childBounds.m17499r(), Size.m17535g(jM23646e)));
        }
        if (i3 == 2) {
            return OffsetKt.m17475a(m4525N2().mo4507b(childBounds.m17496o(), childBounds.m17497p() - childBounds.m17496o(), Size.m17537i(jM23646e)), 0.0f);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: N2 */
    private final BringIntoViewSpec m4525N2() {
        BringIntoViewSpec bringIntoViewSpec = this.bringIntoViewSpec;
        return bringIntoViewSpec == null ? (BringIntoViewSpec) CompositionLocalConsumerModifierNodeKt.m19983a(this, BringIntoViewSpec_androidKt.m4511a()) : bringIntoViewSpec;
    }

    @Override // androidx.compose.p005ui.node.LayoutAwareModifierNode
    /* JADX INFO: renamed from: C */
    public void mo4376C(long size) {
        Rect rectM4520G2;
        long j3 = this.viewportSize;
        this.viewportSize = size;
        if (m4516C2(size, j3) < 0 && (rectM4520G2 = m4520G2()) != null) {
            Rect rect = this.focusedChildBoundsFromPreviousRemeasure;
            if (rect == null) {
                rect = rectM4520G2;
            }
            if (!this.isAnimationRunning && !this.trackingFocusedChild && m4521I2(rect, j3) && !m4521I2(rectM4520G2, size)) {
                this.trackingFocusedChild = true;
                m4523K2();
            }
            this.focusedChildBoundsFromPreviousRemeasure = rectM4520G2;
        }
    }

    @Override // androidx.compose.foundation.relocation.BringIntoViewResponder
    /* JADX INFO: renamed from: E1 */
    public Object mo4535E1(Function0 function0, Continuation continuation) {
        Rect rect = (Rect) function0.invoke();
        if (rect == null || m4522J2(this, rect, 0L, 1, null)) {
            return Unit.f175455a;
        }
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.m151429c(continuation), 1);
        cancellableContinuationImpl.m158328C();
        if (this.bringIntoViewRequests.m4504c(new Request(function0, cancellableContinuationImpl)) && !this.isAnimationRunning) {
            m4523K2();
        }
        Object objM158345v = cancellableContinuationImpl.m158345v();
        if (objM158345v == IntrinsicsKt.m151432f()) {
            DebugProbesKt.m151451c(continuation);
        }
        return objM158345v == IntrinsicsKt.m151432f() ? objM158345v : Unit.f175455a;
    }

    /* JADX INFO: renamed from: H2, reason: from getter */
    public final long getViewportSize() {
        return this.viewportSize;
    }

    /* JADX INFO: renamed from: L2 */
    public final void m4537L2(LayoutCoordinates newBounds) {
        this.focusedChild = newBounds;
    }

    /* JADX INFO: renamed from: O2 */
    public final void m4538O2(Orientation orientation, boolean reverseDirection, BringIntoViewSpec bringIntoViewSpec) {
        this.orientation = orientation;
        this.reverseDirection = reverseDirection;
        this.bringIntoViewSpec = bringIntoViewSpec;
    }

    @Override // androidx.compose.ui.Modifier.Node
    /* JADX INFO: renamed from: W1, reason: from getter */
    public boolean getShouldAutoInvalidate() {
        return this.shouldAutoInvalidate;
    }

    @Override // androidx.compose.p005ui.node.LayoutAwareModifierNode
    /* JADX INFO: renamed from: n */
    public /* synthetic */ void mo4377n(LayoutCoordinates layoutCoordinates) {
        AbstractC1641b.m20755a(this, layoutCoordinates);
    }

    @Override // androidx.compose.foundation.relocation.BringIntoViewResponder
    /* JADX INFO: renamed from: w1 */
    public Rect mo4539w1(Rect localRect) {
        if (IntSize.m23635e(this.viewportSize, IntSize.INSTANCE.m23641a())) {
            throw new IllegalStateException("Expected BringIntoViewRequester to not be used before parents are placed.");
        }
        return m4518E2(localRect, this.viewportSize);
    }
}
