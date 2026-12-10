package com.yandex.div.core.widget.wraplayout;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewGroupKt;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13588if;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.core.widget.AspectView;
import com.yandex.div.core.widget.ShowSeparatorsMode;
import com.yandex.div.core.widget.ViewsKt;
import com.yandex.div.internal.widget.DivLayoutParams;
import com.yandex.div.internal.widget.DivViewGroup;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.properties.ReadWriteProperty;
import kotlin.ranges.IntProgression;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b0\n\u0002\u0010!\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b-\b\u0010\u0018\u00002\u00020\u00012\u00020\u0002:\u0002·\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\b\u0001\u0010\r\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0011\u001a\u00020\u000e2\b\b\u0001\u0010\r\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u0019\u0010\u0012\u001a\u00020\u000e2\b\b\u0001\u0010\r\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0012\u0010\u0010J\u001f\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J7\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010#\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u0007H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\n2\u0006\u0010%\u001a\u00020\u0014H\u0002¢\u0006\u0004\b&\u0010\u0019J\u0017\u0010'\u001a\u00020\n2\u0006\u0010%\u001a\u00020\u0014H\u0002¢\u0006\u0004\b'\u0010\u0019J/\u0010*\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\u000eH\u0002¢\u0006\u0004\b*\u0010+J7\u0010.\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010,\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010-\u001a\u00020\u0007H\u0002¢\u0006\u0004\b.\u0010/J\u001f\u00102\u001a\u00020\n2\u0006\u00100\u001a\u00020\u00072\u0006\u00101\u001a\u00020\u0007H\u0002¢\u0006\u0004\b2\u0010\fJ\u001f\u00105\u001a\u00020\u00072\u0006\u00104\u001a\u0002032\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b5\u00106J\u001f\u00109\u001a\u00020\n2\u0006\u00107\u001a\u00020\u00072\u0006\u00108\u001a\u00020\u0007H\u0002¢\u0006\u0004\b9\u0010\fJ\u001f\u0010;\u001a\u00020\u00072\u0006\u00104\u001a\u0002032\u0006\u0010:\u001a\u00020\u0007H\u0002¢\u0006\u0004\b;\u0010<J\u0017\u0010?\u001a\u00020\n2\u0006\u0010>\u001a\u00020=H\u0002¢\u0006\u0004\b?\u0010@J\u0017\u0010A\u001a\u00020\n2\u0006\u0010>\u001a\u00020=H\u0002¢\u0006\u0004\bA\u0010@J7\u0010B\u001a\u00020\n2\u0006\u0010>\u001a\u00020=2\u0006\u00100\u001a\u00020\u00072\u0006\u00107\u001a\u00020\u00072\u0006\u00101\u001a\u00020\u00072\u0006\u00108\u001a\u00020\u0007H\u0002¢\u0006\u0004\bB\u0010CJ7\u0010D\u001a\u00020\n2\u0006\u0010>\u001a\u00020=2\u0006\u00100\u001a\u00020\u00072\u0006\u00107\u001a\u00020\u00072\u0006\u00101\u001a\u00020\u00072\u0006\u00108\u001a\u00020\u0007H\u0002¢\u0006\u0004\bD\u0010CJC\u0010G\u001a\u0004\u0018\u00010\n2\b\u0010F\u001a\u0004\u0018\u00010E2\u0006\u0010>\u001a\u00020=2\u0006\u00100\u001a\u00020\u00072\u0006\u00107\u001a\u00020\u00072\u0006\u00101\u001a\u00020\u00072\u0006\u00108\u001a\u00020\u0007H\u0002¢\u0006\u0004\bG\u0010HJ\u0019\u0010I\u001a\u00020\u000e2\b\b\u0001\u0010\r\u001a\u00020\u0007H\u0002¢\u0006\u0004\bI\u0010\u0010J\u0019\u0010J\u001a\u00020\u000e2\b\b\u0001\u0010\r\u001a\u00020\u0007H\u0002¢\u0006\u0004\bJ\u0010\u0010J-\u0010K\u001a\u00020\n2\u0006\u00100\u001a\u00020\u00072\u0006\u00107\u001a\u00020\u00072\u0006\u00101\u001a\u00020\u00072\u0006\u00108\u001a\u00020\u0007¢\u0006\u0004\bK\u0010LJ-\u0010M\u001a\u00020\n2\u0006\u00100\u001a\u00020\u00072\u0006\u00107\u001a\u00020\u00072\u0006\u00101\u001a\u00020\u00072\u0006\u00108\u001a\u00020\u0007¢\u0006\u0004\bM\u0010LJ\u001f\u0010N\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0014¢\u0006\u0004\bN\u0010\fJ7\u0010P\u001a\u00020\n2\u0006\u0010O\u001a\u00020\u000e2\u0006\u00100\u001a\u00020\u00072\u0006\u00107\u001a\u00020\u00072\u0006\u00101\u001a\u00020\u00072\u0006\u00108\u001a\u00020\u0007H\u0014¢\u0006\u0004\bP\u0010QJ\u0017\u0010R\u001a\u00020\n2\u0006\u0010>\u001a\u00020=H\u0014¢\u0006\u0004\bR\u0010@J\u000f\u0010S\u001a\u00020\u0007H\u0016¢\u0006\u0004\bS\u0010TR0\u0010\\\u001a\u00020\u00072\u0006\u0010U\u001a\u00020\u00078\u0006@FX\u0086\u000e¢\u0006\u0018\n\u0004\bV\u00109\u0012\u0004\bZ\u0010[\u001a\u0004\bW\u0010T\"\u0004\bX\u0010YR1\u0010c\u001a\u00020\u00072\u0006\u0010]\u001a\u00020\u00078F@FX\u0087\u008e\u0002¢\u0006\u0018\n\u0004\b^\u0010_\u0012\u0004\bb\u0010[\u001a\u0004\b`\u0010T\"\u0004\ba\u0010YR1\u0010h\u001a\u00020\u00072\u0006\u0010]\u001a\u00020\u00078F@FX\u0087\u008e\u0002¢\u0006\u0018\n\u0004\bd\u0010_\u0012\u0004\bg\u0010[\u001a\u0004\be\u0010T\"\u0004\bf\u0010YR/\u0010n\u001a\u0004\u0018\u00010E2\b\u0010]\u001a\u0004\u0018\u00010E8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bi\u0010_\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR/\u0010r\u001a\u0004\u0018\u00010E2\b\u0010]\u001a\u0004\u0018\u00010E8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bo\u0010_\u001a\u0004\bp\u0010k\"\u0004\bq\u0010mR\u0016\u0010u\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010tR\u001a\u0010x\u001a\b\u0012\u0004\u0012\u00020\u00140v8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010wR\u0016\u0010y\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u00109R\u0016\u0010z\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0016\u00109R\u0016\u0010{\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b'\u00109R\u0016\u0010|\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u000b\u00109R\u0016\u0010}\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b#\u00109R\u0016\u0010~\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bD\u00109R\u0016\u0010\u007f\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bG\u00109R\u0017\u0010\u0080\u0001\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bB\u00109R\u0017\u0010\u0081\u0001\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b?\u00109R\u0018\u0010\u0083\u0001\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0082\u0001\u00109R\u0018\u0010\u0085\u0001\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0084\u0001\u00109R\u001b\u0010\u0088\u0001\u001a\u00070\u0086\u0001R\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bA\u0010\u0087\u0001R\u0018\u0010\u008a\u0001\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0089\u0001\u00109R3\u0010\u0091\u0001\u001a\u00030\u008b\u00012\u0007\u0010]\u001a\u00030\u008b\u00018V@VX\u0096\u008e\u0002¢\u0006\u0017\n\u0005\b\u008c\u0001\u0010_\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001\"\u0006\b\u008f\u0001\u0010\u0090\u0001R\u0016\u0010\u0093\u0001\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u0092\u0001\u0010TR\u0016\u0010\u0095\u0001\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u0094\u0001\u0010TR\u0016\u0010\u0097\u0001\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u0096\u0001\u0010TR\u0016\u0010\u0099\u0001\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u0098\u0001\u0010TR\u0016\u0010\u009b\u0001\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u009a\u0001\u0010TR\u0016\u0010\u009d\u0001\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u009c\u0001\u0010TR\u0016\u0010\u009f\u0001\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u009e\u0001\u0010TR\u0016\u0010¡\u0001\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b \u0001\u0010TR\u0016\u0010£\u0001\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b¢\u0001\u0010TR\u0016\u0010¥\u0001\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b¤\u0001\u0010TR\u001b\u0010¨\u0001\u001a\u00020\u000e*\u0002038BX\u0082\u0004¢\u0006\b\u001a\u0006\b¦\u0001\u0010§\u0001R\u001b\u0010ª\u0001\u001a\u00020\u000e*\u0002038BX\u0082\u0004¢\u0006\b\u001a\u0006\b©\u0001\u0010§\u0001R\u001d\u0010\u00ad\u0001\u001a\u00020\u000e*\u0004\u0018\u00010\u00078BX\u0082\u0004¢\u0006\b\u001a\u0006\b«\u0001\u0010¬\u0001R\u0016\u0010¯\u0001\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b®\u0001\u0010TR\u0016\u0010±\u0001\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b°\u0001\u0010TR\u0016\u0010³\u0001\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b²\u0001\u0010TR\u0019\u0010¶\u0001\u001a\u0004\u0018\u00010\u00148BX\u0082\u0004¢\u0006\b\u001a\u0006\b´\u0001\u0010µ\u0001¨\u0006¸\u0001"}, m150671d2 = {"Lcom/yandex/div/core/widget/wraplayout/WrapContainerLayout;", "Lcom/yandex/div/internal/widget/DivViewGroup;", "Lcom/yandex/div/core/widget/AspectView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "widthMeasureSpec", "heightMeasureSpec", "", "o", "(II)V", C14170v8.a.f104004s, "", "O", "(I)Z", "P", "N", "childIndex", "Lcom/yandex/div/core/widget/wraplayout/WrapContainerLayout$WrapLine;", "line", "m", "(ILcom/yandex/div/core/widget/wraplayout/WrapContainerLayout$WrapLine;)V", "l", "(Lcom/yandex/div/core/widget/wraplayout/WrapContainerLayout$WrapLine;)V", "maxSize", "currentLength", "childLength", "lineItemsCount", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "(IIIII)Z", "measureSpec", "crossAlignment", "paddingAlongCrossAxis", TtmlNode.TAG_P, "(III)V", "spaceLine", CampaignEx.JSON_KEY_AD_K, C13832nb.f102296q, "size", "isCrossAxis", "B", "(IIIZ)I", "state", "tooSmallState", "C", "(IIIII)I", TtmlNode.LEFT, TtmlNode.RIGHT, "H", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "D", "(Landroid/view/View;Lcom/yandex/div/core/widget/wraplayout/WrapContainerLayout$WrapLine;)I", "top", "bottom", "I", "lineWidth", "A", "(Landroid/view/View;I)I", "Landroid/graphics/Canvas;", "canvas", "t", "(Landroid/graphics/Canvas;)V", "w", "s", "(Landroid/graphics/Canvas;IIII)V", CampaignEx.JSON_KEY_AD_Q, "Landroid/graphics/drawable/Drawable;", "separator", "r", "(Landroid/graphics/drawable/Drawable;Landroid/graphics/Canvas;IIII)Lkotlin/Unit;", "L", "M", "K", "(IIII)V", "J", "onMeasure", "changed", "onLayout", "(ZIIII)V", "dispatchDraw", "getBaseline", "()I", "value", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getWrapDirection", "setWrapDirection", "(I)V", "getWrapDirection$annotations", "()V", "wrapDirection", "<set-?>", "f", "Lkotlin/properties/ReadWriteProperty;", "getShowSeparators", "setShowSeparators", "getShowSeparators$annotations", "showSeparators", "g", "getShowLineSeparators", "setShowLineSeparators", "getShowLineSeparators$annotations", "showLineSeparators", "h", "getSeparatorDrawable", "()Landroid/graphics/drawable/Drawable;", "setSeparatorDrawable", "(Landroid/graphics/drawable/Drawable;)V", "separatorDrawable", "i", "getLineSeparatorDrawable", "setLineSeparatorDrawable", "lineSeparatorDrawable", "j", "Z", "isRowDirection", "", "Ljava/util/List;", "lines", "childState", "separatorMarginTop", "separatorMarginBottom", "separatorMarginLeft", "separatorMarginRight", "lineSeparatorMarginTop", "lineSeparatorMarginBottom", "lineSeparatorMarginLeft", "lineSeparatorMarginRight", "u", "middleLineSeparatorOffset", "v", "edgeLineSeparatorOffset", "Lcom/yandex/div/internal/widget/DivViewGroup$OffsetsHolder;", "Lcom/yandex/div/internal/widget/DivViewGroup$OffsetsHolder;", "offsetsHolder", "x", "tempSumCrossSize", "", "y", "getAspectRatio", "()F", "setAspectRatio", "(F)V", "aspectRatio", "getSeparatorLength", "separatorLength", "getLineSeparatorLength", "lineSeparatorLength", "getEdgeSeparatorsLength", "edgeSeparatorsLength", "getEdgeLineSeparatorsLength", "edgeLineSeparatorsLength", "getStartSeparatorLength", "startSeparatorLength", "getMiddleSeparatorLength", "middleSeparatorLength", "getEndSeparatorLength", "endSeparatorLength", "getStartLineSeparatorLength", "startLineSeparatorLength", "getMiddleLineSeparatorLength", "middleLineSeparatorLength", "getEndLineSeparatorLength", "endLineSeparatorLength", "E", "(Landroid/view/View;)Z", "isHidden", "z", "hasIncorrectSize", "F", "(Ljava/lang/Integer;)Z", "isIncorrectForCrossAxis", "getVisibleLinesCount", "visibleLinesCount", "getLargestMainSize", "largestMainSize", "getSumOfCrossSize", "sumOfCrossSize", "getFirstVisibleLine", "()Lcom/yandex/div/core/widget/wraplayout/WrapContainerLayout$WrapLine;", "firstVisibleLine", "WrapLine", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public class WrapContainerLayout extends DivViewGroup implements AspectView {

    /* JADX INFO: renamed from: z */
    static final /* synthetic */ KProperty[] f134296z = {Reflection.m151771f(new MutablePropertyReference1Impl(WrapContainerLayout.class, "showSeparators", "getShowSeparators()I", 0)), Reflection.m151771f(new MutablePropertyReference1Impl(WrapContainerLayout.class, "showLineSeparators", "getShowLineSeparators()I", 0)), Reflection.m151771f(new MutablePropertyReference1Impl(WrapContainerLayout.class, "separatorDrawable", "getSeparatorDrawable()Landroid/graphics/drawable/Drawable;", 0)), Reflection.m151771f(new MutablePropertyReference1Impl(WrapContainerLayout.class, "lineSeparatorDrawable", "getLineSeparatorDrawable()Landroid/graphics/drawable/Drawable;", 0)), Reflection.m151771f(new MutablePropertyReference1Impl(WrapContainerLayout.class, "aspectRatio", "getAspectRatio()F", 0))};

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private int wrapDirection;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final ReadWriteProperty showSeparators;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final ReadWriteProperty showLineSeparators;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final ReadWriteProperty separatorDrawable;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final ReadWriteProperty lineSeparatorDrawable;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private boolean isRowDirection;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final List lines;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private int childState;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private int separatorMarginTop;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private int separatorMarginBottom;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private int separatorMarginLeft;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private int separatorMarginRight;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private int lineSeparatorMarginTop;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private int lineSeparatorMarginBottom;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private int lineSeparatorMarginLeft;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private int lineSeparatorMarginRight;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private int middleLineSeparatorOffset;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private int edgeLineSeparatorOffset;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private final DivViewGroup.OffsetsHolder offsetsHolder;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private int tempSumCrossSize;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final ReadWriteProperty aspectRatio;

    @Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u001f\n\u0002\u0010\u0007\n\u0002\b\u000b\b\u0082\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\fR\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0012\u001a\u0004\b\u0019\u0010\f\"\u0004\b\u001a\u0010\u0017R\"\u0010\u001c\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0014\u0010\f\"\u0004\b\u001b\u0010\u0017R\"\u0010 \u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0012\u001a\u0004\b\u001e\u0010\f\"\u0004\b\u001f\u0010\u0017R\"\u0010#\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0012\u001a\u0004\b!\u0010\f\"\u0004\b\"\u0010\u0017R\"\u0010'\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u0012\u001a\u0004\b%\u0010\f\"\u0004\b&\u0010\u0017R\"\u0010)\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0011\u0010\f\"\u0004\b(\u0010\u0017R\"\u0010+\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0012\u001a\u0004\b\u001d\u0010\f\"\u0004\b*\u0010\u0017R\"\u0010-\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0012\u001a\u0004\b\u0018\u0010\f\"\u0004\b,\u0010\u0017R\"\u00104\u001a\u00020.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u0011\u00105\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b$\u0010\fR\u0011\u00108\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b6\u00107¨\u00069"}, m150671d2 = {"Lcom/yandex/div/core/widget/wraplayout/WrapContainerLayout$WrapLine;", "", "", "firstIndex", "mainSize", "itemCount", "<init>", "(III)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "h", "s", "(I)V", "c", "f", "r", "o", "crossSize", "e", "i", "t", "maxBaseline", "j", "u", "maxHeightUnderBaseline", "g", CampaignEx.JSON_KEY_AD_K, "v", TtmlNode.RIGHT, C13832nb.f102296q, "bottom", CampaignEx.JSON_KEY_AD_Q, "goneItemCount", TtmlNode.TAG_P, "edgeSeparatorOffset", "", "F", "l", "()F", "w", "(F)V", "spaceBetweenChildren", "itemCountNotGone", "m", "()Z", C13588if.f100689k, "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    private static final /* data */ class WrapLine {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final int firstIndex;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private int mainSize;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        private int itemCount;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private int crossSize;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private int maxBaseline;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private int maxHeightUnderBaseline;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private int right;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        private int bottom;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        private int goneItemCount;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        private int edgeSeparatorOffset;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        private float spaceBetweenChildren;

        public WrapLine(int i3, int i4, int i5) {
            this.firstIndex = i3;
            this.mainSize = i4;
            this.itemCount = i5;
            this.maxBaseline = -1;
        }

        public /* synthetic */ WrapLine(int i3, int i4, int i5, int i6, DefaultConstructorMarker defaultConstructorMarker) {
            this((i6 & 1) != 0 ? 0 : i3, (i6 & 2) != 0 ? 0 : i4, (i6 & 4) != 0 ? 0 : i5);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getBottom() {
            return this.bottom;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getCrossSize() {
            return this.crossSize;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final int getEdgeSeparatorOffset() {
            return this.edgeSeparatorOffset;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final int getFirstIndex() {
            return this.firstIndex;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final int getGoneItemCount() {
            return this.goneItemCount;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof WrapLine)) {
                return false;
            }
            WrapLine wrapLine = (WrapLine) other;
            return this.firstIndex == wrapLine.firstIndex && this.mainSize == wrapLine.mainSize && this.itemCount == wrapLine.itemCount;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final int getItemCount() {
            return this.itemCount;
        }

        /* JADX INFO: renamed from: g */
        public final int m122772g() {
            return this.itemCount - this.goneItemCount;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final int getMainSize() {
            return this.mainSize;
        }

        public int hashCode() {
            return (((this.firstIndex * 31) + this.mainSize) * 31) + this.itemCount;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final int getMaxBaseline() {
            return this.maxBaseline;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final int getMaxHeightUnderBaseline() {
            return this.maxHeightUnderBaseline;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final int getRight() {
            return this.right;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final float getSpaceBetweenChildren() {
            return this.spaceBetweenChildren;
        }

        /* JADX INFO: renamed from: m */
        public final boolean m122778m() {
            return m122772g() > 0;
        }

        /* JADX INFO: renamed from: n */
        public final void m122779n(int i3) {
            this.bottom = i3;
        }

        /* JADX INFO: renamed from: o */
        public final void m122780o(int i3) {
            this.crossSize = i3;
        }

        /* JADX INFO: renamed from: p */
        public final void m122781p(int i3) {
            this.edgeSeparatorOffset = i3;
        }

        /* JADX INFO: renamed from: q */
        public final void m122782q(int i3) {
            this.goneItemCount = i3;
        }

        /* JADX INFO: renamed from: r */
        public final void m122783r(int i3) {
            this.itemCount = i3;
        }

        /* JADX INFO: renamed from: s */
        public final void m122784s(int i3) {
            this.mainSize = i3;
        }

        /* JADX INFO: renamed from: t */
        public final void m122785t(int i3) {
            this.maxBaseline = i3;
        }

        public String toString() {
            return "WrapLine(firstIndex=" + this.firstIndex + ", mainSize=" + this.mainSize + ", itemCount=" + this.itemCount + ')';
        }

        /* JADX INFO: renamed from: u */
        public final void m122786u(int i3) {
            this.maxHeightUnderBaseline = i3;
        }

        /* JADX INFO: renamed from: v */
        public final void m122787v(int i3) {
            this.right = i3;
        }

        /* JADX INFO: renamed from: w */
        public final void m122788w(float f3) {
            this.spaceBetweenChildren = f3;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WrapContainerLayout(Context context) {
        super(context, null, 0, 6, null);
        Intrinsics.m151744j(context, "context");
        this.showSeparators = ViewsKt.m122727d(0, null, 2, null);
        this.showLineSeparators = ViewsKt.m122727d(0, null, 2, null);
        this.separatorDrawable = ViewsKt.m122727d(null, null, 2, null);
        this.lineSeparatorDrawable = ViewsKt.m122727d(null, null, 2, null);
        this.isRowDirection = true;
        this.lines = new ArrayList();
        this.offsetsHolder = new DivViewGroup.OffsetsHolder(this, 0.0f, 0.0f, 0, 7, null);
        this.aspectRatio = AspectView.INSTANCE.m122577a();
    }

    /* JADX INFO: renamed from: A */
    private final int m122734A(View view, int lineWidth) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.m151742h(layoutParams, "null cannot be cast to non-null type com.yandex.div.internal.widget.DivLayoutParams");
        DivLayoutParams divLayoutParams = (DivLayoutParams) layoutParams;
        int iM27752b = GravityCompat.m27752b(DivViewGroup.INSTANCE.m123714e(divLayoutParams.getGravity()), ViewCompat.m27870F(this));
        if (iM27752b != 1) {
            return iM27752b != 5 ? ((ViewGroup.MarginLayoutParams) divLayoutParams).leftMargin : (lineWidth - view.getMeasuredWidth()) - ((ViewGroup.MarginLayoutParams) divLayoutParams).rightMargin;
        }
        return (((lineWidth - view.getMeasuredWidth()) + ((ViewGroup.MarginLayoutParams) divLayoutParams).leftMargin) - ((ViewGroup.MarginLayoutParams) divLayoutParams).rightMargin) / 2;
    }

    /* JADX INFO: renamed from: B */
    private final int m122735B(int mode, int size, int maxSize, boolean isCrossAxis) {
        if (mode != Integer.MIN_VALUE) {
            if (mode != 0) {
                if (mode == 1073741824) {
                    return size;
                }
                throw new IllegalStateException("Unknown size mode is set: " + mode);
            }
        } else {
            if (isCrossAxis) {
                return Math.min(size, maxSize);
            }
            if (maxSize > size || getVisibleLinesCount() > 1) {
                return size;
            }
        }
        return maxSize;
    }

    /* JADX INFO: renamed from: C */
    private final int m122736C(int mode, int state, int size, int maxSize, int tooSmallState) {
        return (mode != 0 && size < maxSize) ? View.combineMeasuredStates(state, tooSmallState) : state;
    }

    /* JADX INFO: renamed from: D */
    private final int m122737D(View view, WrapLine line) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.m151742h(layoutParams, "null cannot be cast to non-null type com.yandex.div.internal.widget.DivLayoutParams");
        DivLayoutParams divLayoutParams = (DivLayoutParams) layoutParams;
        int iM123715f = DivViewGroup.INSTANCE.m123715f(divLayoutParams.getGravity());
        if (iM123715f == 16) {
            return (((line.getCrossSize() - view.getMeasuredHeight()) + ((ViewGroup.MarginLayoutParams) divLayoutParams).topMargin) - ((ViewGroup.MarginLayoutParams) divLayoutParams).bottomMargin) / 2;
        }
        if (iM123715f != 80) {
            return divLayoutParams.getIsBaselineAligned() ? Math.max(line.getMaxBaseline() - view.getBaseline(), ((ViewGroup.MarginLayoutParams) divLayoutParams).topMargin) : ((ViewGroup.MarginLayoutParams) divLayoutParams).topMargin;
        }
        return (line.getCrossSize() - view.getMeasuredHeight()) - ((ViewGroup.MarginLayoutParams) divLayoutParams).bottomMargin;
    }

    /* JADX INFO: renamed from: E */
    private final boolean m122738E(View view) {
        return view.getVisibility() == 8 || m122763z(view);
    }

    /* JADX INFO: renamed from: F */
    private final boolean m122739F(Integer num) {
        return num != null && num.intValue() == -1;
    }

    /* JADX INFO: renamed from: G */
    private final boolean m122740G(int mode, int maxSize, int currentLength, int childLength, int lineItemsCount) {
        return mode != 0 && maxSize < (currentLength + childLength) + (lineItemsCount != 0 ? getMiddleSeparatorLength() : 0);
    }

    /* JADX INFO: renamed from: H */
    private final void m122741H(int left, int right) {
        int paddingTop = getPaddingTop() + getStartLineSeparatorLength();
        int iM27752b = GravityCompat.m27752b(getHorizontalGravity$div_release(), ViewCompat.m27870F(this));
        boolean z2 = false;
        for (WrapLine wrapLine : this.lines) {
            float paddingLeft = getPaddingLeft() + (com.yandex.div.core.util.ViewsKt.m120822f(this) ? getEndSeparatorLength() : getStartSeparatorLength());
            float mainSize = (right - left) - wrapLine.getMainSize();
            DivViewGroup.OffsetsHolder offsetsHolder = this.offsetsHolder;
            offsetsHolder.m123719d(mainSize, iM27752b, wrapLine.m122772g());
            float firstChildOffset = paddingLeft + offsetsHolder.getFirstChildOffset();
            wrapLine.m122788w(offsetsHolder.getSpaceBetweenChildren());
            wrapLine.m122781p(offsetsHolder.getEdgeDividerOffset());
            if (wrapLine.m122772g() > 0) {
                if (z2) {
                    paddingTop += getMiddleLineSeparatorLength();
                }
                z2 = true;
            }
            IntProgression intProgressionM120819c = com.yandex.div.core.util.ViewsKt.m120819c(this, wrapLine.getFirstIndex(), wrapLine.getItemCount());
            int first = intProgressionM120819c.getFirst();
            int last = intProgressionM120819c.getLast();
            int step = intProgressionM120819c.getStep();
            if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
                boolean z3 = false;
                while (true) {
                    View child = getChildAt(first);
                    if (child == null || m122738E(child)) {
                        Intrinsics.m151743i(child, "child");
                        if (m122763z(child)) {
                            child.layout(0, 0, 0, 0);
                        }
                    } else {
                        ViewGroup.LayoutParams layoutParams = child.getLayoutParams();
                        Intrinsics.m151742h(layoutParams, "null cannot be cast to non-null type com.yandex.div.internal.widget.DivLayoutParams");
                        DivLayoutParams divLayoutParams = (DivLayoutParams) layoutParams;
                        float middleSeparatorLength = firstChildOffset + ((ViewGroup.MarginLayoutParams) divLayoutParams).leftMargin;
                        if (z3) {
                            middleSeparatorLength += getMiddleSeparatorLength();
                        }
                        int iM122737D = m122737D(child, wrapLine) + paddingTop;
                        child.layout(MathKt.m151831d(middleSeparatorLength), iM122737D, MathKt.m151831d(middleSeparatorLength) + child.getMeasuredWidth(), iM122737D + child.getMeasuredHeight());
                        firstChildOffset = middleSeparatorLength + child.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) divLayoutParams).rightMargin + wrapLine.getSpaceBetweenChildren();
                        z3 = true;
                    }
                    if (first != last) {
                        first += step;
                    }
                }
            }
            paddingTop += wrapLine.getCrossSize();
            wrapLine.m122787v(MathKt.m151831d(firstChildOffset));
            wrapLine.m122779n(paddingTop);
        }
    }

    /* JADX INFO: renamed from: I */
    private final void m122742I(int top, int bottom) {
        int paddingLeft = getPaddingLeft() + (com.yandex.div.core.util.ViewsKt.m120822f(this) ? getEndLineSeparatorLength() : getStartLineSeparatorLength());
        Iterator<Integer> it = com.yandex.div.core.util.ViewsKt.m120819c(this, 0, this.lines.size()).iterator();
        boolean z2 = false;
        while (it.hasNext()) {
            WrapLine wrapLine = (WrapLine) this.lines.get(((IntIterator) it).mo2657a());
            float mainSize = (bottom - top) - wrapLine.getMainSize();
            float paddingTop = getPaddingTop() + getStartSeparatorLength();
            DivViewGroup.OffsetsHolder offsetsHolder = this.offsetsHolder;
            offsetsHolder.m123719d(mainSize, getVerticalGravity$div_release(), wrapLine.m122772g());
            float firstChildOffset = paddingTop + offsetsHolder.getFirstChildOffset();
            wrapLine.m122788w(offsetsHolder.getSpaceBetweenChildren());
            wrapLine.m122781p(offsetsHolder.getEdgeDividerOffset());
            if (wrapLine.m122772g() > 0) {
                if (z2) {
                    paddingLeft += getMiddleLineSeparatorLength();
                }
                z2 = true;
            }
            int itemCount = wrapLine.getItemCount();
            boolean z3 = false;
            for (int i3 = 0; i3 < itemCount; i3++) {
                View child = getChildAt(wrapLine.getFirstIndex() + i3);
                if (child == null || m122738E(child)) {
                    Intrinsics.m151743i(child, "child");
                    if (m122763z(child)) {
                        child.layout(0, 0, 0, 0);
                    }
                } else {
                    ViewGroup.LayoutParams layoutParams = child.getLayoutParams();
                    Intrinsics.m151742h(layoutParams, "null cannot be cast to non-null type com.yandex.div.internal.widget.DivLayoutParams");
                    DivLayoutParams divLayoutParams = (DivLayoutParams) layoutParams;
                    float middleSeparatorLength = firstChildOffset + ((ViewGroup.MarginLayoutParams) divLayoutParams).topMargin;
                    if (z3) {
                        middleSeparatorLength += getMiddleSeparatorLength();
                    }
                    int iM122734A = m122734A(child, wrapLine.getCrossSize()) + paddingLeft;
                    child.layout(iM122734A, MathKt.m151831d(middleSeparatorLength), child.getMeasuredWidth() + iM122734A, MathKt.m151831d(middleSeparatorLength) + child.getMeasuredHeight());
                    firstChildOffset = middleSeparatorLength + child.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) divLayoutParams).bottomMargin + wrapLine.getSpaceBetweenChildren();
                    z3 = true;
                }
            }
            paddingLeft += wrapLine.getCrossSize();
            wrapLine.m122787v(paddingLeft);
            wrapLine.m122779n(MathKt.m151831d(firstChildOffset));
        }
    }

    /* JADX INFO: renamed from: L */
    private final boolean m122743L(int mode) {
        return com.yandex.div.core.util.ViewsKt.m120822f(this) ? m122745N(mode) : m122746O(mode);
    }

    /* JADX INFO: renamed from: M */
    private final boolean m122744M(int mode) {
        return com.yandex.div.core.util.ViewsKt.m120822f(this) ? m122746O(mode) : m122745N(mode);
    }

    /* JADX INFO: renamed from: N */
    private final boolean m122745N(int mode) {
        return (mode & 4) != 0;
    }

    /* JADX INFO: renamed from: O */
    private final boolean m122746O(int mode) {
        return (mode & 1) != 0;
    }

    /* JADX INFO: renamed from: P */
    private final boolean m122747P(int mode) {
        return (mode & 2) != 0;
    }

    private final int getEdgeLineSeparatorsLength() {
        return getStartLineSeparatorLength() + getEndLineSeparatorLength();
    }

    private final int getEdgeSeparatorsLength() {
        return getStartSeparatorLength() + getEndSeparatorLength();
    }

    private final int getEndLineSeparatorLength() {
        if (m122745N(getShowLineSeparators())) {
            return getLineSeparatorLength();
        }
        return 0;
    }

    private final int getEndSeparatorLength() {
        if (m122745N(getShowSeparators())) {
            return getSeparatorLength();
        }
        return 0;
    }

    private final WrapLine getFirstVisibleLine() {
        Object obj = null;
        if (!this.isRowDirection && com.yandex.div.core.util.ViewsKt.m120822f(this)) {
            List list = this.lines;
            ListIterator listIterator = list.listIterator(list.size());
            while (listIterator.hasPrevious()) {
                objPrevious = listIterator.previous();
                if (((WrapLine) objPrevious).m122778m()) {
                    obj = objPrevious;
                    break;
                }
            }
        } else {
            for (Object objPrevious : this.lines) {
                if (((WrapLine) objPrevious).m122778m()) {
                    obj = objPrevious;
                    break;
                }
            }
        }
        return (WrapLine) obj;
    }

    private final int getLargestMainSize() {
        Integer num;
        Iterator it = this.lines.iterator();
        if (it.hasNext()) {
            Integer numValueOf = Integer.valueOf(((WrapLine) it.next()).getMainSize());
            while (it.hasNext()) {
                Integer numValueOf2 = Integer.valueOf(((WrapLine) it.next()).getMainSize());
                if (numValueOf.compareTo(numValueOf2) < 0) {
                    numValueOf = numValueOf2;
                }
            }
            num = numValueOf;
        } else {
            num = null;
        }
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    private final int getLineSeparatorLength() {
        int intrinsicWidth;
        int i3;
        if (this.isRowDirection) {
            Drawable lineSeparatorDrawable = getLineSeparatorDrawable();
            intrinsicWidth = (lineSeparatorDrawable != null ? lineSeparatorDrawable.getIntrinsicHeight() : 0) + this.lineSeparatorMarginTop;
            i3 = this.lineSeparatorMarginBottom;
        } else {
            Drawable lineSeparatorDrawable2 = getLineSeparatorDrawable();
            intrinsicWidth = (lineSeparatorDrawable2 != null ? lineSeparatorDrawable2.getIntrinsicWidth() : 0) + this.lineSeparatorMarginLeft;
            i3 = this.lineSeparatorMarginRight;
        }
        return intrinsicWidth + i3;
    }

    private final int getMiddleLineSeparatorLength() {
        if (m122747P(getShowLineSeparators())) {
            return getLineSeparatorLength();
        }
        return 0;
    }

    private final int getMiddleSeparatorLength() {
        if (m122747P(getShowSeparators())) {
            return getSeparatorLength();
        }
        return 0;
    }

    private final int getSeparatorLength() {
        int intrinsicHeight;
        int i3;
        if (this.isRowDirection) {
            Drawable separatorDrawable = getSeparatorDrawable();
            intrinsicHeight = (separatorDrawable != null ? separatorDrawable.getIntrinsicWidth() : 0) + this.separatorMarginLeft;
            i3 = this.separatorMarginRight;
        } else {
            Drawable separatorDrawable2 = getSeparatorDrawable();
            intrinsicHeight = (separatorDrawable2 != null ? separatorDrawable2.getIntrinsicHeight() : 0) + this.separatorMarginTop;
            i3 = this.separatorMarginBottom;
        }
        return intrinsicHeight + i3;
    }

    @ShowSeparatorsMode
    public static /* synthetic */ void getShowLineSeparators$annotations() {
    }

    @ShowSeparatorsMode
    public static /* synthetic */ void getShowSeparators$annotations() {
    }

    private final int getStartLineSeparatorLength() {
        if (m122746O(getShowLineSeparators())) {
            return getLineSeparatorLength();
        }
        return 0;
    }

    private final int getStartSeparatorLength() {
        if (m122746O(getShowSeparators())) {
            return getSeparatorLength();
        }
        return 0;
    }

    private final int getSumOfCrossSize() {
        Iterator it = this.lines.iterator();
        int crossSize = 0;
        while (it.hasNext()) {
            crossSize += ((WrapLine) it.next()).getCrossSize();
        }
        return crossSize + getEdgeLineSeparatorsLength() + (getMiddleLineSeparatorLength() * (getVisibleLinesCount() - 1));
    }

    private final int getVisibleLinesCount() {
        List list = this.lines;
        int i3 = 0;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((WrapLine) it.next()).m122772g() > 0 && (i3 = i3 + 1) < 0) {
                    CollectionsKt.m151051w();
                }
            }
        }
        return i3;
    }

    public static /* synthetic */ void getWrapDirection$annotations() {
    }

    /* JADX INFO: renamed from: k */
    private final void m122748k(WrapLine spaceLine) {
        this.lines.add(0, spaceLine);
        this.lines.add(spaceLine);
    }

    /* JADX INFO: renamed from: l */
    private final void m122749l(WrapLine line) {
        this.lines.add(line);
        if (line.getMaxBaseline() > 0) {
            line.m122780o(Math.max(line.getCrossSize(), line.getMaxBaseline() + line.getMaxHeightUnderBaseline()));
        }
        this.tempSumCrossSize += line.getCrossSize();
    }

    /* JADX INFO: renamed from: m */
    private final void m122750m(int childIndex, WrapLine line) {
        if (childIndex != getChildCount() - 1 || line.m122772g() == 0) {
            return;
        }
        m122749l(line);
    }

    /* JADX INFO: renamed from: n */
    private final void m122751n(WrapLine spaceLine) {
        for (int i3 = 1; i3 < this.lines.size(); i3 += 2) {
            this.lines.add(i3, spaceLine);
        }
    }

    /* JADX INFO: renamed from: o */
    private final void m122752o(int widthMeasureSpec, int heightMeasureSpec) {
        int edgeSeparatorsLength;
        int edgeSeparatorsLength2;
        int i3;
        int i4;
        this.tempSumCrossSize = getEdgeLineSeparatorsLength();
        int i5 = this.isRowDirection ? widthMeasureSpec : heightMeasureSpec;
        int mode = View.MeasureSpec.getMode(i5);
        int size = View.MeasureSpec.getSize(i5);
        int edgeSeparatorsLength3 = getEdgeSeparatorsLength() + (this.isRowDirection ? getHorizontalPaddings$div_release() : getVerticalPaddings$div_release());
        WrapLine wrapLine = new WrapLine(0, edgeSeparatorsLength3, 0, 5, null);
        WrapLine wrapLine2 = wrapLine;
        int i6 = 0;
        int iMax = Integer.MIN_VALUE;
        for (Object obj : ViewGroupKt.m28099b(this)) {
            int i7 = i6 + 1;
            if (i6 < 0) {
                CollectionsKt.m151052x();
            }
            View view = (View) obj;
            if (m122738E(view)) {
                wrapLine2.m122782q(wrapLine2.getGoneItemCount() + 1);
                wrapLine2.m122783r(wrapLine2.getItemCount() + 1);
                m122750m(i6, wrapLine2);
            } else {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                Intrinsics.m151742h(layoutParams, "null cannot be cast to non-null type com.yandex.div.internal.widget.DivLayoutParams");
                DivLayoutParams divLayoutParams = (DivLayoutParams) layoutParams;
                int horizontalPaddings$div_release = getHorizontalPaddings$div_release() + divLayoutParams.m123694c();
                int verticalPaddings$div_release = getVerticalPaddings$div_release() + divLayoutParams.m123699h();
                if (this.isRowDirection) {
                    edgeSeparatorsLength = horizontalPaddings$div_release + getEdgeSeparatorsLength();
                    edgeSeparatorsLength2 = this.tempSumCrossSize;
                } else {
                    edgeSeparatorsLength = horizontalPaddings$div_release + this.tempSumCrossSize;
                    edgeSeparatorsLength2 = getEdgeSeparatorsLength();
                }
                int i8 = verticalPaddings$div_release + edgeSeparatorsLength2;
                int i9 = edgeSeparatorsLength;
                DivViewGroup.Companion companion = DivViewGroup.INSTANCE;
                view.measure(companion.m123710a(widthMeasureSpec, i9, ((ViewGroup.MarginLayoutParams) divLayoutParams).width, view.getMinimumWidth(), divLayoutParams.getMaxWidth()), companion.m123710a(heightMeasureSpec, i8, ((ViewGroup.MarginLayoutParams) divLayoutParams).height, view.getMinimumHeight(), divLayoutParams.getMaxHeight()));
                this.childState = View.combineMeasuredStates(this.childState, view.getMeasuredState());
                int measuredWidth = view.getMeasuredWidth() + divLayoutParams.m123694c();
                int measuredHeight = view.getMeasuredHeight() + divLayoutParams.m123699h();
                if (this.isRowDirection) {
                    i4 = measuredWidth;
                    i3 = measuredHeight;
                } else {
                    i3 = measuredWidth;
                    i4 = measuredHeight;
                }
                int i10 = i3;
                if (m122740G(mode, size, wrapLine2.getMainSize(), i4, wrapLine2.getItemCount())) {
                    if (wrapLine2.m122772g() > 0) {
                        m122749l(wrapLine2);
                    }
                    wrapLine2 = new WrapLine(i6, edgeSeparatorsLength3, 1);
                    iMax = Integer.MIN_VALUE;
                } else {
                    if (wrapLine2.getItemCount() > 0) {
                        wrapLine2.m122784s(wrapLine2.getMainSize() + getMiddleSeparatorLength());
                    }
                    wrapLine2.m122783r(wrapLine2.getItemCount() + 1);
                }
                if (this.isRowDirection && divLayoutParams.getIsBaselineAligned()) {
                    wrapLine2.m122785t(Math.max(wrapLine2.getMaxBaseline(), view.getBaseline() + ((ViewGroup.MarginLayoutParams) divLayoutParams).topMargin));
                    wrapLine2.m122786u(Math.max(wrapLine2.getMaxHeightUnderBaseline(), (view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) divLayoutParams).bottomMargin) - view.getBaseline()));
                }
                wrapLine2.m122784s(wrapLine2.getMainSize() + i4);
                iMax = Math.max(iMax, i10);
                wrapLine2.m122780o(Math.max(wrapLine2.getCrossSize(), iMax));
                m122750m(i6, wrapLine2);
            }
            i6 = i7;
        }
    }

    /* JADX INFO: renamed from: p */
    private final void m122753p(int measureSpec, int crossAlignment, int paddingAlongCrossAxis) {
        this.middleLineSeparatorOffset = 0;
        this.edgeLineSeparatorOffset = 0;
        if (this.lines.size() != 0 && View.MeasureSpec.getMode(measureSpec) == 1073741824) {
            int size = View.MeasureSpec.getSize(measureSpec);
            if (this.lines.size() == 1) {
                ((WrapLine) this.lines.get(0)).m122780o(size - paddingAlongCrossAxis);
                return;
            }
            int sumOfCrossSize = (size - getSumOfCrossSize()) + paddingAlongCrossAxis;
            if (crossAlignment != 1) {
                if (crossAlignment != 5) {
                    if (crossAlignment != 16) {
                        if (crossAlignment != 80) {
                            if (crossAlignment != 16777216) {
                                if (crossAlignment != 33554432) {
                                    if (crossAlignment != 67108864) {
                                        if (crossAlignment != 268435456) {
                                            if (crossAlignment != 536870912) {
                                                if (crossAlignment != 1073741824) {
                                                    return;
                                                }
                                            }
                                        }
                                    }
                                    WrapLine wrapLine = new WrapLine(0, 0, 0, 7, null);
                                    int iD = MathKt.m151831d(DivViewGroup.INSTANCE.m123713d(sumOfCrossSize, this.lines.size()));
                                    wrapLine.m122780o(iD);
                                    int i3 = iD / 2;
                                    this.middleLineSeparatorOffset = i3;
                                    this.edgeLineSeparatorOffset = i3;
                                    m122751n(wrapLine);
                                    m122748k(wrapLine);
                                    return;
                                }
                                WrapLine wrapLine2 = new WrapLine(0, 0, 0, 7, null);
                                int iD2 = MathKt.m151831d(DivViewGroup.INSTANCE.m123712c(sumOfCrossSize, this.lines.size()));
                                wrapLine2.m122780o(iD2);
                                this.middleLineSeparatorOffset = iD2 / 2;
                                m122751n(wrapLine2);
                                return;
                            }
                            WrapLine wrapLine3 = new WrapLine(0, 0, 0, 7, null);
                            int iD3 = MathKt.m151831d(DivViewGroup.INSTANCE.m123711b(sumOfCrossSize, this.lines.size()));
                            wrapLine3.m122780o(iD3);
                            this.middleLineSeparatorOffset = iD3;
                            this.edgeLineSeparatorOffset = iD3 / 2;
                            for (int i4 = 0; i4 < this.lines.size(); i4 += 3) {
                                this.lines.add(i4, wrapLine3);
                                this.lines.add(i4 + 2, wrapLine3);
                            }
                            return;
                        }
                    }
                }
                WrapLine wrapLine4 = new WrapLine(0, 0, 0, 7, null);
                wrapLine4.m122780o(sumOfCrossSize);
                this.lines.add(0, wrapLine4);
                return;
            }
            WrapLine wrapLine5 = new WrapLine(0, 0, 0, 7, null);
            wrapLine5.m122780o(sumOfCrossSize / 2);
            m122748k(wrapLine5);
        }
    }

    /* JADX INFO: renamed from: q */
    private final void m122754q(Canvas canvas, int left, int top, int right, int bottom) {
        m122755r(getLineSeparatorDrawable(), canvas, left + this.lineSeparatorMarginLeft, top - this.lineSeparatorMarginTop, right - this.lineSeparatorMarginRight, bottom + this.lineSeparatorMarginBottom);
    }

    /* JADX INFO: renamed from: r */
    private final Unit m122755r(Drawable separator, Canvas canvas, int left, int top, int right, int bottom) {
        if (separator == null) {
            return null;
        }
        float f3 = (left + right) / 2.0f;
        float f4 = (top + bottom) / 2.0f;
        float intrinsicWidth = separator.getIntrinsicWidth() / 2.0f;
        float intrinsicHeight = separator.getIntrinsicHeight() / 2.0f;
        separator.setBounds((int) (f3 - intrinsicWidth), (int) (f4 - intrinsicHeight), (int) (f3 + intrinsicWidth), (int) (f4 + intrinsicHeight));
        separator.draw(canvas);
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: s */
    private final void m122756s(Canvas canvas, int left, int top, int right, int bottom) {
        m122755r(getSeparatorDrawable(), canvas, left + this.separatorMarginLeft, top - this.separatorMarginTop, right - this.separatorMarginRight, bottom + this.separatorMarginBottom);
    }

    /* JADX INFO: renamed from: t */
    private final void m122757t(Canvas canvas) {
        int right;
        Ref.IntRef intRef = new Ref.IntRef();
        Ref.IntRef intRef2 = new Ref.IntRef();
        if (this.lines.size() > 0 && m122746O(getShowLineSeparators())) {
            WrapLine firstVisibleLine = getFirstVisibleLine();
            int bottom = firstVisibleLine != null ? firstVisibleLine.getBottom() - firstVisibleLine.getCrossSize() : 0;
            intRef.f175967b = bottom;
            m122758u(this, canvas, bottom - this.edgeLineSeparatorOffset);
        }
        boolean z2 = false;
        for (WrapLine wrapLine : this.lines) {
            if (wrapLine.m122772g() != 0) {
                int bottom2 = wrapLine.getBottom();
                intRef2.f175967b = bottom2;
                intRef.f175967b = bottom2 - wrapLine.getCrossSize();
                if (z2 && m122747P(getShowLineSeparators())) {
                    m122758u(this, canvas, intRef.f175967b - this.middleLineSeparatorOffset);
                }
                IntProgression intProgressionM120819c = com.yandex.div.core.util.ViewsKt.m120819c(this, wrapLine.getFirstIndex(), wrapLine.getItemCount());
                int first = intProgressionM120819c.getFirst();
                int last = intProgressionM120819c.getLast();
                int step = intProgressionM120819c.getStep();
                if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
                    boolean z3 = true;
                    right = 0;
                    while (true) {
                        View childAt = getChildAt(first);
                        if (childAt != null && !m122738E(childAt)) {
                            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                            Intrinsics.m151742h(layoutParams, "null cannot be cast to non-null type com.yandex.div.internal.widget.DivLayoutParams");
                            DivLayoutParams divLayoutParams = (DivLayoutParams) layoutParams;
                            int left = childAt.getLeft() - ((ViewGroup.MarginLayoutParams) divLayoutParams).leftMargin;
                            right = ((ViewGroup.MarginLayoutParams) divLayoutParams).rightMargin + childAt.getRight();
                            if (z3) {
                                if (m122743L(getShowSeparators())) {
                                    m122759v(this, canvas, intRef, intRef2, left - wrapLine.getEdgeSeparatorOffset());
                                }
                                z3 = false;
                            } else if (m122747P(getShowSeparators())) {
                                m122759v(this, canvas, intRef, intRef2, left - ((int) (wrapLine.getSpaceBetweenChildren() / 2)));
                            }
                        }
                        if (first == last) {
                            break;
                        } else {
                            first += step;
                        }
                    }
                } else {
                    right = 0;
                }
                if (right > 0 && m122744M(getShowSeparators())) {
                    m122759v(this, canvas, intRef, intRef2, right + getSeparatorLength() + wrapLine.getEdgeSeparatorOffset());
                }
                z2 = true;
            }
        }
        if (intRef2.f175967b <= 0 || !m122745N(getShowLineSeparators())) {
            return;
        }
        m122758u(this, canvas, intRef2.f175967b + getLineSeparatorLength() + this.edgeLineSeparatorOffset);
    }

    /* JADX INFO: renamed from: u */
    private static final void m122758u(WrapContainerLayout wrapContainerLayout, Canvas canvas, int i3) {
        wrapContainerLayout.m122754q(canvas, wrapContainerLayout.getPaddingLeft(), i3 - wrapContainerLayout.getLineSeparatorLength(), wrapContainerLayout.getWidth() - wrapContainerLayout.getPaddingRight(), i3);
    }

    /* JADX INFO: renamed from: v */
    private static final void m122759v(WrapContainerLayout wrapContainerLayout, Canvas canvas, Ref.IntRef intRef, Ref.IntRef intRef2, int i3) {
        wrapContainerLayout.m122756s(canvas, i3 - wrapContainerLayout.getSeparatorLength(), intRef.f175967b, i3, intRef2.f175967b);
    }

    /* JADX INFO: renamed from: w */
    private final void m122760w(Canvas canvas) {
        Ref.IntRef intRef = new Ref.IntRef();
        Ref.IntRef intRef2 = new Ref.IntRef();
        if (this.lines.size() > 0 && m122743L(getShowLineSeparators())) {
            WrapLine firstVisibleLine = getFirstVisibleLine();
            int right = firstVisibleLine != null ? firstVisibleLine.getRight() - firstVisibleLine.getCrossSize() : 0;
            intRef.f175967b = right;
            m122761x(this, canvas, right - this.edgeLineSeparatorOffset);
        }
        Iterator<Integer> it = com.yandex.div.core.util.ViewsKt.m120819c(this, 0, this.lines.size()).iterator();
        boolean z2 = false;
        while (it.hasNext()) {
            WrapLine wrapLine = (WrapLine) this.lines.get(((IntIterator) it).mo2657a());
            if (wrapLine.m122772g() != 0) {
                int right2 = wrapLine.getRight();
                intRef2.f175967b = right2;
                intRef.f175967b = right2 - wrapLine.getCrossSize();
                if (z2 && m122747P(getShowLineSeparators())) {
                    m122761x(this, canvas, intRef.f175967b - this.middleLineSeparatorOffset);
                }
                boolean z3 = true;
                z2 = getLineSeparatorDrawable() != null;
                int itemCount = wrapLine.getItemCount();
                int bottom = 0;
                for (int i3 = 0; i3 < itemCount; i3++) {
                    View childAt = getChildAt(wrapLine.getFirstIndex() + i3);
                    if (childAt != null && !m122738E(childAt)) {
                        ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                        Intrinsics.m151742h(layoutParams, "null cannot be cast to non-null type com.yandex.div.internal.widget.DivLayoutParams");
                        DivLayoutParams divLayoutParams = (DivLayoutParams) layoutParams;
                        int top = childAt.getTop() - ((ViewGroup.MarginLayoutParams) divLayoutParams).topMargin;
                        bottom = ((ViewGroup.MarginLayoutParams) divLayoutParams).bottomMargin + childAt.getBottom();
                        if (z3) {
                            if (m122746O(getShowSeparators())) {
                                m122762y(this, canvas, intRef, intRef2, top - wrapLine.getEdgeSeparatorOffset());
                            }
                            z3 = false;
                        } else if (m122747P(getShowSeparators())) {
                            m122762y(this, canvas, intRef, intRef2, top - ((int) (wrapLine.getSpaceBetweenChildren() / 2)));
                        }
                    }
                }
                if (bottom > 0 && m122745N(getShowSeparators())) {
                    m122762y(this, canvas, intRef, intRef2, bottom + getSeparatorLength() + wrapLine.getEdgeSeparatorOffset());
                }
            }
        }
        if (intRef2.f175967b <= 0 || !m122744M(getShowLineSeparators())) {
            return;
        }
        m122761x(this, canvas, intRef2.f175967b + getLineSeparatorLength() + this.edgeLineSeparatorOffset);
    }

    /* JADX INFO: renamed from: x */
    private static final void m122761x(WrapContainerLayout wrapContainerLayout, Canvas canvas, int i3) {
        wrapContainerLayout.m122754q(canvas, i3 - wrapContainerLayout.getLineSeparatorLength(), wrapContainerLayout.getPaddingTop(), i3, wrapContainerLayout.getHeight() - wrapContainerLayout.getPaddingBottom());
    }

    /* JADX INFO: renamed from: y */
    private static final void m122762y(WrapContainerLayout wrapContainerLayout, Canvas canvas, Ref.IntRef intRef, Ref.IntRef intRef2, int i3) {
        wrapContainerLayout.m122756s(canvas, intRef.f175967b, i3 - wrapContainerLayout.getSeparatorLength(), intRef2.f175967b, i3);
    }

    /* JADX INFO: renamed from: z */
    private final boolean m122763z(View view) {
        if (this.isRowDirection) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            return m122739F(layoutParams != null ? Integer.valueOf(layoutParams.height) : null);
        }
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        return m122739F(layoutParams2 != null ? Integer.valueOf(layoutParams2.width) : null);
    }

    /* JADX INFO: renamed from: J */
    public final void m122764J(int left, int top, int right, int bottom) {
        this.lineSeparatorMarginLeft = left;
        this.lineSeparatorMarginRight = right;
        this.lineSeparatorMarginTop = top;
        this.lineSeparatorMarginBottom = bottom;
        requestLayout();
    }

    /* JADX INFO: renamed from: K */
    public final void m122765K(int left, int top, int right, int bottom) {
        this.separatorMarginLeft = left;
        this.separatorMarginRight = right;
        this.separatorMarginTop = top;
        this.separatorMarginBottom = bottom;
        requestLayout();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        Intrinsics.m151744j(canvas, "canvas");
        super.dispatchDraw(canvas);
        if (getSeparatorDrawable() == null && getLineSeparatorDrawable() == null) {
            return;
        }
        if (getShowSeparators() == 0 && getShowLineSeparators() == 0) {
            return;
        }
        if (this.isRowDirection) {
            m122757t(canvas);
        } else {
            m122760w(canvas);
        }
    }

    public float getAspectRatio() {
        return ((Number) this.aspectRatio.getValue(this, f134296z[4])).floatValue();
    }

    @Override // android.view.View
    public int getBaseline() {
        WrapLine firstVisibleLine = getFirstVisibleLine();
        return firstVisibleLine != null ? firstVisibleLine.getMaxBaseline() + getPaddingTop() : super.getBaseline();
    }

    @Nullable
    public final Drawable getLineSeparatorDrawable() {
        return (Drawable) this.lineSeparatorDrawable.getValue(this, f134296z[3]);
    }

    @Nullable
    public final Drawable getSeparatorDrawable() {
        return (Drawable) this.separatorDrawable.getValue(this, f134296z[2]);
    }

    public final int getShowLineSeparators() {
        return ((Number) this.showLineSeparators.getValue(this, f134296z[1])).intValue();
    }

    public final int getShowSeparators() {
        return ((Number) this.showSeparators.getValue(this, f134296z[0])).intValue();
    }

    public final int getWrapDirection() {
        return this.wrapDirection;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int left, int top, int right, int bottom) {
        if (this.isRowDirection) {
            m122741H(left, right);
        } else {
            m122742I(top, bottom);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int iMakeMeasureSpec;
        int mode;
        int size;
        this.lines.clear();
        this.childState = 0;
        int mode2 = View.MeasureSpec.getMode(widthMeasureSpec);
        int size2 = View.MeasureSpec.getSize(widthMeasureSpec);
        int i3 = 1073741824;
        if (getAspectRatio() != 0.0f && mode2 == 1073741824) {
            int iD = MathKt.m151831d(size2 / getAspectRatio());
            size = iD;
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iD, 1073741824);
            mode = 1073741824;
        } else {
            iMakeMeasureSpec = heightMeasureSpec;
            mode = View.MeasureSpec.getMode(heightMeasureSpec);
            size = View.MeasureSpec.getSize(heightMeasureSpec);
        }
        m122752o(widthMeasureSpec, iMakeMeasureSpec);
        if (this.isRowDirection) {
            m122753p(iMakeMeasureSpec, getVerticalGravity$div_release(), getVerticalPaddings$div_release());
        } else {
            m122753p(widthMeasureSpec, getHorizontalGravity$div_release(), getHorizontalPaddings$div_release());
        }
        int largestMainSize = this.isRowDirection ? getLargestMainSize() : getSumOfCrossSize() + getHorizontalPaddings$div_release();
        int sumOfCrossSize = this.isRowDirection ? getSumOfCrossSize() + getVerticalPaddings$div_release() : getLargestMainSize();
        this.childState = m122736C(mode2, this.childState, size2, largestMainSize, 16777216);
        int iResolveSizeAndState = View.resolveSizeAndState(m122735B(mode2, size2, largestMainSize, !this.isRowDirection), widthMeasureSpec, this.childState);
        if (!this.isRowDirection || getAspectRatio() == 0.0f || mode2 == 1073741824) {
            i3 = mode;
        } else {
            size = MathKt.m151831d((16777215 & iResolveSizeAndState) / getAspectRatio());
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        }
        this.childState = m122736C(i3, this.childState, size, sumOfCrossSize, 256);
        setMeasuredDimension(iResolveSizeAndState, View.resolveSizeAndState(m122735B(i3, size, sumOfCrossSize, this.isRowDirection), iMakeMeasureSpec, this.childState));
    }

    @Override // com.yandex.div.core.widget.AspectView
    public void setAspectRatio(float f3) {
        this.aspectRatio.setValue(this, f134296z[4], Float.valueOf(f3));
    }

    public final void setLineSeparatorDrawable(@Nullable Drawable drawable) {
        this.lineSeparatorDrawable.setValue(this, f134296z[3], drawable);
    }

    public final void setSeparatorDrawable(@Nullable Drawable drawable) {
        this.separatorDrawable.setValue(this, f134296z[2], drawable);
    }

    public final void setShowLineSeparators(int i3) {
        this.showLineSeparators.setValue(this, f134296z[1], Integer.valueOf(i3));
    }

    public final void setShowSeparators(int i3) {
        this.showSeparators.setValue(this, f134296z[0], Integer.valueOf(i3));
    }

    public final void setWrapDirection(int i3) {
        if (this.wrapDirection != i3) {
            this.wrapDirection = i3;
            boolean z2 = true;
            if (i3 != 0) {
                if (i3 != 1) {
                    throw new IllegalStateException("Invalid value for the wrap direction is set: " + this.wrapDirection);
                }
                z2 = false;
            }
            this.isRowDirection = z2;
            requestLayout();
        }
    }
}
