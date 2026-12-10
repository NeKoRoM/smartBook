package com.yandex.div.core.view2.divs;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.net.Uri;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.UnderlineSpan;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewParent;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.core.Disposable;
import com.yandex.div.core.Div2Context;
import com.yandex.div.core.DivIdLoggingImageDownloadCallback;
import com.yandex.div.core.actions.DivActionTypedUtilsKt;
import com.yandex.div.core.dagger.DivScope;
import com.yandex.div.core.images.CachedBitmap;
import com.yandex.div.core.images.DivImageLoader;
import com.yandex.div.core.images.LoadReference;
import com.yandex.div.core.util.ViewsKt;
import com.yandex.div.core.util.text.DivBackgroundSpan;
import com.yandex.div.core.util.text.DivTextRangesBackgroundHelper;
import com.yandex.div.core.view2.BindingContext;
import com.yandex.div.core.view2.Div2View;
import com.yandex.div.core.view2.DivTypefaceResolver;
import com.yandex.div.core.view2.DivViewBinder;
import com.yandex.div.core.view2.divs.widgets.DivLineHeightTextView;
import com.yandex.div.core.view2.spannable.FontFeatureSpan;
import com.yandex.div.core.view2.spannable.FontSizeSpan;
import com.yandex.div.core.view2.spannable.LineHeightWithTopOffsetSpan;
import com.yandex.div.core.view2.spannable.ShadowSpan;
import com.yandex.div.core.widget.AdaptiveMaxLines;
import com.yandex.div.core.widget.DivViewWrapper;
import com.yandex.div.internal.Assert;
import com.yandex.div.internal.KAssert;
import com.yandex.div.internal.drawable.LinearGradientDrawable;
import com.yandex.div.internal.drawable.RadialGradientDrawable;
import com.yandex.div.internal.spannable.BitmapImageSpan;
import com.yandex.div.internal.spannable.ImagePlaceholderSpan;
import com.yandex.div.internal.spannable.LetterSpacingSpan;
import com.yandex.div.internal.spannable.NoStrikethroughSpan;
import com.yandex.div.internal.spannable.NoUnderlineSpan;
import com.yandex.div.internal.spannable.TextColorSpan;
import com.yandex.div.internal.spannable.TypefaceSpan;
import com.yandex.div.internal.widget.EllipsizedTextView;
import com.yandex.div.internal.widget.TextViewsKt;
import com.yandex.div.json.expressions.Expression;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div.json.expressions.ExpressionsKt;
import com.yandex.div2.DivAlignmentHorizontal;
import com.yandex.div2.DivAlignmentVertical;
import com.yandex.div2.DivBlendMode;
import com.yandex.div2.DivDimension;
import com.yandex.div2.DivFixedSize;
import com.yandex.div2.DivFontWeight;
import com.yandex.div2.DivLineStyle;
import com.yandex.div2.DivLinearGradient;
import com.yandex.div2.DivPoint;
import com.yandex.div2.DivRadialGradient;
import com.yandex.div2.DivRadialGradientCenter;
import com.yandex.div2.DivRadialGradientRadius;
import com.yandex.div2.DivRadialGradientRelativeRadius;
import com.yandex.div2.DivShadow;
import com.yandex.div2.DivSizeUnit;
import com.yandex.div2.DivSolidBackground;
import com.yandex.div2.DivStroke;
import com.yandex.div2.DivText;
import com.yandex.div2.DivTextGradient;
import com.yandex.div2.DivTextRangeBackground;
import com.yandex.div2.DivTextRangeBorder;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0001\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002¡\u0001B+\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ-\u0010\u0013\u001a\u00020\u0012*\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u001a\u001a\u00020\u0012*\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ-\u0010\u001c\u001a\u00020\u0012*\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001c\u0010\u0014J'\u0010 \u001a\u00020\u0012*\u00020\u00032\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b \u0010!J-\u0010\"\u001a\u00020\u0012*\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\"\u0010\u0014J+\u0010(\u001a\u00020\u0012*\u00020\u00152\u0006\u0010#\u001a\u00020\u001d2\u0006\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)J-\u0010*\u001a\u00020\u0012*\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b*\u0010\u0014J\u001d\u0010-\u001a\u00020\u0012*\u00020\u00152\b\u0010,\u001a\u0004\u0018\u00010+H\u0002¢\u0006\u0004\b-\u0010.J-\u0010/\u001a\u00020\u0012*\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b/\u0010\u0014J/\u00104\u001a\u00020\u0012*\u00020\u00152\b\u00100\u001a\u0004\u0018\u00010+2\u0006\u00102\u001a\u0002012\b\u00103\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b4\u00105J5\u00108\u001a\u00020\u0012*\u00020\u00032\u0006\u00107\u001a\u0002062\u0006\u0010\u000e\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b8\u00109J-\u0010:\u001a\u00020\u0012*\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b:\u0010\u0014J%\u0010>\u001a\u00020\u0012*\u00020\u00152\u0006\u0010<\u001a\u00020;2\b\u0010=\u001a\u0004\u0018\u00010;H\u0002¢\u0006\u0004\b>\u0010?J-\u0010@\u001a\u00020\u0012*\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b@\u0010\u0014J\u001b\u0010C\u001a\u00020\u0012*\u00020\u00152\u0006\u0010B\u001a\u00020AH\u0002¢\u0006\u0004\bC\u0010DJ-\u0010E\u001a\u00020\u0012*\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\bE\u0010\u0014J\u001b\u0010G\u001a\u00020\u0012*\u00020\u00152\u0006\u0010F\u001a\u00020AH\u0002¢\u0006\u0004\bG\u0010DJ-\u0010H\u001a\u00020\u0012*\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\bH\u0010\u0014J\u001b\u0010J\u001a\u00020\u0012*\u00020\u00152\u0006\u0010I\u001a\u00020\nH\u0002¢\u0006\u0004\bJ\u0010KJ-\u0010L\u001a\u00020\u0012*\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\bL\u0010\u0014J-\u0010Q\u001a\u00020\u0012*\u00020\u00032\u0006\u0010N\u001a\u00020M2\b\u0010P\u001a\u0004\u0018\u00010O2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\bQ\u0010RJ)\u0010V\u001a\u00020\u0012*\u00020\u00152\u0006\u0010S\u001a\u00020\u001d2\f\u0010U\u001a\b\u0012\u0004\u0012\u00020;0TH\u0002¢\u0006\u0004\bV\u0010WJ-\u0010Y\u001a\u00020\u0012*\u00020\u00032\u0006\u0010N\u001a\u00020X2\b\u0010P\u001a\u0004\u0018\u00010O2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\bY\u0010ZJ9\u0010`\u001a\u00020\u0012*\u00020\u00152\u0006\u0010\\\u001a\u00020[2\u0006\u0010^\u001a\u00020]2\u0006\u0010_\u001a\u00020]2\f\u0010U\u001a\b\u0012\u0004\u0012\u00020;0TH\u0002¢\u0006\u0004\b`\u0010aJ#\u0010e\u001a\u00020[*\u00020b2\u0006\u0010d\u001a\u00020c2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\be\u0010fJ#\u0010h\u001a\u00020]*\u00020g2\u0006\u0010d\u001a\u00020c2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\bh\u0010iJ-\u0010k\u001a\u00020\u0012*\u00020\u00032\u0006\u0010j\u001a\u0002062\u0006\u0010\u000e\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\bk\u0010lJ#\u0010m\u001a\u00020\u0012*\u00020\u00032\u0006\u0010j\u001a\u0002062\u0006\u0010\u000e\u001a\u00020\u0002H\u0002¢\u0006\u0004\bm\u0010nJ#\u0010p\u001a\u00020\u0012*\u00020\u00152\u0006\u0010j\u001a\u0002062\u0006\u0010o\u001a\u00020\u0002H\u0002¢\u0006\u0004\bp\u0010qJ-\u0010r\u001a\u00020\u0012*\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\br\u0010\u0014J\u001b\u0010t\u001a\u00020\u0012*\u00020\u00152\u0006\u0010s\u001a\u00020+H\u0002¢\u0006\u0004\bt\u0010.J\u001b\u0010u\u001a\u00020\u0012*\u00020\u00152\u0006\u0010s\u001a\u00020+H\u0002¢\u0006\u0004\bu\u0010.J-\u0010v\u001a\u00020\u0012*\u00020\u00032\u0006\u0010j\u001a\u0002062\u0006\u0010\u000e\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\bv\u0010lJ/\u0010z\u001a\u00020\u0012*\u00020\u00032\b\u0010x\u001a\u0004\u0018\u00010w2\b\u0010y\u001a\u0004\u0018\u00010w2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\bz\u0010{J\u001d\u0010}\u001a\u00020\u0012*\u00020\u00032\b\u0010|\u001a\u0004\u0018\u00010+H\u0002¢\u0006\u0004\b}\u0010~J#\u0010\u007f\u001a\u00020\u0012*\u00020\u00032\u0006\u0010j\u001a\u0002062\u0006\u0010\u000e\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u007f\u0010nJ'\u0010\u0081\u0001\u001a\u00020\u0012*\u00030\u0080\u00012\u0006\u0010j\u001a\u0002062\u0006\u0010\u000e\u001a\u00020\u0002H\u0002¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J/\u0010\u0083\u0001\u001a\u00020\u0012*\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0005\b\u0083\u0001\u0010\u0014J\"\u0010\u0086\u0001\u001a\u00020\u0012*\u00020\u00152\n\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0084\u0001H\u0002¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J/\u0010\u0088\u0001\u001a\u00020\u0012*\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0005\b\u0088\u0001\u0010\u0014J\u001f\u0010\u008a\u0001\u001a\u00020\u0012*\u00020\u00032\u0007\u0010\u0089\u0001\u001a\u00020\nH\u0002¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u001f\u0010\u008d\u0001\u001a\u00020\u0012*\u00030\u008c\u00012\u0006\u0010o\u001a\u00020\u0002H\u0002¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J2\u0010\u0092\u0001\u001a\u00030\u0084\u0001*\u00030\u008f\u00012\u0006\u0010\u0011\u001a\u00020\u00102\u0007\u0010\u0090\u0001\u001a\u00020c2\u0007\u0010\u0091\u0001\u001a\u00020;H\u0002¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J+\u0010\u0095\u0001\u001a\u00020\u00122\u0006\u00107\u001a\u0002062\u0007\u0010\u0094\u0001\u001a\u00020\u00032\u0006\u0010o\u001a\u00020\u0002H\u0016¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001R\u0016\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0098\u0001R\u0016\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u009a\u0001R\u0016\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u009c\u0001R\u0015\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u009d\u0001\u0010\u007fR\u001b\u0010 \u0001\u001a\u00020;*\u00020\u00158BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001¨\u0006¢\u0001"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/DivTextBinder;", "Lcom/yandex/div/core/view2/DivViewBinder;", "Lcom/yandex/div2/DivText;", "Lcom/yandex/div/core/view2/divs/widgets/DivLineHeightTextView;", "Lcom/yandex/div/core/view2/divs/DivBaseBinder;", "baseBinder", "Lcom/yandex/div/core/view2/DivTypefaceResolver;", "typefaceResolver", "Lcom/yandex/div/core/images/DivImageLoader;", "imageLoader", "", "isHyphenationEnabled", "<init>", "(Lcom/yandex/div/core/view2/divs/DivBaseBinder;Lcom/yandex/div/core/view2/DivTypefaceResolver;Lcom/yandex/div/core/images/DivImageLoader;Z)V", "newDiv", "oldDiv", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", "", "e0", "(Lcom/yandex/div/core/view2/divs/widgets/DivLineHeightTextView;Lcom/yandex/div2/DivText;Lcom/yandex/div2/DivText;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", "Landroid/widget/TextView;", "Lcom/yandex/div2/DivAlignmentHorizontal;", "horizontalAlignment", "Lcom/yandex/div2/DivAlignmentVertical;", "verticalAlignment", "K", "(Landroid/widget/TextView;Lcom/yandex/div2/DivAlignmentHorizontal;Lcom/yandex/div2/DivAlignmentVertical;)V", "V", "", "maxLines", "minHiddenLines", "C", "(Lcom/yandex/div/core/view2/divs/widgets/DivLineHeightTextView;Ljava/lang/Long;Ljava/lang/Long;)V", "S", "size", "Lcom/yandex/div2/DivSizeUnit;", "unit", "", "letterSpacing", "z", "(Landroid/widget/TextView;JLcom/yandex/div2/DivSizeUnit;D)V", "R", "", "settings", "y", "(Landroid/widget/TextView;Ljava/lang/String;)V", "i0", TtmlNode.ATTR_TTS_FONT_FAMILY, "Lcom/yandex/div2/DivFontWeight;", TtmlNode.ATTR_TTS_FONT_WEIGHT, "fontWeightValue", "N", "(Landroid/widget/TextView;Ljava/lang/String;Lcom/yandex/div2/DivFontWeight;Ljava/lang/Long;)V", "Lcom/yandex/div/core/view2/BindingContext;", "context", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "(Lcom/yandex/div/core/view2/divs/widgets/DivLineHeightTextView;Lcom/yandex/div/core/view2/BindingContext;Lcom/yandex/div2/DivText;Lcom/yandex/div2/DivText;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", "f0", "", "textColor", "focusedTextColor", "L", "(Landroid/widget/TextView;ILjava/lang/Integer;)V", "j0", "Lcom/yandex/div2/DivLineStyle;", TtmlNode.UNDERLINE, "O", "(Landroid/widget/TextView;Lcom/yandex/div2/DivLineStyle;)V", "c0", "strikethrough", "J", "b0", "selectable", "I", "(Landroid/widget/TextView;Z)V", "g0", "Lcom/yandex/div2/DivLinearGradient;", "newTextGradient", "Lcom/yandex/div2/DivTextGradient;", "oldTextGradient", "U", "(Lcom/yandex/div/core/view2/divs/widgets/DivLineHeightTextView;Lcom/yandex/div2/DivLinearGradient;Lcom/yandex/div2/DivTextGradient;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", "angle", "", "colors", "B", "(Landroid/widget/TextView;JLjava/util/List;)V", "Lcom/yandex/div2/DivRadialGradient;", "Y", "(Lcom/yandex/div/core/view2/divs/widgets/DivLineHeightTextView;Lcom/yandex/div2/DivRadialGradient;Lcom/yandex/div2/DivTextGradient;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", "Lcom/yandex/div/internal/drawable/RadialGradientDrawable$Radius;", "radius", "Lcom/yandex/div/internal/drawable/RadialGradientDrawable$Center;", "centerX", "centerY", "F", "(Landroid/widget/TextView;Lcom/yandex/div/internal/drawable/RadialGradientDrawable$Radius;Lcom/yandex/div/internal/drawable/RadialGradientDrawable$Center;Lcom/yandex/div/internal/drawable/RadialGradientDrawable$Center;Ljava/util/List;)V", "Lcom/yandex/div2/DivRadialGradientRadius;", "Landroid/util/DisplayMetrics;", "metrics", "o0", "(Lcom/yandex/div2/DivRadialGradientRadius;Landroid/util/DisplayMetrics;Lcom/yandex/div/json/expressions/ExpressionResolver;)Lcom/yandex/div/internal/drawable/RadialGradientDrawable$Radius;", "Lcom/yandex/div2/DivRadialGradientCenter;", "n0", "(Lcom/yandex/div2/DivRadialGradientCenter;Landroid/util/DisplayMetrics;Lcom/yandex/div/json/expressions/ExpressionResolver;)Lcom/yandex/div/internal/drawable/RadialGradientDrawable$Center;", "bindingContext", "d0", "(Lcom/yandex/div/core/view2/divs/widgets/DivLineHeightTextView;Lcom/yandex/div/core/view2/BindingContext;Lcom/yandex/div2/DivText;Lcom/yandex/div2/DivText;)V", "a0", "(Lcom/yandex/div/core/view2/divs/widgets/DivLineHeightTextView;Lcom/yandex/div/core/view2/BindingContext;Lcom/yandex/div2/DivText;)V", TtmlNode.TAG_DIV, "H", "(Landroid/widget/TextView;Lcom/yandex/div/core/view2/BindingContext;Lcom/yandex/div2/DivText;)V", "X", "text", "E", "A", "Q", "Lcom/yandex/div2/DivText$Ellipsis;", "newEllipsis", "oldEllipsis", "W", "(Lcom/yandex/div/core/view2/divs/widgets/DivLineHeightTextView;Lcom/yandex/div2/DivText$Ellipsis;Lcom/yandex/div2/DivText$Ellipsis;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", "ellipsis", "D", "(Lcom/yandex/div/core/view2/divs/widgets/DivLineHeightTextView;Ljava/lang/String;)V", "Z", "Lcom/yandex/div/internal/widget/EllipsizedTextView;", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "(Lcom/yandex/div/internal/widget/EllipsizedTextView;Lcom/yandex/div/core/view2/BindingContext;Lcom/yandex/div2/DivText;)V", "h0", "Lcom/yandex/div/core/view2/spannable/ShadowSpan$ShadowParams;", "shadowParams", "M", "(Landroid/widget/TextView;Lcom/yandex/div/core/view2/spannable/ShadowSpan$ShadowParams;)V", "P", "ellipsize", "x", "(Lcom/yandex/div/core/view2/divs/widgets/DivLineHeightTextView;Z)V", "Landroid/view/View;", "p0", "(Landroid/view/View;Lcom/yandex/div2/DivText;)V", "Lcom/yandex/div2/DivShadow;", "displayMetrics", "fontColor", "m0", "(Lcom/yandex/div2/DivShadow;Lcom/yandex/div/json/expressions/ExpressionResolver;Landroid/util/DisplayMetrics;I)Lcom/yandex/div/core/view2/spannable/ShadowSpan$ShadowParams;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "k0", "(Lcom/yandex/div/core/view2/BindingContext;Lcom/yandex/div/core/view2/divs/widgets/DivLineHeightTextView;Lcom/yandex/div2/DivText;)V", "a", "Lcom/yandex/div/core/view2/divs/DivBaseBinder;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div/core/view2/DivTypefaceResolver;", "c", "Lcom/yandex/div/core/images/DivImageLoader;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "l0", "(Landroid/widget/TextView;)I", "realTextWidth", "DivTextRanger", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@DivScope
@SourceDebugExtension
public final class DivTextBinder implements DivViewBinder<DivText, DivLineHeightTextView> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final DivBaseBinder baseBinder;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final DivTypefaceResolver typefaceResolver;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final DivImageLoader imageLoader;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final boolean isHyphenationEnabled;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0082\u0004\u0018\u00002\u00020\u0001:\u0002cdBs\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\b\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000e\u0012\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u000e¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u001a\u001a\u00020\u0018*\u0004\u0018\u00010\u00172\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001b\u0010\u001f\u001a\u00020\u001e*\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000e2\u0006\u0010!\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\"\u0010#J3\u0010*\u001a\u00020)*\u00020$2\u0006\u0010%\u001a\u00020\u001c2\u0006\u0010'\u001a\u00020&2\u0006\u0010!\u001a\u00020\u00182\u0006\u0010(\u001a\u00020\u0018H\u0002¢\u0006\u0004\b*\u0010+J+\u0010/\u001a\u00020.*\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00132\u0006\u0010-\u001a\u00020,2\u0006\u0010\r\u001a\u00020\u0018H\u0002¢\u0006\u0004\b/\u00100J\u001b\u00103\u001a\u00020\u0018*\u0002012\u0006\u00102\u001a\u00020\u0018H\u0002¢\u0006\u0004\b3\u00104J!\u00108\u001a\u00020\u001e2\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\u001e05¢\u0006\u0004\b8\u00109J\r\u0010:\u001a\u00020\u001e¢\u0006\u0004\b:\u0010;R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0016\u0010\f\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010AR\u0016\u0010\r\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u001c\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u001c\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010JR\u0014\u0010O\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u0014\u0010S\u001a\u00020P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0014\u0010W\u001a\u00020T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u001c\u0010\\\u001a\n Y*\u0004\u0018\u00010X0X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u0014\u0010%\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010JR\u0018\u0010`\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010_R$\u0010b\u001a\u0010\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\u001e\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010a¨\u0006e"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/DivTextBinder$DivTextRanger;", "", "Lcom/yandex/div/core/view2/BindingContext;", "bindingContext", "Landroid/widget/TextView;", "textView", "", "text", "", TtmlNode.ATTR_TTS_FONT_SIZE, "Lcom/yandex/div2/DivSizeUnit;", "fontSizeUnit", TtmlNode.ATTR_TTS_FONT_FAMILY, "lineHeight", "", "Lcom/yandex/div2/DivText$Range;", "ranges", "Lcom/yandex/div2/DivAction;", "actions", "Lcom/yandex/div2/DivText$Image;", "images", "<init>", "(Lcom/yandex/div/core/view2/divs/DivTextBinder;Lcom/yandex/div/core/view2/BindingContext;Landroid/widget/TextView;Ljava/lang/String;JLcom/yandex/div2/DivSizeUnit;Ljava/lang/String;Ljava/lang/Long;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "", "", "index", "r", "([II)I", "Landroid/text/SpannableStringBuilder;", "range", "", "o", "(Landroid/text/SpannableStringBuilder;Lcom/yandex/div2/DivText$Range;)V", "start", TtmlNode.TAG_P, "(I)Ljava/util/List;", "Lcom/yandex/div/core/view2/divs/widgets/DivLineHeightTextView;", "sb", "Lcom/yandex/div/core/util/text/DivBackgroundSpan;", "backgroundSpan", TtmlNode.END, "", "s", "(Lcom/yandex/div/core/view2/divs/widgets/DivLineHeightTextView;Landroid/text/SpannableStringBuilder;Lcom/yandex/div/core/util/text/DivBackgroundSpan;II)Z", "Landroid/graphics/Bitmap;", "bitmap", "Lcom/yandex/div/internal/spannable/BitmapImageSpan;", "t", "(Landroid/text/SpannableStringBuilder;Lcom/yandex/div2/DivText$Image;Landroid/graphics/Bitmap;I)Lcom/yandex/div/internal/spannable/BitmapImageSpan;", "Landroid/text/Spannable;", C14170v8.h.f104147L, CampaignEx.JSON_KEY_AD_Q, "(Landroid/text/Spannable;I)I", "Lkotlin/Function1;", "", "action", "v", "(Lkotlin/jvm/functions/Function1;)V", "w", "()V", "a", "Lcom/yandex/div/core/view2/BindingContext;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroid/widget/TextView;", "c", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "J", "e", "Lcom/yandex/div2/DivSizeUnit;", "f", "g", "Ljava/lang/Long;", "h", "Ljava/util/List;", "i", "Lcom/yandex/div/core/view2/Div2View;", "j", "Lcom/yandex/div/core/view2/Div2View;", "divView", "Lcom/yandex/div/json/expressions/ExpressionResolver;", CampaignEx.JSON_KEY_AD_K, "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", "Lcom/yandex/div/core/Div2Context;", "l", "Lcom/yandex/div/core/Div2Context;", "context", "Landroid/util/DisplayMetrics;", "kotlin.jvm.PlatformType", "m", "Landroid/util/DisplayMetrics;", "metrics", C13832nb.f102296q, "Landroid/text/SpannableStringBuilder;", "[I", "additionalCharsBeforeImage", "Lkotlin/jvm/functions/Function1;", "textObserver", "DivClickableSpan", "ImageCallback", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    @SourceDebugExtension
    final class DivTextRanger {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final BindingContext bindingContext;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final TextView textView;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final String text;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final long fontSize;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final DivSizeUnit fontSizeUnit;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private final String fontFamily;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private final Long lineHeight;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        private final List ranges;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        private final List actions;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        private final Div2View divView;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        private final ExpressionResolver resolver;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        private final Div2Context context;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        private final DisplayMetrics metrics;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata */
        private final SpannableStringBuilder sb;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata */
        private final List images;

        /* JADX INFO: renamed from: p, reason: from kotlin metadata */
        private int[] additionalCharsBeforeImage;

        /* JADX INFO: renamed from: q, reason: from kotlin metadata */
        private Function1 textObserver;

        /* JADX INFO: renamed from: r */
        final /* synthetic */ DivTextBinder f133495r;

        /* JADX INFO: loaded from: classes14.dex */
        @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/DivTextBinder$DivTextRanger$DivClickableSpan;", "Landroid/text/style/ClickableSpan;", "", "Lcom/yandex/div2/DivAction;", "actions", "<init>", "(Lcom/yandex/div/core/view2/divs/DivTextBinder$DivTextRanger;Ljava/util/List;)V", "Landroid/view/View;", "p0", "", "onClick", "(Landroid/view/View;)V", "Landroid/text/TextPaint;", "ds", "updateDrawState", "(Landroid/text/TextPaint;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/List;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
        private final class DivClickableSpan extends ClickableSpan {

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            private final List actions;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ DivTextRanger f133497c;

            public DivClickableSpan(DivTextRanger divTextRanger, List actions) {
                Intrinsics.m151744j(actions, "actions");
                this.f133497c = divTextRanger;
                this.actions = actions;
            }

            @Override // android.text.style.ClickableSpan
            public void onClick(View p2) {
                Intrinsics.m151744j(p2, "p0");
                DivActionBinder divActionBinderMo120183p = this.f133497c.divView.getDiv2Component().mo120183p();
                Intrinsics.m151743i(divActionBinderMo120183p, "divView.div2Component.actionBinder");
                divActionBinderMo120183p.m121441E(this.f133497c.bindingContext, p2, this.actions);
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint ds) {
                Intrinsics.m151744j(ds, "ds");
            }
        }

        /* JADX INFO: loaded from: classes6.dex */
        @Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/DivTextBinder$DivTextRanger$ImageCallback;", "Lcom/yandex/div/core/DivIdLoggingImageDownloadCallback;", "", "index", "<init>", "(Lcom/yandex/div/core/view2/divs/DivTextBinder$DivTextRanger;I)V", "Lcom/yandex/div/core/images/CachedBitmap;", "cachedBitmap", "", "c", "(Lcom/yandex/div/core/images/CachedBitmap;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
        @SourceDebugExtension
        private final class ImageCallback extends DivIdLoggingImageDownloadCallback {

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            private final int index;

            public ImageCallback(int i3) {
                super(DivTextRanger.this.divView);
                this.index = i3;
            }

            @Override // com.yandex.div.core.images.DivImageDownloadCallback
            /* JADX INFO: renamed from: c */
            public void mo120050c(CachedBitmap cachedBitmap) {
                int i3;
                Intrinsics.m151744j(cachedBitmap, "cachedBitmap");
                super.mo120050c(cachedBitmap);
                DivText.Image image = (DivText.Image) DivTextRanger.this.images.get(this.index);
                DivTextRanger divTextRanger = DivTextRanger.this;
                SpannableStringBuilder spannableStringBuilder = divTextRanger.sb;
                Bitmap bitmapM120518a = cachedBitmap.m120518a();
                Intrinsics.m151743i(bitmapM120518a, "cachedBitmap.bitmap");
                Long l2 = DivTextRanger.this.lineHeight;
                DisplayMetrics metrics = DivTextRanger.this.metrics;
                Intrinsics.m151743i(metrics, "metrics");
                BitmapImageSpan bitmapImageSpanM121990t = divTextRanger.m121990t(spannableStringBuilder, image, bitmapM120518a, BaseDivViewExtensionsKt.m121336M0(l2, metrics, DivTextRanger.this.fontSizeUnit));
                long jLongValue = ((Number) image.start.mo124184c(DivTextRanger.this.resolver)).longValue();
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
                int i4 = i3 + this.index;
                DivTextRanger divTextRanger2 = DivTextRanger.this;
                int iM121988r = i4 + divTextRanger2.m121988r(divTextRanger2.additionalCharsBeforeImage, this.index);
                int i5 = iM121988r + 1;
                Object[] spans = DivTextRanger.this.sb.getSpans(iM121988r, i5, ImagePlaceholderSpan.class);
                Intrinsics.m151743i(spans, "getSpans(start, end, T::class.java)");
                DivTextRanger divTextRanger3 = DivTextRanger.this;
                for (Object obj : spans) {
                    divTextRanger3.sb.removeSpan((ImagePlaceholderSpan) obj);
                }
                DivTextRanger.this.sb.setSpan(bitmapImageSpanM121990t, iM121988r, i5, 18);
                TextView textView = DivTextRanger.this.textView;
                DivLineHeightTextView divLineHeightTextView = textView instanceof DivLineHeightTextView ? (DivLineHeightTextView) textView : null;
                if (divLineHeightTextView != null) {
                    divLineHeightTextView.m123768L(bitmapImageSpanM121990t);
                }
                Function1 function1 = DivTextRanger.this.textObserver;
                if (function1 != null) {
                    function1.invoke(DivTextRanger.this.sb);
                }
            }
        }

        /* JADX INFO: loaded from: classes3.dex */
        @Metadata(m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
        public /* synthetic */ class WhenMappings {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f133500a;

            /* JADX INFO: renamed from: b */
            public static final /* synthetic */ int[] f133501b;

            static {
                int[] iArr = new int[DivLineStyle.values().length];
                try {
                    iArr[DivLineStyle.SINGLE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[DivLineStyle.NONE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f133500a = iArr;
                int[] iArr2 = new int[DivText.Image.Accessibility.Type.values().length];
                try {
                    iArr2[DivText.Image.Accessibility.Type.NONE.ordinal()] = 1;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr2[DivText.Image.Accessibility.Type.BUTTON.ordinal()] = 2;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr2[DivText.Image.Accessibility.Type.IMAGE.ordinal()] = 3;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr2[DivText.Image.Accessibility.Type.TEXT.ordinal()] = 4;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr2[DivText.Image.Accessibility.Type.AUTO.ordinal()] = 5;
                } catch (NoSuchFieldError unused7) {
                }
                f133501b = iArr2;
            }
        }

        /* JADX WARN: Code duplicated, block: B:12:0x0090  */
        public DivTextRanger(DivTextBinder divTextBinder, BindingContext bindingContext, TextView textView, String text, long j3, DivSizeUnit fontSizeUnit, String str, Long l2, List list, List list2, List list3) {
            List listN;
            Intrinsics.m151744j(bindingContext, "bindingContext");
            Intrinsics.m151744j(textView, "textView");
            Intrinsics.m151744j(text, "text");
            Intrinsics.m151744j(fontSizeUnit, "fontSizeUnit");
            this.f133495r = divTextBinder;
            this.bindingContext = bindingContext;
            this.textView = textView;
            this.text = text;
            this.fontSize = j3;
            this.fontSizeUnit = fontSizeUnit;
            this.fontFamily = str;
            this.lineHeight = l2;
            this.ranges = list;
            this.actions = list2;
            Div2View divView = bindingContext.getDivView();
            this.divView = divView;
            this.resolver = bindingContext.getExpressionResolver();
            this.context = divView.getContext();
            this.metrics = divView.getResources().getDisplayMetrics();
            this.sb = new SpannableStringBuilder(text);
            if (list3 != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list3) {
                    if (((Number) ((DivText.Image) obj).start.mo124184c(this.resolver)).longValue() <= this.text.length()) {
                        arrayList.add(obj);
                    }
                }
                listN = CollectionsKt.m151116d1(arrayList, new Comparator() { // from class: com.yandex.div.core.view2.divs.DivTextBinder$DivTextRanger$special$$inlined$sortedBy$1
                    @Override // java.util.Comparator
                    public final int compare(Object obj2, Object obj3) {
                        return ComparisonsKt.m151394d((Long) ((DivText.Image) obj2).start.mo124184c(this.f133502b.resolver), (Long) ((DivText.Image) obj3).start.mo124184c(this.f133502b.resolver));
                    }
                });
                listN = listN == null ? CollectionsKt.m151042n() : listN;
            }
            this.images = listN;
        }

        /* JADX WARN: Code duplicated, block: B:90:0x0223  */
        /* JADX INFO: renamed from: o */
        private final void m121985o(SpannableStringBuilder spannableStringBuilder, DivText.Range range) {
            int i3;
            int i4;
            String str;
            long jLongValue = ((Number) range.start.mo124184c(this.resolver)).longValue();
            long j3 = jLongValue >> 31;
            int i5 = Integer.MIN_VALUE;
            if (j3 == 0 || j3 == -1) {
                i3 = (int) jLongValue;
            } else {
                KAssert kAssert = KAssert.f135472a;
                if (Assert.m123228q()) {
                    Assert.m123222k("Unable convert '" + jLongValue + "' to Int");
                }
                i3 = jLongValue > 0 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
            }
            int iH = RangesKt.m151907h(i3, this.text.length());
            long jLongValue2 = ((Number) range.end.mo124184c(this.resolver)).longValue();
            long j4 = jLongValue2 >> 31;
            if (j4 == 0 || j4 == -1) {
                i5 = (int) jLongValue2;
            } else {
                KAssert kAssert2 = KAssert.f135472a;
                if (Assert.m123228q()) {
                    Assert.m123222k("Unable convert '" + jLongValue2 + "' to Int");
                }
                if (jLongValue2 > 0) {
                    i5 = Integer.MAX_VALUE;
                }
            }
            int iH2 = RangesKt.m151907h(i5, this.text.length());
            if (iH > iH2) {
                return;
            }
            Expression expression = range.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_FONT_SIZE java.lang.String;
            if (expression != null) {
                long jLongValue3 = ((Number) expression.mo124184c(this.resolver)).longValue();
                DivSizeUnit divSizeUnit = (DivSizeUnit) range.fontSizeUnit.mo124184c(this.resolver);
                Long lValueOf = Long.valueOf(jLongValue3);
                DisplayMetrics metrics = this.metrics;
                Intrinsics.m151743i(metrics, "metrics");
                int iM121336M0 = BaseDivViewExtensionsKt.m121336M0(lValueOf, metrics, divSizeUnit);
                Long l2 = this.lineHeight;
                DisplayMetrics metrics2 = this.metrics;
                Intrinsics.m151743i(metrics2, "metrics");
                spannableStringBuilder.setSpan(new FontSizeSpan(iM121336M0, BaseDivViewExtensionsKt.m121336M0(l2, metrics2, divSizeUnit)), iH, iH2, 18);
            }
            Expression expression2 = range.fontFeatureSettings;
            if (expression2 != null && (str = (String) expression2.mo124184c(this.resolver)) != null) {
                spannableStringBuilder.setSpan(new FontFeatureSpan(str), iH, iH2, 18);
            }
            Expression expression3 = range.textColor;
            if (expression3 != null) {
                spannableStringBuilder.setSpan(new TextColorSpan(((Number) expression3.mo124184c(this.resolver)).intValue()), iH, iH2, 18);
            }
            Expression expression4 = range.letterSpacing;
            if (expression4 != null) {
                double dDoubleValue = ((Number) expression4.mo124184c(this.resolver)).doubleValue();
                Expression expression5 = range.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_FONT_SIZE java.lang.String;
                spannableStringBuilder.setSpan(new LetterSpacingSpan(((float) dDoubleValue) / (expression5 != null ? ((Number) expression5.mo124184c(this.resolver)).longValue() : this.fontSize)), iH, iH2, 18);
            }
            Expression expression6 = range.strike;
            if (expression6 != null) {
                int i6 = WhenMappings.f133500a[((DivLineStyle) expression6.mo124184c(this.resolver)).ordinal()];
                if (i6 == 1) {
                    spannableStringBuilder.setSpan(new StrikethroughSpan(), iH, iH2, 18);
                } else if (i6 == 2) {
                    spannableStringBuilder.setSpan(new NoStrikethroughSpan(), iH, iH2, 18);
                }
            }
            Expression expression7 = range.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.UNDERLINE java.lang.String;
            if (expression7 != null) {
                int i7 = WhenMappings.f133500a[((DivLineStyle) expression7.mo124184c(this.resolver)).ordinal()];
                if (i7 == 1) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), iH, iH2, 18);
                } else if (i7 == 2) {
                    spannableStringBuilder.setSpan(new NoUnderlineSpan(), iH, iH2, 18);
                }
            }
            Expression expression8 = range.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_FONT_WEIGHT java.lang.String;
            if (expression8 != null) {
                DivTypefaceResolver divTypefaceResolver = this.f133495r.typefaceResolver;
                String str2 = this.fontFamily;
                DivFontWeight divFontWeight = (DivFontWeight) expression8.mo124184c(this.resolver);
                Expression expression9 = range.fontWeightValue;
                spannableStringBuilder.setSpan(new TypefaceSpan(divTypefaceResolver.m121096a(str2, divFontWeight, expression9 != null ? (Long) expression9.mo124184c(this.resolver) : null)), iH, iH2, 18);
            }
            if (range.fontWeightValue != null) {
                DivTypefaceResolver divTypefaceResolver2 = this.f133495r.typefaceResolver;
                String str3 = this.fontFamily;
                Expression expression10 = range.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_FONT_WEIGHT java.lang.String;
                DivFontWeight divFontWeight2 = expression10 != null ? (DivFontWeight) expression10.mo124184c(this.resolver) : null;
                Expression expression11 = range.fontWeightValue;
                spannableStringBuilder.setSpan(new TypefaceSpan(divTypefaceResolver2.m121096a(str3, divFontWeight2, expression11 != null ? (Long) expression11.mo124184c(this.resolver) : null)), iH, iH2, 18);
            }
            List list = range.actions;
            if (list != null) {
                this.textView.setMovementMethod(LinkMovementMethod.getInstance());
                spannableStringBuilder.setSpan(new DivClickableSpan(this, list), iH, iH2, 18);
                ViewCompat.m27939n(this.textView);
            }
            if (range.border == null && range.background == null) {
                i4 = iH;
            } else {
                DivBackgroundSpan divBackgroundSpan = new DivBackgroundSpan(range.border, range.background);
                TextView textView = this.textView;
                if (textView instanceof DivLineHeightTextView) {
                    i4 = iH;
                    if (!m121989s((DivLineHeightTextView) textView, spannableStringBuilder, divBackgroundSpan, iH, iH2)) {
                        spannableStringBuilder.setSpan(divBackgroundSpan, i4, iH2, 18);
                        DivTextRangesBackgroundHelper textRoundedBgHelper = ((DivLineHeightTextView) this.textView).getTextRoundedBgHelper();
                        if (textRoundedBgHelper != null) {
                            textRoundedBgHelper.m120892a(divBackgroundSpan);
                        }
                    }
                } else {
                    i4 = iH;
                }
            }
            if (range.lineHeight != null || range.topOffset != null) {
                Expression expression12 = range.topOffset;
                Long l3 = expression12 != null ? (Long) expression12.mo124184c(this.resolver) : null;
                DisplayMetrics metrics3 = this.metrics;
                Intrinsics.m151743i(metrics3, "metrics");
                int iM121336M1 = BaseDivViewExtensionsKt.m121336M0(l3, metrics3, (DivSizeUnit) range.fontSizeUnit.mo124184c(this.resolver));
                Expression expression13 = range.lineHeight;
                Long l4 = expression13 != null ? (Long) expression13.mo124184c(this.resolver) : null;
                DisplayMetrics metrics4 = this.metrics;
                Intrinsics.m151743i(metrics4, "metrics");
                int iM121336M2 = BaseDivViewExtensionsKt.m121336M0(l4, metrics4, (DivSizeUnit) range.fontSizeUnit.mo124184c(this.resolver));
                Long l5 = this.lineHeight;
                DisplayMetrics metrics5 = this.metrics;
                Intrinsics.m151743i(metrics5, "metrics");
                spannableStringBuilder.setSpan(new LineHeightWithTopOffsetSpan(iM121336M1, iM121336M2, BaseDivViewExtensionsKt.m121336M0(l5, metrics5, this.fontSizeUnit)), i4, iH2, 18);
            }
            DivShadow divShadow = range.textShadow;
            if (divShadow != null) {
                DivTextBinder divTextBinder = this.f133495r;
                ExpressionResolver expressionResolver = this.resolver;
                DisplayMetrics displayMetrics = this.textView.getResources().getDisplayMetrics();
                Intrinsics.m151743i(displayMetrics, "textView.resources.displayMetrics");
                Expression expression14 = range.textColor;
                spannableStringBuilder.setSpan(new ShadowSpan(divTextBinder.m121953m0(divShadow, expressionResolver, displayMetrics, expression14 != null ? ((Number) expression14.mo124184c(this.resolver)).intValue() : this.textView.getCurrentTextColor())), i4, iH2, 18);
            }
        }

        /* JADX INFO: renamed from: p */
        private final List m121986p(int start) {
            List list = this.ranges;
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((DivText.Range) obj).actions != null) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : arrayList) {
                DivText.Range range = (DivText.Range) obj2;
                long j3 = start;
                if (((Number) range.start.mo124184c(this.resolver)).longValue() <= j3 && ((Number) range.end.mo124184c(this.resolver)).longValue() > j3) {
                    arrayList2.add(obj2);
                }
            }
            if (arrayList2.size() > 1) {
                DivActionTypedUtilsKt.m120136d(this.divView, new Throwable("Two or more clickable ranges intersect."));
            }
            DivText.Range range2 = (DivText.Range) CollectionsKt.m151154x0(arrayList2, 0);
            if (range2 != null) {
                return range2.actions;
            }
            return null;
        }

        /* JADX INFO: renamed from: q */
        private final int m121987q(Spannable spannable, int i3) {
            int i4 = i3 == 0 ? 0 : i3 - 1;
            FontSizeSpan[] fontSizeSpanArr = (FontSizeSpan[]) spannable.getSpans(i4, i4 + 1, FontSizeSpan.class);
            if (fontSizeSpanArr != null) {
                if (!(fontSizeSpanArr.length == 0)) {
                    return ((FontSizeSpan) ArraysKt.m150949O0(fontSizeSpanArr)).getFontSize();
                }
            }
            return MathKt.m151831d(this.textView.getTextSize());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: r */
        public final int m121988r(int[] iArr, int i3) {
            if (iArr != null) {
                return iArr[i3];
            }
            return 0;
        }

        /* JADX INFO: renamed from: s */
        private final boolean m121989s(DivLineHeightTextView divLineHeightTextView, SpannableStringBuilder spannableStringBuilder, DivBackgroundSpan divBackgroundSpan, int i3, int i4) {
            if (divLineHeightTextView.getTextRoundedBgHelper() == null) {
                divLineHeightTextView.setTextRoundedBgHelper$div_release(new DivTextRangesBackgroundHelper(divLineHeightTextView, this.resolver));
                return false;
            }
            DivTextRangesBackgroundHelper textRoundedBgHelper = divLineHeightTextView.getTextRoundedBgHelper();
            Intrinsics.m151741g(textRoundedBgHelper);
            return textRoundedBgHelper.m120897h(spannableStringBuilder, divBackgroundSpan, i3, i4);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: t */
        public final BitmapImageSpan m121990t(SpannableStringBuilder spannableStringBuilder, DivText.Image image, Bitmap bitmap, int i3) {
            int i4;
            String strMo151720u;
            Expression expression;
            DivFixedSize divFixedSize = image.height;
            DisplayMetrics metrics = this.metrics;
            Intrinsics.m151743i(metrics, "metrics");
            int iM121320E0 = BaseDivViewExtensionsKt.m121320E0(divFixedSize, metrics, this.resolver);
            long jLongValue = ((Number) image.start.mo124184c(this.resolver)).longValue();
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
            int iM121987q = m121987q(spannableStringBuilder, i4);
            final List listM121986p = m121986p(i4);
            BitmapImageSpan.OnAccessibilityClickAction onAccessibilityClickAction = listM121986p == null ? null : new BitmapImageSpan.OnAccessibilityClickAction() { // from class: com.yandex.div.core.view2.divs.o
                @Override // com.yandex.div.internal.spannable.BitmapImageSpan.OnAccessibilityClickAction
                /* JADX INFO: renamed from: a */
                public final void mo122100a() {
                    DivTextBinder.DivTextRanger.m121991u(this.f133715a, listM121986p);
                }
            };
            DivText.Image.Accessibility accessibility = image.accessibility;
            DivText.Image.Accessibility.Type type = accessibility != null ? accessibility.type : null;
            int i5 = type == null ? -1 : WhenMappings.f133501b[type.ordinal()];
            if (i5 == -1 || i5 == 1) {
                strMo151720u = "";
            } else if (i5 == 2) {
                strMo151720u = Reflection.m151767b(Button.class).mo151720u();
            } else if (i5 == 3) {
                strMo151720u = Reflection.m151767b(ImageView.class).mo151720u();
            } else if (i5 == 4) {
                strMo151720u = Reflection.m151767b(TextView.class).mo151720u();
            } else {
                if (i5 != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                strMo151720u = Reflection.m151767b(ImageView.class).mo151720u();
            }
            String str = strMo151720u == null ? "" : strMo151720u;
            Div2Context div2Context = this.context;
            DivFixedSize divFixedSize2 = image.width;
            DisplayMetrics metrics2 = this.metrics;
            Intrinsics.m151743i(metrics2, "metrics");
            int iM121320E1 = BaseDivViewExtensionsKt.m121320E0(divFixedSize2, metrics2, this.resolver);
            Expression expression2 = image.tintColor;
            Integer num = expression2 != null ? (Integer) expression2.mo124184c(this.resolver) : null;
            PorterDuff.Mode modeM121314B0 = BaseDivViewExtensionsKt.m121314B0((DivBlendMode) image.tintMode.mo124184c(this.resolver));
            DivText.Image.Accessibility accessibility2 = image.accessibility;
            return new BitmapImageSpan(div2Context, bitmap, i3, iM121987q, iM121320E1, iM121320E0, num, modeM121314B0, false, (accessibility2 == null || (expression = accessibility2.description) == null) ? null : (String) expression.mo124184c(this.resolver), str, onAccessibilityClickAction, BitmapImageSpan.AnchorPoint.BASELINE);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: u */
        public static final void m121991u(DivTextRanger this$0, List list) {
            Intrinsics.m151744j(this$0, "this$0");
            DivActionBinder divActionBinderMo120183p = this$0.divView.getDiv2Component().mo120183p();
            Intrinsics.m151743i(divActionBinderMo120183p, "divView.div2Component.actionBinder");
            divActionBinderMo120183p.m121441E(this$0.bindingContext, this$0.textView, list);
        }

        /* JADX INFO: renamed from: v */
        public final void m121992v(Function1 action) {
            Intrinsics.m151744j(action, "action");
            this.textObserver = action;
        }

        /* JADX INFO: renamed from: w */
        public final void m121993w() {
            int i3;
            int i4;
            int i5;
            int i6;
            DivTextRangesBackgroundHelper textRoundedBgHelper;
            TextView textView = this.textView;
            DivLineHeightTextView divLineHeightTextView = textView instanceof DivLineHeightTextView ? (DivLineHeightTextView) textView : null;
            if (divLineHeightTextView != null) {
                divLineHeightTextView.m123769M();
            }
            List list = this.ranges;
            if ((list == null || list.isEmpty()) && this.images.isEmpty()) {
                Function1 function1 = this.textObserver;
                if (function1 != null) {
                    function1.invoke(this.text);
                    return;
                }
                return;
            }
            TextView textView2 = this.textView;
            if ((textView2 instanceof DivLineHeightTextView) && (textRoundedBgHelper = ((DivLineHeightTextView) textView2).getTextRoundedBgHelper()) != null) {
                textRoundedBgHelper.m120898i();
            }
            List list2 = this.ranges;
            if (list2 != null) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    m121985o(this.sb, (DivText.Range) it.next());
                }
            }
            for (DivText.Image image : CollectionsKt.m151109W0(this.images)) {
                SpannableStringBuilder spannableStringBuilder = this.sb;
                long jLongValue = ((Number) image.start.mo124184c(this.resolver)).longValue();
                long j3 = jLongValue >> 31;
                if (j3 == 0 || j3 == -1) {
                    i6 = (int) jLongValue;
                } else {
                    KAssert kAssert = KAssert.f135472a;
                    if (Assert.m123228q()) {
                        Assert.m123222k("Unable convert '" + jLongValue + "' to Int");
                    }
                    i6 = jLongValue > 0 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
                }
                spannableStringBuilder.insert(i6, (CharSequence) "#");
            }
            Iterator it2 = this.images.iterator();
            int i7 = 0;
            int iM121988r = Integer.MIN_VALUE;
            while (it2.hasNext()) {
                Object next = it2.next();
                int i8 = i7 + 1;
                if (i7 < 0) {
                    CollectionsKt.m151052x();
                }
                DivText.Image image2 = (DivText.Image) next;
                int[] iArr = this.additionalCharsBeforeImage;
                if (iArr != null) {
                    if (i7 <= 0) {
                        iArr = null;
                    }
                    if (iArr != null) {
                        iArr[i7] = iArr[i7 - 1];
                    }
                }
                Iterator it3 = it2;
                long jLongValue2 = ((Number) image2.start.mo124184c(this.resolver)).longValue();
                long j4 = jLongValue2 >> 31;
                if (j4 == 0 || j4 == -1) {
                    i4 = (int) jLongValue2;
                } else {
                    KAssert kAssert2 = KAssert.f135472a;
                    if (Assert.m123228q()) {
                        Assert.m123222k("Unable convert '" + jLongValue2 + "' to Int");
                    }
                    i4 = jLongValue2 > 0 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
                }
                int i9 = i4 + i7;
                int iM121988r2 = m121988r(this.additionalCharsBeforeImage, i7) + i9;
                if (iM121988r2 > 0) {
                    i5 = 1;
                    boolean z2 = CharsKt.m157862c(this.sb.charAt(iM121988r2 + (-1))) ? false : true;
                    if (iM121988r2 == iM121988r + i5 && z2) {
                        this.sb.insert(iM121988r2, (CharSequence) "\u2060");
                        int[] iArr2 = this.additionalCharsBeforeImage;
                        if (iArr2 == null) {
                            iArr2 = new int[this.images.size()];
                            this.additionalCharsBeforeImage = iArr2;
                        }
                        iArr2[i7] = iArr2[i7] + 1;
                    }
                    iM121988r = i9 + m121988r(this.additionalCharsBeforeImage, i7);
                    i7 = i8;
                    it2 = it3;
                } else {
                    i5 = 1;
                }
                if (iM121988r2 == iM121988r + i5) {
                }
                iM121988r = i9 + m121988r(this.additionalCharsBeforeImage, i7);
                i7 = i8;
                it2 = it3;
            }
            int i10 = 0;
            for (Object obj : this.images) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.m151052x();
                }
                DivText.Image image3 = (DivText.Image) obj;
                DivFixedSize divFixedSize = image3.width;
                DisplayMetrics metrics = this.metrics;
                Intrinsics.m151743i(metrics, "metrics");
                int iM121320E0 = BaseDivViewExtensionsKt.m121320E0(divFixedSize, metrics, this.resolver);
                DivFixedSize divFixedSize2 = image3.height;
                DisplayMetrics metrics2 = this.metrics;
                Intrinsics.m151743i(metrics2, "metrics");
                int iM121320E1 = BaseDivViewExtensionsKt.m121320E0(divFixedSize2, metrics2, this.resolver);
                long jLongValue3 = ((Number) image3.start.mo124184c(this.resolver)).longValue();
                long j5 = jLongValue3 >> 31;
                if (j5 == 0 || j5 == -1) {
                    i3 = (int) jLongValue3;
                } else {
                    KAssert kAssert3 = KAssert.f135472a;
                    if (Assert.m123228q()) {
                        Assert.m123222k("Unable convert '" + jLongValue3 + "' to Int");
                    }
                    i3 = jLongValue3 > 0 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
                }
                int iM121988r3 = i3 + i10 + m121988r(this.additionalCharsBeforeImage, i10);
                int iM121987q = m121987q(this.sb, iM121988r3);
                Long l2 = this.lineHeight;
                DisplayMetrics metrics3 = this.metrics;
                Intrinsics.m151743i(metrics3, "metrics");
                this.sb.setSpan(new ImagePlaceholderSpan(iM121320E0, iM121320E1, BaseDivViewExtensionsKt.m121336M0(l2, metrics3, this.fontSizeUnit), iM121987q), iM121988r3, iM121988r3 + 1, 18);
                i10 = i11;
            }
            List list3 = this.actions;
            if (list3 != null) {
                this.textView.setMovementMethod(LinkMovementMethod.getInstance());
                this.sb.setSpan(new DivClickableSpan(this, list3), 0, this.sb.length(), 18);
            }
            Function1 function2 = this.textObserver;
            if (function2 != null) {
                function2.invoke(this.sb);
            }
            List list4 = this.images;
            DivTextBinder divTextBinder = this.f133495r;
            int i12 = 0;
            for (Object obj2 : list4) {
                int i13 = i12 + 1;
                if (i12 < 0) {
                    CollectionsKt.m151052x();
                }
                LoadReference loadReferenceLoadImage = divTextBinder.imageLoader.loadImage(((Uri) ((DivText.Image) obj2).url.mo124184c(this.resolver)).toString(), new ImageCallback(i12));
                Intrinsics.m151743i(loadReferenceLoadImage, "imageLoader.loadImage(im…(), ImageCallback(index))");
                this.divView.m120986C(loadReferenceLoadImage, this.textView);
                i12 = i13;
            }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f133503a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f133504b;

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ int[] f133505c;

        static {
            int[] iArr = new int[DivAlignmentHorizontal.values().length];
            try {
                iArr[DivAlignmentHorizontal.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DivAlignmentHorizontal.CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DivAlignmentHorizontal.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DivAlignmentHorizontal.START.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[DivAlignmentHorizontal.END.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f133503a = iArr;
            int[] iArr2 = new int[DivLineStyle.values().length];
            try {
                iArr2[DivLineStyle.SINGLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[DivLineStyle.NONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            f133504b = iArr2;
            int[] iArr3 = new int[DivRadialGradientRelativeRadius.Value.values().length];
            try {
                iArr3[DivRadialGradientRelativeRadius.Value.FARTHEST_CORNER.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[DivRadialGradientRelativeRadius.Value.NEAREST_CORNER.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[DivRadialGradientRelativeRadius.Value.FARTHEST_SIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[DivRadialGradientRelativeRadius.Value.NEAREST_SIDE.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
            f133505c = iArr3;
        }
    }

    public DivTextBinder(DivBaseBinder baseBinder, DivTypefaceResolver typefaceResolver, DivImageLoader imageLoader, boolean z2) {
        Intrinsics.m151744j(baseBinder, "baseBinder");
        Intrinsics.m151744j(typefaceResolver, "typefaceResolver");
        Intrinsics.m151744j(imageLoader, "imageLoader");
        this.baseBinder = baseBinder;
        this.typefaceResolver = typefaceResolver;
        this.imageLoader = imageLoader;
        this.isHyphenationEnabled = z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public final void m121903A(TextView textView, String str) {
        if (TextViewsKt.m123771a()) {
            int hyphenationFrequency = textView.getHyphenationFrequency();
            int i3 = 0;
            if (this.isHyphenationEnabled && TextUtils.indexOf((CharSequence) str, (char) 173, 0, Math.min(str.length(), 10)) > 0) {
                i3 = 1;
            }
            if (hyphenationFrequency != i3) {
                textView.setHyphenationFrequency(i3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B */
    public final void m121904B(final TextView textView, final long j3, final List list) {
        if (!ViewsKt.m120820d(textView) || textView.isLayoutRequested()) {
            textView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.yandex.div.core.view2.divs.DivTextBinder$applyLinearTextGradientColor$$inlined$doOnActualLayout$1
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
                    Intrinsics.m151744j(view, "view");
                    view.removeOnLayoutChangeListener(this);
                    textView.getPaint().setShader(LinearGradientDrawable.INSTANCE.m123301a(j3, CollectionsKt.m151135n1(list), this.m121951l0(textView), (textView.getHeight() - textView.getPaddingBottom()) - textView.getPaddingTop()));
                }
            });
        } else {
            textView.getPaint().setShader(LinearGradientDrawable.INSTANCE.m123301a(j3, CollectionsKt.m151135n1(list), m121951l0(textView), (textView.getHeight() - textView.getPaddingBottom()) - textView.getPaddingTop()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public final void m121905C(DivLineHeightTextView divLineHeightTextView, Long l2, Long l3) {
        int i3;
        AdaptiveMaxLines adaptiveMaxLines = divLineHeightTextView.getAdaptiveMaxLines();
        if (adaptiveMaxLines != null) {
            adaptiveMaxLines.m122572l();
        }
        int i4 = Integer.MIN_VALUE;
        int i5 = Integer.MAX_VALUE;
        if (l2 == null || l3 == null) {
            if (l2 != null) {
                long jLongValue = l2.longValue();
                long j3 = jLongValue >> 31;
                if (j3 == 0 || j3 == -1) {
                    i4 = (int) jLongValue;
                } else {
                    KAssert kAssert = KAssert.f135472a;
                    if (Assert.m123228q()) {
                        Assert.m123222k("Unable convert '" + jLongValue + "' to Int");
                    }
                    if (jLongValue > 0) {
                        i4 = Integer.MAX_VALUE;
                    }
                }
                i5 = i4;
            }
            divLineHeightTextView.setMaxLines(i5);
            return;
        }
        AdaptiveMaxLines adaptiveMaxLines2 = new AdaptiveMaxLines(divLineHeightTextView);
        long jLongValue2 = l2.longValue();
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
        long jLongValue3 = l3.longValue();
        long j5 = jLongValue3 >> 31;
        if (j5 == 0 || j5 == -1) {
            i4 = (int) jLongValue3;
        } else {
            KAssert kAssert3 = KAssert.f135472a;
            if (Assert.m123228q()) {
                Assert.m123222k("Unable convert '" + jLongValue3 + "' to Int");
            }
            if (jLongValue3 > 0) {
                i4 = Integer.MAX_VALUE;
            }
        }
        adaptiveMaxLines2.m122571i(new AdaptiveMaxLines.Params(i3, i4));
        divLineHeightTextView.setAdaptiveMaxLines$div_release(adaptiveMaxLines2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public final void m121906D(DivLineHeightTextView divLineHeightTextView, String str) {
        if (str == null) {
            str = "…";
        }
        divLineHeightTextView.setEllipsis(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E */
    public final void m121907E(TextView textView, String str) {
        textView.setText(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public final void m121908F(final TextView textView, final RadialGradientDrawable.Radius radius, final RadialGradientDrawable.Center center, final RadialGradientDrawable.Center center2, final List list) {
        if (!ViewsKt.m120820d(textView) || textView.isLayoutRequested()) {
            textView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.yandex.div.core.view2.divs.DivTextBinder$applyRadialTextGradientColor$$inlined$doOnActualLayout$1
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
                    Intrinsics.m151744j(view, "view");
                    view.removeOnLayoutChangeListener(this);
                    textView.getPaint().setShader(RadialGradientDrawable.INSTANCE.m123320d(radius, center, center2, CollectionsKt.m151135n1(list), this.m121951l0(textView), (textView.getHeight() - textView.getPaddingBottom()) - textView.getPaddingTop()));
                }
            });
        } else {
            textView.getPaint().setShader(RadialGradientDrawable.INSTANCE.m123320d(radius, center, center2, CollectionsKt.m151135n1(list), m121951l0(textView), (textView.getHeight() - textView.getPaddingBottom()) - textView.getPaddingTop()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public final void m121909G(final EllipsizedTextView ellipsizedTextView, BindingContext bindingContext, DivText divText) {
        DivText.Ellipsis ellipsis = divText.ellipsis;
        if (ellipsis == null) {
            ellipsizedTextView.setEllipsis("…");
            return;
        }
        ExpressionResolver expressionResolver = bindingContext.getExpressionResolver();
        String str = (String) ellipsis.text.mo124184c(expressionResolver);
        long jLongValue = ((Number) divText.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_FONT_SIZE java.lang.String.mo124184c(expressionResolver)).longValue();
        DivSizeUnit divSizeUnit = (DivSizeUnit) divText.fontSizeUnit.mo124184c(expressionResolver);
        Expression expression = divText.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_FONT_FAMILY java.lang.String;
        String str2 = expression != null ? (String) expression.mo124184c(expressionResolver) : null;
        Expression expression2 = divText.lineHeight;
        DivTextRanger divTextRanger = new DivTextRanger(this, bindingContext, ellipsizedTextView, str, jLongValue, divSizeUnit, str2, expression2 != null ? (Long) expression2.mo124184c(expressionResolver) : null, ellipsis.ranges, ellipsis.actions, ellipsis.images);
        divTextRanger.m121992v(new Function1<CharSequence, Unit>() { // from class: com.yandex.div.core.view2.divs.DivTextBinder$applyRichEllipsis$1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121994b(CharSequence text) {
                Intrinsics.m151744j(text, "text");
                ellipsizedTextView.setEllipsis(text);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121994b((CharSequence) obj);
                return Unit.f175455a;
            }
        });
        divTextRanger.m121993w();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H */
    public final void m121910H(final TextView textView, BindingContext bindingContext, DivText divText) {
        ExpressionResolver expressionResolver = bindingContext.getExpressionResolver();
        String str = (String) divText.text.mo124184c(expressionResolver);
        long jLongValue = ((Number) divText.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_FONT_SIZE java.lang.String.mo124184c(expressionResolver)).longValue();
        DivSizeUnit divSizeUnit = (DivSizeUnit) divText.fontSizeUnit.mo124184c(expressionResolver);
        Expression expression = divText.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_FONT_FAMILY java.lang.String;
        String str2 = expression != null ? (String) expression.mo124184c(expressionResolver) : null;
        Expression expression2 = divText.lineHeight;
        DivTextRanger divTextRanger = new DivTextRanger(this, bindingContext, textView, str, jLongValue, divSizeUnit, str2, expression2 != null ? (Long) expression2.mo124184c(expressionResolver) : null, divText.ranges, null, divText.images);
        divTextRanger.m121992v(new Function1<CharSequence, Unit>() { // from class: com.yandex.div.core.view2.divs.DivTextBinder$applyRichText$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121995b(CharSequence text) {
                Intrinsics.m151744j(text, "text");
                textView.setText(text, TextView.BufferType.NORMAL);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121995b((CharSequence) obj);
                return Unit.f175455a;
            }
        });
        divTextRanger.m121993w();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I */
    public final void m121911I(TextView textView, boolean z2) {
        textView.setTextIsSelectable(z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J */
    public final void m121912J(TextView textView, DivLineStyle divLineStyle) {
        int i3 = WhenMappings.f133504b[divLineStyle.ordinal()];
        if (i3 == 1) {
            textView.setPaintFlags(textView.getPaintFlags() | 16);
        } else {
            if (i3 != 2) {
                return;
            }
            textView.setPaintFlags(textView.getPaintFlags() & (-17));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K */
    public final void m121913K(TextView textView, DivAlignmentHorizontal divAlignmentHorizontal, DivAlignmentVertical divAlignmentVertical) {
        textView.setGravity(BaseDivViewExtensionsKt.m121333L(divAlignmentHorizontal, divAlignmentVertical));
        int i3 = WhenMappings.f133503a[divAlignmentHorizontal.ordinal()];
        int i4 = 5;
        if (i3 != 1) {
            if (i3 == 2) {
                i4 = 4;
            } else if (i3 == 3 || (i3 != 4 && i3 == 5)) {
                i4 = 6;
            }
        }
        textView.setTextAlignment(i4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L */
    public final void m121914L(TextView textView, int i3, Integer num) {
        textView.setTextColor(new ColorStateList(new int[][]{new int[]{R.attr.state_focused}, new int[0]}, new int[]{num != null ? num.intValue() : i3, i3}));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M */
    public final void m121915M(TextView textView, ShadowSpan.ShadowParams shadowParams) {
        DivViewWrapper divViewWrapper;
        if (shadowParams == null) {
            ViewParent parent = textView.getParent();
            divViewWrapper = parent instanceof DivViewWrapper ? (DivViewWrapper) parent : null;
            if (divViewWrapper != null) {
                divViewWrapper.setClipChildren(true);
                divViewWrapper.setClipToPadding(true);
            }
            textView.setClipToOutline(true);
            textView.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            return;
        }
        ViewParent parent2 = textView.getParent();
        divViewWrapper = parent2 instanceof DivViewWrapper ? (DivViewWrapper) parent2 : null;
        if (divViewWrapper != null) {
            divViewWrapper.setClipChildren(false);
            divViewWrapper.setClipToPadding(false);
        }
        textView.setClipToOutline(false);
        textView.setShadowLayer(shadowParams.getRadius(), shadowParams.getOffsetX(), shadowParams.getOffsetY(), shadowParams.getColor());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N */
    public final void m121916N(TextView textView, String str, DivFontWeight divFontWeight, Long l2) {
        textView.setTypeface(this.typefaceResolver.m121096a(str, divFontWeight, l2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O */
    public final void m121917O(TextView textView, DivLineStyle divLineStyle) {
        int i3 = WhenMappings.f133504b[divLineStyle.ordinal()];
        if (i3 == 1) {
            textView.setPaintFlags(textView.getPaintFlags() | 8);
        } else {
            if (i3 != 2) {
                return;
            }
            textView.setPaintFlags(textView.getPaintFlags() & (-9));
        }
    }

    /* JADX INFO: renamed from: P */
    private final void m121918P(DivLineHeightTextView divLineHeightTextView, DivText divText, DivText divText2, ExpressionResolver expressionResolver) {
        if (ExpressionsKt.m124197a(divText.autoEllipsize, divText2 != null ? divText2.autoEllipsize : null)) {
            return;
        }
        Expression expression = divText.autoEllipsize;
        m121967x(divLineHeightTextView, expression != null ? ((Boolean) expression.mo124184c(expressionResolver)).booleanValue() : false);
    }

    /* JADX INFO: renamed from: Q */
    private final void m121919Q(DivLineHeightTextView divLineHeightTextView, BindingContext bindingContext, DivText divText, DivText divText2) {
        DivText.Ellipsis ellipsis = divText.ellipsis;
        if ((ellipsis != null ? ellipsis.ranges : null) == null) {
            if ((ellipsis != null ? ellipsis.images : null) == null) {
                if ((ellipsis != null ? ellipsis.actions : null) == null) {
                    m121925W(divLineHeightTextView, ellipsis, divText2 != null ? divText2.ellipsis : null, bindingContext.getExpressionResolver());
                    return;
                }
            }
        }
        m121928Z(divLineHeightTextView, bindingContext, divText);
    }

    /* JADX INFO: renamed from: R */
    private final void m121920R(final DivLineHeightTextView divLineHeightTextView, final DivText divText, DivText divText2, final ExpressionResolver expressionResolver) {
        if (ExpressionsKt.m124197a(divText.fontFeatureSettings, divText2 != null ? divText2.fontFeatureSettings : null)) {
            return;
        }
        Expression expression = divText.fontFeatureSettings;
        m121968y(divLineHeightTextView, expression != null ? (String) expression.mo124184c(expressionResolver) : null);
        if (ExpressionsKt.m124201e(divText.fontFeatureSettings)) {
            return;
        }
        Function1<Object, Unit> function1 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivTextBinder$bindFontFeatureSettings$callback$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121996b(Object obj) {
                Intrinsics.m151744j(obj, "<anonymous parameter 0>");
                DivTextBinder divTextBinder = this.f133518g;
                DivLineHeightTextView divLineHeightTextView2 = divLineHeightTextView;
                Expression expression2 = divText.fontFeatureSettings;
                divTextBinder.m121968y(divLineHeightTextView2, expression2 != null ? (String) expression2.mo124184c(expressionResolver) : null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121996b(obj);
                return Unit.f175455a;
            }
        };
        Expression expression2 = divText.fontFeatureSettings;
        divLineHeightTextView.mo120776c(expression2 != null ? expression2.mo124186f(expressionResolver, function1) : null);
    }

    /* JADX INFO: renamed from: S */
    private final void m121921S(final DivLineHeightTextView divLineHeightTextView, final DivText divText, DivText divText2, final ExpressionResolver expressionResolver) {
        if (ExpressionsKt.m124197a(divText.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_FONT_SIZE java.lang.String, divText2 != null ? divText2.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_FONT_SIZE java.lang.String : null)) {
            if (ExpressionsKt.m124197a(divText.fontSizeUnit, divText2 != null ? divText2.fontSizeUnit : null)) {
                if (ExpressionsKt.m124197a(divText.letterSpacing, divText2 != null ? divText2.letterSpacing : null)) {
                    return;
                }
            }
        }
        m121969z(divLineHeightTextView, ((Number) divText.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_FONT_SIZE java.lang.String.mo124184c(expressionResolver)).longValue(), (DivSizeUnit) divText.fontSizeUnit.mo124184c(expressionResolver), ((Number) divText.letterSpacing.mo124184c(expressionResolver)).doubleValue());
        if (ExpressionsKt.m124199c(divText.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_FONT_SIZE java.lang.String) && ExpressionsKt.m124199c(divText.fontSizeUnit) && ExpressionsKt.m124199c(divText.letterSpacing)) {
            return;
        }
        Function1<Object, Unit> function1 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivTextBinder$bindFontSize$callback$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121997b(Object obj) {
                Intrinsics.m151744j(obj, "<anonymous parameter 0>");
                this.f133522g.m121969z(divLineHeightTextView, ((Number) divText.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_FONT_SIZE java.lang.String.mo124184c(expressionResolver)).longValue(), (DivSizeUnit) divText.fontSizeUnit.mo124184c(expressionResolver), ((Number) divText.letterSpacing.mo124184c(expressionResolver)).doubleValue());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121997b(obj);
                return Unit.f175455a;
            }
        };
        divLineHeightTextView.mo120776c(divText.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_FONT_SIZE java.lang.String.mo124186f(expressionResolver, function1));
        divLineHeightTextView.mo120776c(divText.fontSizeUnit.mo124186f(expressionResolver, function1));
        divLineHeightTextView.mo120776c(divText.letterSpacing.mo124186f(expressionResolver, function1));
    }

    /* JADX INFO: renamed from: T */
    private final void m121922T(final DivLineHeightTextView divLineHeightTextView, final BindingContext bindingContext, final DivText divText, DivText divText2, final ExpressionResolver expressionResolver) {
        if (ExpressionsKt.m124197a(divText.lineHeight, divText2 != null ? divText2.lineHeight : null)) {
            if (ExpressionsKt.m124197a(divText.fontSizeUnit, divText2 != null ? divText2.fontSizeUnit : null)) {
                return;
            }
        }
        Expression expression = divText.lineHeight;
        BaseDivViewExtensionsKt.m121382p(divLineHeightTextView, expression != null ? (Long) expression.mo124184c(expressionResolver) : null, (DivSizeUnit) divText.fontSizeUnit.mo124184c(expressionResolver));
        if (ExpressionsKt.m124201e(divText.lineHeight) && ExpressionsKt.m124199c(divText.fontSizeUnit)) {
            return;
        }
        Function1<Object, Unit> function1 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivTextBinder$bindLineHeight$callback$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121998b(Object obj) {
                Intrinsics.m151744j(obj, "<anonymous parameter 0>");
                DivLineHeightTextView divLineHeightTextView2 = divLineHeightTextView;
                Expression expression2 = divText.lineHeight;
                BaseDivViewExtensionsKt.m121382p(divLineHeightTextView2, expression2 != null ? (Long) expression2.mo124184c(expressionResolver) : null, (DivSizeUnit) divText.fontSizeUnit.mo124184c(expressionResolver));
                DivText divText3 = divText;
                if (divText3.ranges == null && divText3.images == null) {
                    return;
                }
                this.m121910H(divLineHeightTextView, bindingContext, divText3);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121998b(obj);
                return Unit.f175455a;
            }
        };
        Expression expression2 = divText.lineHeight;
        divLineHeightTextView.mo120776c(expression2 != null ? expression2.mo124186f(expressionResolver, function1) : null);
        divLineHeightTextView.mo120776c(divText.fontSizeUnit.mo124186f(expressionResolver, function1));
    }

    /* JADX INFO: renamed from: U */
    private final void m121923U(final DivLineHeightTextView divLineHeightTextView, final DivLinearGradient divLinearGradient, DivTextGradient divTextGradient, final ExpressionResolver expressionResolver) {
        if (divTextGradient instanceof DivTextGradient.Linear) {
            DivTextGradient.Linear linear = (DivTextGradient.Linear) divTextGradient;
            if (ExpressionsKt.m124197a(divLinearGradient.angle, linear.getValue().angle) && ExpressionsKt.m124198b(divLinearGradient.colors, linear.getValue().colors)) {
                return;
            }
        }
        m121904B(divLineHeightTextView, ((Number) divLinearGradient.angle.mo124184c(expressionResolver)).longValue(), divLinearGradient.colors.mo124178a(expressionResolver));
        if (ExpressionsKt.m124199c(divLinearGradient.angle) && ExpressionsKt.m124200d(divLinearGradient.colors)) {
            return;
        }
        Function1<Object, Unit> function1 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivTextBinder$bindLinearTextGradient$callback$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121999b(Object obj) {
                Intrinsics.m151744j(obj, "<anonymous parameter 0>");
                this.f133531g.m121904B(divLineHeightTextView, ((Number) divLinearGradient.angle.mo124184c(expressionResolver)).longValue(), divLinearGradient.colors.mo124178a(expressionResolver));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121999b(obj);
                return Unit.f175455a;
            }
        };
        divLineHeightTextView.mo120776c(divLinearGradient.angle.mo124186f(expressionResolver, function1));
        divLineHeightTextView.mo120776c(divLinearGradient.colors.mo124179b(expressionResolver, function1));
    }

    /* JADX INFO: renamed from: V */
    private final void m121924V(final DivLineHeightTextView divLineHeightTextView, final DivText divText, DivText divText2, final ExpressionResolver expressionResolver) {
        if (ExpressionsKt.m124197a(divText.maxLines, divText2 != null ? divText2.maxLines : null)) {
            if (ExpressionsKt.m124197a(divText.minHiddenLines, divText2 != null ? divText2.minHiddenLines : null)) {
                return;
            }
        }
        Expression expression = divText.maxLines;
        Long l2 = expression != null ? (Long) expression.mo124184c(expressionResolver) : null;
        Expression expression2 = divText.minHiddenLines;
        m121905C(divLineHeightTextView, l2, expression2 != null ? (Long) expression2.mo124184c(expressionResolver) : null);
        if (ExpressionsKt.m124201e(divText.maxLines) && ExpressionsKt.m124201e(divText.minHiddenLines)) {
            return;
        }
        Function1<Object, Unit> function1 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivTextBinder$bindMaxLines$callback$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m122000b(Object obj) {
                Intrinsics.m151744j(obj, "<anonymous parameter 0>");
                DivTextBinder divTextBinder = this.f133535g;
                DivLineHeightTextView divLineHeightTextView2 = divLineHeightTextView;
                Expression expression3 = divText.maxLines;
                Long l3 = expression3 != null ? (Long) expression3.mo124184c(expressionResolver) : null;
                Expression expression4 = divText.minHiddenLines;
                divTextBinder.m121905C(divLineHeightTextView2, l3, expression4 != null ? (Long) expression4.mo124184c(expressionResolver) : null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m122000b(obj);
                return Unit.f175455a;
            }
        };
        Expression expression3 = divText.maxLines;
        divLineHeightTextView.mo120776c(expression3 != null ? expression3.mo124186f(expressionResolver, function1) : null);
        Expression expression4 = divText.minHiddenLines;
        divLineHeightTextView.mo120776c(expression4 != null ? expression4.mo124186f(expressionResolver, function1) : null);
    }

    /* JADX INFO: renamed from: W */
    private final void m121925W(final DivLineHeightTextView divLineHeightTextView, DivText.Ellipsis ellipsis, DivText.Ellipsis ellipsis2, ExpressionResolver expressionResolver) {
        Expression expression;
        Expression expression2;
        Disposable disposableMo124186f = null;
        if (ExpressionsKt.m124197a(ellipsis != null ? ellipsis.text : null, ellipsis2 != null ? ellipsis2.text : null)) {
            return;
        }
        m121906D(divLineHeightTextView, (ellipsis == null || (expression2 = ellipsis.text) == null) ? null : (String) expression2.mo124184c(expressionResolver));
        if (ExpressionsKt.m124201e(ellipsis != null ? ellipsis.text : null)) {
            if (ExpressionsKt.m124201e(ellipsis != null ? ellipsis.text : null)) {
                return;
            }
        }
        if (ellipsis != null && (expression = ellipsis.text) != null) {
            disposableMo124186f = expression.mo124186f(expressionResolver, new Function1<String, Unit>() { // from class: com.yandex.div.core.view2.divs.DivTextBinder$bindPlainEllipsis$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((String) obj);
                    return Unit.f175455a;
                }

                public final void invoke(String ellipsis3) {
                    Intrinsics.m151744j(ellipsis3, "ellipsis");
                    this.f133539g.m121906D(divLineHeightTextView, ellipsis3);
                }
            });
        }
        divLineHeightTextView.mo120776c(disposableMo124186f);
    }

    /* JADX INFO: renamed from: X */
    private final void m121926X(final DivLineHeightTextView divLineHeightTextView, DivText divText, DivText divText2, ExpressionResolver expressionResolver) {
        if (ExpressionsKt.m124197a(divText.text, divText2 != null ? divText2.text : null)) {
            return;
        }
        m121907E(divLineHeightTextView, (String) divText.text.mo124184c(expressionResolver));
        m121903A(divLineHeightTextView, (String) divText.text.mo124184c(expressionResolver));
        if (ExpressionsKt.m124199c(divText.text) && ExpressionsKt.m124199c(divText.text)) {
            return;
        }
        divLineHeightTextView.mo120776c(divText.text.mo124186f(expressionResolver, new Function1<String, Unit>() { // from class: com.yandex.div.core.view2.divs.DivTextBinder$bindPlainText$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return Unit.f175455a;
            }

            public final void invoke(String text) {
                Intrinsics.m151744j(text, "text");
                this.f133541g.m121907E(divLineHeightTextView, text);
                this.f133541g.m121903A(divLineHeightTextView, text);
            }
        }));
    }

    /* JADX INFO: renamed from: Y */
    private final void m121927Y(final DivLineHeightTextView divLineHeightTextView, final DivRadialGradient divRadialGradient, DivTextGradient divTextGradient, final ExpressionResolver expressionResolver) {
        if (divTextGradient instanceof DivTextGradient.Radial) {
            DivTextGradient.Radial radial = (DivTextGradient.Radial) divTextGradient;
            if (Intrinsics.m151739e(divRadialGradient.radius, radial.getValue().radius) && Intrinsics.m151739e(divRadialGradient.centerX, radial.getValue().centerX) && Intrinsics.m151739e(divRadialGradient.centerY, radial.getValue().centerY) && ExpressionsKt.m124198b(divRadialGradient.colors, radial.getValue().colors)) {
                return;
            }
        }
        final DisplayMetrics displayMetrics = divLineHeightTextView.getResources().getDisplayMetrics();
        DivRadialGradientRadius divRadialGradientRadius = divRadialGradient.radius;
        Intrinsics.m151743i(displayMetrics, "displayMetrics");
        m121908F(divLineHeightTextView, m121957o0(divRadialGradientRadius, displayMetrics, expressionResolver), m121955n0(divRadialGradient.centerX, displayMetrics, expressionResolver), m121955n0(divRadialGradient.centerY, displayMetrics, expressionResolver), divRadialGradient.colors.mo124178a(expressionResolver));
        if (ExpressionsKt.m124200d(divRadialGradient.colors)) {
            return;
        }
        divLineHeightTextView.mo120776c(divRadialGradient.colors.mo124179b(expressionResolver, new Function1<List<? extends Integer>, Unit>() { // from class: com.yandex.div.core.view2.divs.DivTextBinder$bindRadialTextGradient$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m122001b(List colors) {
                Intrinsics.m151744j(colors, "colors");
                DivTextBinder divTextBinder = this.f133543g;
                DivLineHeightTextView divLineHeightTextView2 = divLineHeightTextView;
                DivRadialGradientRadius divRadialGradientRadius2 = divRadialGradient.radius;
                DisplayMetrics displayMetrics2 = displayMetrics;
                Intrinsics.m151743i(displayMetrics2, "displayMetrics");
                RadialGradientDrawable.Radius radiusM121957o0 = divTextBinder.m121957o0(divRadialGradientRadius2, displayMetrics2, expressionResolver);
                DivTextBinder divTextBinder2 = this.f133543g;
                DivRadialGradientCenter divRadialGradientCenter = divRadialGradient.centerX;
                DisplayMetrics displayMetrics3 = displayMetrics;
                Intrinsics.m151743i(displayMetrics3, "displayMetrics");
                RadialGradientDrawable.Center centerM121955n0 = divTextBinder2.m121955n0(divRadialGradientCenter, displayMetrics3, expressionResolver);
                DivTextBinder divTextBinder3 = this.f133543g;
                DivRadialGradientCenter divRadialGradientCenter2 = divRadialGradient.centerY;
                DisplayMetrics displayMetrics4 = displayMetrics;
                Intrinsics.m151743i(displayMetrics4, "displayMetrics");
                divTextBinder.m121908F(divLineHeightTextView2, radiusM121957o0, centerM121955n0, divTextBinder3.m121955n0(divRadialGradientCenter2, displayMetrics4, expressionResolver), colors);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m122001b((List) obj);
                return Unit.f175455a;
            }
        }));
    }

    /* JADX INFO: renamed from: Z */
    private final void m121928Z(final DivLineHeightTextView divLineHeightTextView, final BindingContext bindingContext, final DivText divText) {
        DivStroke divStroke;
        Expression expression;
        DivStroke divStroke2;
        Expression expression2;
        m121909G(divLineHeightTextView, bindingContext, divText);
        DivText.Ellipsis ellipsis = divText.ellipsis;
        if (ellipsis == null) {
            return;
        }
        ExpressionResolver expressionResolver = bindingContext.getExpressionResolver();
        Function1<Object, Unit> function1 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivTextBinder$bindRichEllipsis$callback$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m122002b(Object obj) {
                Intrinsics.m151744j(obj, "<anonymous parameter 0>");
                this.f133548g.m121909G(divLineHeightTextView, bindingContext, divText);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m122002b(obj);
                return Unit.f175455a;
            }
        };
        divLineHeightTextView.mo120776c(ellipsis.text.mo124186f(expressionResolver, function1));
        List<DivText.Range> list = ellipsis.ranges;
        if (list != null) {
            for (DivText.Range range : list) {
                divLineHeightTextView.mo120776c(range.start.mo124186f(expressionResolver, function1));
                divLineHeightTextView.mo120776c(range.end.mo124186f(expressionResolver, function1));
                Expression expression3 = range.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_FONT_SIZE java.lang.String;
                divLineHeightTextView.mo120776c(expression3 != null ? expression3.mo124186f(expressionResolver, function1) : null);
                divLineHeightTextView.mo120776c(range.fontSizeUnit.mo124186f(expressionResolver, function1));
                Expression expression4 = range.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_FONT_WEIGHT java.lang.String;
                divLineHeightTextView.mo120776c(expression4 != null ? expression4.mo124186f(expressionResolver, function1) : null);
                Expression expression5 = range.fontWeightValue;
                divLineHeightTextView.mo120776c(expression5 != null ? expression5.mo124186f(expressionResolver, function1) : null);
                Expression expression6 = range.letterSpacing;
                divLineHeightTextView.mo120776c(expression6 != null ? expression6.mo124186f(expressionResolver, function1) : null);
                Expression expression7 = range.lineHeight;
                divLineHeightTextView.mo120776c(expression7 != null ? expression7.mo124186f(expressionResolver, function1) : null);
                Expression expression8 = range.strike;
                divLineHeightTextView.mo120776c(expression8 != null ? expression8.mo124186f(expressionResolver, function1) : null);
                Expression expression9 = range.textColor;
                divLineHeightTextView.mo120776c(expression9 != null ? expression9.mo124186f(expressionResolver, function1) : null);
                Expression expression10 = range.topOffset;
                divLineHeightTextView.mo120776c(expression10 != null ? expression10.mo124186f(expressionResolver, function1) : null);
                Expression expression11 = range.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.UNDERLINE java.lang.String;
                divLineHeightTextView.mo120776c(expression11 != null ? expression11.mo124186f(expressionResolver, function1) : null);
                DivTextRangeBackground divTextRangeBackground = range.background;
                Object objM129020b = divTextRangeBackground != null ? divTextRangeBackground.m129020b() : null;
                if (objM129020b instanceof DivSolidBackground) {
                    divLineHeightTextView.mo120776c(((DivSolidBackground) objM129020b).color.mo124186f(expressionResolver, function1));
                }
                DivTextRangeBorder divTextRangeBorder = range.border;
                divLineHeightTextView.mo120776c((divTextRangeBorder == null || (divStroke2 = divTextRangeBorder.stroke) == null || (expression2 = divStroke2.color) == null) ? null : expression2.mo124186f(expressionResolver, function1));
                DivTextRangeBorder divTextRangeBorder2 = range.border;
                divLineHeightTextView.mo120776c((divTextRangeBorder2 == null || (divStroke = divTextRangeBorder2.stroke) == null || (expression = divStroke.width) == null) ? null : expression.mo124186f(expressionResolver, function1));
            }
        }
        List<DivText.Image> list2 = ellipsis.images;
        if (list2 != null) {
            for (DivText.Image image : list2) {
                divLineHeightTextView.mo120776c(image.start.mo124186f(expressionResolver, function1));
                divLineHeightTextView.mo120776c(image.url.mo124186f(expressionResolver, function1));
                Expression expression12 = image.tintColor;
                divLineHeightTextView.mo120776c(expression12 != null ? expression12.mo124186f(expressionResolver, function1) : null);
                divLineHeightTextView.mo120776c(image.width.value.mo124186f(expressionResolver, function1));
                divLineHeightTextView.mo120776c(image.width.unit.mo124186f(expressionResolver, function1));
            }
        }
    }

    /* JADX INFO: renamed from: a0 */
    private final void m121930a0(final DivLineHeightTextView divLineHeightTextView, final BindingContext bindingContext, final DivText divText) {
        ExpressionResolver expressionResolver = bindingContext.getExpressionResolver();
        m121910H(divLineHeightTextView, bindingContext, divText);
        m121903A(divLineHeightTextView, (String) divText.text.mo124184c(expressionResolver));
        divLineHeightTextView.mo120776c(divText.text.mo124186f(expressionResolver, new Function1<String, Unit>() { // from class: com.yandex.div.core.view2.divs.DivTextBinder$bindRichText$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return Unit.f175455a;
            }

            public final void invoke(String text) {
                Intrinsics.m151744j(text, "text");
                this.f133552g.m121910H(divLineHeightTextView, bindingContext, divText);
                this.f133552g.m121903A(divLineHeightTextView, text);
            }
        }));
        Function1<Object, Unit> function1 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivTextBinder$bindRichText$callback$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m122003b(Object obj) {
                Intrinsics.m151744j(obj, "<anonymous parameter 0>");
                this.f133556g.m121910H(divLineHeightTextView, bindingContext, divText);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m122003b(obj);
                return Unit.f175455a;
            }
        };
        List<DivText.Range> list = divText.ranges;
        if (list != null) {
            for (DivText.Range range : list) {
                divLineHeightTextView.mo120776c(range.start.mo124186f(expressionResolver, function1));
                divLineHeightTextView.mo120776c(range.end.mo124186f(expressionResolver, function1));
                Expression expression = range.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_FONT_SIZE java.lang.String;
                divLineHeightTextView.mo120776c(expression != null ? expression.mo124186f(expressionResolver, function1) : null);
                divLineHeightTextView.mo120776c(range.fontSizeUnit.mo124186f(expressionResolver, function1));
                Expression expression2 = range.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_FONT_WEIGHT java.lang.String;
                divLineHeightTextView.mo120776c(expression2 != null ? expression2.mo124186f(expressionResolver, function1) : null);
                Expression expression3 = range.fontWeightValue;
                divLineHeightTextView.mo120776c(expression3 != null ? expression3.mo124186f(expressionResolver, function1) : null);
                Expression expression4 = range.letterSpacing;
                divLineHeightTextView.mo120776c(expression4 != null ? expression4.mo124186f(expressionResolver, function1) : null);
                Expression expression5 = range.lineHeight;
                divLineHeightTextView.mo120776c(expression5 != null ? expression5.mo124186f(expressionResolver, function1) : null);
                Expression expression6 = range.strike;
                divLineHeightTextView.mo120776c(expression6 != null ? expression6.mo124186f(expressionResolver, function1) : null);
                Expression expression7 = range.textColor;
                divLineHeightTextView.mo120776c(expression7 != null ? expression7.mo124186f(expressionResolver, function1) : null);
                Expression expression8 = range.topOffset;
                divLineHeightTextView.mo120776c(expression8 != null ? expression8.mo124186f(expressionResolver, function1) : null);
                Expression expression9 = range.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.UNDERLINE java.lang.String;
                divLineHeightTextView.mo120776c(expression9 != null ? expression9.mo124186f(expressionResolver, function1) : null);
            }
        }
        List<DivText.Image> list2 = divText.images;
        if (list2 != null) {
            for (DivText.Image image : list2) {
                divLineHeightTextView.mo120776c(image.start.mo124186f(expressionResolver, function1));
                divLineHeightTextView.mo120776c(image.url.mo124186f(expressionResolver, function1));
                Expression expression10 = image.tintColor;
                divLineHeightTextView.mo120776c(expression10 != null ? expression10.mo124186f(expressionResolver, function1) : null);
                divLineHeightTextView.mo120776c(image.width.value.mo124186f(expressionResolver, function1));
                divLineHeightTextView.mo120776c(image.width.unit.mo124186f(expressionResolver, function1));
            }
        }
    }

    /* JADX INFO: renamed from: b0 */
    private final void m121932b0(final DivLineHeightTextView divLineHeightTextView, DivText divText, DivText divText2, ExpressionResolver expressionResolver) {
        if (ExpressionsKt.m124197a(divText.selectable, divText2 != null ? divText2.selectable : null)) {
            return;
        }
        m121911I(divLineHeightTextView, ((Boolean) divText.selectable.mo124184c(expressionResolver)).booleanValue());
        if (ExpressionsKt.m124199c(divText.selectable)) {
            return;
        }
        divLineHeightTextView.mo120776c(divText.selectable.mo124186f(expressionResolver, new Function1<Boolean, Unit>() { // from class: com.yandex.div.core.view2.divs.DivTextBinder$bindSelectable$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m122004b(boolean z2) {
                this.f133560g.m121911I(divLineHeightTextView, z2);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m122004b(((Boolean) obj).booleanValue());
                return Unit.f175455a;
            }
        }));
    }

    /* JADX INFO: renamed from: c0 */
    private final void m121934c0(final DivLineHeightTextView divLineHeightTextView, DivText divText, DivText divText2, ExpressionResolver expressionResolver) {
        if (ExpressionsKt.m124197a(divText.strike, divText2 != null ? divText2.strike : null)) {
            return;
        }
        m121912J(divLineHeightTextView, (DivLineStyle) divText.strike.mo124184c(expressionResolver));
        if (ExpressionsKt.m124199c(divText.strike)) {
            return;
        }
        divLineHeightTextView.mo120776c(divText.strike.mo124186f(expressionResolver, new Function1<DivLineStyle, Unit>() { // from class: com.yandex.div.core.view2.divs.DivTextBinder$bindStrikethrough$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m122005b(DivLineStyle strikethrough) {
                Intrinsics.m151744j(strikethrough, "strikethrough");
                this.f133562g.m121912J(divLineHeightTextView, strikethrough);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m122005b((DivLineStyle) obj);
                return Unit.f175455a;
            }
        }));
    }

    /* JADX INFO: renamed from: d0 */
    private final void m121936d0(DivLineHeightTextView divLineHeightTextView, BindingContext bindingContext, DivText divText, DivText divText2) {
        if (divText.ranges == null && divText.images == null) {
            m121926X(divLineHeightTextView, divText, divText2, bindingContext.getExpressionResolver());
        } else {
            m121930a0(divLineHeightTextView, bindingContext, divText);
        }
    }

    /* JADX INFO: renamed from: e0 */
    private final void m121938e0(final DivLineHeightTextView divLineHeightTextView, final DivText divText, DivText divText2, final ExpressionResolver expressionResolver) {
        if (ExpressionsKt.m124197a(divText.textAlignmentHorizontal, divText2 != null ? divText2.textAlignmentHorizontal : null)) {
            if (ExpressionsKt.m124197a(divText.textAlignmentVertical, divText2 != null ? divText2.textAlignmentVertical : null)) {
                return;
            }
        }
        m121913K(divLineHeightTextView, (DivAlignmentHorizontal) divText.textAlignmentHorizontal.mo124184c(expressionResolver), (DivAlignmentVertical) divText.textAlignmentVertical.mo124184c(expressionResolver));
        if (ExpressionsKt.m124199c(divText.textAlignmentHorizontal) && ExpressionsKt.m124199c(divText.textAlignmentVertical)) {
            return;
        }
        Function1<Object, Unit> function1 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivTextBinder$bindTextAlignment$callback$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m122006b(Object obj) {
                Intrinsics.m151744j(obj, "<anonymous parameter 0>");
                this.f133564g.m121913K(divLineHeightTextView, (DivAlignmentHorizontal) divText.textAlignmentHorizontal.mo124184c(expressionResolver), (DivAlignmentVertical) divText.textAlignmentVertical.mo124184c(expressionResolver));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m122006b(obj);
                return Unit.f175455a;
            }
        };
        divLineHeightTextView.mo120776c(divText.textAlignmentHorizontal.mo124186f(expressionResolver, function1));
        divLineHeightTextView.mo120776c(divText.textAlignmentVertical.mo124186f(expressionResolver, function1));
    }

    /* JADX INFO: renamed from: f0 */
    private final void m121940f0(final DivLineHeightTextView divLineHeightTextView, final DivText divText, DivText divText2, final ExpressionResolver expressionResolver) {
        if (ExpressionsKt.m124197a(divText.textColor, divText2 != null ? divText2.textColor : null)) {
            if (ExpressionsKt.m124197a(divText.focusedTextColor, divText2 != null ? divText2.focusedTextColor : null)) {
                return;
            }
        }
        int iIntValue = ((Number) divText.textColor.mo124184c(expressionResolver)).intValue();
        Expression expression = divText.focusedTextColor;
        m121914L(divLineHeightTextView, iIntValue, expression != null ? (Integer) expression.mo124184c(expressionResolver) : null);
        if (ExpressionsKt.m124199c(divText.textColor) && ExpressionsKt.m124201e(divText.focusedTextColor)) {
            return;
        }
        Function1<Object, Unit> function1 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivTextBinder$bindTextColor$callback$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m122007b(Object obj) {
                Intrinsics.m151744j(obj, "<anonymous parameter 0>");
                DivTextBinder divTextBinder = this.f133568g;
                DivLineHeightTextView divLineHeightTextView2 = divLineHeightTextView;
                int iIntValue2 = ((Number) divText.textColor.mo124184c(expressionResolver)).intValue();
                Expression expression2 = divText.focusedTextColor;
                divTextBinder.m121914L(divLineHeightTextView2, iIntValue2, expression2 != null ? (Integer) expression2.mo124184c(expressionResolver) : null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m122007b(obj);
                return Unit.f175455a;
            }
        };
        divLineHeightTextView.mo120776c(divText.textColor.mo124186f(expressionResolver, function1));
        Expression expression2 = divText.focusedTextColor;
        divLineHeightTextView.mo120776c(expression2 != null ? expression2.mo124186f(expressionResolver, function1) : null);
    }

    /* JADX INFO: renamed from: g0 */
    private final void m121942g0(DivLineHeightTextView divLineHeightTextView, DivText divText, DivText divText2, ExpressionResolver expressionResolver) {
        DivTextGradient divTextGradient = divText.textGradient;
        if (divTextGradient != null) {
            if (divTextGradient instanceof DivTextGradient.Linear) {
                m121923U(divLineHeightTextView, ((DivTextGradient.Linear) divTextGradient).getValue(), divText2 != null ? divText2.textGradient : null, expressionResolver);
            } else if (divTextGradient instanceof DivTextGradient.Radial) {
                m121927Y(divLineHeightTextView, ((DivTextGradient.Radial) divTextGradient).getValue(), divText2 != null ? divText2.textGradient : null, expressionResolver);
            }
        }
    }

    /* JADX INFO: renamed from: h0 */
    private final void m121944h0(final DivLineHeightTextView divLineHeightTextView, final DivText divText, DivText divText2, final ExpressionResolver expressionResolver) {
        ShadowSpan.ShadowParams shadowParamsM121953m0;
        DivPoint divPoint;
        DivDimension divDimension;
        Expression expression;
        DivPoint divPoint2;
        DivDimension divDimension2;
        Expression expression2;
        DivPoint divPoint3;
        DivDimension divDimension3;
        Expression expression3;
        DivPoint divPoint4;
        DivDimension divDimension4;
        Expression expression4;
        Expression expression5;
        Expression expression6;
        Expression expression7;
        DivPoint divPoint5;
        DivDimension divDimension5;
        DivPoint divPoint6;
        DivDimension divDimension6;
        DivPoint divPoint7;
        DivDimension divDimension7;
        DivPoint divPoint8;
        DivDimension divDimension8;
        DivShadow divShadow;
        DivPoint divPoint9;
        DivDimension divDimension9;
        DivPoint divPoint10;
        DivDimension divDimension10;
        DivShadow divShadow2;
        DivPoint divPoint11;
        DivDimension divDimension11;
        DivPoint divPoint12;
        DivDimension divDimension12;
        DivShadow divShadow3;
        DivPoint divPoint13;
        DivDimension divDimension13;
        DivPoint divPoint14;
        DivDimension divDimension14;
        DivShadow divShadow4;
        DivPoint divPoint15;
        DivDimension divDimension15;
        DivPoint divPoint16;
        DivDimension divDimension16;
        DivShadow divShadow5;
        DivShadow divShadow6;
        DivShadow divShadow7;
        DivShadow divShadow8 = divText.textShadow;
        Disposable disposableMo124186f = null;
        if (ExpressionsKt.m124197a(divShadow8 != null ? divShadow8.alpha : null, (divText2 == null || (divShadow7 = divText2.textShadow) == null) ? null : divShadow7.alpha)) {
            DivShadow divShadow9 = divText.textShadow;
            if (ExpressionsKt.m124197a(divShadow9 != null ? divShadow9.blur : null, (divText2 == null || (divShadow6 = divText2.textShadow) == null) ? null : divShadow6.blur)) {
                DivShadow divShadow10 = divText.textShadow;
                if (ExpressionsKt.m124197a(divShadow10 != null ? divShadow10.color : null, (divText2 == null || (divShadow5 = divText2.textShadow) == null) ? null : divShadow5.color)) {
                    DivShadow divShadow11 = divText.textShadow;
                    if (ExpressionsKt.m124197a((divShadow11 == null || (divPoint16 = divShadow11.offset) == null || (divDimension16 = divPoint16.x) == null) ? null : divDimension16.value, (divText2 == null || (divShadow4 = divText2.textShadow) == null || (divPoint15 = divShadow4.offset) == null || (divDimension15 = divPoint15.x) == null) ? null : divDimension15.value)) {
                        DivShadow divShadow12 = divText.textShadow;
                        if (ExpressionsKt.m124197a((divShadow12 == null || (divPoint14 = divShadow12.offset) == null || (divDimension14 = divPoint14.x) == null) ? null : divDimension14.unit, (divText2 == null || (divShadow3 = divText2.textShadow) == null || (divPoint13 = divShadow3.offset) == null || (divDimension13 = divPoint13.x) == null) ? null : divDimension13.unit)) {
                            DivShadow divShadow13 = divText.textShadow;
                            if (ExpressionsKt.m124197a((divShadow13 == null || (divPoint12 = divShadow13.offset) == null || (divDimension12 = divPoint12.y) == null) ? null : divDimension12.value, (divText2 == null || (divShadow2 = divText2.textShadow) == null || (divPoint11 = divShadow2.offset) == null || (divDimension11 = divPoint11.y) == null) ? null : divDimension11.value)) {
                                DivShadow divShadow14 = divText.textShadow;
                                if (ExpressionsKt.m124197a((divShadow14 == null || (divPoint10 = divShadow14.offset) == null || (divDimension10 = divPoint10.y) == null) ? null : divDimension10.unit, (divText2 == null || (divShadow = divText2.textShadow) == null || (divPoint9 = divShadow.offset) == null || (divDimension9 = divPoint9.y) == null) ? null : divDimension9.unit)) {
                                    return;
                                }
                            }
                        }
                    }
                }
            }
        }
        final DivShadow divShadow15 = divText.textShadow;
        final DisplayMetrics displayMetrics = divLineHeightTextView.getResources().getDisplayMetrics();
        if (divShadow15 != null) {
            Intrinsics.m151743i(displayMetrics, "displayMetrics");
            shadowParamsM121953m0 = m121953m0(divShadow15, expressionResolver, displayMetrics, ((Number) divText.textColor.mo124184c(expressionResolver)).intValue());
        } else {
            shadowParamsM121953m0 = null;
        }
        m121915M(divLineHeightTextView, shadowParamsM121953m0);
        DivShadow divShadow16 = divText.textShadow;
        if (ExpressionsKt.m124201e(divShadow16 != null ? divShadow16.alpha : null)) {
            DivShadow divShadow17 = divText.textShadow;
            if (ExpressionsKt.m124201e(divShadow17 != null ? divShadow17.blur : null)) {
                DivShadow divShadow18 = divText.textShadow;
                if (ExpressionsKt.m124201e(divShadow18 != null ? divShadow18.color : null)) {
                    DivShadow divShadow19 = divText.textShadow;
                    if (ExpressionsKt.m124201e((divShadow19 == null || (divPoint8 = divShadow19.offset) == null || (divDimension8 = divPoint8.x) == null) ? null : divDimension8.value)) {
                        DivShadow divShadow20 = divText.textShadow;
                        if (ExpressionsKt.m124201e((divShadow20 == null || (divPoint7 = divShadow20.offset) == null || (divDimension7 = divPoint7.x) == null) ? null : divDimension7.unit)) {
                            DivShadow divShadow21 = divText.textShadow;
                            if (ExpressionsKt.m124201e((divShadow21 == null || (divPoint6 = divShadow21.offset) == null || (divDimension6 = divPoint6.y) == null) ? null : divDimension6.value)) {
                                DivShadow divShadow22 = divText.textShadow;
                                if (ExpressionsKt.m124201e((divShadow22 == null || (divPoint5 = divShadow22.offset) == null || (divDimension5 = divPoint5.y) == null) ? null : divDimension5.unit)) {
                                    return;
                                }
                            }
                        }
                    }
                }
            }
        }
        Function1<Object, Unit> function1 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivTextBinder$bindTextShadow$callback$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m122008b(Object obj) {
                ShadowSpan.ShadowParams shadowParamsM121953m1;
                Intrinsics.m151744j(obj, "<anonymous parameter 0>");
                DivTextBinder divTextBinder = this.f133572g;
                DivLineHeightTextView divLineHeightTextView2 = divLineHeightTextView;
                DivShadow divShadow23 = divShadow15;
                if (divShadow23 != null) {
                    ExpressionResolver expressionResolver2 = expressionResolver;
                    DisplayMetrics displayMetrics2 = displayMetrics;
                    Intrinsics.m151743i(displayMetrics2, "displayMetrics");
                    shadowParamsM121953m1 = divTextBinder.m121953m0(divShadow23, expressionResolver2, displayMetrics2, ((Number) divText.textColor.mo124184c(expressionResolver)).intValue());
                } else {
                    shadowParamsM121953m1 = null;
                }
                divTextBinder.m121915M(divLineHeightTextView2, shadowParamsM121953m1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m122008b(obj);
                return Unit.f175455a;
            }
        };
        divLineHeightTextView.mo120776c((divShadow15 == null || (expression7 = divShadow15.alpha) == null) ? null : expression7.mo124186f(expressionResolver, function1));
        divLineHeightTextView.mo120776c((divShadow15 == null || (expression6 = divShadow15.color) == null) ? null : expression6.mo124186f(expressionResolver, function1));
        divLineHeightTextView.mo120776c((divShadow15 == null || (expression5 = divShadow15.blur) == null) ? null : expression5.mo124186f(expressionResolver, function1));
        divLineHeightTextView.mo120776c((divShadow15 == null || (divPoint4 = divShadow15.offset) == null || (divDimension4 = divPoint4.x) == null || (expression4 = divDimension4.value) == null) ? null : expression4.mo124186f(expressionResolver, function1));
        divLineHeightTextView.mo120776c((divShadow15 == null || (divPoint3 = divShadow15.offset) == null || (divDimension3 = divPoint3.x) == null || (expression3 = divDimension3.unit) == null) ? null : expression3.mo124186f(expressionResolver, function1));
        divLineHeightTextView.mo120776c((divShadow15 == null || (divPoint2 = divShadow15.offset) == null || (divDimension2 = divPoint2.y) == null || (expression2 = divDimension2.value) == null) ? null : expression2.mo124186f(expressionResolver, function1));
        if (divShadow15 != null && (divPoint = divShadow15.offset) != null && (divDimension = divPoint.y) != null && (expression = divDimension.unit) != null) {
            disposableMo124186f = expression.mo124186f(expressionResolver, function1);
        }
        divLineHeightTextView.mo120776c(disposableMo124186f);
    }

    /* JADX INFO: renamed from: i0 */
    private final void m121946i0(final DivLineHeightTextView divLineHeightTextView, final DivText divText, DivText divText2, final ExpressionResolver expressionResolver) {
        if (ExpressionsKt.m124197a(divText.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_FONT_FAMILY java.lang.String, divText2 != null ? divText2.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_FONT_FAMILY java.lang.String : null)) {
            if (ExpressionsKt.m124197a(divText.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_FONT_WEIGHT java.lang.String, divText2 != null ? divText2.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_FONT_WEIGHT java.lang.String : null)) {
                return;
            }
        }
        Expression expression = divText.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_FONT_FAMILY java.lang.String;
        String str = expression != null ? (String) expression.mo124184c(expressionResolver) : null;
        DivFontWeight divFontWeight = (DivFontWeight) divText.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_FONT_WEIGHT java.lang.String.mo124184c(expressionResolver);
        Expression expression2 = divText.fontWeightValue;
        m121916N(divLineHeightTextView, str, divFontWeight, expression2 != null ? (Long) expression2.mo124184c(expressionResolver) : null);
        if (ExpressionsKt.m124201e(divText.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_FONT_FAMILY java.lang.String) && ExpressionsKt.m124199c(divText.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_FONT_WEIGHT java.lang.String) && ExpressionsKt.m124201e(divText.fontWeightValue)) {
            return;
        }
        Function1<Object, Unit> function1 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivTextBinder$bindTypeface$callback$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m122009b(Object obj) {
                Intrinsics.m151744j(obj, "<anonymous parameter 0>");
                DivTextBinder divTextBinder = this.f133578g;
                DivLineHeightTextView divLineHeightTextView2 = divLineHeightTextView;
                Expression expression3 = divText.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_FONT_FAMILY java.lang.String;
                String str2 = expression3 != null ? (String) expression3.mo124184c(expressionResolver) : null;
                DivFontWeight divFontWeight2 = (DivFontWeight) divText.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_FONT_WEIGHT java.lang.String.mo124184c(expressionResolver);
                Expression expression4 = divText.fontWeightValue;
                divTextBinder.m121916N(divLineHeightTextView2, str2, divFontWeight2, expression4 != null ? (Long) expression4.mo124184c(expressionResolver) : null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m122009b(obj);
                return Unit.f175455a;
            }
        };
        Expression expression3 = divText.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_FONT_FAMILY java.lang.String;
        divLineHeightTextView.mo120776c(expression3 != null ? expression3.mo124186f(expressionResolver, function1) : null);
        divLineHeightTextView.mo120776c(divText.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_FONT_WEIGHT java.lang.String.mo124186f(expressionResolver, function1));
        Expression expression4 = divText.fontWeightValue;
        divLineHeightTextView.mo120776c(expression4 != null ? expression4.mo124186f(expressionResolver, function1) : null);
    }

    /* JADX INFO: renamed from: j0 */
    private final void m121948j0(final DivLineHeightTextView divLineHeightTextView, DivText divText, DivText divText2, ExpressionResolver expressionResolver) {
        if (ExpressionsKt.m124197a(divText.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.UNDERLINE java.lang.String, divText2 != null ? divText2.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.UNDERLINE java.lang.String : null)) {
            return;
        }
        m121917O(divLineHeightTextView, (DivLineStyle) divText.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.UNDERLINE java.lang.String.mo124184c(expressionResolver));
        if (ExpressionsKt.m124199c(divText.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.UNDERLINE java.lang.String)) {
            return;
        }
        divLineHeightTextView.mo120776c(divText.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.UNDERLINE java.lang.String.mo124186f(expressionResolver, new Function1<DivLineStyle, Unit>() { // from class: com.yandex.div.core.view2.divs.DivTextBinder$bindUnderline$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m122010b(DivLineStyle underline) {
                Intrinsics.m151744j(underline, "underline");
                this.f133582g.m121917O(divLineHeightTextView, underline);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m122010b((DivLineStyle) obj);
                return Unit.f175455a;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l0 */
    public final int m121951l0(TextView textView) {
        return Math.min((textView.getWidth() - textView.getPaddingRight()) - textView.getPaddingLeft(), (int) textView.getPaint().measureText(textView.getText().toString()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m0 */
    public final ShadowSpan.ShadowParams m121953m0(DivShadow divShadow, ExpressionResolver expressionResolver, DisplayMetrics displayMetrics, int i3) {
        float fM121329J = BaseDivViewExtensionsKt.m121329J((Number) divShadow.blur.mo124184c(expressionResolver), displayMetrics);
        float fM121318D0 = BaseDivViewExtensionsKt.m121318D0(divShadow.offset.x, displayMetrics, expressionResolver);
        float fM121318D1 = BaseDivViewExtensionsKt.m121318D0(divShadow.offset.y, displayMetrics, expressionResolver);
        Paint paint = new Paint();
        paint.setColor(((Number) divShadow.color.mo124184c(expressionResolver)).intValue());
        paint.setAlpha((int) (((Number) divShadow.alpha.mo124184c(expressionResolver)).doubleValue() * ((double) (i3 >>> 24))));
        return new ShadowSpan.ShadowParams(fM121318D0, fM121318D1, fM121329J, paint.getColor());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n0 */
    public final RadialGradientDrawable.Center m121955n0(DivRadialGradientCenter divRadialGradientCenter, DisplayMetrics displayMetrics, ExpressionResolver expressionResolver) {
        if (divRadialGradientCenter instanceof DivRadialGradientCenter.Fixed) {
            return new RadialGradientDrawable.Center.Fixed(BaseDivViewExtensionsKt.m121329J((Number) ((DivRadialGradientCenter.Fixed) divRadialGradientCenter).getValue().value.mo124184c(expressionResolver), displayMetrics));
        }
        if (divRadialGradientCenter instanceof DivRadialGradientCenter.Relative) {
            return new RadialGradientDrawable.Center.Relative((float) ((Number) ((DivRadialGradientCenter.Relative) divRadialGradientCenter).getValue().value.mo124184c(expressionResolver)).doubleValue());
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o0 */
    public final RadialGradientDrawable.Radius m121957o0(DivRadialGradientRadius divRadialGradientRadius, DisplayMetrics displayMetrics, ExpressionResolver expressionResolver) {
        RadialGradientDrawable.Radius.Relative.Type type;
        if (divRadialGradientRadius instanceof DivRadialGradientRadius.FixedSize) {
            return new RadialGradientDrawable.Radius.Fixed(BaseDivViewExtensionsKt.m121329J((Number) ((DivRadialGradientRadius.FixedSize) divRadialGradientRadius).getValue().value.mo124184c(expressionResolver), displayMetrics));
        }
        if (!(divRadialGradientRadius instanceof DivRadialGradientRadius.Relative)) {
            throw new NoWhenBranchMatchedException();
        }
        int i3 = WhenMappings.f133505c[((DivRadialGradientRelativeRadius.Value) ((DivRadialGradientRadius.Relative) divRadialGradientRadius).getValue().value.mo124184c(expressionResolver)).ordinal()];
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

    /* JADX INFO: renamed from: p0 */
    private final void m121959p0(View view, DivText divText) {
        view.setFocusable(view.isFocusable() || divText.focusedTextColor != null);
    }

    /* JADX INFO: renamed from: x */
    private final void m121967x(DivLineHeightTextView divLineHeightTextView, boolean z2) {
        divLineHeightTextView.setAutoEllipsize(z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:6:0x0010  */
    /* JADX INFO: renamed from: y */
    public final void m121968y(TextView textView, String it) {
        if (it != null) {
            Intrinsics.m151743i(it, "it");
            if (!(!StringsKt.m158041n0(it))) {
                it = null;
            }
        } else {
            it = null;
        }
        textView.setFontFeatureSettings(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public final void m121969z(TextView textView, long j3, DivSizeUnit divSizeUnit, double d3) {
        int i3;
        long j4 = j3 >> 31;
        if (j4 == 0 || j4 == -1) {
            i3 = (int) j3;
        } else {
            KAssert kAssert = KAssert.f135472a;
            if (Assert.m123228q()) {
                Assert.m123222k("Unable convert '" + j3 + "' to Int");
            }
            i3 = j3 > 0 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
        }
        BaseDivViewExtensionsKt.m121370j(textView, i3, divSizeUnit);
        BaseDivViewExtensionsKt.m121380o(textView, d3, i3);
    }

    /* JADX INFO: renamed from: k0 */
    public void m121970k0(BindingContext context, DivLineHeightTextView view, DivText div) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(div, "div");
        DivText div2 = view.getDiv();
        if (div == div2) {
            return;
        }
        this.baseBinder.m121553M(context, view, div, div2);
        BaseDivViewExtensionsKt.m121368i(view, context, div.action, div.actions, div.longtapActions, div.doubletapActions, div.actionAnimation, div.getAccessibility());
        ExpressionResolver expressionResolver = context.getExpressionResolver();
        m121946i0(view, div, div2, expressionResolver);
        m121938e0(view, div, div2, expressionResolver);
        m121921S(view, div, div2, expressionResolver);
        m121920R(view, div, div2, expressionResolver);
        m121922T(view, context, div, div2, expressionResolver);
        m121940f0(view, div, div2, expressionResolver);
        m121948j0(view, div, div2, expressionResolver);
        m121934c0(view, div, div2, expressionResolver);
        m121924V(view, div, div2, expressionResolver);
        m121936d0(view, context, div, div2);
        m121919Q(view, context, div, div2);
        m121918P(view, div, div2, expressionResolver);
        m121942g0(view, div, div2, expressionResolver);
        m121944h0(view, div, div2, expressionResolver);
        m121932b0(view, div, div2, expressionResolver);
        m121959p0(view, div);
    }
}
