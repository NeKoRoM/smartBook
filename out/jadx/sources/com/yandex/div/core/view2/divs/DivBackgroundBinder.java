package com.yandex.div.core.view2.divs;

import android.R;
import android.graphics.Bitmap;
import android.graphics.Picture;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.PictureDrawable;
import android.graphics.drawable.StateListDrawable;
import android.net.Uri;
import android.util.DisplayMetrics;
import android.util.StateSet;
import android.view.View;
import androidx.compose.animation.core.AbstractC0556b;
import androidx.core.content.ContextCompat;
import com.json.C13832nb;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.core.DivIdLoggingImageDownloadCallback;
import com.yandex.div.core.dagger.DivScope;
import com.yandex.div.core.images.CachedBitmap;
import com.yandex.div.core.images.DivImageLoader;
import com.yandex.div.core.images.LoadReference;
import com.yandex.div.core.util.DivDataExtensionsKt;
import com.yandex.div.core.util.ExpressionSubscribersKt;
import com.yandex.div.core.util.ImageUtilsKt;
import com.yandex.div.core.view2.BindingContext;
import com.yandex.div.core.view2.Div2View;
import com.yandex.div.internal.Assert;
import com.yandex.div.internal.KAssert;
import com.yandex.div.internal.core.ExpressionSubscriber;
import com.yandex.div.internal.drawable.LinearGradientDrawable;
import com.yandex.div.internal.drawable.NinePatchDrawable;
import com.yandex.div.internal.drawable.RadialGradientDrawable;
import com.yandex.div.internal.drawable.ScalingDrawable;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div2.DivAlignmentHorizontal;
import com.yandex.div2.DivAlignmentVertical;
import com.yandex.div2.DivBackground;
import com.yandex.div2.DivFilter;
import com.yandex.div2.DivImageBackground;
import com.yandex.div2.DivImageScale;
import com.yandex.div2.DivRadialGradientCenter;
import com.yandex.div2.DivRadialGradientRadius;
import com.yandex.div2.DivRadialGradientRelativeRadius;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0011\u0018\u00002\u00020\u0001:\u0001RB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JQ\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0012¢\u0006\u0004\b\u0013\u0010\u0014J5\u0010\u0017\u001a\u00020\u0012*\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\n2\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0012¢\u0006\u0004\b\u0017\u0010\u0018Jo\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0012¢\u0006\u0004\b\u001b\u0010\u001cJC\u0010\u001e\u001a\u00020\u0012*\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\n2\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0012¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010!\u001a\u00020\u0012*\u00020\b2\b\u0010 \u001a\u0004\u0018\u00010\nH\u0012¢\u0006\u0004\b!\u0010\"JC\u0010(\u001a\u00020\u00122\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u0006\u0010%\u001a\u00020$2\u0006\u0010\u0011\u001a\u00020\u00102\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00120&H\u0012¢\u0006\u0004\b(\u0010)J7\u0010+\u001a\u0004\u0018\u00010\n*\n\u0012\u0004\u0012\u00020*\u0018\u00010\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\nH\u0012¢\u0006\u0004\b+\u0010,J#\u0010/\u001a\u00020**\u00020\r2\u0006\u0010.\u001a\u00020-2\u0006\u0010%\u001a\u00020$H\u0012¢\u0006\u0004\b/\u00100J\u001b\u00103\u001a\u000202*\u0002012\u0006\u0010%\u001a\u00020$H\u0012¢\u0006\u0004\b3\u00104J#\u00107\u001a\u000206*\u0002052\u0006\u0010.\u001a\u00020-2\u0006\u0010%\u001a\u00020$H\u0012¢\u0006\u0004\b7\u00108J#\u0010;\u001a\u00020:*\u0002092\u0006\u0010.\u001a\u00020-2\u0006\u0010%\u001a\u00020$H\u0012¢\u0006\u0004\b;\u0010<J\u001b\u0010?\u001a\u00020>*\u00020=2\u0006\u0010%\u001a\u00020$H\u0012¢\u0006\u0004\b?\u0010@Jw\u0010A\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u0006\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\bA\u0010BR\u0014\u0010\u0003\u001a\u00020\u00028\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\bC\u0010DR>\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010\f*\u00020\b2\u000e\u0010E\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010\f8R@RX\u0092\u000e¢\u0006\u0012\u0012\u0004\bJ\u0010K\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR>\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010\f*\u00020\b2\u000e\u0010E\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010\f8R@RX\u0092\u000e¢\u0006\u0012\u0012\u0004\bN\u0010K\u001a\u0004\bL\u0010G\"\u0004\bM\u0010IR,\u0010\u0015\u001a\u0004\u0018\u00010\n*\u00020\b2\b\u0010E\u001a\u0004\u0018\u00010\n8R@RX\u0092\u000e¢\u0006\f\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010\"¨\u0006S"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/DivBackgroundBinder;", "", "Lcom/yandex/div/core/images/DivImageLoader;", "imageLoader", "<init>", "(Lcom/yandex/div/core/images/DivImageLoader;)V", "Lcom/yandex/div/core/view2/BindingContext;", "context", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/graphics/drawable/Drawable;", "newAdditionalLayer", "", "Lcom/yandex/div2/DivBackground;", "newDefaultBackgroundList", "oldDefaultBackgroundList", "Lcom/yandex/div/internal/core/ExpressionSubscriber;", "subscriber", "", "g", "(Lcom/yandex/div/core/view2/BindingContext;Landroid/view/View;Landroid/graphics/drawable/Drawable;Ljava/util/List;Ljava/util/List;Lcom/yandex/div/internal/core/ExpressionSubscriber;)V", "additionalLayer", "defaultBackgroundList", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/view/View;Lcom/yandex/div/core/view2/BindingContext;Landroid/graphics/drawable/Drawable;Ljava/util/List;)V", "newFocusedBackgroundList", "oldFocusedBackgroundList", "h", "(Lcom/yandex/div/core/view2/BindingContext;Landroid/view/View;Landroid/graphics/drawable/Drawable;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/yandex/div/internal/core/ExpressionSubscriber;)V", "focusedBackgroundList", "e", "(Landroid/view/View;Lcom/yandex/div/core/view2/BindingContext;Landroid/graphics/drawable/Drawable;Ljava/util/List;Ljava/util/List;)V", "drawable", "u", "(Landroid/view/View;Landroid/graphics/drawable/Drawable;)V", "backgroundList", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", "Lkotlin/Function1;", "callback", "c", "(Ljava/util/List;Lcom/yandex/div/json/expressions/ExpressionResolver;Lcom/yandex/div/internal/core/ExpressionSubscriber;Lkotlin/jvm/functions/Function1;)V", "Lcom/yandex/div/core/view2/divs/DivBackgroundBinder$DivBackgroundState;", "t", "(Ljava/util/List;Lcom/yandex/div/core/view2/BindingContext;Landroid/view/View;Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;", "Landroid/util/DisplayMetrics;", "metrics", "s", "(Lcom/yandex/div2/DivBackground;Landroid/util/DisplayMetrics;Lcom/yandex/div/json/expressions/ExpressionResolver;)Lcom/yandex/div/core/view2/divs/DivBackgroundBinder$DivBackgroundState;", "Lcom/yandex/div2/DivImageBackground;", "", "l", "(Lcom/yandex/div2/DivImageBackground;Lcom/yandex/div/json/expressions/ExpressionResolver;)Z", "Lcom/yandex/div2/DivRadialGradientCenter;", "Lcom/yandex/div/core/view2/divs/DivBackgroundBinder$DivBackgroundState$RadialGradient$Center;", CampaignEx.JSON_KEY_AD_Q, "(Lcom/yandex/div2/DivRadialGradientCenter;Landroid/util/DisplayMetrics;Lcom/yandex/div/json/expressions/ExpressionResolver;)Lcom/yandex/div/core/view2/divs/DivBackgroundBinder$DivBackgroundState$RadialGradient$Center;", "Lcom/yandex/div2/DivRadialGradientRadius;", "Lcom/yandex/div/core/view2/divs/DivBackgroundBinder$DivBackgroundState$RadialGradient$Radius;", "r", "(Lcom/yandex/div2/DivRadialGradientRadius;Landroid/util/DisplayMetrics;Lcom/yandex/div/json/expressions/ExpressionResolver;)Lcom/yandex/div/core/view2/divs/DivBackgroundBinder$DivBackgroundState$RadialGradient$Radius;", "Lcom/yandex/div2/DivFilter;", "Lcom/yandex/div/core/view2/divs/DivBackgroundBinder$DivBackgroundState$Image$Filter;", TtmlNode.TAG_P, "(Lcom/yandex/div2/DivFilter;Lcom/yandex/div/json/expressions/ExpressionResolver;)Lcom/yandex/div/core/view2/divs/DivBackgroundBinder$DivBackgroundState$Image$Filter;", "f", "(Lcom/yandex/div/core/view2/BindingContext;Landroid/view/View;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/yandex/div/internal/core/ExpressionSubscriber;Landroid/graphics/drawable/Drawable;)V", "a", "Lcom/yandex/div/core/images/DivImageLoader;", "value", "j", "(Landroid/view/View;)Ljava/util/List;", C13832nb.f102296q, "(Landroid/view/View;Ljava/util/List;)V", "getDefaultBackgroundList$annotations", "(Landroid/view/View;)V", CampaignEx.JSON_KEY_AD_K, "o", "getFocusedBackgroundList$annotations", "i", "(Landroid/view/View;)Landroid/graphics/drawable/Drawable;", "m", "DivBackgroundState", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@DivScope
@SourceDebugExtension
public class DivBackgroundBinder {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final DivImageLoader imageLoader;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0005\r\u000e\u000f\u0010\u0011B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\f\u0082\u0001\u0005\u0012\u0013\u0014\u0015\u0016¨\u0006\u0017"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/DivBackgroundBinder$DivBackgroundState;", "", "<init>", "()V", "Lcom/yandex/div/core/view2/BindingContext;", "context", "Landroid/view/View;", "target", "Lcom/yandex/div/core/images/DivImageLoader;", "imageLoader", "Landroid/graphics/drawable/Drawable;", "a", "(Lcom/yandex/div/core/view2/BindingContext;Landroid/view/View;Lcom/yandex/div/core/images/DivImageLoader;)Landroid/graphics/drawable/Drawable;", "Image", "LinearGradient", "NinePatch", "RadialGradient", "Solid", "Lcom/yandex/div/core/view2/divs/DivBackgroundBinder$DivBackgroundState$Image;", "Lcom/yandex/div/core/view2/divs/DivBackgroundBinder$DivBackgroundState$LinearGradient;", "Lcom/yandex/div/core/view2/divs/DivBackgroundBinder$DivBackgroundState$NinePatch;", "Lcom/yandex/div/core/view2/divs/DivBackgroundBinder$DivBackgroundState$RadialGradient;", "Lcom/yandex/div/core/view2/divs/DivBackgroundBinder$DivBackgroundState$Solid;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    static abstract class DivBackgroundState {

        /* JADX INFO: loaded from: classes9.dex */
        @Metadata(m150670d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001f\b\u0086\b\u0018\u00002\u00020\u0001:\u0001ABO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\u0006\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\n2\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b2\u00104R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u001f\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b.\u0010?R\u0017\u0010\u0011\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b@\u00106\u001a\u0004\b5\u00108¨\u0006B"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/DivBackgroundBinder$DivBackgroundState$Image;", "Lcom/yandex/div/core/view2/divs/DivBackgroundBinder$DivBackgroundState;", "", "alpha", "Lcom/yandex/div2/DivAlignmentHorizontal;", "contentAlignmentHorizontal", "Lcom/yandex/div2/DivAlignmentVertical;", "contentAlignmentVertical", "Landroid/net/Uri;", "imageUrl", "", "preloadRequired", "Lcom/yandex/div2/DivImageScale;", "scale", "", "Lcom/yandex/div/core/view2/divs/DivBackgroundBinder$DivBackgroundState$Image$Filter;", "filters", "isVectorCompatible", "<init>", "(DLcom/yandex/div2/DivAlignmentHorizontal;Lcom/yandex/div2/DivAlignmentVertical;Landroid/net/Uri;ZLcom/yandex/div2/DivImageScale;Ljava/util/List;Z)V", "Lcom/yandex/div/core/view2/BindingContext;", "context", "Landroid/view/View;", "target", "Lcom/yandex/div/core/images/DivImageLoader;", "imageLoader", "Landroid/graphics/drawable/Drawable;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/yandex/div/core/view2/BindingContext;Landroid/view/View;Lcom/yandex/div/core/images/DivImageLoader;)Landroid/graphics/drawable/Drawable;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "D", "getAlpha", "()D", "Lcom/yandex/div2/DivAlignmentHorizontal;", "getContentAlignmentHorizontal", "()Lcom/yandex/div2/DivAlignmentHorizontal;", "c", "Lcom/yandex/div2/DivAlignmentVertical;", "getContentAlignmentVertical", "()Lcom/yandex/div2/DivAlignmentVertical;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroid/net/Uri;", "()Landroid/net/Uri;", "e", "Z", "getPreloadRequired", "()Z", "f", "Lcom/yandex/div2/DivImageScale;", "getScale", "()Lcom/yandex/div2/DivImageScale;", "g", "Ljava/util/List;", "()Ljava/util/List;", "h", "Filter", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
        public static final /* data */ class Image extends DivBackgroundState {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            private final double alpha;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            private final DivAlignmentHorizontal contentAlignmentHorizontal;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
            private final DivAlignmentVertical contentAlignmentVertical;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
            private final Uri imageUrl;

            /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
            private final boolean preloadRequired;

            /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
            private final DivImageScale scale;

            /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
            private final List filters;

            /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
            private final boolean isVectorCompatible;

            /* JADX INFO: loaded from: classes7.dex */
            @Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0001\u0002\t\n¨\u0006\u000b"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/DivBackgroundBinder$DivBackgroundState$Image$Filter;", "", "<init>", "()V", "Lcom/yandex/div2/DivFilter;", "a", "()Lcom/yandex/div2/DivFilter;", "Blur", "RtlMirror", "Lcom/yandex/div/core/view2/divs/DivBackgroundBinder$DivBackgroundState$Image$Filter$Blur;", "Lcom/yandex/div/core/view2/divs/DivBackgroundBinder$DivBackgroundState$Image$Filter$RtlMirror;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
            public static abstract class Filter {

                /* JADX INFO: loaded from: classes11.dex */
                @Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/DivBackgroundBinder$DivBackgroundState$Image$Filter$Blur;", "Lcom/yandex/div/core/view2/divs/DivBackgroundBinder$DivBackgroundState$Image$Filter;", "", "radius", "Lcom/yandex/div2/DivFilter$Blur;", TtmlNode.TAG_DIV, "<init>", "(ILcom/yandex/div2/DivFilter$Blur;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "getRadius", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div2/DivFilter$Blur;", "()Lcom/yandex/div2/DivFilter$Blur;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
                public static final /* data */ class Blur extends Filter {

                    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
                    private final int radius;

                    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
                    private final DivFilter.Blur div;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public Blur(int i3, DivFilter.Blur div) {
                        super(null);
                        Intrinsics.m151744j(div, "div");
                        this.radius = i3;
                        this.div = div;
                    }

                    /* JADX INFO: renamed from: b, reason: from getter */
                    public final DivFilter.Blur getDiv() {
                        return this.div;
                    }

                    public boolean equals(Object other) {
                        if (this == other) {
                            return true;
                        }
                        if (!(other instanceof Blur)) {
                            return false;
                        }
                        Blur blur = (Blur) other;
                        return this.radius == blur.radius && Intrinsics.m151739e(this.div, blur.div);
                    }

                    public int hashCode() {
                        return (this.radius * 31) + this.div.hashCode();
                    }

                    public String toString() {
                        return "Blur(radius=" + this.radius + ", div=" + this.div + ')';
                    }
                }

                /* JADX INFO: loaded from: classes.dex */
                @Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/DivBackgroundBinder$DivBackgroundState$Image$Filter$RtlMirror;", "Lcom/yandex/div/core/view2/divs/DivBackgroundBinder$DivBackgroundState$Image$Filter;", "Lcom/yandex/div2/DivFilter$RtlMirror;", TtmlNode.TAG_DIV, "<init>", "(Lcom/yandex/div2/DivFilter$RtlMirror;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/yandex/div2/DivFilter$RtlMirror;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/yandex/div2/DivFilter$RtlMirror;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
                public static final /* data */ class RtlMirror extends Filter {

                    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
                    private final DivFilter.RtlMirror div;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public RtlMirror(DivFilter.RtlMirror div) {
                        super(null);
                        Intrinsics.m151744j(div, "div");
                        this.div = div;
                    }

                    /* JADX INFO: renamed from: b, reason: from getter */
                    public final DivFilter.RtlMirror getDiv() {
                        return this.div;
                    }

                    public boolean equals(Object other) {
                        if (this == other) {
                            return true;
                        }
                        return (other instanceof RtlMirror) && Intrinsics.m151739e(this.div, ((RtlMirror) other).div);
                    }

                    public int hashCode() {
                        return this.div.hashCode();
                    }

                    public String toString() {
                        return "RtlMirror(div=" + this.div + ')';
                    }
                }

                private Filter() {
                }

                public /* synthetic */ Filter(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                /* JADX INFO: renamed from: a */
                public final DivFilter m121489a() {
                    if (this instanceof Blur) {
                        return ((Blur) this).getDiv();
                    }
                    if (this instanceof RtlMirror) {
                        return ((RtlMirror) this).getDiv();
                    }
                    throw new NoWhenBranchMatchedException();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Image(double d3, DivAlignmentHorizontal contentAlignmentHorizontal, DivAlignmentVertical contentAlignmentVertical, Uri imageUrl, boolean z2, DivImageScale scale, List list, boolean z3) {
                super(null);
                Intrinsics.m151744j(contentAlignmentHorizontal, "contentAlignmentHorizontal");
                Intrinsics.m151744j(contentAlignmentVertical, "contentAlignmentVertical");
                Intrinsics.m151744j(imageUrl, "imageUrl");
                Intrinsics.m151744j(scale, "scale");
                this.alpha = d3;
                this.contentAlignmentHorizontal = contentAlignmentHorizontal;
                this.contentAlignmentVertical = contentAlignmentVertical;
                this.imageUrl = imageUrl;
                this.preloadRequired = z2;
                this.scale = scale;
                this.filters = list;
                this.isVectorCompatible = z3;
            }

            /* JADX INFO: renamed from: b */
            public final Drawable m121485b(final BindingContext context, final View target, DivImageLoader imageLoader) {
                Intrinsics.m151744j(context, "context");
                Intrinsics.m151744j(target, "target");
                Intrinsics.m151744j(imageLoader, "imageLoader");
                final ScalingDrawable scalingDrawable = new ScalingDrawable();
                scalingDrawable.setAlpha((int) (this.alpha * ((double) 255)));
                scalingDrawable.m123338e(BaseDivViewExtensionsKt.m121328I0(this.scale));
                scalingDrawable.m123335b(BaseDivViewExtensionsKt.m121399x0(this.contentAlignmentHorizontal));
                scalingDrawable.m123336c(BaseDivViewExtensionsKt.m121330J0(this.contentAlignmentVertical));
                String string = this.imageUrl.toString();
                Intrinsics.m151743i(string, "imageUrl.toString()");
                final Div2View divView = context.getDivView();
                LoadReference loadReferenceLoadImage = imageLoader.loadImage(string, new DivIdLoggingImageDownloadCallback(divView) { // from class: com.yandex.div.core.view2.divs.DivBackgroundBinder$DivBackgroundState$Image$getDivImageBackground$loadReference$1
                    @Override // com.yandex.div.core.images.DivImageDownloadCallback
                    /* JADX INFO: renamed from: b */
                    public void mo120049b(PictureDrawable pictureDrawable) {
                        Intrinsics.m151744j(pictureDrawable, "pictureDrawable");
                        if (!this.getIsVectorCompatible()) {
                            mo120050c(ImageUtilsKt.m120806b(pictureDrawable, this.getImageUrl(), null, 2, null));
                            return;
                        }
                        ScalingDrawable scalingDrawable2 = scalingDrawable;
                        Picture picture = pictureDrawable.getPicture();
                        Intrinsics.m151743i(picture, "pictureDrawable.picture");
                        scalingDrawable2.m123339f(picture);
                    }

                    @Override // com.yandex.div.core.images.DivImageDownloadCallback
                    /* JADX INFO: renamed from: c */
                    public void mo120050c(CachedBitmap cachedBitmap) {
                        ArrayList arrayList;
                        Intrinsics.m151744j(cachedBitmap, "cachedBitmap");
                        View view = target;
                        BindingContext bindingContext = context;
                        Bitmap bitmapM120518a = cachedBitmap.m120518a();
                        Intrinsics.m151743i(bitmapM120518a, "cachedBitmap.bitmap");
                        List filters = this.getFilters();
                        if (filters != null) {
                            List list = filters;
                            arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                arrayList.add(((DivBackgroundBinder.DivBackgroundState.Image.Filter) it.next()).m121489a());
                            }
                        } else {
                            arrayList = null;
                        }
                        final ScalingDrawable scalingDrawable2 = scalingDrawable;
                        BaseDivViewExtensionsKt.m121366h(view, bindingContext, bitmapM120518a, arrayList, new Function1<Bitmap, Unit>() { // from class: com.yandex.div.core.view2.divs.DivBackgroundBinder$DivBackgroundState$Image$getDivImageBackground$loadReference$1$onSuccess$2
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m121492b(Bitmap it2) {
                                Intrinsics.m151744j(it2, "it");
                                scalingDrawable2.m123337d(it2);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m121492b((Bitmap) obj);
                                return Unit.f175455a;
                            }
                        });
                    }
                });
                Intrinsics.m151743i(loadReferenceLoadImage, "fun getDivImageBackgroun…aleDrawable\n            }");
                context.getDivView().m120986C(loadReferenceLoadImage, target);
                return scalingDrawable;
            }

            /* JADX INFO: renamed from: c, reason: from getter */
            public final List getFilters() {
                return this.filters;
            }

            /* JADX INFO: renamed from: d, reason: from getter */
            public final Uri getImageUrl() {
                return this.imageUrl;
            }

            /* JADX INFO: renamed from: e, reason: from getter */
            public final boolean getIsVectorCompatible() {
                return this.isVectorCompatible;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Image)) {
                    return false;
                }
                Image image = (Image) other;
                return Double.compare(this.alpha, image.alpha) == 0 && this.contentAlignmentHorizontal == image.contentAlignmentHorizontal && this.contentAlignmentVertical == image.contentAlignmentVertical && Intrinsics.m151739e(this.imageUrl, image.imageUrl) && this.preloadRequired == image.preloadRequired && this.scale == image.scale && Intrinsics.m151739e(this.filters, image.filters) && this.isVectorCompatible == image.isVectorCompatible;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v15, types: [int] */
            /* JADX WARN: Type inference failed for: r0v9, types: [int] */
            /* JADX WARN: Type inference failed for: r1v15 */
            /* JADX WARN: Type inference failed for: r1v16 */
            /* JADX WARN: Type inference failed for: r1v7, types: [int] */
            /* JADX WARN: Type inference failed for: r2v0 */
            /* JADX WARN: Type inference failed for: r2v1, types: [int] */
            /* JADX WARN: Type inference failed for: r2v2 */
            public int hashCode() {
                int iM3754a = ((((((AbstractC0556b.m3754a(this.alpha) * 31) + this.contentAlignmentHorizontal.hashCode()) * 31) + this.contentAlignmentVertical.hashCode()) * 31) + this.imageUrl.hashCode()) * 31;
                boolean z2 = this.preloadRequired;
                ?? r2 = z2;
                if (z2) {
                    r2 = 1;
                }
                int iHashCode = (((iM3754a + r2) * 31) + this.scale.hashCode()) * 31;
                List list = this.filters;
                int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
                boolean z3 = this.isVectorCompatible;
                return iHashCode2 + (z3 ? 1 : z3);
            }

            public String toString() {
                return "Image(alpha=" + this.alpha + ", contentAlignmentHorizontal=" + this.contentAlignmentHorizontal + ", contentAlignmentVertical=" + this.contentAlignmentVertical + ", imageUrl=" + this.imageUrl + ", preloadRequired=" + this.preloadRequired + ", scale=" + this.scale + ", filters=" + this.filters + ", isVectorCompatible=" + this.isVectorCompatible + ')';
            }
        }

        /* JADX INFO: loaded from: classes13.dex */
        @Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\fR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/DivBackgroundBinder$DivBackgroundState$LinearGradient;", "Lcom/yandex/div/core/view2/divs/DivBackgroundBinder$DivBackgroundState;", "", "angle", "", "colors", "<init>", "(ILjava/util/List;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/List;", "c", "()Ljava/util/List;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
        public static final /* data */ class LinearGradient extends DivBackgroundState {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            private final int angle;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            private final List colors;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LinearGradient(int i3, List colors) {
                super(null);
                Intrinsics.m151744j(colors, "colors");
                this.angle = i3;
                this.colors = colors;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final int getAngle() {
                return this.angle;
            }

            /* JADX INFO: renamed from: c, reason: from getter */
            public final List getColors() {
                return this.colors;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof LinearGradient)) {
                    return false;
                }
                LinearGradient linearGradient = (LinearGradient) other;
                return this.angle == linearGradient.angle && Intrinsics.m151739e(this.colors, linearGradient.colors);
            }

            public int hashCode() {
                return (this.angle * 31) + this.colors.hashCode();
            }

            public String toString() {
                return "LinearGradient(angle=" + this.angle + ", colors=" + this.colors + ')';
            }
        }

        /* JADX INFO: loaded from: classes11.dex */
        @Metadata(m150670d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\"¨\u0006#"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/DivBackgroundBinder$DivBackgroundState$NinePatch;", "Lcom/yandex/div/core/view2/divs/DivBackgroundBinder$DivBackgroundState;", "Landroid/net/Uri;", "imageUrl", "Landroid/graphics/Rect;", "insets", "<init>", "(Landroid/net/Uri;Landroid/graphics/Rect;)V", "Lcom/yandex/div/core/view2/Div2View;", "divView", "Landroid/view/View;", "target", "Lcom/yandex/div/core/images/DivImageLoader;", "imageLoader", "Landroid/graphics/drawable/Drawable;", "c", "(Lcom/yandex/div/core/view2/Div2View;Landroid/view/View;Lcom/yandex/div/core/images/DivImageLoader;)Landroid/graphics/drawable/Drawable;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Landroid/net/Uri;", "getImageUrl", "()Landroid/net/Uri;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroid/graphics/Rect;", "()Landroid/graphics/Rect;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
        public static final /* data */ class NinePatch extends DivBackgroundState {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            private final Uri imageUrl;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            private final Rect insets;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public NinePatch(Uri imageUrl, Rect insets) {
                super(null);
                Intrinsics.m151744j(imageUrl, "imageUrl");
                Intrinsics.m151744j(insets, "insets");
                this.imageUrl = imageUrl;
                this.insets = insets;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final Rect getInsets() {
                return this.insets;
            }

            /* JADX INFO: renamed from: c */
            public final Drawable m121496c(final Div2View divView, View target, DivImageLoader imageLoader) {
                Intrinsics.m151744j(divView, "divView");
                Intrinsics.m151744j(target, "target");
                Intrinsics.m151744j(imageLoader, "imageLoader");
                final NinePatchDrawable ninePatchDrawable = new NinePatchDrawable();
                String string = this.imageUrl.toString();
                Intrinsics.m151743i(string, "imageUrl.toString()");
                LoadReference loadReferenceLoadImage = imageLoader.loadImage(string, new DivIdLoggingImageDownloadCallback(divView) { // from class: com.yandex.div.core.view2.divs.DivBackgroundBinder$DivBackgroundState$NinePatch$getNinePatchDrawable$loadReference$1
                    @Override // com.yandex.div.core.images.DivImageDownloadCallback
                    /* JADX INFO: renamed from: c */
                    public void mo120050c(CachedBitmap cachedBitmap) {
                        Intrinsics.m151744j(cachedBitmap, "cachedBitmap");
                        NinePatchDrawable ninePatchDrawable2 = ninePatchDrawable;
                        DivBackgroundBinder.DivBackgroundState.NinePatch ninePatch = this;
                        ninePatchDrawable2.m123305d(ninePatch.getInsets().bottom);
                        ninePatchDrawable2.m123306e(ninePatch.getInsets().left);
                        ninePatchDrawable2.m123307f(ninePatch.getInsets().right);
                        ninePatchDrawable2.m123308g(ninePatch.getInsets().top);
                        ninePatchDrawable2.m123304c(cachedBitmap.m120518a());
                    }
                });
                Intrinsics.m151743i(loadReferenceLoadImage, "fun getNinePatchDrawable…tchDrawable\n            }");
                divView.m120986C(loadReferenceLoadImage, target);
                return ninePatchDrawable;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof NinePatch)) {
                    return false;
                }
                NinePatch ninePatch = (NinePatch) other;
                return Intrinsics.m151739e(this.imageUrl, ninePatch.imageUrl) && Intrinsics.m151739e(this.insets, ninePatch.insets);
            }

            public int hashCode() {
                return (this.imageUrl.hashCode() * 31) + this.insets.hashCode();
            }

            public String toString() {
                return "NinePatch(imageUrl=" + this.imageUrl + ", insets=" + this.insets + ')';
            }
        }

        /* JADX INFO: loaded from: classes2.dex */
        @Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001:\u0002!\"B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006#"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/DivBackgroundBinder$DivBackgroundState$RadialGradient;", "Lcom/yandex/div/core/view2/divs/DivBackgroundBinder$DivBackgroundState;", "Lcom/yandex/div/core/view2/divs/DivBackgroundBinder$DivBackgroundState$RadialGradient$Center;", "centerX", "centerY", "", "", "colors", "Lcom/yandex/div/core/view2/divs/DivBackgroundBinder$DivBackgroundState$RadialGradient$Radius;", "radius", "<init>", "(Lcom/yandex/div/core/view2/divs/DivBackgroundBinder$DivBackgroundState$RadialGradient$Center;Lcom/yandex/div/core/view2/divs/DivBackgroundBinder$DivBackgroundState$RadialGradient$Center;Ljava/util/List;Lcom/yandex/div/core/view2/divs/DivBackgroundBinder$DivBackgroundState$RadialGradient$Radius;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/yandex/div/core/view2/divs/DivBackgroundBinder$DivBackgroundState$RadialGradient$Center;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/yandex/div/core/view2/divs/DivBackgroundBinder$DivBackgroundState$RadialGradient$Center;", "c", "Ljava/util/List;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/util/List;", "Lcom/yandex/div/core/view2/divs/DivBackgroundBinder$DivBackgroundState$RadialGradient$Radius;", "e", "()Lcom/yandex/div/core/view2/divs/DivBackgroundBinder$DivBackgroundState$RadialGradient$Radius;", "Center", "Radius", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
        public static final /* data */ class RadialGradient extends DivBackgroundState {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            private final Center centerX;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            private final Center centerY;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
            private final List colors;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
            private final Radius radius;

            /* JADX INFO: loaded from: classes.dex */
            @Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0001\u0002\t\n¨\u0006\u000b"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/DivBackgroundBinder$DivBackgroundState$RadialGradient$Center;", "", "<init>", "()V", "Lcom/yandex/div/internal/drawable/RadialGradientDrawable$Center;", "a", "()Lcom/yandex/div/internal/drawable/RadialGradientDrawable$Center;", "Fixed", "Relative", "Lcom/yandex/div/core/view2/divs/DivBackgroundBinder$DivBackgroundState$RadialGradient$Center$Fixed;", "Lcom/yandex/div/core/view2/divs/DivBackgroundBinder$DivBackgroundState$RadialGradient$Center$Relative;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
            public static abstract class Center {

                /* JADX INFO: loaded from: classes3.dex */
                @Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/DivBackgroundBinder$DivBackgroundState$RadialGradient$Center$Fixed;", "Lcom/yandex/div/core/view2/divs/DivBackgroundBinder$DivBackgroundState$RadialGradient$Center;", "", "valuePx", "<init>", "(F)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "F", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()F", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
                public static final /* data */ class Fixed extends Center {

                    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
                    private final float valuePx;

                    public Fixed(float f3) {
                        super(null);
                        this.valuePx = f3;
                    }

                    /* JADX INFO: renamed from: b, reason: from getter */
                    public final float getValuePx() {
                        return this.valuePx;
                    }

                    public boolean equals(Object other) {
                        if (this == other) {
                            return true;
                        }
                        return (other instanceof Fixed) && Float.compare(this.valuePx, ((Fixed) other).valuePx) == 0;
                    }

                    public int hashCode() {
                        return Float.floatToIntBits(this.valuePx);
                    }

                    public String toString() {
                        return "Fixed(valuePx=" + this.valuePx + ')';
                    }
                }

                /* JADX INFO: loaded from: classes2.dex */
                @Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/DivBackgroundBinder$DivBackgroundState$RadialGradient$Center$Relative;", "Lcom/yandex/div/core/view2/divs/DivBackgroundBinder$DivBackgroundState$RadialGradient$Center;", "", "value", "<init>", "(F)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "F", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()F", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
                public static final /* data */ class Relative extends Center {

                    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
                    private final float value;

                    public Relative(float f3) {
                        super(null);
                        this.value = f3;
                    }

                    /* JADX INFO: renamed from: b, reason: from getter */
                    public final float getValue() {
                        return this.value;
                    }

                    public boolean equals(Object other) {
                        if (this == other) {
                            return true;
                        }
                        return (other instanceof Relative) && Float.compare(this.value, ((Relative) other).value) == 0;
                    }

                    public int hashCode() {
                        return Float.floatToIntBits(this.value);
                    }

                    public String toString() {
                        return "Relative(value=" + this.value + ')';
                    }
                }

                private Center() {
                }

                public /* synthetic */ Center(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                /* JADX INFO: renamed from: a */
                public final RadialGradientDrawable.Center m121501a() {
                    if (this instanceof Fixed) {
                        return new RadialGradientDrawable.Center.Fixed(((Fixed) this).getValuePx());
                    }
                    if (this instanceof Relative) {
                        return new RadialGradientDrawable.Center.Relative(((Relative) this).getValue());
                    }
                    throw new NoWhenBranchMatchedException();
                }
            }

            /* JADX INFO: loaded from: classes5.dex */
            @Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0001\u0002\t\n¨\u0006\u000b"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/DivBackgroundBinder$DivBackgroundState$RadialGradient$Radius;", "", "<init>", "()V", "Lcom/yandex/div/internal/drawable/RadialGradientDrawable$Radius;", "a", "()Lcom/yandex/div/internal/drawable/RadialGradientDrawable$Radius;", "Fixed", "Relative", "Lcom/yandex/div/core/view2/divs/DivBackgroundBinder$DivBackgroundState$RadialGradient$Radius$Fixed;", "Lcom/yandex/div/core/view2/divs/DivBackgroundBinder$DivBackgroundState$RadialGradient$Radius$Relative;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
            public static abstract class Radius {

                /* JADX INFO: loaded from: classes13.dex */
                @Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/DivBackgroundBinder$DivBackgroundState$RadialGradient$Radius$Fixed;", "Lcom/yandex/div/core/view2/divs/DivBackgroundBinder$DivBackgroundState$RadialGradient$Radius;", "", "valuePx", "<init>", "(F)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "F", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()F", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
                public static final /* data */ class Fixed extends Radius {

                    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
                    private final float valuePx;

                    public Fixed(float f3) {
                        super(null);
                        this.valuePx = f3;
                    }

                    /* JADX INFO: renamed from: b, reason: from getter */
                    public final float getValuePx() {
                        return this.valuePx;
                    }

                    public boolean equals(Object other) {
                        if (this == other) {
                            return true;
                        }
                        return (other instanceof Fixed) && Float.compare(this.valuePx, ((Fixed) other).valuePx) == 0;
                    }

                    public int hashCode() {
                        return Float.floatToIntBits(this.valuePx);
                    }

                    public String toString() {
                        return "Fixed(valuePx=" + this.valuePx + ')';
                    }
                }

                /* JADX INFO: loaded from: classes.dex */
                @Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/DivBackgroundBinder$DivBackgroundState$RadialGradient$Radius$Relative;", "Lcom/yandex/div/core/view2/divs/DivBackgroundBinder$DivBackgroundState$RadialGradient$Radius;", "Lcom/yandex/div2/DivRadialGradientRelativeRadius$Value;", "value", "<init>", "(Lcom/yandex/div2/DivRadialGradientRelativeRadius$Value;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/yandex/div2/DivRadialGradientRelativeRadius$Value;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/yandex/div2/DivRadialGradientRelativeRadius$Value;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
                public static final /* data */ class Relative extends Radius {

                    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
                    private final DivRadialGradientRelativeRadius.Value value;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public Relative(DivRadialGradientRelativeRadius.Value value) {
                        super(null);
                        Intrinsics.m151744j(value, "value");
                        this.value = value;
                    }

                    /* JADX INFO: renamed from: b, reason: from getter */
                    public final DivRadialGradientRelativeRadius.Value getValue() {
                        return this.value;
                    }

                    public boolean equals(Object other) {
                        if (this == other) {
                            return true;
                        }
                        return (other instanceof Relative) && this.value == ((Relative) other).value;
                    }

                    public int hashCode() {
                        return this.value.hashCode();
                    }

                    public String toString() {
                        return "Relative(value=" + this.value + ')';
                    }
                }

                /* JADX INFO: loaded from: classes3.dex */
                @Metadata(m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
                public /* synthetic */ class WhenMappings {

                    /* JADX INFO: renamed from: a */
                    public static final /* synthetic */ int[] f132922a;

                    static {
                        int[] iArr = new int[DivRadialGradientRelativeRadius.Value.values().length];
                        try {
                            iArr[DivRadialGradientRelativeRadius.Value.FARTHEST_CORNER.ordinal()] = 1;
                        } catch (NoSuchFieldError unused) {
                        }
                        try {
                            iArr[DivRadialGradientRelativeRadius.Value.NEAREST_CORNER.ordinal()] = 2;
                        } catch (NoSuchFieldError unused2) {
                        }
                        try {
                            iArr[DivRadialGradientRelativeRadius.Value.FARTHEST_SIDE.ordinal()] = 3;
                        } catch (NoSuchFieldError unused3) {
                        }
                        try {
                            iArr[DivRadialGradientRelativeRadius.Value.NEAREST_SIDE.ordinal()] = 4;
                        } catch (NoSuchFieldError unused4) {
                        }
                        f132922a = iArr;
                    }
                }

                private Radius() {
                }

                public /* synthetic */ Radius(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                /* JADX INFO: renamed from: a */
                public final RadialGradientDrawable.Radius m121504a() {
                    RadialGradientDrawable.Radius.Relative.Type type;
                    if (this instanceof Fixed) {
                        return new RadialGradientDrawable.Radius.Fixed(((Fixed) this).getValuePx());
                    }
                    if (!(this instanceof Relative)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    int i3 = WhenMappings.f132922a[((Relative) this).getValue().ordinal()];
                    if (i3 == 1) {
                        type = RadialGradientDrawable.Radius.Relative.Type.FARTHEST_CORNER;
                    } else if (i3 == 2) {
                        type = RadialGradientDrawable.Radius.Relative.Type.NEAREST_CORNER;
                    } else if (i3 == 3) {
                        type = RadialGradientDrawable.Radius.Relative.Type.FARTHEST_SIDE;
                    } else {
                        if (i3 != 4) {
                            throw new NoWhenBranchMatchedException();
                        }
                        type = RadialGradientDrawable.Radius.Relative.Type.NEAREST_SIDE;
                    }
                    return new RadialGradientDrawable.Radius.Relative(type);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RadialGradient(Center centerX, Center centerY, List colors, Radius radius) {
                super(null);
                Intrinsics.m151744j(centerX, "centerX");
                Intrinsics.m151744j(centerY, "centerY");
                Intrinsics.m151744j(colors, "colors");
                Intrinsics.m151744j(radius, "radius");
                this.centerX = centerX;
                this.centerY = centerY;
                this.colors = colors;
                this.radius = radius;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final Center getCenterX() {
                return this.centerX;
            }

            /* JADX INFO: renamed from: c, reason: from getter */
            public final Center getCenterY() {
                return this.centerY;
            }

            /* JADX INFO: renamed from: d, reason: from getter */
            public final List getColors() {
                return this.colors;
            }

            /* JADX INFO: renamed from: e, reason: from getter */
            public final Radius getRadius() {
                return this.radius;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof RadialGradient)) {
                    return false;
                }
                RadialGradient radialGradient = (RadialGradient) other;
                return Intrinsics.m151739e(this.centerX, radialGradient.centerX) && Intrinsics.m151739e(this.centerY, radialGradient.centerY) && Intrinsics.m151739e(this.colors, radialGradient.colors) && Intrinsics.m151739e(this.radius, radialGradient.radius);
            }

            public int hashCode() {
                return (((((this.centerX.hashCode() * 31) + this.centerY.hashCode()) * 31) + this.colors.hashCode()) * 31) + this.radius.hashCode();
            }

            public String toString() {
                return "RadialGradient(centerX=" + this.centerX + ", centerY=" + this.centerY + ", colors=" + this.colors + ", radius=" + this.radius + ')';
            }
        }

        /* JADX INFO: loaded from: classes3.dex */
        @Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\n¨\u0006\u0013"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/DivBackgroundBinder$DivBackgroundState$Solid;", "Lcom/yandex/div/core/view2/divs/DivBackgroundBinder$DivBackgroundState;", "", "color", "<init>", "(I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
        public static final /* data */ class Solid extends DivBackgroundState {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            private final int color;

            public Solid(int i3) {
                super(null);
                this.color = i3;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final int getColor() {
                return this.color;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Solid) && this.color == ((Solid) other).color;
            }

            public int hashCode() {
                return this.color;
            }

            public String toString() {
                return "Solid(color=" + this.color + ')';
            }
        }

        private DivBackgroundState() {
        }

        public /* synthetic */ DivBackgroundState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final Drawable m121484a(BindingContext context, View target, DivImageLoader imageLoader) {
            Intrinsics.m151744j(context, "context");
            Intrinsics.m151744j(target, "target");
            Intrinsics.m151744j(imageLoader, "imageLoader");
            if (this instanceof Image) {
                return ((Image) this).m121485b(context, target, imageLoader);
            }
            if (this instanceof NinePatch) {
                return ((NinePatch) this).m121496c(context.getDivView(), target, imageLoader);
            }
            if (this instanceof Solid) {
                return new ColorDrawable(((Solid) this).getColor());
            }
            if (this instanceof LinearGradient) {
                LinearGradient linearGradient = (LinearGradient) this;
                return new LinearGradientDrawable(linearGradient.getAngle(), CollectionsKt.m151135n1(linearGradient.getColors()));
            }
            if (!(this instanceof RadialGradient)) {
                throw new NoWhenBranchMatchedException();
            }
            RadialGradient radialGradient = (RadialGradient) this;
            return new RadialGradientDrawable(radialGradient.getRadius().m121504a(), radialGradient.getCenterX().m121501a(), radialGradient.getCenterY().m121501a(), CollectionsKt.m151135n1(radialGradient.getColors()));
        }
    }

    public DivBackgroundBinder(DivImageLoader imageLoader) {
        Intrinsics.m151744j(imageLoader, "imageLoader");
        this.imageLoader = imageLoader;
    }

    /* JADX INFO: renamed from: c */
    private void m121465c(List backgroundList, ExpressionResolver resolver, ExpressionSubscriber subscriber, Function1 callback) {
        if (backgroundList != null) {
            Iterator it = backgroundList.iterator();
            while (it.hasNext()) {
                ExpressionSubscribersKt.m120779b(subscriber, (DivBackground) it.next(), resolver, callback);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m121466d(View view, BindingContext bindingContext, Drawable drawable, List list) {
        List listN;
        DisplayMetrics metrics = view.getResources().getDisplayMetrics();
        ExpressionResolver expressionResolver = bindingContext.getExpressionResolver();
        if (list != null) {
            List<DivBackground> list2 = list;
            listN = new ArrayList(CollectionsKt.m151055y(list2, 10));
            for (DivBackground divBackground : list2) {
                Intrinsics.m151743i(metrics, "metrics");
                listN.add(m121480s(divBackground, metrics, expressionResolver));
            }
        } else {
            listN = CollectionsKt.m151042n();
        }
        List listM121471j = m121471j(view);
        Drawable drawableM121470i = m121470i(view);
        if (Intrinsics.m151739e(listM121471j, listN) && Intrinsics.m151739e(drawableM121470i, drawable)) {
            return;
        }
        m121482u(view, m121481t(listN, bindingContext, view, drawable));
        m121475n(view, listN);
        m121476o(view, null);
        m121474m(view, drawable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m121467e(View view, BindingContext bindingContext, Drawable drawable, List list, List list2) {
        List listN;
        DisplayMetrics metrics = view.getResources().getDisplayMetrics();
        ExpressionResolver expressionResolver = bindingContext.getExpressionResolver();
        if (list != null) {
            List<DivBackground> list3 = list;
            listN = new ArrayList(CollectionsKt.m151055y(list3, 10));
            for (DivBackground divBackground : list3) {
                Intrinsics.m151743i(metrics, "metrics");
                listN.add(m121480s(divBackground, metrics, expressionResolver));
            }
        } else {
            listN = CollectionsKt.m151042n();
        }
        List<DivBackground> list4 = list2;
        List arrayList = new ArrayList(CollectionsKt.m151055y(list4, 10));
        for (DivBackground divBackground2 : list4) {
            Intrinsics.m151743i(metrics, "metrics");
            arrayList.add(m121480s(divBackground2, metrics, expressionResolver));
        }
        List listM121471j = m121471j(view);
        List listM121472k = m121472k(view);
        Drawable drawableM121470i = m121470i(view);
        if (Intrinsics.m151739e(listM121471j, listN) && Intrinsics.m151739e(listM121472k, arrayList) && Intrinsics.m151739e(drawableM121470i, drawable)) {
            return;
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_focused}, m121481t(arrayList, bindingContext, view, drawable));
        if (list != null || drawable != null) {
            stateListDrawable.addState(StateSet.WILD_CARD, m121481t(listN, bindingContext, view, drawable));
        }
        m121482u(view, stateListDrawable);
        m121475n(view, listN);
        m121476o(view, arrayList);
        m121474m(view, drawable);
    }

    /* JADX INFO: renamed from: g */
    private void m121468g(final BindingContext context, final View view, final Drawable newAdditionalLayer, final List newDefaultBackgroundList, List oldDefaultBackgroundList, ExpressionSubscriber subscriber) {
        List listN = newDefaultBackgroundList == null ? CollectionsKt.m151042n() : newDefaultBackgroundList;
        if (oldDefaultBackgroundList == null) {
            oldDefaultBackgroundList = CollectionsKt.m151042n();
        }
        Drawable drawableM121470i = m121470i(view);
        if (listN.size() == oldDefaultBackgroundList.size()) {
            Iterator it = listN.iterator();
            int i3 = 0;
            while (true) {
                if (!it.hasNext()) {
                    if (!Intrinsics.m151739e(newAdditionalLayer, drawableM121470i)) {
                        break;
                    } else {
                        return;
                    }
                }
                Object next = it.next();
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt.m151052x();
                }
                if (!DivDataExtensionsKt.m120730b((DivBackground) next, (DivBackground) oldDefaultBackgroundList.get(i3))) {
                    break;
                } else {
                    i3 = i4;
                }
            }
        }
        m121466d(view, context, newAdditionalLayer, newDefaultBackgroundList);
        List list = listN;
        if ((list instanceof Collection) && list.isEmpty()) {
            return;
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            if (!DivDataExtensionsKt.m120749u((DivBackground) it2.next())) {
                m121465c(newDefaultBackgroundList, context.getExpressionResolver(), subscriber, new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivBackgroundBinder$bindDefaultBackground$callback$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m121508b(Object obj) {
                        Intrinsics.m151744j(obj, "<anonymous parameter 0>");
                        this.f132924g.m121466d(view, context, newAdditionalLayer, newDefaultBackgroundList);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m121508b(obj);
                        return Unit.f175455a;
                    }
                });
                return;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:? A[LOOP:2: B:55:0x00ce->B:67:?, LOOP_END, SYNTHETIC] */
    /* JADX INFO: renamed from: h */
    private void m121469h(final BindingContext context, final View view, final Drawable newAdditionalLayer, final List newDefaultBackgroundList, List oldDefaultBackgroundList, final List newFocusedBackgroundList, List oldFocusedBackgroundList, ExpressionSubscriber subscriber) {
        List list;
        Iterator it;
        List listN = newDefaultBackgroundList == null ? CollectionsKt.m151042n() : newDefaultBackgroundList;
        if (oldDefaultBackgroundList == null) {
            oldDefaultBackgroundList = CollectionsKt.m151042n();
        }
        if (oldFocusedBackgroundList == null) {
            oldFocusedBackgroundList = CollectionsKt.m151042n();
        }
        Drawable drawableM121470i = m121470i(view);
        if (listN.size() == oldDefaultBackgroundList.size()) {
            Iterator it2 = listN.iterator();
            int i3 = 0;
            int i4 = 0;
            while (true) {
                if (!it2.hasNext()) {
                    if (newFocusedBackgroundList.size() != oldFocusedBackgroundList.size()) {
                        break;
                    }
                    Iterator it3 = newFocusedBackgroundList.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            if (!Intrinsics.m151739e(newAdditionalLayer, drawableM121470i)) {
                                break;
                            } else {
                                return;
                            }
                        }
                        Object next = it3.next();
                        int i5 = i3 + 1;
                        if (i3 < 0) {
                            CollectionsKt.m151052x();
                        }
                        if (!DivDataExtensionsKt.m120730b((DivBackground) next, (DivBackground) oldFocusedBackgroundList.get(i3))) {
                            break;
                        } else {
                            i3 = i5;
                        }
                    }
                } else {
                    Object next2 = it2.next();
                    int i6 = i4 + 1;
                    if (i4 < 0) {
                        CollectionsKt.m151052x();
                    }
                    if (!DivDataExtensionsKt.m120730b((DivBackground) next2, (DivBackground) oldDefaultBackgroundList.get(i4))) {
                        break;
                    } else {
                        i4 = i6;
                    }
                }
            }
        }
        m121467e(view, context, newAdditionalLayer, newDefaultBackgroundList, newFocusedBackgroundList);
        List list2 = listN;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            list = newFocusedBackgroundList;
            if (list instanceof Collection) {
            }
            it = list.iterator();
            while (it.hasNext()) {
                if (!DivDataExtensionsKt.m120749u((DivBackground) it.next())) {
                }
            }
            return;
        }
        Iterator it4 = list2.iterator();
        while (it4.hasNext()) {
            if (!DivDataExtensionsKt.m120749u((DivBackground) it4.next())) {
            }
        }
        list = newFocusedBackgroundList;
        if ((list instanceof Collection) || !list.isEmpty()) {
            it = list.iterator();
            while (it.hasNext()) {
                if (!DivDataExtensionsKt.m120749u((DivBackground) it.next())) {
                }
            }
            return;
        }
        return;
        Function1<Object, Unit> function1 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivBackgroundBinder$bindFocusBackground$callback$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121509b(Object obj) {
                Intrinsics.m151744j(obj, "<anonymous parameter 0>");
                this.f132929g.m121467e(view, context, newAdditionalLayer, newDefaultBackgroundList, newFocusedBackgroundList);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121509b(obj);
                return Unit.f175455a;
            }
        };
        ExpressionResolver expressionResolver = context.getExpressionResolver();
        m121465c(newDefaultBackgroundList, expressionResolver, subscriber, function1);
        m121465c(newFocusedBackgroundList, expressionResolver, subscriber, function1);
    }

    /* JADX INFO: renamed from: i */
    private Drawable m121470i(View view) {
        Object tag = view.getTag(com.yandex.div.R.id.f131616c);
        if (tag instanceof Drawable) {
            return (Drawable) tag;
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    private List m121471j(View view) {
        Object tag = view.getTag(com.yandex.div.R.id.f131618e);
        if (tag instanceof List) {
            return (List) tag;
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    private List m121472k(View view) {
        Object tag = view.getTag(com.yandex.div.R.id.f131619f);
        if (tag instanceof List) {
            return (List) tag;
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    private boolean m121473l(DivImageBackground divImageBackground, ExpressionResolver expressionResolver) {
        List list;
        return ((Number) divImageBackground.alpha.mo124184c(expressionResolver)).doubleValue() == 1.0d && ((list = divImageBackground.filters) == null || list.isEmpty());
    }

    /* JADX INFO: renamed from: m */
    private void m121474m(View view, Drawable drawable) {
        view.setTag(com.yandex.div.R.id.f131616c, drawable);
    }

    /* JADX INFO: renamed from: n */
    private void m121475n(View view, List list) {
        view.setTag(com.yandex.div.R.id.f131618e, list);
    }

    /* JADX INFO: renamed from: o */
    private void m121476o(View view, List list) {
        view.setTag(com.yandex.div.R.id.f131619f, list);
    }

    /* JADX INFO: renamed from: p */
    private DivBackgroundState.Image.Filter m121477p(DivFilter divFilter, ExpressionResolver expressionResolver) {
        int i3;
        if (!(divFilter instanceof DivFilter.Blur)) {
            if (divFilter instanceof DivFilter.RtlMirror) {
                return new DivBackgroundState.Image.Filter.RtlMirror((DivFilter.RtlMirror) divFilter);
            }
            throw new NoWhenBranchMatchedException();
        }
        DivFilter.Blur blur = (DivFilter.Blur) divFilter;
        long jLongValue = ((Number) blur.getValue().radius.mo124184c(expressionResolver)).longValue();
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
        return new DivBackgroundState.Image.Filter.Blur(i3, blur);
    }

    /* JADX INFO: renamed from: q */
    private DivBackgroundState.RadialGradient.Center m121478q(DivRadialGradientCenter divRadialGradientCenter, DisplayMetrics displayMetrics, ExpressionResolver expressionResolver) {
        if (divRadialGradientCenter instanceof DivRadialGradientCenter.Fixed) {
            return new DivBackgroundState.RadialGradient.Center.Fixed(BaseDivViewExtensionsKt.m121326H0(((DivRadialGradientCenter.Fixed) divRadialGradientCenter).getValue(), displayMetrics, expressionResolver));
        }
        if (divRadialGradientCenter instanceof DivRadialGradientCenter.Relative) {
            return new DivBackgroundState.RadialGradient.Center.Relative((float) ((Number) ((DivRadialGradientCenter.Relative) divRadialGradientCenter).getValue().value.mo124184c(expressionResolver)).doubleValue());
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: r */
    private DivBackgroundState.RadialGradient.Radius m121479r(DivRadialGradientRadius divRadialGradientRadius, DisplayMetrics displayMetrics, ExpressionResolver expressionResolver) {
        if (divRadialGradientRadius instanceof DivRadialGradientRadius.FixedSize) {
            return new DivBackgroundState.RadialGradient.Radius.Fixed(BaseDivViewExtensionsKt.m121324G0(((DivRadialGradientRadius.FixedSize) divRadialGradientRadius).getValue(), displayMetrics, expressionResolver));
        }
        if (divRadialGradientRadius instanceof DivRadialGradientRadius.Relative) {
            return new DivBackgroundState.RadialGradient.Radius.Relative((DivRadialGradientRelativeRadius.Value) ((DivRadialGradientRadius.Relative) divRadialGradientRadius).getValue().value.mo124184c(expressionResolver));
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: s */
    private DivBackgroundState m121480s(DivBackground divBackground, DisplayMetrics displayMetrics, ExpressionResolver expressionResolver) {
        int i3;
        int i4;
        int i5;
        int i6;
        ArrayList arrayList;
        int i7;
        if (divBackground instanceof DivBackground.LinearGradient) {
            DivBackground.LinearGradient linearGradient = (DivBackground.LinearGradient) divBackground;
            long jLongValue = ((Number) linearGradient.getValue().angle.mo124184c(expressionResolver)).longValue();
            long j3 = jLongValue >> 31;
            if (j3 == 0 || j3 == -1) {
                i7 = (int) jLongValue;
            } else {
                KAssert kAssert = KAssert.f135472a;
                if (Assert.m123228q()) {
                    Assert.m123222k("Unable convert '" + jLongValue + "' to Int");
                }
                i7 = jLongValue > 0 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
            }
            return new DivBackgroundState.LinearGradient(i7, linearGradient.getValue().colors.mo124178a(expressionResolver));
        }
        if (divBackground instanceof DivBackground.RadialGradient) {
            DivBackground.RadialGradient radialGradient = (DivBackground.RadialGradient) divBackground;
            return new DivBackgroundState.RadialGradient(m121478q(radialGradient.getValue().centerX, displayMetrics, expressionResolver), m121478q(radialGradient.getValue().centerY, displayMetrics, expressionResolver), radialGradient.getValue().colors.mo124178a(expressionResolver), m121479r(radialGradient.getValue().radius, displayMetrics, expressionResolver));
        }
        if (divBackground instanceof DivBackground.Image) {
            DivBackground.Image image = (DivBackground.Image) divBackground;
            double dDoubleValue = ((Number) image.getValue().alpha.mo124184c(expressionResolver)).doubleValue();
            DivAlignmentHorizontal divAlignmentHorizontal = (DivAlignmentHorizontal) image.getValue().contentAlignmentHorizontal.mo124184c(expressionResolver);
            DivAlignmentVertical divAlignmentVertical = (DivAlignmentVertical) image.getValue().contentAlignmentVertical.mo124184c(expressionResolver);
            Uri uri = (Uri) image.getValue().imageUrl.mo124184c(expressionResolver);
            boolean zBooleanValue = ((Boolean) image.getValue().preloadRequired.mo124184c(expressionResolver)).booleanValue();
            DivImageScale divImageScale = (DivImageScale) image.getValue().scale.mo124184c(expressionResolver);
            List list = image.getValue().filters;
            if (list != null) {
                List list2 = list;
                arrayList = new ArrayList(CollectionsKt.m151055y(list2, 10));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(m121477p((DivFilter) it.next(), expressionResolver));
                }
            } else {
                arrayList = null;
            }
            return new DivBackgroundState.Image(dDoubleValue, divAlignmentHorizontal, divAlignmentVertical, uri, zBooleanValue, divImageScale, arrayList, m121473l(image.getValue(), expressionResolver));
        }
        if (divBackground instanceof DivBackground.Solid) {
            return new DivBackgroundState.Solid(((Number) ((DivBackground.Solid) divBackground).getValue().color.mo124184c(expressionResolver)).intValue());
        }
        if (!(divBackground instanceof DivBackground.NinePatch)) {
            throw new NoWhenBranchMatchedException();
        }
        DivBackground.NinePatch ninePatch = (DivBackground.NinePatch) divBackground;
        Uri uri2 = (Uri) ninePatch.getValue().imageUrl.mo124184c(expressionResolver);
        long jLongValue2 = ((Number) ninePatch.getValue().insets.left.mo124184c(expressionResolver)).longValue();
        long j4 = jLongValue2 >> 31;
        if (j4 == 0 || j4 == -1) {
            i3 = (int) jLongValue2;
        } else {
            KAssert kAssert2 = KAssert.f135472a;
            if (Assert.m123228q()) {
                Assert.m123222k("Unable convert '" + jLongValue2 + "' to Int");
            }
            i3 = jLongValue2 > 0 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
        }
        long jLongValue3 = ((Number) ninePatch.getValue().insets.top.mo124184c(expressionResolver)).longValue();
        long j5 = jLongValue3 >> 31;
        if (j5 == 0 || j5 == -1) {
            i4 = (int) jLongValue3;
        } else {
            KAssert kAssert3 = KAssert.f135472a;
            if (Assert.m123228q()) {
                Assert.m123222k("Unable convert '" + jLongValue3 + "' to Int");
            }
            i4 = jLongValue3 > 0 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
        }
        long jLongValue4 = ((Number) ninePatch.getValue().insets.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.RIGHT java.lang.String.mo124184c(expressionResolver)).longValue();
        long j6 = jLongValue4 >> 31;
        if (j6 == 0 || j6 == -1) {
            i5 = (int) jLongValue4;
        } else {
            KAssert kAssert4 = KAssert.f135472a;
            if (Assert.m123228q()) {
                Assert.m123222k("Unable convert '" + jLongValue4 + "' to Int");
            }
            i5 = jLongValue4 > 0 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
        }
        long jLongValue5 = ((Number) ninePatch.getValue().insets.bottom.mo124184c(expressionResolver)).longValue();
        long j7 = jLongValue5 >> 31;
        if (j7 == 0 || j7 == -1) {
            i6 = (int) jLongValue5;
        } else {
            KAssert kAssert5 = KAssert.f135472a;
            if (Assert.m123228q()) {
                Assert.m123222k("Unable convert '" + jLongValue5 + "' to Int");
            }
            i6 = jLongValue5 > 0 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
        }
        return new DivBackgroundState.NinePatch(uri2, new Rect(i3, i4, i5, i6));
    }

    /* JADX INFO: renamed from: t */
    private Drawable m121481t(List list, BindingContext bindingContext, View view, Drawable drawable) {
        if (drawable != null) {
            drawable.mutate();
        }
        if (list == null) {
            if (drawable != null) {
                return new LayerDrawable(new Drawable[]{drawable});
            }
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Drawable drawableMutate = ((DivBackgroundState) it.next()).m121484a(bindingContext, view, this.imageLoader).mutate();
            if (drawableMutate != null) {
                arrayList.add(drawableMutate);
            }
        }
        List listR1 = CollectionsKt.m151143r1(arrayList);
        if (drawable != null) {
            listR1.add(drawable);
        }
        List list2 = listR1;
        if (list2.isEmpty()) {
            return null;
        }
        return new LayerDrawable((Drawable[]) list2.toArray(new Drawable[0]));
    }

    /* JADX INFO: renamed from: u */
    private void m121482u(View view, Drawable drawable) {
        boolean z2;
        ArrayList arrayList = new ArrayList();
        if (drawable != null) {
            arrayList.add(drawable);
        }
        Drawable background = view.getBackground();
        LayerDrawable layerDrawable = background instanceof LayerDrawable ? (LayerDrawable) background : null;
        if ((layerDrawable != null ? layerDrawable.findDrawableByLayerId(com.yandex.div.R.drawable.f131611c) : null) != null) {
            Drawable drawable2 = ContextCompat.getDrawable(view.getContext(), com.yandex.div.R.drawable.f131611c);
            if (drawable2 != null) {
                arrayList.add(drawable2);
            }
            z2 = true;
        } else {
            z2 = false;
        }
        view.setBackground(new LayerDrawable((Drawable[]) arrayList.toArray(new Drawable[0])));
        if (z2) {
            Drawable background2 = view.getBackground();
            Intrinsics.m151742h(background2, "null cannot be cast to non-null type android.graphics.drawable.LayerDrawable");
            Drawable background3 = view.getBackground();
            Intrinsics.m151742h(background3, "null cannot be cast to non-null type android.graphics.drawable.LayerDrawable");
            ((LayerDrawable) background2).setId(((LayerDrawable) background3).getNumberOfLayers() - 1, com.yandex.div.R.drawable.f131611c);
        }
    }

    /* JADX INFO: renamed from: f */
    public void m121483f(BindingContext context, View view, List newDefaultBackgroundList, List oldDefaultBackgroundList, List newFocusedBackgroundList, List oldFocusedBackgroundList, ExpressionSubscriber subscriber, Drawable additionalLayer) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(subscriber, "subscriber");
        if (newFocusedBackgroundList == null) {
            m121468g(context, view, additionalLayer, newDefaultBackgroundList, oldDefaultBackgroundList, subscriber);
        } else {
            m121469h(context, view, additionalLayer, newDefaultBackgroundList, oldDefaultBackgroundList, newFocusedBackgroundList, oldFocusedBackgroundList, subscriber);
        }
    }
}
