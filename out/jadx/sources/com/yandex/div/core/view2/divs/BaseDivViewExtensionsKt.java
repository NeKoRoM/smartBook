package com.yandex.div.core.view2.divs;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.core.view.GestureDetectorCompat;
import androidx.core.view.OneShotPreDrawListener;
import androidx.core.view.ViewGroupKt;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.drive.DriveFile;
import com.json.C13832nb;
import com.json.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import com.unity3d.services.UnityAdsConstants;
import com.yandex.div.core.Disposable;
import com.yandex.div.core.expression.ExpressionFallbacksHelperKt;
import com.yandex.div.core.expression.ExpressionsRuntime;
import com.yandex.div.core.expression.local.RuntimeStore;
import com.yandex.div.core.font.DivTypefaceProvider;
import com.yandex.div.core.state.DivPathUtils;
import com.yandex.div.core.state.DivStatePath;
import com.yandex.div.core.util.DivUtilKt;
import com.yandex.div.core.util.ViewsKt;
import com.yandex.div.core.view2.BindingContext;
import com.yandex.div.core.view2.Div2View;
import com.yandex.div.core.view2.DivBinder;
import com.yandex.div.core.view2.DivGestureListener;
import com.yandex.div.core.view2.DivVisibilityActionTracker;
import com.yandex.div.core.view2.animations.UtilsKt;
import com.yandex.div.core.view2.divs.widgets.BitmapEffectHelper;
import com.yandex.div.core.view2.divs.widgets.DivBorderDrawer;
import com.yandex.div.core.view2.divs.widgets.DivBorderSupports;
import com.yandex.div.core.view2.divs.widgets.DivHolderView;
import com.yandex.div.core.view2.divs.widgets.DivStateLayout;
import com.yandex.div.core.view2.reuse.InputFocusTracker;
import com.yandex.div.core.widget.AspectView;
import com.yandex.div.core.widget.FixedLineHeightView;
import com.yandex.div.internal.Assert;
import com.yandex.div.internal.KAssert;
import com.yandex.div.internal.Log;
import com.yandex.div.internal.core.DivCollectionExtensionsKt;
import com.yandex.div.internal.core.DivItemBuilderResult;
import com.yandex.div.internal.core.ExpressionSubscriber;
import com.yandex.div.internal.drawable.CircleDrawable;
import com.yandex.div.internal.drawable.RoundedRectDrawable;
import com.yandex.div.internal.drawable.ScalingDrawable;
import com.yandex.div.internal.widget.AspectImageView;
import com.yandex.div.internal.widget.DivLayoutParams;
import com.yandex.div.internal.widget.indicator.IndicatorParams;
import com.yandex.div.json.ParsingException;
import com.yandex.div.json.expressions.Expression;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div.json.expressions.ExpressionsKt;
import com.yandex.div2.Div;
import com.yandex.div2.DivAccessibility;
import com.yandex.div2.DivAction;
import com.yandex.div2.DivAlignmentHorizontal;
import com.yandex.div2.DivAlignmentVertical;
import com.yandex.div2.DivAnimation;
import com.yandex.div2.DivAspect;
import com.yandex.div2.DivBase;
import com.yandex.div2.DivBlendMode;
import com.yandex.div2.DivBorder;
import com.yandex.div2.DivCollectionItemBuilder;
import com.yandex.div2.DivContainer;
import com.yandex.div2.DivContentAlignmentHorizontal;
import com.yandex.div2.DivContentAlignmentVertical;
import com.yandex.div2.DivDefaultIndicatorItemPlacement;
import com.yandex.div2.DivDimension;
import com.yandex.div2.DivDrawable;
import com.yandex.div2.DivEdgeInsets;
import com.yandex.div2.DivFilter;
import com.yandex.div2.DivFixedSize;
import com.yandex.div2.DivFontWeight;
import com.yandex.div2.DivImageScale;
import com.yandex.div2.DivIndicator;
import com.yandex.div2.DivIndicatorItemPlacement;
import com.yandex.div2.DivPivot;
import com.yandex.div2.DivPivotFixed;
import com.yandex.div2.DivPivotPercentage;
import com.yandex.div2.DivRadialGradientFixedCenter;
import com.yandex.div2.DivShape;
import com.yandex.div2.DivShapeDrawable;
import com.yandex.div2.DivSightAction;
import com.yandex.div2.DivSize;
import com.yandex.div2.DivSizeUnit;
import com.yandex.div2.DivStroke;
import com.yandex.div2.DivTransform;
import com.yandex.div2.DivVisibilityAction;
import com.yandex.div2.DivWrapContentSize;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.sequences.SequencesKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000ü\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0004\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a%\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a%\u0010\b\u001a\u00020\u0005*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\b\u0010\u0007\u001a1\u0010\u000f\u001a\u00020\u000e*\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a#\u0010\u0014\u001a\u00020\u000e*\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a#\u0010\u0017\u001a\u00020\u000e*\u00020\u00162\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a#\u0010\u001a\u001a\u00020\u000e*\u00020\u00192\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a#\u0010\u001d\u001a\u00020\u001c*\u00020\u00162\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a#\u0010 \u001a\u00020\u001c*\u00020\u001f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b \u0010!\u001a'\u0010#\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b#\u0010$\u001a#\u0010&\u001a\u00020\u000e*\u00020%2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b&\u0010'\u001a#\u0010*\u001a\u00020\u0005*\u00020\u00002\u0006\u0010)\u001a\u00020(2\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b*\u0010+\u001a%\u0010-\u001a\u00020\u0005*\u00020\u00002\b\u0010,\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b-\u0010.\u001a\u001b\u0010/\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\"\u001a\u00020\u001cH\u0000¢\u0006\u0004\b/\u00100\u001a%\u00102\u001a\u00020\u0005*\u00020\u00002\b\u00101\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b2\u0010.\u001a#\u00103\u001a\u00020\u0005*\u00020\u00002\u0006\u0010)\u001a\u00020(2\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b3\u0010+\u001a%\u00105\u001a\u00020\u0005*\u00020\u00002\b\u00104\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b5\u0010.\u001a\u001b\u00106\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\"\u001a\u00020\u001cH\u0000¢\u0006\u0004\b6\u00100\u001a\u001b\u00107\u001a\u00020\u001c*\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b7\u00108\u001a%\u0010:\u001a\u00020\u0005*\u00020\u00002\b\u00109\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b:\u0010.\u001a%\u0010=\u001a\u00020\u0005*\u00020\u00002\b\u0010<\u001a\u0004\u0018\u00010;2\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b=\u0010>\u001a+\u0010B\u001a\u00020\u001c*\u00020\u00002\u0006\u0010?\u001a\u00020\u000e2\u0006\u0010A\u001a\u00020@2\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\bB\u0010C\u001a\u001b\u0010F\u001a\u00020\u0005*\u00020\u00002\u0006\u0010E\u001a\u00020DH\u0000¢\u0006\u0004\bF\u0010G\u001a\u001b\u0010J\u001a\u00020I*\u00020H2\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\bJ\u0010K\u001a\u001b\u0010L\u001a\u00020I*\u00020H2\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\bL\u0010K\u001a\u001b\u0010M\u001a\u00020I*\u00020H2\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\bM\u0010K\u001a\u001b\u0010N\u001a\u00020I*\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\bN\u0010O\u001a'\u0010T\u001a\u00020\u0005*\u00020\u00002\b\u0010Q\u001a\u0004\u0018\u00010P2\b\u0010S\u001a\u0004\u0018\u00010RH\u0000¢\u0006\u0004\bT\u0010U\u001a\u001b\u0010W\u001a\u00020\u0005*\u00020\u00002\u0006\u0010V\u001a\u00020\u000eH\u0002¢\u0006\u0004\bW\u0010X\u001a#\u0010Y\u001a\u00020\u000e2\b\u0010Q\u001a\u0004\u0018\u00010P2\b\u0010S\u001a\u0004\u0018\u00010RH\u0000¢\u0006\u0004\bY\u0010Z\u001a#\u0010]\u001a\u00020\u000e2\b\u0010Q\u001a\u0004\u0018\u00010[2\b\u0010S\u001a\u0004\u0018\u00010\\H\u0000¢\u0006\u0004\b]\u0010^\u001a\u001b\u0010`\u001a\u00020\u0005*\u00020\u00002\u0006\u0010_\u001a\u00020IH\u0002¢\u0006\u0004\b`\u0010a\u001a%\u0010d\u001a\u00020\u001c\"\b\b\u0000\u0010c*\u00020b*\u0004\u0018\u00018\u00002\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\bd\u0010e\u001a%\u0010f\u001a\u00020\u001c\"\b\b\u0000\u0010c*\u00020b*\u0004\u0018\u00018\u00002\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\bf\u0010e\u001a-\u0010g\u001a\u00020\u001c\"\b\b\u0000\u0010c*\u00020b*\u0004\u0018\u00018\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\bg\u0010h\u001a%\u0010i\u001a\u00020\u001c\"\b\b\u0000\u0010c*\u00020b*\u0004\u0018\u00018\u00002\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\bi\u0010e\u001a%\u0010j\u001a\u00020\u000e\"\b\b\u0000\u0010c*\u00020b*\u0004\u0018\u00018\u00002\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\bj\u0010k\u001a%\u0010l\u001a\u00020\u000e\"\b\b\u0000\u0010c*\u00020b*\u0004\u0018\u00018\u00002\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\bl\u0010k\u001a-\u0010m\u001a\u00020\u000e\"\b\b\u0000\u0010c*\u00020b*\u0004\u0018\u00018\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\bm\u0010n\u001a%\u0010o\u001a\u00020\u000e\"\b\b\u0000\u0010c*\u00020b*\u0004\u0018\u00018\u00002\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\bo\u0010k\u001a\u001b\u0010p\u001a\u00020\u000e*\u0004\u0018\u00010\u00112\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\bp\u0010q\u001a\u001b\u0010r\u001a\u00020\u000e*\u0004\u0018\u00010\u00112\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\br\u0010q\u001a#\u0010s\u001a\u00020\u000e*\u0004\u0018\u00010\u00112\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\bs\u0010t\u001a\u0013\u0010w\u001a\u00020v*\u00020uH\u0000¢\u0006\u0004\bw\u0010x\u001a\u0013\u0010z\u001a\u00020y*\u00020PH\u0000¢\u0006\u0004\bz\u0010{\u001a\u0013\u0010}\u001a\u00020|*\u00020RH\u0000¢\u0006\u0004\b}\u0010~\u001a\u0017\u0010\u0081\u0001\u001a\u00030\u0080\u0001*\u00020\u007fH\u0000¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001\u001a{\u0010\u008f\u0001\u001a\u00020\u0005*\u00020\u00002\b\u0010\u0084\u0001\u001a\u00030\u0083\u00012\n\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0085\u00012\u0011\u0010\u0088\u0001\u001a\f\u0012\u0005\u0012\u00030\u0085\u0001\u0018\u00010\u0087\u00012\u0011\u0010\u0089\u0001\u001a\f\u0012\u0005\u0012\u00030\u0085\u0001\u0018\u00010\u0087\u00012\u0011\u0010\u008a\u0001\u001a\f\u0012\u0005\u0012\u00030\u0085\u0001\u0018\u00010\u0087\u00012\b\u0010\u008c\u0001\u001a\u00030\u008b\u00012\n\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u008d\u0001H\u0000¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001\u001a8\u0010\u0094\u0001\u001a\u00020\u0005*\u00020\u00002\b\u0010\u0084\u0001\u001a\u00030\u0083\u00012\n\u0010\u0091\u0001\u001a\u0005\u0018\u00010\u008b\u00012\n\u0010\u0093\u0001\u001a\u0005\u0018\u00010\u0092\u0001H\u0000¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001\u001a(\u0010\u0098\u0001\u001a\u00020\u0005*\u00030\u0096\u00012\u0007\u0010\u0097\u0001\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001\u001a\u0016\u0010\u009a\u0001\u001a\u00020\u000e*\u00020\u0012H\u0000¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001\u001a9\u0010\u009e\u0001\u001a\u00020\u0005\"\u000e\b\u0000\u0010c*\u00030\u0096\u0001*\u00030\u009c\u0001*\u00028\u00002\t\u0010\u009d\u0001\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0006\b\u009e\u0001\u0010\u009f\u0001\u001a)\u0010¡\u0001\u001a\u00020\u0005*\u00030\u0096\u00012\u0007\u0010 \u0001\u001a\u00020D2\u0007\u0010\u0097\u0001\u001a\u00020\u000eH\u0000¢\u0006\u0006\b¡\u0001\u0010¢\u0001\u001a-\u0010¦\u0001\u001a\u00020\u0005*\u00020\u00002\n\u0010¤\u0001\u001a\u0005\u0018\u00010£\u00012\t\b\u0002\u0010¥\u0001\u001a\u00020\u000eH\u0000¢\u0006\u0006\b¦\u0001\u0010§\u0001\u001a%\u0010¨\u0001\u001a\u00020\u0005*\u00020\u00002\u0006\u0010)\u001a\u00020(2\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0005\b¨\u0001\u0010+\u001aJ\u0010°\u0001\u001a\u0005\u0018\u00010¯\u00012\b\u0010ª\u0001\u001a\u00030©\u00012\b\u0010«\u0001\u001a\u00030£\u00012\n\u0010¬\u0001\u001a\u0005\u0018\u00010£\u00012\u0013\b\u0002\u0010®\u0001\u001a\f\u0012\u0005\u0012\u00030\u00ad\u0001\u0018\u00010\u0087\u0001H\u0000¢\u0006\u0006\b°\u0001\u0010±\u0001\u001a'\u0010²\u0001\u001a\u0005\u0018\u00010¯\u00012\b\u0010ª\u0001\u001a\u00030©\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0006\b²\u0001\u0010³\u0001\u001aM\u0010µ\u0001\u001a\u0004\u0018\u00010\u00052\b\u0010ª\u0001\u001a\u00030©\u00012\b\u0010´\u0001\u001a\u00030£\u00012\b\u0010¬\u0001\u001a\u00030£\u00012\u0011\u0010®\u0001\u001a\f\u0012\u0005\u0012\u00030\u00ad\u0001\u0018\u00010\u0087\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0006\bµ\u0001\u0010¶\u0001\u001a \u0010¸\u0001\u001a\u00030£\u0001*\u00020(2\u0007\u0010·\u0001\u001a\u00020\u000eH\u0000¢\u0006\u0006\b¸\u0001\u0010¹\u0001\u001a=\u0010½\u0001\u001a\u00020\u0005*\u00020\u00002\t\u0010)\u001a\u0005\u0018\u00010º\u00012\b\u0010\u0084\u0001\u001a\u00030\u0083\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010¼\u0001\u001a\u00030»\u0001H\u0000¢\u0006\u0006\b½\u0001\u0010¾\u0001\u001a1\u0010Á\u0001\u001a\u00020\u00052\u0007\u0010¿\u0001\u001a\u00020\u00002\u0014\u0010\u0086\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020I0À\u0001H\u0002¢\u0006\u0006\bÁ\u0001\u0010Â\u0001\u001a\u0017\u0010Ä\u0001\u001a\u00030Ã\u0001*\u00020uH\u0000¢\u0006\u0006\bÄ\u0001\u0010Å\u0001\u001aE\u0010Ê\u0001\u001a\u00020\u0005*\u00030Æ\u00012\b\u0010ª\u0001\u001a\u00030©\u00012\u000f\u0010È\u0001\u001a\n\u0012\u0005\u0012\u00030Ç\u00010\u0087\u00012\u0011\u0010É\u0001\u001a\f\u0012\u0005\u0012\u00030Ç\u0001\u0018\u00010\u0087\u0001H\u0001¢\u0006\u0006\bÊ\u0001\u0010Ë\u0001\u001a)\u0010Ï\u0001\u001a\u00020\u000e2\n\u0010Í\u0001\u001a\u0005\u0018\u00010Ì\u00012\t\u0010Î\u0001\u001a\u0004\u0018\u00010\u0011H\u0000¢\u0006\u0006\bÏ\u0001\u0010Ð\u0001\u001a&\u0010Ô\u0001\u001a\u00030Ó\u00012\u0007\u0010Í\u0001\u001a\u00020\u000e2\b\u0010Ò\u0001\u001a\u00030Ñ\u0001H\u0000¢\u0006\u0006\bÔ\u0001\u0010Õ\u0001\u001a%\u0010Ö\u0001\u001a\u00020\u001c*\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0005\bÖ\u0001\u0010$\u001a!\u0010Ù\u0001\u001a\u00020\u0005*\u00030Æ\u00012\b\u0010Ø\u0001\u001a\u00030×\u0001H\u0000¢\u0006\u0006\bÙ\u0001\u0010Ú\u0001\u001a \u0010Û\u0001\u001a\u0004\u0018\u00010\\*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0006\bÛ\u0001\u0010Ü\u0001\u001a \u0010Ý\u0001\u001a\u0004\u0018\u00010[*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0006\bÝ\u0001\u0010Þ\u0001\u001a\u0019\u0010à\u0001\u001a\u00020I*\u0005\u0018\u00010ß\u0001H\u0000¢\u0006\u0006\bà\u0001\u0010á\u0001\u001a*\u0010ä\u0001\u001a\u0005\u0018\u00010ã\u0001*\u00030â\u00012\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0006\bä\u0001\u0010å\u0001\u001a*\u0010ç\u0001\u001a\u0005\u0018\u00010ã\u0001*\u00030æ\u00012\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0006\bç\u0001\u0010è\u0001\u001a'\u0010ê\u0001\u001a\u00020\u001c*\u00030é\u00012\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0006\bê\u0001\u0010ë\u0001\u001a\\\u0010ô\u0001\u001a\u00030ó\u00012\u0007\u0010ì\u0001\u001a\u00020\u000e2\u0007\u0010í\u0001\u001a\u00020\u001c2\u0007\u0010î\u0001\u001a\u00020\u001c2\u0007\u0010ï\u0001\u001a\u00020\u001c2\t\b\u0002\u0010ð\u0001\u001a\u00020\u001c2\u000b\b\u0002\u0010ñ\u0001\u001a\u0004\u0018\u00010\u001c2\u000b\b\u0002\u0010ò\u0001\u001a\u0004\u0018\u00010\u000eH\u0000¢\u0006\u0006\bô\u0001\u0010õ\u0001\u001a0\u0010÷\u0001\u001a\u00030ó\u00012\u0007\u0010ì\u0001\u001a\u00020\u000e2\u0007\u0010ö\u0001\u001a\u00020\u001c2\t\b\u0002\u0010ð\u0001\u001a\u00020\u001cH\u0000¢\u0006\u0006\b÷\u0001\u0010ø\u0001\u001a6\u0010ü\u0001\u001a\u00020\u0005*\u00020\u00002\n\u0010ú\u0001\u001a\u0005\u0018\u00010ù\u00012\n\u0010û\u0001\u001a\u0005\u0018\u00010ù\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0006\bü\u0001\u0010ý\u0001\u001aT\u0010\u0083\u0002\u001a\u00020\u0005*\u00020\u00002\b\u0010\u0084\u0001\u001a\u00030\u0083\u00012\b\u0010ÿ\u0001\u001a\u00030þ\u00012\u0011\u0010\u0081\u0002\u001a\f\u0012\u0005\u0012\u00030\u0080\u0002\u0018\u00010\u0087\u00012\u0015\u0010\u0082\u0002\u001a\u0010\u0012\u0005\u0012\u00030þ\u0001\u0012\u0004\u0012\u00020\u00050À\u0001H\u0000¢\u0006\u0006\b\u0083\u0002\u0010\u0084\u0002\u001a\"\u0010\u0087\u0002\u001a\u00020\u0005*\u00030\u0085\u00022\t\u0010\u0086\u0002\u001a\u0004\u0018\u00010DH\u0002¢\u0006\u0006\b\u0087\u0002\u0010\u0088\u0002\u001a\u0016\u0010\u0089\u0002\u001a\u00020P*\u00020[H\u0000¢\u0006\u0006\b\u0089\u0002\u0010\u008a\u0002\u001a\u0016\u0010\u008b\u0002\u001a\u00020R*\u00020\\H\u0000¢\u0006\u0006\b\u008b\u0002\u0010\u008c\u0002\u001a \u0010\u008f\u0002\u001a\u00020\u0005*\u00020\u00002\b\u0010\u008e\u0002\u001a\u00030\u008d\u0002H\u0000¢\u0006\u0006\b\u008f\u0002\u0010\u0090\u0002\u001a;\u0010\u0095\u0002\u001a\u00020\u00052\b\u0010\u0092\u0002\u001a\u00030\u0091\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0015\u0010\u0094\u0002\u001a\u0010\u0012\u0005\u0012\u00030\u0093\u0002\u0012\u0004\u0012\u00020\u00050À\u0001H\u0000¢\u0006\u0006\b\u0095\u0002\u0010\u0096\u0002\"\u001b\u0010\u0099\u0002\u001a\u00020I*\u00020(8@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0097\u0002\u0010\u0098\u0002\"\"\u0010\u009c\u0002\u001a\n\u0012\u0005\u0012\u00030\u009a\u00020\u0087\u0001*\u00020(8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\bc\u0010\u009b\u0002\"#\u0010\u009f\u0002\u001a\n\u0012\u0005\u0012\u00030\u009d\u00020\u0087\u0001*\u00020(8@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u009e\u0002\u0010\u009b\u0002\"#\u0010¢\u0002\u001a\n\u0012\u0005\u0012\u00030 \u00020\u0087\u0001*\u00020(8@X\u0080\u0004¢\u0006\b\u001a\u0006\b¡\u0002\u0010\u009b\u0002\"\u001d\u0010§\u0002\u001a\u00030¤\u0002*\u00030£\u00028@X\u0080\u0004¢\u0006\b\u001a\u0006\b¥\u0002\u0010¦\u0002\"\u001e\u0010ª\u0002\u001a\u0005\u0018\u00010\u0083\u0001*\u00020\u00008@X\u0080\u0004¢\u0006\b\u001a\u0006\b¨\u0002\u0010©\u0002¨\u0006«\u0002"}, m150671d2 = {"Landroid/view/View;", "Lcom/yandex/div2/DivEdgeInsets;", "insets", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", "", "v", "(Landroid/view/View;Lcom/yandex/div2/DivEdgeInsets;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", CampaignEx.JSON_KEY_AD_Q, "Lcom/yandex/div2/DivSize;", "Landroid/util/DisplayMetrics;", "metrics", "Landroid/view/ViewGroup$LayoutParams;", "lp", "", "z0", "(Lcom/yandex/div2/DivSize;Landroid/util/DisplayMetrics;Lcom/yandex/div/json/expressions/ExpressionResolver;Landroid/view/ViewGroup$LayoutParams;)I", "", "Lcom/yandex/div2/DivSizeUnit;", "unit", "C0", "(JLcom/yandex/div2/DivSizeUnit;Landroid/util/DisplayMetrics;)I", "Lcom/yandex/div2/DivFixedSize;", "E0", "(Lcom/yandex/div2/DivFixedSize;Landroid/util/DisplayMetrics;Lcom/yandex/div/json/expressions/ExpressionResolver;)I", "Lcom/yandex/div2/DivWrapContentSize$ConstraintSize;", "F0", "(Lcom/yandex/div2/DivWrapContentSize$ConstraintSize;Landroid/util/DisplayMetrics;Lcom/yandex/div/json/expressions/ExpressionResolver;)I", "", "G0", "(Lcom/yandex/div2/DivFixedSize;Landroid/util/DisplayMetrics;Lcom/yandex/div/json/expressions/ExpressionResolver;)F", "Lcom/yandex/div2/DivRadialGradientFixedCenter;", "H0", "(Lcom/yandex/div2/DivRadialGradientFixedCenter;Landroid/util/DisplayMetrics;Lcom/yandex/div/json/expressions/ExpressionResolver;)F", "value", "N", "(JLcom/yandex/div2/DivSizeUnit;Landroid/util/DisplayMetrics;)F", "Lcom/yandex/div2/DivDimension;", "D0", "(Lcom/yandex/div2/DivDimension;Landroid/util/DisplayMetrics;Lcom/yandex/div/json/expressions/ExpressionResolver;)I", "Lcom/yandex/div2/DivBase;", TtmlNode.TAG_DIV, "l", "(Landroid/view/View;Lcom/yandex/div2/DivBase;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", "minHeight", "t", "(Landroid/view/View;Lcom/yandex/div2/DivWrapContentSize$ConstraintSize;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", "x", "(Landroid/view/View;F)V", "maxHeight", "r", "y", "minWidth", "u", "m", "e0", "(Lcom/yandex/div2/DivSize;Lcom/yandex/div/json/expressions/ExpressionResolver;)F", "maxWidth", "s", "Lcom/yandex/div2/DivTransform;", "transform", "w", "(Landroid/view/View;Lcom/yandex/div2/DivTransform;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", "len", "Lcom/yandex/div2/DivPivot;", "divPivot", "a0", "(Landroid/view/View;ILcom/yandex/div2/DivPivot;Lcom/yandex/div/json/expressions/ExpressionResolver;)F", "", "alpha", "e", "(Landroid/view/View;D)V", "Lcom/yandex/div2/DivContainer;", "", "h0", "(Lcom/yandex/div2/DivContainer;Lcom/yandex/div/json/expressions/ExpressionResolver;)Z", "i0", "j0", "D", "(Lcom/yandex/div2/DivSize;Lcom/yandex/div/json/expressions/ExpressionResolver;)Z", "Lcom/yandex/div2/DivAlignmentHorizontal;", "horizontal", "Lcom/yandex/div2/DivAlignmentVertical;", "vertical", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/view/View;Lcom/yandex/div2/DivAlignmentHorizontal;Lcom/yandex/div2/DivAlignmentVertical;)V", "newGravity", CampaignEx.JSON_KEY_AD_K, "(Landroid/view/View;I)V", "L", "(Lcom/yandex/div2/DivAlignmentHorizontal;Lcom/yandex/div2/DivAlignmentVertical;)I", "Lcom/yandex/div2/DivContentAlignmentHorizontal;", "Lcom/yandex/div2/DivContentAlignmentVertical;", "M", "(Lcom/yandex/div2/DivContentAlignmentHorizontal;Lcom/yandex/div2/DivContentAlignmentVertical;)I", "baselineAligned", "g", "(Landroid/view/View;Z)V", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "J", "(Ljava/lang/Number;Landroid/util/DisplayMetrics;)F", "r0", "O0", "(Ljava/lang/Number;Landroid/util/DisplayMetrics;Lcom/yandex/div2/DivSizeUnit;)F", "l0", "I", "(Ljava/lang/Number;Landroid/util/DisplayMetrics;)I", "q0", "N0", "(Ljava/lang/Number;Landroid/util/DisplayMetrics;Lcom/yandex/div2/DivSizeUnit;)I", "k0", "H", "(Ljava/lang/Long;Landroid/util/DisplayMetrics;)I", "p0", "M0", "(Ljava/lang/Long;Landroid/util/DisplayMetrics;Lcom/yandex/div2/DivSizeUnit;)I", "Lcom/yandex/div2/DivImageScale;", "Lcom/yandex/div/internal/drawable/ScalingDrawable$ScaleType;", "I0", "(Lcom/yandex/div2/DivImageScale;)Lcom/yandex/div/internal/drawable/ScalingDrawable$ScaleType;", "Lcom/yandex/div/internal/drawable/ScalingDrawable$AlignmentHorizontal;", "x0", "(Lcom/yandex/div2/DivAlignmentHorizontal;)Lcom/yandex/div/internal/drawable/ScalingDrawable$AlignmentHorizontal;", "Lcom/yandex/div/internal/drawable/ScalingDrawable$AlignmentVertical;", "J0", "(Lcom/yandex/div2/DivAlignmentVertical;)Lcom/yandex/div/internal/drawable/ScalingDrawable$AlignmentVertical;", "Lcom/yandex/div2/DivBlendMode;", "Landroid/graphics/PorterDuff$Mode;", "B0", "(Lcom/yandex/div2/DivBlendMode;)Landroid/graphics/PorterDuff$Mode;", "Lcom/yandex/div/core/view2/BindingContext;", "context", "Lcom/yandex/div2/DivAction;", "action", "", "actions", "longTapActions", "doubleTapActions", "Lcom/yandex/div2/DivAnimation;", "actionAnimation", "Lcom/yandex/div2/DivAccessibility;", "accessibility", "i", "(Landroid/view/View;Lcom/yandex/div/core/view2/BindingContext;Lcom/yandex/div2/DivAction;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/yandex/div2/DivAnimation;Lcom/yandex/div2/DivAccessibility;)V", "divAnimation", "Lcom/yandex/div/core/view2/DivGestureListener;", "divGestureListener", "m0", "(Landroid/view/View;Lcom/yandex/div/core/view2/BindingContext;Lcom/yandex/div2/DivAnimation;Lcom/yandex/div/core/view2/DivGestureListener;)V", "Landroid/widget/TextView;", TtmlNode.ATTR_TTS_FONT_SIZE, "j", "(Landroid/widget/TextView;ILcom/yandex/div2/DivSizeUnit;)V", "u0", "(Lcom/yandex/div2/DivSizeUnit;)I", "Lcom/yandex/div/core/widget/FixedLineHeightView;", "lineHeight", TtmlNode.TAG_P, "(Landroid/widget/TextView;Ljava/lang/Long;Lcom/yandex/div2/DivSizeUnit;)V", "letterSpacing", "o", "(Landroid/widget/TextView;DI)V", "", "divId", "viewId", C13832nb.f102296q, "(Landroid/view/View;Ljava/lang/String;I)V", "B", "Lcom/yandex/div/core/view2/Div2View;", "divView", "path", "parentPath", "Lcom/yandex/div2/DivVariable;", "variables", "Lcom/yandex/div/core/expression/ExpressionsRuntime;", "Y", "(Lcom/yandex/div/core/view2/Div2View;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lcom/yandex/div/core/expression/ExpressionsRuntime;", "b0", "(Lcom/yandex/div/core/view2/Div2View;Lcom/yandex/div/json/expressions/ExpressionResolver;)Lcom/yandex/div/core/expression/ExpressionsRuntime;", "pathUnit", "o0", "(Lcom/yandex/div/core/view2/Div2View;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/yandex/div/json/expressions/ExpressionResolver;)Lkotlin/Unit;", "index", "V", "(Lcom/yandex/div2/DivBase;I)Ljava/lang/String;", "Lcom/yandex/div2/Div;", "Lcom/yandex/div/core/view2/DivBinder;", "binder", "C", "(Landroid/view/View;Lcom/yandex/div2/Div;Lcom/yandex/div/core/view2/BindingContext;Lcom/yandex/div/json/expressions/ExpressionResolver;Lcom/yandex/div/core/view2/DivBinder;)V", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Lkotlin/Function1;", "L0", "(Landroid/view/View;Lkotlin/jvm/functions/Function1;)V", "Lcom/yandex/div/internal/widget/AspectImageView$Scale;", "y0", "(Lcom/yandex/div2/DivImageScale;)Lcom/yandex/div/internal/widget/AspectImageView$Scale;", "Landroid/view/ViewGroup;", "Lcom/yandex/div/internal/core/DivItemBuilderResult;", "newItems", "oldItems", "K0", "(Landroid/view/ViewGroup;Lcom/yandex/div/core/view2/Div2View;Ljava/util/List;Ljava/util/List;)V", "Lcom/yandex/div2/DivFontWeight;", TtmlNode.ATTR_TTS_FONT_WEIGHT, "fontWeightValue", "d0", "(Lcom/yandex/div2/DivFontWeight;Ljava/lang/Long;)I", "Lcom/yandex/div/core/font/DivTypefaceProvider;", "typefaceProvider", "Landroid/graphics/Typeface;", "c0", "(ILcom/yandex/div/core/font/DivTypefaceProvider;)Landroid/graphics/Typeface;", "Q", "Landroid/graphics/Canvas;", "canvas", "K", "(Landroid/view/ViewGroup;Landroid/graphics/Canvas;)V", "P", "(Landroid/view/View;Lcom/yandex/div/json/expressions/ExpressionResolver;)Lcom/yandex/div2/DivContentAlignmentVertical;", "O", "(Landroid/view/View;Lcom/yandex/div/json/expressions/ExpressionResolver;)Lcom/yandex/div2/DivContentAlignmentHorizontal;", "Lcom/yandex/div2/DivBorder;", "g0", "(Lcom/yandex/div2/DivBorder;)Z", "Lcom/yandex/div2/DivDrawable;", "Landroid/graphics/drawable/Drawable;", "v0", "(Lcom/yandex/div2/DivDrawable;Landroid/util/DisplayMetrics;Lcom/yandex/div/json/expressions/ExpressionResolver;)Landroid/graphics/drawable/Drawable;", "Lcom/yandex/div2/DivShapeDrawable;", "w0", "(Lcom/yandex/div2/DivShapeDrawable;Landroid/util/DisplayMetrics;Lcom/yandex/div/json/expressions/ExpressionResolver;)Landroid/graphics/drawable/Drawable;", "Lcom/yandex/div2/DivStroke;", "f0", "(Lcom/yandex/div2/DivStroke;Landroid/util/DisplayMetrics;Lcom/yandex/div/json/expressions/ExpressionResolver;)F", "color", "width", "height", "cornerRadius", "multiplier", "strokeWidth", "strokeColor", "Lcom/yandex/div/internal/widget/indicator/IndicatorParams$Shape;", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "(IFFFFLjava/lang/Float;Ljava/lang/Integer;)Lcom/yandex/div/internal/widget/indicator/IndicatorParams$Shape;", "radius", "F", "(IFF)Lcom/yandex/div/internal/widget/indicator/IndicatorParams$Shape;", "Lcom/yandex/div2/DivAspect;", "newAspect", "oldAspect", "z", "(Landroid/view/View;Lcom/yandex/div2/DivAspect;Lcom/yandex/div2/DivAspect;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", "Landroid/graphics/Bitmap;", "bitmap", "Lcom/yandex/div2/DivFilter;", "filters", "actionAfterFilters", "h", "(Landroid/view/View;Lcom/yandex/div/core/view2/BindingContext;Landroid/graphics/Bitmap;Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "Lcom/yandex/div/core/widget/AspectView;", "ratio", "f", "(Lcom/yandex/div/core/widget/AspectView;Ljava/lang/Double;)V", "s0", "(Lcom/yandex/div2/DivContentAlignmentHorizontal;)Lcom/yandex/div2/DivAlignmentHorizontal;", "t0", "(Lcom/yandex/div2/DivContentAlignmentVertical;)Lcom/yandex/div2/DivAlignmentVertical;", "Lcom/yandex/div/core/view2/reuse/InputFocusTracker;", "focusTracker", "E", "(Landroid/view/View;Lcom/yandex/div/core/view2/reuse/InputFocusTracker;)V", "Lcom/yandex/div2/DivCollectionItemBuilder;", "builder", "", "callback", "A", "(Lcom/yandex/div2/DivCollectionItemBuilder;Lcom/yandex/div/json/expressions/ExpressionResolver;Lkotlin/jvm/functions/Function1;)V", "W", "(Lcom/yandex/div2/DivBase;)Z", "hasSightActions", "Lcom/yandex/div2/DivVisibilityAction;", "(Lcom/yandex/div2/DivBase;)Ljava/util/List;", "allVisibilityActions", "Lcom/yandex/div2/DivDisappearAction;", "R", "allDisappearActions", "Lcom/yandex/div2/DivSightAction;", "S", "allSightActions", "Lcom/yandex/div2/DivIndicator;", "Lcom/yandex/div2/DivIndicatorItemPlacement;", "X", "(Lcom/yandex/div2/DivIndicator;)Lcom/yandex/div2/DivIndicatorItemPlacement;", "itemsPlacementCompat", "U", "(Landroid/view/View;)Lcom/yandex/div/core/view2/BindingContext;", "bindingContext", "div_release"}, m150672k = 2, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class BaseDivViewExtensionsKt {

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f132810a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f132811b;

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ int[] f132812c;

        /* JADX INFO: renamed from: d */
        public static final /* synthetic */ int[] f132813d;

        /* JADX INFO: renamed from: e */
        public static final /* synthetic */ int[] f132814e;

        /* JADX INFO: renamed from: f */
        public static final /* synthetic */ int[] f132815f;

        /* JADX INFO: renamed from: g */
        public static final /* synthetic */ int[] f132816g;

        /* JADX INFO: renamed from: h */
        public static final /* synthetic */ int[] f132817h;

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
            f132810a = iArr;
            int[] iArr2 = new int[DivAlignmentHorizontal.values().length];
            try {
                iArr2[DivAlignmentHorizontal.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[DivAlignmentHorizontal.CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[DivAlignmentHorizontal.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[DivAlignmentHorizontal.START.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[DivAlignmentHorizontal.END.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            f132811b = iArr2;
            int[] iArr3 = new int[DivAlignmentVertical.values().length];
            try {
                iArr3[DivAlignmentVertical.TOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[DivAlignmentVertical.CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[DivAlignmentVertical.BOTTOM.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            f132812c = iArr3;
            int[] iArr4 = new int[DivContentAlignmentHorizontal.values().length];
            try {
                iArr4[DivContentAlignmentHorizontal.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr4[DivContentAlignmentHorizontal.CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr4[DivContentAlignmentHorizontal.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr4[DivContentAlignmentHorizontal.START.ordinal()] = 4;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr4[DivContentAlignmentHorizontal.END.ordinal()] = 5;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr4[DivContentAlignmentHorizontal.SPACE_AROUND.ordinal()] = 6;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr4[DivContentAlignmentHorizontal.SPACE_BETWEEN.ordinal()] = 7;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr4[DivContentAlignmentHorizontal.SPACE_EVENLY.ordinal()] = 8;
            } catch (NoSuchFieldError unused19) {
            }
            f132813d = iArr4;
            int[] iArr5 = new int[DivContentAlignmentVertical.values().length];
            try {
                iArr5[DivContentAlignmentVertical.TOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr5[DivContentAlignmentVertical.CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr5[DivContentAlignmentVertical.BOTTOM.ordinal()] = 3;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr5[DivContentAlignmentVertical.SPACE_AROUND.ordinal()] = 4;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr5[DivContentAlignmentVertical.SPACE_BETWEEN.ordinal()] = 5;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr5[DivContentAlignmentVertical.SPACE_EVENLY.ordinal()] = 6;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr5[DivContentAlignmentVertical.BASELINE.ordinal()] = 7;
            } catch (NoSuchFieldError unused26) {
            }
            f132814e = iArr5;
            int[] iArr6 = new int[DivImageScale.values().length];
            try {
                iArr6[DivImageScale.FILL.ordinal()] = 1;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr6[DivImageScale.FIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr6[DivImageScale.STRETCH.ordinal()] = 3;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr6[DivImageScale.NO_SCALE.ordinal()] = 4;
            } catch (NoSuchFieldError unused30) {
            }
            f132815f = iArr6;
            int[] iArr7 = new int[DivBlendMode.values().length];
            try {
                iArr7[DivBlendMode.SOURCE_IN.ordinal()] = 1;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr7[DivBlendMode.SOURCE_ATOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr7[DivBlendMode.DARKEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr7[DivBlendMode.LIGHTEN.ordinal()] = 4;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr7[DivBlendMode.MULTIPLY.ordinal()] = 5;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr7[DivBlendMode.SCREEN.ordinal()] = 6;
            } catch (NoSuchFieldError unused36) {
            }
            f132816g = iArr7;
            int[] iArr8 = new int[DivFontWeight.values().length];
            try {
                iArr8[DivFontWeight.LIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                iArr8[DivFontWeight.REGULAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                iArr8[DivFontWeight.MEDIUM.ordinal()] = 3;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                iArr8[DivFontWeight.BOLD.ordinal()] = 4;
            } catch (NoSuchFieldError unused40) {
            }
            f132817h = iArr8;
        }
    }

    /* JADX INFO: renamed from: A */
    public static final void m121311A(DivCollectionItemBuilder builder, ExpressionResolver resolver, Function1 callback) {
        Intrinsics.m151744j(builder, "builder");
        Intrinsics.m151744j(resolver, "resolver");
        Intrinsics.m151744j(callback, "callback");
        builder.data.mo124186f(resolver, callback);
        ExpressionResolver expressionResolverM123267i = DivCollectionExtensionsKt.m123267i(builder, resolver);
        Iterator it = builder.prototypes.iterator();
        while (it.hasNext()) {
            ((DivCollectionItemBuilder.Prototype) it.next()).selector.mo124186f(expressionResolverM123267i, callback);
        }
    }

    /* JADX INFO: renamed from: A0 */
    public static /* synthetic */ int m121312A0(DivSize divSize, DisplayMetrics displayMetrics, ExpressionResolver expressionResolver, ViewGroup.LayoutParams layoutParams, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            layoutParams = null;
        }
        return m121403z0(divSize, displayMetrics, expressionResolver, layoutParams);
    }

    /* JADX INFO: renamed from: B */
    public static final void m121313B(View view, DivBase div, ExpressionResolver resolver) {
        Intrinsics.m151744j(view, "<this>");
        Intrinsics.m151744j(div, "div");
        Intrinsics.m151744j(resolver, "resolver");
        try {
            m121400y(view, div, resolver);
            m121374l(view, div, resolver);
            Expression expressionMo124946k = div.getAlignmentHorizontal();
            DivAlignmentHorizontal divAlignmentHorizontal = expressionMo124946k != null ? (DivAlignmentHorizontal) expressionMo124946k.mo124184c(resolver) : null;
            Expression expressionMo124953r = div.getAlignmentVertical();
            m121358d(view, divAlignmentHorizontal, expressionMo124953r != null ? (DivAlignmentVertical) expressionMo124953r.mo124184c(resolver) : null);
        } catch (ParsingException e3) {
            if (!ExpressionFallbacksHelperKt.m120355b(e3)) {
                throw e3;
            }
        }
    }

    /* JADX INFO: renamed from: B0 */
    public static final PorterDuff.Mode m121314B0(DivBlendMode divBlendMode) {
        Intrinsics.m151744j(divBlendMode, "<this>");
        switch (WhenMappings.f132816g[divBlendMode.ordinal()]) {
            case 1:
                return PorterDuff.Mode.SRC_IN;
            case 2:
                return PorterDuff.Mode.SRC_ATOP;
            case 3:
                return PorterDuff.Mode.DARKEN;
            case 4:
                return PorterDuff.Mode.LIGHTEN;
            case 5:
                return PorterDuff.Mode.MULTIPLY;
            case 6:
                return PorterDuff.Mode.SCREEN;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: renamed from: C */
    public static final void m121315C(View view, Div div, BindingContext context, ExpressionResolver resolver, DivBinder binder) {
        Intrinsics.m151744j(view, "<this>");
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(resolver, "resolver");
        Intrinsics.m151744j(binder, "binder");
        if (div == null) {
            return;
        }
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        m121334L0(view, new Function1<View, Boolean>() { // from class: com.yandex.div.core.view2.divs.BaseDivViewExtensionsKt$bindStates$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(View currentView) {
                Intrinsics.m151744j(currentView, "currentView");
                if (!(currentView instanceof DivStateLayout)) {
                    return Boolean.TRUE;
                }
                DivStatePath path = ((DivStateLayout) currentView).getPath();
                if (path != null) {
                    linkedHashMap.put(path, currentView);
                }
                return Boolean.FALSE;
            }
        });
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            DivStatePath divStatePath = (DivStatePath) entry.getKey();
            DivStateLayout divStateLayout = (DivStateLayout) entry.getValue();
            Div divM120557c = DivPathUtils.f132232a.m120557c(div, divStatePath, resolver);
            if (divM120557c != null) {
                binder.m121056b(context, divStateLayout, divM120557c, divStatePath.m120580l());
            }
        }
    }

    /* JADX INFO: renamed from: C0 */
    public static final int m121316C0(long j3, DivSizeUnit unit, DisplayMetrics metrics) {
        Intrinsics.m151744j(unit, "unit");
        Intrinsics.m151744j(metrics, "metrics");
        int i3 = WhenMappings.f132810a[unit.ordinal()];
        if (i3 == 1) {
            return m121325H(Long.valueOf(j3), metrics);
        }
        if (i3 == 2) {
            return m121383p0(Long.valueOf(j3), metrics);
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

    /* JADX INFO: renamed from: D */
    public static final boolean m121317D(DivSize divSize, ExpressionResolver resolver) {
        Intrinsics.m151744j(divSize, "<this>");
        Intrinsics.m151744j(resolver, "resolver");
        if (!(divSize instanceof DivSize.WrapContent)) {
            return true;
        }
        Expression expression = ((DivSize.WrapContent) divSize).getValue().constrained;
        return expression != null && ((Boolean) expression.mo124184c(resolver)).booleanValue();
    }

    /* JADX INFO: renamed from: D0 */
    public static final int m121318D0(DivDimension divDimension, DisplayMetrics metrics, ExpressionResolver resolver) {
        Intrinsics.m151744j(divDimension, "<this>");
        Intrinsics.m151744j(metrics, "metrics");
        Intrinsics.m151744j(resolver, "resolver");
        int i3 = WhenMappings.f132810a[((DivSizeUnit) divDimension.unit.mo124184c(resolver)).ordinal()];
        if (i3 == 1) {
            return m121327I((Number) divDimension.value.mo124184c(resolver), metrics);
        }
        if (i3 == 2) {
            return m121385q0((Number) divDimension.value.mo124184c(resolver), metrics);
        }
        if (i3 == 3) {
            return (int) ((Number) divDimension.value.mo124184c(resolver)).doubleValue();
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: E */
    public static final void m121319E(View view, InputFocusTracker focusTracker) {
        Intrinsics.m151744j(view, "<this>");
        Intrinsics.m151744j(focusTracker, "focusTracker");
        if (view.isFocused() || !view.isInTouchMode()) {
            return;
        }
        focusTracker.m122516d();
    }

    /* JADX INFO: renamed from: E0 */
    public static final int m121320E0(DivFixedSize divFixedSize, DisplayMetrics metrics, ExpressionResolver resolver) {
        Intrinsics.m151744j(divFixedSize, "<this>");
        Intrinsics.m151744j(metrics, "metrics");
        Intrinsics.m151744j(resolver, "resolver");
        int i3 = WhenMappings.f132810a[((DivSizeUnit) divFixedSize.unit.mo124184c(resolver)).ordinal()];
        if (i3 == 1) {
            return m121325H((Long) divFixedSize.value.mo124184c(resolver), metrics);
        }
        if (i3 == 2) {
            return m121383p0((Long) divFixedSize.value.mo124184c(resolver), metrics);
        }
        if (i3 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        long jLongValue = ((Number) divFixedSize.value.mo124184c(resolver)).longValue();
        long j3 = jLongValue >> 31;
        if (j3 == 0 || j3 == -1) {
            return (int) jLongValue;
        }
        KAssert kAssert = KAssert.f135472a;
        if (Assert.m123228q()) {
            Assert.m123222k("Unable convert '" + jLongValue + "' to Int");
        }
        return jLongValue > 0 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
    }

    /* JADX INFO: renamed from: F */
    public static final IndicatorParams.Shape m121321F(int i3, float f3, float f4) {
        return new IndicatorParams.Shape.Circle(i3, new IndicatorParams.ItemSize.Circle(f3 * f4));
    }

    /* JADX INFO: renamed from: F0 */
    public static final int m121322F0(DivWrapContentSize.ConstraintSize constraintSize, DisplayMetrics metrics, ExpressionResolver resolver) {
        Intrinsics.m151744j(constraintSize, "<this>");
        Intrinsics.m151744j(metrics, "metrics");
        Intrinsics.m151744j(resolver, "resolver");
        int i3 = WhenMappings.f132810a[((DivSizeUnit) constraintSize.unit.mo124184c(resolver)).ordinal()];
        if (i3 == 1) {
            return m121325H((Long) constraintSize.value.mo124184c(resolver), metrics);
        }
        if (i3 == 2) {
            return m121383p0((Long) constraintSize.value.mo124184c(resolver), metrics);
        }
        if (i3 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        long jLongValue = ((Number) constraintSize.value.mo124184c(resolver)).longValue();
        long j3 = jLongValue >> 31;
        if (j3 == 0 || j3 == -1) {
            return (int) jLongValue;
        }
        KAssert kAssert = KAssert.f135472a;
        if (Assert.m123228q()) {
            Assert.m123222k("Unable convert '" + jLongValue + "' to Int");
        }
        return jLongValue > 0 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
    }

    /* JADX INFO: renamed from: G */
    public static final IndicatorParams.Shape m121323G(int i3, float f3, float f4, float f5, float f6, Float f7, Integer num) {
        return new IndicatorParams.Shape.RoundedRect(i3, new IndicatorParams.ItemSize.RoundedRect(f3 * f6, f4 * f6, f5 * f6), f7 != null ? f7.floatValue() : 0.0f, num != null ? num.intValue() : 0);
    }

    /* JADX INFO: renamed from: G0 */
    public static final float m121324G0(DivFixedSize divFixedSize, DisplayMetrics metrics, ExpressionResolver resolver) {
        Intrinsics.m151744j(divFixedSize, "<this>");
        Intrinsics.m151744j(metrics, "metrics");
        Intrinsics.m151744j(resolver, "resolver");
        return m121337N(((Number) divFixedSize.value.mo124184c(resolver)).longValue(), (DivSizeUnit) divFixedSize.unit.mo124184c(resolver), metrics);
    }

    /* JADX INFO: renamed from: H */
    public static final int m121325H(Long l2, DisplayMetrics metrics) {
        Integer numValueOf;
        int i3;
        Intrinsics.m151744j(metrics, "metrics");
        if (l2 != null) {
            long jLongValue = l2.longValue();
            long j3 = jLongValue >> 31;
            if (j3 == 0 || j3 == -1) {
                i3 = (int) jLongValue;
            } else {
                KAssert kAssert = KAssert.f135472a;
                if (Assert.m123228q()) {
                    Assert.m123222k("Unable convert '" + jLongValue + "' to Int");
                }
                i3 = jLongValue > 0 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
            }
            numValueOf = Integer.valueOf(i3);
        } else {
            numValueOf = null;
        }
        return m121327I(numValueOf, metrics);
    }

    /* JADX INFO: renamed from: H0 */
    public static final float m121326H0(DivRadialGradientFixedCenter divRadialGradientFixedCenter, DisplayMetrics metrics, ExpressionResolver resolver) {
        Intrinsics.m151744j(divRadialGradientFixedCenter, "<this>");
        Intrinsics.m151744j(metrics, "metrics");
        Intrinsics.m151744j(resolver, "resolver");
        return m121337N(((Number) divRadialGradientFixedCenter.value.mo124184c(resolver)).longValue(), (DivSizeUnit) divRadialGradientFixedCenter.unit.mo124184c(resolver), metrics);
    }

    /* JADX INFO: renamed from: I */
    public static final int m121327I(Number number, DisplayMetrics metrics) {
        Intrinsics.m151744j(metrics, "metrics");
        return MathKt.m151831d(m121329J(number, metrics));
    }

    /* JADX INFO: renamed from: I0 */
    public static final ScalingDrawable.ScaleType m121328I0(DivImageScale divImageScale) {
        Intrinsics.m151744j(divImageScale, "<this>");
        int i3 = WhenMappings.f132815f[divImageScale.ordinal()];
        if (i3 == 1) {
            return ScalingDrawable.ScaleType.FILL;
        }
        if (i3 != 2) {
            return i3 != 3 ? ScalingDrawable.ScaleType.NO_SCALE : ScalingDrawable.ScaleType.STRETCH;
        }
        return ScalingDrawable.ScaleType.FIT;
    }

    /* JADX INFO: renamed from: J */
    public static final float m121329J(Number number, DisplayMetrics metrics) {
        Intrinsics.m151744j(metrics, "metrics");
        return TypedValue.applyDimension(1, number != null ? number.floatValue() : 0.0f, metrics);
    }

    /* JADX INFO: renamed from: J0 */
    public static final ScalingDrawable.AlignmentVertical m121330J0(DivAlignmentVertical divAlignmentVertical) {
        Intrinsics.m151744j(divAlignmentVertical, "<this>");
        int i3 = WhenMappings.f132812c[divAlignmentVertical.ordinal()];
        if (i3 != 2) {
            return i3 != 3 ? ScalingDrawable.AlignmentVertical.TOP : ScalingDrawable.AlignmentVertical.BOTTOM;
        }
        return ScalingDrawable.AlignmentVertical.CENTER;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: K */
    public static final void m121331K(ViewGroup viewGroup, Canvas canvas) {
        DivBorderDrawer divBorderDrawer;
        Intrinsics.m151744j(viewGroup, "<this>");
        Intrinsics.m151744j(canvas, "canvas");
        for (View view : SequencesKt.m157815r(ViewGroupKt.m28099b(viewGroup), new Function1<View, Boolean>() { // from class: com.yandex.div.core.view2.divs.BaseDivViewExtensionsKt$drawChildrenShadows$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(View it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it.getVisibility() == 0);
            }
        })) {
            int iSave = canvas.save();
            try {
                canvas.translate(view.getX(), view.getY());
                canvas.rotate(view.getRotation(), view.getPivotX(), view.getPivotY());
                DivBorderSupports divBorderSupports = view instanceof DivBorderSupports ? (DivBorderSupports) view : null;
                if (divBorderSupports != null && (divBorderDrawer = divBorderSupports.getBorderDrawer()) != null) {
                    divBorderDrawer.m122269m(canvas);
                }
                canvas.restoreToCount(iSave);
            } catch (Throwable th) {
                canvas.restoreToCount(iSave);
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: K0 */
    public static final void m121332K0(final ViewGroup viewGroup, final Div2View divView, final List newItems, List list) {
        Intrinsics.m151744j(viewGroup, "<this>");
        Intrinsics.m151744j(divView, "divView");
        Intrinsics.m151744j(newItems, "newItems");
        final DivVisibilityActionTracker divVisibilityActionTrackerMo120167F = divView.getDiv2Component().mo120167F();
        Intrinsics.m151743i(divVisibilityActionTrackerMo120167F, "divView.div2Component.visibilityActionTracker");
        List list2 = list;
        if (list2 != null && !list2.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator it = newItems.iterator();
            while (it.hasNext()) {
                CollectionsKt.m151060E(arrayList, m121344S(((DivItemBuilderResult) it.next()).m123281c().m124531d()));
            }
            HashSet hashSet = new HashSet();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                hashSet.add(((DivSightAction) it2.next()).getLogId());
            }
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                DivItemBuilderResult divItemBuilderResult = (DivItemBuilderResult) it3.next();
                List listM121344S = m121344S(divItemBuilderResult.m123281c().m124531d());
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : listM121344S) {
                    if (!hashSet.contains(((DivSightAction) obj).getLogId())) {
                        arrayList2.add(obj);
                    }
                }
                divVisibilityActionTrackerMo120167F.m121174u(divView, divItemBuilderResult.m123282d(), null, divItemBuilderResult.m123281c(), arrayList2);
            }
        }
        if (newItems.isEmpty()) {
            return;
        }
        viewGroup.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.yandex.div.core.view2.divs.BaseDivViewExtensionsKt$trackVisibilityActions$$inlined$doOnNextLayout$1
            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
                Intrinsics.m151744j(view, "view");
                view.removeOnLayoutChangeListener(this);
                for (Pair pair : SequencesKt.m157810R(ViewGroupKt.m28099b(viewGroup), CollectionsKt.m151120g0(newItems))) {
                    View view2 = (View) pair.getFirst();
                    DivItemBuilderResult divItemBuilderResult2 = (DivItemBuilderResult) pair.getSecond();
                    DivVisibilityActionTracker.m121167v(divVisibilityActionTrackerMo120167F, divView, divItemBuilderResult2.m123282d(), view2, divItemBuilderResult2.m123281c(), null, 16, null);
                }
            }
        });
    }

    /* JADX INFO: renamed from: L */
    public static final int m121333L(DivAlignmentHorizontal divAlignmentHorizontal, DivAlignmentVertical divAlignmentVertical) {
        int i3;
        int i4 = divAlignmentHorizontal == null ? -1 : WhenMappings.f132811b[divAlignmentHorizontal.ordinal()];
        if (i4 == 1) {
            i3 = 3;
        } else if (i4 != 2) {
            i3 = 5;
            if (i4 != 3) {
                i3 = (i4 == 4 || i4 != 5) ? 8388611 : 8388613;
            }
        } else {
            i3 = 1;
        }
        int i5 = divAlignmentVertical != null ? WhenMappings.f132812c[divAlignmentVertical.ordinal()] : -1;
        int i6 = 48;
        if (i5 != 1) {
            if (i5 == 2) {
                i6 = 16;
            } else if (i5 == 3) {
                i6 = 80;
            }
        }
        return i6 | i3;
    }

    /* JADX INFO: renamed from: L0 */
    private static final void m121334L0(View view, Function1 function1) {
        if (((Boolean) function1.invoke(view)).booleanValue() && (view instanceof ViewGroup)) {
            Iterator f182958a = ViewGroupKt.m28099b((ViewGroup) view).getF180295a();
            while (f182958a.hasNext()) {
                m121334L0((View) f182958a.next(), function1);
            }
        }
    }

    /* JADX INFO: renamed from: M */
    public static final int m121335M(DivContentAlignmentHorizontal divContentAlignmentHorizontal, DivContentAlignmentVertical divContentAlignmentVertical) {
        int i3 = 8388611;
        switch (divContentAlignmentHorizontal == null ? -1 : WhenMappings.f132813d[divContentAlignmentHorizontal.ordinal()]) {
            case 1:
                i3 = 3;
                break;
            case 2:
                i3 = 1;
                break;
            case 3:
                i3 = 5;
                break;
            case 5:
                i3 = 8388613;
                break;
            case 6:
                i3 = 16777216;
                break;
            case 7:
                i3 = 33554432;
                break;
            case 8:
                i3 = 67108864;
                break;
        }
        int i4 = 48;
        switch (divContentAlignmentVertical != null ? WhenMappings.f132814e[divContentAlignmentVertical.ordinal()] : -1) {
            case 2:
                i4 = 16;
                break;
            case 3:
                i4 = 80;
                break;
            case 4:
                i4 = DriveFile.MODE_READ_ONLY;
                break;
            case 5:
                i4 = DriveFile.MODE_WRITE_ONLY;
                break;
            case 6:
                i4 = 1073741824;
                break;
        }
        return i4 | i3;
    }

    /* JADX INFO: renamed from: M0 */
    public static final int m121336M0(Long l2, DisplayMetrics metrics, DivSizeUnit unit) {
        Integer numValueOf;
        int i3;
        Intrinsics.m151744j(metrics, "metrics");
        Intrinsics.m151744j(unit, "unit");
        if (l2 != null) {
            long jLongValue = l2.longValue();
            long j3 = jLongValue >> 31;
            if (j3 == 0 || j3 == -1) {
                i3 = (int) jLongValue;
            } else {
                KAssert kAssert = KAssert.f135472a;
                if (Assert.m123228q()) {
                    Assert.m123222k("Unable convert '" + jLongValue + "' to Int");
                }
                i3 = jLongValue > 0 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
            }
            numValueOf = Integer.valueOf(i3);
        } else {
            numValueOf = null;
        }
        return m121338N0(numValueOf, metrics, unit);
    }

    /* JADX INFO: renamed from: N */
    private static final float m121337N(long j3, DivSizeUnit divSizeUnit, DisplayMetrics displayMetrics) {
        int i3 = WhenMappings.f132810a[divSizeUnit.ordinal()];
        if (i3 == 1) {
            return m121329J(Long.valueOf(j3), displayMetrics);
        }
        if (i3 == 2) {
            return m121387r0(Long.valueOf(j3), displayMetrics);
        }
        if (i3 == 3) {
            return j3;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: N0 */
    public static final int m121338N0(Number number, DisplayMetrics metrics, DivSizeUnit unit) {
        Intrinsics.m151744j(metrics, "metrics");
        Intrinsics.m151744j(unit, "unit");
        return MathKt.m151831d(m121340O0(number, metrics, unit));
    }

    /* JADX INFO: renamed from: O */
    public static final DivContentAlignmentHorizontal m121339O(View view, ExpressionResolver resolver) {
        Expression expression;
        Intrinsics.m151744j(view, "<this>");
        Intrinsics.m151744j(resolver, "resolver");
        ViewParent parent = view.getParent();
        DivHolderView divHolderView = parent instanceof DivHolderView ? (DivHolderView) parent : null;
        DivBase div = divHolderView != null ? divHolderView.getDiv() : null;
        DivContainer divContainer = div instanceof DivContainer ? (DivContainer) div : null;
        if (divContainer == null || (expression = divContainer.contentAlignmentHorizontal) == null) {
            return null;
        }
        return (DivContentAlignmentHorizontal) expression.mo124184c(resolver);
    }

    /* JADX INFO: renamed from: O0 */
    public static final float m121340O0(Number number, DisplayMetrics metrics, DivSizeUnit unit) {
        Intrinsics.m151744j(metrics, "metrics");
        Intrinsics.m151744j(unit, "unit");
        return TypedValue.applyDimension(m121393u0(unit), number != null ? number.floatValue() : 0.0f, metrics);
    }

    /* JADX INFO: renamed from: P */
    public static final DivContentAlignmentVertical m121341P(View view, ExpressionResolver resolver) {
        Expression expression;
        Intrinsics.m151744j(view, "<this>");
        Intrinsics.m151744j(resolver, "resolver");
        ViewParent parent = view.getParent();
        DivHolderView divHolderView = parent instanceof DivHolderView ? (DivHolderView) parent : null;
        DivBase div = divHolderView != null ? divHolderView.getDiv() : null;
        DivContainer divContainer = div instanceof DivContainer ? (DivContainer) div : null;
        if (divContainer == null || (expression = divContainer.contentAlignmentVertical) == null) {
            return null;
        }
        return (DivContentAlignmentVertical) expression.mo124184c(resolver);
    }

    /* JADX INFO: renamed from: Q */
    public static final float m121342Q(long j3, DivSizeUnit unit, DisplayMetrics metrics) {
        Number numberValueOf;
        Intrinsics.m151744j(unit, "unit");
        Intrinsics.m151744j(metrics, "metrics");
        int i3 = WhenMappings.f132810a[unit.ordinal()];
        if (i3 == 1) {
            numberValueOf = Integer.valueOf(m121325H(Long.valueOf(j3), metrics));
        } else if (i3 == 2) {
            numberValueOf = Integer.valueOf(m121383p0(Long.valueOf(j3), metrics));
        } else {
            if (i3 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            numberValueOf = Long.valueOf(j3);
        }
        return numberValueOf.floatValue();
    }

    /* JADX INFO: renamed from: R */
    public static final List m121343R(DivBase divBase) {
        Intrinsics.m151744j(divBase, "<this>");
        List listMo124950o = divBase.getDisappearActions();
        return listMo124950o == null ? CollectionsKt.m151042n() : listMo124950o;
    }

    /* JADX INFO: renamed from: S */
    public static final List m121344S(DivBase divBase) {
        Intrinsics.m151744j(divBase, "<this>");
        return CollectionsKt.m151106T0(m121343R(divBase), m121345T(divBase));
    }

    /* JADX INFO: renamed from: T */
    public static final List m121345T(DivBase divBase) {
        Intrinsics.m151744j(divBase, "<this>");
        List listMo124940e = divBase.getVisibilityActions();
        if (listMo124940e != null) {
            return listMo124940e;
        }
        DivVisibilityAction divVisibilityActionMo124959y = divBase.getVisibilityAction();
        List listE = divVisibilityActionMo124959y != null ? CollectionsKt.m151033e(divVisibilityActionMo124959y) : null;
        return listE == null ? CollectionsKt.m151042n() : listE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: U */
    public static final BindingContext m121346U(View view) {
        Intrinsics.m151744j(view, "<this>");
        DivHolderView divHolderView = view instanceof DivHolderView ? (DivHolderView) view : null;
        if (divHolderView != null) {
            return divHolderView.getBindingContext();
        }
        return null;
    }

    /* JADX INFO: renamed from: V */
    public static final String m121347V(DivBase divBase, int i3) {
        Intrinsics.m151744j(divBase, "<this>");
        String id = divBase.getId();
        if (id != null) {
            return id;
        }
        return "child#" + i3;
    }

    /* JADX INFO: renamed from: W */
    public static final boolean m121348W(DivBase divBase) {
        List listMo124940e;
        List listMo124950o;
        Intrinsics.m151744j(divBase, "<this>");
        return (divBase.getVisibilityAction() == null && ((listMo124940e = divBase.getVisibilityActions()) == null || listMo124940e.isEmpty()) && ((listMo124950o = divBase.getDisappearActions()) == null || listMo124950o.isEmpty())) ? false : true;
    }

    /* JADX INFO: renamed from: X */
    public static final DivIndicatorItemPlacement m121349X(DivIndicator divIndicator) {
        Intrinsics.m151744j(divIndicator, "<this>");
        DivIndicatorItemPlacement divIndicatorItemPlacement = divIndicator.itemsPlacement;
        return divIndicatorItemPlacement == null ? new DivIndicatorItemPlacement.Default(new DivDefaultIndicatorItemPlacement(divIndicator.spaceBetweenCenters)) : divIndicatorItemPlacement;
    }

    /* JADX INFO: renamed from: Y */
    public static final ExpressionsRuntime m121350Y(Div2View divView, String path, String str, List list) {
        RuntimeStore runtimeStoreM120379e;
        Intrinsics.m151744j(divView, "divView");
        Intrinsics.m151744j(path, "path");
        ExpressionsRuntime expressionsRuntime$div_release = divView.getExpressionsRuntime();
        if (expressionsRuntime$div_release == null || (runtimeStoreM120379e = expressionsRuntime$div_release.getRuntimeStore()) == null) {
            return null;
        }
        return runtimeStoreM120379e.m120404d(path, str, list != null ? DivUtilKt.m120775i(list) : null);
    }

    /* JADX INFO: renamed from: Z */
    public static /* synthetic */ ExpressionsRuntime m121351Z(Div2View div2View, String str, String str2, List list, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            list = null;
        }
        return m121350Y(div2View, str, str2, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a0 */
    public static final float m121353a0(View view, int i3, DivPivot divPivot, ExpressionResolver expressionResolver) {
        Object objM127496b = divPivot.m127496b();
        if (!(objM127496b instanceof DivPivotFixed)) {
            if (!(objM127496b instanceof DivPivotPercentage)) {
                return i3 / 2.0f;
            }
            return i3 * (((float) ((Number) ((DivPivotPercentage) objM127496b).value.mo124184c(expressionResolver)).doubleValue()) / 100.0f);
        }
        DivPivotFixed divPivotFixed = (DivPivotFixed) objM127496b;
        Expression expression = divPivotFixed.value;
        if (expression == null) {
            return i3 / 2.0f;
        }
        float fLongValue = ((Number) expression.mo124184c(expressionResolver)).longValue();
        int i4 = WhenMappings.f132810a[((DivSizeUnit) divPivotFixed.unit.mo124184c(expressionResolver)).ordinal()];
        if (i4 == 1) {
            Float fValueOf = Float.valueOf(fLongValue);
            DisplayMetrics displayMetrics = view.getResources().getDisplayMetrics();
            Intrinsics.m151743i(displayMetrics, "resources.displayMetrics");
            return m121329J(fValueOf, displayMetrics);
        }
        if (i4 != 2) {
            if (i4 == 3) {
                return fLongValue;
            }
            throw new NoWhenBranchMatchedException();
        }
        Float fValueOf2 = Float.valueOf(fLongValue);
        DisplayMetrics displayMetrics2 = view.getResources().getDisplayMetrics();
        Intrinsics.m151743i(displayMetrics2, "resources.displayMetrics");
        return m121387r0(fValueOf2, displayMetrics2);
    }

    /* JADX INFO: renamed from: b0 */
    public static final ExpressionsRuntime m121355b0(Div2View divView, ExpressionResolver resolver) {
        RuntimeStore runtimeStoreM120379e;
        Intrinsics.m151744j(divView, "divView");
        Intrinsics.m151744j(resolver, "resolver");
        ExpressionsRuntime expressionsRuntime$div_release = divView.getExpressionsRuntime();
        if (expressionsRuntime$div_release == null || (runtimeStoreM120379e = expressionsRuntime$div_release.getRuntimeStore()) == null) {
            return null;
        }
        return runtimeStoreM120379e.m120405g(resolver);
    }

    /* JADX INFO: renamed from: c0 */
    public static final Typeface m121357c0(int i3, DivTypefaceProvider typefaceProvider) {
        Intrinsics.m151744j(typefaceProvider, "typefaceProvider");
        Typeface typefaceFor = typefaceProvider.getTypefaceFor(i3);
        if (typefaceFor != null) {
            return typefaceFor;
        }
        Typeface DEFAULT = Typeface.DEFAULT;
        Intrinsics.m151743i(DEFAULT, "DEFAULT");
        return DEFAULT;
    }

    /* JADX INFO: renamed from: d */
    public static final void m121358d(View view, DivAlignmentHorizontal divAlignmentHorizontal, DivAlignmentVertical divAlignmentVertical) {
        Intrinsics.m151744j(view, "<this>");
        m121372k(view, m121333L(divAlignmentHorizontal, divAlignmentVertical));
        m121364g(view, divAlignmentVertical == DivAlignmentVertical.BASELINE);
    }

    /* JADX INFO: renamed from: d0 */
    public static final int m121359d0(DivFontWeight divFontWeight, Long l2) {
        if (l2 != null) {
            return (int) l2.longValue();
        }
        int i3 = divFontWeight == null ? -1 : WhenMappings.f132817h[divFontWeight.ordinal()];
        if (i3 == 1) {
            return 300;
        }
        if (i3 != 2) {
            if (i3 == 3) {
                return UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE;
            }
            if (i3 == 4) {
                return IronSourceError.ERROR_NT_LOAD_AFTER_INIT_FAILED;
            }
        }
        return CommonGatewayClient.CODE_400;
    }

    /* JADX INFO: renamed from: e */
    public static final void m121360e(View view, double d3) {
        Intrinsics.m151744j(view, "<this>");
        view.setAlpha((float) d3);
    }

    /* JADX INFO: renamed from: e0 */
    public static final float m121361e0(DivSize divSize, ExpressionResolver resolver) {
        Expression expression;
        Intrinsics.m151744j(divSize, "<this>");
        Intrinsics.m151744j(resolver, "resolver");
        if (!(divSize instanceof DivSize.MatchParent) || (expression = ((DivSize.MatchParent) divSize).getValue().weight) == null) {
            return 0.0f;
        }
        return (float) ((Number) expression.mo124184c(resolver)).doubleValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final void m121362f(AspectView aspectView, Double d3) {
        aspectView.setAspectRatio(d3 != null ? (float) d3.doubleValue() : 0.0f);
    }

    /* JADX INFO: renamed from: f0 */
    private static final float m121363f0(DivStroke divStroke, DisplayMetrics displayMetrics, ExpressionResolver expressionResolver) {
        return m121340O0((Number) divStroke.width.mo124184c(expressionResolver), displayMetrics, (DivSizeUnit) divStroke.unit.mo124184c(expressionResolver));
    }

    /* JADX INFO: renamed from: g */
    private static final void m121364g(View view, boolean z2) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        DivLayoutParams divLayoutParams = layoutParams instanceof DivLayoutParams ? (DivLayoutParams) layoutParams : null;
        if (divLayoutParams == null || divLayoutParams.getIsBaselineAligned() == z2) {
            return;
        }
        divLayoutParams.m123702k(z2);
        view.requestLayout();
    }

    /* JADX INFO: renamed from: g0 */
    public static final boolean m121365g0(DivBorder divBorder) {
        if (divBorder == null) {
            return true;
        }
        return divBorder.cornerRadius == null && divBorder.cornersRadius == null && Intrinsics.m151739e(divBorder.hasShadow, Expression.INSTANCE.m124188a(Boolean.FALSE)) && divBorder.shadow == null && divBorder.stroke == null;
    }

    /* JADX INFO: renamed from: h */
    public static final void m121366h(final View view, BindingContext context, final Bitmap bitmap, final List list, final Function1 actionAfterFilters) {
        int i3;
        Intrinsics.m151744j(view, "<this>");
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(bitmap, "bitmap");
        Intrinsics.m151744j(actionAfterFilters, "actionAfterFilters");
        if (list == null) {
            actionAfterFilters.invoke(bitmap);
            return;
        }
        final ExpressionResolver expressionResolverM120943b = context.getExpressionResolver();
        final BitmapEffectHelper bitmapEffectHelperMo120181n = context.getDivView().getDiv2Component().mo120181n();
        Intrinsics.m151743i(bitmapEffectHelperMo120181n, "context.divView.div2Component.bitmapEffectHelper");
        if (!ViewsKt.m120820d(view) || view.isLayoutRequested()) {
            view.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.yandex.div.core.view2.divs.BaseDivViewExtensionsKt$applyBitmapFilters$$inlined$doOnActualLayout$1
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view2, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
                    int i4;
                    Intrinsics.m151744j(view2, "view");
                    view2.removeOnLayoutChangeListener(this);
                    float fMax = Math.max(view.getHeight() / bitmap.getHeight(), view.getWidth() / bitmap.getWidth());
                    Bitmap bitmap2 = bitmap;
                    Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap2, (int) (bitmap2.getWidth() * fMax), (int) (fMax * bitmap.getHeight()), false);
                    Intrinsics.m151743i(bitmapCreateScaledBitmap, "createScaledBitmap(\n    …lter = */ false\n        )");
                    for (DivFilter divFilter : list) {
                        if (divFilter instanceof DivFilter.Blur) {
                            long jLongValue = ((Number) ((DivFilter.Blur) divFilter).getValue().radius.mo124184c(expressionResolverM120943b)).longValue();
                            long j3 = jLongValue >> 31;
                            if (j3 == 0 || j3 == -1) {
                                i4 = (int) jLongValue;
                            } else {
                                KAssert kAssert = KAssert.f135472a;
                                if (Assert.m123228q()) {
                                    Assert.m123222k("Unable convert '" + jLongValue + "' to Int");
                                }
                                i4 = jLongValue > 0 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
                            }
                            Integer numValueOf = Integer.valueOf(i4);
                            DisplayMetrics displayMetrics = view.getResources().getDisplayMetrics();
                            Intrinsics.m151743i(displayMetrics, "resources.displayMetrics");
                            bitmapCreateScaledBitmap = bitmapEffectHelperMo120181n.m122250a(bitmapCreateScaledBitmap, BaseDivViewExtensionsKt.m121327I(numValueOf, displayMetrics));
                        } else if ((divFilter instanceof DivFilter.RtlMirror) && ViewsKt.m120822f(view)) {
                            bitmapCreateScaledBitmap = bitmapEffectHelperMo120181n.m122251b(bitmapCreateScaledBitmap);
                        }
                    }
                    actionAfterFilters.invoke(bitmapCreateScaledBitmap);
                }
            });
            return;
        }
        float fMax = Math.max(view.getHeight() / bitmap.getHeight(), view.getWidth() / bitmap.getWidth());
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * fMax), (int) (fMax * bitmap.getHeight()), false);
        Intrinsics.m151743i(bitmapCreateScaledBitmap, "createScaledBitmap(\n    …lter = */ false\n        )");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            DivFilter divFilter = (DivFilter) it.next();
            if (divFilter instanceof DivFilter.Blur) {
                long jLongValue = ((Number) ((DivFilter.Blur) divFilter).getValue().radius.mo124184c(expressionResolverM120943b)).longValue();
                long j3 = jLongValue >> 31;
                if (j3 == 0 || j3 == -1) {
                    i3 = (int) jLongValue;
                } else {
                    KAssert kAssert = KAssert.f135472a;
                    if (Assert.m123228q()) {
                        Assert.m123222k("Unable convert '" + jLongValue + "' to Int");
                    }
                    i3 = jLongValue > 0 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
                }
                Integer numValueOf = Integer.valueOf(i3);
                DisplayMetrics displayMetrics = view.getResources().getDisplayMetrics();
                Intrinsics.m151743i(displayMetrics, "resources.displayMetrics");
                bitmapCreateScaledBitmap = bitmapEffectHelperMo120181n.m122250a(bitmapCreateScaledBitmap, m121327I(numValueOf, displayMetrics));
            } else if ((divFilter instanceof DivFilter.RtlMirror) && ViewsKt.m120822f(view)) {
                bitmapCreateScaledBitmap = bitmapEffectHelperMo120181n.m122251b(bitmapCreateScaledBitmap);
            }
        }
        actionAfterFilters.invoke(bitmapCreateScaledBitmap);
    }

    /* JADX INFO: renamed from: h0 */
    public static final boolean m121367h0(DivContainer divContainer, ExpressionResolver resolver) {
        Intrinsics.m151744j(divContainer, "<this>");
        Intrinsics.m151744j(resolver, "resolver");
        return divContainer.orientation.mo124184c(resolver) == DivContainer.Orientation.HORIZONTAL;
    }

    /* JADX INFO: renamed from: i */
    public static final void m121368i(View view, BindingContext context, DivAction divAction, List list, List list2, List list3, DivAnimation actionAnimation, DivAccessibility divAccessibility) {
        List listE;
        Intrinsics.m151744j(view, "<this>");
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(actionAnimation, "actionAnimation");
        DivActionBinder divActionBinderMo120183p = context.getDivView().getDiv2Component().mo120183p();
        Intrinsics.m151743i(divActionBinderMo120183p, "context.divView.div2Component.actionBinder");
        List list4 = list;
        if (list4 == null || list4.isEmpty()) {
            listE = divAction != null ? CollectionsKt.m151033e(divAction) : null;
        } else {
            listE = list;
        }
        divActionBinderMo120183p.m121442l(context, view, listE, list2, list3, actionAnimation, divAccessibility);
    }

    /* JADX INFO: renamed from: i0 */
    public static final boolean m121369i0(DivContainer divContainer, ExpressionResolver resolver) {
        Intrinsics.m151744j(divContainer, "<this>");
        Intrinsics.m151744j(resolver, "resolver");
        return divContainer.orientation.mo124184c(resolver) == DivContainer.Orientation.VERTICAL;
    }

    /* JADX INFO: renamed from: j */
    public static final void m121370j(TextView textView, int i3, DivSizeUnit unit) {
        Intrinsics.m151744j(textView, "<this>");
        Intrinsics.m151744j(unit, "unit");
        textView.setTextSize(m121393u0(unit), i3);
    }

    /* JADX INFO: renamed from: j0 */
    public static final boolean m121371j0(DivContainer divContainer, ExpressionResolver resolver) {
        Intrinsics.m151744j(divContainer, "<this>");
        Intrinsics.m151744j(resolver, "resolver");
        if (divContainer.layoutMode.mo124184c(resolver) != DivContainer.LayoutMode.WRAP || divContainer.orientation.mo124184c(resolver) == DivContainer.Orientation.OVERLAP) {
            return false;
        }
        if (m121367h0(divContainer, resolver)) {
            return m121317D(divContainer.getWidth(), resolver);
        }
        if (m121317D(divContainer.getHeight(), resolver)) {
            return true;
        }
        DivAspect divAspect = divContainer.aspect;
        if (divAspect != null) {
            return !(((float) ((Number) divAspect.ratio.mo124184c(resolver)).doubleValue()) == 0.0f);
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    private static final void m121372k(View view, int i3) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof DivLayoutParams) {
            DivLayoutParams divLayoutParams = (DivLayoutParams) layoutParams;
            if (divLayoutParams.getGravity() != i3) {
                divLayoutParams.m123704m(i3);
                view.requestLayout();
                return;
            }
            return;
        }
        Log.m123253b("DivView", "tag=" + view.getTag() + ": Can't cast " + layoutParams + " to get gravity");
    }

    /* JADX INFO: renamed from: k0 */
    public static final int m121373k0(Number number, DisplayMetrics metrics) {
        Intrinsics.m151744j(metrics, "metrics");
        return MathKt.m151831d(m121375l0(number, metrics));
    }

    /* JADX INFO: renamed from: l */
    public static final void m121374l(View view, DivBase div, ExpressionResolver resolver) {
        Intrinsics.m151744j(view, "<this>");
        Intrinsics.m151744j(div, "div");
        Intrinsics.m151744j(resolver, "resolver");
        DivSize height = div.getHeight();
        DisplayMetrics displayMetrics = view.getResources().getDisplayMetrics();
        Intrinsics.m151743i(displayMetrics, "resources.displayMetrics");
        int iM121403z0 = m121403z0(height, displayMetrics, resolver, view.getLayoutParams());
        if (view.getLayoutParams().height != iM121403z0) {
            view.getLayoutParams().height = iM121403z0;
            view.requestLayout();
        }
        m121396w(view, div.getTransform(), resolver);
    }

    /* JADX INFO: renamed from: l0 */
    public static final float m121375l0(Number number, DisplayMetrics metrics) {
        Intrinsics.m151744j(metrics, "metrics");
        if (Build.VERSION.SDK_INT >= 34) {
            return TypedValue.deriveDimension(1, number != null ? number.floatValue() : 0.0f, metrics);
        }
        return (number != null ? number.floatValue() : 0.0f) / metrics.density;
    }

    /* JADX INFO: renamed from: m */
    public static final void m121376m(View view, float f3) {
        Intrinsics.m151744j(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        DivLayoutParams divLayoutParams = layoutParams instanceof DivLayoutParams ? (DivLayoutParams) layoutParams : null;
        if (divLayoutParams == null || divLayoutParams.getHorizontalWeight() == f3) {
            return;
        }
        divLayoutParams.m123705n(f3);
        view.requestLayout();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0038  */
    /* JADX INFO: renamed from: m0 */
    public static final void m121377m0(View view, BindingContext context, DivAnimation divAnimation, DivGestureListener divGestureListener) {
        final GestureDetectorCompat gestureDetectorCompat;
        Intrinsics.m151744j(view, "<this>");
        Intrinsics.m151744j(context, "context");
        final Function2 function2M121275b = divAnimation != null ? UtilsKt.m121275b(divAnimation, context.getExpressionResolver(), view) : null;
        if (divGestureListener == null) {
            gestureDetectorCompat = null;
        } else {
            if (((divGestureListener.getOnSingleTapListener() == null && divGestureListener.getOnDoubleTapListener() == null) ? null : divGestureListener) != null) {
                gestureDetectorCompat = new GestureDetectorCompat(context.getDivView().getContext(), divGestureListener);
            } else {
                gestureDetectorCompat = null;
            }
        }
        if (function2M121275b == null && gestureDetectorCompat == null) {
            view.setOnTouchListener(null);
        } else {
            view.setOnTouchListener(new View.OnTouchListener() { // from class: com.yandex.div.core.view2.divs.b
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    return BaseDivViewExtensionsKt.m121379n0(function2M121275b, gestureDetectorCompat, view2, motionEvent);
                }
            });
        }
    }

    /* JADX INFO: renamed from: n */
    public static final void m121378n(View view, String str, int i3) {
        Intrinsics.m151744j(view, "<this>");
        view.setTag(str);
        view.setId(i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n0 */
    public static final boolean m121379n0(Function2 function2, GestureDetectorCompat gestureDetectorCompat, View v2, MotionEvent event) {
        if (function2 != null) {
            Intrinsics.m151743i(v2, "v");
            Intrinsics.m151743i(event, "event");
            function2.invoke(v2, event);
        }
        if (gestureDetectorCompat != null) {
            return gestureDetectorCompat.m27750a(event);
        }
        return false;
    }

    /* JADX INFO: renamed from: o */
    public static final void m121380o(TextView textView, double d3, int i3) {
        Intrinsics.m151744j(textView, "<this>");
        textView.setLetterSpacing(((float) d3) / i3);
    }

    /* JADX INFO: renamed from: o0 */
    public static final Unit m121381o0(Div2View divView, String pathUnit, String parentPath, List list, ExpressionResolver resolver) {
        RuntimeStore runtimeStoreM120379e;
        Intrinsics.m151744j(divView, "divView");
        Intrinsics.m151744j(pathUnit, "pathUnit");
        Intrinsics.m151744j(parentPath, "parentPath");
        Intrinsics.m151744j(resolver, "resolver");
        ExpressionsRuntime expressionsRuntime$div_release = divView.getExpressionsRuntime();
        if (expressionsRuntime$div_release == null || (runtimeStoreM120379e = expressionsRuntime$div_release.getRuntimeStore()) == null) {
            return null;
        }
        runtimeStoreM120379e.m120407l(parentPath + '/' + pathUnit, parentPath, list != null ? DivUtilKt.m120775i(list) : null, resolver);
        return Unit.f175455a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: p */
    public static final void m121382p(TextView textView, Long l2, DivSizeUnit unit) {
        int iM121336M0;
        Intrinsics.m151744j(textView, "<this>");
        Intrinsics.m151744j(unit, "unit");
        FixedLineHeightView fixedLineHeightView = (FixedLineHeightView) textView;
        if (l2 != null) {
            DisplayMetrics displayMetrics = textView.getResources().getDisplayMetrics();
            Intrinsics.m151743i(displayMetrics, "resources.displayMetrics");
            iM121336M0 = m121336M0(l2, displayMetrics, unit);
        } else {
            iM121336M0 = -1;
        }
        fixedLineHeightView.setFixedLineHeight(iM121336M0);
    }

    /* JADX INFO: renamed from: p0 */
    public static final int m121383p0(Long l2, DisplayMetrics metrics) {
        Integer numValueOf;
        int i3;
        Intrinsics.m151744j(metrics, "metrics");
        if (l2 != null) {
            long jLongValue = l2.longValue();
            long j3 = jLongValue >> 31;
            if (j3 == 0 || j3 == -1) {
                i3 = (int) jLongValue;
            } else {
                KAssert kAssert = KAssert.f135472a;
                if (Assert.m123228q()) {
                    Assert.m123222k("Unable convert '" + jLongValue + "' to Int");
                }
                i3 = jLongValue > 0 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
            }
            numValueOf = Integer.valueOf(i3);
        } else {
            numValueOf = null;
        }
        return m121385q0(numValueOf, metrics);
    }

    /* JADX INFO: renamed from: q */
    public static final void m121384q(View view, DivEdgeInsets divEdgeInsets, ExpressionResolver resolver) {
        Integer numValueOf;
        int iM121336M0;
        int iM121336M1;
        int iM121336M2;
        int iM121336M3;
        Intrinsics.m151744j(view, "<this>");
        Intrinsics.m151744j(resolver, "resolver");
        DisplayMetrics metrics = view.getResources().getDisplayMetrics();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Integer num = null;
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams == null) {
            return;
        }
        if (divEdgeInsets != null) {
            DivSizeUnit divSizeUnit = (DivSizeUnit) divEdgeInsets.unit.mo124184c(resolver);
            Long l2 = (Long) divEdgeInsets.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.LEFT java.lang.String.mo124184c(resolver);
            Intrinsics.m151743i(metrics, "metrics");
            iM121336M0 = m121336M0(l2, metrics, divSizeUnit);
            iM121336M1 = m121336M0((Long) divEdgeInsets.top.mo124184c(resolver), metrics, divSizeUnit);
            iM121336M2 = m121336M0((Long) divEdgeInsets.right.mo124184c(resolver), metrics, divSizeUnit);
            iM121336M3 = m121336M0((Long) divEdgeInsets.bottom.mo124184c(resolver), metrics, divSizeUnit);
            Expression expression = divEdgeInsets.start;
            Integer numValueOf2 = expression != null ? Integer.valueOf(m121336M0((Long) expression.mo124184c(resolver), metrics, divSizeUnit)) : null;
            Expression expression2 = divEdgeInsets.end;
            numValueOf = expression2 != null ? Integer.valueOf(m121336M0((Long) expression2.mo124184c(resolver), metrics, divSizeUnit)) : null;
            num = numValueOf2;
        } else {
            numValueOf = null;
            iM121336M0 = 0;
            iM121336M1 = 0;
            iM121336M2 = 0;
            iM121336M3 = 0;
        }
        if (marginLayoutParams.leftMargin == iM121336M0 && marginLayoutParams.topMargin == iM121336M1 && marginLayoutParams.rightMargin == iM121336M2 && marginLayoutParams.bottomMargin == iM121336M3 && ((num == null || marginLayoutParams.getMarginStart() == num.intValue()) && (numValueOf == null || marginLayoutParams.getMarginEnd() == numValueOf.intValue()))) {
            return;
        }
        marginLayoutParams.topMargin = iM121336M1;
        marginLayoutParams.bottomMargin = iM121336M3;
        if (num == null && numValueOf == null) {
            marginLayoutParams.leftMargin = iM121336M0;
            marginLayoutParams.rightMargin = iM121336M2;
        } else {
            marginLayoutParams.setMarginStart(num != null ? num.intValue() : 0);
            marginLayoutParams.setMarginEnd(numValueOf != null ? numValueOf.intValue() : 0);
        }
        view.requestLayout();
    }

    /* JADX INFO: renamed from: q0 */
    public static final int m121385q0(Number number, DisplayMetrics metrics) {
        Intrinsics.m151744j(metrics, "metrics");
        return MathKt.m151831d(m121387r0(number, metrics));
    }

    /* JADX INFO: renamed from: r */
    public static final void m121386r(View view, DivWrapContentSize.ConstraintSize constraintSize, ExpressionResolver resolver) {
        int iM121322F0;
        Intrinsics.m151744j(view, "<this>");
        Intrinsics.m151744j(resolver, "resolver");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        DivLayoutParams divLayoutParams = layoutParams instanceof DivLayoutParams ? (DivLayoutParams) layoutParams : null;
        if (divLayoutParams == null) {
            return;
        }
        if (constraintSize != null) {
            DisplayMetrics displayMetrics = view.getResources().getDisplayMetrics();
            Intrinsics.m151743i(displayMetrics, "resources.displayMetrics");
            iM121322F0 = m121322F0(constraintSize, displayMetrics, resolver);
        } else {
            iM121322F0 = Integer.MAX_VALUE;
        }
        if (divLayoutParams.getMaxHeight() != iM121322F0) {
            divLayoutParams.m123706o(iM121322F0);
            view.requestLayout();
        }
    }

    /* JADX INFO: renamed from: r0 */
    public static final float m121387r0(Number number, DisplayMetrics metrics) {
        Intrinsics.m151744j(metrics, "metrics");
        return TypedValue.applyDimension(2, number != null ? number.floatValue() : 0.0f, metrics);
    }

    /* JADX INFO: renamed from: s */
    public static final void m121388s(View view, DivWrapContentSize.ConstraintSize constraintSize, ExpressionResolver resolver) {
        int iM121322F0;
        Intrinsics.m151744j(view, "<this>");
        Intrinsics.m151744j(resolver, "resolver");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        DivLayoutParams divLayoutParams = layoutParams instanceof DivLayoutParams ? (DivLayoutParams) layoutParams : null;
        if (divLayoutParams == null) {
            return;
        }
        if (constraintSize != null) {
            DisplayMetrics displayMetrics = view.getResources().getDisplayMetrics();
            Intrinsics.m151743i(displayMetrics, "resources.displayMetrics");
            iM121322F0 = m121322F0(constraintSize, displayMetrics, resolver);
        } else {
            iM121322F0 = Integer.MAX_VALUE;
        }
        if (divLayoutParams.getMaxWidth() != iM121322F0) {
            divLayoutParams.m123707p(iM121322F0);
            view.requestLayout();
        }
    }

    /* JADX INFO: renamed from: s0 */
    public static final DivAlignmentHorizontal m121389s0(DivContentAlignmentHorizontal divContentAlignmentHorizontal) {
        Intrinsics.m151744j(divContentAlignmentHorizontal, "<this>");
        int i3 = WhenMappings.f132813d[divContentAlignmentHorizontal.ordinal()];
        if (i3 == 1) {
            return DivAlignmentHorizontal.LEFT;
        }
        if (i3 != 2) {
            return i3 != 3 ? DivAlignmentHorizontal.LEFT : DivAlignmentHorizontal.RIGHT;
        }
        return DivAlignmentHorizontal.CENTER;
    }

    /* JADX INFO: renamed from: t */
    public static final void m121390t(View view, DivWrapContentSize.ConstraintSize constraintSize, ExpressionResolver resolver) {
        int iM121322F0;
        Intrinsics.m151744j(view, "<this>");
        Intrinsics.m151744j(resolver, "resolver");
        if (constraintSize != null) {
            DisplayMetrics displayMetrics = view.getResources().getDisplayMetrics();
            Intrinsics.m151743i(displayMetrics, "resources.displayMetrics");
            iM121322F0 = m121322F0(constraintSize, displayMetrics, resolver);
        } else {
            iM121322F0 = 0;
        }
        if (view.getMinimumHeight() != iM121322F0) {
            view.setMinimumHeight(iM121322F0);
            view.requestLayout();
        }
    }

    /* JADX INFO: renamed from: t0 */
    public static final DivAlignmentVertical m121391t0(DivContentAlignmentVertical divContentAlignmentVertical) {
        Intrinsics.m151744j(divContentAlignmentVertical, "<this>");
        int i3 = WhenMappings.f132814e[divContentAlignmentVertical.ordinal()];
        if (i3 == 1) {
            return DivAlignmentVertical.TOP;
        }
        if (i3 == 2) {
            return DivAlignmentVertical.CENTER;
        }
        if (i3 != 3) {
            return i3 != 7 ? DivAlignmentVertical.TOP : DivAlignmentVertical.BASELINE;
        }
        return DivAlignmentVertical.BOTTOM;
    }

    /* JADX INFO: renamed from: u */
    public static final void m121392u(View view, DivWrapContentSize.ConstraintSize constraintSize, ExpressionResolver resolver) {
        int iM121322F0;
        Intrinsics.m151744j(view, "<this>");
        Intrinsics.m151744j(resolver, "resolver");
        if (constraintSize != null) {
            DisplayMetrics displayMetrics = view.getResources().getDisplayMetrics();
            Intrinsics.m151743i(displayMetrics, "resources.displayMetrics");
            iM121322F0 = m121322F0(constraintSize, displayMetrics, resolver);
        } else {
            iM121322F0 = 0;
        }
        if (view.getMinimumWidth() != iM121322F0) {
            view.setMinimumWidth(iM121322F0);
            view.requestLayout();
        }
    }

    /* JADX INFO: renamed from: u0 */
    public static final int m121393u0(DivSizeUnit divSizeUnit) {
        Intrinsics.m151744j(divSizeUnit, "<this>");
        int i3 = WhenMappings.f132810a[divSizeUnit.ordinal()];
        if (i3 == 1) {
            return 1;
        }
        if (i3 == 2) {
            return 2;
        }
        if (i3 == 3) {
            return 0;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: v */
    public static final void m121394v(View view, DivEdgeInsets divEdgeInsets, ExpressionResolver resolver) {
        int iM121316C0;
        Intrinsics.m151744j(view, "<this>");
        Intrinsics.m151744j(resolver, "resolver");
        if (divEdgeInsets == null) {
            view.setPadding(0, 0, 0, 0);
            return;
        }
        DisplayMetrics metrics = view.getResources().getDisplayMetrics();
        DivSizeUnit divSizeUnit = (DivSizeUnit) divEdgeInsets.unit.mo124184c(resolver);
        Expression expression = divEdgeInsets.start;
        if (expression == null && divEdgeInsets.end == null) {
            long jLongValue = ((Number) divEdgeInsets.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.LEFT java.lang.String.mo124184c(resolver)).longValue();
            Intrinsics.m151743i(metrics, "metrics");
            view.setPadding(m121316C0(jLongValue, divSizeUnit, metrics), m121316C0(((Number) divEdgeInsets.top.mo124184c(resolver)).longValue(), divSizeUnit, metrics), m121316C0(((Number) divEdgeInsets.right.mo124184c(resolver)).longValue(), divSizeUnit, metrics), m121316C0(((Number) divEdgeInsets.bottom.mo124184c(resolver)).longValue(), divSizeUnit, metrics));
            return;
        }
        if (expression != null) {
            long jLongValue2 = ((Number) expression.mo124184c(resolver)).longValue();
            Intrinsics.m151743i(metrics, "metrics");
            iM121316C0 = m121316C0(jLongValue2, divSizeUnit, metrics);
        } else {
            iM121316C0 = 0;
        }
        long jLongValue3 = ((Number) divEdgeInsets.top.mo124184c(resolver)).longValue();
        Intrinsics.m151743i(metrics, "metrics");
        int iM121316C1 = m121316C0(jLongValue3, divSizeUnit, metrics);
        Expression expression2 = divEdgeInsets.end;
        view.setPaddingRelative(iM121316C0, iM121316C1, expression2 != null ? m121316C0(((Number) expression2.mo124184c(resolver)).longValue(), divSizeUnit, metrics) : 0, m121316C0(((Number) divEdgeInsets.bottom.mo124184c(resolver)).longValue(), divSizeUnit, metrics));
    }

    /* JADX INFO: renamed from: v0 */
    public static final Drawable m121395v0(DivDrawable divDrawable, DisplayMetrics metrics, ExpressionResolver resolver) {
        Intrinsics.m151744j(divDrawable, "<this>");
        Intrinsics.m151744j(metrics, "metrics");
        Intrinsics.m151744j(resolver, "resolver");
        if (divDrawable instanceof DivDrawable.Shape) {
            return m121397w0(((DivDrawable.Shape) divDrawable).getValue(), metrics, resolver);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: w */
    public static final void m121396w(final View view, final DivTransform divTransform, final ExpressionResolver resolver) {
        Expression expression;
        Intrinsics.m151744j(view, "<this>");
        Intrinsics.m151744j(resolver, "resolver");
        Float fValueOf = (divTransform == null || (expression = divTransform.rotation) == null) ? null : Float.valueOf((float) ((Number) expression.mo124184c(resolver)).doubleValue());
        if (fValueOf == null) {
            view.setRotation(0.0f);
            return;
        }
        view.setRotation(fValueOf.floatValue());
        if (view.getWidth() == 0 && view.getHeight() == 0) {
            Intrinsics.m151743i(OneShotPreDrawListener.m27830a(view, new Runnable() { // from class: com.yandex.div.core.view2.divs.BaseDivViewExtensionsKt$applyTransform$$inlined$doOnPreDraw$1
                @Override // java.lang.Runnable
                public final void run() {
                    View view2 = view;
                    view2.setPivotX(BaseDivViewExtensionsKt.m121353a0(view2, view2.getWidth(), divTransform.pivotX, resolver));
                    View view3 = view;
                    view3.setPivotY(BaseDivViewExtensionsKt.m121353a0(view3, view3.getHeight(), divTransform.pivotY, resolver));
                }
            }), "View.doOnPreDraw(\n    cr…dd(this) { action(this) }");
        } else {
            view.setPivotX(m121353a0(view, view.getWidth(), divTransform.pivotX, resolver));
            view.setPivotY(m121353a0(view, view.getHeight(), divTransform.pivotY, resolver));
        }
    }

    /* JADX INFO: renamed from: w0 */
    public static final Drawable m121397w0(DivShapeDrawable divShapeDrawable, DisplayMetrics metrics, ExpressionResolver resolver) {
        Drawable circleDrawable;
        Expression expression;
        Expression expression2;
        Intrinsics.m151744j(divShapeDrawable, "<this>");
        Intrinsics.m151744j(metrics, "metrics");
        Intrinsics.m151744j(resolver, "resolver");
        DivShape divShape = divShapeDrawable.shape;
        if (divShape instanceof DivShape.RoundedRectangle) {
            DivShape.RoundedRectangle roundedRectangle = (DivShape.RoundedRectangle) divShape;
            float fM121324G0 = m121324G0(roundedRectangle.getValue().itemWidth, metrics, resolver);
            float fM121324G1 = m121324G0(roundedRectangle.getValue().itemHeight, metrics, resolver);
            Expression expression3 = roundedRectangle.getValue().backgroundColor;
            if (expression3 == null) {
                expression3 = divShapeDrawable.color;
            }
            int iIntValue = ((Number) expression3.mo124184c(resolver)).intValue();
            float fM121324G2 = m121324G0(roundedRectangle.getValue().cornerRadius, metrics, resolver);
            DivStroke divStroke = roundedRectangle.getValue().stroke;
            if (divStroke == null) {
                divStroke = divShapeDrawable.stroke;
            }
            Integer num = (divStroke == null || (expression2 = divStroke.color) == null) ? null : (Integer) expression2.mo124184c(resolver);
            DivStroke divStroke2 = roundedRectangle.getValue().stroke;
            if (divStroke2 == null) {
                divStroke2 = divShapeDrawable.stroke;
            }
            circleDrawable = new RoundedRectDrawable(new RoundedRectDrawable.Params(fM121324G0, fM121324G1, iIntValue, fM121324G2, num, divStroke2 != null ? Float.valueOf(m121363f0(divStroke2, metrics, resolver)) : null));
        } else {
            if (!(divShape instanceof DivShape.Circle)) {
                return null;
            }
            DivShape.Circle circle = (DivShape.Circle) divShape;
            float fM121324G3 = m121324G0(circle.getValue().radius, metrics, resolver);
            Expression expression4 = circle.getValue().backgroundColor;
            if (expression4 == null) {
                expression4 = divShapeDrawable.color;
            }
            int iIntValue2 = ((Number) expression4.mo124184c(resolver)).intValue();
            DivStroke divStroke3 = circle.getValue().stroke;
            if (divStroke3 == null) {
                divStroke3 = divShapeDrawable.stroke;
            }
            Integer num2 = (divStroke3 == null || (expression = divStroke3.color) == null) ? null : (Integer) expression.mo124184c(resolver);
            DivStroke divStroke4 = circle.getValue().stroke;
            if (divStroke4 == null) {
                divStroke4 = divShapeDrawable.stroke;
            }
            circleDrawable = new CircleDrawable(new CircleDrawable.Params(fM121324G3, iIntValue2, num2, divStroke4 != null ? Float.valueOf(m121363f0(divStroke4, metrics, resolver)) : null));
        }
        return circleDrawable;
    }

    /* JADX INFO: renamed from: x */
    public static final void m121398x(View view, float f3) {
        Intrinsics.m151744j(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        DivLayoutParams divLayoutParams = layoutParams instanceof DivLayoutParams ? (DivLayoutParams) layoutParams : null;
        if (divLayoutParams == null || divLayoutParams.getVerticalWeight() == f3) {
            return;
        }
        divLayoutParams.m123709r(f3);
        view.requestLayout();
    }

    /* JADX INFO: renamed from: x0 */
    public static final ScalingDrawable.AlignmentHorizontal m121399x0(DivAlignmentHorizontal divAlignmentHorizontal) {
        Intrinsics.m151744j(divAlignmentHorizontal, "<this>");
        int i3 = WhenMappings.f132811b[divAlignmentHorizontal.ordinal()];
        if (i3 != 2) {
            return i3 != 3 ? ScalingDrawable.AlignmentHorizontal.LEFT : ScalingDrawable.AlignmentHorizontal.RIGHT;
        }
        return ScalingDrawable.AlignmentHorizontal.CENTER;
    }

    /* JADX INFO: renamed from: y */
    public static final void m121400y(View view, DivBase div, ExpressionResolver resolver) {
        Intrinsics.m151744j(view, "<this>");
        Intrinsics.m151744j(div, "div");
        Intrinsics.m151744j(resolver, "resolver");
        DivSize width = div.getWidth();
        DisplayMetrics displayMetrics = view.getResources().getDisplayMetrics();
        Intrinsics.m151743i(displayMetrics, "resources.displayMetrics");
        int iM121403z0 = m121403z0(width, displayMetrics, resolver, view.getLayoutParams());
        if (view.getLayoutParams().width != iM121403z0) {
            view.getLayoutParams().width = iM121403z0;
            view.requestLayout();
        }
        m121396w(view, div.getTransform(), resolver);
    }

    /* JADX INFO: renamed from: y0 */
    public static final AspectImageView.Scale m121401y0(DivImageScale divImageScale) {
        Intrinsics.m151744j(divImageScale, "<this>");
        int i3 = WhenMappings.f132815f[divImageScale.ordinal()];
        if (i3 == 1) {
            return AspectImageView.Scale.FILL;
        }
        if (i3 == 2) {
            return AspectImageView.Scale.FIT;
        }
        if (i3 == 3) {
            return AspectImageView.Scale.STRETCH;
        }
        if (i3 == 4) {
            return AspectImageView.Scale.NO_SCALE;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: z */
    public static final void m121402z(final View view, DivAspect divAspect, DivAspect divAspect2, ExpressionResolver resolver) {
        Expression expression;
        Expression expression2;
        Intrinsics.m151744j(view, "<this>");
        Intrinsics.m151744j(resolver, "resolver");
        if (view instanceof AspectView) {
            Disposable disposableMo124186f = null;
            if (ExpressionsKt.m124197a(divAspect != null ? divAspect.ratio : null, divAspect2 != null ? divAspect2.ratio : null)) {
                return;
            }
            m121362f((AspectView) view, (divAspect == null || (expression2 = divAspect.ratio) == null) ? null : (Double) expression2.mo124184c(resolver));
            if (ExpressionsKt.m124201e(divAspect != null ? divAspect.ratio : null) || !(view instanceof ExpressionSubscriber)) {
                return;
            }
            ExpressionSubscriber expressionSubscriber = (ExpressionSubscriber) view;
            if (divAspect != null && (expression = divAspect.ratio) != null) {
                disposableMo124186f = expression.mo124186f(resolver, new Function1<Double, Unit>() { // from class: com.yandex.div.core.view2.divs.BaseDivViewExtensionsKt$bindAspectRatio$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m121404b(double d3) {
                        BaseDivViewExtensionsKt.m121362f((AspectView) view, Double.valueOf(d3));
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m121404b(((Number) obj).doubleValue());
                        return Unit.f175455a;
                    }
                });
            }
            expressionSubscriber.mo120776c(disposableMo124186f);
        }
    }

    /* JADX INFO: renamed from: z0 */
    public static final int m121403z0(DivSize divSize, DisplayMetrics metrics, ExpressionResolver resolver, ViewGroup.LayoutParams layoutParams) {
        Intrinsics.m151744j(metrics, "metrics");
        Intrinsics.m151744j(resolver, "resolver");
        if (divSize == null) {
            return -2;
        }
        if (divSize instanceof DivSize.MatchParent) {
            return -1;
        }
        if (divSize instanceof DivSize.Fixed) {
            return m121320E0(((DivSize.Fixed) divSize).getValue(), metrics, resolver);
        }
        if (!(divSize instanceof DivSize.WrapContent)) {
            throw new NoWhenBranchMatchedException();
        }
        Expression expression = ((DivSize.WrapContent) divSize).getValue().constrained;
        return (expression != null && ((Boolean) expression.mo124184c(resolver)).booleanValue() && (layoutParams instanceof DivLayoutParams)) ? -3 : -2;
    }
}
