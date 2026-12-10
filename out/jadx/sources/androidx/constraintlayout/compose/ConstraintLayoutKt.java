package androidx.constraintlayout.compose;

import android.util.Log;
import androidx.compose.p005ui.graphics.GraphicsLayerScope;
import androidx.compose.p005ui.graphics.TransformOriginKt;
import androidx.compose.p005ui.layout.LayoutIdKt;
import androidx.compose.p005ui.layout.Measurable;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.p005ui.unit.IntOffset;
import androidx.compose.p005ui.unit.IntOffsetKt;
import androidx.compose.runtime.MutableState;
import androidx.constraintlayout.core.state.WidgetFrame;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import com.json.C13832nb;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000d\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0017\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a0\u0010\u0010\u001a\u00020\u000f*\u00020\b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0000ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a%\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0013\u0010\u001a\u001a\u00020\u0003*\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\"\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e*\f\b\u0000\u0010!\"\u00020 2\u00020 *\f\b\u0000\u0010#\"\u00020\"2\u00020\"\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006&²\u0006\u000e\u0010$\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010%\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002"}, m150671d2 = {"", "m", "()Ljava/lang/Object;", "", "jsonContent", "Landroidx/constraintlayout/compose/ConstraintSet;", "e", "(Ljava/lang/String;)Landroidx/constraintlayout/compose/ConstraintSet;", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "Landroidx/compose/ui/layout/Placeable;", "placeable", "Landroidx/constraintlayout/core/state/WidgetFrame;", "frame", "Landroidx/compose/ui/unit/IntOffset;", "offset", "", C13832nb.f102296q, "(Landroidx/compose/ui/layout/Placeable$PlacementScope;Landroidx/compose/ui/layout/Placeable;Landroidx/constraintlayout/core/state/WidgetFrame;J)V", "Landroidx/constraintlayout/compose/State;", "state", "", "Landroidx/compose/ui/layout/Measurable;", "measurables", "l", "(Landroidx/constraintlayout/compose/State;Ljava/util/List;)V", "Landroidx/constraintlayout/core/widgets/ConstraintWidget;", TtmlNode.TAG_P, "(Landroidx/constraintlayout/core/widgets/ConstraintWidget;)Ljava/lang/String;", "", "a", "Z", "DEBUG", "Landroidx/constraintlayout/core/state/Dimension;", "SolverDimension", "Landroidx/constraintlayout/core/state/State;", "SolverState", "startConstraint", "endConstraint", "constraintlayout-compose_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ConstraintLayoutKt {

    /* JADX INFO: renamed from: a */
    private static final boolean f31080a = false;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final ConstraintSet m23990a(MutableState mutableState) {
        return (ConstraintSet) mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m23991b(MutableState mutableState, ConstraintSet constraintSet) {
        mutableState.setValue(constraintSet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final ConstraintSet m23992c(MutableState mutableState) {
        return (ConstraintSet) mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final void m23993d(MutableState mutableState, ConstraintSet constraintSet) {
        mutableState.setValue(constraintSet);
    }

    /* JADX INFO: renamed from: e */
    public static final ConstraintSet m23994e(String str) {
        return new JSONConstraintSet(str, null, null, 6, null);
    }

    /* JADX INFO: renamed from: l */
    public static final void m24001l(State state, List list) {
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            Measurable measurable = (Measurable) list.get(i3);
            Object objM19666a = LayoutIdKt.m19666a(measurable);
            if (objM19666a == null && (objM19666a = ConstraintLayoutTagKt.m24030a(measurable)) == null) {
                objM19666a = m24002m();
            }
            state.m24969s(objM19666a.toString(), measurable);
            Object objM24031b = ConstraintLayoutTagKt.m24031b(measurable);
            if (objM24031b != null && (objM24031b instanceof String) && (objM19666a instanceof String)) {
                state.m24948A((String) objM19666a, (String) objM24031b);
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public static final Object m24002m() {
        return new Object() { // from class: androidx.constraintlayout.compose.ConstraintLayoutKt$createId$1
        };
    }

    /* JADX INFO: renamed from: n */
    public static final void m24003n(Placeable.PlacementScope placementScope, Placeable placeable, final WidgetFrame widgetFrame, long j3) {
        if (widgetFrame.f32871r != 8) {
            if (widgetFrame.m25073n()) {
                Placeable.PlacementScope.m19799k(placementScope, placeable, IntOffsetKt.m23610a(widgetFrame.f32855b - IntOffset.m23601h(j3), widgetFrame.f32856c - IntOffset.m23602i(j3)), 0.0f, 2, null);
                return;
            } else {
                placementScope.m19815v(placeable, widgetFrame.f32855b - IntOffset.m23601h(j3), widgetFrame.f32856c - IntOffset.m23602i(j3), Float.isNaN(widgetFrame.f32866m) ? 0.0f : widgetFrame.f32866m, new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.constraintlayout.compose.ConstraintLayoutKt$placeWithFrameTransform$layerBlock$1
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m24016b(GraphicsLayerScope graphicsLayerScope) {
                        if (!Float.isNaN(widgetFrame.f32859f) || !Float.isNaN(widgetFrame.f32860g)) {
                            graphicsLayerScope.mo17926d0(TransformOriginKt.m18219a(Float.isNaN(widgetFrame.f32859f) ? 0.5f : widgetFrame.f32859f, Float.isNaN(widgetFrame.f32860g) ? 0.5f : widgetFrame.f32860g));
                        }
                        if (!Float.isNaN(widgetFrame.f32861h)) {
                            graphicsLayerScope.mo17928f(widgetFrame.f32861h);
                        }
                        if (!Float.isNaN(widgetFrame.f32862i)) {
                            graphicsLayerScope.mo17929g(widgetFrame.f32862i);
                        }
                        if (!Float.isNaN(widgetFrame.f32863j)) {
                            graphicsLayerScope.mo17930h(widgetFrame.f32863j);
                        }
                        if (!Float.isNaN(widgetFrame.f32864k)) {
                            graphicsLayerScope.mo17934l(widgetFrame.f32864k);
                        }
                        if (!Float.isNaN(widgetFrame.f32865l)) {
                            graphicsLayerScope.mo17925d(widgetFrame.f32865l);
                        }
                        if (!Float.isNaN(widgetFrame.f32866m)) {
                            graphicsLayerScope.mo17938u(widgetFrame.f32866m);
                        }
                        if (!Float.isNaN(widgetFrame.f32867n) || !Float.isNaN(widgetFrame.f32868o)) {
                            graphicsLayerScope.mo17931i(Float.isNaN(widgetFrame.f32867n) ? 1.0f : widgetFrame.f32867n);
                            graphicsLayerScope.mo17933k(Float.isNaN(widgetFrame.f32868o) ? 1.0f : widgetFrame.f32868o);
                        }
                        if (Float.isNaN(widgetFrame.f32869p)) {
                            return;
                        }
                        graphicsLayerScope.mo17924c(widgetFrame.f32869p);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m24016b((GraphicsLayerScope) obj);
                        return Unit.f175455a;
                    }
                });
                return;
            }
        }
        if (f31080a) {
            Log.d("CCL", "Widget: " + widgetFrame.m25070i() + " is Gone. Skipping placement.");
        }
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ void m24004o(Placeable.PlacementScope placementScope, Placeable placeable, WidgetFrame widgetFrame, long j3, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            j3 = IntOffset.INSTANCE.m23609a();
        }
        m24003n(placementScope, placeable, widgetFrame, j3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final String m24005p(ConstraintWidget constraintWidget) {
        return constraintWidget.m25319v() + " width " + constraintWidget.m25267a0() + " minWidth " + constraintWidget.m25239L() + " maxWidth " + constraintWidget.m25235J() + " height " + constraintWidget.m25330z() + " minHeight " + constraintWidget.m25237K() + " maxHeight " + constraintWidget.m25233I() + " HDB " + constraintWidget.m25225C() + " VDB " + constraintWidget.m25261X() + " MCW " + constraintWidget.f33094w + " MCH " + constraintWidget.f33096x + " percentW " + constraintWidget.f33006B + " percentH " + constraintWidget.f33012E;
    }
}
