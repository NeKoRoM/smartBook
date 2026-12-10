package androidx.constraintlayout.compose;

import android.util.Log;
import androidx.collection.IntIntPair;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.foundation.text.BasicTextKt;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.draw.ClipKt;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.geometry.Size;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.ColorKt;
import androidx.compose.p005ui.graphics.drawscope.DrawScope;
import androidx.compose.p005ui.layout.AlignmentLineKt;
import androidx.compose.p005ui.layout.LayoutIdKt;
import androidx.compose.p005ui.layout.Measurable;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.res.PainterResources_androidKt;
import androidx.compose.p005ui.text.TextStyle;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.Constraints;
import androidx.compose.p005ui.unit.ConstraintsKt;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.IntSizeKt;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.p005ui.unit.TextUnit;
import androidx.compose.p005ui.unit.TextUnitKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.state.ConstraintSetParser;
import androidx.constraintlayout.core.state.WidgetFrame;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.core.widgets.Guideline;
import androidx.constraintlayout.core.widgets.VirtualLayout;
import androidx.constraintlayout.core.widgets.analyzer.BasicMeasure;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.json.C13832nb;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0011\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006JO\u0010\u0013\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0019\u001a\u00020\u0018*\b\u0012\u0004\u0012\u00020\t0\u00152\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\"\u0010 \u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002ø\u0001\u0000¢\u0006\u0004\b \u0010!J&\u0010&\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\"2\b\b\u0002\u0010%\u001a\u00020$H\u0002ø\u0001\u0000¢\u0006\u0004\b&\u0010'J3\u0010,\u001a\u00020+2\"\u0010*\u001a\u001e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\"0(j\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\"`)H\u0002¢\u0006\u0004\b,\u0010-J\u001f\u0010.\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b.\u0010/J\u0017\u00102\u001a\u00020\u00182\b\u00101\u001a\u0004\u0018\u000100¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0018H\u0016¢\u0006\u0004\b4\u00105J>\u0010?\u001a\u00020>2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u00107\u001a\u0002062\u0006\u00109\u001a\u0002082\f\u0010<\u001a\b\u0012\u0004\u0012\u00020;0:2\u0006\u0010=\u001a\u00020\tø\u0001\u0000¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\u0018H\u0000¢\u0006\u0004\bA\u00105J\u001a\u0010B\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001dH\u0004ø\u0001\u0000¢\u0006\u0004\bB\u0010CJ\u001f\u0010E\u001a\u00020\u0018*\u00020D2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020;0:¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020\u0018H\u0016¢\u0006\u0004\bG\u00105J\u001b\u0010K\u001a\u00020\u0018*\u00020H2\u0006\u0010J\u001a\u00020IH\u0007¢\u0006\u0004\bK\u0010LJ\u0019\u0010N\u001a\u00020\u0018*\u00020M2\u0006\u0010J\u001a\u00020I¢\u0006\u0004\bN\u0010OJ\u000f\u0010P\u001a\u00020\u0018H\u0007¢\u0006\u0004\bP\u0010QR\u0016\u0010S\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010RR$\u0010X\u001a\u0004\u0018\u0001008\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b.\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u00103R\u001a\u0010]\u001a\u00020Y8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b2\u0010Z\u001a\u0004\b[\u0010\\R&\u0010c\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020_0^8\u0004X\u0084\u0004¢\u0006\f\n\u0004\bB\u0010`\u001a\u0004\ba\u0010bR&\u0010d\u001a\u0014\u0012\u0004\u0012\u00020\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00150^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010`R&\u0010g\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020e0^8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0019\u0010`\u001a\u0004\bf\u0010bR\u001a\u0010l\u001a\u00020h8\u0004X\u0084\u0004¢\u0006\f\n\u0004\bP\u0010i\u001a\u0004\bj\u0010kR\u0014\u0010n\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010mR\u0014\u0010o\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010mR\"\u0010J\u001a\u00020I8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010p\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tR&\u0010z\u001a\u0012\u0012\u0004\u0012\u00020v0uj\b\u0012\u0004\u0012\u00020v`w8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010yR\u0011\u0010}\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b{\u0010|R\u0011\u0010\u007f\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b~\u0010|\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0080\u0001"}, m150671d2 = {"Landroidx/constraintlayout/compose/Measurer;", "Landroidx/constraintlayout/core/widgets/analyzer/BasicMeasure$Measurer;", "Landroidx/constraintlayout/compose/DesignInfoProvider;", "Landroidx/compose/ui/unit/Density;", "density", "<init>", "(Landroidx/compose/ui/unit/Density;)V", "Landroidx/constraintlayout/core/widgets/ConstraintWidget$DimensionBehaviour;", "dimensionBehaviour", "", "dimension", "matchConstraintDefaultDimension", "measureStrategy", "", "otherDimensionResolved", "currentDimensionResolved", "rootMaxConstraint", "", "outConstraints", "v", "(Landroidx/constraintlayout/core/widgets/ConstraintWidget$DimensionBehaviour;IIIZZI[I)Z", "", "Landroidx/constraintlayout/core/widgets/analyzer/BasicMeasure$Measure;", "measure", "", "f", "([Ljava/lang/Integer;Landroidx/constraintlayout/core/widgets/analyzer/BasicMeasure$Measure;)V", "Landroidx/constraintlayout/core/widgets/ConstraintWidget;", "constraintWidget", "Landroidx/compose/ui/unit/Constraints;", "constraints", "Landroidx/collection/IntIntPair;", "u", "(Landroidx/constraintlayout/core/widgets/ConstraintWidget;J)J", "", "str", "Landroidx/compose/ui/graphics/Color;", "defaultColor", "j", "(Ljava/lang/String;J)J", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "params", "Landroidx/compose/ui/text/TextStyle;", "t", "(Ljava/util/HashMap;)Landroidx/compose/ui/text/TextStyle;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/constraintlayout/core/widgets/ConstraintWidget;Landroidx/constraintlayout/core/widgets/analyzer/BasicMeasure$Measure;)V", "Landroidx/constraintlayout/compose/LayoutInformationReceiver;", "layoutReceiver", "c", "(Landroidx/constraintlayout/compose/LayoutInformationReceiver;)V", "e", "()V", "Landroidx/compose/ui/unit/LayoutDirection;", "layoutDirection", "Landroidx/constraintlayout/compose/ConstraintSet;", "constraintSet", "", "Landroidx/compose/ui/layout/Measurable;", "measurables", "optimizationLevel", "Landroidx/compose/ui/unit/IntSize;", "x", "(JLandroidx/compose/ui/unit/LayoutDirection;Landroidx/constraintlayout/compose/ConstraintSet;Ljava/util/List;I)J", "y", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(J)V", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "w", "(Landroidx/compose/ui/layout/Placeable$PlacementScope;Ljava/util/List;)V", "a", "Landroidx/compose/foundation/layout/BoxScope;", "", "forcedScaleFactor", "h", "(Landroidx/compose/foundation/layout/BoxScope;FLandroidx/compose/runtime/Composer;I)V", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "i", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;F)V", "g", "(Landroidx/compose/runtime/Composer;I)V", "Ljava/lang/String;", "computedLayoutResult", "Landroidx/constraintlayout/compose/LayoutInformationReceiver;", TtmlNode.TAG_P, "()Landroidx/constraintlayout/compose/LayoutInformationReceiver;", "setLayoutInformationReceiver", "layoutInformationReceiver", "Landroidx/constraintlayout/core/widgets/ConstraintWidgetContainer;", "Landroidx/constraintlayout/core/widgets/ConstraintWidgetContainer;", "r", "()Landroidx/constraintlayout/core/widgets/ConstraintWidgetContainer;", "root", "", "Landroidx/compose/ui/layout/Placeable;", "Ljava/util/Map;", CampaignEx.JSON_KEY_AD_Q, "()Ljava/util/Map;", "placeables", "lastMeasures", "Landroidx/constraintlayout/core/state/WidgetFrame;", "m", "frameCache", "Landroidx/constraintlayout/compose/State;", "Landroidx/constraintlayout/compose/State;", "s", "()Landroidx/constraintlayout/compose/State;", "state", "[I", "widthConstraintsHolder", "heightConstraintsHolder", "F", "l", "()F", "setForcedScaleFactor", "(F)V", "Ljava/util/ArrayList;", "Landroidx/constraintlayout/core/state/ConstraintSetParser$DesignElement;", "Lkotlin/collections/ArrayList;", CampaignEx.JSON_KEY_AD_K, "Ljava/util/ArrayList;", "designElements", "o", "()I", "layoutCurrentWidth", C13832nb.f102296q, "layoutCurrentHeight", "constraintlayout-compose_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@PublishedApi
@SourceDebugExtension
public class Measurer implements BasicMeasure.Measurer, DesignInfoProvider {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private String computedLayoutResult = "";

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private LayoutInformationReceiver layoutInformationReceiver;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ConstraintWidgetContainer root;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Map placeables;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Map lastMeasures;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Map frameCache;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final State state;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final int[] widthConstraintsHolder;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final int[] heightConstraintsHolder;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private float forcedScaleFactor;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private ArrayList designElements;

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f31293a;

        static {
            int[] iArr = new int[ConstraintWidget.DimensionBehaviour.values().length];
            try {
                iArr[ConstraintWidget.DimensionBehaviour.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ConstraintWidget.DimensionBehaviour.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ConstraintWidget.DimensionBehaviour.MATCH_PARENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f31293a = iArr;
        }
    }

    public Measurer(Density density) {
        ConstraintWidgetContainer constraintWidgetContainer = new ConstraintWidgetContainer(0, 0);
        constraintWidgetContainer.m25361e2(this);
        this.root = constraintWidgetContainer;
        this.placeables = new LinkedHashMap();
        this.lastMeasures = new LinkedHashMap();
        this.frameCache = new LinkedHashMap();
        this.state = new State(density);
        this.widthConstraintsHolder = new int[2];
        this.heightConstraintsHolder = new int[2];
        this.forcedScaleFactor = Float.NaN;
        this.designElements = new ArrayList();
    }

    /* JADX INFO: renamed from: f */
    private final void m24108f(Integer[] numArr, BasicMeasure.Measure measure) {
        numArr[0] = Integer.valueOf(measure.f33218e);
        numArr[1] = Integer.valueOf(measure.f33219f);
        numArr[2] = Integer.valueOf(measure.f33220g);
    }

    /* JADX INFO: renamed from: j */
    private final long m24109j(String str, long defaultColor) {
        if (str != null && StringsKt.m158002T0(str, '#', false, 2, null)) {
            String strSubstring = str.substring(1);
            Intrinsics.m151743i(strSubstring, "this as java.lang.String).substring(startIndex)");
            if (strSubstring.length() == 6) {
                strSubstring = "FF" + strSubstring;
            }
            try {
                return ColorKt.m17848b((int) Long.parseLong(strSubstring, 16));
            } catch (Exception unused) {
            }
        }
        return defaultColor;
    }

    /* JADX INFO: renamed from: k */
    static /* synthetic */ long m24110k(Measurer measurer, String str, long j3, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getColor-wrIjXm8");
        }
        if ((i3 & 2) != 0) {
            j3 = Color.INSTANCE.m17837a();
        }
        return measurer.m24109j(str, j3);
    }

    /* JADX INFO: renamed from: t */
    private final TextStyle m24111t(HashMap params) {
        String str = (String) params.get("size");
        long jM23661a = TextUnit.INSTANCE.m23661a();
        if (str != null) {
            jM23661a = TextUnitKt.m23666e(Float.parseFloat(str));
        }
        return new TextStyle(m24110k(this, (String) params.get("color"), 0L, 2, null), jM23661a, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null);
    }

    /* JADX INFO: renamed from: u */
    private final long m24112u(ConstraintWidget constraintWidget, long constraints) {
        int i3;
        Object objM25316u = constraintWidget.m25316u();
        String str = constraintWidget.f33078o;
        int i4 = 0;
        if (!(constraintWidget instanceof VirtualLayout)) {
            if (objM25316u instanceof Measurable) {
                Placeable placeableMo19637f0 = ((Measurable) objM25316u).mo19637f0(constraints);
                this.placeables.put(objM25316u, placeableMo19637f0);
                return IntIntPair.m2254b(placeableMo19637f0.getWidth(), placeableMo19637f0.getHeight());
            }
            Log.w("CCL", "Nothing to measure for widget: " + str);
            return IntIntPair.m2254b(0, 0);
        }
        if (Constraints.m23516j(constraints)) {
            i3 = 1073741824;
        } else {
            i3 = Constraints.m23514h(constraints) ? Integer.MIN_VALUE : 0;
        }
        if (Constraints.m23515i(constraints)) {
            i4 = 1073741824;
        } else if (Constraints.m23513g(constraints)) {
            i4 = Integer.MIN_VALUE;
        }
        VirtualLayout virtualLayout = (VirtualLayout) constraintWidget;
        virtualLayout.mo25164J1(i3, Constraints.m23518l(constraints), i4, Constraints.m23517k(constraints));
        return IntIntPair.m2254b(virtualLayout.m25444E1(), virtualLayout.m25443D1());
    }

    /* JADX INFO: renamed from: v */
    private final boolean m24113v(ConstraintWidget.DimensionBehaviour dimensionBehaviour, int dimension, int matchConstraintDefaultDimension, int measureStrategy, boolean otherDimensionResolved, boolean currentDimensionResolved, int rootMaxConstraint, int[] outConstraints) {
        int i3 = WhenMappings.f31293a[dimensionBehaviour.ordinal()];
        if (i3 == 1) {
            outConstraints[0] = dimension;
            outConstraints[1] = dimension;
        } else {
            if (i3 == 2) {
                outConstraints[0] = 0;
                outConstraints[1] = rootMaxConstraint;
                return true;
            }
            if (i3 == 3) {
                if (ConstraintLayoutKt.f31080a) {
                    Log.d("CCL", "Measure strategy " + measureStrategy);
                    Log.d("CCL", "DW " + matchConstraintDefaultDimension);
                    Log.d("CCL", "ODR " + otherDimensionResolved);
                    Log.d("CCL", "IRH " + currentDimensionResolved);
                }
                boolean z2 = currentDimensionResolved || ((measureStrategy == BasicMeasure.Measure.f33212l || measureStrategy == BasicMeasure.Measure.f33213m) && (measureStrategy == BasicMeasure.Measure.f33213m || matchConstraintDefaultDimension != 1 || otherDimensionResolved));
                if (ConstraintLayoutKt.f31080a) {
                    Log.d("CCL", "UD " + z2);
                }
                outConstraints[0] = z2 ? dimension : 0;
                if (!z2) {
                    dimension = rootMaxConstraint;
                }
                outConstraints[1] = dimension;
                if (!z2) {
                    return true;
                }
            } else {
                if (i3 != 4) {
                    throw new IllegalStateException((dimensionBehaviour + " is not supported").toString());
                }
                outConstraints[0] = rootMaxConstraint;
                outConstraints[1] = rootMaxConstraint;
            }
        }
        return false;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.BasicMeasure.Measurer
    /* JADX INFO: renamed from: a */
    public void mo24114a() {
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:35:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:36:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:39:0x010a  */
    /* JADX WARN: Code duplicated, block: B:43:0x0147  */
    /* JADX WARN: Code duplicated, block: B:47:0x0155  */
    /* JADX WARN: Code duplicated, block: B:51:0x0175  */
    /* JADX WARN: Code duplicated, block: B:54:0x0182  */
    /* JADX WARN: Code duplicated, block: B:57:0x0193  */
    /* JADX WARN: Code duplicated, block: B:58:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:61:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:63:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:65:0x01bd  */
    /* JADX WARN: Instruction removed from duplicated block: B:35:0x00dc, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:39:0x010a, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:65:0x01bd, please report this as an issue */
    @Override // androidx.constraintlayout.core.widgets.analyzer.BasicMeasure.Measurer
    /* JADX INFO: renamed from: b */
    public void mo24115b(ConstraintWidget constraintWidget, BasicMeasure.Measure measure) {
        String str;
        long jM24112u;
        Integer numValueOf;
        Integer numValueOf2;
        int iIntValue;
        Integer numValueOf3;
        int iIntValue2;
        boolean z2;
        String str2 = constraintWidget.f33078o;
        if (ConstraintLayoutKt.f31080a) {
            Log.d("CCL", "Measuring " + str2 + " with: " + ConstraintLayoutKt.m24005p(constraintWidget) + '\n');
        }
        Integer[] numArr = (Integer[]) this.lastMeasures.get(str2);
        m24113v(measure.f33214a, measure.f33216c, constraintWidget.f33094w, measure.f33223j, (numArr != null ? numArr[1].intValue() : 0) == constraintWidget.m25330z(), constraintWidget.mo25183r0(), Constraints.m23518l(this.state.getRootIncomingConstraints()), this.widthConstraintsHolder);
        m24113v(measure.f33215b, measure.f33217d, constraintWidget.f33096x, measure.f33223j, (numArr != null ? numArr[0].intValue() : 0) == constraintWidget.m25267a0(), constraintWidget.mo25184s0(), Constraints.m23517k(this.state.getRootIncomingConstraints()), this.heightConstraintsHolder);
        int[] iArr = this.widthConstraintsHolder;
        int i3 = iArr[0];
        int i4 = iArr[1];
        int[] iArr2 = this.heightConstraintsHolder;
        long jM23530a = ConstraintsKt.m23530a(i3, i4, iArr2[0], iArr2[1]);
        int i5 = measure.f33223j;
        if (i5 == BasicMeasure.Measure.f33212l || i5 == BasicMeasure.Measure.f33213m) {
            if (ConstraintLayoutKt.f31080a) {
                str = "CCL";
                Log.d(str, "Measuring " + str2 + " with " + ((Object) Constraints.m23523q(jM23530a)));
            } else {
                str = "CCL";
            }
            jM24112u = m24112u(constraintWidget, jM23530a);
            constraintWidget.m25280f1(false);
            if (ConstraintLayoutKt.f31080a) {
                Log.d(str, str2 + " is size " + IntIntPair.m2257e(jM24112u) + ' ' + IntIntPair.m2258f(jM24112u));
            }
            Integer numValueOf4 = Integer.valueOf(IntIntPair.m2257e(jM24112u));
            numValueOf = Integer.valueOf(constraintWidget.f33100z);
            if (numValueOf.intValue() <= 0) {
                numValueOf = null;
            }
            numValueOf2 = Integer.valueOf(constraintWidget.f33004A);
            if (numValueOf2.intValue() <= 0) {
                numValueOf2 = null;
            }
            iIntValue = ((Number) RangesKt.m151915p(numValueOf4, numValueOf, numValueOf2)).intValue();
            Integer numValueOf5 = Integer.valueOf(IntIntPair.m2258f(jM24112u));
            numValueOf3 = Integer.valueOf(constraintWidget.f33008C);
            if (numValueOf3.intValue() <= 0) {
                numValueOf3 = null;
            }
            Integer numValueOf6 = Integer.valueOf(constraintWidget.f33010D);
            iIntValue2 = ((Number) RangesKt.m151915p(numValueOf5, numValueOf3, numValueOf6.intValue() > 0 ? numValueOf6 : null)).intValue();
            if (iIntValue != IntIntPair.m2257e(jM24112u)) {
                jM23530a = ConstraintsKt.m23530a(iIntValue, iIntValue, Constraints.m23519m(jM23530a), Constraints.m23517k(jM23530a));
                z2 = true;
            } else {
                z2 = false;
            }
            if (iIntValue2 != IntIntPair.m2258f(jM24112u)) {
                jM23530a = ConstraintsKt.m23530a(Constraints.m23520n(jM23530a), Constraints.m23518l(jM23530a), iIntValue2, iIntValue2);
                z2 = true;
            }
            if (z2) {
                if (ConstraintLayoutKt.f31080a) {
                    Log.d(str, "Remeasuring coerced " + str2 + " with " + ((Object) Constraints.m23523q(jM23530a)));
                }
                m24112u(constraintWidget, jM23530a);
                constraintWidget.m25280f1(false);
            }
        } else {
            ConstraintWidget.DimensionBehaviour dimensionBehaviour = measure.f33214a;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
            if (dimensionBehaviour != dimensionBehaviour2 || constraintWidget.f33094w != 0 || measure.f33215b != dimensionBehaviour2 || constraintWidget.f33096x != 0) {
                if (ConstraintLayoutKt.f31080a) {
                    str = "CCL";
                    Log.d(str, "Measuring " + str2 + " with " + ((Object) Constraints.m23523q(jM23530a)));
                } else {
                    str = "CCL";
                }
                jM24112u = m24112u(constraintWidget, jM23530a);
                constraintWidget.m25280f1(false);
                if (ConstraintLayoutKt.f31080a) {
                    Log.d(str, str2 + " is size " + IntIntPair.m2257e(jM24112u) + ' ' + IntIntPair.m2258f(jM24112u));
                }
                Integer numValueOf7 = Integer.valueOf(IntIntPair.m2257e(jM24112u));
                numValueOf = Integer.valueOf(constraintWidget.f33100z);
                if (numValueOf.intValue() <= 0) {
                    numValueOf = null;
                }
                numValueOf2 = Integer.valueOf(constraintWidget.f33004A);
                if (numValueOf2.intValue() <= 0) {
                    numValueOf2 = null;
                }
                iIntValue = ((Number) RangesKt.m151915p(numValueOf7, numValueOf, numValueOf2)).intValue();
                Integer numValueOf8 = Integer.valueOf(IntIntPair.m2258f(jM24112u));
                numValueOf3 = Integer.valueOf(constraintWidget.f33008C);
                if (numValueOf3.intValue() <= 0) {
                    numValueOf3 = null;
                }
                Integer numValueOf9 = Integer.valueOf(constraintWidget.f33010D);
                iIntValue2 = ((Number) RangesKt.m151915p(numValueOf8, numValueOf3, numValueOf9.intValue() > 0 ? numValueOf9 : null)).intValue();
                if (iIntValue != IntIntPair.m2257e(jM24112u)) {
                    jM23530a = ConstraintsKt.m23530a(iIntValue, iIntValue, Constraints.m23519m(jM23530a), Constraints.m23517k(jM23530a));
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (iIntValue2 != IntIntPair.m2258f(jM24112u)) {
                    jM23530a = ConstraintsKt.m23530a(Constraints.m23520n(jM23530a), Constraints.m23518l(jM23530a), iIntValue2, iIntValue2);
                    z2 = true;
                }
                if (z2) {
                    if (ConstraintLayoutKt.f31080a) {
                        Log.d(str, "Remeasuring coerced " + str2 + " with " + ((Object) Constraints.m23523q(jM23530a)));
                    }
                    m24112u(constraintWidget, jM23530a);
                    constraintWidget.m25280f1(false);
                }
            }
        }
        Placeable placeable = (Placeable) this.placeables.get(constraintWidget.m25316u());
        measure.f33218e = placeable != null ? placeable.getWidth() : constraintWidget.m25267a0();
        measure.f33219f = placeable != null ? placeable.getHeight() : constraintWidget.m25330z();
        int iMo19640g0 = (placeable == null || !this.state.m24967q(constraintWidget)) ? Integer.MIN_VALUE : placeable.mo19640g0(AlignmentLineKt.m19572a());
        measure.f33221h = iMo19640g0 != Integer.MIN_VALUE;
        measure.f33220g = iMo19640g0;
        Map map = this.lastMeasures;
        Object obj = map.get(str2);
        Object obj2 = obj;
        if (obj == null) {
            Integer[] numArr2 = {0, 0, Integer.MIN_VALUE};
            map.put(str2, numArr2);
            obj2 = numArr2;
        }
        m24108f((Integer[]) obj2, measure);
        measure.f33222i = (measure.f33218e == measure.f33216c && measure.f33219f == measure.f33217d) ? false : true;
    }

    /* JADX INFO: renamed from: c */
    public final void m24116c(LayoutInformationReceiver layoutReceiver) {
        this.layoutInformationReceiver = layoutReceiver;
        if (layoutReceiver != null) {
            layoutReceiver.mo24066c(this.computedLayoutResult);
        }
    }

    /* JADX INFO: renamed from: d */
    protected final void m24117d(long constraints) {
        this.root.m25310r1(Constraints.m23518l(constraints));
        this.root.m25253S0(Constraints.m23517k(constraints));
        this.forcedScaleFactor = Float.NaN;
        LayoutInformationReceiver layoutInformationReceiver = this.layoutInformationReceiver;
        if (layoutInformationReceiver != null && (layoutInformationReceiver == null || layoutInformationReceiver.getForcedWidth() != Integer.MIN_VALUE)) {
            LayoutInformationReceiver layoutInformationReceiver2 = this.layoutInformationReceiver;
            Intrinsics.m151741g(layoutInformationReceiver2);
            int iMo24069q = layoutInformationReceiver2.getForcedWidth();
            if (iMo24069q > this.root.m25267a0()) {
                this.forcedScaleFactor = this.root.m25267a0() / iMo24069q;
            } else {
                this.forcedScaleFactor = 1.0f;
            }
            this.root.m25310r1(iMo24069q);
        }
        LayoutInformationReceiver layoutInformationReceiver3 = this.layoutInformationReceiver;
        if (layoutInformationReceiver3 != null) {
            if (layoutInformationReceiver3 == null || layoutInformationReceiver3.getForcedHeight() != Integer.MIN_VALUE) {
                LayoutInformationReceiver layoutInformationReceiver4 = this.layoutInformationReceiver;
                Intrinsics.m151741g(layoutInformationReceiver4);
                int iMo24067i = layoutInformationReceiver4.getForcedHeight();
                if (Float.isNaN(this.forcedScaleFactor)) {
                    this.forcedScaleFactor = 1.0f;
                }
                float fM25330z = iMo24067i > this.root.m25330z() ? this.root.m25330z() / iMo24067i : 1.0f;
                if (fM25330z < this.forcedScaleFactor) {
                    this.forcedScaleFactor = fM25330z;
                }
                this.root.m25253S0(iMo24067i);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public void mo24118e() {
        ConstraintWidget constraintWidget;
        StringBuilder sb = new StringBuilder();
        sb.append("{ ");
        sb.append("  root: {");
        sb.append("interpolated: { left:  0,");
        sb.append("  top:  0,");
        sb.append("  right:   " + this.root.m25267a0() + " ,");
        sb.append("  bottom:  " + this.root.m25330z() + " ,");
        sb.append(" } }");
        for (ConstraintWidget constraintWidget2 : this.root.m25465z1()) {
            Object objM25316u = constraintWidget2.m25316u();
            if (objM25316u instanceof Measurable) {
                WidgetFrame widgetFrame = null;
                if (constraintWidget2.f33078o == null) {
                    Measurable measurable = (Measurable) objM25316u;
                    Object objM19666a = LayoutIdKt.m19666a(measurable);
                    if (objM19666a == null) {
                        objM19666a = ConstraintLayoutTagKt.m24030a(measurable);
                    }
                    constraintWidget2.f33078o = objM19666a != null ? objM19666a.toString() : null;
                }
                WidgetFrame widgetFrame2 = (WidgetFrame) this.frameCache.get(objM25316u);
                if (widgetFrame2 != null && (constraintWidget = widgetFrame2.f32854a) != null) {
                    widgetFrame = constraintWidget.f33076n;
                }
                if (widgetFrame != null) {
                    sb.append(' ' + constraintWidget2.f33078o + ": {");
                    sb.append(" interpolated : ");
                    widgetFrame.m25075p(sb, true);
                    sb.append("}, ");
                }
            } else if (constraintWidget2 instanceof Guideline) {
                sb.append(' ' + constraintWidget2.f33078o + ": {");
                Guideline guideline = (Guideline) constraintWidget2;
                if (guideline.m25432z1() == 0) {
                    sb.append(" type: 'hGuideline', ");
                } else {
                    sb.append(" type: 'vGuideline', ");
                }
                sb.append(" interpolated: ");
                sb.append(" { left: " + guideline.m25269b0() + ", top: " + guideline.m25271c0() + ", right: " + (guideline.m25269b0() + guideline.m25267a0()) + ", bottom: " + (guideline.m25271c0() + guideline.m25330z()) + " }");
                sb.append("}, ");
            }
        }
        sb.append(" }");
        String string = sb.toString();
        this.computedLayoutResult = string;
        LayoutInformationReceiver layoutInformationReceiver = this.layoutInformationReceiver;
        if (layoutInformationReceiver != null) {
            layoutInformationReceiver.mo24066c(string);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m24119g(Composer composer, final int i3) {
        int i4;
        int i5;
        Composer composerMo14944y = composer.mo14944y(1750959258);
        int i6 = 6;
        int i7 = (i3 & 6) == 0 ? (composerMo14944y.mo14911N(this) ? 4 : 2) | i3 : i3;
        if ((i7 & 3) == 2 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1750959258, i7, -1, "androidx.constraintlayout.compose.Measurer.createDesignElements (ConstraintLayout.kt:2120)");
            }
            ArrayList arrayList = this.designElements;
            int size = arrayList.size();
            int i8 = 0;
            int i9 = 0;
            while (i9 < size) {
                ConstraintSetParser.DesignElement designElement = (ConstraintSetParser.DesignElement) arrayList.get(i9);
                String strM24908a = designElement.m24908a();
                Function4 function4 = (Function4) DesignElements.f31175a.m24059a().get(designElement.m24910c());
                if (function4 != null) {
                    composerMo14944y.mo14936q(-209368134);
                    function4.mo2346z(strM24908a, designElement.m24909b(), composerMo14944y, Integer.valueOf(i8));
                    composerMo14944y.mo14933n();
                    i4 = i9;
                    i5 = size;
                } else {
                    composerMo14944y.mo14936q(-209229285);
                    String strM24910c = designElement.m24910c();
                    if (strM24910c != null) {
                        switch (strM24910c.hashCode()) {
                            case -1377687758:
                                i4 = i9;
                                i5 = size;
                                Composer composer2 = composerMo14944y;
                                if (!strM24910c.equals("button")) {
                                    composerMo14944y = composer2;
                                    composerMo14944y.mo14936q(-206910826);
                                    composerMo14944y.mo14933n();
                                } else {
                                    composerMo14944y = composer2;
                                    composerMo14944y.mo14936q(-209212359);
                                    String str = (String) designElement.m24909b().get("text");
                                    if (str == null) {
                                        str = "text";
                                    }
                                    BasicTextKt.m6965f(str, PaddingKt.m5391i(BackgroundKt.m3852b(ClipKt.m17131a(LayoutIdKt.m19667b(Modifier.INSTANCE, strM24908a), RoundedCornerShapeKt.m6876a(20)), m24109j((String) designElement.m24909b().get(TtmlNode.ATTR_TTS_BACKGROUND_COLOR), Color.INSTANCE.m17839c()), null, 2, null), C1840Dp.m23553h(8)), m24111t(designElement.m24909b()), null, 0, false, 0, 0, null, composerMo14944y, 0, PglCryptUtils.BASE64_FAILED);
                                    composerMo14944y.mo14933n();
                                }
                                break;
                            case -1031434259:
                                i4 = i9;
                                i5 = size;
                                if (!strM24910c.equals("textfield")) {
                                    composerMo14944y.mo14936q(-206910826);
                                    composerMo14944y.mo14933n();
                                } else {
                                    composerMo14944y.mo14936q(-207560958);
                                    String str2 = (String) designElement.m24909b().get("text");
                                    if (str2 == null) {
                                        str2 = "text";
                                    }
                                    Composer composer3 = composerMo14944y;
                                    BasicTextFieldKt.m6918e(str2, new Function1<String, Unit>() { // from class: androidx.constraintlayout.compose.Measurer$createDesignElements$1$2
                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            invoke((String) obj);
                                            return Unit.f175455a;
                                        }

                                        public final void invoke(String str3) {
                                        }
                                    }, LayoutIdKt.m19667b(Modifier.INSTANCE, strM24908a), false, false, null, null, null, false, 0, 0, null, null, null, null, null, composer3, 48, 0, 65528);
                                    composer3.mo14933n();
                                    composerMo14944y = composer3;
                                }
                                break;
                            case 97739:
                                i4 = i9;
                                i5 = size;
                                if (!strM24910c.equals("box")) {
                                    composerMo14944y.mo14936q(-206910826);
                                    composerMo14944y.mo14933n();
                                } else {
                                    composerMo14944y.mo14936q(-208521400);
                                    String str3 = (String) designElement.m24909b().get("text");
                                    if (str3 == null) {
                                        str3 = "";
                                    }
                                    long jM24109j = m24109j((String) designElement.m24909b().get(TtmlNode.ATTR_TTS_BACKGROUND_COLOR), Color.INSTANCE.m17839c());
                                    Modifier.Companion companion = Modifier.INSTANCE;
                                    Modifier modifierM3852b = BackgroundKt.m3852b(LayoutIdKt.m19667b(companion, strM24908a), jM24109j, null, 2, null);
                                    MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                                    int iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                                    CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                                    Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifierM3852b);
                                    ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                                    Function0 function0M19969a = companion2.m19969a();
                                    if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                                        ComposablesKt.m14893c();
                                    }
                                    composerMo14944y.mo14928i();
                                    if (composerMo14944y.mo14943x()) {
                                        composerMo14944y.mo14915R(function0M19969a);
                                    } else {
                                        composerMo14944y.mo14924e();
                                    }
                                    Composer composerM15873a = Updater.m15873a(composerMo14944y);
                                    Updater.m15877e(composerM15873a, measurePolicyM5080h, companion2.m19971c());
                                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                                    Function2 function2M19970b = companion2.m19970b();
                                    if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                                    }
                                    Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                    BasicTextKt.m6965f(str3, PaddingKt.m5391i(companion, C1840Dp.m23553h(8)), m24111t(designElement.m24909b()), null, 0, false, 0, 0, null, composerMo14944y, 48, PglCryptUtils.BASE64_FAILED);
                                    composerMo14944y.mo14926g();
                                    composerMo14944y.mo14933n();
                                }
                                break;
                            case 3556653:
                                i4 = i9;
                                if (strM24910c.equals("text")) {
                                    composerMo14944y.mo14936q(-207913738);
                                    String str4 = (String) designElement.m24909b().get("text");
                                    if (str4 == null) {
                                        str4 = "text";
                                    }
                                    i5 = size;
                                    BasicTextKt.m6965f(str4, LayoutIdKt.m19667b(Modifier.INSTANCE, strM24908a), m24111t(designElement.m24909b()), null, 0, false, 0, 0, null, composerMo14944y, 0, PglCryptUtils.BASE64_FAILED);
                                    composerMo14944y.mo14933n();
                                    break;
                                }
                                break;
                            case 100313435:
                                if (!strM24910c.equals("image")) {
                                    i4 = i9;
                                } else {
                                    composerMo14944y.mo14936q(-207223709);
                                    i4 = i9;
                                    ImageKt.m4091a(PainterResources_androidKt.m21596c(android.R.drawable.ic_menu_gallery, composerMo14944y, i6), "Placeholder Image", LayoutIdKt.m19667b(Modifier.INSTANCE, strM24908a), null, null, 0.0f, null, composerMo14944y, 48, 120);
                                    composerMo14944y.mo14933n();
                                    i5 = size;
                                }
                                break;
                            default:
                                i4 = i9;
                                break;
                        }
                        composerMo14944y.mo14933n();
                    } else {
                        i4 = i9;
                    }
                    i5 = size;
                    composerMo14944y.mo14936q(-206910826);
                    composerMo14944y.mo14933n();
                    composerMo14944y.mo14933n();
                }
                i9 = i4 + 1;
                size = i5;
                i8 = 0;
                i6 = 6;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.Measurer$createDesignElements$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m24133b(Composer composer4, int i10) {
                    this.f31295g.m24119g(composer4, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m24133b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m24120h(final BoxScope boxScope, final float f3, Composer composer, final int i3) {
        int i4;
        Composer composerMo14944y = composer.mo14944y(2126574786);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14935p(boxScope) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerMo14944y.mo14939t(f3) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= composerMo14944y.mo14911N(this) ? 256 : 128;
        }
        if ((i4 & 147) == 146 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(2126574786, i4, -1, "androidx.constraintlayout.compose.Measurer.drawDebugBounds (ConstraintLayout.kt:2069)");
            }
            Modifier modifierMo5090b = boxScope.mo5090b(Modifier.INSTANCE);
            boolean zMo14911N = ((i4 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) | composerMo14944y.mo14911N(this);
            Object objMo14909L = composerMo14944y.mo14909L();
            if (zMo14911N || objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = new Function1<DrawScope, Unit>() { // from class: androidx.constraintlayout.compose.Measurer$drawDebugBounds$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m24134b(DrawScope drawScope) {
                        this.f31297g.m24121i(drawScope, f3);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m24134b((DrawScope) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            CanvasKt.m3938b(modifierMo5090b, (Function1) objMo14909L, composerMo14944y, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.Measurer$drawDebugBounds$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m24135b(Composer composer2, int i5) {
                    this.f31299g.m24120h(boxScope, f3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m24135b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m24121i(DrawScope drawScope, float f3) {
        float fM24125o = m24125o() * f3;
        float fM24124n = m24124n() * f3;
        float fM17537i = (Size.m17537i(drawScope.mo18415b()) - fM24125o) / 2.0f;
        float fM17535g = (Size.m17535g(drawScope.mo18415b()) - fM24124n) / 2.0f;
        Color.Companion companion = Color.INSTANCE;
        long jM17843g = companion.m17843g();
        float f4 = fM17537i + fM24125o;
        DrawScope.CC.m18468j(drawScope, jM17843g, OffsetKt.m17475a(fM17537i, fM17535g), OffsetKt.m17475a(f4, fM17535g), 0.0f, 0, null, 0.0f, null, 0, PglCryptUtils.BASE64_FAILED, null);
        float f5 = fM17535g + fM24124n;
        DrawScope.CC.m18468j(drawScope, jM17843g, OffsetKt.m17475a(f4, fM17535g), OffsetKt.m17475a(f4, f5), 0.0f, 0, null, 0.0f, null, 0, PglCryptUtils.BASE64_FAILED, null);
        DrawScope.CC.m18468j(drawScope, jM17843g, OffsetKt.m17475a(f4, f5), OffsetKt.m17475a(fM17537i, f5), 0.0f, 0, null, 0.0f, null, 0, PglCryptUtils.BASE64_FAILED, null);
        DrawScope.CC.m18468j(drawScope, jM17843g, OffsetKt.m17475a(fM17537i, f5), OffsetKt.m17475a(fM17537i, fM17535g), 0.0f, 0, null, 0.0f, null, 0, PglCryptUtils.BASE64_FAILED, null);
        float f6 = 1;
        float f7 = fM17537i + f6;
        float f8 = fM17535g + f6;
        long jM17837a = companion.m17837a();
        float f9 = fM24125o + f7;
        DrawScope.CC.m18468j(drawScope, jM17837a, OffsetKt.m17475a(f7, f8), OffsetKt.m17475a(f9, f8), 0.0f, 0, null, 0.0f, null, 0, PglCryptUtils.BASE64_FAILED, null);
        float f10 = fM24124n + f8;
        DrawScope.CC.m18468j(drawScope, jM17837a, OffsetKt.m17475a(f9, f8), OffsetKt.m17475a(f9, f10), 0.0f, 0, null, 0.0f, null, 0, PglCryptUtils.BASE64_FAILED, null);
        DrawScope.CC.m18468j(drawScope, jM17837a, OffsetKt.m17475a(f9, f10), OffsetKt.m17475a(f7, f10), 0.0f, 0, null, 0.0f, null, 0, PglCryptUtils.BASE64_FAILED, null);
        DrawScope.CC.m18468j(drawScope, jM17837a, OffsetKt.m17475a(f7, f10), OffsetKt.m17475a(f7, f8), 0.0f, 0, null, 0.0f, null, 0, PglCryptUtils.BASE64_FAILED, null);
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final float getForcedScaleFactor() {
        return this.forcedScaleFactor;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    protected final Map getFrameCache() {
        return this.frameCache;
    }

    /* JADX INFO: renamed from: n */
    public final int m24124n() {
        return this.root.m25330z();
    }

    /* JADX INFO: renamed from: o */
    public final int m24125o() {
        return this.root.m25267a0();
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    protected final LayoutInformationReceiver getLayoutInformationReceiver() {
        return this.layoutInformationReceiver;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    protected final Map getPlaceables() {
        return this.placeables;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    protected final ConstraintWidgetContainer getRoot() {
        return this.root;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    protected final State getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: w */
    public final void m24130w(Placeable.PlacementScope placementScope, List list) {
        Measurable measurable;
        Placeable placeable;
        int i3 = 0;
        if (this.frameCache.isEmpty()) {
            ArrayList arrayListM25465z1 = this.root.m25465z1();
            int size = arrayListM25465z1.size();
            for (int i4 = 0; i4 < size; i4++) {
                ConstraintWidget constraintWidget = (ConstraintWidget) arrayListM25465z1.get(i4);
                Object objM25316u = constraintWidget.m25316u();
                if (objM25316u instanceof Measurable) {
                    this.frameCache.put(objM25316u, new WidgetFrame(constraintWidget.f33076n.m25080v()));
                }
            }
        }
        int size2 = list.size();
        while (true) {
            Object obj = null;
            if (i3 >= size2) {
                LayoutInformationReceiver layoutInformationReceiver = this.layoutInformationReceiver;
                if ((layoutInformationReceiver != null ? layoutInformationReceiver.getLayoutInformationMode() : null) == LayoutInfoFlags.BOUNDS) {
                    mo24118e();
                    return;
                }
                return;
            }
            Measurable measurable2 = (Measurable) list.get(i3);
            if (this.frameCache.containsKey(measurable2)) {
                measurable = measurable2;
            } else {
                for (Object obj2 : this.frameCache.keySet()) {
                    Measurable measurable3 = (Measurable) obj2;
                    if (LayoutIdKt.m19666a(measurable3) != null && Intrinsics.m151739e(LayoutIdKt.m19666a(measurable3), LayoutIdKt.m19666a(measurable2))) {
                        obj = obj2;
                        break;
                    }
                }
                measurable = (Measurable) obj;
                if (measurable == null) {
                    continue;
                }
                i3++;
            }
            WidgetFrame widgetFrame = (WidgetFrame) this.frameCache.get(measurable);
            if (widgetFrame == null || (placeable = (Placeable) this.placeables.get(measurable)) == null) {
                return;
            }
            if (this.frameCache.containsKey(measurable2)) {
                ConstraintLayoutKt.m24004o(placementScope, placeable, widgetFrame, 0L, 4, null);
            } else {
                ConstraintLayoutKt.m24004o(placementScope, measurable2.mo19637f0(Constraints.INSTANCE.m23527c(placeable.getWidth(), placeable.getHeight())), widgetFrame, 0L, 4, null);
            }
            i3++;
        }
    }

    /* JADX INFO: renamed from: x */
    public final long m24131x(long constraints, LayoutDirection layoutDirection, ConstraintSet constraintSet, List measurables, int optimizationLevel) {
        String string;
        Object objM19666a;
        if (measurables.isEmpty()) {
            return IntSizeKt.m23642a(Constraints.m23520n(constraints), Constraints.m23519m(constraints));
        }
        this.state.m24952E(Constraints.m23516j(constraints) ? androidx.constraintlayout.core.state.Dimension.m24920b(Constraints.m23518l(constraints)) : androidx.constraintlayout.core.state.Dimension.m24926h().m24934o(Constraints.m23520n(constraints)));
        this.state.m24963m(Constraints.m23515i(constraints) ? androidx.constraintlayout.core.state.Dimension.m24920b(Constraints.m23517k(constraints)) : androidx.constraintlayout.core.state.Dimension.m24926h().m24934o(Constraints.m23519m(constraints)));
        this.state.f32736f.m24814E().m24927a(this.state, this.root, 0);
        this.state.f32736f.m24813C().m24927a(this.state, this.root, 1);
        this.state.m24259I(constraints);
        this.state.m24976z(layoutDirection == LayoutDirection.Rtl);
        m24132y();
        if (constraintSet.mo24035f(measurables)) {
            this.state.m24971u();
            constraintSet.mo24036j(this.state, measurables);
            ConstraintLayoutKt.m24001l(this.state, measurables);
            this.state.m24953a(this.root);
        } else {
            ConstraintLayoutKt.m24001l(this.state, measurables);
        }
        m24117d(constraints);
        this.root.m25366j2();
        if (ConstraintLayoutKt.f31080a) {
            this.root.m25236J0("ConstraintLayout");
            ArrayList arrayListM25465z1 = this.root.m25465z1();
            int size = arrayListM25465z1.size();
            for (int i3 = 0; i3 < size; i3++) {
                ConstraintWidget constraintWidget = (ConstraintWidget) arrayListM25465z1.get(i3);
                Object objM25316u = constraintWidget.m25316u();
                Measurable measurable = objM25316u instanceof Measurable ? (Measurable) objM25316u : null;
                if (measurable == null || (objM19666a = LayoutIdKt.m19666a(measurable)) == null || (string = objM19666a.toString()) == null) {
                    string = "NOTAG";
                }
                constraintWidget.m25236J0(string);
            }
            Log.d("CCL", "ConstraintLayout is asked to measure with " + ((Object) Constraints.m23523q(constraints)));
            Log.d("CCL", ConstraintLayoutKt.m24005p(this.root));
            ArrayList arrayListM25465z2 = this.root.m25465z1();
            int size2 = arrayListM25465z2.size();
            for (int i4 = 0; i4 < size2; i4++) {
                Log.d("CCL", ConstraintLayoutKt.m24005p((ConstraintWidget) arrayListM25465z2.get(i4)));
            }
        }
        this.root.m25362f2(optimizationLevel);
        ConstraintWidgetContainer constraintWidgetContainer = this.root;
        constraintWidgetContainer.m25359a2(constraintWidgetContainer.m25351S1(), 0, 0, 0, 0, 0, 0, 0, 0);
        if (ConstraintLayoutKt.f31080a) {
            Log.d("CCL", "ConstraintLayout is at the end " + this.root.m25267a0() + ' ' + this.root.m25330z());
        }
        return IntSizeKt.m23642a(this.root.m25267a0(), this.root.m25330z());
    }

    /* JADX INFO: renamed from: y */
    public final void m24132y() {
        this.placeables.clear();
        this.lastMeasures.clear();
        this.frameCache.clear();
    }
}
