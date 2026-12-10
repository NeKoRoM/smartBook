package androidx.compose.animation;

import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.geometry.RectKt;
import androidx.compose.p005ui.geometry.Size;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\tJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ(\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u000b¢\u0006\u0004\b\u0016\u0010\rJ\r\u0010\u0017\u001a\u00020\u000b¢\u0006\u0004\b\u0017\u0010\rJ\u0015\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000e¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000e¢\u0006\u0004\b\u001b\u0010\u001aR\u0017\u0010\u0002\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0019\u0010 \u001a\u0004\b!\u0010\"R/\u0010+\u001a\u0004\u0018\u00010#2\b\u0010$\u001a\u0004\u0018\u00010#8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R+\u0010/\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u00078F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b,\u0010&\u001a\u0004\b,\u0010\t\"\u0004\b-\u0010.R/\u00101\u001a\u0004\u0018\u00010#2\b\u0010$\u001a\u0004\u0018\u00010#8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001e\u0010&\u001a\u0004\b%\u0010(\"\u0004\b0\u0010*R(\u00105\u001a\u0004\u0018\u00010\u000e2\b\u0010$\u001a\u0004\u0018\u00010\u000e8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b!\u00102\u001a\u0004\b3\u00104R\u001d\u0010:\u001a\b\u0012\u0004\u0012\u00020\u000e068\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b7\u00109R \u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000b0;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020\u000b0?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010@R\u0013\u0010B\u001a\u0004\u0018\u00010#8F¢\u0006\u0006\u001a\u0004\b<\u0010(\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006C"}, m150671d2 = {"Landroidx/compose/animation/SharedElement;", "", C14170v8.h.f104159W, "Landroidx/compose/animation/SharedTransitionScopeImpl;", "scope", "<init>", "(Ljava/lang/Object;Landroidx/compose/animation/SharedTransitionScopeImpl;)V", "", CampaignEx.JSON_KEY_AD_K, "()Z", "l", "", "s", "()V", "Landroidx/compose/animation/SharedElementInternalState;", "state", "Landroidx/compose/ui/geometry/Size;", "lookaheadSize", "Landroidx/compose/ui/geometry/Offset;", "topLeft", "m", "(Landroidx/compose/animation/SharedElementInternalState;JJ)V", "t", C13832nb.f102296q, "sharedElementState", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/animation/SharedElementInternalState;)V", "o", "a", "Ljava/lang/Object;", "e", "()Ljava/lang/Object;", "Landroidx/compose/animation/SharedTransitionScopeImpl;", "f", "()Landroidx/compose/animation/SharedTransitionScopeImpl;", "Landroidx/compose/ui/geometry/Rect;", "<set-?>", "c", "Landroidx/compose/runtime/MutableState;", "j", "()Landroidx/compose/ui/geometry/Rect;", "r", "(Landroidx/compose/ui/geometry/Rect;)V", "_targetBounds", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, CampaignEx.JSON_KEY_AD_Q, "(Z)V", "foundMatch", TtmlNode.TAG_P, "currentBounds", "Landroidx/compose/animation/SharedElementInternalState;", "i", "()Landroidx/compose/animation/SharedElementInternalState;", "targetBoundsProvider", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "g", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "()Landroidx/compose/runtime/snapshots/SnapshotStateList;", "states", "Lkotlin/Function1;", "h", "Lkotlin/jvm/functions/Function1;", "updateMatch", "Lkotlin/Function0;", "Lkotlin/jvm/functions/Function0;", "observingVisibilityChange", "targetBounds", "animation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SharedElement {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Object key;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final SharedTransitionScopeImpl scope;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private SharedElementInternalState targetBoundsProvider;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final MutableState _targetBounds = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final MutableState foundMatch = SnapshotStateKt__SnapshotStateKt.m15856e(Boolean.FALSE, null, 2, null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final MutableState currentBounds = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final SnapshotStateList states = SnapshotStateKt.m15823f();

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final Function1 updateMatch = new Function1<SharedElement, Unit>() { // from class: androidx.compose.animation.SharedElement$updateMatch$1
        {
            super(1);
        }

        /* JADX INFO: renamed from: b */
        public final void m3042b(SharedElement sharedElement) {
            this.f4624g.m3040s();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m3042b((SharedElement) obj);
            return Unit.f175455a;
        }
    };

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final Function0 observingVisibilityChange = new Function0<Unit>() { // from class: androidx.compose.animation.SharedElement$observingVisibilityChange$1
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m168103invoke();
            return Unit.f175455a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m168103invoke() {
            this.f4623g.m3024k();
        }
    };

    public SharedElement(Object obj, SharedTransitionScopeImpl sharedTransitionScopeImpl) {
        this.key = obj;
        this.scope = sharedTransitionScopeImpl;
    }

    /* JADX INFO: renamed from: j */
    private final Rect m3023j() {
        return (Rect) this._targetBounds.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: k */
    public final boolean m3024k() {
        SnapshotStateList snapshotStateList = this.states;
        int size = snapshotStateList.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (((SharedElementInternalState) snapshotStateList.get(i3)).m3054g().m2799f()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: q */
    private final void m3025q(boolean z2) {
        this.foundMatch.setValue(Boolean.valueOf(z2));
    }

    /* JADX INFO: renamed from: r */
    private final void m3026r(Rect rect) {
        this._targetBounds.setValue(rect);
    }

    /* JADX INFO: renamed from: b */
    public final void m3027b(SharedElementInternalState sharedElementState) {
        this.states.add(sharedElementState);
        SharedTransitionScopeKt.m3115g().m16834o(this, this.updateMatch, this.observingVisibilityChange);
    }

    /* JADX INFO: renamed from: c */
    public final Rect m3028c() {
        return (Rect) this.currentBounds.getValue();
    }

    /* JADX INFO: renamed from: d */
    public final boolean m3029d() {
        return ((Boolean) this.foundMatch.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Object getKey() {
        return this.key;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final SharedTransitionScopeImpl getScope() {
        return this.scope;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final SnapshotStateList getStates() {
        return this.states;
    }

    /* JADX INFO: renamed from: h */
    public final Rect m3033h() {
        SharedElementInternalState sharedElementInternalState = this.targetBoundsProvider;
        m3026r(sharedElementInternalState != null ? RectKt.m17511c(sharedElementInternalState.m3053f(), sharedElementInternalState.m3057j()) : null);
        return m3023j();
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final SharedElementInternalState getTargetBoundsProvider() {
        return this.targetBoundsProvider;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: l */
    public final boolean m3035l() {
        SnapshotStateList snapshotStateList = this.states;
        int size = snapshotStateList.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (((SharedElementInternalState) snapshotStateList.get(i3)).m3054g().m2802i()) {
                return m3029d();
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: m */
    public final void m3036m(SharedElementInternalState state, long lookaheadSize, long topLeft) {
        if (state.m3054g().m2799f()) {
            this.targetBoundsProvider = state;
            Rect rectM3023j = m3023j();
            Offset offsetM17453d = rectM3023j != null ? Offset.m17453d(rectM3023j.m17501t()) : null;
            if (offsetM17453d == null ? false : Offset.m17459j(offsetM17453d.getPackedValue(), topLeft)) {
                Rect rectM3023j2 = m3023j();
                Size sizeM17531c = rectM3023j2 != null ? Size.m17531c(rectM3023j2.m17498q()) : null;
                if (sizeM17531c == null ? false : Size.m17534f(sizeM17531c.getPackedValue(), lookaheadSize)) {
                    return;
                }
            }
            Rect rectM17511c = RectKt.m17511c(topLeft, lookaheadSize);
            m3026r(rectM17511c);
            SnapshotStateList snapshotStateList = this.states;
            int size = snapshotStateList.size();
            for (int i3 = 0; i3 < size; i3++) {
                BoundsAnimation boundsAnimationM3054g = ((SharedElementInternalState) snapshotStateList.get(i3)).m3054g();
                Rect rectM3028c = m3028c();
                Intrinsics.m151741g(rectM3028c);
                boundsAnimationM3054g.m2795a(rectM3028c, rectM17511c);
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m3037n() {
        m3025q(this.states.size() > 1 && m3024k());
        m3026r(null);
    }

    /* JADX INFO: renamed from: o */
    public final void m3038o(SharedElementInternalState sharedElementState) {
        this.states.remove(sharedElementState);
        if (!this.states.isEmpty()) {
            SharedTransitionScopeKt.m3115g().m16834o(this, this.updateMatch, this.observingVisibilityChange);
        } else {
            m3040s();
            SharedTransitionScopeKt.m3115g().m16832k(this);
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m3039p(Rect rect) {
        this.currentBounds.setValue(rect);
    }

    /* JADX INFO: renamed from: s */
    public final void m3040s() {
        boolean zM3024k = m3024k();
        if (this.states.size() > 1 && zM3024k) {
            m3025q(true);
        } else if (!this.scope.mo3074m() || !zM3024k) {
            m3025q(false);
        }
        if (this.states.isEmpty()) {
            return;
        }
        SharedTransitionScopeKt.m3115g().m16834o(this, this.updateMatch, this.observingVisibilityChange);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: t */
    public final void m3041t() {
        SnapshotStateList snapshotStateList = this.states;
        int size = snapshotStateList.size() - 1;
        SharedElementInternalState sharedElementInternalState = null;
        if (size >= 0) {
            while (true) {
                int i3 = size - 1;
                SharedElementInternalState sharedElementInternalState2 = (SharedElementInternalState) snapshotStateList.get(size);
                if (sharedElementInternalState2.m3054g().m2799f()) {
                    sharedElementInternalState = sharedElementInternalState2;
                }
                if (i3 < 0) {
                    break;
                } else {
                    size = i3;
                }
            }
        }
        if (Intrinsics.m151739e(sharedElementInternalState, this.targetBoundsProvider)) {
            return;
        }
        this.targetBoundsProvider = sharedElementInternalState;
        m3026r(null);
    }
}
