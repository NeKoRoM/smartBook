package androidx.compose.animation;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.layout.AbstractC1627e;
import androidx.compose.p005ui.layout.Measurable;
import androidx.compose.p005ui.layout.MeasureResult;
import androidx.compose.p005ui.layout.MeasureScope;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.p005ui.unit.ConstraintsKt;
import androidx.compose.p005ui.unit.IntSize;
import androidx.compose.p005ui.unit.IntSizeKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001:\u0001GB[\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012:\b\u0002\u0010\r\u001a4\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0016\u0010\u0015J&\u0010\u001c\u001a\u00020\u001b*\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0010H\u0016ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u0018\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u0003ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010\u0013R(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+RT\u0010\r\u001a4\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001c\u00104\u001a\u00020\u00038\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b2\u00103R*\u00109\u001a\u00020\u00102\u0006\u00105\u001a\u00020\u00108\u0002@BX\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b6\u00103\"\u0004\b7\u00108R\u0016\u0010=\u001a\u00020:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R/\u0010F\u001a\u0004\u0018\u00010>2\b\u0010?\u001a\u0004\u0018\u00010>8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010E\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006H"}, m150671d2 = {"Landroidx/compose/animation/SizeAnimationModifierNode;", "Landroidx/compose/animation/LayoutModifierNodeWithPassThroughIntrinsics;", "Landroidx/compose/animation/core/AnimationSpec;", "Landroidx/compose/ui/unit/IntSize;", "animationSpec", "Landroidx/compose/ui/Alignment;", "alignment", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "startSize", "endSize", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "(Landroidx/compose/animation/core/AnimationSpec;Landroidx/compose/ui/Alignment;Lkotlin/jvm/functions/Function2;)V", "Landroidx/compose/ui/unit/Constraints;", "default", "B2", "(J)J", "d2", "()V", "b2", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "measurable", "constraints", "Landroidx/compose/ui/layout/MeasureResult;", "m", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "targetSize", "r2", TtmlNode.TAG_P, "Landroidx/compose/animation/core/AnimationSpec;", "u2", "()Landroidx/compose/animation/core/AnimationSpec;", "y2", "(Landroidx/compose/animation/core/AnimationSpec;)V", CampaignEx.JSON_KEY_AD_Q, "Landroidx/compose/ui/Alignment;", "s2", "()Landroidx/compose/ui/Alignment;", "w2", "(Landroidx/compose/ui/Alignment;)V", "r", "Lkotlin/jvm/functions/Function2;", "v2", "()Lkotlin/jvm/functions/Function2;", "z2", "(Lkotlin/jvm/functions/Function2;)V", "s", "J", "lookaheadSize", "value", "t", "A2", "(J)V", "lookaheadConstraints", "", "u", "Z", "lookaheadConstraintsAvailable", "Landroidx/compose/animation/SizeAnimationModifierNode$AnimData;", "<set-?>", "v", "Landroidx/compose/runtime/MutableState;", "t2", "()Landroidx/compose/animation/SizeAnimationModifierNode$AnimData;", "x2", "(Landroidx/compose/animation/SizeAnimationModifierNode$AnimData;)V", "animData", "AnimData", "animation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
final class SizeAnimationModifierNode extends LayoutModifierNodeWithPassThroughIntrinsics {

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private AnimationSpec animationSpec;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private Alignment alignment;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private Function2 listener;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private boolean lookaheadConstraintsAvailable;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private long lookaheadSize = AnimationModifierKt.m2790c();

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private long lookaheadConstraints = ConstraintsKt.m23531b(0, 0, 0, 0, 15, null);

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private final MutableState animData = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);

    /* JADX INFO: loaded from: classes12.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R(\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018\"\u0004\b\u0019\u0010\u001a\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001b"}, m150671d2 = {"Landroidx/compose/animation/SizeAnimationModifierNode$AnimData;", "", "Landroidx/compose/animation/core/Animatable;", "Landroidx/compose/ui/unit/IntSize;", "Landroidx/compose/animation/core/AnimationVector2D;", "anim", "startSize", "<init>", "(Landroidx/compose/animation/core/Animatable;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Landroidx/compose/animation/core/Animatable;", "()Landroidx/compose/animation/core/Animatable;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "J", "()J", "c", "(J)V", "animation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final /* data */ class AnimData {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final Animatable anim;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private long startSize;

        private AnimData(Animatable animatable, long j3) {
            this.anim = animatable;
            this.startSize = j3;
        }

        public /* synthetic */ AnimData(Animatable animatable, long j3, DefaultConstructorMarker defaultConstructorMarker) {
            this(animatable, j3);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Animatable getAnim() {
            return this.anim;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final long getStartSize() {
            return this.startSize;
        }

        /* JADX INFO: renamed from: c */
        public final void m3144c(long j3) {
            this.startSize = j3;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AnimData)) {
                return false;
            }
            AnimData animData = (AnimData) other;
            return Intrinsics.m151739e(this.anim, animData.anim) && IntSize.m23635e(this.startSize, animData.startSize);
        }

        public int hashCode() {
            return (this.anim.hashCode() * 31) + IntSize.m23638h(this.startSize);
        }

        public String toString() {
            return "AnimData(anim=" + this.anim + ", startSize=" + ((Object) IntSize.m23639i(this.startSize)) + ')';
        }
    }

    public SizeAnimationModifierNode(AnimationSpec animationSpec, Alignment alignment, Function2 function2) {
        this.animationSpec = animationSpec;
        this.alignment = alignment;
        this.listener = function2;
    }

    /* JADX INFO: renamed from: A2 */
    private final void m3131A2(long j3) {
        this.lookaheadConstraints = j3;
        this.lookaheadConstraintsAvailable = true;
    }

    /* JADX INFO: renamed from: B2 */
    private final long m3132B2(long j3) {
        return this.lookaheadConstraintsAvailable ? this.lookaheadConstraints : j3;
    }

    @Override // androidx.compose.ui.Modifier.Node
    /* JADX INFO: renamed from: b2 */
    public void mo2914b2() {
        super.mo2914b2();
        this.lookaheadSize = AnimationModifierKt.m2790c();
        this.lookaheadConstraintsAvailable = false;
    }

    @Override // androidx.compose.ui.Modifier.Node
    /* JADX INFO: renamed from: d2 */
    public void mo3005d2() {
        super.mo3005d2();
        m3139x2(null);
    }

    @Override // androidx.compose.p005ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: m */
    public MeasureResult mo2915m(final MeasureScope measureScope, Measurable measurable, long j3) {
        Placeable placeableMo19637f0;
        long jM23535f;
        if (measureScope.mo6277V0()) {
            m3131A2(j3);
            placeableMo19637f0 = measurable.mo19637f0(j3);
        } else {
            placeableMo19637f0 = measurable.mo19637f0(m3132B2(j3));
        }
        final Placeable placeable = placeableMo19637f0;
        final long jM23642a = IntSizeKt.m23642a(placeable.getWidth(), placeable.getHeight());
        if (measureScope.mo6277V0()) {
            this.lookaheadSize = jM23642a;
            jM23535f = jM23642a;
        } else {
            jM23535f = ConstraintsKt.m23535f(j3, m3133r2(AnimationModifierKt.m2791d(this.lookaheadSize) ? this.lookaheadSize : jM23642a));
        }
        final int iM23637g = IntSize.m23637g(jM23535f);
        final int iM23636f = IntSize.m23636f(jM23535f);
        return AbstractC1627e.m19872b(measureScope, iM23637g, iM23636f, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.animation.SizeAnimationModifierNode$measure$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m3145b(Placeable.PlacementScope placementScope) {
                Placeable.PlacementScope.m19801o(placementScope, placeable, this.f4729g.getAlignment().mo16908a(jM23642a, IntSizeKt.m23642a(iM23637g, iM23636f), measureScope.getLayoutDirection()), 0.0f, 2, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m3145b((Placeable.PlacementScope) obj);
                return Unit.f175455a;
            }
        }, 4, null);
    }

    /* JADX INFO: renamed from: r2 */
    public final long m3133r2(long targetSize) {
        AnimData animDataM3135t2 = m3135t2();
        if (animDataM3135t2 != null) {
            boolean z2 = (IntSize.m23635e(targetSize, ((IntSize) animDataM3135t2.getAnim().m3192m()).getPackedValue()) || animDataM3135t2.getAnim().m3195p()) ? false : true;
            if (!IntSize.m23635e(targetSize, ((IntSize) animDataM3135t2.getAnim().m3190k()).getPackedValue()) || z2) {
                animDataM3135t2.m3144c(((IntSize) animDataM3135t2.getAnim().m3192m()).getPackedValue());
                BuildersKt__Builders_commonKt.m158294d(m16944R1(), null, null, new SizeAnimationModifierNode$animateTo$data$1$1(animDataM3135t2, targetSize, this, null), 3, null);
            }
        } else {
            animDataM3135t2 = new AnimData(new Animatable(IntSize.m23632b(targetSize), VectorConvertersKt.m3695h(IntSize.INSTANCE), IntSize.m23632b(IntSizeKt.m23642a(1, 1)), null, 8, null), targetSize, null);
        }
        m3139x2(animDataM3135t2);
        return ((IntSize) animDataM3135t2.getAnim().m3192m()).getPackedValue();
    }

    /* JADX INFO: renamed from: s2, reason: from getter */
    public final Alignment getAlignment() {
        return this.alignment;
    }

    /* JADX INFO: renamed from: t2 */
    public final AnimData m3135t2() {
        return (AnimData) this.animData.getValue();
    }

    /* JADX INFO: renamed from: u2, reason: from getter */
    public final AnimationSpec getAnimationSpec() {
        return this.animationSpec;
    }

    /* JADX INFO: renamed from: v2, reason: from getter */
    public final Function2 getListener() {
        return this.listener;
    }

    /* JADX INFO: renamed from: w2 */
    public final void m3138w2(Alignment alignment) {
        this.alignment = alignment;
    }

    /* JADX INFO: renamed from: x2 */
    public final void m3139x2(AnimData animData) {
        this.animData.setValue(animData);
    }

    /* JADX INFO: renamed from: y2 */
    public final void m3140y2(AnimationSpec animationSpec) {
        this.animationSpec = animationSpec;
    }

    /* JADX INFO: renamed from: z2 */
    public final void m3141z2(Function2 function2) {
        this.listener = function2;
    }
}
