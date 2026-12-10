package androidx.compose.foundation;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.foundation.gestures.ScrollExtensionsKt;
import androidx.compose.foundation.gestures.ScrollableState;
import androidx.compose.foundation.gestures.ScrollableStateKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.Stable;
import androidx.compose.runtime.State;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.saveable.SaverKt;
import androidx.compose.runtime.saveable.SaverScope;
import androidx.compose.runtime.snapshots.Snapshot;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes10.dex */
@Stable
@Metadata(m150670d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0007\u0018\u0000 =2\u00020\u0001:\u0001>B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JA\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062'\u0010\u000e\u001a#\b\u0001\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\b¢\u0006\u0002\b\rH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J(\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00022\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00110\u0016H\u0086@¢\u0006\u0004\b\u0018\u0010\u0019R+\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00028F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0013\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u0005R+\u0010\"\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00028F@@X\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b \u0010\u001d\"\u0004\b!\u0010\u0005R\u001a\u0010(\u001a\u00020#8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0016\u0010+\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010\u001bR\u0016\u0010-\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010,R\u0014\u00100\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u001b\u00105\u001a\u0002018VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b$\u00104R\u001b\u00107\u001a\u0002018VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b6\u00103\u001a\u0004\b*\u00104R$\u0010;\u001a\u00020\u00022\u0006\u00108\u001a\u00020\u00028F@@X\u0086\u000e¢\u0006\f\u001a\u0004\b9\u0010\u001d\"\u0004\b:\u0010\u0005R\u0014\u0010<\u001a\u0002018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u00104¨\u0006?"}, m150671d2 = {"Landroidx/compose/foundation/ScrollState;", "Landroidx/compose/foundation/gestures/ScrollableState;", "", "initial", "<init>", "(I)V", "Landroidx/compose/foundation/MutatePriority;", "scrollPriority", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/ScrollScope;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "block", "e", "(Landroidx/compose/foundation/MutatePriority;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "delta", "a", "(F)F", "value", "Landroidx/compose/animation/core/AnimationSpec;", "animationSpec", "j", "(ILandroidx/compose/animation/core/AnimationSpec;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "<set-?>", "Landroidx/compose/runtime/MutableIntState;", "m", "()I", "o", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getViewportSize", TtmlNode.TAG_P, "viewportSize", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "c", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", CampaignEx.JSON_KEY_AD_K, "()Landroidx/compose/foundation/interaction/MutableInteractionSource;", "internalInteractionSource", "Landroidx/compose/runtime/MutableIntState;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "_maxValueState", "F", "accumulator", "f", "Landroidx/compose/foundation/gestures/ScrollableState;", "scrollableState", "", "g", "Landroidx/compose/runtime/State;", "()Z", "canScrollForward", "h", "canScrollBackward", "newMax", "l", C13832nb.f102296q, "maxValue", "isScrollInProgress", "i", "Companion", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ScrollState implements ScrollableState {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: j */
    private static final Saver f6014j = SaverKt.m16590a(new Function2<SaverScope, ScrollState, Integer>() { // from class: androidx.compose.foundation.ScrollState$Companion$Saver$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Integer invoke(SaverScope saverScope, ScrollState scrollState) {
            return Integer.valueOf(scrollState.m4239m());
        }
    }, new Function1<Integer, ScrollState>() { // from class: androidx.compose.foundation.ScrollState$Companion$Saver$2
        /* JADX INFO: renamed from: b */
        public final ScrollState m4244b(int i3) {
            return new ScrollState(i3);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return m4244b(((Number) obj).intValue());
        }
    });

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final MutableIntState value;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private float accumulator;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final MutableIntState viewportSize = SnapshotIntStateKt.m15798a(0);

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final MutableInteractionSource internalInteractionSource = InteractionSourceKt.m4968a();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private MutableIntState _maxValueState = SnapshotIntStateKt.m15798a(Integer.MAX_VALUE);

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final ScrollableState scrollableState = ScrollableStateKt.m4760a(new Function1<Float, Float>() { // from class: androidx.compose.foundation.ScrollState$scrollableState$1
        {
            super(1);
        }

        /* JADX INFO: renamed from: b */
        public final Float m4245b(float f3) {
            float fM4239m = this.f6027g.m4239m() + f3 + this.f6027g.accumulator;
            float fL = RangesKt.m151911l(fM4239m, 0.0f, this.f6027g.m4238l());
            boolean z2 = fM4239m == fL;
            float fM4239m2 = fL - this.f6027g.m4239m();
            int iRound = Math.round(fM4239m2);
            ScrollState scrollState = this.f6027g;
            scrollState.m4230o(scrollState.m4239m() + iRound);
            this.f6027g.accumulator = fM4239m2 - iRound;
            if (!z2) {
                f3 = fM4239m2;
            }
            return Float.valueOf(f3);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return m4245b(((Number) obj).floatValue());
        }
    });

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final State canScrollForward = SnapshotStateKt.m15822e(new Function0<Boolean>() { // from class: androidx.compose.foundation.ScrollState$canScrollForward$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(this.f6026g.m4239m() < this.f6026g.m4238l());
        }
    });

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final State canScrollBackward = SnapshotStateKt.m15822e(new Function0<Boolean>() { // from class: androidx.compose.foundation.ScrollState$canScrollBackward$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(this.f6025g.m4239m() > 0);
        }
    });

    @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\u0006\u001a\f\u0012\u0004\u0012\u00020\u0005\u0012\u0002\b\u00030\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m150671d2 = {"Landroidx/compose/foundation/ScrollState$Companion;", "", "<init>", "()V", "Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/foundation/ScrollState;", "Saver", "Landroidx/compose/runtime/saveable/Saver;", "a", "()Landroidx/compose/runtime/saveable/Saver;", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final Saver m4242a() {
            return ScrollState.f6014j;
        }
    }

    public ScrollState(int i3) {
        this.value = SnapshotIntStateKt.m15798a(i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public final void m4230o(int i3) {
        this.value.mo15326a(i3);
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    /* JADX INFO: renamed from: a */
    public float mo4231a(float delta) {
        return this.scrollableState.mo4231a(delta);
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    /* JADX INFO: renamed from: b */
    public boolean mo4232b() {
        return this.scrollableState.mo4232b();
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    /* JADX INFO: renamed from: c */
    public boolean mo4233c() {
        return ((Boolean) this.canScrollForward.getValue()).booleanValue();
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    /* JADX INFO: renamed from: d */
    public boolean mo4234d() {
        return ((Boolean) this.canScrollBackward.getValue()).booleanValue();
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    /* JADX INFO: renamed from: e */
    public Object mo4235e(MutatePriority mutatePriority, Function2 function2, Continuation continuation) {
        Object objMo4235e = this.scrollableState.mo4235e(mutatePriority, function2, continuation);
        return objMo4235e == IntrinsicsKt.m151432f() ? objMo4235e : Unit.f175455a;
    }

    /* JADX INFO: renamed from: j */
    public final Object m4236j(int i3, AnimationSpec animationSpec, Continuation continuation) {
        Object objM4712a = ScrollExtensionsKt.m4712a(this, i3 - m4239m(), animationSpec, continuation);
        return objM4712a == IntrinsicsKt.m151432f() ? objM4712a : Unit.f175455a;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final MutableInteractionSource getInternalInteractionSource() {
        return this.internalInteractionSource;
    }

    /* JADX INFO: renamed from: l */
    public final int m4238l() {
        return this._maxValueState.getIntValue();
    }

    /* JADX INFO: renamed from: m */
    public final int m4239m() {
        return this.value.getIntValue();
    }

    /* JADX INFO: renamed from: n */
    public final void m4240n(int i3) {
        this._maxValueState.mo15326a(i3);
        Snapshot.Companion companion = Snapshot.INSTANCE;
        Snapshot snapshotM16668d = companion.m16668d();
        Function1 function1Mo16628h = snapshotM16668d != null ? snapshotM16668d.mo16628h() : null;
        Snapshot snapshotM16670f = companion.m16670f(snapshotM16668d);
        try {
            if (m4239m() > i3) {
                m4230o(i3);
            }
            Unit unit = Unit.f175455a;
        } finally {
            companion.m16675n(snapshotM16668d, snapshotM16670f, function1Mo16628h);
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m4241p(int i3) {
        this.viewportSize.mo15326a(i3);
    }
}
