package com.yandex.div.core.view2.divs;

import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.core.view.ViewCompat;
import androidx.transition.Transition;
import androidx.transition.TransitionManager;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.R;
import com.yandex.div.core.Disposable;
import com.yandex.div.core.actions.DivActionTypedUtilsKt;
import com.yandex.div.core.dagger.DivScope;
import com.yandex.div.core.tooltip.DivTooltipController;
import com.yandex.div.core.util.DivDataExtensionsKt;
import com.yandex.div.core.util.ExpressionSubscribersKt;
import com.yandex.div.core.util.ReleasablesKt;
import com.yandex.div.core.view2.BindingContext;
import com.yandex.div.core.view2.Div2View;
import com.yandex.div.core.view2.DivAccessibilityBinder;
import com.yandex.div.core.view2.DivTransitionBuilder;
import com.yandex.div.core.view2.DivViewIdProvider;
import com.yandex.div.core.view2.animations.DivTransitionHandler;
import com.yandex.div.core.view2.animations.DivTransitionsKt;
import com.yandex.div.core.view2.divs.widgets.DivHolderView;
import com.yandex.div.core.view2.divs.widgets.DivPagerView;
import com.yandex.div.internal.Assert;
import com.yandex.div.internal.KAssert;
import com.yandex.div.internal.core.ExpressionSubscriber;
import com.yandex.div.json.expressions.Expression;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div.json.expressions.ExpressionsKt;
import com.yandex.div2.DivAccessibility;
import com.yandex.div2.DivAlignmentHorizontal;
import com.yandex.div2.DivAlignmentVertical;
import com.yandex.div2.DivBase;
import com.yandex.div2.DivData;
import com.yandex.div2.DivFocus;
import com.yandex.div2.DivLayoutProvider;
import com.yandex.div2.DivSize;
import com.yandex.div2.DivVisibility;
import com.yandex.div2.DivWrapContentSize;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ/\u0010\u0014\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u000e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ9\u0010\"\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0000¢\u0006\u0004\b\"\u0010#JE\u0010&\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u00102\u0006\u0010!\u001a\u00020 2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$H\u0000¢\u0006\u0004\b&\u0010'J-\u0010(\u001a\u00020\u0013*\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b(\u0010)J5\u0010*\u001a\u00020\u0013*\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b*\u0010#J5\u0010+\u001a\u00020\u0013*\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b+\u0010#J5\u0010,\u001a\u00020\u0013*\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b,\u0010#J5\u0010-\u001a\u00020\u0013*\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b-\u0010#J5\u0010.\u001a\u00020\u0013*\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b.\u0010#J5\u0010/\u001a\u00020\u0013*\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b/\u00100JQ\u0010;\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u00102\u001a\u0002012\b\u00103\u001a\u0004\u0018\u00010\u00192\u0006\u00105\u001a\u0002042\u0006\u00107\u001a\u0002062\u0006\u00108\u001a\u0002062\u0006\u00109\u001a\u0002062\u0006\u0010:\u001a\u000206H\u0002¢\u0006\u0004\b;\u0010<J\u0013\u0010=\u001a\u00020\u0013*\u00020\u000eH\u0002¢\u0006\u0004\b=\u0010>J5\u0010?\u001a\u00020\u0013*\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b?\u0010#J=\u0010@\u001a\u00020\u0013*\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b@\u0010AJ-\u0010B\u001a\u00020\u0013*\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\bB\u0010CJ5\u0010D\u001a\u00020\u0013*\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\bD\u0010#J'\u0010G\u001a\u00020\u0013*\u00020\u000e2\b\u0010E\u001a\u0004\u0018\u00010\u00192\b\u0010F\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\bG\u0010HJ3\u0010I\u001a\u00020\u0013*\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\bI\u0010JJ-\u0010N\u001a\u00020\u0013*\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010K\u001a\u00020\u00102\b\u0010M\u001a\u0004\u0018\u00010LH\u0002¢\u0006\u0004\bN\u0010OJ5\u0010P\u001a\u00020\u0013*\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\bP\u0010#J\u001d\u0010R\u001a\u00020\u0013*\u00020\u000e2\b\u0010Q\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\bR\u0010SJ5\u0010T\u001a\u00020\u0013*\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\bT\u0010#J#\u0010U\u001a\u00020\u0013*\u00020\u000e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u0010H\u0002¢\u0006\u0004\bU\u0010VJA\u0010W\u001a\u00020\u0013*\u00020\u000e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u00102\u0006\u0010!\u001a\u00020 2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\bW\u0010XJ=\u0010Y\u001a\u00020\u0013*\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\bY\u0010AJ;\u0010^\u001a\u00020\u0013*\u00020\u000e2\u0006\u0010\r\u001a\u00020\f2\u000e\u0010\\\u001a\n\u0012\u0004\u0012\u00020[\u0018\u00010Z2\u000e\u0010]\u001a\n\u0012\u0004\u0012\u00020[\u0018\u00010ZH\u0002¢\u0006\u0004\b^\u0010_J=\u0010`\u001a\u00020\u0013*\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b`\u0010AJ3\u0010c\u001a\u00020\u0013*\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010b\u001a\u00020aH\u0002¢\u0006\u0004\bc\u0010dJ5\u0010e\u001a\u00020\u0013*\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\be\u0010#J\u001b\u0010f\u001a\u00020\u0013*\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\bf\u0010gR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010iR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010kR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010mR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010oR\u001a\u0010t\u001a\u0004\u0018\u00010q*\u00020p8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\br\u0010sR\u001a\u0010v\u001a\u0004\u0018\u00010q*\u00020p8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bu\u0010s¨\u0006w"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/DivBaseBinder;", "", "Lcom/yandex/div/core/view2/divs/DivBackgroundBinder;", "divBackgroundBinder", "Lcom/yandex/div/core/tooltip/DivTooltipController;", "tooltipController", "Lcom/yandex/div/core/view2/divs/DivFocusBinder;", "divFocusBinder", "Lcom/yandex/div/core/view2/DivAccessibilityBinder;", "divAccessibilityBinder", "<init>", "(Lcom/yandex/div/core/view2/divs/DivBackgroundBinder;Lcom/yandex/div/core/tooltip/DivTooltipController;Lcom/yandex/div/core/view2/divs/DivFocusBinder;Lcom/yandex/div/core/view2/DivAccessibilityBinder;)V", "Lcom/yandex/div/core/view2/BindingContext;", "context", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Lcom/yandex/div2/DivBase;", TtmlNode.TAG_DIV, "oldDiv", "", "M", "(Lcom/yandex/div/core/view2/BindingContext;Landroid/view/View;Lcom/yandex/div2/DivBase;Lcom/yandex/div2/DivBase;)V", "Lcom/yandex/div/core/view2/Div2View;", "divView", "target", "", "id", "C", "(Lcom/yandex/div/core/view2/Div2View;Landroid/view/View;Ljava/lang/String;)V", "newDiv", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", "Lcom/yandex/div/internal/core/ExpressionSubscriber;", "subscriber", "E", "(Landroid/view/View;Lcom/yandex/div2/DivBase;Lcom/yandex/div2/DivBase;Lcom/yandex/div/json/expressions/ExpressionResolver;Lcom/yandex/div/internal/core/ExpressionSubscriber;)V", "Landroid/graphics/drawable/Drawable;", "additionalLayer", "x", "(Lcom/yandex/div/core/view2/BindingContext;Landroid/view/View;Lcom/yandex/div2/DivBase;Lcom/yandex/div2/DivBase;Lcom/yandex/div/internal/core/ExpressionSubscriber;Landroid/graphics/drawable/Drawable;)V", "B", "(Landroid/view/View;Lcom/yandex/div/core/view2/Div2View;Lcom/yandex/div2/DivBase;Lcom/yandex/div2/DivBase;)V", "D", "O", "A", "I", "t", "F", "(Landroid/view/View;Lcom/yandex/div/core/view2/Div2View;Lcom/yandex/div2/DivBase;Lcom/yandex/div2/DivBase;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", "Landroid/util/DisplayMetrics;", "metrics", "variableName", "Lcom/yandex/div/core/view2/divs/DivLayoutProviderVariablesHolder;", "variablesHolder", "", "start", TtmlNode.END, "oldStart", "oldEnd", "S", "(Lcom/yandex/div/core/view2/Div2View;Landroid/util/DisplayMetrics;Ljava/lang/String;Lcom/yandex/div/core/view2/divs/DivLayoutProviderVariablesHolder;IIII)V", "P", "(Landroid/view/View;)V", "K", "o", "(Landroid/view/View;Lcom/yandex/div/core/view2/Div2View;Lcom/yandex/div2/DivBase;Lcom/yandex/div2/DivBase;Lcom/yandex/div/json/expressions/ExpressionResolver;Lcom/yandex/div/internal/core/ExpressionSubscriber;)V", "s", "(Landroid/view/View;Lcom/yandex/div2/DivBase;Lcom/yandex/div2/DivBase;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", TtmlNode.TAG_P, "contentDescription", "hint", "j", "(Landroid/view/View;Ljava/lang/String;Ljava/lang/String;)V", CampaignEx.JSON_KEY_AD_Q, "(Landroid/view/View;Lcom/yandex/div/core/view2/Div2View;Lcom/yandex/div2/DivBase;Lcom/yandex/div/json/expressions/ExpressionResolver;Lcom/yandex/div/internal/core/ExpressionSubscriber;)V", "base", "Lcom/yandex/div2/DivAccessibility$Mode;", C14170v8.a.f104004s, CampaignEx.JSON_KEY_AD_K, "(Landroid/view/View;Lcom/yandex/div/core/view2/Div2View;Lcom/yandex/div2/DivBase;Lcom/yandex/div2/DivAccessibility$Mode;)V", "r", "stateDescription", "l", "(Landroid/view/View;Ljava/lang/String;)V", "u", "y", "(Landroid/view/View;Lcom/yandex/div/core/view2/BindingContext;Lcom/yandex/div2/DivBase;)V", "v", "(Landroid/view/View;Lcom/yandex/div/core/view2/BindingContext;Lcom/yandex/div2/DivBase;Lcom/yandex/div2/DivBase;Lcom/yandex/div/internal/core/ExpressionSubscriber;Landroid/graphics/drawable/Drawable;)V", "J", "", "Lcom/yandex/div2/DivAction;", "onFocus", "onBlur", "z", "(Landroid/view/View;Lcom/yandex/div/core/view2/BindingContext;Ljava/util/List;Ljava/util/List;)V", "N", "", "firstApply", C13832nb.f102296q, "(Landroid/view/View;Lcom/yandex/div/core/view2/Div2View;Lcom/yandex/div2/DivBase;Lcom/yandex/div/json/expressions/ExpressionResolver;Z)V", "L", "m", "(Landroid/view/View;Lcom/yandex/div2/DivBase;)V", "a", "Lcom/yandex/div/core/view2/divs/DivBackgroundBinder;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div/core/tooltip/DivTooltipController;", "c", "Lcom/yandex/div/core/view2/divs/DivFocusBinder;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/yandex/div/core/view2/DivAccessibilityBinder;", "Lcom/yandex/div2/DivSize;", "Lcom/yandex/div2/DivWrapContentSize$ConstraintSize;", "R", "(Lcom/yandex/div2/DivSize;)Lcom/yandex/div2/DivWrapContentSize$ConstraintSize;", "minSize", "Q", "maxSize", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@DivScope
@SourceDebugExtension
public final class DivBaseBinder {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final DivBackgroundBinder divBackgroundBinder;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final DivTooltipController tooltipController;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final DivFocusBinder divFocusBinder;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final DivAccessibilityBinder divAccessibilityBinder;

    @Metadata(m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f132939a;

        static {
            int[] iArr = new int[DivVisibility.values().length];
            try {
                iArr[DivVisibility.VISIBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DivVisibility.INVISIBLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DivVisibility.GONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f132939a = iArr;
        }
    }

    public DivBaseBinder(DivBackgroundBinder divBackgroundBinder, DivTooltipController tooltipController, DivFocusBinder divFocusBinder, DivAccessibilityBinder divAccessibilityBinder) {
        Intrinsics.m151744j(divBackgroundBinder, "divBackgroundBinder");
        Intrinsics.m151744j(tooltipController, "tooltipController");
        Intrinsics.m151744j(divFocusBinder, "divFocusBinder");
        Intrinsics.m151744j(divAccessibilityBinder, "divAccessibilityBinder");
        this.divBackgroundBinder = divBackgroundBinder;
        this.tooltipController = tooltipController;
        this.divFocusBinder = divFocusBinder;
        this.divAccessibilityBinder = divAccessibilityBinder;
    }

    /* JADX INFO: renamed from: A */
    private final void m121510A(final View view, final DivBase divBase, DivBase divBase2, final ExpressionResolver expressionResolver, ExpressionSubscriber expressionSubscriber) {
        if (DivDataExtensionsKt.m120745q(divBase.getHeight(), divBase2 != null ? divBase2.getHeight() : null)) {
            return;
        }
        BaseDivViewExtensionsKt.m121374l(view, divBase, expressionResolver);
        BaseDivViewExtensionsKt.m121398x(view, BaseDivViewExtensionsKt.m121361e0(divBase.getHeight(), expressionResolver));
        BaseDivViewExtensionsKt.m121390t(view, m121524R(divBase.getHeight()), expressionResolver);
        BaseDivViewExtensionsKt.m121386r(view, m121523Q(divBase.getHeight()), expressionResolver);
        if (DivDataExtensionsKt.m120726J(divBase.getHeight())) {
            return;
        }
        ExpressionSubscribersKt.m120790m(expressionSubscriber, divBase.getHeight(), expressionResolver, new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivBaseBinder$bindHeight$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121559b(Object it) {
                Intrinsics.m151744j(it, "it");
                BaseDivViewExtensionsKt.m121374l(view, divBase, expressionResolver);
                BaseDivViewExtensionsKt.m121398x(view, BaseDivViewExtensionsKt.m121361e0(divBase.getHeight(), expressionResolver));
                BaseDivViewExtensionsKt.m121390t(view, this.m121524R(divBase.getHeight()), expressionResolver);
                BaseDivViewExtensionsKt.m121386r(view, this.m121523Q(divBase.getHeight()), expressionResolver);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121559b(obj);
                return Unit.f175455a;
            }
        });
    }

    /* JADX INFO: renamed from: B */
    private final void m121511B(View view, Div2View div2View, DivBase divBase, DivBase divBase2) {
        if (Intrinsics.m151739e(divBase.getId(), divBase2 != null ? divBase2.getId() : null)) {
            return;
        }
        BaseDivViewExtensionsKt.m121378n(view, divBase.getId(), div2View.getViewComponent().mo120212g().m121143a(divBase.getId()));
    }

    /* JADX INFO: renamed from: D */
    private final void m121512D(View view, DivBase divBase, DivBase divBase2, ExpressionResolver expressionResolver, ExpressionSubscriber expressionSubscriber) {
        if (view.getLayoutParams() == null) {
            KAssert kAssert = KAssert.f135472a;
            if (Assert.m123228q()) {
                Assert.m123222k("LayoutParams should be initialized before view binding");
            }
            view.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        }
        m121521O(view, divBase, divBase2, expressionResolver, expressionSubscriber);
        m121510A(view, divBase, divBase2, expressionResolver, expressionSubscriber);
        m121516I(view, divBase, divBase2, expressionResolver, expressionSubscriber);
        m121545t(view, divBase, divBase2, expressionResolver, expressionSubscriber);
    }

    /* JADX INFO: renamed from: F */
    private final void m121513F(final View view, final Div2View div2View, DivBase divBase, DivBase divBase2, ExpressionResolver expressionResolver) {
        DivLayoutProvider layoutProvider;
        DivLayoutProvider layoutProvider2;
        DivLayoutProvider layoutProvider3;
        DivData divData = div2View.getDivData();
        if (divData == null || (layoutProvider = divBase.getLayoutProvider()) == null) {
            return;
        }
        if (StringsKt.m157955B(layoutProvider.widthVariableName, (divBase2 == null || (layoutProvider3 = divBase2.getLayoutProvider()) == null) ? null : layoutProvider3.widthVariableName, false, 2, null)) {
            if (StringsKt.m157955B(layoutProvider.heightVariableName, (divBase2 == null || (layoutProvider2 = divBase2.getLayoutProvider()) == null) ? null : layoutProvider2.heightVariableName, false, 2, null)) {
                return;
            }
        }
        if ((divBase2 != null ? divBase2.getLayoutProvider() : null) != null) {
            m121522P(view);
        }
        final String str = layoutProvider.widthVariableName;
        final String str2 = layoutProvider.heightVariableName;
        if ((str == null || str.length() == 0) && (str2 == null || str2.length() == 0)) {
            DivActionTypedUtilsKt.m120135c(div2View, new Throwable("Neither width_variable_name nor height_variable_name found."));
            return;
        }
        final DivLayoutProviderVariablesHolder divLayoutProviderVariablesHolder = div2View.getVariablesHolders$div_release().get(divData);
        if (divLayoutProviderVariablesHolder == null) {
            divLayoutProviderVariablesHolder = new DivLayoutProviderVariablesHolder();
            divLayoutProviderVariablesHolder.m121790z(divData, expressionResolver);
            div2View.getVariablesHolders$div_release().put(divData, divLayoutProviderVariablesHolder);
        }
        final DivLayoutProviderVariablesHolder divLayoutProviderVariablesHolder2 = divLayoutProviderVariablesHolder;
        View.OnLayoutChangeListener onLayoutChangeListener = new View.OnLayoutChangeListener() { // from class: com.yandex.div.core.view2.divs.j
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
                DivBaseBinder.m121514G(view, this, div2View, str, divLayoutProviderVariablesHolder2, str2, view2, i3, i4, i5, i6, i7, i8, i9, i10);
            }
        };
        view.addOnLayoutChangeListener(onLayoutChangeListener);
        view.setTag(R.id.f131622i, onLayoutChangeListener);
        if (div2View.getClearVariablesListener() != null) {
            return;
        }
        ViewTreeObserver.OnPreDrawListener onPreDrawListener = new ViewTreeObserver.OnPreDrawListener() { // from class: com.yandex.div.core.view2.divs.k
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                return DivBaseBinder.m121515H(divLayoutProviderVariablesHolder, div2View);
            }
        };
        div2View.setClearVariablesListener$div_release(onPreDrawListener);
        div2View.getViewTreeObserver().addOnPreDrawListener(onPreDrawListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public static final void m121514G(View this_bindLayoutProvider, DivBaseBinder this$0, Div2View divView, String str, DivLayoutProviderVariablesHolder variablesHolder, String str2, View view, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        Intrinsics.m151744j(this_bindLayoutProvider, "$this_bindLayoutProvider");
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(divView, "$divView");
        Intrinsics.m151744j(variablesHolder, "$variablesHolder");
        DisplayMetrics metrics = this_bindLayoutProvider.getResources().getDisplayMetrics();
        Intrinsics.m151743i(metrics, "metrics");
        this$0.m121525S(divView, metrics, str, variablesHolder, i3, i5, i7, i9);
        this$0.m121525S(divView, metrics, str2, variablesHolder, i4, i6, i8, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H */
    public static final boolean m121515H(DivLayoutProviderVariablesHolder variablesHolder, Div2View divView) {
        Intrinsics.m151744j(variablesHolder, "$variablesHolder");
        Intrinsics.m151744j(divView, "$divView");
        variablesHolder.m121787v();
        for (Map.Entry<String, Integer> entry : divView.getLayoutSizes$div_release().entrySet()) {
            divView.m121003m0(entry.getKey(), String.valueOf(entry.getValue().intValue()));
        }
        divView.getLayoutSizes$div_release().clear();
        return true;
    }

    /* JADX INFO: renamed from: I */
    private final void m121516I(final View view, final DivBase divBase, DivBase divBase2, final ExpressionResolver expressionResolver, ExpressionSubscriber expressionSubscriber) {
        if (DivDataExtensionsKt.m120735g(divBase.getMargins(), divBase2 != null ? divBase2.getMargins() : null)) {
            return;
        }
        BaseDivViewExtensionsKt.m121384q(view, divBase.getMargins(), expressionResolver);
        if (DivDataExtensionsKt.m120754z(divBase.getMargins())) {
            return;
        }
        ExpressionSubscribersKt.m120782e(expressionSubscriber, divBase.getMargins(), expressionResolver, new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivBaseBinder$bindMargins$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121560b(Object it) {
                Intrinsics.m151744j(it, "it");
                BaseDivViewExtensionsKt.m121384q(view, divBase.getMargins(), expressionResolver);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121560b(obj);
                return Unit.f175455a;
            }
        });
    }

    /* JADX INFO: renamed from: J */
    private final void m121517J(final View view, Div2View div2View, DivBase divBase, DivBase divBase2, ExpressionResolver expressionResolver, ExpressionSubscriber expressionSubscriber) {
        DivFocus focus;
        DivFocus.NextFocusIds nextFocusIds;
        DivFocus.NextFocusIds nextFocusIds2;
        DivFocus focus2;
        DivFocus.NextFocusIds nextFocusIds3;
        DivFocus.NextFocusIds nextFocusIds4;
        DivFocus focus3;
        DivFocus.NextFocusIds nextFocusIds5;
        DivFocus.NextFocusIds nextFocusIds6;
        DivFocus focus4;
        DivFocus.NextFocusIds nextFocusIds7;
        DivFocus.NextFocusIds nextFocusIds8;
        DivFocus focus5;
        DivFocus.NextFocusIds nextFocusIds9;
        DivFocus.NextFocusIds nextFocusIds10;
        final DivViewIdProvider divViewIdProviderMo120212g = div2View.getViewComponent().mo120212g();
        DivFocus focus6 = divBase.getFocus();
        Expression expression = (focus6 == null || (nextFocusIds10 = focus6.nextFocusIds) == null) ? null : nextFocusIds10.forward;
        if (!ExpressionsKt.m124197a(expression, (divBase2 == null || (focus5 = divBase2.getFocus()) == null || (nextFocusIds9 = focus5.nextFocusIds) == null) ? null : nextFocusIds9.forward)) {
            String str = expression != null ? (String) expression.mo124184c(expressionResolver) : null;
            view.setNextFocusForwardId(divViewIdProviderMo120212g.m121143a(str));
            view.setAccessibilityTraversalAfter(divViewIdProviderMo120212g.m121143a(str));
            if (!ExpressionsKt.m124201e(expression)) {
                expressionSubscriber.mo120776c(expression != null ? expression.mo124186f(expressionResolver, new Function1<String, Unit>() { // from class: com.yandex.div.core.view2.divs.DivBaseBinder$bindNextFocus$$inlined$bindNextFocusId$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((String) obj);
                        return Unit.f175455a;
                    }

                    public final void invoke(String id) {
                        Intrinsics.m151744j(id, "id");
                        view.setNextFocusForwardId(divViewIdProviderMo120212g.m121143a(id));
                        view.setAccessibilityTraversalAfter(divViewIdProviderMo120212g.m121143a(id));
                    }
                }) : null);
            }
        }
        DivFocus focus7 = divBase.getFocus();
        Expression expression2 = (focus7 == null || (nextFocusIds8 = focus7.nextFocusIds) == null) ? null : nextFocusIds8.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.LEFT java.lang.String;
        if (!ExpressionsKt.m124197a(expression2, (divBase2 == null || (focus4 = divBase2.getFocus()) == null || (nextFocusIds7 = focus4.nextFocusIds) == null) ? null : nextFocusIds7.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.LEFT java.lang.String)) {
            view.setNextFocusLeftId(divViewIdProviderMo120212g.m121143a(expression2 != null ? (String) expression2.mo124184c(expressionResolver) : null));
            if (!ExpressionsKt.m124201e(expression2)) {
                expressionSubscriber.mo120776c(expression2 != null ? expression2.mo124186f(expressionResolver, new Function1<String, Unit>() { // from class: com.yandex.div.core.view2.divs.DivBaseBinder$bindNextFocus$$inlined$bindNextFocusId$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((String) obj);
                        return Unit.f175455a;
                    }

                    public final void invoke(String id) {
                        Intrinsics.m151744j(id, "id");
                        view.setNextFocusLeftId(divViewIdProviderMo120212g.m121143a(id));
                    }
                }) : null);
            }
        }
        DivFocus focus8 = divBase.getFocus();
        Expression expression3 = (focus8 == null || (nextFocusIds6 = focus8.nextFocusIds) == null) ? null : nextFocusIds6.right;
        if (!ExpressionsKt.m124197a(expression3, (divBase2 == null || (focus3 = divBase2.getFocus()) == null || (nextFocusIds5 = focus3.nextFocusIds) == null) ? null : nextFocusIds5.right)) {
            view.setNextFocusRightId(divViewIdProviderMo120212g.m121143a(expression3 != null ? (String) expression3.mo124184c(expressionResolver) : null));
            if (!ExpressionsKt.m124201e(expression3)) {
                expressionSubscriber.mo120776c(expression3 != null ? expression3.mo124186f(expressionResolver, new Function1<String, Unit>() { // from class: com.yandex.div.core.view2.divs.DivBaseBinder$bindNextFocus$$inlined$bindNextFocusId$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((String) obj);
                        return Unit.f175455a;
                    }

                    public final void invoke(String id) {
                        Intrinsics.m151744j(id, "id");
                        view.setNextFocusRightId(divViewIdProviderMo120212g.m121143a(id));
                    }
                }) : null);
            }
        }
        DivFocus focus9 = divBase.getFocus();
        Expression expression4 = (focus9 == null || (nextFocusIds4 = focus9.nextFocusIds) == null) ? null : nextFocusIds4.up;
        if (!ExpressionsKt.m124197a(expression4, (divBase2 == null || (focus2 = divBase2.getFocus()) == null || (nextFocusIds3 = focus2.nextFocusIds) == null) ? null : nextFocusIds3.up)) {
            view.setNextFocusUpId(divViewIdProviderMo120212g.m121143a(expression4 != null ? (String) expression4.mo124184c(expressionResolver) : null));
            if (!ExpressionsKt.m124201e(expression4)) {
                expressionSubscriber.mo120776c(expression4 != null ? expression4.mo124186f(expressionResolver, new Function1<String, Unit>() { // from class: com.yandex.div.core.view2.divs.DivBaseBinder$bindNextFocus$$inlined$bindNextFocusId$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((String) obj);
                        return Unit.f175455a;
                    }

                    public final void invoke(String id) {
                        Intrinsics.m151744j(id, "id");
                        view.setNextFocusUpId(divViewIdProviderMo120212g.m121143a(id));
                    }
                }) : null);
            }
        }
        DivFocus focus10 = divBase.getFocus();
        Expression expression5 = (focus10 == null || (nextFocusIds2 = focus10.nextFocusIds) == null) ? null : nextFocusIds2.down;
        if (ExpressionsKt.m124197a(expression5, (divBase2 == null || (focus = divBase2.getFocus()) == null || (nextFocusIds = focus.nextFocusIds) == null) ? null : nextFocusIds.down)) {
            return;
        }
        view.setNextFocusDownId(divViewIdProviderMo120212g.m121143a(expression5 != null ? (String) expression5.mo124184c(expressionResolver) : null));
        if (ExpressionsKt.m124201e(expression5)) {
            return;
        }
        expressionSubscriber.mo120776c(expression5 != null ? expression5.mo124186f(expressionResolver, new Function1<String, Unit>() { // from class: com.yandex.div.core.view2.divs.DivBaseBinder$bindNextFocus$$inlined$bindNextFocusId$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return Unit.f175455a;
            }

            public final void invoke(String id) {
                Intrinsics.m151744j(id, "id");
                view.setNextFocusDownId(divViewIdProviderMo120212g.m121143a(id));
            }
        }) : null);
    }

    /* JADX INFO: renamed from: K */
    private final void m121518K(final View view, final DivBase divBase, DivBase divBase2, final ExpressionResolver expressionResolver, ExpressionSubscriber expressionSubscriber) {
        if (view instanceof DivPagerView) {
            return;
        }
        if (DivDataExtensionsKt.m120735g(divBase.getPaddings(), divBase2 != null ? divBase2.getPaddings() : null)) {
            return;
        }
        BaseDivViewExtensionsKt.m121394v(view, divBase.getPaddings(), expressionResolver);
        if (DivDataExtensionsKt.m120754z(divBase.getPaddings())) {
            return;
        }
        ExpressionSubscribersKt.m120782e(expressionSubscriber, divBase.getPaddings(), expressionResolver, new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivBaseBinder$bindPaddings$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121561b(Object it) {
                Intrinsics.m151744j(it, "it");
                BaseDivViewExtensionsKt.m121394v(view, divBase.getPaddings(), expressionResolver);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121561b(obj);
                return Unit.f175455a;
            }
        });
    }

    /* JADX INFO: renamed from: L */
    private final void m121519L(final View view, final DivBase divBase, DivBase divBase2, final ExpressionResolver expressionResolver, ExpressionSubscriber expressionSubscriber) {
        if (DivDataExtensionsKt.m120747s(divBase.getTransform(), divBase2 != null ? divBase2.getTransform() : null)) {
            return;
        }
        BaseDivViewExtensionsKt.m121396w(view, divBase.getTransform(), expressionResolver);
        if (DivDataExtensionsKt.m120728L(divBase.getTransform())) {
            return;
        }
        ExpressionSubscribersKt.m120792o(expressionSubscriber, divBase.getTransform(), expressionResolver, new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivBaseBinder$bindTransform$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121562b(Object it) {
                Intrinsics.m151744j(it, "it");
                BaseDivViewExtensionsKt.m121396w(view, divBase.getTransform(), expressionResolver);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121562b(obj);
                return Unit.f175455a;
            }
        });
    }

    /* JADX INFO: renamed from: N */
    private final void m121520N(final View view, final Div2View div2View, final DivBase divBase, DivBase divBase2, final ExpressionResolver expressionResolver, ExpressionSubscriber expressionSubscriber) {
        if (ExpressionsKt.m124197a(divBase.getVisibility(), divBase2 != null ? divBase2.getVisibility() : null)) {
            return;
        }
        m121539n(view, div2View, divBase, expressionResolver, divBase2 == null);
        if (ExpressionsKt.m124199c(divBase.getVisibility())) {
            return;
        }
        expressionSubscriber.mo120776c(divBase.getVisibility().mo124186f(expressionResolver, new Function1<DivVisibility, Unit>() { // from class: com.yandex.div.core.view2.divs.DivBaseBinder$bindVisibility$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121563b(DivVisibility it) {
                Intrinsics.m151744j(it, "it");
                this.f132979g.m121539n(view, div2View, divBase, expressionResolver, false);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121563b((DivVisibility) obj);
                return Unit.f175455a;
            }
        }));
    }

    /* JADX INFO: renamed from: O */
    private final void m121521O(final View view, final DivBase divBase, DivBase divBase2, final ExpressionResolver expressionResolver, ExpressionSubscriber expressionSubscriber) {
        if (DivDataExtensionsKt.m120745q(divBase.getWidth(), divBase2 != null ? divBase2.getWidth() : null)) {
            return;
        }
        BaseDivViewExtensionsKt.m121400y(view, divBase, expressionResolver);
        BaseDivViewExtensionsKt.m121376m(view, BaseDivViewExtensionsKt.m121361e0(divBase.getWidth(), expressionResolver));
        BaseDivViewExtensionsKt.m121392u(view, m121524R(divBase.getWidth()), expressionResolver);
        BaseDivViewExtensionsKt.m121388s(view, m121523Q(divBase.getWidth()), expressionResolver);
        if (DivDataExtensionsKt.m120726J(divBase.getWidth())) {
            return;
        }
        ExpressionSubscribersKt.m120790m(expressionSubscriber, divBase.getWidth(), expressionResolver, new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivBaseBinder$bindWidth$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121564b(Object it) {
                Intrinsics.m151744j(it, "it");
                BaseDivViewExtensionsKt.m121400y(view, divBase, expressionResolver);
                BaseDivViewExtensionsKt.m121376m(view, BaseDivViewExtensionsKt.m121361e0(divBase.getWidth(), expressionResolver));
                BaseDivViewExtensionsKt.m121392u(view, this.m121524R(divBase.getWidth()), expressionResolver);
                BaseDivViewExtensionsKt.m121388s(view, this.m121523Q(divBase.getWidth()), expressionResolver);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121564b(obj);
                return Unit.f175455a;
            }
        });
    }

    /* JADX INFO: renamed from: P */
    private final void m121522P(View view) {
        Object tag = view.getTag(R.id.f131622i);
        view.removeOnLayoutChangeListener(tag instanceof View.OnLayoutChangeListener ? (View.OnLayoutChangeListener) tag : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q */
    public final DivWrapContentSize.ConstraintSize m121523Q(DivSize divSize) {
        DivWrapContentSize value;
        DivSize.WrapContent wrapContent = divSize instanceof DivSize.WrapContent ? (DivSize.WrapContent) divSize : null;
        if (wrapContent == null || (value = wrapContent.getValue()) == null) {
            return null;
        }
        return value.maxSize;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R */
    public final DivWrapContentSize.ConstraintSize m121524R(DivSize divSize) {
        DivWrapContentSize value;
        DivSize.WrapContent wrapContent = divSize instanceof DivSize.WrapContent ? (DivSize.WrapContent) divSize : null;
        if (wrapContent == null || (value = wrapContent.getValue()) == null) {
            return null;
        }
        return value.minSize;
    }

    /* JADX INFO: renamed from: S */
    private final void m121525S(Div2View divView, DisplayMetrics metrics, String variableName, DivLayoutProviderVariablesHolder variablesHolder, int start, int end, int oldStart, int oldEnd) {
        int i3;
        if (variableName == null || variableName.length() == 0 || (i3 = end - start) == oldEnd - oldStart) {
            return;
        }
        if (variablesHolder.m121788w(variableName)) {
            DivActionTypedUtilsKt.m120135c(divView, new Throwable("Size subscriber affects original view size. Relayout was prevented."));
        } else {
            divView.getLayoutSizes$div_release().put(variableName, Integer.valueOf(BaseDivViewExtensionsKt.m121373k0(Integer.valueOf(i3), metrics)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public final void m121535j(View view, String str, String str2) {
        if (str == null) {
            str = str2;
        } else if (str2 != null) {
            str = str + '\n' + str2;
        }
        view.setContentDescription(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public final void m121536k(View view, Div2View div2View, DivBase divBase, DivAccessibility.Mode mode) {
        this.divAccessibilityBinder.m121031c(view, div2View, mode, divBase);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public final void m121537l(View view, String str) {
        ViewCompat.m27897S0(view, str);
    }

    /* JADX INFO: renamed from: m */
    private final void m121538m(View view, DivBase divBase) {
        view.setFocusable(divBase.getFocus() != null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public final void m121539n(View view, Div2View div2View, DivBase divBase, ExpressionResolver expressionResolver, boolean z2) {
        int i3;
        DivTransitionHandler divTransitionHandler = div2View.getDivTransitionHandler();
        int i4 = WhenMappings.f132939a[((DivVisibility) divBase.getVisibility().mo124184c(expressionResolver)).ordinal()];
        if (i4 == 1) {
            i3 = 0;
        } else if (i4 == 2) {
            i3 = 4;
        } else {
            if (i4 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            i3 = 8;
        }
        if (i3 != 0) {
            view.clearAnimation();
        }
        int visibility = view.getVisibility();
        List transitionTriggers = divBase.getTransitionTriggers();
        Transition transitionM121095e = null;
        if (transitionTriggers == null || DivTransitionsKt.m121252g(transitionTriggers)) {
            DivTransitionHandler.ChangeType.Visibility visibilityM121237f = divTransitionHandler.m121237f(view);
            if (visibilityM121237f != null) {
                visibility = visibilityM121237f.getNew();
            }
            DivTransitionBuilder divTransitionBuilderMo120207b = div2View.getViewComponent().mo120207b();
            if ((visibility == 4 || visibility == 8) && i3 == 0) {
                transitionM121095e = divTransitionBuilderMo120207b.m121095e(divBase.getTransitionIn(), 1, expressionResolver);
            } else if ((i3 == 4 || i3 == 8) && visibility == 0 && !z2) {
                transitionM121095e = divTransitionBuilderMo120207b.m121095e(divBase.getTransitionOut(), 2, expressionResolver);
            } else if (visibilityM121237f != null) {
                TransitionManager.m41043d(div2View);
            }
            if (transitionM121095e != null) {
                transitionM121095e.mo41002c(view);
            }
        }
        if (transitionM121095e != null) {
            divTransitionHandler.m121238i(transitionM121095e, view, new DivTransitionHandler.ChangeType.Visibility(i3));
        } else {
            view.setVisibility(i3);
        }
        div2View.m121008v0();
    }

    /* JADX INFO: renamed from: o */
    private final void m121540o(View view, Div2View div2View, DivBase divBase, DivBase divBase2, ExpressionResolver expressionResolver, ExpressionSubscriber expressionSubscriber) {
        if (divBase.getAccessibility() == null) {
            if ((divBase2 != null ? divBase2.getAccessibility() : null) == null) {
                m121536k(view, div2View, divBase, null);
                this.divAccessibilityBinder.m121032d(view, divBase, DivAccessibility.Type.AUTO, expressionResolver);
                return;
            }
        }
        m121544s(view, divBase, divBase2, expressionResolver);
        m121541p(view, divBase, divBase2, expressionResolver, expressionSubscriber);
        m121542q(view, div2View, divBase, expressionResolver, expressionSubscriber);
        m121543r(view, divBase, divBase2, expressionResolver, expressionSubscriber);
    }

    /* JADX INFO: renamed from: p */
    private final void m121541p(final View view, final DivBase divBase, DivBase divBase2, final ExpressionResolver expressionResolver, ExpressionSubscriber expressionSubscriber) {
        Expression expression;
        Expression expression2;
        Expression expression3;
        Expression expression4;
        DivAccessibility accessibility;
        DivAccessibility accessibility2;
        DivAccessibility accessibility3 = divBase.getAccessibility();
        Disposable disposableMo124186f = null;
        if (ExpressionsKt.m124197a(accessibility3 != null ? accessibility3.description : null, (divBase2 == null || (accessibility2 = divBase2.getAccessibility()) == null) ? null : accessibility2.description)) {
            DivAccessibility accessibility4 = divBase.getAccessibility();
            if (ExpressionsKt.m124197a(accessibility4 != null ? accessibility4.hint : null, (divBase2 == null || (accessibility = divBase2.getAccessibility()) == null) ? null : accessibility.hint)) {
                return;
            }
        }
        DivAccessibility accessibility5 = divBase.getAccessibility();
        String str = (accessibility5 == null || (expression4 = accessibility5.description) == null) ? null : (String) expression4.mo124184c(expressionResolver);
        DivAccessibility accessibility6 = divBase.getAccessibility();
        m121535j(view, str, (accessibility6 == null || (expression3 = accessibility6.hint) == null) ? null : (String) expression3.mo124184c(expressionResolver));
        DivAccessibility accessibility7 = divBase.getAccessibility();
        if (ExpressionsKt.m124201e(accessibility7 != null ? accessibility7.description : null)) {
            DivAccessibility accessibility8 = divBase.getAccessibility();
            if (ExpressionsKt.m124201e(accessibility8 != null ? accessibility8.hint : null)) {
                return;
            }
        }
        Function1<Object, Unit> function1 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivBaseBinder$bindAccessibilityDescriptionAndHint$callback$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121555b(Object obj) {
                Expression expression5;
                Expression expression6;
                Intrinsics.m151744j(obj, "<anonymous parameter 0>");
                DivBaseBinder divBaseBinder = this.f132940g;
                View view2 = view;
                DivAccessibility accessibility9 = divBase.getAccessibility();
                String str2 = null;
                String str3 = (accessibility9 == null || (expression6 = accessibility9.description) == null) ? null : (String) expression6.mo124184c(expressionResolver);
                DivAccessibility accessibility10 = divBase.getAccessibility();
                if (accessibility10 != null && (expression5 = accessibility10.hint) != null) {
                    str2 = (String) expression5.mo124184c(expressionResolver);
                }
                divBaseBinder.m121535j(view2, str3, str2);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121555b(obj);
                return Unit.f175455a;
            }
        };
        DivAccessibility accessibility9 = divBase.getAccessibility();
        expressionSubscriber.mo120776c((accessibility9 == null || (expression2 = accessibility9.description) == null) ? null : expression2.mo124186f(expressionResolver, function1));
        DivAccessibility accessibility10 = divBase.getAccessibility();
        if (accessibility10 != null && (expression = accessibility10.hint) != null) {
            disposableMo124186f = expression.mo124186f(expressionResolver, function1);
        }
        expressionSubscriber.mo120776c(disposableMo124186f);
    }

    /* JADX INFO: renamed from: q */
    private final void m121542q(final View view, final Div2View div2View, final DivBase divBase, final ExpressionResolver expressionResolver, ExpressionSubscriber expressionSubscriber) {
        Expression expression;
        Expression expression2;
        DivAccessibility accessibility = divBase.getAccessibility();
        Disposable disposableMo124186f = null;
        m121536k(view, div2View, divBase, (accessibility == null || (expression2 = accessibility.com.ironsource.v8.a.s java.lang.String) == null) ? null : (DivAccessibility.Mode) expression2.mo124184c(expressionResolver));
        DivAccessibility accessibility2 = divBase.getAccessibility();
        if (ExpressionsKt.m124201e(accessibility2 != null ? accessibility2.com.ironsource.v8.a.s java.lang.String : null)) {
            return;
        }
        DivAccessibility accessibility3 = divBase.getAccessibility();
        if (accessibility3 != null && (expression = accessibility3.com.ironsource.v8.a.s java.lang.String) != null) {
            disposableMo124186f = expression.mo124186f(expressionResolver, new Function1<DivAccessibility.Mode, Unit>() { // from class: com.yandex.div.core.view2.divs.DivBaseBinder$bindAccessibilityMode$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m121556b(DivAccessibility.Mode mode) {
                    DivAccessibility.Type type;
                    Intrinsics.m151744j(mode, "mode");
                    this.f132944g.m121536k(view, div2View, divBase, mode);
                    DivAccessibility accessibility4 = divBase.getAccessibility();
                    if (accessibility4 == null || (type = accessibility4.type) == null) {
                        type = DivAccessibility.Type.AUTO;
                    }
                    if (type == DivAccessibility.Type.AUTO) {
                        this.f132944g.divAccessibilityBinder.m121032d(view, divBase, type, expressionResolver);
                    }
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m121556b((DivAccessibility.Mode) obj);
                    return Unit.f175455a;
                }
            });
        }
        expressionSubscriber.mo120776c(disposableMo124186f);
    }

    /* JADX INFO: renamed from: r */
    private final void m121543r(final View view, DivBase divBase, DivBase divBase2, ExpressionResolver expressionResolver, ExpressionSubscriber expressionSubscriber) {
        Expression expression;
        Expression expression2;
        DivAccessibility accessibility;
        DivAccessibility accessibility2 = divBase.getAccessibility();
        Disposable disposableMo124186f = null;
        if (ExpressionsKt.m124197a(accessibility2 != null ? accessibility2.stateDescription : null, (divBase2 == null || (accessibility = divBase2.getAccessibility()) == null) ? null : accessibility.stateDescription)) {
            return;
        }
        DivAccessibility accessibility3 = divBase.getAccessibility();
        m121537l(view, (accessibility3 == null || (expression2 = accessibility3.stateDescription) == null) ? null : (String) expression2.mo124184c(expressionResolver));
        DivAccessibility accessibility4 = divBase.getAccessibility();
        if (ExpressionsKt.m124201e(accessibility4 != null ? accessibility4.stateDescription : null)) {
            return;
        }
        DivAccessibility accessibility5 = divBase.getAccessibility();
        if (accessibility5 != null && (expression = accessibility5.stateDescription) != null) {
            disposableMo124186f = expression.mo124186f(expressionResolver, new Function1<String, Unit>() { // from class: com.yandex.div.core.view2.divs.DivBaseBinder$bindAccessibilityStateDescription$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((String) obj);
                    return Unit.f175455a;
                }

                public final void invoke(String stateDescription) {
                    Intrinsics.m151744j(stateDescription, "stateDescription");
                    this.f132949g.m121537l(view, stateDescription);
                }
            });
        }
        expressionSubscriber.mo120776c(disposableMo124186f);
    }

    /* JADX INFO: renamed from: s */
    private final void m121544s(View view, DivBase divBase, DivBase divBase2, ExpressionResolver expressionResolver) {
        DivAccessibility.Type type;
        if (divBase2 != null) {
            DivAccessibility accessibility = divBase.getAccessibility();
            DivAccessibility.Type type2 = accessibility != null ? accessibility.type : null;
            DivAccessibility accessibility2 = divBase2.getAccessibility();
            if (type2 == (accessibility2 != null ? accessibility2.type : null)) {
                return;
            }
        }
        DivAccessibilityBinder divAccessibilityBinder = this.divAccessibilityBinder;
        DivAccessibility accessibility3 = divBase.getAccessibility();
        if (accessibility3 == null || (type = accessibility3.type) == null) {
            type = DivAccessibility.Type.AUTO;
        }
        divAccessibilityBinder.m121032d(view, divBase, type, expressionResolver);
    }

    /* JADX INFO: renamed from: t */
    private final void m121545t(final View view, final DivBase divBase, DivBase divBase2, final ExpressionResolver expressionResolver, ExpressionSubscriber expressionSubscriber) {
        if (ExpressionsKt.m124197a(divBase.getAlignmentHorizontal(), divBase2 != null ? divBase2.getAlignmentHorizontal() : null)) {
            if (ExpressionsKt.m124197a(divBase.getAlignmentVertical(), divBase2 != null ? divBase2.getAlignmentVertical() : null)) {
                return;
            }
        }
        Expression alignmentHorizontal = divBase.getAlignmentHorizontal();
        DivAlignmentHorizontal divAlignmentHorizontal = alignmentHorizontal != null ? (DivAlignmentHorizontal) alignmentHorizontal.mo124184c(expressionResolver) : null;
        Expression alignmentVertical = divBase.getAlignmentVertical();
        BaseDivViewExtensionsKt.m121358d(view, divAlignmentHorizontal, alignmentVertical != null ? (DivAlignmentVertical) alignmentVertical.mo124184c(expressionResolver) : null);
        if (ExpressionsKt.m124201e(divBase.getAlignmentHorizontal()) && ExpressionsKt.m124201e(divBase.getAlignmentVertical())) {
            return;
        }
        Function1<Object, Unit> function1 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivBaseBinder$bindAlignment$callback$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121557b(Object obj) {
                Intrinsics.m151744j(obj, "<anonymous parameter 0>");
                View view2 = view;
                Expression alignmentHorizontal2 = divBase.getAlignmentHorizontal();
                DivAlignmentHorizontal divAlignmentHorizontal2 = alignmentHorizontal2 != null ? (DivAlignmentHorizontal) alignmentHorizontal2.mo124184c(expressionResolver) : null;
                Expression alignmentVertical2 = divBase.getAlignmentVertical();
                BaseDivViewExtensionsKt.m121358d(view2, divAlignmentHorizontal2, alignmentVertical2 != null ? (DivAlignmentVertical) alignmentVertical2.mo124184c(expressionResolver) : null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121557b(obj);
                return Unit.f175455a;
            }
        };
        Expression alignmentHorizontal2 = divBase.getAlignmentHorizontal();
        expressionSubscriber.mo120776c(alignmentHorizontal2 != null ? alignmentHorizontal2.mo124186f(expressionResolver, function1) : null);
        Expression alignmentVertical2 = divBase.getAlignmentVertical();
        expressionSubscriber.mo120776c(alignmentVertical2 != null ? alignmentVertical2.mo124186f(expressionResolver, function1) : null);
    }

    /* JADX INFO: renamed from: u */
    private final void m121546u(final View view, DivBase divBase, DivBase divBase2, ExpressionResolver expressionResolver, ExpressionSubscriber expressionSubscriber) {
        if (ExpressionsKt.m124197a(divBase.getAlpha(), divBase2 != null ? divBase2.getAlpha() : null)) {
            return;
        }
        BaseDivViewExtensionsKt.m121360e(view, ((Number) divBase.getAlpha().mo124184c(expressionResolver)).doubleValue());
        if (ExpressionsKt.m124199c(divBase.getAlpha())) {
            return;
        }
        expressionSubscriber.mo120776c(divBase.getAlpha().mo124186f(expressionResolver, new Function1<Double, Unit>() { // from class: com.yandex.div.core.view2.divs.DivBaseBinder$bindAlpha$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121558b(double d3) {
                BaseDivViewExtensionsKt.m121360e(view, d3);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121558b(((Number) obj).doubleValue());
                return Unit.f175455a;
            }
        }));
    }

    /* JADX INFO: renamed from: v */
    private final void m121547v(View view, BindingContext bindingContext, DivBase divBase, DivBase divBase2, ExpressionSubscriber expressionSubscriber, Drawable drawable) {
        DivFocus focus;
        DivBackgroundBinder divBackgroundBinder = this.divBackgroundBinder;
        List list = divBase.getIo.appmetrica.analytics.impl.G2.g java.lang.String();
        List list2 = divBase2 != null ? divBase2.getIo.appmetrica.analytics.impl.G2.g java.lang.String() : null;
        DivFocus focus2 = divBase.getFocus();
        divBackgroundBinder.m121483f(bindingContext, view, list, list2, focus2 != null ? focus2.io.appmetrica.analytics.impl.G2.g java.lang.String : null, (divBase2 == null || (focus = divBase2.getFocus()) == null) ? null : focus.io.appmetrica.analytics.impl.G2.g java.lang.String, expressionSubscriber, drawable);
    }

    /* JADX INFO: renamed from: w */
    static /* synthetic */ void m121548w(DivBaseBinder divBaseBinder, View view, BindingContext bindingContext, DivBase divBase, DivBase divBase2, ExpressionSubscriber expressionSubscriber, Drawable drawable, int i3, Object obj) {
        if ((i3 & 16) != 0) {
            drawable = null;
        }
        divBaseBinder.m121547v(view, bindingContext, divBase, divBase2, expressionSubscriber, drawable);
    }

    /* JADX INFO: renamed from: y */
    private final void m121549y(View view, BindingContext bindingContext, DivBase divBase) {
        DivFocusBinder divFocusBinder = this.divFocusBinder;
        DivFocus focus = divBase.getFocus();
        divFocusBinder.m121636d(view, bindingContext, focus != null ? focus.border : null, divBase.getBorder());
    }

    /* JADX INFO: renamed from: z */
    private final void m121550z(View view, BindingContext bindingContext, List list, List list2) {
        this.divFocusBinder.m121637e(view, bindingContext, list, list2);
    }

    /* JADX INFO: renamed from: C */
    public final void m121551C(Div2View divView, View target, String id) {
        Intrinsics.m151744j(divView, "divView");
        Intrinsics.m151744j(target, "target");
        BaseDivViewExtensionsKt.m121378n(target, id, id == null ? -1 : divView.getViewComponent().mo120212g().m121143a(id));
    }

    /* JADX INFO: renamed from: E */
    public final void m121552E(View target, DivBase newDiv, DivBase oldDiv, ExpressionResolver resolver, ExpressionSubscriber subscriber) {
        Intrinsics.m151744j(target, "target");
        Intrinsics.m151744j(newDiv, "newDiv");
        Intrinsics.m151744j(resolver, "resolver");
        Intrinsics.m151744j(subscriber, "subscriber");
        m121512D(target, newDiv, oldDiv, resolver, subscriber);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: M */
    public final void m121553M(BindingContext context, View view, DivBase div, DivBase oldDiv) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(div, "div");
        ExpressionResolver expressionResolver = context.getExpressionResolver();
        DivHolderView divHolderView = (DivHolderView) view;
        divHolderView.mo120777f();
        divHolderView.setDiv(div);
        divHolderView.setBindingContext(context);
        Div2View divView = context.getDivView();
        ExpressionSubscriber expressionSubscriberM120807a = ReleasablesKt.m120807a(view);
        if (Build.VERSION.SDK_INT >= 26) {
            view.setDefaultFocusHighlightEnabled(false);
        }
        m121511B(view, divView, div, oldDiv);
        m121512D(view, div, oldDiv, expressionResolver, expressionSubscriberM120807a);
        m121513F(view, divView, div, oldDiv, expressionResolver);
        m121540o(view, divView, div, oldDiv, expressionResolver, expressionSubscriberM120807a);
        m121546u(view, div, oldDiv, expressionResolver, expressionSubscriberM120807a);
        m121548w(this, view, context, div, oldDiv, expressionSubscriberM120807a, null, 16, null);
        m121549y(view, context, div);
        m121518K(view, div, oldDiv, expressionResolver, expressionSubscriberM120807a);
        m121517J(view, divView, div, oldDiv, expressionResolver, expressionSubscriberM120807a);
        DivFocus focus = div.getFocus();
        List list = focus != null ? focus.onFocus : null;
        DivFocus focus2 = div.getFocus();
        m121550z(view, context, list, focus2 != null ? focus2.onBlur : null);
        m121520N(view, divView, div, oldDiv, expressionResolver, expressionSubscriberM120807a);
        m121519L(view, div, oldDiv, expressionResolver, expressionSubscriberM120807a);
        List tooltips = div.getTooltips();
        if (tooltips != null) {
            this.tooltipController.m120691l(view, tooltips);
        }
        if (this.divAccessibilityBinder.getEnabled()) {
            return;
        }
        m121538m(view, div);
    }

    /* JADX INFO: renamed from: x */
    public final void m121554x(BindingContext context, View target, DivBase newDiv, DivBase oldDiv, ExpressionSubscriber subscriber, Drawable additionalLayer) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(target, "target");
        Intrinsics.m151744j(newDiv, "newDiv");
        Intrinsics.m151744j(subscriber, "subscriber");
        m121547v(target, context, newDiv, oldDiv, subscriber, additionalLayer);
        m121518K(target, newDiv, oldDiv, context.getExpressionResolver(), subscriber);
    }
}
