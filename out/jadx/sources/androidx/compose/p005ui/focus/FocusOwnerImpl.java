package androidx.compose.p005ui.focus;

import android.view.KeyEvent;
import androidx.collection.MutableLongSet;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.input.key.KeyEventType;
import androidx.compose.p005ui.input.key.KeyEvent_androidKt;
import androidx.compose.p005ui.input.key.KeyInputModifierNode;
import androidx.compose.p005ui.input.key.SoftKeyboardInterceptionModifierNode;
import androidx.compose.p005ui.input.rotary.RotaryInputModifierNode;
import androidx.compose.p005ui.input.rotary.RotaryScrollEvent;
import androidx.compose.p005ui.internal.InlineClassHelperKt;
import androidx.compose.p005ui.node.DelegatableNode;
import androidx.compose.p005ui.node.DelegatableNodeKt;
import androidx.compose.p005ui.node.DelegatingNode;
import androidx.compose.p005ui.node.LayoutNode;
import androidx.compose.p005ui.node.ModifierNodeElement;
import androidx.compose.p005ui.node.NodeChain;
import androidx.compose.p005ui.node.NodeKind;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B¬\u0001\u0012\u0018\u0010\u0005\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012:\u0010\u000e\u001a6\u0012\u0015\u0012\u0013\u0018\u00010\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0015\u0012\u0013\u0018\u00010\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u0006\u0012!\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\r0\u0002\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0003\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u0004\u0018\u00010\u0019*\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ&\u0010 \u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016ø\u0001\u0000¢\u0006\u0004\b \u0010!J$\u0010\"\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016ø\u0001\u0000¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0004H\u0016¢\u0006\u0004\b$\u0010\u0017J\u0017\u0010&\u001a\u00020\u00042\u0006\u0010%\u001a\u00020\rH\u0016¢\u0006\u0004\b&\u0010'J2\u0010*\u001a\u00020\r2\u0006\u0010%\u001a\u00020\r2\u0006\u0010(\u001a\u00020\r2\u0006\u0010)\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u0007H\u0016ø\u0001\u0000¢\u0006\u0004\b*\u0010+J\u001a\u0010,\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u0007H\u0016ø\u0001\u0000¢\u0006\u0004\b,\u0010-J:\u00101\u001a\u0004\u0018\u00010\r2\u0006\u0010\n\u001a\u00020\u00072\b\u0010.\u001a\u0004\u0018\u00010\u000b2\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\r0\u0002H\u0016ø\u0001\u0000¢\u0006\u0004\b1\u00102J(\u00104\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001c2\f\u00103\u001a\b\u0012\u0004\u0012\u00020\r0\u0003H\u0016ø\u0001\u0000¢\u0006\u0004\b4\u00105J\u001a\u00106\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016ø\u0001\u0000¢\u0006\u0004\b6\u0010\u001fJ\u0017\u00109\u001a\u00020\r2\u0006\u00108\u001a\u000207H\u0016¢\u0006\u0004\b9\u0010:J\u0017\u0010<\u001a\u00020\u00042\u0006\u0010;\u001a\u00020/H\u0016¢\u0006\u0004\b<\u0010=J\u0017\u0010?\u001a\u00020\u00042\u0006\u0010;\u001a\u00020>H\u0016¢\u0006\u0004\b?\u0010@J\u0017\u0010B\u001a\u00020\u00042\u0006\u0010;\u001a\u00020AH\u0016¢\u0006\u0004\bB\u0010CJ\u0011\u0010D\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\bD\u0010ERH\u0010\u000e\u001a6\u0012\u0015\u0012\u0013\u0018\u00010\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0015\u0012\u0013\u0018\u00010\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR/\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\r0\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010HR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u001c\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010JR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010JR\"\u0010O\u001a\u00020/8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b \u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010=R\u0014\u0010R\u001a\u00020P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010QR\u001a\u0010V\u001a\u00020S8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b?\u0010T\u001a\u0004\bF\u0010UR\u001a\u0010Z\u001a\u00020W8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b,\u0010X\u001a\u0004\bI\u0010YR\u0018\u0010]\u001a\u0004\u0018\u00010[8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010\\R\u0014\u0010a\u001a\u00020^8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b_\u0010`\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006b"}, m150671d2 = {"Landroidx/compose/ui/focus/FocusOwnerImpl;", "Landroidx/compose/ui/focus/FocusOwner;", "Lkotlin/Function1;", "Lkotlin/Function0;", "", "onRequestApplyChangesListener", "Lkotlin/Function2;", "Landroidx/compose/ui/focus/FocusDirection;", "Lkotlin/ParameterName;", "name", "focusDirection", "Landroidx/compose/ui/geometry/Rect;", "previouslyFocusedRect", "", "onRequestFocusForOwner", "onMoveFocusInterop", "onClearFocusForOwner", "onFocusRectInterop", "Landroidx/compose/ui/unit/LayoutDirection;", "onLayoutDirection", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "s", "()V", "Landroidx/compose/ui/node/DelegatableNode;", "Landroidx/compose/ui/Modifier$Node;", "t", "(Landroidx/compose/ui/node/DelegatableNode;)Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/input/key/KeyEvent;", "keyEvent", "v", "(Landroid/view/KeyEvent;)Z", "f", "(Landroidx/compose/ui/focus/FocusDirection;Landroidx/compose/ui/geometry/Rect;)Z", "u", "(ILandroidx/compose/ui/geometry/Rect;)Z", "o", "force", TtmlNode.TAG_P, "(Z)V", "refreshFocusEvents", "clearOwnerFocus", "e", "(ZZZI)Z", "i", "(I)Z", "focusedRect", "Landroidx/compose/ui/focus/FocusTargetNode;", "onFound", "g", "(ILandroidx/compose/ui/geometry/Rect;Lkotlin/jvm/functions/Function1;)Ljava/lang/Boolean;", "onFocusedItem", CampaignEx.JSON_KEY_AD_K, "(Landroid/view/KeyEvent;Lkotlin/jvm/functions/Function0;)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/ui/input/rotary/RotaryScrollEvent;", NotificationCompat.CATEGORY_EVENT, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/ui/input/rotary/RotaryScrollEvent;)Z", "node", "j", "(Landroidx/compose/ui/focus/FocusTargetNode;)V", "Landroidx/compose/ui/focus/FocusEventModifierNode;", "h", "(Landroidx/compose/ui/focus/FocusEventModifierNode;)V", "Landroidx/compose/ui/focus/FocusPropertiesModifierNode;", "m", "(Landroidx/compose/ui/focus/FocusPropertiesModifierNode;)V", C13832nb.f102296q, "()Landroidx/compose/ui/geometry/Rect;", "a", "Lkotlin/jvm/functions/Function2;", "Lkotlin/jvm/functions/Function1;", "c", "Lkotlin/jvm/functions/Function0;", "Landroidx/compose/ui/focus/FocusTargetNode;", "r", "()Landroidx/compose/ui/focus/FocusTargetNode;", "setRootFocusNode$ui_release", "rootFocusNode", "Landroidx/compose/ui/focus/FocusInvalidationManager;", "Landroidx/compose/ui/focus/FocusInvalidationManager;", "focusInvalidationManager", "Landroidx/compose/ui/focus/FocusTransactionManager;", "Landroidx/compose/ui/focus/FocusTransactionManager;", "()Landroidx/compose/ui/focus/FocusTransactionManager;", "focusTransactionManager", "Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/Modifier;", "()Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/collection/MutableLongSet;", "Landroidx/collection/MutableLongSet;", "keysCurrentlyDown", "Landroidx/compose/ui/focus/FocusState;", "l", "()Landroidx/compose/ui/focus/FocusState;", "rootState", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class FocusOwnerImpl implements FocusOwner {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Function2 onRequestFocusForOwner;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Function1 onMoveFocusInterop;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Function0 onClearFocusForOwner;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Function0 onFocusRectInterop;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Function0 onLayoutDirection;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final FocusInvalidationManager focusInvalidationManager;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private MutableLongSet keysCurrentlyDown;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private FocusTargetNode rootFocusNode = new FocusTargetNode();

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final FocusTransactionManager focusTransactionManager = new FocusTransactionManager();

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final Modifier modifier = FocusPropertiesKt.m17299a(Modifier.INSTANCE, new Function1<FocusProperties, Unit>() { // from class: androidx.compose.ui.focus.FocusOwnerImpl$modifier$1
        /* JADX INFO: renamed from: b */
        public final void m17265b(FocusProperties focusProperties) {
            focusProperties.mo17275e(false);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m17265b((FocusProperties) obj);
            return Unit.f175455a;
        }
    }).mo2732j0(new ModifierNodeElement<FocusTargetNode>() { // from class: androidx.compose.ui.focus.FocusOwnerImpl$modifier$2
        @Override // androidx.compose.p005ui.node.ModifierNodeElement
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public FocusTargetNode mo2836a() {
            return this.f26286b.getRootFocusNode();
        }

        @Override // androidx.compose.p005ui.node.ModifierNodeElement
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo2837b(FocusTargetNode node) {
        }

        public boolean equals(Object other) {
            return other == this;
        }

        public int hashCode() {
            return this.f26286b.getRootFocusNode().hashCode();
        }
    });

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f26280a;

        static {
            int[] iArr = new int[CustomDestinationResult.values().length];
            try {
                iArr[CustomDestinationResult.Redirected.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CustomDestinationResult.Cancelled.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CustomDestinationResult.RedirectCancelled.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CustomDestinationResult.None.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f26280a = iArr;
        }
    }

    public FocusOwnerImpl(Function1 function1, Function2 function2, Function1 function3, Function0 function0, Function0 function4, Function0 function5) {
        this.onRequestFocusForOwner = function2;
        this.onMoveFocusInterop = function3;
        this.onClearFocusForOwner = function0;
        this.onFocusRectInterop = function4;
        this.onLayoutDirection = function5;
        this.focusInvalidationManager = new FocusInvalidationManager(function1, new FocusOwnerImpl$focusInvalidationManager$1(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public final void m17258s() {
        if (this.rootFocusNode.m17351y2() == FocusStateImpl.Inactive) {
            this.onClearFocusForOwner.invoke();
        }
    }

    /* JADX INFO: renamed from: t */
    private final Modifier.Node m17259t(DelegatableNode delegatableNode) {
        int iM20631a = NodeKind.m20631a(1024) | NodeKind.m20631a(Segment.SIZE);
        if (!delegatableNode.getNode().getIsAttached()) {
            InlineClassHelperKt.m19569b("visitLocalDescendants called on an unattached node");
        }
        Modifier.Node node = delegatableNode.getNode();
        Modifier.Node node2 = null;
        if ((node.getAggregateChildKindSet() & iM20631a) != 0) {
            for (Modifier.Node child = node.getChild(); child != null; child = child.getChild()) {
                if ((child.getKindSet() & iM20631a) != 0) {
                    if ((NodeKind.m20631a(1024) & child.getKindSet()) != 0) {
                        return node2;
                    }
                    node2 = child;
                }
            }
        }
        return node2;
    }

    /* JADX INFO: renamed from: v */
    private final boolean m17260v(KeyEvent keyEvent) {
        long jM19205a = KeyEvent_androidKt.m19205a(keyEvent);
        int iM19206b = KeyEvent_androidKt.m19206b(keyEvent);
        KeyEventType.Companion companion = KeyEventType.INSTANCE;
        if (KeyEventType.m19198f(iM19206b, companion.m19202a())) {
            MutableLongSet mutableLongSet = this.keysCurrentlyDown;
            if (mutableLongSet == null) {
                mutableLongSet = new MutableLongSet(3);
                this.keysCurrentlyDown = mutableLongSet;
            }
            mutableLongSet.m2454l(jM19205a);
        } else if (KeyEventType.m19198f(iM19206b, companion.m19203b())) {
            MutableLongSet mutableLongSet2 = this.keysCurrentlyDown;
            if (mutableLongSet2 == null || !mutableLongSet2.m2323a(jM19205a)) {
                return false;
            }
            MutableLongSet mutableLongSet3 = this.keysCurrentlyDown;
            if (mutableLongSet3 != null) {
                mutableLongSet3.m2455m(jM19205a);
            }
        }
        return true;
    }

    @Override // androidx.compose.p005ui.focus.FocusOwner
    /* JADX INFO: renamed from: a, reason: from getter */
    public FocusTransactionManager getFocusTransactionManager() {
        return this.focusTransactionManager;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v21, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v26 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r1v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r1v24, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v4, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r1v42 */
    /* JADX WARN: Type inference failed for: r1v43 */
    /* JADX WARN: Type inference failed for: r1v44 */
    /* JADX WARN: Type inference failed for: r1v45 */
    /* JADX WARN: Type inference failed for: r1v5, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r1v6, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r1v7, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r9v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    @Override // androidx.compose.p005ui.focus.FocusOwner
    /* JADX INFO: renamed from: b */
    public boolean mo17243b(KeyEvent keyEvent) {
        SoftKeyboardInterceptionModifierNode softKeyboardInterceptionModifierNode;
        int size;
        NodeChain nodes;
        ?? M19990g;
        NodeChain nodes2;
        if (this.focusInvalidationManager.m17230b()) {
            throw new IllegalStateException("Dispatching intercepted soft keyboard event while focus system is invalidated.");
        }
        FocusTargetNode focusTargetNodeM17384b = FocusTraversalKt.m17384b(this.rootFocusNode);
        if (focusTargetNodeM17384b != null) {
            int iM20631a = NodeKind.m20631a(131072);
            if (!focusTargetNodeM17384b.getNode().getIsAttached()) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            Modifier.Node node = focusTargetNodeM17384b.getNode();
            LayoutNode layoutNodeM19996m = DelegatableNodeKt.m19996m(focusTargetNodeM17384b);
            loop0: while (true) {
                if (layoutNodeM19996m == null) {
                    M19990g = 0;
                    break;
                }
                if ((layoutNodeM19996m.getNodes().getHead().getAggregateChildKindSet() & iM20631a) != 0) {
                    while (node != null) {
                        if ((node.getKindSet() & iM20631a) != 0) {
                            ?? mutableVector = 0;
                            M19990g = node;
                            while (M19990g != 0) {
                                if (M19990g instanceof SoftKeyboardInterceptionModifierNode) {
                                    break loop0;
                                }
                                if ((M19990g.getKindSet() & iM20631a) != 0 && (M19990g instanceof DelegatingNode)) {
                                    Modifier.Node delegate = ((DelegatingNode) M19990g).getDelegate();
                                    int i3 = 0;
                                    M19990g = M19990g;
                                    mutableVector = mutableVector;
                                    while (delegate != null) {
                                        if ((delegate.getKindSet() & iM20631a) != 0) {
                                            i3++;
                                            mutableVector = mutableVector;
                                            if (i3 == 1) {
                                                M19990g = delegate;
                                            } else {
                                                if (mutableVector == 0) {
                                                    mutableVector = new MutableVector(new Modifier.Node[16], 0);
                                                }
                                                if (M19990g != 0) {
                                                    mutableVector.m16059b(M19990g);
                                                    M19990g = 0;
                                                }
                                                mutableVector.m16059b(delegate);
                                            }
                                        }
                                        delegate = delegate.getChild();
                                        M19990g = M19990g;
                                        mutableVector = mutableVector;
                                    }
                                    if (i3 == 1) {
                                    }
                                }
                                M19990g = DelegatableNodeKt.m19990g(mutableVector);
                            }
                        }
                        node = node.getParent();
                    }
                }
                layoutNodeM19996m = layoutNodeM19996m.m20224p0();
                node = (layoutNodeM19996m == null || (nodes2 = layoutNodeM19996m.getNodes()) == null) ? null : nodes2.getTail();
            }
            softKeyboardInterceptionModifierNode = (SoftKeyboardInterceptionModifierNode) M19990g;
        } else {
            softKeyboardInterceptionModifierNode = null;
        }
        if (softKeyboardInterceptionModifierNode != null) {
            int iM20631a2 = NodeKind.m20631a(131072);
            if (!softKeyboardInterceptionModifierNode.getNode().getIsAttached()) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            Modifier.Node parent = softKeyboardInterceptionModifierNode.getNode().getParent();
            LayoutNode layoutNodeM19996m2 = DelegatableNodeKt.m19996m(softKeyboardInterceptionModifierNode);
            ArrayList arrayList = null;
            while (layoutNodeM19996m2 != null) {
                if ((layoutNodeM19996m2.getNodes().getHead().getAggregateChildKindSet() & iM20631a2) != 0) {
                    while (parent != null) {
                        if ((parent.getKindSet() & iM20631a2) != 0) {
                            Modifier.Node nodeM19990g = parent;
                            MutableVector mutableVector2 = null;
                            while (nodeM19990g != null) {
                                if (nodeM19990g instanceof SoftKeyboardInterceptionModifierNode) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(nodeM19990g);
                                } else if ((nodeM19990g.getKindSet() & iM20631a2) != 0 && (nodeM19990g instanceof DelegatingNode)) {
                                    int i4 = 0;
                                    for (Modifier.Node delegate2 = ((DelegatingNode) nodeM19990g).getDelegate(); delegate2 != null; delegate2 = delegate2.getChild()) {
                                        if ((delegate2.getKindSet() & iM20631a2) != 0) {
                                            i4++;
                                            if (i4 == 1) {
                                                nodeM19990g = delegate2;
                                            } else {
                                                if (mutableVector2 == null) {
                                                    mutableVector2 = new MutableVector(new Modifier.Node[16], 0);
                                                }
                                                if (nodeM19990g != null) {
                                                    mutableVector2.m16059b(nodeM19990g);
                                                    nodeM19990g = null;
                                                }
                                                mutableVector2.m16059b(delegate2);
                                            }
                                        }
                                    }
                                    if (i4 == 1) {
                                    }
                                }
                                nodeM19990g = DelegatableNodeKt.m19990g(mutableVector2);
                            }
                        }
                        parent = parent.getParent();
                    }
                }
                layoutNodeM19996m2 = layoutNodeM19996m2.m20224p0();
                parent = (layoutNodeM19996m2 == null || (nodes = layoutNodeM19996m2.getNodes()) == null) ? null : nodes.getTail();
            }
            if (arrayList != null && (size = arrayList.size() - 1) >= 0) {
                while (true) {
                    int i5 = size - 1;
                    if (((SoftKeyboardInterceptionModifierNode) arrayList.get(size)).mo19152P(keyEvent)) {
                        return true;
                    }
                    if (i5 < 0) {
                        break;
                    }
                    size = i5;
                }
            }
            ?? node2 = softKeyboardInterceptionModifierNode.getNode();
            ?? mutableVector3 = 0;
            while (node2 != 0) {
                if (node2 instanceof SoftKeyboardInterceptionModifierNode) {
                    if (((SoftKeyboardInterceptionModifierNode) node2).mo19152P(keyEvent)) {
                        return true;
                    }
                } else if ((node2.getKindSet() & iM20631a2) != 0 && (node2 instanceof DelegatingNode)) {
                    Modifier.Node delegate3 = ((DelegatingNode) node2).getDelegate();
                    int i6 = 0;
                    node2 = node2;
                    mutableVector3 = mutableVector3;
                    while (delegate3 != null) {
                        if ((delegate3.getKindSet() & iM20631a2) != 0) {
                            i6++;
                            mutableVector3 = mutableVector3;
                            if (i6 == 1) {
                                node2 = delegate3;
                            } else {
                                if (mutableVector3 == 0) {
                                    mutableVector3 = new MutableVector(new Modifier.Node[16], 0);
                                }
                                if (node2 != 0) {
                                    mutableVector3.m16059b(node2);
                                    node2 = 0;
                                }
                                mutableVector3.m16059b(delegate3);
                            }
                        }
                        delegate3 = delegate3.getChild();
                        node2 = node2;
                        mutableVector3 = mutableVector3;
                    }
                    if (i6 == 1) {
                    }
                }
                node2 = DelegatableNodeKt.m19990g(mutableVector3);
            }
            ?? node3 = softKeyboardInterceptionModifierNode.getNode();
            ?? mutableVector4 = 0;
            while (node3 != 0) {
                if (node3 instanceof SoftKeyboardInterceptionModifierNode) {
                    if (((SoftKeyboardInterceptionModifierNode) node3).mo19153a0(keyEvent)) {
                        return true;
                    }
                } else if ((node3.getKindSet() & iM20631a2) != 0 && (node3 instanceof DelegatingNode)) {
                    Modifier.Node delegate4 = ((DelegatingNode) node3).getDelegate();
                    int i7 = 0;
                    node3 = node3;
                    mutableVector4 = mutableVector4;
                    while (delegate4 != null) {
                        if ((delegate4.getKindSet() & iM20631a2) != 0) {
                            i7++;
                            mutableVector4 = mutableVector4;
                            if (i7 == 1) {
                                node3 = delegate4;
                            } else {
                                if (mutableVector4 == 0) {
                                    mutableVector4 = new MutableVector(new Modifier.Node[16], 0);
                                }
                                if (node3 != 0) {
                                    mutableVector4.m16059b(node3);
                                    node3 = 0;
                                }
                                mutableVector4.m16059b(delegate4);
                            }
                        }
                        delegate4 = delegate4.getChild();
                        node3 = node3;
                        mutableVector4 = mutableVector4;
                    }
                    if (i7 == 1) {
                    }
                }
                node3 = DelegatableNodeKt.m19990g(mutableVector4);
            }
            if (arrayList != null) {
                int size2 = arrayList.size();
                for (int i8 = 0; i8 < size2; i8++) {
                    if (((SoftKeyboardInterceptionModifierNode) arrayList.get(i8)).mo19153a0(keyEvent)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // androidx.compose.p005ui.focus.FocusOwner
    /* JADX INFO: renamed from: c, reason: from getter */
    public Modifier getModifier() {
        return this.modifier;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v21, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v26 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r1v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r1v24, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v4, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r1v42 */
    /* JADX WARN: Type inference failed for: r1v43 */
    /* JADX WARN: Type inference failed for: r1v44 */
    /* JADX WARN: Type inference failed for: r1v45 */
    /* JADX WARN: Type inference failed for: r1v5, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r1v6, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r1v7, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r9v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    @Override // androidx.compose.p005ui.focus.FocusOwner
    /* JADX INFO: renamed from: d */
    public boolean mo17245d(RotaryScrollEvent event) {
        RotaryInputModifierNode rotaryInputModifierNode;
        int size;
        NodeChain nodes;
        ?? M19990g;
        NodeChain nodes2;
        if (this.focusInvalidationManager.m17230b()) {
            throw new IllegalStateException("Dispatching rotary event while focus system is invalidated.");
        }
        FocusTargetNode focusTargetNodeM17384b = FocusTraversalKt.m17384b(this.rootFocusNode);
        if (focusTargetNodeM17384b != null) {
            int iM20631a = NodeKind.m20631a(Http2.INITIAL_MAX_FRAME_SIZE);
            if (!focusTargetNodeM17384b.getNode().getIsAttached()) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            Modifier.Node node = focusTargetNodeM17384b.getNode();
            LayoutNode layoutNodeM19996m = DelegatableNodeKt.m19996m(focusTargetNodeM17384b);
            loop0: while (true) {
                if (layoutNodeM19996m == null) {
                    M19990g = 0;
                    break;
                }
                if ((layoutNodeM19996m.getNodes().getHead().getAggregateChildKindSet() & iM20631a) != 0) {
                    while (node != null) {
                        if ((node.getKindSet() & iM20631a) != 0) {
                            ?? mutableVector = 0;
                            M19990g = node;
                            while (M19990g != 0) {
                                if (M19990g instanceof RotaryInputModifierNode) {
                                    break loop0;
                                }
                                if ((M19990g.getKindSet() & iM20631a) != 0 && (M19990g instanceof DelegatingNode)) {
                                    Modifier.Node delegate = ((DelegatingNode) M19990g).getDelegate();
                                    int i3 = 0;
                                    M19990g = M19990g;
                                    mutableVector = mutableVector;
                                    while (delegate != null) {
                                        if ((delegate.getKindSet() & iM20631a) != 0) {
                                            i3++;
                                            mutableVector = mutableVector;
                                            if (i3 == 1) {
                                                M19990g = delegate;
                                            } else {
                                                if (mutableVector == 0) {
                                                    mutableVector = new MutableVector(new Modifier.Node[16], 0);
                                                }
                                                if (M19990g != 0) {
                                                    mutableVector.m16059b(M19990g);
                                                    M19990g = 0;
                                                }
                                                mutableVector.m16059b(delegate);
                                            }
                                        }
                                        delegate = delegate.getChild();
                                        M19990g = M19990g;
                                        mutableVector = mutableVector;
                                    }
                                    if (i3 == 1) {
                                    }
                                }
                                M19990g = DelegatableNodeKt.m19990g(mutableVector);
                            }
                        }
                        node = node.getParent();
                    }
                }
                layoutNodeM19996m = layoutNodeM19996m.m20224p0();
                node = (layoutNodeM19996m == null || (nodes2 = layoutNodeM19996m.getNodes()) == null) ? null : nodes2.getTail();
            }
            rotaryInputModifierNode = (RotaryInputModifierNode) M19990g;
        } else {
            rotaryInputModifierNode = null;
        }
        if (rotaryInputModifierNode != null) {
            int iM20631a2 = NodeKind.m20631a(Http2.INITIAL_MAX_FRAME_SIZE);
            if (!rotaryInputModifierNode.getNode().getIsAttached()) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            Modifier.Node parent = rotaryInputModifierNode.getNode().getParent();
            LayoutNode layoutNodeM19996m2 = DelegatableNodeKt.m19996m(rotaryInputModifierNode);
            ArrayList arrayList = null;
            while (layoutNodeM19996m2 != null) {
                if ((layoutNodeM19996m2.getNodes().getHead().getAggregateChildKindSet() & iM20631a2) != 0) {
                    while (parent != null) {
                        if ((parent.getKindSet() & iM20631a2) != 0) {
                            Modifier.Node nodeM19990g = parent;
                            MutableVector mutableVector2 = null;
                            while (nodeM19990g != null) {
                                if (nodeM19990g instanceof RotaryInputModifierNode) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(nodeM19990g);
                                } else if ((nodeM19990g.getKindSet() & iM20631a2) != 0 && (nodeM19990g instanceof DelegatingNode)) {
                                    int i4 = 0;
                                    for (Modifier.Node delegate2 = ((DelegatingNode) nodeM19990g).getDelegate(); delegate2 != null; delegate2 = delegate2.getChild()) {
                                        if ((delegate2.getKindSet() & iM20631a2) != 0) {
                                            i4++;
                                            if (i4 == 1) {
                                                nodeM19990g = delegate2;
                                            } else {
                                                if (mutableVector2 == null) {
                                                    mutableVector2 = new MutableVector(new Modifier.Node[16], 0);
                                                }
                                                if (nodeM19990g != null) {
                                                    mutableVector2.m16059b(nodeM19990g);
                                                    nodeM19990g = null;
                                                }
                                                mutableVector2.m16059b(delegate2);
                                            }
                                        }
                                    }
                                    if (i4 == 1) {
                                    }
                                }
                                nodeM19990g = DelegatableNodeKt.m19990g(mutableVector2);
                            }
                        }
                        parent = parent.getParent();
                    }
                }
                layoutNodeM19996m2 = layoutNodeM19996m2.m20224p0();
                parent = (layoutNodeM19996m2 == null || (nodes = layoutNodeM19996m2.getNodes()) == null) ? null : nodes.getTail();
            }
            if (arrayList != null && (size = arrayList.size() - 1) >= 0) {
                while (true) {
                    int i5 = size - 1;
                    if (((RotaryInputModifierNode) arrayList.get(size)).mo19564Q0(event)) {
                        return true;
                    }
                    if (i5 < 0) {
                        break;
                    }
                    size = i5;
                }
            }
            ?? node2 = rotaryInputModifierNode.getNode();
            ?? mutableVector3 = 0;
            while (node2 != 0) {
                if (node2 instanceof RotaryInputModifierNode) {
                    if (((RotaryInputModifierNode) node2).mo19564Q0(event)) {
                        return true;
                    }
                } else if ((node2.getKindSet() & iM20631a2) != 0 && (node2 instanceof DelegatingNode)) {
                    Modifier.Node delegate3 = ((DelegatingNode) node2).getDelegate();
                    int i6 = 0;
                    node2 = node2;
                    mutableVector3 = mutableVector3;
                    while (delegate3 != null) {
                        if ((delegate3.getKindSet() & iM20631a2) != 0) {
                            i6++;
                            mutableVector3 = mutableVector3;
                            if (i6 == 1) {
                                node2 = delegate3;
                            } else {
                                if (mutableVector3 == 0) {
                                    mutableVector3 = new MutableVector(new Modifier.Node[16], 0);
                                }
                                if (node2 != 0) {
                                    mutableVector3.m16059b(node2);
                                    node2 = 0;
                                }
                                mutableVector3.m16059b(delegate3);
                            }
                        }
                        delegate3 = delegate3.getChild();
                        node2 = node2;
                        mutableVector3 = mutableVector3;
                    }
                    if (i6 == 1) {
                    }
                }
                node2 = DelegatableNodeKt.m19990g(mutableVector3);
            }
            ?? node3 = rotaryInputModifierNode.getNode();
            ?? mutableVector4 = 0;
            while (node3 != 0) {
                if (node3 instanceof RotaryInputModifierNode) {
                    if (((RotaryInputModifierNode) node3).mo19565v1(event)) {
                        return true;
                    }
                } else if ((node3.getKindSet() & iM20631a2) != 0 && (node3 instanceof DelegatingNode)) {
                    Modifier.Node delegate4 = ((DelegatingNode) node3).getDelegate();
                    int i7 = 0;
                    node3 = node3;
                    mutableVector4 = mutableVector4;
                    while (delegate4 != null) {
                        if ((delegate4.getKindSet() & iM20631a2) != 0) {
                            i7++;
                            mutableVector4 = mutableVector4;
                            if (i7 == 1) {
                                node3 = delegate4;
                            } else {
                                if (mutableVector4 == 0) {
                                    mutableVector4 = new MutableVector(new Modifier.Node[16], 0);
                                }
                                if (node3 != 0) {
                                    mutableVector4.m16059b(node3);
                                    node3 = 0;
                                }
                                mutableVector4.m16059b(delegate4);
                            }
                        }
                        delegate4 = delegate4.getChild();
                        node3 = node3;
                        mutableVector4 = mutableVector4;
                    }
                    if (i7 == 1) {
                    }
                }
                node3 = DelegatableNodeKt.m19990g(mutableVector4);
            }
            if (arrayList != null) {
                int size2 = arrayList.size();
                for (int i8 = 0; i8 < size2; i8++) {
                    if (((RotaryInputModifierNode) arrayList.get(i8)).mo19565v1(event)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // androidx.compose.p005ui.focus.FocusOwner
    /* JADX INFO: renamed from: e */
    public boolean mo17246e(boolean force, boolean refreshFocusEvents, boolean clearOwnerFocus, int focusDirection) {
        boolean zM17371c;
        FocusTransactionManager focusTransactionManager = getFocusTransactionManager();
        FocusOwnerImpl$clearFocus$clearedFocusSuccessfully$1 focusOwnerImpl$clearFocus$clearedFocusSuccessfully$1 = new Function0<Unit>() { // from class: androidx.compose.ui.focus.FocusOwnerImpl$clearFocus$clearedFocusSuccessfully$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168238invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168238invoke() {
            }
        };
        try {
            if (focusTransactionManager.ongoingTransaction) {
                focusTransactionManager.m17365g();
            }
            focusTransactionManager.m17364f();
            if (focusOwnerImpl$clearFocus$clearedFocusSuccessfully$1 != null) {
                focusTransactionManager.cancellationListener.m16059b(focusOwnerImpl$clearFocus$clearedFocusSuccessfully$1);
            }
            if (!force) {
                int i3 = WhenMappings.f26280a[FocusTransactionsKt.m17373e(this.rootFocusNode, focusDirection).ordinal()];
                zM17371c = (i3 == 1 || i3 == 2 || i3 == 3) ? false : FocusTransactionsKt.m17371c(this.rootFocusNode, force, refreshFocusEvents);
            }
            focusTransactionManager.m17366h();
            if (zM17371c && clearOwnerFocus) {
                this.onClearFocusForOwner.invoke();
            }
            return zM17371c;
        } catch (Throwable th) {
            focusTransactionManager.m17366h();
            throw th;
        }
    }

    @Override // androidx.compose.p005ui.focus.FocusOwner
    /* JADX INFO: renamed from: f */
    public boolean mo17247f(FocusDirection focusDirection, Rect previouslyFocusedRect) {
        return ((Boolean) this.onRequestFocusForOwner.invoke(focusDirection, previouslyFocusedRect)).booleanValue();
    }

    @Override // androidx.compose.p005ui.focus.FocusOwner
    /* JADX INFO: renamed from: g */
    public Boolean mo17248g(int focusDirection, Rect focusedRect, final Function1 onFound) {
        final FocusTargetNode focusTargetNodeM17384b = FocusTraversalKt.m17384b(this.rootFocusNode);
        if (focusTargetNodeM17384b != null) {
            FocusRequester focusRequesterM17383a = FocusTraversalKt.m17383a(focusTargetNodeM17384b, focusDirection, (LayoutDirection) this.onLayoutDirection.invoke());
            FocusRequester.Companion companion = FocusRequester.INSTANCE;
            if (Intrinsics.m151739e(focusRequesterM17383a, companion.m17308a())) {
                return null;
            }
            if (!Intrinsics.m151739e(focusRequesterM17383a, companion.m17309b())) {
                return Boolean.valueOf(focusRequesterM17383a.m17304c(onFound));
            }
        } else {
            focusTargetNodeM17384b = null;
        }
        return FocusTraversalKt.m17387e(this.rootFocusNode, focusDirection, (LayoutDirection) this.onLayoutDirection.invoke(), focusedRect, new Function1<FocusTargetNode, Boolean>() { // from class: androidx.compose.ui.focus.FocusOwnerImpl$focusSearch$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(FocusTargetNode focusTargetNode) {
                boolean zBooleanValue;
                if (Intrinsics.m151739e(focusTargetNode, focusTargetNodeM17384b)) {
                    zBooleanValue = false;
                } else {
                    if (Intrinsics.m151739e(focusTargetNode, this.getRootFocusNode())) {
                        throw new IllegalStateException("Focus search landed at the root.");
                    }
                    zBooleanValue = ((Boolean) onFound.invoke(focusTargetNode)).booleanValue();
                }
                return Boolean.valueOf(zBooleanValue);
            }
        });
    }

    @Override // androidx.compose.p005ui.focus.FocusOwner
    /* JADX INFO: renamed from: h */
    public void mo17249h(FocusEventModifierNode node) {
        this.focusInvalidationManager.m17231e(node);
    }

    @Override // androidx.compose.p005ui.focus.FocusManager
    /* JADX INFO: renamed from: i */
    public boolean mo17235i(final int focusDirection) {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.f175969b = Boolean.FALSE;
        Boolean boolMo17248g = mo17248g(focusDirection, (Rect) this.onFocusRectInterop.invoke(), new Function1<FocusTargetNode, Boolean>() { // from class: androidx.compose.ui.focus.FocusOwnerImpl$moveFocus$focusSearchSuccess$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(FocusTargetNode focusTargetNode) {
                objectRef.f175969b = FocusTransactionsKt.m17379k(focusTargetNode, focusDirection);
                Boolean bool = (Boolean) objectRef.f175969b;
                return Boolean.valueOf(bool != null ? bool.booleanValue() : false);
            }
        });
        if (boolMo17248g == null || objectRef.f175969b == null) {
            return false;
        }
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.m151739e(boolMo17248g, bool) && Intrinsics.m151739e(objectRef.f175969b, bool)) {
            return true;
        }
        if (FocusOwnerImplKt.m17270a(focusDirection)) {
            return mo17246e(false, true, false, focusDirection) && m17262u(focusDirection, null);
        }
        return ((Boolean) this.onMoveFocusInterop.invoke(FocusDirection.m17198i(focusDirection))).booleanValue();
    }

    @Override // androidx.compose.p005ui.focus.FocusOwner
    /* JADX INFO: renamed from: j */
    public void mo17250j(FocusTargetNode node) {
        this.focusInvalidationManager.m17233g(node);
    }

    /* JADX WARN: Code duplicated, block: B:103:0x016a  */
    /* JADX WARN: Code duplicated, block: B:104:0x016f  */
    /* JADX WARN: Code duplicated, block: B:228:0x030d  */
    /* JADX WARN: Code duplicated, block: B:304:0x0166 A[EDGE_INSN: B:304:0x0166->B:101:0x0166 BREAK  A[LOOP:14: B:62:0x00ea->B:309:0x00ea, LOOP_LABEL: LOOP:14: B:62:0x00ea->B:309:0x00ea], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:307:0x0165 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:313:0x014d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:61:0x00de  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:65:0x00fb A[ADDED_TO_REGION, LOOP:15: B:65:0x00fb->B:93:0x014d, LOOP_START, PHI: r10
      0x00fb: PHI (r10v9 androidx.compose.ui.Modifier$Node) = (r10v4 androidx.compose.ui.Modifier$Node), (r10v10 androidx.compose.ui.Modifier$Node) binds: [B:64:0x00f9, B:93:0x014d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:66:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:68:0x0104  */
    /* JADX WARN: Code duplicated, block: B:70:0x0108  */
    /* JADX WARN: Code duplicated, block: B:73:0x010d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r11v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v27 */
    /* JADX WARN: Type inference failed for: r11v28, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r11v29 */
    /* JADX WARN: Type inference failed for: r11v30, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r11v31, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v32 */
    /* JADX WARN: Type inference failed for: r11v33 */
    /* JADX WARN: Type inference failed for: r11v34 */
    /* JADX WARN: Type inference failed for: r11v35 */
    /* JADX WARN: Type inference failed for: r11v44 */
    /* JADX WARN: Type inference failed for: r11v64 */
    /* JADX WARN: Type inference failed for: r11v65 */
    /* JADX WARN: Type inference failed for: r11v66 */
    /* JADX WARN: Type inference failed for: r11v67 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v14, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r12v31 */
    /* JADX WARN: Type inference failed for: r12v32 */
    /* JADX WARN: Type inference failed for: r12v33 */
    /* JADX WARN: Type inference failed for: r12v34 */
    /* JADX WARN: Type inference failed for: r12v35 */
    /* JADX WARN: Type inference failed for: r12v36 */
    /* JADX WARN: Type inference failed for: r12v37 */
    /* JADX WARN: Type inference failed for: r12v38 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r5v10, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r5v18, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r5v27, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v4, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r5v46 */
    /* JADX WARN: Type inference failed for: r5v47 */
    /* JADX WARN: Type inference failed for: r5v48 */
    /* JADX WARN: Type inference failed for: r5v49 */
    /* JADX WARN: Type inference failed for: r5v5, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r5v9, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v22, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r6v26 */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v28 */
    /* JADX WARN: Type inference failed for: r6v29 */
    /* JADX WARN: Type inference failed for: r6v30 */
    /* JADX WARN: Type inference failed for: r6v31 */
    /* JADX WARN: Type inference failed for: r6v32 */
    /* JADX WARN: Type inference failed for: r6v33 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r9v10 */
    @Override // androidx.compose.p005ui.focus.FocusOwner
    /* JADX INFO: renamed from: k */
    public boolean mo17251k(KeyEvent keyEvent, Function0 onFocusedItem) {
        FocusTargetNode focusTargetNode;
        int iM20631a;
        Modifier.Node parent;
        LayoutNode layoutNodeM19996m;
        ?? M19990g;
        KeyInputModifierNode keyInputModifierNode;
        Modifier.Node node;
        NodeChain nodes;
        ?? mutableVector;
        ?? M19990g2;
        NodeChain nodes2;
        NodeChain nodes3;
        if (this.focusInvalidationManager.m17230b()) {
            throw new IllegalStateException("Dispatching key event while focus system is invalidated.");
        }
        if (!m17260v(keyEvent)) {
            return false;
        }
        FocusTargetNode focusTargetNodeM17384b = FocusTraversalKt.m17384b(this.rootFocusNode);
        if (focusTargetNodeM17384b == null || (node = m17259t(focusTargetNodeM17384b)) == null) {
            if (focusTargetNodeM17384b != null) {
                int iM20631a2 = NodeKind.m20631a(Segment.SIZE);
                if (!focusTargetNodeM17384b.getNode().getIsAttached()) {
                    throw new IllegalStateException("visitAncestors called on an unattached node");
                }
                Modifier.Node node2 = focusTargetNodeM17384b.getNode();
                LayoutNode layoutNodeM19996m2 = DelegatableNodeKt.m19996m(focusTargetNodeM17384b);
                loop10: while (true) {
                    if (layoutNodeM19996m2 == null) {
                        M19990g2 = 0;
                        break;
                    }
                    if ((layoutNodeM19996m2.getNodes().getHead().getAggregateChildKindSet() & iM20631a2) != 0) {
                        while (node2 != null) {
                            if ((node2.getKindSet() & iM20631a2) != 0) {
                                ?? mutableVector2 = 0;
                                M19990g2 = node2;
                                while (M19990g2 != 0) {
                                    if (M19990g2 instanceof KeyInputModifierNode) {
                                        break loop10;
                                    }
                                    if ((M19990g2.getKindSet() & iM20631a2) != 0 && (M19990g2 instanceof DelegatingNode)) {
                                        Modifier.Node delegate = ((DelegatingNode) M19990g2).getDelegate();
                                        int i3 = 0;
                                        M19990g2 = M19990g2;
                                        mutableVector2 = mutableVector2;
                                        while (delegate != null) {
                                            if ((delegate.getKindSet() & iM20631a2) != 0) {
                                                i3++;
                                                mutableVector2 = mutableVector2;
                                                if (i3 == 1) {
                                                    M19990g2 = delegate;
                                                } else {
                                                    if (mutableVector2 == 0) {
                                                        mutableVector2 = new MutableVector(new Modifier.Node[16], 0);
                                                    }
                                                    if (M19990g2 != 0) {
                                                        mutableVector2.m16059b(M19990g2);
                                                        M19990g2 = 0;
                                                    }
                                                    mutableVector2.m16059b(delegate);
                                                }
                                            }
                                            delegate = delegate.getChild();
                                            M19990g2 = M19990g2;
                                            mutableVector2 = mutableVector2;
                                        }
                                        if (i3 == 1) {
                                        }
                                    }
                                    M19990g2 = DelegatableNodeKt.m19990g(mutableVector2);
                                }
                            }
                            node2 = node2.getParent();
                        }
                    }
                    layoutNodeM19996m2 = layoutNodeM19996m2.m20224p0();
                    node2 = (layoutNodeM19996m2 == null || (nodes2 = layoutNodeM19996m2.getNodes()) == null) ? null : nodes2.getTail();
                }
                KeyInputModifierNode keyInputModifierNode2 = (KeyInputModifierNode) M19990g2;
                if (keyInputModifierNode2 != null) {
                    node = keyInputModifierNode2.getNode();
                } else {
                    focusTargetNode = this.rootFocusNode;
                    iM20631a = NodeKind.m20631a(Segment.SIZE);
                    if (focusTargetNode.getNode().getIsAttached()) {
                        throw new IllegalStateException("visitAncestors called on an unattached node");
                    }
                    parent = focusTargetNode.getNode().getParent();
                    layoutNodeM19996m = DelegatableNodeKt.m19996m(focusTargetNode);
                    loop14: while (true) {
                        if (layoutNodeM19996m != null) {
                            M19990g = 0;
                            break;
                        }
                        if ((layoutNodeM19996m.getNodes().getHead().getAggregateChildKindSet() & iM20631a) != 0) {
                            while (parent != null) {
                                if ((parent.getKindSet() & iM20631a) != 0) {
                                    mutableVector = 0;
                                    M19990g = parent;
                                    while (M19990g != 0) {
                                        if (M19990g instanceof KeyInputModifierNode) {
                                            break loop14;
                                        }
                                        if ((M19990g.getKindSet() & iM20631a) == 0 && (M19990g instanceof DelegatingNode)) {
                                            Modifier.Node delegate2 = ((DelegatingNode) M19990g).getDelegate();
                                            int i4 = 0;
                                            M19990g = M19990g;
                                            mutableVector = mutableVector;
                                            while (delegate2 != null) {
                                                if ((delegate2.getKindSet() & iM20631a) != 0) {
                                                    i4++;
                                                    mutableVector = mutableVector;
                                                    if (i4 == 1) {
                                                        M19990g = delegate2;
                                                    } else {
                                                        if (mutableVector == 0) {
                                                            mutableVector = new MutableVector(new Modifier.Node[16], 0);
                                                        }
                                                        if (M19990g != 0) {
                                                            mutableVector.m16059b(M19990g);
                                                            M19990g = 0;
                                                        }
                                                        mutableVector.m16059b(delegate2);
                                                    }
                                                }
                                                delegate2 = delegate2.getChild();
                                                M19990g = M19990g;
                                                mutableVector = mutableVector;
                                            }
                                            if (i4 == 1) {
                                            }
                                        }
                                        M19990g = DelegatableNodeKt.m19990g(mutableVector);
                                    }
                                }
                                parent = parent.getParent();
                            }
                        }
                        layoutNodeM19996m = layoutNodeM19996m.m20224p0();
                        parent = (layoutNodeM19996m != null || (nodes = layoutNodeM19996m.getNodes()) == null) ? null : nodes.getTail();
                    }
                    keyInputModifierNode = (KeyInputModifierNode) M19990g;
                    if (keyInputModifierNode != null) {
                        node = keyInputModifierNode.getNode();
                    } else {
                        node = null;
                    }
                }
            } else {
                focusTargetNode = this.rootFocusNode;
                iM20631a = NodeKind.m20631a(Segment.SIZE);
                if (focusTargetNode.getNode().getIsAttached()) {
                    throw new IllegalStateException("visitAncestors called on an unattached node");
                }
                parent = focusTargetNode.getNode().getParent();
                layoutNodeM19996m = DelegatableNodeKt.m19996m(focusTargetNode);
                loop14: while (true) {
                    if (layoutNodeM19996m != null) {
                        M19990g = 0;
                        break;
                    }
                    if ((layoutNodeM19996m.getNodes().getHead().getAggregateChildKindSet() & iM20631a) != 0) {
                        while (parent != null) {
                            if ((parent.getKindSet() & iM20631a) != 0) {
                                mutableVector = 0;
                                M19990g = parent;
                                while (M19990g != 0) {
                                    if (M19990g instanceof KeyInputModifierNode) {
                                        break loop14;
                                        break loop14;
                                    }
                                    if ((M19990g.getKindSet() & iM20631a) == 0) {
                                    }
                                    M19990g = DelegatableNodeKt.m19990g(mutableVector);
                                }
                            }
                            parent = parent.getParent();
                        }
                    }
                    layoutNodeM19996m = layoutNodeM19996m.m20224p0();
                    if (layoutNodeM19996m != null) {
                    }
                }
                keyInputModifierNode = (KeyInputModifierNode) M19990g;
                if (keyInputModifierNode != null) {
                    node = keyInputModifierNode.getNode();
                } else {
                    node = null;
                }
            }
        }
        if (node != null) {
            int iM20631a3 = NodeKind.m20631a(Segment.SIZE);
            if (!node.getNode().getIsAttached()) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            Modifier.Node parent2 = node.getNode().getParent();
            LayoutNode layoutNodeM19996m3 = DelegatableNodeKt.m19996m(node);
            ArrayList arrayList = null;
            while (layoutNodeM19996m3 != null) {
                if ((layoutNodeM19996m3.getNodes().getHead().getAggregateChildKindSet() & iM20631a3) != 0) {
                    while (parent2 != null) {
                        if ((parent2.getKindSet() & iM20631a3) != 0) {
                            Modifier.Node nodeM19990g = parent2;
                            MutableVector mutableVector3 = null;
                            while (nodeM19990g != null) {
                                if (nodeM19990g instanceof KeyInputModifierNode) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(nodeM19990g);
                                } else if ((nodeM19990g.getKindSet() & iM20631a3) != 0 && (nodeM19990g instanceof DelegatingNode)) {
                                    int i5 = 0;
                                    for (Modifier.Node delegate3 = ((DelegatingNode) nodeM19990g).getDelegate(); delegate3 != null; delegate3 = delegate3.getChild()) {
                                        if ((delegate3.getKindSet() & iM20631a3) != 0) {
                                            i5++;
                                            if (i5 == 1) {
                                                nodeM19990g = delegate3;
                                            } else {
                                                if (mutableVector3 == null) {
                                                    mutableVector3 = new MutableVector(new Modifier.Node[16], 0);
                                                }
                                                if (nodeM19990g != null) {
                                                    mutableVector3.m16059b(nodeM19990g);
                                                    nodeM19990g = null;
                                                }
                                                mutableVector3.m16059b(delegate3);
                                            }
                                        }
                                    }
                                    if (i5 == 1) {
                                    }
                                }
                                nodeM19990g = DelegatableNodeKt.m19990g(mutableVector3);
                            }
                        }
                        parent2 = parent2.getParent();
                    }
                }
                layoutNodeM19996m3 = layoutNodeM19996m3.m20224p0();
                parent2 = (layoutNodeM19996m3 == null || (nodes3 = layoutNodeM19996m3.getNodes()) == null) ? null : nodes3.getTail();
            }
            if (arrayList != null) {
                int size = arrayList.size() - 1;
                if (size >= 0) {
                    while (true) {
                        int i6 = size - 1;
                        if (((KeyInputModifierNode) arrayList.get(size)).mo3793i0(keyEvent)) {
                            return true;
                        }
                        if (i6 < 0) {
                            break;
                        }
                        size = i6;
                    }
                }
                Unit unit = Unit.f175455a;
            }
            ?? node3 = node.getNode();
            ?? mutableVector4 = 0;
            while (node3 != 0) {
                if (node3 instanceof KeyInputModifierNode) {
                    if (((KeyInputModifierNode) node3).mo3793i0(keyEvent)) {
                        return true;
                    }
                } else if ((node3.getKindSet() & iM20631a3) != 0 && (node3 instanceof DelegatingNode)) {
                    Modifier.Node delegate4 = ((DelegatingNode) node3).getDelegate();
                    int i7 = 0;
                    node3 = node3;
                    mutableVector4 = mutableVector4;
                    while (delegate4 != null) {
                        if ((delegate4.getKindSet() & iM20631a3) != 0) {
                            i7++;
                            mutableVector4 = mutableVector4;
                            if (i7 == 1) {
                                node3 = delegate4;
                            } else {
                                if (mutableVector4 == 0) {
                                    mutableVector4 = new MutableVector(new Modifier.Node[16], 0);
                                }
                                if (node3 != 0) {
                                    mutableVector4.m16059b(node3);
                                    node3 = 0;
                                }
                                mutableVector4.m16059b(delegate4);
                            }
                        }
                        delegate4 = delegate4.getChild();
                        node3 = node3;
                        mutableVector4 = mutableVector4;
                    }
                    if (i7 == 1) {
                    }
                }
                node3 = DelegatableNodeKt.m19990g(mutableVector4);
            }
            if (((Boolean) onFocusedItem.invoke()).booleanValue()) {
                return true;
            }
            ?? node4 = node.getNode();
            ?? mutableVector5 = 0;
            while (node4 != 0) {
                if (node4 instanceof KeyInputModifierNode) {
                    if (((KeyInputModifierNode) node4).mo3795u1(keyEvent)) {
                        return true;
                    }
                } else if ((node4.getKindSet() & iM20631a3) != 0 && (node4 instanceof DelegatingNode)) {
                    Modifier.Node delegate5 = ((DelegatingNode) node4).getDelegate();
                    int i8 = 0;
                    node4 = node4;
                    mutableVector5 = mutableVector5;
                    while (delegate5 != null) {
                        if ((delegate5.getKindSet() & iM20631a3) != 0) {
                            i8++;
                            mutableVector5 = mutableVector5;
                            if (i8 == 1) {
                                node4 = delegate5;
                            } else {
                                if (mutableVector5 == 0) {
                                    mutableVector5 = new MutableVector(new Modifier.Node[16], 0);
                                }
                                if (node4 != 0) {
                                    mutableVector5.m16059b(node4);
                                    node4 = 0;
                                }
                                mutableVector5.m16059b(delegate5);
                            }
                        }
                        delegate5 = delegate5.getChild();
                        node4 = node4;
                        mutableVector5 = mutableVector5;
                    }
                    if (i8 == 1) {
                    }
                }
                node4 = DelegatableNodeKt.m19990g(mutableVector5);
            }
            if (arrayList != null) {
                int size2 = arrayList.size();
                for (int i9 = 0; i9 < size2; i9++) {
                    if (((KeyInputModifierNode) arrayList.get(i9)).mo3795u1(keyEvent)) {
                        return true;
                    }
                }
                Unit unit2 = Unit.f175455a;
            }
            Unit unit3 = Unit.f175455a;
        }
        return false;
    }

    @Override // androidx.compose.p005ui.focus.FocusOwner
    /* JADX INFO: renamed from: l */
    public FocusState mo17252l() {
        return this.rootFocusNode.m17351y2();
    }

    @Override // androidx.compose.p005ui.focus.FocusOwner
    /* JADX INFO: renamed from: m */
    public void mo17253m(FocusPropertiesModifierNode node) {
        this.focusInvalidationManager.m17232f(node);
    }

    @Override // androidx.compose.p005ui.focus.FocusOwner
    /* JADX INFO: renamed from: n */
    public Rect mo17254n() {
        FocusTargetNode focusTargetNodeM17384b = FocusTraversalKt.m17384b(this.rootFocusNode);
        if (focusTargetNodeM17384b != null) {
            return FocusTraversalKt.m17386d(focusTargetNodeM17384b);
        }
        return null;
    }

    @Override // androidx.compose.p005ui.focus.FocusOwner
    /* JADX INFO: renamed from: o */
    public void mo17255o() {
        FocusTransactionManager focusTransactionManager = getFocusTransactionManager();
        if (focusTransactionManager.ongoingTransaction) {
            FocusTransactionsKt.m17371c(this.rootFocusNode, true, true);
            return;
        }
        try {
            focusTransactionManager.m17364f();
            FocusTransactionsKt.m17371c(this.rootFocusNode, true, true);
        } finally {
            focusTransactionManager.m17366h();
        }
    }

    @Override // androidx.compose.p005ui.focus.FocusManager
    /* JADX INFO: renamed from: p */
    public void mo17236p(boolean force) {
        mo17246e(force, true, true, FocusDirection.INSTANCE.m17207c());
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final FocusTargetNode getRootFocusNode() {
        return this.rootFocusNode;
    }

    /* JADX INFO: renamed from: u */
    public boolean m17262u(final int focusDirection, Rect previouslyFocusedRect) {
        Boolean boolMo17248g = mo17248g(focusDirection, previouslyFocusedRect, new Function1<FocusTargetNode, Boolean>() { // from class: androidx.compose.ui.focus.FocusOwnerImpl$takeFocus$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(FocusTargetNode focusTargetNode) {
                Boolean boolM17379k = FocusTransactionsKt.m17379k(focusTargetNode, focusDirection);
                return Boolean.valueOf(boolM17379k != null ? boolM17379k.booleanValue() : false);
            }
        });
        if (boolMo17248g != null) {
            return boolMo17248g.booleanValue();
        }
        return false;
    }
}
