package com.yandex.div.core.view2.divs;

import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.DisplayMetrics;
import androidx.core.view.OneShotPreDrawListener;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.core.Div2Logger;
import com.yandex.div.core.expression.variables.TwoWayIntegerVariableBinder;
import com.yandex.div.core.font.DivTypefaceProvider;
import com.yandex.div.core.state.DivStatePath;
import com.yandex.div.core.util.ExpressionSubscribersKt;
import com.yandex.div.core.view2.BindingContext;
import com.yandex.div.core.view2.Div2View;
import com.yandex.div.core.view2.DivViewBinder;
import com.yandex.div.core.view2.divs.widgets.DivSliderView;
import com.yandex.div.core.view2.errors.ErrorCollector;
import com.yandex.div.core.view2.errors.ErrorCollectors;
import com.yandex.div.internal.Assert;
import com.yandex.div.internal.KAssert;
import com.yandex.div.internal.widget.slider.AbstractC19055c;
import com.yandex.div.internal.widget.slider.SliderTextStyle;
import com.yandex.div.internal.widget.slider.SliderView;
import com.yandex.div.internal.widget.slider.shapes.TextDrawable;
import com.yandex.div.json.expressions.Expression;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div2.DivDimension;
import com.yandex.div2.DivDrawable;
import com.yandex.div2.DivEdgeInsets;
import com.yandex.div2.DivFontWeight;
import com.yandex.div2.DivPoint;
import com.yandex.div2.DivSizeUnit;
import com.yandex.div2.DivSlider;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 ]2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001^BC\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0001\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J3\u0010\u001c\u001a\u00020\u001b*\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ+\u0010\u001e\u001a\u00020\u001b*\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ#\u0010\"\u001a\u00020\u001b*\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J#\u0010%\u001a\u00020\u001b*\u00020$2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b%\u0010&J%\u0010'\u001a\u00020\u001b*\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010!\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b'\u0010#J#\u0010(\u001a\u00020\u001b*\u00020$2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b(\u0010&J%\u0010+\u001a\u00020\u001b*\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010*\u001a\u0004\u0018\u00010)H\u0002¢\u0006\u0004\b+\u0010,J%\u0010.\u001a\u00020\u001b*\u00020$2\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010-\u001a\u0004\u0018\u00010)H\u0002¢\u0006\u0004\b.\u0010/J%\u00100\u001a\u00020\u001b*\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010*\u001a\u0004\u0018\u00010)H\u0002¢\u0006\u0004\b0\u0010,J%\u00101\u001a\u00020\u001b*\u00020$2\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010-\u001a\u0004\u0018\u00010)H\u0002¢\u0006\u0004\b1\u0010/J3\u00102\u001a\u00020\u001b*\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b2\u0010\u001dJ+\u00105\u001a\u00020\u001b*\u00020\u00032\u0006\u00104\u001a\u0002032\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b5\u00106J#\u00107\u001a\u00020\u001b*\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b7\u00108J#\u0010:\u001a\u00020\u001b*\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u00109\u001a\u00020 H\u0002¢\u0006\u0004\b:\u0010#J#\u0010;\u001a\u00020\u001b*\u00020$2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u00109\u001a\u00020 H\u0002¢\u0006\u0004\b;\u0010&J#\u0010<\u001a\u00020\u001b*\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u00109\u001a\u00020 H\u0002¢\u0006\u0004\b<\u0010#J#\u0010=\u001a\u00020\u001b*\u00020$2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u00109\u001a\u00020 H\u0002¢\u0006\u0004\b=\u0010&J#\u0010>\u001a\u00020\u001b*\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b>\u00108J%\u0010@\u001a\u00020\u001b*\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010?\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b@\u0010#J%\u0010A\u001a\u00020\u001b*\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010?\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\bA\u0010#J%\u0010B\u001a\u00020\u001b*\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010?\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\bB\u0010#J%\u0010C\u001a\u00020\u001b*\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010?\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\bC\u0010#J\u0013\u0010D\u001a\u00020\u001b*\u00020\u0003H\u0002¢\u0006\u0004\bD\u0010EJ#\u0010F\u001a\u00020\u001b*\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\bF\u00108J/\u0010J\u001a\u00020\u001b2\u0006\u0010H\u001a\u00020G2\u0006\u0010I\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\bJ\u0010KR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010<R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u0018\u0010\\\u001a\u0004\u0018\u00010Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[¨\u0006_"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/DivSliderBinder;", "Lcom/yandex/div/core/view2/DivViewBinder;", "Lcom/yandex/div2/DivSlider;", "Lcom/yandex/div/core/view2/divs/widgets/DivSliderView;", "Lcom/yandex/div/core/view2/divs/DivBaseBinder;", "baseBinder", "Lcom/yandex/div/core/Div2Logger;", "logger", "Lcom/yandex/div/core/font/DivTypefaceProvider;", "typefaceProvider", "Lcom/yandex/div/core/expression/variables/TwoWayIntegerVariableBinder;", "variableBinder", "Lcom/yandex/div/core/view2/errors/ErrorCollectors;", "errorCollectors", "", "horizontalInterceptionAngle", "", "visualErrorsEnabled", "<init>", "(Lcom/yandex/div/core/view2/divs/DivBaseBinder;Lcom/yandex/div/core/Div2Logger;Lcom/yandex/div/core/font/DivTypefaceProvider;Lcom/yandex/div/core/expression/variables/TwoWayIntegerVariableBinder;Lcom/yandex/div/core/view2/errors/ErrorCollectors;FZ)V", TtmlNode.TAG_DIV, "Lcom/yandex/div/core/view2/Div2View;", "divView", "Lcom/yandex/div/core/state/DivStatePath;", "path", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", "", "I", "(Lcom/yandex/div/core/view2/divs/widgets/DivSliderView;Lcom/yandex/div2/DivSlider;Lcom/yandex/div/core/view2/Div2View;Lcom/yandex/div/core/state/DivStatePath;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", "B", "(Lcom/yandex/div/core/view2/divs/widgets/DivSliderView;Lcom/yandex/div2/DivSlider;Lcom/yandex/div/core/view2/Div2View;Lcom/yandex/div/core/state/DivStatePath;)V", "Lcom/yandex/div2/DivDrawable;", "thumbStyle", "z", "(Lcom/yandex/div/core/view2/divs/widgets/DivSliderView;Lcom/yandex/div/json/expressions/ExpressionResolver;Lcom/yandex/div2/DivDrawable;)V", "Lcom/yandex/div/internal/widget/slider/SliderView;", "o", "(Lcom/yandex/div/internal/widget/slider/SliderView;Lcom/yandex/div/json/expressions/ExpressionResolver;Lcom/yandex/div2/DivDrawable;)V", "w", "m", "Lcom/yandex/div2/DivSlider$TextStyle;", "thumbTextStyle", "A", "(Lcom/yandex/div/core/view2/divs/widgets/DivSliderView;Lcom/yandex/div/json/expressions/ExpressionResolver;Lcom/yandex/div2/DivSlider$TextStyle;)V", "textStyle", TtmlNode.TAG_P, "(Lcom/yandex/div/internal/widget/slider/SliderView;Lcom/yandex/div/json/expressions/ExpressionResolver;Lcom/yandex/div2/DivSlider$TextStyle;)V", "x", C13832nb.f102296q, "H", "", "variableName", "y", "(Lcom/yandex/div/core/view2/divs/widgets/DivSliderView;Ljava/lang/String;Lcom/yandex/div/core/view2/Div2View;Lcom/yandex/div/core/state/DivStatePath;)V", "K", "(Lcom/yandex/div/core/view2/divs/widgets/DivSliderView;Lcom/yandex/div2/DivSlider;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", "trackStyle", "E", "s", "F", "t", "J", "tickMarkStyle", "C", CampaignEx.JSON_KEY_AD_Q, "D", "r", "v", "(Lcom/yandex/div/core/view2/divs/widgets/DivSliderView;)V", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "Lcom/yandex/div/core/view2/BindingContext;", "context", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "u", "(Lcom/yandex/div/core/view2/BindingContext;Lcom/yandex/div/core/view2/divs/widgets/DivSliderView;Lcom/yandex/div2/DivSlider;Lcom/yandex/div/core/state/DivStatePath;)V", "a", "Lcom/yandex/div/core/view2/divs/DivBaseBinder;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div/core/Div2Logger;", "c", "Lcom/yandex/div/core/font/DivTypefaceProvider;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/yandex/div/core/expression/variables/TwoWayIntegerVariableBinder;", "e", "Lcom/yandex/div/core/view2/errors/ErrorCollectors;", "f", "g", "Z", "Lcom/yandex/div/core/view2/errors/ErrorCollector;", "h", "Lcom/yandex/div/core/view2/errors/ErrorCollector;", "errorCollector", "i", "Companion", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class DivSliderBinder implements DivViewBinder<DivSlider, DivSliderView> {

    /* JADX INFO: renamed from: i */
    private static final Companion f133335i = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final DivBaseBinder baseBinder;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Div2Logger logger;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final DivTypefaceProvider typefaceProvider;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final TwoWayIntegerVariableBinder variableBinder;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final ErrorCollectors errorCollectors;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final float horizontalInterceptionAngle;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final boolean visualErrorsEnabled;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private ErrorCollector errorCollector;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\f\u001a\u00020\u000b*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ)\u0010\u0012\u001a\u00020\u0011*\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0016\u001a\u00020\u0011*\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/DivSliderBinder$Companion;", "", "<init>", "()V", "Lcom/yandex/div2/DivSlider$TextStyle;", "Landroid/util/DisplayMetrics;", "metrics", "Lcom/yandex/div/core/font/DivTypefaceProvider;", "typefaceProvider", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", "Lcom/yandex/div/internal/widget/slider/SliderTextStyle;", "c", "(Lcom/yandex/div2/DivSlider$TextStyle;Landroid/util/DisplayMetrics;Lcom/yandex/div/core/font/DivTypefaceProvider;Lcom/yandex/div/json/expressions/ExpressionResolver;)Lcom/yandex/div/internal/widget/slider/SliderTextStyle;", "Lcom/yandex/div2/DivEdgeInsets;", "", "margin", "", "a", "(Lcom/yandex/div2/DivEdgeInsets;JLcom/yandex/div/json/expressions/ExpressionResolver;Landroid/util/DisplayMetrics;)I", "Lcom/yandex/div2/DivSizeUnit;", "unit", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(JLcom/yandex/div2/DivSizeUnit;Landroid/util/DisplayMetrics;)I", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    @SourceDebugExtension
    static final class Companion {

        /* JADX INFO: loaded from: classes11.dex */
        @Metadata(m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
        public /* synthetic */ class WhenMappings {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f133344a;

            static {
                int[] iArr = new int[DivSizeUnit.values().length];
                try {
                    iArr[DivSizeUnit.DP.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[DivSizeUnit.SP.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[DivSizeUnit.PX.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f133344a = iArr;
            }
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final int m121855a(DivEdgeInsets divEdgeInsets, long j3, ExpressionResolver resolver, DisplayMetrics metrics) {
            Intrinsics.m151744j(divEdgeInsets, "<this>");
            Intrinsics.m151744j(resolver, "resolver");
            Intrinsics.m151744j(metrics, "metrics");
            return m121856b(j3, (DivSizeUnit) divEdgeInsets.unit.mo124184c(resolver), metrics);
        }

        /* JADX INFO: renamed from: b */
        public final int m121856b(long j3, DivSizeUnit unit, DisplayMetrics metrics) {
            Intrinsics.m151744j(unit, "unit");
            Intrinsics.m151744j(metrics, "metrics");
            int i3 = WhenMappings.f133344a[unit.ordinal()];
            if (i3 == 1) {
                return BaseDivViewExtensionsKt.m121325H(Long.valueOf(j3), metrics);
            }
            if (i3 == 2) {
                return BaseDivViewExtensionsKt.m121383p0(Long.valueOf(j3), metrics);
            }
            if (i3 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            long j4 = j3 >> 31;
            if (j4 == 0 || j4 == -1) {
                return (int) j3;
            }
            KAssert kAssert = KAssert.f135472a;
            if (Assert.m123228q()) {
                Assert.m123222k("Unable convert '" + j3 + "' to Int");
            }
            return j3 > 0 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
        }

        /* JADX INFO: renamed from: c */
        public final SliderTextStyle m121857c(DivSlider.TextStyle textStyle, DisplayMetrics metrics, DivTypefaceProvider typefaceProvider, ExpressionResolver resolver) {
            DivDimension divDimension;
            DivDimension divDimension2;
            Intrinsics.m151744j(textStyle, "<this>");
            Intrinsics.m151744j(metrics, "metrics");
            Intrinsics.m151744j(typefaceProvider, "typefaceProvider");
            Intrinsics.m151744j(resolver, "resolver");
            float fM121342Q = BaseDivViewExtensionsKt.m121342Q(((Number) textStyle.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_FONT_SIZE java.lang.String.mo124184c(resolver)).longValue(), (DivSizeUnit) textStyle.fontSizeUnit.mo124184c(resolver), metrics);
            DivFontWeight divFontWeight = (DivFontWeight) textStyle.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_FONT_WEIGHT java.lang.String.mo124184c(resolver);
            Expression expression = textStyle.fontWeightValue;
            Typeface typefaceM121357c0 = BaseDivViewExtensionsKt.m121357c0(BaseDivViewExtensionsKt.m121359d0(divFontWeight, expression != null ? (Long) expression.mo124184c(resolver) : null), typefaceProvider);
            DivPoint divPoint = textStyle.offset;
            float fM121318D0 = (divPoint == null || (divDimension2 = divPoint.x) == null) ? 0.0f : BaseDivViewExtensionsKt.m121318D0(divDimension2, metrics, resolver);
            DivPoint divPoint2 = textStyle.offset;
            return new SliderTextStyle(fM121342Q, typefaceM121357c0, fM121318D0, (divPoint2 == null || (divDimension = divPoint2.y) == null) ? 0.0f : BaseDivViewExtensionsKt.m121318D0(divDimension, metrics, resolver), ((Number) textStyle.textColor.mo124184c(resolver)).intValue());
        }
    }

    public DivSliderBinder(DivBaseBinder baseBinder, Div2Logger logger, DivTypefaceProvider typefaceProvider, TwoWayIntegerVariableBinder variableBinder, ErrorCollectors errorCollectors, float f3, boolean z2) {
        Intrinsics.m151744j(baseBinder, "baseBinder");
        Intrinsics.m151744j(logger, "logger");
        Intrinsics.m151744j(typefaceProvider, "typefaceProvider");
        Intrinsics.m151744j(variableBinder, "variableBinder");
        Intrinsics.m151744j(errorCollectors, "errorCollectors");
        this.baseBinder = baseBinder;
        this.logger = logger;
        this.typefaceProvider = typefaceProvider;
        this.variableBinder = variableBinder;
        this.errorCollectors = errorCollectors;
        this.horizontalInterceptionAngle = f3;
        this.visualErrorsEnabled = z2;
    }

    /* JADX INFO: renamed from: A */
    private final void m121818A(final DivSliderView divSliderView, final ExpressionResolver expressionResolver, final DivSlider.TextStyle textStyle) {
        m121844p(divSliderView, expressionResolver, textStyle);
        if (textStyle == null) {
            return;
        }
        divSliderView.mo120776c(textStyle.textColor.mo124186f(expressionResolver, new Function1<Integer, Unit>() { // from class: com.yandex.div.core.view2.divs.DivSliderBinder$observeThumbTextStyle$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121866b(int i3) {
                this.f133371g.m121844p(divSliderView, expressionResolver, textStyle);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121866b(((Number) obj).intValue());
                return Unit.f175455a;
            }
        }));
    }

    /* JADX INFO: renamed from: B */
    private final void m121819B(final DivSliderView divSliderView, DivSlider divSlider, final Div2View div2View, DivStatePath divStatePath) {
        String str = divSlider.thumbValueVariable;
        if (str == null) {
            return;
        }
        divSliderView.mo120776c(this.variableBinder.m120482a(div2View, str, new TwoWayIntegerVariableBinder.Callbacks() { // from class: com.yandex.div.core.view2.divs.DivSliderBinder$observeThumbValue$callbacks$1
            @Override // com.yandex.div.core.expression.variables.TwoWayVariableBinder.Callbacks
            /* JADX INFO: renamed from: b */
            public void mo120484b(final Function1 valueUpdater) {
                Intrinsics.m151744j(valueUpdater, "valueUpdater");
                final DivSliderView divSliderView2 = divSliderView;
                final DivSliderBinder divSliderBinder = this;
                final Div2View div2View2 = div2View;
                divSliderView2.m123923u(new SliderView.ChangedListener() { // from class: com.yandex.div.core.view2.divs.DivSliderBinder$observeThumbValue$callbacks$1$setViewStateChangeListener$1
                    @Override // com.yandex.div.internal.widget.slider.SliderView.ChangedListener
                    /* JADX INFO: renamed from: a */
                    public void mo121863a(float value) {
                        divSliderBinder.logger.mo119954j(div2View2, divSliderView2, Float.valueOf(value));
                        valueUpdater.invoke(Long.valueOf(MathKt.m151833f(value)));
                    }

                    @Override // com.yandex.div.internal.widget.slider.SliderView.ChangedListener
                    /* JADX INFO: renamed from: b */
                    public /* synthetic */ void mo121864b(Float f3) {
                        AbstractC19055c.m123956a(this, f3);
                    }
                });
            }

            @Override // com.yandex.div.core.expression.variables.TwoWayVariableBinder.Callbacks
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public void mo120483a(Long value) {
                divSliderView.m123922K(value != null ? value.longValue() : 0.0f, false);
            }
        }, divStatePath));
    }

    /* JADX INFO: renamed from: C */
    private final void m121820C(final DivSliderView divSliderView, final ExpressionResolver expressionResolver, final DivDrawable divDrawable) {
        m121845q(divSliderView, expressionResolver, divDrawable);
        ExpressionSubscribersKt.m120781d(divSliderView, divDrawable, expressionResolver, new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivSliderBinder$observeTickMarkActiveStyle$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121868b(Object it) {
                Intrinsics.m151744j(it, "it");
                this.f133382g.m121845q(divSliderView, expressionResolver, divDrawable);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121868b(obj);
                return Unit.f175455a;
            }
        });
    }

    /* JADX INFO: renamed from: D */
    private final void m121821D(final DivSliderView divSliderView, final ExpressionResolver expressionResolver, final DivDrawable divDrawable) {
        m121846r(divSliderView, expressionResolver, divDrawable);
        ExpressionSubscribersKt.m120781d(divSliderView, divDrawable, expressionResolver, new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivSliderBinder$observeTickMarkInactiveStyle$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121869b(Object it) {
                Intrinsics.m151744j(it, "it");
                this.f133386g.m121846r(divSliderView, expressionResolver, divDrawable);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121869b(obj);
                return Unit.f175455a;
            }
        });
    }

    /* JADX INFO: renamed from: E */
    private final void m121822E(final DivSliderView divSliderView, final ExpressionResolver expressionResolver, final DivDrawable divDrawable) {
        m121847s(divSliderView, expressionResolver, divDrawable);
        ExpressionSubscribersKt.m120781d(divSliderView, divDrawable, expressionResolver, new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivSliderBinder$observeTrackActiveStyle$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121870b(Object it) {
                Intrinsics.m151744j(it, "it");
                this.f133390g.m121847s(divSliderView, expressionResolver, divDrawable);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121870b(obj);
                return Unit.f175455a;
            }
        });
    }

    /* JADX INFO: renamed from: F */
    private final void m121823F(final DivSliderView divSliderView, final ExpressionResolver expressionResolver, final DivDrawable divDrawable) {
        m121848t(divSliderView, expressionResolver, divDrawable);
        ExpressionSubscribersKt.m120781d(divSliderView, divDrawable, expressionResolver, new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivSliderBinder$observeTrackInactiveStyle$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121871b(Object it) {
                Intrinsics.m151744j(it, "it");
                this.f133394g.m121848t(divSliderView, expressionResolver, divDrawable);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121871b(obj);
                return Unit.f175455a;
            }
        });
    }

    /* JADX INFO: renamed from: G */
    private final void m121824G(final DivSliderView divSliderView, DivSlider divSlider, final ExpressionResolver expressionResolver) {
        divSliderView.getRanges().clear();
        List list = divSlider.ranges;
        if (list == null) {
            return;
        }
        final DisplayMetrics displayMetrics = divSliderView.getResources().getDisplayMetrics();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            DivSlider.Range range = (DivSlider.Range) it.next();
            final SliderView.Range range2 = new SliderView.Range();
            divSliderView.getRanges().add(range2);
            Expression expression = range.start;
            if (expression == null) {
                expression = divSlider.minValue;
            }
            divSliderView.mo120776c(expression.mo124187g(expressionResolver, new Function1<Long, Unit>() { // from class: com.yandex.div.core.view2.divs.DivSliderBinder$setupRanges$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m121872b(long j3) {
                    DivSliderBinder.Companion unused = DivSliderBinder.f133335i;
                    DivSliderView divSliderView2 = divSliderView;
                    range2.m123950p(j3);
                    divSliderView2.requestLayout();
                    divSliderView2.invalidate();
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m121872b(((Number) obj).longValue());
                    return Unit.f175455a;
                }
            }));
            Expression expression2 = range.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.END java.lang.String;
            if (expression2 == null) {
                expression2 = divSlider.maxValue;
            }
            divSliderView.mo120776c(expression2.mo124187g(expressionResolver, new Function1<Long, Unit>() { // from class: com.yandex.div.core.view2.divs.DivSliderBinder$setupRanges$1$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m121873b(long j3) {
                    DivSliderBinder.Companion unused = DivSliderBinder.f133335i;
                    DivSliderView divSliderView2 = divSliderView;
                    range2.m123945k(j3);
                    divSliderView2.requestLayout();
                    divSliderView2.invalidate();
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m121873b(((Number) obj).longValue());
                    return Unit.f175455a;
                }
            }));
            final DivEdgeInsets divEdgeInsets = range.margins;
            if (divEdgeInsets == null) {
                range2.m123948n(0);
                range2.m123947m(0);
                it = it;
            } else {
                Expression expression3 = divEdgeInsets.start;
                boolean z2 = (expression3 == null && divEdgeInsets.end == null) ? false : true;
                if (!z2) {
                    expression3 = divEdgeInsets.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.LEFT java.lang.String;
                }
                final Expression expression4 = expression3;
                final Expression expression5 = z2 ? divEdgeInsets.end : divEdgeInsets.right;
                if (expression4 != null) {
                    divSliderView.mo120776c(expression4.mo124186f(expressionResolver, new Function1<Long, Unit>() { // from class: com.yandex.div.core.view2.divs.DivSliderBinder$setupRanges$1$3$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m121874b(long j3) {
                            DivSliderBinder.Companion unused = DivSliderBinder.f133335i;
                            DivSliderView divSliderView2 = divSliderView;
                            SliderView.Range range3 = range2;
                            DivEdgeInsets divEdgeInsets2 = divEdgeInsets;
                            ExpressionResolver expressionResolver2 = expressionResolver;
                            DisplayMetrics metrics = displayMetrics;
                            DivSliderBinder.Companion companion = DivSliderBinder.f133335i;
                            Intrinsics.m151743i(metrics, "metrics");
                            range3.m123948n(companion.m121855a(divEdgeInsets2, j3, expressionResolver2, metrics));
                            divSliderView2.requestLayout();
                            divSliderView2.invalidate();
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m121874b(((Number) obj).longValue());
                            return Unit.f175455a;
                        }
                    }));
                }
                if (expression5 != null) {
                    divSliderView.mo120776c(expression5.mo124186f(expressionResolver, new Function1<Long, Unit>() { // from class: com.yandex.div.core.view2.divs.DivSliderBinder$setupRanges$1$3$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m121875b(long j3) {
                            DivSliderBinder.Companion unused = DivSliderBinder.f133335i;
                            DivSliderView divSliderView2 = divSliderView;
                            SliderView.Range range3 = range2;
                            DivEdgeInsets divEdgeInsets2 = divEdgeInsets;
                            ExpressionResolver expressionResolver2 = expressionResolver;
                            DisplayMetrics metrics = displayMetrics;
                            DivSliderBinder.Companion companion = DivSliderBinder.f133335i;
                            Intrinsics.m151743i(metrics, "metrics");
                            range3.m123947m(companion.m121855a(divEdgeInsets2, j3, expressionResolver2, metrics));
                            divSliderView2.requestLayout();
                            divSliderView2.invalidate();
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m121875b(((Number) obj).longValue());
                            return Unit.f175455a;
                        }
                    }));
                }
                divEdgeInsets.unit.mo124187g(expressionResolver, new Function1<DivSizeUnit, Unit>() { // from class: com.yandex.div.core.view2.divs.DivSliderBinder$setupRanges$1$3$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m121876b(DivSizeUnit unit) {
                        Intrinsics.m151744j(unit, "unit");
                        DivSliderBinder.Companion unused = DivSliderBinder.f133335i;
                        DivSliderView divSliderView2 = divSliderView;
                        Expression expression6 = expression4;
                        Expression expression7 = expression5;
                        SliderView.Range range3 = range2;
                        ExpressionResolver expressionResolver2 = expressionResolver;
                        DisplayMetrics metrics = displayMetrics;
                        if (expression6 != null) {
                            DivSliderBinder.Companion companion = DivSliderBinder.f133335i;
                            long jLongValue = ((Number) expression6.mo124184c(expressionResolver2)).longValue();
                            Intrinsics.m151743i(metrics, "metrics");
                            range3.m123948n(companion.m121856b(jLongValue, unit, metrics));
                        }
                        if (expression7 != null) {
                            DivSliderBinder.Companion companion2 = DivSliderBinder.f133335i;
                            long jLongValue2 = ((Number) expression7.mo124184c(expressionResolver2)).longValue();
                            Intrinsics.m151743i(metrics, "metrics");
                            range3.m123947m(companion2.m121856b(jLongValue2, unit, metrics));
                        }
                        divSliderView2.requestLayout();
                        divSliderView2.invalidate();
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m121876b((DivSizeUnit) obj);
                        return Unit.f175455a;
                    }
                });
            }
            DivDrawable divDrawable = range.trackActiveStyle;
            if (divDrawable == null) {
                divDrawable = divSlider.trackActiveStyle;
            }
            final DivDrawable divDrawable2 = divDrawable;
            Function1<Object, Unit> function1 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivSliderBinder$setupRanges$1$applyActiveTrackStyle$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m121877b(Object obj) {
                    Intrinsics.m151744j(obj, "<anonymous parameter 0>");
                    DivSliderBinder.Companion unused = DivSliderBinder.f133335i;
                    DivSliderView divSliderView2 = divSliderView;
                    SliderView.Range range3 = range2;
                    DivDrawable divDrawable3 = divDrawable2;
                    DisplayMetrics metrics = displayMetrics;
                    ExpressionResolver expressionResolver2 = expressionResolver;
                    Intrinsics.m151743i(metrics, "metrics");
                    range3.m123943i(BaseDivViewExtensionsKt.m121395v0(divDrawable3, metrics, expressionResolver2));
                    divSliderView2.requestLayout();
                    divSliderView2.invalidate();
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m121877b(obj);
                    return Unit.f175455a;
                }
            };
            Unit unit = Unit.f175455a;
            function1.invoke(unit);
            ExpressionSubscribersKt.m120781d(divSliderView, divDrawable2, expressionResolver, function1);
            DivDrawable divDrawable3 = range.trackInactiveStyle;
            if (divDrawable3 == null) {
                divDrawable3 = divSlider.trackInactiveStyle;
            }
            final DivDrawable divDrawable4 = divDrawable3;
            Function1<Object, Unit> function2 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivSliderBinder$setupRanges$1$applyInactiveTrackStyle$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m121878b(Object obj) {
                    Intrinsics.m151744j(obj, "<anonymous parameter 0>");
                    DivSliderBinder.Companion unused = DivSliderBinder.f133335i;
                    DivSliderView divSliderView2 = divSliderView;
                    SliderView.Range range3 = range2;
                    DivDrawable divDrawable5 = divDrawable4;
                    DisplayMetrics metrics = displayMetrics;
                    ExpressionResolver expressionResolver2 = expressionResolver;
                    Intrinsics.m151743i(metrics, "metrics");
                    range3.m123946l(BaseDivViewExtensionsKt.m121395v0(divDrawable5, metrics, expressionResolver2));
                    divSliderView2.requestLayout();
                    divSliderView2.invalidate();
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m121878b(obj);
                    return Unit.f175455a;
                }
            };
            function2.invoke(unit);
            ExpressionSubscribersKt.m120781d(divSliderView, divDrawable4, expressionResolver, function2);
            it = it;
        }
    }

    /* JADX INFO: renamed from: H */
    private final void m121825H(DivSliderView divSliderView, DivSlider divSlider, Div2View div2View, DivStatePath divStatePath, ExpressionResolver expressionResolver) {
        String str = divSlider.thumbSecondaryValueVariable;
        Unit unit = null;
        if (str == null) {
            divSliderView.setThumbSecondaryDrawable(null);
            divSliderView.m123921J(null, false);
            return;
        }
        m121852y(divSliderView, str, div2View, divStatePath);
        DivDrawable divDrawable = divSlider.thumbSecondaryStyle;
        if (divDrawable != null) {
            m121850w(divSliderView, expressionResolver, divDrawable);
            unit = Unit.f175455a;
        }
        if (unit == null) {
            m121850w(divSliderView, expressionResolver, divSlider.thumbStyle);
        }
        m121851x(divSliderView, expressionResolver, divSlider.thumbSecondaryTextStyle);
    }

    /* JADX INFO: renamed from: I */
    private final void m121826I(DivSliderView divSliderView, DivSlider divSlider, Div2View div2View, DivStatePath divStatePath, ExpressionResolver expressionResolver) {
        m121819B(divSliderView, divSlider, div2View, divStatePath);
        m121853z(divSliderView, expressionResolver, divSlider.thumbStyle);
        m121818A(divSliderView, expressionResolver, divSlider.thumbTextStyle);
    }

    /* JADX INFO: renamed from: J */
    private final void m121827J(DivSliderView divSliderView, DivSlider divSlider, ExpressionResolver expressionResolver) {
        m121820C(divSliderView, expressionResolver, divSlider.tickMarkActiveStyle);
        m121821D(divSliderView, expressionResolver, divSlider.tickMarkInactiveStyle);
    }

    /* JADX INFO: renamed from: K */
    private final void m121828K(DivSliderView divSliderView, DivSlider divSlider, ExpressionResolver expressionResolver) {
        m121822E(divSliderView, expressionResolver, divSlider.trackActiveStyle);
        m121823F(divSliderView, expressionResolver, divSlider.trackInactiveStyle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public final void m121841m(SliderView sliderView, ExpressionResolver expressionResolver, DivDrawable divDrawable) {
        DisplayMetrics displayMetrics = sliderView.getResources().getDisplayMetrics();
        Intrinsics.m151743i(displayMetrics, "resources.displayMetrics");
        sliderView.setThumbSecondaryDrawable(BaseDivViewExtensionsKt.m121395v0(divDrawable, displayMetrics, expressionResolver));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public final void m121842n(SliderView sliderView, ExpressionResolver expressionResolver, DivSlider.TextStyle textStyle) {
        TextDrawable textDrawable;
        if (textStyle != null) {
            Companion companion = f133335i;
            DisplayMetrics displayMetrics = sliderView.getResources().getDisplayMetrics();
            Intrinsics.m151743i(displayMetrics, "resources.displayMetrics");
            textDrawable = new TextDrawable(companion.m121857c(textStyle, displayMetrics, this.typefaceProvider, expressionResolver));
        } else {
            textDrawable = null;
        }
        sliderView.setThumbSecondTextDrawable(textDrawable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public final void m121843o(SliderView sliderView, ExpressionResolver expressionResolver, DivDrawable divDrawable) {
        DisplayMetrics displayMetrics = sliderView.getResources().getDisplayMetrics();
        Intrinsics.m151743i(displayMetrics, "resources.displayMetrics");
        sliderView.setThumbDrawable(BaseDivViewExtensionsKt.m121395v0(divDrawable, displayMetrics, expressionResolver));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public final void m121844p(SliderView sliderView, ExpressionResolver expressionResolver, DivSlider.TextStyle textStyle) {
        TextDrawable textDrawable;
        if (textStyle != null) {
            Companion companion = f133335i;
            DisplayMetrics displayMetrics = sliderView.getResources().getDisplayMetrics();
            Intrinsics.m151743i(displayMetrics, "resources.displayMetrics");
            textDrawable = new TextDrawable(companion.m121857c(textStyle, displayMetrics, this.typefaceProvider, expressionResolver));
        } else {
            textDrawable = null;
        }
        sliderView.setThumbTextDrawable(textDrawable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public final void m121845q(DivSliderView divSliderView, ExpressionResolver expressionResolver, DivDrawable divDrawable) {
        Drawable drawableM121395v0;
        if (divDrawable != null) {
            DisplayMetrics displayMetrics = divSliderView.getResources().getDisplayMetrics();
            Intrinsics.m151743i(displayMetrics, "resources.displayMetrics");
            drawableM121395v0 = BaseDivViewExtensionsKt.m121395v0(divDrawable, displayMetrics, expressionResolver);
        } else {
            drawableM121395v0 = null;
        }
        divSliderView.setActiveTickMarkDrawable(drawableM121395v0);
        m121849v(divSliderView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public final void m121846r(DivSliderView divSliderView, ExpressionResolver expressionResolver, DivDrawable divDrawable) {
        Drawable drawableM121395v0;
        if (divDrawable != null) {
            DisplayMetrics displayMetrics = divSliderView.getResources().getDisplayMetrics();
            Intrinsics.m151743i(displayMetrics, "resources.displayMetrics");
            drawableM121395v0 = BaseDivViewExtensionsKt.m121395v0(divDrawable, displayMetrics, expressionResolver);
        } else {
            drawableM121395v0 = null;
        }
        divSliderView.setInactiveTickMarkDrawable(drawableM121395v0);
        m121849v(divSliderView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public final void m121847s(SliderView sliderView, ExpressionResolver expressionResolver, DivDrawable divDrawable) {
        DisplayMetrics displayMetrics = sliderView.getResources().getDisplayMetrics();
        Intrinsics.m151743i(displayMetrics, "resources.displayMetrics");
        sliderView.setActiveTrackDrawable(BaseDivViewExtensionsKt.m121395v0(divDrawable, displayMetrics, expressionResolver));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public final void m121848t(SliderView sliderView, ExpressionResolver expressionResolver, DivDrawable divDrawable) {
        DisplayMetrics displayMetrics = sliderView.getResources().getDisplayMetrics();
        Intrinsics.m151743i(displayMetrics, "resources.displayMetrics");
        sliderView.setInactiveTrackDrawable(BaseDivViewExtensionsKt.m121395v0(divDrawable, displayMetrics, expressionResolver));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public final void m121849v(final DivSliderView divSliderView) {
        if (!this.visualErrorsEnabled || this.errorCollector == null) {
            return;
        }
        Intrinsics.m151743i(OneShotPreDrawListener.m27830a(divSliderView, new Runnable() { // from class: com.yandex.div.core.view2.divs.DivSliderBinder$checkSliderTicks$$inlined$doOnPreDraw$1
            @Override // java.lang.Runnable
            public final void run() {
                ErrorCollector errorCollector;
                if (divSliderView.getActiveTickMarkDrawable() == null && divSliderView.getInactiveTickMarkDrawable() == null) {
                    return;
                }
                float maxValue = divSliderView.getMaxValue() - divSliderView.getMinValue();
                Drawable activeTickMarkDrawable = divSliderView.getActiveTickMarkDrawable();
                boolean z2 = false;
                int intrinsicWidth = activeTickMarkDrawable != null ? activeTickMarkDrawable.getIntrinsicWidth() : 0;
                Drawable inactiveTickMarkDrawable = divSliderView.getInactiveTickMarkDrawable();
                if (Math.max(intrinsicWidth, inactiveTickMarkDrawable != null ? inactiveTickMarkDrawable.getIntrinsicWidth() : 0) * maxValue <= divSliderView.getWidth() || this.errorCollector == null) {
                    return;
                }
                ErrorCollector errorCollector2 = this.errorCollector;
                Intrinsics.m151741g(errorCollector2);
                Iterator itM122379d = errorCollector2.m122379d();
                while (itM122379d.hasNext()) {
                    if (Intrinsics.m151739e(((Throwable) itM122379d.next()).getMessage(), "Slider ticks overlap each other.")) {
                        z2 = true;
                    }
                }
                if (z2 || (errorCollector = this.errorCollector) == null) {
                    return;
                }
                errorCollector.m122381f(new Throwable("Slider ticks overlap each other."));
            }
        }), "View.doOnPreDraw(\n    cr…dd(this) { action(this) }");
    }

    /* JADX INFO: renamed from: w */
    private final void m121850w(final DivSliderView divSliderView, final ExpressionResolver expressionResolver, final DivDrawable divDrawable) {
        if (divDrawable == null) {
            return;
        }
        m121841m(divSliderView, expressionResolver, divDrawable);
        ExpressionSubscribersKt.m120781d(divSliderView, divDrawable, expressionResolver, new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivSliderBinder$observeThumbSecondaryStyle$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121860b(Object it) {
                Intrinsics.m151744j(it, "it");
                this.f133352g.m121841m(divSliderView, expressionResolver, divDrawable);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121860b(obj);
                return Unit.f175455a;
            }
        });
    }

    /* JADX INFO: renamed from: x */
    private final void m121851x(final DivSliderView divSliderView, final ExpressionResolver expressionResolver, final DivSlider.TextStyle textStyle) {
        m121842n(divSliderView, expressionResolver, textStyle);
        if (textStyle == null) {
            return;
        }
        divSliderView.mo120776c(textStyle.textColor.mo124186f(expressionResolver, new Function1<Integer, Unit>() { // from class: com.yandex.div.core.view2.divs.DivSliderBinder$observeThumbSecondaryTextStyle$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121861b(int i3) {
                this.f133356g.m121842n(divSliderView, expressionResolver, textStyle);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121861b(((Number) obj).intValue());
                return Unit.f175455a;
            }
        }));
    }

    /* JADX INFO: renamed from: y */
    private final void m121852y(final DivSliderView divSliderView, String str, final Div2View div2View, DivStatePath divStatePath) {
        divSliderView.mo120776c(this.variableBinder.m120482a(div2View, str, new TwoWayIntegerVariableBinder.Callbacks() { // from class: com.yandex.div.core.view2.divs.DivSliderBinder$observeThumbSecondaryValue$callbacks$1
            @Override // com.yandex.div.core.expression.variables.TwoWayVariableBinder.Callbacks
            /* JADX INFO: renamed from: b */
            public void mo120484b(final Function1 valueUpdater) {
                Intrinsics.m151744j(valueUpdater, "valueUpdater");
                final DivSliderView divSliderView2 = divSliderView;
                final DivSliderBinder divSliderBinder = this;
                final Div2View div2View2 = div2View;
                divSliderView2.m123923u(new SliderView.ChangedListener() { // from class: com.yandex.div.core.view2.divs.DivSliderBinder$observeThumbSecondaryValue$callbacks$1$setViewStateChangeListener$1
                    @Override // com.yandex.div.internal.widget.slider.SliderView.ChangedListener
                    /* JADX INFO: renamed from: a */
                    public /* synthetic */ void mo121863a(float f3) {
                        AbstractC19055c.m123957b(this, f3);
                    }

                    @Override // com.yandex.div.internal.widget.slider.SliderView.ChangedListener
                    /* JADX INFO: renamed from: b */
                    public void mo121864b(Float value) {
                        divSliderBinder.logger.mo119954j(div2View2, divSliderView2, value);
                        valueUpdater.invoke(Long.valueOf(value != null ? MathKt.m151833f(value.floatValue()) : 0L));
                    }
                });
            }

            @Override // com.yandex.div.core.expression.variables.TwoWayVariableBinder.Callbacks
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public void mo120483a(Long value) {
                divSliderView.m123921J(value != null ? Float.valueOf(value.longValue()) : null, false);
            }
        }, divStatePath));
    }

    /* JADX INFO: renamed from: z */
    private final void m121853z(final DivSliderView divSliderView, final ExpressionResolver expressionResolver, final DivDrawable divDrawable) {
        m121843o(divSliderView, expressionResolver, divDrawable);
        ExpressionSubscribersKt.m120781d(divSliderView, divDrawable, expressionResolver, new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivSliderBinder$observeThumbStyle$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121865b(Object it) {
                Intrinsics.m151744j(it, "it");
                this.f133367g.m121843o(divSliderView, expressionResolver, divDrawable);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121865b(obj);
                return Unit.f175455a;
            }
        });
    }

    /* JADX INFO: renamed from: u */
    public void m121854u(BindingContext context, final DivSliderView view, DivSlider div, DivStatePath path) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(div, "div");
        Intrinsics.m151744j(path, "path");
        DivSlider div2 = view.getDiv();
        Div2View divView = context.getDivView();
        this.errorCollector = this.errorCollectors.m122383a(divView.getDataTag(), divView.getDivData());
        if (div == div2) {
            return;
        }
        ExpressionResolver expressionResolver = context.getExpressionResolver();
        this.baseBinder.m121553M(context, view, div, div2);
        view.setInterceptionAngle(this.horizontalInterceptionAngle);
        view.mo120776c(div.minValue.mo124187g(expressionResolver, new Function1<Long, Unit>() { // from class: com.yandex.div.core.view2.divs.DivSliderBinder$bindView$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121858b(long j3) {
                view.setMinValue(j3);
                this.m121849v(view);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121858b(((Number) obj).longValue());
                return Unit.f175455a;
            }
        }));
        view.mo120776c(div.maxValue.mo124187g(expressionResolver, new Function1<Long, Unit>() { // from class: com.yandex.div.core.view2.divs.DivSliderBinder$bindView$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121859b(long j3) {
                view.setMaxValue(j3);
                this.m121849v(view);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121859b(((Number) obj).longValue());
                return Unit.f175455a;
            }
        }));
        view.m123924v();
        m121826I(view, div, divView, path, expressionResolver);
        m121825H(view, div, divView, path, expressionResolver);
        m121828K(view, div, expressionResolver);
        m121827J(view, div, expressionResolver);
        m121824G(view, div, expressionResolver);
    }
}
