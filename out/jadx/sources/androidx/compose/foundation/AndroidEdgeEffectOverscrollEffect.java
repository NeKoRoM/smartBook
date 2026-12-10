package androidx.compose.foundation;

import android.content.Context;
import android.os.Build;
import android.widget.EdgeEffect;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.geometry.Size;
import androidx.compose.p005ui.geometry.SizeKt;
import androidx.compose.p005ui.graphics.ColorKt;
import androidx.compose.p005ui.input.nestedscroll.NestedScrollSource;
import androidx.compose.p005ui.input.pointer.PointerId;
import androidx.compose.p005ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.p005ui.platform.InspectableValueKt;
import androidx.compose.p005ui.platform.InspectorInfo;
import androidx.compose.p005ui.unit.IntSizeKt;
import androidx.compose.p005ui.unit.Velocity;
import androidx.compose.p005ui.unit.VelocityKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u000eH\u0002ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u000eH\u0002ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u000eH\u0002ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u000eH\u0002ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0015J6\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u00192\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\u001bH\u0016ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ?\u0010%\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u001f2\"\u0010$\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\"\u0012\u0006\u0012\u0004\u0018\u00010#0!H\u0096@ø\u0001\u0000¢\u0006\u0004\b%\u0010&J\u001a\u0010)\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020'H\u0000ø\u0001\u0000¢\u0006\u0004\b)\u0010*J\u0015\u0010+\u001a\u00020\u000eH\u0000ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u000bH\u0000¢\u0006\u0004\b-\u0010\rR\u001e\u00100\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00104\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R \u00109\u001a\b\u0012\u0004\u0012\u00020\u000b058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001d\u00106\u001a\u0004\b7\u00108R(\u0010?\u001a\u00020\b8\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b%\u0010:\u0012\u0004\b>\u0010\r\u001a\u0004\b;\u0010\n\"\u0004\b<\u0010=R\u0016\u0010A\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010:R\u001c\u0010D\u001a\u00020'8\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\bB\u0010CR\u001e\u0010H\u001a\u0004\u0018\u00010E8\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\bF\u0010GR\u001a\u0010L\u001a\u00020I8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010J\u001a\u0004\b2\u0010KR\u0014\u0010M\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010\n\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006N"}, m150671d2 = {"Landroidx/compose/foundation/AndroidEdgeEffectOverscrollEffect;", "Landroidx/compose/foundation/OverscrollEffect;", "Landroid/content/Context;", "context", "Landroidx/compose/foundation/OverscrollConfiguration;", "overscrollConfig", "<init>", "(Landroid/content/Context;Landroidx/compose/foundation/OverscrollConfiguration;)V", "", CampaignEx.JSON_KEY_AD_Q, "()Z", "", "h", "()V", "Landroidx/compose/ui/geometry/Offset;", "delta", TtmlNode.TAG_P, "(J)Z", "scroll", "", "o", "(J)F", "l", "m", C13832nb.f102296q, "Landroidx/compose/ui/input/nestedscroll/NestedScrollSource;", "source", "Lkotlin/Function1;", "performScroll", "c", "(JILkotlin/jvm/functions/Function1;)J", "Landroidx/compose/ui/unit/Velocity;", "velocity", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "performFling", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(JLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/geometry/Size;", "size", "r", "(J)V", "i", "()J", CampaignEx.JSON_KEY_AD_K, "a", "Landroidx/compose/ui/geometry/Offset;", "pointerPosition", "Landroidx/compose/foundation/EdgeEffectWrapper;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/foundation/EdgeEffectWrapper;", "edgeEffectWrapper", "Landroidx/compose/runtime/MutableState;", "Landroidx/compose/runtime/MutableState;", "j", "()Landroidx/compose/runtime/MutableState;", "redrawSignal", "Z", "getInvalidationEnabled$foundation_release", "setInvalidationEnabled$foundation_release", "(Z)V", "getInvalidationEnabled$foundation_release$annotations", "invalidationEnabled", "e", "scrollCycleInProgress", "f", "J", "containerSize", "Landroidx/compose/ui/input/pointer/PointerId;", "g", "Landroidx/compose/ui/input/pointer/PointerId;", "pointerId", "Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/Modifier;", "()Landroidx/compose/ui/Modifier;", "effectModifier", "isInProgress", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AndroidEdgeEffectOverscrollEffect implements OverscrollEffect {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private Offset pointerPosition;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final EdgeEffectWrapper edgeEffectWrapper;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final MutableState redrawSignal;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private boolean invalidationEnabled;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private boolean scrollCycleInProgress;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private long containerSize;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private PointerId pointerId;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final Modifier effectModifier;

    public AndroidEdgeEffectOverscrollEffect(Context context, OverscrollConfiguration overscrollConfiguration) {
        Modifier drawGlowOverscrollModifier;
        EdgeEffectWrapper edgeEffectWrapper = new EdgeEffectWrapper(context, ColorKt.m17856j(overscrollConfiguration.getGlowColor()));
        this.edgeEffectWrapper = edgeEffectWrapper;
        Unit unit = Unit.f175455a;
        this.redrawSignal = SnapshotStateKt.m15826i(unit, SnapshotStateKt.m15828k());
        this.invalidationEnabled = true;
        this.containerSize = Size.INSTANCE.m17543b();
        Modifier modifierM19501d = SuspendingPointerInputFilterKt.m19501d(Modifier.INSTANCE, unit, new AndroidEdgeEffectOverscrollEffect$effectModifier$1(this, null));
        if (Build.VERSION.SDK_INT >= 31) {
            drawGlowOverscrollModifier = new DrawStretchOverscrollModifier(this, edgeEffectWrapper, InspectableValueKt.m21300b() ? new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect$special$$inlined$debugInspectorInfo$1
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m3817b(InspectorInfo inspectorInfo) {
                    inspectorInfo.m21305b("overscroll");
                    inspectorInfo.m21306c(this.f5452g);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m3817b((InspectorInfo) obj);
                    return Unit.f175455a;
                }
            } : InspectableValueKt.m21299a());
        } else {
            drawGlowOverscrollModifier = new DrawGlowOverscrollModifier(this, edgeEffectWrapper, overscrollConfiguration, InspectableValueKt.m21300b() ? new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect$special$$inlined$debugInspectorInfo$2
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m3818b(InspectorInfo inspectorInfo) {
                    inspectorInfo.m21305b("overscroll");
                    inspectorInfo.m21306c(this.f5453g);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m3818b((InspectorInfo) obj);
                    return Unit.f175455a;
                }
            } : InspectableValueKt.m21299a());
        }
        this.effectModifier = modifierM19501d.mo2732j0(drawGlowOverscrollModifier);
    }

    /* JADX INFO: renamed from: h */
    private final void m3800h() {
        boolean zIsFinished;
        EdgeEffectWrapper edgeEffectWrapper = this.edgeEffectWrapper;
        EdgeEffect edgeEffect = edgeEffectWrapper.topEffect;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = edgeEffect.isFinished();
        } else {
            zIsFinished = false;
        }
        EdgeEffect edgeEffect2 = edgeEffectWrapper.bottomEffect;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished = edgeEffect2.isFinished() || zIsFinished;
        }
        EdgeEffect edgeEffect3 = edgeEffectWrapper.leftEffect;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished = edgeEffect3.isFinished() || zIsFinished;
        }
        EdgeEffect edgeEffect4 = edgeEffectWrapper.rightEffect;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished = edgeEffect4.isFinished() || zIsFinished;
        }
        if (zIsFinished) {
            m3813k();
        }
    }

    /* JADX INFO: renamed from: l */
    private final float m3801l(long scroll) {
        float fM17462m = Offset.m17462m(m3811i());
        float fM17463n = Offset.m17463n(scroll) / Size.m17535g(this.containerSize);
        EdgeEffect edgeEffectM4030f = this.edgeEffectWrapper.m4030f();
        EdgeEffectCompat edgeEffectCompat = EdgeEffectCompat.f5772a;
        return edgeEffectCompat.m4017b(edgeEffectM4030f) == 0.0f ? (-edgeEffectCompat.m4019d(edgeEffectM4030f, -fM17463n, 1 - fM17462m)) * Size.m17535g(this.containerSize) : Offset.m17463n(scroll);
    }

    /* JADX INFO: renamed from: m */
    private final float m3802m(long scroll) {
        float fM17463n = Offset.m17463n(m3811i());
        float fM17462m = Offset.m17462m(scroll) / Size.m17537i(this.containerSize);
        EdgeEffect edgeEffectM4032h = this.edgeEffectWrapper.m4032h();
        EdgeEffectCompat edgeEffectCompat = EdgeEffectCompat.f5772a;
        return edgeEffectCompat.m4017b(edgeEffectM4032h) == 0.0f ? edgeEffectCompat.m4019d(edgeEffectM4032h, fM17462m, 1 - fM17463n) * Size.m17537i(this.containerSize) : Offset.m17462m(scroll);
    }

    /* JADX INFO: renamed from: n */
    private final float m3803n(long scroll) {
        float fM17463n = Offset.m17463n(m3811i());
        float fM17462m = Offset.m17462m(scroll) / Size.m17537i(this.containerSize);
        EdgeEffect edgeEffectM4034j = this.edgeEffectWrapper.m4034j();
        EdgeEffectCompat edgeEffectCompat = EdgeEffectCompat.f5772a;
        return edgeEffectCompat.m4017b(edgeEffectM4034j) == 0.0f ? (-edgeEffectCompat.m4019d(edgeEffectM4034j, -fM17462m, fM17463n)) * Size.m17537i(this.containerSize) : Offset.m17462m(scroll);
    }

    /* JADX INFO: renamed from: o */
    private final float m3804o(long scroll) {
        float fM17462m = Offset.m17462m(m3811i());
        float fM17463n = Offset.m17463n(scroll) / Size.m17535g(this.containerSize);
        EdgeEffect edgeEffectM4036l = this.edgeEffectWrapper.m4036l();
        EdgeEffectCompat edgeEffectCompat = EdgeEffectCompat.f5772a;
        return edgeEffectCompat.m4017b(edgeEffectM4036l) == 0.0f ? edgeEffectCompat.m4019d(edgeEffectM4036l, fM17463n, fM17462m) * Size.m17535g(this.containerSize) : Offset.m17463n(scroll);
    }

    /* JADX INFO: renamed from: p */
    private final boolean m3805p(long delta) {
        boolean z2;
        boolean z3 = true;
        if (!this.edgeEffectWrapper.m4041r() || Offset.m17462m(delta) >= 0.0f) {
            z2 = false;
        } else {
            EdgeEffectCompat.f5772a.m4020e(this.edgeEffectWrapper.m4032h(), Offset.m17462m(delta));
            z2 = !this.edgeEffectWrapper.m4041r();
        }
        if (this.edgeEffectWrapper.m4044u() && Offset.m17462m(delta) > 0.0f) {
            EdgeEffectCompat.f5772a.m4020e(this.edgeEffectWrapper.m4034j(), Offset.m17462m(delta));
            z2 = z2 || !this.edgeEffectWrapper.m4044u();
        }
        if (this.edgeEffectWrapper.m4047y() && Offset.m17463n(delta) < 0.0f) {
            EdgeEffectCompat.f5772a.m4020e(this.edgeEffectWrapper.m4036l(), Offset.m17463n(delta));
            z2 = z2 || !this.edgeEffectWrapper.m4047y();
        }
        if (!this.edgeEffectWrapper.m4038o() || Offset.m17463n(delta) <= 0.0f) {
            return z2;
        }
        EdgeEffectCompat.f5772a.m4020e(this.edgeEffectWrapper.m4030f(), Offset.m17463n(delta));
        if (!z2 && this.edgeEffectWrapper.m4038o()) {
            z3 = false;
        }
        return z3;
    }

    /* JADX INFO: renamed from: q */
    private final boolean m3806q() {
        boolean z2;
        if (this.edgeEffectWrapper.m4043t()) {
            m3802m(Offset.INSTANCE.m17474c());
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.edgeEffectWrapper.m4046w()) {
            m3803n(Offset.INSTANCE.m17474c());
            z2 = true;
        }
        if (this.edgeEffectWrapper.m4028A()) {
            m3804o(Offset.INSTANCE.m17474c());
            z2 = true;
        }
        if (!this.edgeEffectWrapper.m4040q()) {
            return z2;
        }
        m3801l(Offset.INSTANCE.m17474c());
        return true;
    }

    @Override // androidx.compose.foundation.OverscrollEffect
    /* JADX INFO: renamed from: a */
    public boolean mo3807a() {
        EdgeEffectWrapper edgeEffectWrapper = this.edgeEffectWrapper;
        EdgeEffect edgeEffect = edgeEffectWrapper.topEffect;
        if (edgeEffect != null && EdgeEffectCompat.f5772a.m4017b(edgeEffect) != 0.0f) {
            return true;
        }
        EdgeEffect edgeEffect2 = edgeEffectWrapper.bottomEffect;
        if (edgeEffect2 != null && EdgeEffectCompat.f5772a.m4017b(edgeEffect2) != 0.0f) {
            return true;
        }
        EdgeEffect edgeEffect3 = edgeEffectWrapper.leftEffect;
        if (edgeEffect3 != null && EdgeEffectCompat.f5772a.m4017b(edgeEffect3) != 0.0f) {
            return true;
        }
        EdgeEffect edgeEffect4 = edgeEffectWrapper.rightEffect;
        return (edgeEffect4 == null || EdgeEffectCompat.f5772a.m4017b(edgeEffect4) == 0.0f) ? false : true;
    }

    @Override // androidx.compose.foundation.OverscrollEffect
    /* JADX INFO: renamed from: b, reason: from getter */
    public Modifier getEffectModifier() {
        return this.effectModifier;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002a  */
    /* JADX WARN: Code duplicated, block: B:50:0x0107  */
    /* JADX WARN: Code duplicated, block: B:52:0x010c  */
    /* JADX WARN: Code duplicated, block: B:54:0x0114  */
    /* JADX WARN: Code duplicated, block: B:55:0x0118  */
    /* JADX WARN: Code duplicated, block: B:57:0x011b A[ADDED_TO_REGION] */
    @Override // androidx.compose.foundation.OverscrollEffect
    /* JADX INFO: renamed from: c */
    public long mo3809c(long delta, int source, Function1 performScroll) {
        float fM3801l;
        boolean z2;
        boolean z3;
        if (Size.m17539k(this.containerSize)) {
            return ((Offset) performScroll.invoke(Offset.m17453d(delta))).getPackedValue();
        }
        boolean z4 = true;
        if (!this.scrollCycleInProgress) {
            m3806q();
            this.scrollCycleInProgress = true;
        }
        float fM3803n = 0.0f;
        if (Offset.m17463n(delta) == 0.0f) {
            fM3801l = 0.0f;
        } else if (this.edgeEffectWrapper.m4028A()) {
            fM3801l = m3804o(delta);
            if (!this.edgeEffectWrapper.m4028A()) {
                this.edgeEffectWrapper.m4036l().onRelease();
            }
        } else if (this.edgeEffectWrapper.m4040q()) {
            fM3801l = m3801l(delta);
            if (!this.edgeEffectWrapper.m4040q()) {
                this.edgeEffectWrapper.m4030f().onRelease();
            }
        } else {
            fM3801l = 0.0f;
        }
        if (Offset.m17462m(delta) != 0.0f) {
            if (this.edgeEffectWrapper.m4043t()) {
                fM3803n = m3802m(delta);
                if (!this.edgeEffectWrapper.m4043t()) {
                    this.edgeEffectWrapper.m4032h().onRelease();
                }
            } else if (this.edgeEffectWrapper.m4046w()) {
                fM3803n = m3803n(delta);
                if (!this.edgeEffectWrapper.m4046w()) {
                    this.edgeEffectWrapper.m4034j().onRelease();
                }
            }
        }
        long jM17475a = OffsetKt.m17475a(fM3803n, fM3801l);
        if (!Offset.m17459j(jM17475a, Offset.INSTANCE.m17474c())) {
            m3813k();
        }
        long jM17466q = Offset.m17466q(delta, jM17475a);
        long packedValue = ((Offset) performScroll.invoke(Offset.m17453d(jM17466q))).getPackedValue();
        long jM17466q2 = Offset.m17466q(jM17466q, packedValue);
        boolean z5 = false;
        if (NestedScrollSource.m19249e(source, NestedScrollSource.INSTANCE.m19254b())) {
            if (Offset.m17462m(jM17466q2) > 0.5f) {
                m3802m(jM17466q2);
            } else {
                if (Offset.m17462m(jM17466q2) < -0.5f) {
                    m3803n(jM17466q2);
                } else {
                    z2 = false;
                }
                if (Offset.m17463n(jM17466q2) > 0.5f) {
                    m3804o(jM17466q2);
                } else {
                    if (Offset.m17463n(jM17466q2) < -0.5f) {
                        m3801l(jM17466q2);
                    } else {
                        z3 = false;
                    }
                    if (!z2 && !z3) {
                        z4 = false;
                    }
                    z5 = z4;
                }
                z3 = true;
                if (!z2) {
                    z4 = false;
                }
                z5 = z4;
            }
            z2 = true;
            if (Offset.m17463n(jM17466q2) > 0.5f) {
                m3804o(jM17466q2);
            } else {
                if (Offset.m17463n(jM17466q2) < -0.5f) {
                    m3801l(jM17466q2);
                } else {
                    z3 = false;
                }
                if (!z2) {
                    z4 = false;
                }
                z5 = z4;
            }
            z3 = true;
            if (!z2) {
                z4 = false;
            }
            z5 = z4;
        }
        if (m3805p(delta) || z5) {
            m3813k();
        }
        return Offset.m17467r(jM17475a, packedValue);
    }

    /* JADX WARN: Code duplicated, block: B:54:0x013d  */
    /* JADX WARN: Code duplicated, block: B:55:0x0151  */
    /* JADX WARN: Code duplicated, block: B:57:0x0159  */
    /* JADX WARN: Code duplicated, block: B:60:0x0175  */
    /* JADX WARN: Code duplicated, block: B:61:0x0189  */
    /* JADX WARN: Code duplicated, block: B:63:0x0191  */
    /* JADX WARN: Code duplicated, block: B:66:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.compose.foundation.OverscrollEffect
    /* JADX INFO: renamed from: d */
    public Object mo3810d(long j3, Function2 function2, Continuation continuation) {
        AndroidEdgeEffectOverscrollEffect$applyToFling$1 androidEdgeEffectOverscrollEffect$applyToFling$1;
        float fM23691h;
        float fM23692i;
        long jM23694k;
        AndroidEdgeEffectOverscrollEffect androidEdgeEffectOverscrollEffect;
        long jM23694k2;
        if (continuation instanceof AndroidEdgeEffectOverscrollEffect$applyToFling$1) {
            androidEdgeEffectOverscrollEffect$applyToFling$1 = (AndroidEdgeEffectOverscrollEffect$applyToFling$1) continuation;
            int i3 = androidEdgeEffectOverscrollEffect$applyToFling$1.f5445p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                androidEdgeEffectOverscrollEffect$applyToFling$1.f5445p = i3 - Integer.MIN_VALUE;
            } else {
                androidEdgeEffectOverscrollEffect$applyToFling$1 = new AndroidEdgeEffectOverscrollEffect$applyToFling$1(this, continuation);
            }
        } else {
            androidEdgeEffectOverscrollEffect$applyToFling$1 = new AndroidEdgeEffectOverscrollEffect$applyToFling$1(this, continuation);
        }
        Object objInvoke = androidEdgeEffectOverscrollEffect$applyToFling$1.f5443n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = androidEdgeEffectOverscrollEffect$applyToFling$1.f5445p;
        if (i4 != 0) {
            if (i4 == 1) {
                ResultKt.m150695b(objInvoke);
                return Unit.f175455a;
            }
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jM23694k = androidEdgeEffectOverscrollEffect$applyToFling$1.f5442m;
            androidEdgeEffectOverscrollEffect = (AndroidEdgeEffectOverscrollEffect) androidEdgeEffectOverscrollEffect$applyToFling$1.f5441l;
            ResultKt.m150695b(objInvoke);
            jM23694k2 = Velocity.m23694k(jM23694k, ((Velocity) objInvoke).getPackedValue());
            androidEdgeEffectOverscrollEffect.scrollCycleInProgress = false;
            if (Velocity.m23691h(jM23694k2) > 0.0f) {
                EdgeEffectCompat.f5772a.m4018c(androidEdgeEffectOverscrollEffect.edgeEffectWrapper.m4032h(), MathKt.m151831d(Velocity.m23691h(jM23694k2)));
            } else if (Velocity.m23691h(jM23694k2) < 0.0f) {
                EdgeEffectCompat.f5772a.m4018c(androidEdgeEffectOverscrollEffect.edgeEffectWrapper.m4034j(), -MathKt.m151831d(Velocity.m23691h(jM23694k2)));
            }
            if (Velocity.m23692i(jM23694k2) > 0.0f) {
                EdgeEffectCompat.f5772a.m4018c(androidEdgeEffectOverscrollEffect.edgeEffectWrapper.m4036l(), MathKt.m151831d(Velocity.m23692i(jM23694k2)));
            } else if (Velocity.m23692i(jM23694k2) < 0.0f) {
                EdgeEffectCompat.f5772a.m4018c(androidEdgeEffectOverscrollEffect.edgeEffectWrapper.m4030f(), -MathKt.m151831d(Velocity.m23692i(jM23694k2)));
            }
            if (!Velocity.m23690g(jM23694k2, Velocity.INSTANCE.m23699a())) {
                androidEdgeEffectOverscrollEffect.m3813k();
            }
            androidEdgeEffectOverscrollEffect.m3800h();
            return Unit.f175455a;
        }
        ResultKt.m150695b(objInvoke);
        if (Size.m17539k(this.containerSize)) {
            Object objM23685b = Velocity.m23685b(j3);
            androidEdgeEffectOverscrollEffect$applyToFling$1.f5445p = 1;
            if (function2.invoke(objM23685b, androidEdgeEffectOverscrollEffect$applyToFling$1) == objF) {
                return objF;
            }
            return Unit.f175455a;
        }
        if (Velocity.m23691h(j3) > 0.0f && this.edgeEffectWrapper.m4043t()) {
            EdgeEffectCompat.f5772a.m4018c(this.edgeEffectWrapper.m4032h(), MathKt.m151831d(Velocity.m23691h(j3)));
            fM23691h = Velocity.m23691h(j3);
        } else if (Velocity.m23691h(j3) >= 0.0f || !this.edgeEffectWrapper.m4046w()) {
            fM23691h = 0.0f;
        } else {
            EdgeEffectCompat.f5772a.m4018c(this.edgeEffectWrapper.m4034j(), -MathKt.m151831d(Velocity.m23691h(j3)));
            fM23691h = Velocity.m23691h(j3);
        }
        if (Velocity.m23692i(j3) > 0.0f && this.edgeEffectWrapper.m4028A()) {
            EdgeEffectCompat.f5772a.m4018c(this.edgeEffectWrapper.m4036l(), MathKt.m151831d(Velocity.m23692i(j3)));
            fM23692i = Velocity.m23692i(j3);
        } else if (Velocity.m23692i(j3) >= 0.0f || !this.edgeEffectWrapper.m4040q()) {
            fM23692i = 0.0f;
        } else {
            EdgeEffectCompat.f5772a.m4018c(this.edgeEffectWrapper.m4030f(), -MathKt.m151831d(Velocity.m23692i(j3)));
            fM23692i = Velocity.m23692i(j3);
        }
        long jM23700a = VelocityKt.m23700a(fM23691h, fM23692i);
        if (!Velocity.m23690g(jM23700a, Velocity.INSTANCE.m23699a())) {
            m3813k();
        }
        jM23694k = Velocity.m23694k(j3, jM23700a);
        Object objM23685b2 = Velocity.m23685b(jM23694k);
        androidEdgeEffectOverscrollEffect$applyToFling$1.f5441l = this;
        androidEdgeEffectOverscrollEffect$applyToFling$1.f5442m = jM23694k;
        androidEdgeEffectOverscrollEffect$applyToFling$1.f5445p = 2;
        objInvoke = function2.invoke(objM23685b2, androidEdgeEffectOverscrollEffect$applyToFling$1);
        if (objInvoke == objF) {
            return objF;
        }
        androidEdgeEffectOverscrollEffect = this;
        jM23694k2 = Velocity.m23694k(jM23694k, ((Velocity) objInvoke).getPackedValue());
        androidEdgeEffectOverscrollEffect.scrollCycleInProgress = false;
        if (Velocity.m23691h(jM23694k2) > 0.0f) {
            EdgeEffectCompat.f5772a.m4018c(androidEdgeEffectOverscrollEffect.edgeEffectWrapper.m4032h(), MathKt.m151831d(Velocity.m23691h(jM23694k2)));
        } else if (Velocity.m23691h(jM23694k2) < 0.0f) {
            EdgeEffectCompat.f5772a.m4018c(androidEdgeEffectOverscrollEffect.edgeEffectWrapper.m4034j(), -MathKt.m151831d(Velocity.m23691h(jM23694k2)));
        }
        if (Velocity.m23692i(jM23694k2) > 0.0f) {
            EdgeEffectCompat.f5772a.m4018c(androidEdgeEffectOverscrollEffect.edgeEffectWrapper.m4036l(), MathKt.m151831d(Velocity.m23692i(jM23694k2)));
        } else if (Velocity.m23692i(jM23694k2) < 0.0f) {
            EdgeEffectCompat.f5772a.m4018c(androidEdgeEffectOverscrollEffect.edgeEffectWrapper.m4030f(), -MathKt.m151831d(Velocity.m23692i(jM23694k2)));
        }
        if (!Velocity.m23690g(jM23694k2, Velocity.INSTANCE.m23699a())) {
            androidEdgeEffectOverscrollEffect.m3813k();
        }
        androidEdgeEffectOverscrollEffect.m3800h();
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: i */
    public final long m3811i() {
        Offset offset = this.pointerPosition;
        long packedValue = offset != null ? offset.getPackedValue() : SizeKt.m17545b(this.containerSize);
        return OffsetKt.m17475a(Offset.m17462m(packedValue) / Size.m17537i(this.containerSize), Offset.m17463n(packedValue) / Size.m17535g(this.containerSize));
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final MutableState getRedrawSignal() {
        return this.redrawSignal;
    }

    /* JADX INFO: renamed from: k */
    public final void m3813k() {
        if (this.invalidationEnabled) {
            this.redrawSignal.setValue(Unit.f175455a);
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m3814r(long size) {
        boolean zM17534f = Size.m17534f(this.containerSize, Size.INSTANCE.m17543b());
        boolean zM17534f2 = Size.m17534f(size, this.containerSize);
        this.containerSize = size;
        if (!zM17534f2) {
            this.edgeEffectWrapper.m4029B(IntSizeKt.m23642a(MathKt.m151831d(Size.m17537i(size)), MathKt.m151831d(Size.m17535g(size))));
        }
        if (zM17534f || zM17534f2) {
            return;
        }
        m3813k();
        m3800h();
    }
}
