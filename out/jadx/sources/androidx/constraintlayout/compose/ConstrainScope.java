package androidx.constraintlayout.compose;

import androidx.compose.foundation.layout.LayoutScopeMarker;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.Stable;
import androidx.constraintlayout.core.parser.CLObject;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ObservableProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes12.dex */
@LayoutScopeMarker
@Metadata(m150670d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b)\b\u0007\u0018\u00002\u00020\u0001:\u0006\u0084\u0001\u0085\u0001\u0086\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0002\u001a\u00020\u00018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\rR\u0017\u0010\u0013\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0018\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u001a\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u0017\u0010\u001f\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u0017\u0010!\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b \u0010\u0015\u001a\u0004\b\u000f\u0010\u0017R\u0017\u0010$\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\"\u0010\u0015\u001a\u0004\b#\u0010\u0017R\u0017\u0010&\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b%\u0010\u001d\u001a\u0004\b\u0007\u0010\u001eR\u0017\u0010,\u001a\u00020'8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R+\u00104\u001a\u00020-2\u0006\u0010.\u001a\u00020-8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b\"\u00103R+\u00107\u001a\u00020-2\u0006\u0010.\u001a\u00020-8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b5\u00100\u001a\u0004\b6\u00102\"\u0004\b \u00103R+\u0010?\u001a\u0002082\u0006\u0010.\u001a\u0002088F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R*\u0010H\u001a\u00020@2\u0006\u0010A\u001a\u00020@8\u0006@FX\u0087\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR+\u0010M\u001a\u00020@2\u0006\u0010.\u001a\u00020@8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010E\"\u0004\bL\u0010GR+\u0010Q\u001a\u00020@2\u0006\u0010.\u001a\u00020@8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bN\u0010J\u001a\u0004\bO\u0010E\"\u0004\bP\u0010GR+\u0010U\u001a\u00020@2\u0006\u0010.\u001a\u00020@8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bR\u0010J\u001a\u0004\bS\u0010E\"\u0004\bT\u0010GR+\u0010Y\u001a\u00020@2\u0006\u0010.\u001a\u00020@8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bV\u0010J\u001a\u0004\bW\u0010E\"\u0004\bX\u0010GR+\u0010]\u001a\u00020@2\u0006\u0010.\u001a\u00020@8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bZ\u0010J\u001a\u0004\b[\u0010E\"\u0004\b\\\u0010GR1\u0010c\u001a\u00020^2\u0006\u0010.\u001a\u00020^8F@FX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b_\u0010`\u001a\u0004\ba\u0010E\"\u0004\bb\u0010GR1\u0010g\u001a\u00020^2\u0006\u0010.\u001a\u00020^8F@FX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\bd\u0010`\u001a\u0004\be\u0010E\"\u0004\bf\u0010GR1\u0010k\u001a\u00020^2\u0006\u0010.\u001a\u00020^8F@FX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\bh\u0010`\u001a\u0004\bi\u0010E\"\u0004\bj\u0010GR+\u0010o\u001a\u00020@2\u0006\u0010.\u001a\u00020@8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bl\u0010J\u001a\u0004\bm\u0010E\"\u0004\bn\u0010GR+\u0010s\u001a\u00020@2\u0006\u0010.\u001a\u00020@8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bp\u0010J\u001a\u0004\bq\u0010E\"\u0004\br\u0010GR+\u0010w\u001a\u00020@2\u0006\u0010.\u001a\u00020@8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bt\u0010J\u001a\u0004\bu\u0010E\"\u0004\bv\u0010GR+\u0010{\u001a\u00020@2\u0006\u0010.\u001a\u00020@8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bx\u0010J\u001a\u0004\by\u0010E\"\u0004\bz\u0010GR*\u0010\u007f\u001a\u00020@2\u0006\u0010A\u001a\u00020@8\u0006@FX\u0087\u000e¢\u0006\u0012\n\u0004\b|\u0010C\u001a\u0004\b}\u0010E\"\u0004\b~\u0010GR.\u0010\u0083\u0001\u001a\u00020@2\u0006\u0010A\u001a\u00020@8\u0006@FX\u0087\u000e¢\u0006\u0015\n\u0005\b\u0080\u0001\u0010C\u001a\u0005\b\u0081\u0001\u0010E\"\u0005\b\u0082\u0001\u0010G\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0087\u0001"}, m150671d2 = {"Landroidx/constraintlayout/compose/ConstrainScope;", "", "id", "Landroidx/constraintlayout/core/parser/CLObject;", "containerObject", "<init>", "(Ljava/lang/Object;Landroidx/constraintlayout/core/parser/CLObject;)V", "a", "Ljava/lang/Object;", "getId$constraintlayout_compose_release", "()Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/constraintlayout/core/parser/CLObject;", "()Landroidx/constraintlayout/core/parser/CLObject;", "Landroidx/constraintlayout/compose/ConstrainedLayoutReference;", "c", "Landroidx/constraintlayout/compose/ConstrainedLayoutReference;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Landroidx/constraintlayout/compose/ConstrainedLayoutReference;", "parent", "Landroidx/constraintlayout/compose/VerticalAnchorable;", "Landroidx/constraintlayout/compose/VerticalAnchorable;", "e", "()Landroidx/constraintlayout/compose/VerticalAnchorable;", "start", "getAbsoluteLeft", "absoluteLeft", "Landroidx/constraintlayout/compose/HorizontalAnchorable;", "f", "Landroidx/constraintlayout/compose/HorizontalAnchorable;", "()Landroidx/constraintlayout/compose/HorizontalAnchorable;", "top", "g", TtmlNode.END, "h", "getAbsoluteRight", "absoluteRight", "i", "bottom", "Landroidx/constraintlayout/compose/BaselineAnchorable;", "j", "Landroidx/constraintlayout/compose/BaselineAnchorable;", "getBaseline", "()Landroidx/constraintlayout/compose/BaselineAnchorable;", "baseline", "Landroidx/constraintlayout/compose/Dimension;", "<set-?>", CampaignEx.JSON_KEY_AD_K, "Landroidx/constraintlayout/compose/ConstrainScope$DimensionProperty;", "getWidth", "()Landroidx/constraintlayout/compose/Dimension;", "(Landroidx/constraintlayout/compose/Dimension;)V", "width", "l", "getHeight", "height", "Landroidx/constraintlayout/compose/Visibility;", "m", "Landroidx/constraintlayout/compose/ConstrainScope$visibility$2;", "getVisibility", "()Landroidx/constraintlayout/compose/Visibility;", "setVisibility", "(Landroidx/constraintlayout/compose/Visibility;)V", "visibility", "", "value", C13832nb.f102296q, "F", "getAlpha", "()F", "setAlpha", "(F)V", "alpha", "o", "Landroidx/constraintlayout/compose/ConstrainScope$FloatProperty;", "getScaleX", "setScaleX", "scaleX", TtmlNode.TAG_P, "getScaleY", "setScaleY", "scaleY", CampaignEx.JSON_KEY_AD_Q, "getRotationX", "setRotationX", "rotationX", "r", "getRotationY", "setRotationY", "rotationY", "s", "getRotationZ", "setRotationZ", "rotationZ", "Landroidx/compose/ui/unit/Dp;", "t", "Landroidx/constraintlayout/compose/ConstrainScope$DpProperty;", "getTranslationX-D9Ej5fM", "setTranslationX-0680j_4", "translationX", "u", "getTranslationY-D9Ej5fM", "setTranslationY-0680j_4", "translationY", "v", "getTranslationZ-D9Ej5fM", "setTranslationZ-0680j_4", "translationZ", "w", "getPivotX", "setPivotX", "pivotX", "x", "getPivotY", "setPivotY", "pivotY", "y", "getHorizontalChainWeight", "setHorizontalChainWeight", "horizontalChainWeight", "z", "getVerticalChainWeight", "setVerticalChainWeight", "verticalChainWeight", "A", "getHorizontalBias", "setHorizontalBias", "horizontalBias", "B", "getVerticalBias", "setVerticalBias", "verticalBias", "DimensionProperty", "DpProperty", "FloatProperty", "constraintlayout-compose_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@Stable
@SourceDebugExtension
public final class ConstrainScope {

    /* JADX INFO: renamed from: C */
    static final /* synthetic */ KProperty[] f31021C = {Reflection.m151771f(new MutablePropertyReference1Impl(ConstrainScope.class, "width", "getWidth()Landroidx/constraintlayout/compose/Dimension;", 0)), Reflection.m151771f(new MutablePropertyReference1Impl(ConstrainScope.class, "height", "getHeight()Landroidx/constraintlayout/compose/Dimension;", 0)), Reflection.m151771f(new MutablePropertyReference1Impl(ConstrainScope.class, "visibility", "getVisibility()Landroidx/constraintlayout/compose/Visibility;", 0)), Reflection.m151771f(new MutablePropertyReference1Impl(ConstrainScope.class, "scaleX", "getScaleX()F", 0)), Reflection.m151771f(new MutablePropertyReference1Impl(ConstrainScope.class, "scaleY", "getScaleY()F", 0)), Reflection.m151771f(new MutablePropertyReference1Impl(ConstrainScope.class, "rotationX", "getRotationX()F", 0)), Reflection.m151771f(new MutablePropertyReference1Impl(ConstrainScope.class, "rotationY", "getRotationY()F", 0)), Reflection.m151771f(new MutablePropertyReference1Impl(ConstrainScope.class, "rotationZ", "getRotationZ()F", 0)), Reflection.m151771f(new MutablePropertyReference1Impl(ConstrainScope.class, "translationX", "getTranslationX-D9Ej5fM()F", 0)), Reflection.m151771f(new MutablePropertyReference1Impl(ConstrainScope.class, "translationY", "getTranslationY-D9Ej5fM()F", 0)), Reflection.m151771f(new MutablePropertyReference1Impl(ConstrainScope.class, "translationZ", "getTranslationZ-D9Ej5fM()F", 0)), Reflection.m151771f(new MutablePropertyReference1Impl(ConstrainScope.class, "pivotX", "getPivotX()F", 0)), Reflection.m151771f(new MutablePropertyReference1Impl(ConstrainScope.class, "pivotY", "getPivotY()F", 0)), Reflection.m151771f(new MutablePropertyReference1Impl(ConstrainScope.class, "horizontalChainWeight", "getHorizontalChainWeight()F", 0)), Reflection.m151771f(new MutablePropertyReference1Impl(ConstrainScope.class, "verticalChainWeight", "getVerticalChainWeight()F", 0))};

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private float horizontalBias;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private float verticalBias;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Object id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final CLObject containerObject;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ConstrainedLayoutReference parent = new ConstrainedLayoutReference("parent");

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final VerticalAnchorable start;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final VerticalAnchorable absoluteLeft;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final HorizontalAnchorable top;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final VerticalAnchorable end;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final VerticalAnchorable absoluteRight;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final HorizontalAnchorable bottom;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final BaselineAnchorable baseline;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final DimensionProperty width;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final DimensionProperty height;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final ConstrainScope$visibility$2 visibility;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private float alpha;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final FloatProperty scaleX;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final FloatProperty scaleY;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final FloatProperty rotationX;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final FloatProperty rotationY;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final FloatProperty rotationZ;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final DpProperty translationX;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final DpProperty translationY;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private final DpProperty translationZ;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private final FloatProperty pivotX;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private final FloatProperty pivotY;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final FloatProperty horizontalChainWeight;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private final FloatProperty verticalChainWeight;

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\u000b\u001a\u00020\n2\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00062\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m150671d2 = {"Landroidx/constraintlayout/compose/ConstrainScope$DimensionProperty;", "Lkotlin/properties/ObservableProperty;", "Landroidx/constraintlayout/compose/Dimension;", "initialValue", "<init>", "(Landroidx/constraintlayout/compose/ConstrainScope;Landroidx/constraintlayout/compose/Dimension;)V", "Lkotlin/reflect/KProperty;", "property", "oldValue", "newValue", "", "a", "(Lkotlin/reflect/KProperty;Landroidx/constraintlayout/compose/Dimension;Landroidx/constraintlayout/compose/Dimension;)V", "constraintlayout-compose_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    private final class DimensionProperty extends ObservableProperty<Dimension> {
        public DimensionProperty(Dimension dimension) {
            super(dimension);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // kotlin.properties.ObservableProperty
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void afterChange(KProperty property, Dimension oldValue, Dimension newValue) {
            CLObject containerObject = ConstrainScope.this.getContainerObject();
            String name = property.getName();
            Intrinsics.m151742h(newValue, "null cannot be cast to non-null type androidx.constraintlayout.compose.DimensionDescription");
            containerObject.m24768U(name, ((DimensionDescription) newValue).m24062a());
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J.\u0010\r\u001a\u00020\f2\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\b2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0002H\u0014ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0011"}, m150671d2 = {"Landroidx/constraintlayout/compose/ConstrainScope$DpProperty;", "Lkotlin/properties/ObservableProperty;", "Landroidx/compose/ui/unit/Dp;", "initialValue", "", "nameOverride", "<init>", "(Landroidx/constraintlayout/compose/ConstrainScope;FLjava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lkotlin/reflect/KProperty;", "property", "oldValue", "newValue", "", "a", "(Lkotlin/reflect/KProperty;FF)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "constraintlayout-compose_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    private final class DpProperty extends ObservableProperty<C1840Dp> {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String nameOverride;

        private DpProperty(float f3, String str) {
            super(C1840Dp.m23551d(f3));
            this.nameOverride = str;
        }

        public /* synthetic */ DpProperty(ConstrainScope constrainScope, float f3, String str, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(constrainScope, f3, (i3 & 2) != 0 ? null : str, null);
        }

        public /* synthetic */ DpProperty(ConstrainScope constrainScope, float f3, String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(f3, str);
        }

        /* JADX INFO: renamed from: a */
        protected void m23971a(KProperty property, float oldValue, float newValue) {
            if (Float.isNaN(newValue)) {
                return;
            }
            CLObject containerObject = ConstrainScope.this.getContainerObject();
            String name = this.nameOverride;
            if (name == null) {
                name = property.getName();
            }
            containerObject.m24769V(name, newValue);
        }

        @Override // kotlin.properties.ObservableProperty
        public /* bridge */ /* synthetic */ void afterChange(KProperty kProperty, Object obj, Object obj2) {
            m23971a(kProperty, ((C1840Dp) obj).getValue(), ((C1840Dp) obj2).getValue());
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J+\u0010\r\u001a\u00020\f2\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\b2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m150671d2 = {"Landroidx/constraintlayout/compose/ConstrainScope$FloatProperty;", "Lkotlin/properties/ObservableProperty;", "", "initialValue", "", "nameOverride", "<init>", "(Landroidx/constraintlayout/compose/ConstrainScope;FLjava/lang/String;)V", "Lkotlin/reflect/KProperty;", "property", "oldValue", "newValue", "", "a", "(Lkotlin/reflect/KProperty;FF)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "constraintlayout-compose_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    private final class FloatProperty extends ObservableProperty<Float> {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String nameOverride;

        public FloatProperty(float f3, String str) {
            super(Float.valueOf(f3));
            this.nameOverride = str;
        }

        public /* synthetic */ FloatProperty(ConstrainScope constrainScope, float f3, String str, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(f3, (i3 & 2) != 0 ? null : str);
        }

        /* JADX INFO: renamed from: a */
        protected void m23972a(KProperty property, float oldValue, float newValue) {
            if (Float.isNaN(newValue)) {
                return;
            }
            CLObject containerObject = ConstrainScope.this.getContainerObject();
            String name = this.nameOverride;
            if (name == null) {
                name = property.getName();
            }
            containerObject.m24769V(name, newValue);
        }

        @Override // kotlin.properties.ObservableProperty
        public /* bridge */ /* synthetic */ void afterChange(KProperty kProperty, Object obj, Object obj2) {
            m23972a(kProperty, ((Number) obj).floatValue(), ((Number) obj2).floatValue());
        }
    }

    /* JADX WARN: Type inference failed for: r15v3, types: [androidx.constraintlayout.compose.ConstrainScope$visibility$2] */
    public ConstrainScope(Object obj, CLObject cLObject) {
        this.id = obj;
        this.containerObject = cLObject;
        this.start = new ConstraintVerticalAnchorable(-2, cLObject);
        this.absoluteLeft = new ConstraintVerticalAnchorable(0, cLObject);
        this.top = new ConstraintHorizontalAnchorable(0, cLObject);
        this.end = new ConstraintVerticalAnchorable(-1, cLObject);
        this.absoluteRight = new ConstraintVerticalAnchorable(1, cLObject);
        this.bottom = new ConstraintHorizontalAnchorable(1, cLObject);
        this.baseline = new ConstraintBaselineAnchorable(cLObject);
        Dimension.Companion companion = Dimension.INSTANCE;
        this.width = new DimensionProperty(companion.m24061b());
        this.height = new DimensionProperty(companion.m24061b());
        final Visibility visibilityM24284a = Visibility.INSTANCE.m24284a();
        this.visibility = new ObservableProperty<Visibility>(visibilityM24284a) { // from class: androidx.constraintlayout.compose.ConstrainScope$visibility$2
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // kotlin.properties.ObservableProperty
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void afterChange(KProperty property, Visibility oldValue, Visibility newValue) {
                this.f31055b.getContainerObject().m24770X(property.getName(), newValue.getName());
            }
        };
        this.alpha = 1.0f;
        int i3 = 2;
        DefaultConstructorMarker defaultConstructorMarker = null;
        String str = null;
        this.scaleX = new FloatProperty(this, 1.0f, str, i3, defaultConstructorMarker);
        int i4 = 2;
        DefaultConstructorMarker defaultConstructorMarker2 = null;
        String str2 = null;
        this.scaleY = new FloatProperty(this, 1.0f, str2, i4, defaultConstructorMarker2);
        float f3 = 0.0f;
        this.rotationX = new FloatProperty(this, f3, str, i3, defaultConstructorMarker);
        this.rotationY = new FloatProperty(this, 0.0f, str2, i4, defaultConstructorMarker2);
        this.rotationZ = new FloatProperty(this, f3, str, i3, defaultConstructorMarker);
        float f4 = 0;
        this.translationX = new DpProperty(this, C1840Dp.m23553h(f4), str2, i4, defaultConstructorMarker2);
        int i5 = 2;
        DefaultConstructorMarker defaultConstructorMarker3 = null;
        String str3 = null;
        this.translationY = new DpProperty(this, C1840Dp.m23553h(f4), str3, i5, defaultConstructorMarker3);
        int i6 = 2;
        DefaultConstructorMarker defaultConstructorMarker4 = null;
        String str4 = null;
        this.translationZ = new DpProperty(this, C1840Dp.m23553h(f4), str4, i6, defaultConstructorMarker4);
        this.pivotX = new FloatProperty(this, 0.5f, str3, i5, defaultConstructorMarker3);
        this.pivotY = new FloatProperty(this, 0.5f, str4, i6, defaultConstructorMarker4);
        this.horizontalChainWeight = new FloatProperty(Float.NaN, "hWeight");
        this.verticalChainWeight = new FloatProperty(Float.NaN, "vWeight");
        this.horizontalBias = 0.5f;
        this.verticalBias = 0.5f;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final HorizontalAnchorable getBottom() {
        return this.bottom;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final CLObject getContainerObject() {
        return this.containerObject;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final VerticalAnchorable getEnd() {
        return this.end;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final ConstrainedLayoutReference getParent() {
        return this.parent;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final VerticalAnchorable getStart() {
        return this.start;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final HorizontalAnchorable getTop() {
        return this.top;
    }

    /* JADX INFO: renamed from: g */
    public final void m23968g(Dimension dimension) {
        this.height.setValue(this, f31021C[1], dimension);
    }

    /* JADX INFO: renamed from: h */
    public final void m23969h(Dimension dimension) {
        this.width.setValue(this, f31021C[0], dimension);
    }
}
