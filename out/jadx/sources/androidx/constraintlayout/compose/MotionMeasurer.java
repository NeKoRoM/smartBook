package androidx.constraintlayout.compose;

import android.graphics.Matrix;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.geometry.Size;
import androidx.compose.p005ui.geometry.SizeKt;
import androidx.compose.p005ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.PathEffect;
import androidx.compose.p005ui.graphics.drawscope.DrawScope;
import androidx.compose.p005ui.graphics.drawscope.Stroke;
import androidx.compose.p005ui.layout.LayoutIdKt;
import androidx.compose.p005ui.layout.Measurable;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.Constraints;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.IntSizeKt;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.state.CorePixelDp;
import androidx.constraintlayout.core.state.WidgetFrame;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred
@ExperimentalMotionApi
@Metadata(m150670d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J8\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J,\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018Jb\u0010\"\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u0016H\u0002ø\u0001\u0000¢\u0006\u0004\b\"\u0010#J;\u0010,\u001a\u00020\u000f2\n\u0010&\u001a\u00060$j\u0002`%2\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)2\u0006\u0010 \u001a\u00020)2\u0006\u0010+\u001a\u00020\u0006H\u0002¢\u0006\u0004\b,\u0010-J;\u00105\u001a\u00020\u000f*\u00020.2\u0006\u0010/\u001a\u00020\u001f2\u0006\u00100\u001a\u00020\u001f2\u0006\u00102\u001a\u0002012\u0006\u00103\u001a\u00020\u00162\u0006\u00104\u001a\u00020\u0016H\u0002¢\u0006\u0004\b5\u00106J.\u0010<\u001a\u00020\u000f*\u00020.2\u0006\u00107\u001a\u0002012\u0006\u00109\u001a\u0002082\u0006\u0010;\u001a\u00020:H\u0002ø\u0001\u0000¢\u0006\u0004\b<\u0010=Jh\u0010@\u001a\u00020?2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001d2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010>\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014ø\u0001\u0000¢\u0006\u0004\b@\u0010AJ\u0019\u0010B\u001a\u00020\u000f2\n\u0010&\u001a\u00060$j\u0002`%¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u00020\u000fH\u0016¢\u0006\u0004\bD\u0010EJ/\u0010H\u001a\u00020\u000f*\u00020.2\b\b\u0002\u0010F\u001a\u00020\u00162\b\b\u0002\u0010G\u001a\u00020\u00162\b\b\u0002\u00104\u001a\u00020\u0016¢\u0006\u0004\bH\u0010IJ\r\u0010J\u001a\u00020\u000f¢\u0006\u0004\bJ\u0010EJ5\u0010M\u001a\u00020\u000f2\u0006\u0010K\u001a\u00020\b2\u0006\u0010L\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\bM\u0010NR\u0014\u0010Q\u001a\u00020\u00168\u0002X\u0082D¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010S\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010BR\u0017\u0010\u001e\u001a\u00020T8\u0006¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bW\u0010XR\u001e\u0010[\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\bY\u0010Z\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\\"}, m150671d2 = {"Landroidx/constraintlayout/compose/MotionMeasurer;", "Landroidx/constraintlayout/compose/Measurer;", "Landroidx/compose/ui/unit/Density;", "density", "<init>", "(Landroidx/compose/ui/unit/Density;)V", "", "optimizationLevel", "Landroidx/constraintlayout/compose/ConstraintSet;", "constraintSet", "", "Landroidx/compose/ui/layout/Measurable;", "measurables", "Landroidx/compose/ui/unit/Constraints;", "constraints", "", "I", "(ILandroidx/constraintlayout/compose/ConstraintSet;Ljava/util/List;J)V", "Landroidx/constraintlayout/compose/CompositionSource;", "source", "Landroidx/constraintlayout/compose/ShouldInvalidateCallback;", "invalidateOnConstraintsCallback", "", "J", "(JLandroidx/constraintlayout/compose/CompositionSource;Landroidx/constraintlayout/compose/ShouldInvalidateCallback;)Z", "Landroidx/compose/ui/unit/LayoutDirection;", "layoutDirection", "constraintSetStart", "constraintSetEnd", "Landroidx/constraintlayout/compose/TransitionImpl;", "transition", "", NotificationCompat.CATEGORY_PROGRESS, "remeasure", "L", "(JLandroidx/compose/ui/unit/LayoutDirection;Landroidx/constraintlayout/compose/ConstraintSet;Landroidx/constraintlayout/compose/ConstraintSet;Landroidx/constraintlayout/compose/TransitionImpl;Ljava/util/List;IFZ)V", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "json", "", "location", "", "types", "count", "E", "(Ljava/lang/StringBuilder;[F[I[II)V", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "parentWidth", "parentHeight", "Landroidx/constraintlayout/core/state/WidgetFrame;", "startFrame", "drawPath", "drawKeyPositions", "D", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;FFLandroidx/constraintlayout/core/state/WidgetFrame;ZZ)V", "frame", "Landroidx/compose/ui/graphics/PathEffect;", "pathEffect", "Landroidx/compose/ui/graphics/Color;", "color", "C", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;Landroidx/constraintlayout/core/state/WidgetFrame;Landroidx/compose/ui/graphics/PathEffect;J)V", "compositionSource", "Landroidx/compose/ui/unit/IntSize;", "K", "(JLandroidx/compose/ui/unit/LayoutDirection;Landroidx/constraintlayout/compose/ConstraintSet;Landroidx/constraintlayout/compose/ConstraintSet;Landroidx/constraintlayout/compose/TransitionImpl;Ljava/util/List;IFLandroidx/constraintlayout/compose/CompositionSource;Landroidx/constraintlayout/compose/ShouldInvalidateCallback;)J", "F", "(Ljava/lang/StringBuilder;)V", "e", "()V", "drawBounds", "drawPaths", "B", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;ZZZ)V", "A", "start", TtmlNode.END, "H", "(Landroidx/constraintlayout/compose/ConstraintSet;Landroidx/constraintlayout/compose/ConstraintSet;Landroidx/compose/ui/unit/LayoutDirection;Landroidx/constraintlayout/compose/TransitionImpl;F)V", "l", "Z", "DEBUG", "m", "lastProgressInInterpolation", "Landroidx/constraintlayout/core/state/Transition;", C13832nb.f102296q, "Landroidx/constraintlayout/core/state/Transition;", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "()Landroidx/constraintlayout/core/state/Transition;", "o", "Landroidx/compose/ui/unit/Constraints;", "oldConstraints", "constraintlayout-compose_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class MotionMeasurer extends Measurer {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final boolean DEBUG;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private float lastProgressInInterpolation;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final androidx.constraintlayout.core.state.Transition transition;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private Constraints oldConstraints;

    public MotionMeasurer(final Density density) {
        super(density);
        this.transition = new androidx.constraintlayout.core.state.Transition(new CorePixelDp() { // from class: androidx.constraintlayout.compose.e
            @Override // androidx.constraintlayout.core.state.CorePixelDp
            /* JADX INFO: renamed from: a */
            public final float mo24362a(float f3) {
                return MotionMeasurer.m24229M(density, f3);
            }
        });
    }

    /* JADX INFO: renamed from: C */
    private final void m24223C(DrawScope drawScope, WidgetFrame widgetFrame, PathEffect pathEffect, long j3) {
        if (widgetFrame.m25073n()) {
            DrawScope.CC.m18473o(drawScope, j3, OffsetKt.m17475a(widgetFrame.f32855b, widgetFrame.f32856c), SizeKt.m17544a(widgetFrame.m25083y(), widgetFrame.m25072k()), 0.0f, new Stroke(3.0f, 0.0f, 0, 0, pathEffect, 14, null), null, 0, 104, null);
            return;
        }
        Matrix matrix = new Matrix();
        if (!Float.isNaN(widgetFrame.f32863j)) {
            matrix.preRotate(widgetFrame.f32863j, widgetFrame.m25066e(), widgetFrame.m25067f());
        }
        matrix.preScale(Float.isNaN(widgetFrame.f32867n) ? 1.0f : widgetFrame.f32867n, Float.isNaN(widgetFrame.f32868o) ? 1.0f : widgetFrame.f32868o, widgetFrame.m25066e(), widgetFrame.m25067f());
        int i3 = widgetFrame.f32855b;
        int i4 = widgetFrame.f32856c;
        int i5 = widgetFrame.f32857d;
        int i6 = widgetFrame.f32858e;
        float[] fArr = {i3, i4, i5, i4, i5, i6, i3, i6};
        matrix.mapPoints(fArr);
        DrawScope.CC.m18468j(drawScope, j3, OffsetKt.m17475a(fArr[0], fArr[1]), OffsetKt.m17475a(fArr[2], fArr[3]), 3.0f, 0, pathEffect, 0.0f, null, 0, 464, null);
        DrawScope.CC.m18468j(drawScope, j3, OffsetKt.m17475a(fArr[2], fArr[3]), OffsetKt.m17475a(fArr[4], fArr[5]), 3.0f, 0, pathEffect, 0.0f, null, 0, 464, null);
        DrawScope.CC.m18468j(drawScope, j3, OffsetKt.m17475a(fArr[4], fArr[5]), OffsetKt.m17475a(fArr[6], fArr[7]), 3.0f, 0, pathEffect, 0.0f, null, 0, 464, null);
        DrawScope.CC.m18468j(drawScope, j3, OffsetKt.m17475a(fArr[6], fArr[7]), OffsetKt.m17475a(fArr[0], fArr[1]), 3.0f, 0, pathEffect, 0.0f, null, 0, 464, null);
    }

    /* JADX INFO: renamed from: D */
    private final void m24224D(DrawScope drawScope, float f3, float f4, WidgetFrame widgetFrame, boolean z2, boolean z3) {
        new MotionRenderDebug(23.0f).m24242a(AndroidCanvas_androidKt.m17580d(drawScope.getDrawContext().mo18442e()), this.transition.m25017y(widgetFrame.f32854a.f33078o), 1000, (int) f3, (int) f4, z2, z3);
    }

    /* JADX INFO: renamed from: E */
    private final void m24225E(StringBuilder json, float[] location, int[] types, int[] progress, int count) {
        if (count == 0) {
            return;
        }
        json.append("keyTypes : [");
        for (int i3 = 0; i3 < count; i3++) {
            int i4 = types[i3];
            StringBuilder sb = new StringBuilder();
            sb.append(' ');
            sb.append(i4);
            sb.append(',');
            json.append(sb.toString());
        }
        json.append("],\n");
        json.append("keyPos : [");
        int i5 = count * 2;
        for (int i6 = 0; i6 < i5; i6++) {
            float f3 = location[i6];
            StringBuilder sb2 = new StringBuilder();
            sb2.append(' ');
            sb2.append(f3);
            sb2.append(',');
            json.append(sb2.toString());
        }
        json.append("],\n ");
        json.append("keyFrames : [");
        for (int i7 = 0; i7 < count; i7++) {
            int i8 = progress[i7];
            StringBuilder sb3 = new StringBuilder();
            sb3.append(' ');
            sb3.append(i8);
            sb3.append(',');
            json.append(sb3.toString());
        }
        json.append("],\n ");
    }

    /* JADX INFO: renamed from: I */
    private final void m24226I(int optimizationLevel, ConstraintSet constraintSet, List measurables, long constraints) {
        String string;
        Object objM19666a;
        getState().m24971u();
        constraintSet.mo24036j(getState(), measurables);
        ConstraintLayoutKt.m24001l(getState(), measurables);
        getState().m24953a(getRoot());
        ArrayList arrayListM25465z1 = getRoot().m25465z1();
        int size = arrayListM25465z1.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((ConstraintWidget) arrayListM25465z1.get(i3)).m25230G0(true);
        }
        m24117d(constraints);
        getRoot().m25366j2();
        if (this.DEBUG) {
            getRoot().m25236J0("ConstraintLayout");
            ArrayList arrayListM25465z2 = getRoot().m25465z1();
            int size2 = arrayListM25465z2.size();
            for (int i4 = 0; i4 < size2; i4++) {
                ConstraintWidget constraintWidget = (ConstraintWidget) arrayListM25465z2.get(i4);
                Object objM25316u = constraintWidget.m25316u();
                Measurable measurable = objM25316u instanceof Measurable ? (Measurable) objM25316u : null;
                if (measurable == null || (objM19666a = LayoutIdKt.m19666a(measurable)) == null || (string = objM19666a.toString()) == null) {
                    string = "NOTAG";
                }
                constraintWidget.m25236J0(string);
            }
        }
        getRoot().m25362f2(optimizationLevel);
        getRoot().m25359a2(0, 0, 0, 0, 0, 0, 0, 0, 0);
    }

    /* JADX INFO: renamed from: J */
    private final boolean m24227J(long constraints, CompositionSource source, ShouldInvalidateCallback invalidateOnConstraintsCallback) {
        if (this.transition.m24992H() || getFrameCache().isEmpty()) {
            return true;
        }
        Constraints constraints2 = this.oldConstraints;
        if (constraints2 != null && invalidateOnConstraintsCallback != null) {
            Intrinsics.m151741g(constraints2);
            if (invalidateOnConstraintsCallback.mo24090a(constraints2.getValue(), constraints)) {
                return true;
            }
        } else if ((Constraints.m23515i(constraints) && !getState().m24972v(Constraints.m23517k(constraints))) || (Constraints.m23516j(constraints) && !getState().m24973w(Constraints.m23518l(constraints)))) {
            return true;
        }
        return source == CompositionSource.Content;
    }

    /* JADX INFO: renamed from: L */
    private final void m24228L(long constraints, LayoutDirection layoutDirection, ConstraintSet constraintSetStart, ConstraintSet constraintSetEnd, TransitionImpl transition, List measurables, int optimizationLevel, float progress, boolean remeasure) {
        WidgetFrame widgetFrameM25012t;
        this.lastProgressInInterpolation = progress;
        int i3 = 0;
        if (remeasure) {
            this.transition.m25005m();
            m24132y();
            getState().m24952E(Constraints.m23516j(constraints) ? androidx.constraintlayout.core.state.Dimension.m24920b(Constraints.m23518l(constraints)) : androidx.constraintlayout.core.state.Dimension.m24926h().m24934o(Constraints.m23520n(constraints)));
            getState().m24963m(Constraints.m23515i(constraints) ? androidx.constraintlayout.core.state.Dimension.m24920b(Constraints.m23517k(constraints)) : androidx.constraintlayout.core.state.Dimension.m24926h().m24934o(Constraints.m23519m(constraints)));
            getState().m24259I(constraints);
            getState().m24976z(layoutDirection == LayoutDirection.Rtl);
            m24226I(optimizationLevel, constraintSetStart, measurables, constraints);
            this.transition.m24998N(getRoot(), 0);
            m24226I(optimizationLevel, constraintSetEnd, measurables, constraints);
            this.transition.m24998N(getRoot(), 1);
            if (transition != null) {
                transition.m24280e(this.transition);
            }
        } else {
            ConstraintLayoutKt.m24001l(getState(), measurables);
        }
        this.transition.m24991G(getRoot().m25267a0(), getRoot().m25330z(), progress);
        getRoot().m25310r1(this.transition.m25015w());
        getRoot().m25253S0(this.transition.m25014v());
        ArrayList arrayListM25465z1 = getRoot().m25465z1();
        int size = arrayListM25465z1.size();
        while (true) {
            if (i3 >= size) {
                break;
            }
            ConstraintWidget constraintWidget = (ConstraintWidget) arrayListM25465z1.get(i3);
            Object objM25316u = constraintWidget.m25316u();
            Measurable measurable = objM25316u instanceof Measurable ? (Measurable) objM25316u : null;
            if (measurable != null && (widgetFrameM25012t = this.transition.m25012t(constraintWidget)) != null) {
                getPlaceables().put(measurable, measurable.mo19637f0(Constraints.INSTANCE.m23527c(widgetFrameM25012t.m25083y(), widgetFrameM25012t.m25072k())));
                getFrameCache().put(measurable, widgetFrameM25012t);
            }
            i3++;
        }
        LayoutInformationReceiver layoutInformationReceiver = getLayoutInformationReceiver();
        if ((layoutInformationReceiver != null ? layoutInformationReceiver.getLayoutInformationMode() : null) == LayoutInfoFlags.BOUNDS) {
            mo24118e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M */
    public static final float m24229M(Density density, float f3) {
        return density.mo4383D1(C1840Dp.m23553h(f3));
    }

    /* JADX INFO: renamed from: A */
    public final void m24231A() {
        this.transition.m25005m();
        getFrameCache().clear();
    }

    /* JADX INFO: renamed from: B */
    public final void m24232B(DrawScope drawScope, boolean z2, boolean z3, boolean z4) {
        PathEffect pathEffectM18039a = PathEffect.INSTANCE.m18039a(new float[]{10.0f, 10.0f}, 0.0f);
        ArrayList arrayListM25465z1 = getRoot().m25465z1();
        int size = arrayListM25465z1.size();
        for (int i3 = 0; i3 < size; i3++) {
            ConstraintWidget constraintWidget = (ConstraintWidget) arrayListM25465z1.get(i3);
            WidgetFrame widgetFrameM24985A = this.transition.m24985A(constraintWidget);
            WidgetFrame widgetFrameM25010r = this.transition.m25010r(constraintWidget);
            if (z2) {
                Color.Companion companion = Color.INSTANCE;
                m24223C(drawScope, widgetFrameM24985A, pathEffectM18039a, companion.m17838b());
                m24223C(drawScope, widgetFrameM25010r, pathEffectM18039a, companion.m17838b());
                drawScope.getDrawContext().getTransform().mo18450b(2.0f, 2.0f);
                try {
                    m24223C(drawScope, widgetFrameM24985A, pathEffectM18039a, companion.m17843g());
                    m24223C(drawScope, widgetFrameM25010r, pathEffectM18039a, companion.m17843g());
                    drawScope.getDrawContext().getTransform().mo18450b(-2.0f, -2.0f);
                } catch (Throwable th) {
                    drawScope.getDrawContext().getTransform().mo18450b(-2.0f, -2.0f);
                    throw th;
                }
            }
            m24224D(drawScope, Size.m17537i(drawScope.mo18415b()), Size.m17535g(drawScope.mo18415b()), widgetFrameM24985A, z3, z4);
        }
    }

    /* JADX INFO: renamed from: F */
    public final void m24233F(StringBuilder json) {
        json.append("  root: {");
        json.append("interpolated: { left:  0,");
        json.append("  top:  0,");
        json.append("  right:   " + getRoot().m25267a0() + " ,");
        json.append("  bottom:  " + getRoot().m25330z() + " ,");
        json.append(" } }");
    }

    /* JADX INFO: renamed from: G, reason: from getter */
    public final androidx.constraintlayout.core.state.Transition getTransition() {
        return this.transition;
    }

    /* JADX INFO: renamed from: H */
    public final void m24235H(ConstraintSet start, ConstraintSet end, LayoutDirection layoutDirection, TransitionImpl transition, float progress) {
        m24231A();
        getState().m24976z(layoutDirection == LayoutDirection.Rtl);
        start.mo24036j(getState(), CollectionsKt.m151042n());
        start.mo24037k(this.transition, 0);
        getState().m24953a(getRoot());
        this.transition.m24998N(getRoot(), 0);
        start.mo24036j(getState(), CollectionsKt.m151042n());
        end.mo24037k(this.transition, 1);
        getState().m24953a(getRoot());
        this.transition.m24998N(getRoot(), 1);
        this.transition.m24991G(0, 0, progress);
        transition.m24279d(this.transition);
    }

    /* JADX INFO: renamed from: K */
    public final long m24236K(long constraints, LayoutDirection layoutDirection, ConstraintSet constraintSetStart, ConstraintSet constraintSetEnd, TransitionImpl transition, List measurables, int optimizationLevel, float progress, CompositionSource compositionSource, ShouldInvalidateCallback invalidateOnConstraintsCallback) {
        LayoutInformationReceiver layoutInformationReceiver;
        LayoutInformationReceiver layoutInformationReceiver2;
        boolean zM24227J = m24227J(constraints, compositionSource, invalidateOnConstraintsCallback);
        if (this.lastProgressInInterpolation != progress || ((((layoutInformationReceiver = getLayoutInformationReceiver()) == null || layoutInformationReceiver.getForcedWidth() != Integer.MIN_VALUE) && ((layoutInformationReceiver2 = getLayoutInformationReceiver()) == null || layoutInformationReceiver2.getForcedHeight() != Integer.MIN_VALUE)) || zM24227J)) {
            m24228L(constraints, layoutDirection, constraintSetStart, constraintSetEnd, transition, measurables, optimizationLevel, progress, zM24227J);
        }
        this.oldConstraints = Constraints.m23507a(constraints);
        return IntSizeKt.m23642a(getRoot().m25267a0(), getRoot().m25330z());
    }

    @Override // androidx.constraintlayout.compose.Measurer
    /* JADX INFO: renamed from: e */
    public void mo24118e() {
        StringBuilder sb = new StringBuilder();
        sb.append("{ ");
        m24233F(sb);
        int[] iArr = new int[50];
        int[] iArr2 = new int[50];
        float[] fArr = new float[100];
        ArrayList arrayListM25465z1 = getRoot().m25465z1();
        int size = arrayListM25465z1.size();
        for (int i3 = 0; i3 < size; i3++) {
            ConstraintWidget constraintWidget = (ConstraintWidget) arrayListM25465z1.get(i3);
            WidgetFrame widgetFrameM24986B = this.transition.m24986B(constraintWidget.f33078o);
            WidgetFrame widgetFrameM25011s = this.transition.m25011s(constraintWidget.f33078o);
            WidgetFrame widgetFrameM25013u = this.transition.m25013u(constraintWidget.f33078o);
            float[] fArrM25018z = this.transition.m25018z(constraintWidget.f33078o);
            int iM25016x = this.transition.m25016x(constraintWidget.f33078o, fArr, iArr, iArr2);
            sb.append(' ' + constraintWidget.f33078o + ": {");
            sb.append(" interpolated : ");
            widgetFrameM25013u.m25075p(sb, true);
            sb.append(", start : ");
            widgetFrameM24986B.m25074o(sb);
            sb.append(", end : ");
            widgetFrameM25011s.m25074o(sb);
            m24225E(sb, fArr, iArr, iArr2, iM25016x);
            sb.append(" path : [");
            for (float f3 : fArrM25018z) {
                sb.append(' ' + f3 + " ,");
            }
            sb.append(" ] ");
            sb.append("}, ");
        }
        sb.append(" }");
        LayoutInformationReceiver layoutInformationReceiver = getLayoutInformationReceiver();
        if (layoutInformationReceiver != null) {
            layoutInformationReceiver.mo24066c(sb.toString());
        }
    }
}
