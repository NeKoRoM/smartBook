package com.yandex.div.internal.widget.slider;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.SeekBar;
import androidx.core.app.NotificationCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.customview.widget.ExploreByTouchHelper;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.Command;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.R;
import com.yandex.div.core.ObserverList;
import com.yandex.div.core.util.ViewsKt;
import com.yandex.div.internal.widget.slider.shapes.TextDrawable;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u001a*\u0002hl\b\u0016\u0018\u00002\u00020\u0001:\ná\u0001â\u0001ã\u0001ä\u0001å\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000e\u001a\u00020\r2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0010\u001a\u00020\r2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J)\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\n2\b\b\u0002\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u0018\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b \u0010!J1\u0010#\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\u001f2\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u0013H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0013H\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\rH\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\rH\u0002¢\u0006\u0004\b+\u0010*J\u001d\u0010-\u001a\u00020\u0006*\u00020\n2\b\b\u0002\u0010,\u001a\u00020\u0006H\u0003¢\u0006\u0004\b-\u0010.J\u0019\u0010/\u001a\u00020\u00062\b\b\u0002\u0010,\u001a\u00020\u0006H\u0002¢\u0006\u0004\b/\u00100J\u0013\u00101\u001a\u00020\u0006*\u00020\u0006H\u0003¢\u0006\u0004\b1\u00100J\u0013\u00102\u001a\u00020\n*\u00020\u0006H\u0002¢\u0006\u0004\b2\u0010&J\u0013\u00103\u001a\u00020\n*\u00020\nH\u0002¢\u0006\u0004\b3\u00104J\u0013\u00106\u001a\u00020\r*\u000205H\u0002¢\u0006\u0004\b6\u00107J\u001f\u00108\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\n2\b\b\u0002\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b8\u00109J!\u0010:\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b:\u0010;J\u0015\u0010>\u001a\u00020\r2\u0006\u0010=\u001a\u00020<¢\u0006\u0004\b>\u0010?J\r\u0010@\u001a\u00020\r¢\u0006\u0004\b@\u0010*J\u001f\u0010C\u001a\u00020\r2\u0006\u0010A\u001a\u00020\u00062\u0006\u0010B\u001a\u00020\u0006H\u0014¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020\u0006H\u0014¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020\u0006H\u0014¢\u0006\u0004\bG\u0010FJ\u0017\u0010J\u001a\u00020\r2\u0006\u0010I\u001a\u00020HH\u0014¢\u0006\u0004\bJ\u0010KJ\u0017\u0010N\u001a\u00020\u00132\u0006\u0010M\u001a\u00020LH\u0017¢\u0006\u0004\bN\u0010OJ)\u0010T\u001a\u00020\r2\u0006\u0010P\u001a\u00020\u00132\u0006\u0010Q\u001a\u00020\u00062\b\u0010S\u001a\u0004\u0018\u00010RH\u0014¢\u0006\u0004\bT\u0010UJ\u0017\u0010W\u001a\u00020\u00132\u0006\u0010V\u001a\u00020LH\u0014¢\u0006\u0004\bW\u0010OJ\u0017\u0010Y\u001a\u00020\u00132\u0006\u0010V\u001a\u00020XH\u0016¢\u0006\u0004\bY\u0010ZR\u0014\u0010^\u001a\u00020[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R\u001a\u0010b\u001a\b\u0012\u0004\u0012\u00020<0_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010aR\u0018\u0010e\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0018\u0010g\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010dR\u0014\u0010k\u001a\u00020h8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010jR\u0014\u0010o\u001a\u00020l8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010nR\u001d\u0010v\u001a\b\u0012\u0004\u0012\u00020q0p8\u0006¢\u0006\f\n\u0004\br\u0010s\u001a\u0004\bt\u0010uR*\u0010}\u001a\u00020w2\u0006\u0010\u0012\u001a\u00020w8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bx\u0010:\u001a\u0004\by\u0010z\"\u0004\b{\u0010|R(\u0010\u0085\u0001\u001a\u00020~8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u007f\u0010\u0080\u0001\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001\"\u0006\b\u0083\u0001\u0010\u0084\u0001R(\u0010\u008b\u0001\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0086\u0001\u0010\u0087\u0001\u001a\u0005\b\u0088\u0001\u0010(\"\u0006\b\u0089\u0001\u0010\u008a\u0001R0\u0010\u0091\u0001\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\n8\u0006@FX\u0086\u000e¢\u0006\u0017\n\u0005\b\u008c\u0001\u0010\u000e\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001\"\u0006\b\u008f\u0001\u0010\u0090\u0001R0\u0010\u0095\u0001\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\n8\u0006@FX\u0086\u000e¢\u0006\u0017\n\u0005\b\u0092\u0001\u0010\u000e\u001a\u0006\b\u0093\u0001\u0010\u008e\u0001\"\u0006\b\u0094\u0001\u0010\u0090\u0001R7\u0010\u009d\u0001\u001a\u0005\u0018\u00010\u0096\u00012\t\u0010\u0012\u001a\u0005\u0018\u00010\u0096\u00018\u0006@FX\u0086\u000e¢\u0006\u0018\n\u0006\b\u0097\u0001\u0010\u0098\u0001\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001\"\u0006\b\u009b\u0001\u0010\u009c\u0001R7\u0010¡\u0001\u001a\u0005\u0018\u00010\u0096\u00012\t\u0010\u0012\u001a\u0005\u0018\u00010\u0096\u00018\u0006@FX\u0086\u000e¢\u0006\u0018\n\u0006\b\u009e\u0001\u0010\u0098\u0001\u001a\u0006\b\u009f\u0001\u0010\u009a\u0001\"\u0006\b \u0001\u0010\u009c\u0001R7\u0010¥\u0001\u001a\u0005\u0018\u00010\u0096\u00012\t\u0010\u0012\u001a\u0005\u0018\u00010\u0096\u00018\u0006@FX\u0086\u000e¢\u0006\u0018\n\u0006\b¢\u0001\u0010\u0098\u0001\u001a\u0006\b£\u0001\u0010\u009a\u0001\"\u0006\b¤\u0001\u0010\u009c\u0001R7\u0010©\u0001\u001a\u0005\u0018\u00010\u0096\u00012\t\u0010\u0012\u001a\u0005\u0018\u00010\u0096\u00018\u0006@FX\u0086\u000e¢\u0006\u0018\n\u0006\b¦\u0001\u0010\u0098\u0001\u001a\u0006\b§\u0001\u0010\u009a\u0001\"\u0006\b¨\u0001\u0010\u009c\u0001R)\u0010\u00ad\u0001\u001a\u00020\n2\u0007\u0010ª\u0001\u001a\u00020\n8\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0005\b«\u0001\u0010\u000e\u001a\u0006\b¬\u0001\u0010\u008e\u0001R8\u0010²\u0001\u001a\u0005\u0018\u00010\u0096\u00012\n\u0010®\u0001\u001a\u0005\u0018\u00010\u0096\u00018\u0006@FX\u0086\u000e¢\u0006\u0018\n\u0006\b¯\u0001\u0010\u0098\u0001\u001a\u0006\b°\u0001\u0010\u009a\u0001\"\u0006\b±\u0001\u0010\u009c\u0001R7\u0010¹\u0001\u001a\u0005\u0018\u00010³\u00012\n\u0010®\u0001\u001a\u0005\u0018\u00010³\u00018\u0006@FX\u0086\u000e¢\u0006\u0017\n\u0005\b>\u0010´\u0001\u001a\u0006\bµ\u0001\u0010¶\u0001\"\u0006\b·\u0001\u0010¸\u0001R-\u0010½\u0001\u001a\u0004\u0018\u00010\n2\t\u0010ª\u0001\u001a\u0004\u0018\u00010\n8\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0005\b@\u0010º\u0001\u001a\u0006\b»\u0001\u0010¼\u0001R\u001c\u0010Á\u0001\u001a\u00070¾\u0001R\u00020\u00008\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¿\u0001\u0010À\u0001R7\u0010Å\u0001\u001a\u0005\u0018\u00010\u0096\u00012\t\u0010\u0012\u001a\u0005\u0018\u00010\u0096\u00018\u0006@FX\u0086\u000e¢\u0006\u0018\n\u0006\bÂ\u0001\u0010\u0098\u0001\u001a\u0006\bÃ\u0001\u0010\u009a\u0001\"\u0006\bÄ\u0001\u0010\u009c\u0001R7\u0010È\u0001\u001a\u0005\u0018\u00010³\u00012\n\u0010®\u0001\u001a\u0005\u0018\u00010³\u00018\u0006@FX\u0086\u000e¢\u0006\u0017\n\u0005\b \u0010´\u0001\u001a\u0006\bÆ\u0001\u0010¶\u0001\"\u0006\bÇ\u0001\u0010¸\u0001R\u001f\u0010Ë\u0001\u001a\u00020\u00068B@\u0002X\u0082\u000e¢\u0006\u000e\n\u0005\b%\u0010É\u0001\u001a\u0005\bÊ\u0001\u0010FR\u001b\u0010Î\u0001\u001a\u00070Ì\u0001R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b/\u0010Í\u0001R\u0019\u0010Ñ\u0001\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÏ\u0001\u0010Ð\u0001R'\u0010Ô\u0001\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b3\u0010\u0087\u0001\u001a\u0005\bÒ\u0001\u0010(\"\u0006\bÓ\u0001\u0010\u008a\u0001R/\u0010×\u0001\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\n8\u0006@FX\u0086\u000e¢\u0006\u0016\n\u0004\b'\u0010\u000e\u001a\u0006\bÕ\u0001\u0010\u008e\u0001\"\u0006\bÖ\u0001\u0010\u0090\u0001R\u0017\u0010Ø\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u000eR\u0017\u0010Ù\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000eR\u0017\u0010Ú\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u000eR\u001b\u0010Ý\u0001\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÛ\u0001\u0010Ü\u0001R\u001e\u0010ß\u0001\u001a\u00020\u0006*\u0005\u0018\u00010\u0096\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\bÂ\u0001\u0010Þ\u0001R\u001e\u0010à\u0001\u001a\u00020\u0006*\u0005\u0018\u00010\u0096\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b¿\u0001\u0010Þ\u0001¨\u0006æ\u0001"}, m150671d2 = {"Lcom/yandex/div/internal/widget/slider/SliderView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "prevValue", "newValue", "", "F", "(Ljava/lang/Float;F)V", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "(Ljava/lang/Float;Ljava/lang/Float;)V", "value", "", "animated", "forced", "V", "(FZZ)V", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "(Ljava/lang/Float;ZZ)V", "desiredSize", "measureSpec", "E", "(II)I", C14170v8.h.f104147L, "Lcom/yandex/div/internal/widget/slider/SliderView$Thumb;", "y", "(I)Lcom/yandex/div/internal/widget/slider/SliderView$Thumb;", "thumb", "N", "(Lcom/yandex/div/internal/widget/slider/SliderView$Thumb;FZZ)V", "z", "(I)F", "D", "()Z", "L", "()V", "M", "viewWidth", "P", "(FI)I", "A", "(I)I", "Q", "S", "C", "(F)F", "Landroid/animation/ValueAnimator;", "setBaseParams", "(Landroid/animation/ValueAnimator;)V", "K", "(FZ)V", "J", "(Ljava/lang/Float;Z)V", "Lcom/yandex/div/internal/widget/slider/SliderView$ChangedListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "u", "(Lcom/yandex/div/internal/widget/slider/SliderView$ChangedListener;)V", "v", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "getSuggestedMinimumHeight", "()I", "getSuggestedMinimumWidth", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "Landroid/view/MotionEvent;", "ev", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "gainFocus", "direction", "Landroid/graphics/Rect;", "previouslyFocusedRect", "onFocusChanged", "(ZILandroid/graphics/Rect;)V", NotificationCompat.CATEGORY_EVENT, "dispatchHoverEvent", "Landroid/view/KeyEvent;", "dispatchKeyEvent", "(Landroid/view/KeyEvent;)Z", "Lcom/yandex/div/internal/widget/slider/SliderDrawDelegate;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div/internal/widget/slider/SliderDrawDelegate;", "sliderDrawDelegate", "Lcom/yandex/div/core/ObserverList;", "c", "Lcom/yandex/div/core/ObserverList;", "listeners", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroid/animation/ValueAnimator;", "sliderAnimator", "f", "sliderSecondaryAnimator", "com/yandex/div/internal/widget/slider/SliderView$animatorListener$1", "g", "Lcom/yandex/div/internal/widget/slider/SliderView$animatorListener$1;", "animatorListener", "com/yandex/div/internal/widget/slider/SliderView$animatorSecondaryListener$1", "h", "Lcom/yandex/div/internal/widget/slider/SliderView$animatorSecondaryListener$1;", "animatorSecondaryListener", "", "Lcom/yandex/div/internal/widget/slider/SliderView$Range;", "i", "Ljava/util/List;", "getRanges", "()Ljava/util/List;", "ranges", "", "j", "getAnimationDuration", "()J", "setAnimationDuration", "(J)V", "animationDuration", "Landroid/view/animation/AccelerateDecelerateInterpolator;", CampaignEx.JSON_KEY_AD_K, "Landroid/view/animation/AccelerateDecelerateInterpolator;", "getAnimationInterpolator", "()Landroid/view/animation/AccelerateDecelerateInterpolator;", "setAnimationInterpolator", "(Landroid/view/animation/AccelerateDecelerateInterpolator;)V", "animationInterpolator", "l", "Z", "getAnimationEnabled", "setAnimationEnabled", "(Z)V", "animationEnabled", "m", "getMinValue", "()F", "setMinValue", "(F)V", "minValue", C13832nb.f102296q, "getMaxValue", "setMaxValue", "maxValue", "Landroid/graphics/drawable/Drawable;", "o", "Landroid/graphics/drawable/Drawable;", "getActiveTickMarkDrawable", "()Landroid/graphics/drawable/Drawable;", "setActiveTickMarkDrawable", "(Landroid/graphics/drawable/Drawable;)V", "activeTickMarkDrawable", TtmlNode.TAG_P, "getInactiveTickMarkDrawable", "setInactiveTickMarkDrawable", "inactiveTickMarkDrawable", CampaignEx.JSON_KEY_AD_Q, "getActiveTrackDrawable", "setActiveTrackDrawable", "activeTrackDrawable", "r", "getInactiveTrackDrawable", "setInactiveTrackDrawable", "inactiveTrackDrawable", "<set-?>", "s", "getThumbValue", "thumbValue", "drawable", "t", "getThumbDrawable", "setThumbDrawable", "thumbDrawable", "Lcom/yandex/div/internal/widget/slider/shapes/TextDrawable;", "Lcom/yandex/div/internal/widget/slider/shapes/TextDrawable;", "getThumbTextDrawable", "()Lcom/yandex/div/internal/widget/slider/shapes/TextDrawable;", "setThumbTextDrawable", "(Lcom/yandex/div/internal/widget/slider/shapes/TextDrawable;)V", "thumbTextDrawable", "Ljava/lang/Float;", "getThumbSecondaryValue", "()Ljava/lang/Float;", "thumbSecondaryValue", "Lcom/yandex/div/internal/widget/slider/SliderView$A11yHelper;", "w", "Lcom/yandex/div/internal/widget/slider/SliderView$A11yHelper;", "a11yHelper", "x", "getThumbSecondaryDrawable", "setThumbSecondaryDrawable", "thumbSecondaryDrawable", "getThumbSecondTextDrawable", "setThumbSecondTextDrawable", "thumbSecondTextDrawable", "I", "getMaxTickmarkOrThumbWidth", "maxTickmarkOrThumbWidth", "Lcom/yandex/div/internal/widget/slider/SliderView$ActiveRange;", "Lcom/yandex/div/internal/widget/slider/SliderView$ActiveRange;", "activeRange", "B", "Lcom/yandex/div/internal/widget/slider/SliderView$Thumb;", "thumbOnTouch", "getInteractive", "setInteractive", "interactive", "getInterceptionAngle", "setInterceptionAngle", "interceptionAngle", "interceptionAngleTg", "prevX", "prevY", "H", "Ljava/lang/Integer;", "touchSlop", "(Landroid/graphics/drawable/Drawable;)I", "boundsWidth", "boundsHeight", "A11yHelper", "ActiveRange", "ChangedListener", Command.HTTP_HEADER_RANGE, "Thumb", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public class SliderView extends View {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final ActiveRange activeRange;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private Thumb thumbOnTouch;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private boolean interactive;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private float interceptionAngle;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private float interceptionAngleTg;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private float prevX;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private float prevY;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private Integer touchSlop;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final SliderDrawDelegate sliderDrawDelegate;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ObserverList listeners;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private ValueAnimator sliderAnimator;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private ValueAnimator sliderSecondaryAnimator;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final SliderView$animatorListener$1 animatorListener;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final SliderView$animatorSecondaryListener$1 animatorSecondaryListener;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final List ranges;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private long animationDuration;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private AccelerateDecelerateInterpolator animationInterpolator;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private boolean animationEnabled;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private float minValue;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private float maxValue;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private Drawable activeTickMarkDrawable;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private Drawable inactiveTickMarkDrawable;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private Drawable activeTrackDrawable;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private Drawable inactiveTrackDrawable;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private float thumbValue;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private Drawable thumbDrawable;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private TextDrawable thumbTextDrawable;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private Float thumbSecondaryValue;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private final A11yHelper a11yHelper;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private Drawable thumbSecondaryDrawable;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private TextDrawable thumbSecondTextDrawable;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private int maxTickmarkOrThumbWidth;

    @Metadata(m150670d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0014\u001a\u00020\u0013*\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u000f*\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001e\u001a\u00020\f2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00060\u001cH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010\"\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 H\u0014¢\u0006\u0004\b\"\u0010#J)\u0010(\u001a\u00020'2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u00062\b\u0010&\u001a\u0004\u0018\u00010%H\u0014¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010/\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00102\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b0\u00101¨\u00063"}, m150671d2 = {"Lcom/yandex/div/internal/widget/slider/SliderView$A11yHelper;", "Landroidx/customview/widget/ExploreByTouchHelper;", "Lcom/yandex/div/internal/widget/slider/SliderView;", "slider", "<init>", "(Lcom/yandex/div/internal/widget/slider/SliderView;Lcom/yandex/div/internal/widget/slider/SliderView;)V", "", "virtualViewId", "", "b0", "(I)Ljava/lang/String;", "index", "", "e0", "(I)V", "", "value", "a0", "(IF)V", "Lcom/yandex/div/internal/widget/slider/SliderView$Thumb;", "c0", "(I)Lcom/yandex/div/internal/widget/slider/SliderView$Thumb;", "d0", "(I)F", "x", "y", "B", "(FF)I", "", "virtualViewIds", "C", "(Ljava/util/List;)V", "Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;", "node", "Q", "(ILandroidx/core/view/accessibility/AccessibilityNodeInfoCompat;)V", "action", "Landroid/os/Bundle;", "arguments", "", "M", "(IILandroid/os/Bundle;)Z", CampaignEx.JSON_KEY_AD_Q, "Lcom/yandex/div/internal/widget/slider/SliderView;", "Landroid/graphics/Rect;", "r", "Landroid/graphics/Rect;", "bounds", "Z", "()I", "step", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    private final class A11yHelper extends ExploreByTouchHelper {

        /* JADX INFO: renamed from: q, reason: from kotlin metadata */
        private final SliderView slider;

        /* JADX INFO: renamed from: r, reason: from kotlin metadata */
        private final Rect bounds;

        /* JADX INFO: renamed from: s */
        final /* synthetic */ SliderView f136083s;

        /* JADX INFO: loaded from: classes5.dex */
        @Metadata(m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
        public /* synthetic */ class WhenMappings {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f136084a;

            static {
                int[] iArr = new int[Thumb.values().length];
                try {
                    iArr[Thumb.THUMB.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Thumb.THUMB_SECONDARY.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f136084a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public A11yHelper(SliderView sliderView, SliderView slider) {
            super(slider);
            Intrinsics.m151744j(slider, "slider");
            this.f136083s = sliderView;
            this.slider = slider;
            this.bounds = new Rect();
        }

        /* JADX INFO: renamed from: Z */
        private final int m123925Z() {
            return Math.max(MathKt.m151830c(((double) (this.f136083s.getMaxValue() - this.f136083s.getMinValue())) * 0.05d), 1);
        }

        /* JADX INFO: renamed from: a0 */
        private final void m123926a0(int virtualViewId, float value) {
            this.f136083s.m123894N(m123928c0(virtualViewId), this.f136083s.m123885C(value), false, true);
            m28864X(virtualViewId, 4);
            m28852F(virtualViewId);
        }

        /* JADX INFO: renamed from: b0 */
        private final String m123927b0(int virtualViewId) {
            if (this.f136083s.getThumbSecondaryValue() == null) {
                return "";
            }
            if (virtualViewId == 0) {
                String string = this.f136083s.getContext().getString(R.string.f131636b);
                Intrinsics.m151743i(string, "context.getString(R.string.div_slider_range_start)");
                return string;
            }
            if (virtualViewId != 1) {
                return "";
            }
            String string2 = this.f136083s.getContext().getString(R.string.f131635a);
            Intrinsics.m151743i(string2, "context.getString(R.string.div_slider_range_end)");
            return string2;
        }

        /* JADX INFO: renamed from: c0 */
        private final Thumb m123928c0(int i3) {
            if (i3 != 0 && this.f136083s.getThumbSecondaryValue() != null) {
                return Thumb.THUMB_SECONDARY;
            }
            return Thumb.THUMB;
        }

        /* JADX INFO: renamed from: d0 */
        private final float m123929d0(int i3) {
            Float thumbSecondaryValue;
            if (i3 != 0 && (thumbSecondaryValue = this.f136083s.getThumbSecondaryValue()) != null) {
                return thumbSecondaryValue.floatValue();
            }
            return this.f136083s.getThumbValue();
        }

        /* JADX INFO: renamed from: e0 */
        private final void m123930e0(int index) {
            int iM123918x;
            int iM123917w;
            if (index == 1) {
                SliderView sliderView = this.f136083s;
                iM123918x = sliderView.m123918x(sliderView.getThumbSecondaryDrawable());
                SliderView sliderView2 = this.f136083s;
                iM123917w = sliderView2.m123917w(sliderView2.getThumbSecondaryDrawable());
            } else {
                SliderView sliderView3 = this.f136083s;
                iM123918x = sliderView3.m123918x(sliderView3.getThumbDrawable());
                SliderView sliderView4 = this.f136083s;
                iM123917w = sliderView4.m123917w(sliderView4.getThumbDrawable());
            }
            int iM123898R = SliderView.m123898R(this.f136083s, m123929d0(index), 0, 1, null) + this.slider.getPaddingLeft();
            Rect rect = this.bounds;
            rect.left = iM123898R;
            rect.right = iM123898R + iM123918x;
            int i3 = iM123917w / 2;
            rect.top = (this.slider.getHeight() / 2) - i3;
            this.bounds.bottom = (this.slider.getHeight() / 2) + i3;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        /* JADX INFO: renamed from: B */
        protected int mo28849B(float x2, float y2) {
            if (x2 < this.f136083s.getLeftPaddingOffset()) {
                return 0;
            }
            int i3 = WhenMappings.f136084a[this.f136083s.m123919y((int) x2).ordinal()];
            if (i3 == 1) {
                return 0;
            }
            if (i3 == 2) {
                return 1;
            }
            throw new NoWhenBranchMatchedException();
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        /* JADX INFO: renamed from: C */
        protected void mo28850C(List virtualViewIds) {
            Intrinsics.m151744j(virtualViewIds, "virtualViewIds");
            virtualViewIds.add(0);
            if (this.f136083s.getThumbSecondaryValue() != null) {
                virtualViewIds.add(1);
            }
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        /* JADX INFO: renamed from: M */
        protected boolean mo28856M(int virtualViewId, int action, Bundle arguments) {
            if (action == 4096) {
                m123926a0(virtualViewId, m123929d0(virtualViewId) + m123925Z());
                return true;
            }
            if (action == 8192) {
                m123926a0(virtualViewId, m123929d0(virtualViewId) - m123925Z());
                return true;
            }
            if (action != 16908349 || arguments == null || !arguments.containsKey("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE")) {
                return false;
            }
            m123926a0(virtualViewId, arguments.getFloat("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE"));
            return true;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        /* JADX INFO: renamed from: Q */
        protected void mo28860Q(int virtualViewId, AccessibilityNodeInfoCompat node) {
            Intrinsics.m151744j(node, "node");
            node.m28383p0(SeekBar.class.getName());
            node.m28333O0(AccessibilityNodeInfoCompat.RangeInfoCompat.m28435a(0, this.f136083s.getMinValue(), this.f136083s.getMaxValue(), m123929d0(virtualViewId)));
            StringBuilder sb = new StringBuilder();
            CharSequence contentDescription = this.slider.getContentDescription();
            if (contentDescription != null) {
                sb.append(contentDescription);
                sb.append(StringUtils.COMMA);
            }
            sb.append(m123927b0(virtualViewId));
            node.m28390t0(sb.toString());
            node.m28358b(AccessibilityNodeInfoCompat.AccessibilityActionCompat.f36142q);
            node.m28358b(AccessibilityNodeInfoCompat.AccessibilityActionCompat.f36143r);
            m123930e0(virtualViewId);
            node.m28374k0(this.bounds);
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000b\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\t\u0010\bR\u0011\u0010\f\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u000e\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000b¨\u0006\u000f"}, m150671d2 = {"Lcom/yandex/div/internal/widget/slider/SliderView$ActiveRange;", "", "<init>", "(Lcom/yandex/div/internal/widget/slider/SliderView;)V", "", "one", "another", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(FLjava/lang/Float;)F", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()F", "start", "a", TtmlNode.END, "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    private final class ActiveRange {
        public ActiveRange() {
        }

        /* JADX INFO: renamed from: c */
        private final float m123931c(float one, Float another) {
            return another != null ? Math.max(one, another.floatValue()) : one;
        }

        /* JADX INFO: renamed from: d */
        private final float m123932d(float one, Float another) {
            return another != null ? Math.min(one, another.floatValue()) : one;
        }

        /* JADX INFO: renamed from: a */
        public final float m123933a() {
            return !SliderView.this.m123886D() ? SliderView.this.getThumbValue() : m123931c(SliderView.this.getThumbValue(), SliderView.this.getThumbSecondaryValue());
        }

        /* JADX INFO: renamed from: b */
        public final float m123934b() {
            return !SliderView.this.m123886D() ? SliderView.this.getMinValue() : m123932d(SliderView.this.getThumbValue(), SliderView.this.getThumbSecondaryValue());
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, m150671d2 = {"Lcom/yandex/div/internal/widget/slider/SliderView$ChangedListener;", "", "", "value", "", "a", "(F)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Float;)V", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public interface ChangedListener {
        /* JADX INFO: renamed from: a */
        void mo121863a(float value);

        /* JADX INFO: renamed from: b */
        void mo121864b(Float value);
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u000f\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0006\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\nR\"\u0010\u0016\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u001a\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0011\u001a\u0004\b\u0018\u0010\u0013\"\u0004\b\u0019\u0010\u0015R$\u0010 \u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u001c\u001a\u0004\b\u0005\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010\"\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u001c\u001a\u0004\b\u0017\u0010\u001d\"\u0004\b!\u0010\u001fR\"\u0010%\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010\u0011\u001a\u0004\b#\u0010\u0013\"\u0004\b$\u0010\u0015R\"\u0010'\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\f\u0010\u0013\"\u0004\b&\u0010\u0015¨\u0006("}, m150671d2 = {"Lcom/yandex/div/internal/widget/slider/SliderView$Range;", "", "<init>", "()V", "", "a", "F", "h", "()F", TtmlNode.TAG_P, "(F)V", "startValue", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", CampaignEx.JSON_KEY_AD_K, "endValue", "", "I", "f", "()I", C13832nb.f102296q, "(I)V", "marginStart", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "m", "marginEnd", "Landroid/graphics/drawable/Drawable;", "Landroid/graphics/drawable/Drawable;", "()Landroid/graphics/drawable/Drawable;", "i", "(Landroid/graphics/drawable/Drawable;)V", "activeTrackDrawable", "l", "inactiveTrackDrawable", "g", "o", "startPosition", "j", "endPosition", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Range {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private float startValue;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private float endValue;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private int marginStart;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private int marginEnd;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private Drawable activeTrackDrawable;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private Drawable inactiveTrackDrawable;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private int startPosition;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        private int endPosition;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Drawable getActiveTrackDrawable() {
            return this.activeTrackDrawable;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getEndPosition() {
            return this.endPosition;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final float getEndValue() {
            return this.endValue;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final Drawable getInactiveTrackDrawable() {
            return this.inactiveTrackDrawable;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final int getMarginEnd() {
            return this.marginEnd;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final int getMarginStart() {
            return this.marginStart;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final int getStartPosition() {
            return this.startPosition;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final float getStartValue() {
            return this.startValue;
        }

        /* JADX INFO: renamed from: i */
        public final void m123943i(Drawable drawable) {
            this.activeTrackDrawable = drawable;
        }

        /* JADX INFO: renamed from: j */
        public final void m123944j(int i3) {
            this.endPosition = i3;
        }

        /* JADX INFO: renamed from: k */
        public final void m123945k(float f3) {
            this.endValue = f3;
        }

        /* JADX INFO: renamed from: l */
        public final void m123946l(Drawable drawable) {
            this.inactiveTrackDrawable = drawable;
        }

        /* JADX INFO: renamed from: m */
        public final void m123947m(int i3) {
            this.marginEnd = i3;
        }

        /* JADX INFO: renamed from: n */
        public final void m123948n(int i3) {
            this.marginStart = i3;
        }

        /* JADX INFO: renamed from: o */
        public final void m123949o(int i3) {
            this.startPosition = i3;
        }

        /* JADX INFO: renamed from: p */
        public final void m123950p(float f3) {
            this.startValue = f3;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m150671d2 = {"Lcom/yandex/div/internal/widget/slider/SliderView$Thumb;", "", "<init>", "(Ljava/lang/String;I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    private enum Thumb {
        THUMB,
        THUMB_SECONDARY
    }

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f136097a;

        static {
            int[] iArr = new int[Thumb.values().length];
            try {
                iArr[Thumb.THUMB.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Thumb.THUMB_SECONDARY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f136097a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SliderView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        Intrinsics.m151744j(context, "context");
        this.sliderDrawDelegate = new SliderDrawDelegate();
        this.listeners = new ObserverList();
        this.animatorListener = new SliderView$animatorListener$1(this);
        this.animatorSecondaryListener = new SliderView$animatorSecondaryListener$1(this);
        this.ranges = new ArrayList();
        this.animationDuration = 300L;
        this.animationInterpolator = new AccelerateDecelerateInterpolator();
        this.animationEnabled = true;
        this.maxValue = 100.0f;
        this.thumbValue = this.minValue;
        A11yHelper a11yHelper = new A11yHelper(this, this);
        this.a11yHelper = a11yHelper;
        ViewCompat.m27958w0(this, a11yHelper);
        setAccessibilityLiveRegion(1);
        this.maxTickmarkOrThumbWidth = -1;
        this.activeRange = new ActiveRange();
        this.thumbOnTouch = Thumb.THUMB;
        this.interactive = true;
        this.interceptionAngle = 45.0f;
        this.interceptionAngleTg = (float) Math.tan(45.0f);
    }

    /* JADX INFO: renamed from: A */
    private final int m123883A(int viewWidth) {
        return ((viewWidth - getPaddingLeft()) - getPaddingRight()) - getMaxTickmarkOrThumbWidth();
    }

    /* JADX INFO: renamed from: B */
    static /* synthetic */ int m123884B(SliderView sliderView, int i3, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getTrackLength");
        }
        if ((i4 & 1) != 0) {
            i3 = sliderView.getWidth();
        }
        return sliderView.m123883A(i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public final float m123885C(float f3) {
        return Math.min(Math.max(f3, this.minValue), this.maxValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public final boolean m123886D() {
        return this.thumbSecondaryValue != null;
    }

    /* JADX INFO: renamed from: E */
    private final int m123887E(int desiredSize, int measureSpec) {
        int mode = View.MeasureSpec.getMode(measureSpec);
        int size = View.MeasureSpec.getSize(measureSpec);
        if (mode != Integer.MIN_VALUE) {
            return mode != 1073741824 ? desiredSize : size;
        }
        return Math.min(desiredSize, size);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public final void m123888F(Float prevValue, float newValue) {
        if (Intrinsics.m151737c(prevValue, newValue)) {
            return;
        }
        Iterator<E> it = this.listeners.iterator();
        while (it.hasNext()) {
            ((ChangedListener) it.next()).mo121863a(newValue);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public final void m123889G(Float prevValue, Float newValue) {
        if (Intrinsics.m151738d(prevValue, newValue)) {
            return;
        }
        Iterator<E> it = this.listeners.iterator();
        while (it.hasNext()) {
            ((ChangedListener) it.next()).mo121864b(newValue);
        }
    }

    /* JADX INFO: renamed from: H */
    private static final void m123890H(Range range, SliderView sliderView, Canvas canvas, Drawable drawable, int i3, int i4) {
        sliderView.sliderDrawDelegate.m123876f(canvas, drawable, i3, i4);
    }

    /* JADX INFO: renamed from: I */
    static /* synthetic */ void m123891I(Range range, SliderView sliderView, Canvas canvas, Drawable drawable, int i3, int i4, int i5, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onDraw$lambda$10$drawTrackPart");
        }
        if ((i5 & 16) != 0) {
            i3 = range.getStartPosition();
        }
        int i6 = i3;
        if ((i5 & 32) != 0) {
            i4 = range.getEndPosition();
        }
        m123890H(range, sliderView, canvas, drawable, i6, i4);
    }

    /* JADX INFO: renamed from: L */
    private final void m123892L() {
        m123902V(m123885C(this.thumbValue), false, true);
        if (m123886D()) {
            Float f3 = this.thumbSecondaryValue;
            m123900T(f3 != null ? Float.valueOf(m123885C(f3.floatValue())) : null, false, true);
        }
    }

    /* JADX INFO: renamed from: M */
    private final void m123893M() {
        m123902V(MathKt.m151831d(this.thumbValue), false, true);
        Float f3 = this.thumbSecondaryValue;
        if (f3 != null) {
            m123900T(Float.valueOf(MathKt.m151831d(f3.floatValue())), false, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N */
    public final void m123894N(Thumb thumb, float value, boolean animated, boolean forced) {
        int i3 = WhenMappings.f136097a[thumb.ordinal()];
        if (i3 == 1) {
            m123902V(value, animated, forced);
        } else {
            if (i3 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            m123900T(Float.valueOf(value), animated, forced);
        }
    }

    /* JADX INFO: renamed from: O */
    static /* synthetic */ void m123895O(SliderView sliderView, Thumb thumb, float f3, boolean z2, boolean z3, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setValueToThumb");
        }
        if ((i3 & 8) != 0) {
            z3 = false;
        }
        sliderView.m123894N(thumb, f3, z2, z3);
    }

    /* JADX INFO: renamed from: P */
    private final int m123896P(float f3, int i3) {
        return MathKt.m151831d((m123883A(i3) / (this.maxValue - this.minValue)) * (ViewsKt.m120822f(this) ? this.maxValue - f3 : f3 - this.minValue));
    }

    /* JADX INFO: renamed from: Q */
    private final int m123897Q(int i3) {
        return m123898R(this, i3, 0, 1, null);
    }

    /* JADX INFO: renamed from: R */
    static /* synthetic */ int m123898R(SliderView sliderView, float f3, int i3, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toPosition");
        }
        if ((i4 & 1) != 0) {
            i3 = sliderView.getWidth();
        }
        return sliderView.m123896P(f3, i3);
    }

    /* JADX INFO: renamed from: S */
    private final float m123899S(int i3) {
        float f3 = this.minValue;
        float fM123884B = (i3 * (this.maxValue - f3)) / m123884B(this, 0, 1, null);
        if (ViewsKt.m120822f(this)) {
            fM123884B = (this.maxValue - fM123884B) - 1;
        }
        return f3 + fM123884B;
    }

    /* JADX INFO: renamed from: T */
    private final void m123900T(Float value, boolean animated, boolean forced) {
        ValueAnimator valueAnimator;
        Float f3;
        Float fValueOf = value != null ? Float.valueOf(m123885C(value.floatValue())) : null;
        if (Intrinsics.m151738d(this.thumbSecondaryValue, fValueOf)) {
            return;
        }
        if (!animated || !this.animationEnabled || (f3 = this.thumbSecondaryValue) == null || fValueOf == null) {
            if (forced && (valueAnimator = this.sliderSecondaryAnimator) != null) {
                valueAnimator.cancel();
            }
            if (forced || this.sliderSecondaryAnimator == null) {
                this.animatorSecondaryListener.m123955b(this.thumbSecondaryValue);
                this.thumbSecondaryValue = fValueOf;
                m123889G(this.animatorSecondaryListener.m123954a(), this.thumbSecondaryValue);
            }
        } else {
            if (this.sliderSecondaryAnimator == null) {
                this.animatorSecondaryListener.m123955b(f3);
            }
            ValueAnimator valueAnimator2 = this.sliderSecondaryAnimator;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            Float f4 = this.thumbSecondaryValue;
            Intrinsics.m151741g(f4);
            ValueAnimator trySetThumbSecondaryValue$lambda$5 = ValueAnimator.ofFloat(f4.floatValue(), fValueOf.floatValue());
            trySetThumbSecondaryValue$lambda$5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.yandex.div.internal.widget.slider.b
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                    SliderView.m123901U(this.f136105a, valueAnimator3);
                }
            });
            trySetThumbSecondaryValue$lambda$5.addListener(this.animatorSecondaryListener);
            Intrinsics.m151743i(trySetThumbSecondaryValue$lambda$5, "trySetThumbSecondaryValue$lambda$5");
            setBaseParams(trySetThumbSecondaryValue$lambda$5);
            trySetThumbSecondaryValue$lambda$5.start();
            this.sliderSecondaryAnimator = trySetThumbSecondaryValue$lambda$5;
        }
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U */
    public static final void m123901U(SliderView this$0, ValueAnimator it) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.m151742h(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        this$0.thumbSecondaryValue = (Float) animatedValue;
        this$0.postInvalidateOnAnimation();
    }

    /* JADX INFO: renamed from: V */
    private final void m123902V(float value, boolean animated, boolean forced) {
        ValueAnimator valueAnimator;
        float fM123885C = m123885C(value);
        float f3 = this.thumbValue;
        if (f3 == fM123885C) {
            return;
        }
        if (animated && this.animationEnabled) {
            if (this.sliderAnimator == null) {
                this.animatorListener.m123953b(f3);
            }
            ValueAnimator valueAnimator2 = this.sliderAnimator;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            ValueAnimator trySetThumbValue$lambda$3 = ValueAnimator.ofFloat(this.thumbValue, fM123885C);
            trySetThumbValue$lambda$3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.yandex.div.internal.widget.slider.a
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                    SliderView.m123903W(this.f136104a, valueAnimator3);
                }
            });
            trySetThumbValue$lambda$3.addListener(this.animatorListener);
            Intrinsics.m151743i(trySetThumbValue$lambda$3, "trySetThumbValue$lambda$3");
            setBaseParams(trySetThumbValue$lambda$3);
            trySetThumbValue$lambda$3.start();
            this.sliderAnimator = trySetThumbValue$lambda$3;
        } else {
            if (forced && (valueAnimator = this.sliderAnimator) != null) {
                valueAnimator.cancel();
            }
            if (forced || this.sliderAnimator == null) {
                this.animatorListener.m123953b(this.thumbValue);
                this.thumbValue = fM123885C;
                m123888F(Float.valueOf(this.animatorListener.m123952a()), this.thumbValue);
            }
        }
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W */
    public static final void m123903W(SliderView this$0, ValueAnimator it) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.m151742h(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        this$0.thumbValue = ((Float) animatedValue).floatValue();
        this$0.postInvalidateOnAnimation();
    }

    private final int getMaxTickmarkOrThumbWidth() {
        if (this.maxTickmarkOrThumbWidth == -1) {
            this.maxTickmarkOrThumbWidth = Math.max(Math.max(m123918x(this.activeTickMarkDrawable), m123918x(this.inactiveTickMarkDrawable)), Math.max(m123918x(this.thumbDrawable), m123918x(this.thumbSecondaryDrawable)));
        }
        return this.maxTickmarkOrThumbWidth;
    }

    private final void setBaseParams(ValueAnimator valueAnimator) {
        valueAnimator.setDuration(this.animationDuration);
        valueAnimator.setInterpolator(this.animationInterpolator);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public final int m123917w(Drawable drawable) {
        Rect bounds;
        if (drawable == null || (bounds = drawable.getBounds()) == null) {
            return 0;
        }
        return bounds.height();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public final int m123918x(Drawable drawable) {
        Rect bounds;
        if (drawable == null || (bounds = drawable.getBounds()) == null) {
            return 0;
        }
        return bounds.width();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public final Thumb m123919y(int position) {
        if (!m123886D()) {
            return Thumb.THUMB;
        }
        int iAbs = Math.abs(position - m123898R(this, this.thumbValue, 0, 1, null));
        Float f3 = this.thumbSecondaryValue;
        Intrinsics.m151741g(f3);
        return iAbs < Math.abs(position - m123898R(this, f3.floatValue(), 0, 1, null)) ? Thumb.THUMB : Thumb.THUMB_SECONDARY;
    }

    /* JADX INFO: renamed from: z */
    private final float m123920z(int position) {
        return (this.inactiveTickMarkDrawable == null && this.activeTickMarkDrawable == null) ? m123899S(position) : MathKt.m151831d(m123899S(position));
    }

    /* JADX INFO: renamed from: J */
    public final void m123921J(Float value, boolean animated) {
        m123900T(value, animated, true);
    }

    /* JADX INFO: renamed from: K */
    public final void m123922K(float value, boolean animated) {
        m123902V(value, animated, true);
    }

    @Override // android.view.View
    protected boolean dispatchHoverEvent(MotionEvent event) {
        Intrinsics.m151744j(event, "event");
        return this.a11yHelper.m28866v(event) || super.dispatchHoverEvent(event);
    }

    @Override // android.view.View
    public boolean dispatchKeyEvent(KeyEvent event) {
        Intrinsics.m151744j(event, "event");
        return this.a11yHelper.m28867w(event) || super.dispatchKeyEvent(event);
    }

    @Nullable
    public final Drawable getActiveTickMarkDrawable() {
        return this.activeTickMarkDrawable;
    }

    @Nullable
    public final Drawable getActiveTrackDrawable() {
        return this.activeTrackDrawable;
    }

    public final long getAnimationDuration() {
        return this.animationDuration;
    }

    public final boolean getAnimationEnabled() {
        return this.animationEnabled;
    }

    @NotNull
    public final AccelerateDecelerateInterpolator getAnimationInterpolator() {
        return this.animationInterpolator;
    }

    @Nullable
    public final Drawable getInactiveTickMarkDrawable() {
        return this.inactiveTickMarkDrawable;
    }

    @Nullable
    public final Drawable getInactiveTrackDrawable() {
        return this.inactiveTrackDrawable;
    }

    public final boolean getInteractive() {
        return this.interactive;
    }

    public final float getInterceptionAngle() {
        return this.interceptionAngle;
    }

    public final float getMaxValue() {
        return this.maxValue;
    }

    public final float getMinValue() {
        return this.minValue;
    }

    @NotNull
    public final List<Range> getRanges() {
        return this.ranges;
    }

    @Override // android.view.View
    protected int getSuggestedMinimumHeight() {
        Integer num;
        int iMax = Math.max(m123917w(this.activeTrackDrawable), m123917w(this.inactiveTrackDrawable));
        Iterator it = this.ranges.iterator();
        if (it.hasNext()) {
            Range range = (Range) it.next();
            Integer numValueOf = Integer.valueOf(Math.max(m123917w(range.getActiveTrackDrawable()), m123917w(range.getInactiveTrackDrawable())));
            while (it.hasNext()) {
                Range range2 = (Range) it.next();
                Integer numValueOf2 = Integer.valueOf(Math.max(m123917w(range2.getActiveTrackDrawable()), m123917w(range2.getInactiveTrackDrawable())));
                if (numValueOf.compareTo(numValueOf2) < 0) {
                    numValueOf = numValueOf2;
                }
            }
            num = numValueOf;
        } else {
            num = null;
        }
        return Math.max(Math.max(m123917w(this.thumbDrawable), m123917w(this.thumbSecondaryDrawable)), Math.max(iMax, num != null ? num.intValue() : 0));
    }

    @Override // android.view.View
    protected int getSuggestedMinimumWidth() {
        int iMax = Math.max(Math.max(m123918x(this.thumbDrawable), m123918x(this.thumbSecondaryDrawable)), Math.max(m123918x(this.activeTrackDrawable), m123918x(this.inactiveTrackDrawable)) * ((int) ((this.maxValue - this.minValue) + 1)));
        TextDrawable textDrawable = this.thumbTextDrawable;
        int intrinsicWidth = textDrawable != null ? textDrawable.getIntrinsicWidth() : 0;
        TextDrawable textDrawable2 = this.thumbSecondTextDrawable;
        return Math.max(iMax, Math.max(intrinsicWidth, textDrawable2 != null ? textDrawable2.getIntrinsicWidth() : 0));
    }

    @Nullable
    public final Drawable getThumbDrawable() {
        return this.thumbDrawable;
    }

    @Nullable
    public final TextDrawable getThumbSecondTextDrawable() {
        return this.thumbSecondTextDrawable;
    }

    @Nullable
    public final Drawable getThumbSecondaryDrawable() {
        return this.thumbSecondaryDrawable;
    }

    @Nullable
    public final Float getThumbSecondaryValue() {
        return this.thumbSecondaryValue;
    }

    @Nullable
    public final TextDrawable getThumbTextDrawable() {
        return this.thumbTextDrawable;
    }

    public final float getThumbValue() {
        return this.thumbValue;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int i3;
        Intrinsics.m151744j(canvas, "canvas");
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(getPaddingLeft() + (getMaxTickmarkOrThumbWidth() / 2), getPaddingTop());
        int iSave = canvas.save();
        for (Range range : this.ranges) {
            canvas.clipRect(range.getStartPosition() - range.getMarginStart(), 0.0f, range.getEndPosition() + range.getMarginEnd(), getHeight(), Region.Op.DIFFERENCE);
        }
        this.sliderDrawDelegate.m123873c(canvas, this.inactiveTrackDrawable);
        float fM123934b = this.activeRange.m123934b();
        float fM123933a = this.activeRange.m123933a();
        int iM123898R = m123898R(this, fM123934b, 0, 1, null);
        int iM123898R2 = m123898R(this, fM123933a, 0, 1, null);
        this.sliderDrawDelegate.m123876f(canvas, this.activeTrackDrawable, RangesKt.m151907h(iM123898R, iM123898R2), RangesKt.m151903d(iM123898R2, iM123898R));
        canvas.restoreToCount(iSave);
        for (Range range2 : this.ranges) {
            if (range2.getEndPosition() < iM123898R || range2.getStartPosition() > iM123898R2) {
                i3 = iM123898R2;
                m123891I(range2, this, canvas, range2.getInactiveTrackDrawable(), 0, 0, 48, null);
            } else if (range2.getStartPosition() < iM123898R || range2.getEndPosition() > iM123898R2) {
                i3 = iM123898R2;
                if (range2.getStartPosition() < iM123898R && range2.getEndPosition() <= i3) {
                    m123891I(range2, this, canvas, range2.getInactiveTrackDrawable(), 0, RangesKt.m151903d(iM123898R - 1, range2.getStartPosition()), 16, null);
                    m123891I(range2, this, canvas, range2.getActiveTrackDrawable(), iM123898R, 0, 32, null);
                } else if (range2.getStartPosition() < iM123898R || range2.getEndPosition() <= i3) {
                    m123891I(range2, this, canvas, range2.getInactiveTrackDrawable(), 0, 0, 48, null);
                    m123890H(range2, this, canvas, range2.getActiveTrackDrawable(), iM123898R, i3);
                } else {
                    m123891I(range2, this, canvas, range2.getActiveTrackDrawable(), 0, i3, 16, null);
                    m123891I(range2, this, canvas, range2.getInactiveTrackDrawable(), RangesKt.m151907h(i3 + 1, range2.getEndPosition()), 0, 32, null);
                }
            } else {
                i3 = iM123898R2;
                m123891I(range2, this, canvas, range2.getActiveTrackDrawable(), 0, 0, 48, null);
            }
            iM123898R2 = i3;
        }
        int i4 = (int) this.minValue;
        int i5 = (int) this.maxValue;
        if (i4 <= i5) {
            while (true) {
                this.sliderDrawDelegate.m123874d(canvas, (i4 > ((int) fM123933a) || ((int) fM123934b) > i4) ? this.inactiveTickMarkDrawable : this.activeTickMarkDrawable, m123897Q(i4));
                if (i4 == i5) {
                    break;
                } else {
                    i4++;
                }
            }
        }
        this.sliderDrawDelegate.m123875e(canvas, m123898R(this, this.thumbValue, 0, 1, null), this.thumbDrawable, (int) this.thumbValue, this.thumbTextDrawable);
        if (m123886D()) {
            SliderDrawDelegate sliderDrawDelegate = this.sliderDrawDelegate;
            Float f3 = this.thumbSecondaryValue;
            Intrinsics.m151741g(f3);
            int iM123898R3 = m123898R(this, f3.floatValue(), 0, 1, null);
            Drawable drawable = this.thumbSecondaryDrawable;
            Float f4 = this.thumbSecondaryValue;
            Intrinsics.m151741g(f4);
            sliderDrawDelegate.m123875e(canvas, iM123898R3, drawable, (int) f4.floatValue(), this.thumbSecondTextDrawable);
        }
        canvas.restore();
    }

    @Override // android.view.View
    protected void onFocusChanged(boolean gainFocus, int direction, Rect previouslyFocusedRect) {
        super.onFocusChanged(gainFocus, direction, previouslyFocusedRect);
        this.a11yHelper.m28855L(gainFocus, direction, previouslyFocusedRect);
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int suggestedMinimumWidth = getSuggestedMinimumWidth() + getPaddingLeft() + getPaddingRight();
        int suggestedMinimumHeight = getSuggestedMinimumHeight() + getPaddingTop() + getPaddingBottom();
        int iM123887E = m123887E(suggestedMinimumWidth, widthMeasureSpec);
        int iM123887E2 = m123887E(suggestedMinimumHeight, heightMeasureSpec);
        setMeasuredDimension(iM123887E, iM123887E2);
        this.sliderDrawDelegate.m123877h(m123883A(iM123887E), (iM123887E2 - getPaddingTop()) - getPaddingBottom());
        for (Range range : this.ranges) {
            range.m123949o(m123896P(Math.max(range.getStartValue(), this.minValue), iM123887E) + range.getMarginStart());
            range.m123944j(m123896P(Math.min(range.getEndValue(), this.maxValue), iM123887E) - range.getMarginEnd());
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent ev) {
        int scaledTouchSlop;
        Intrinsics.m151744j(ev, "ev");
        if (!this.interactive) {
            return false;
        }
        int x2 = (((int) ev.getX()) - getPaddingLeft()) - (getMaxTickmarkOrThumbWidth() / 2);
        int action = ev.getAction();
        if (action == 0) {
            Thumb thumbM123919y = m123919y(x2);
            this.thumbOnTouch = thumbM123919y;
            m123895O(this, thumbM123919y, m123920z(x2), this.animationEnabled, false, 8, null);
            this.prevX = ev.getX();
            this.prevY = ev.getY();
            return true;
        }
        if (action == 1) {
            m123895O(this, this.thumbOnTouch, m123920z(x2), this.animationEnabled, false, 8, null);
            return true;
        }
        if (action != 2) {
            return false;
        }
        m123894N(this.thumbOnTouch, m123920z(x2), false, true);
        Integer num = this.touchSlop;
        if (num != null) {
            scaledTouchSlop = num.intValue();
        } else {
            scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
            this.touchSlop = Integer.valueOf(scaledTouchSlop);
        }
        float fAbs = Math.abs(ev.getY() - this.prevY);
        if (fAbs < scaledTouchSlop) {
            getParent().requestDisallowInterceptTouchEvent(true);
        } else {
            getParent().requestDisallowInterceptTouchEvent(fAbs / Math.abs(ev.getX() - this.prevX) <= this.interceptionAngleTg);
        }
        this.prevX = ev.getX();
        this.prevY = ev.getY();
        return true;
    }

    public final void setActiveTickMarkDrawable(@Nullable Drawable drawable) {
        this.activeTickMarkDrawable = drawable;
        this.maxTickmarkOrThumbWidth = -1;
        m123893M();
        invalidate();
    }

    public final void setActiveTrackDrawable(@Nullable Drawable drawable) {
        this.activeTrackDrawable = drawable;
        invalidate();
    }

    public final void setAnimationDuration(long j3) {
        if (this.animationDuration == j3 || j3 < 0) {
            return;
        }
        this.animationDuration = j3;
    }

    public final void setAnimationEnabled(boolean z2) {
        this.animationEnabled = z2;
    }

    public final void setAnimationInterpolator(@NotNull AccelerateDecelerateInterpolator accelerateDecelerateInterpolator) {
        Intrinsics.m151744j(accelerateDecelerateInterpolator, "<set-?>");
        this.animationInterpolator = accelerateDecelerateInterpolator;
    }

    public final void setInactiveTickMarkDrawable(@Nullable Drawable drawable) {
        this.inactiveTickMarkDrawable = drawable;
        this.maxTickmarkOrThumbWidth = -1;
        m123893M();
        invalidate();
    }

    public final void setInactiveTrackDrawable(@Nullable Drawable drawable) {
        this.inactiveTrackDrawable = drawable;
        invalidate();
    }

    public final void setInteractive(boolean z2) {
        this.interactive = z2;
    }

    public final void setInterceptionAngle(float f3) {
        float fMax = Math.max(45.0f, Math.abs(f3) % 90);
        this.interceptionAngle = fMax;
        this.interceptionAngleTg = (float) Math.tan(fMax);
    }

    public final void setMaxValue(float f3) {
        if (this.maxValue == f3) {
            return;
        }
        setMinValue(Math.min(this.minValue, f3 - 1.0f));
        this.maxValue = f3;
        m123892L();
        invalidate();
    }

    public final void setMinValue(float f3) {
        if (this.minValue == f3) {
            return;
        }
        setMaxValue(Math.max(this.maxValue, 1.0f + f3));
        this.minValue = f3;
        m123892L();
        invalidate();
    }

    public final void setThumbDrawable(@Nullable Drawable drawable) {
        this.thumbDrawable = drawable;
        this.maxTickmarkOrThumbWidth = -1;
        invalidate();
    }

    public final void setThumbSecondTextDrawable(@Nullable TextDrawable textDrawable) {
        this.thumbSecondTextDrawable = textDrawable;
        invalidate();
    }

    public final void setThumbSecondaryDrawable(@Nullable Drawable drawable) {
        this.thumbSecondaryDrawable = drawable;
        this.maxTickmarkOrThumbWidth = -1;
        invalidate();
    }

    public final void setThumbTextDrawable(@Nullable TextDrawable textDrawable) {
        this.thumbTextDrawable = textDrawable;
        invalidate();
    }

    /* JADX INFO: renamed from: u */
    public final void m123923u(ChangedListener listener) {
        Intrinsics.m151744j(listener, "listener");
        this.listeners.m120098f(listener);
    }

    /* JADX INFO: renamed from: v */
    public final void m123924v() {
        this.listeners.clear();
    }
}
