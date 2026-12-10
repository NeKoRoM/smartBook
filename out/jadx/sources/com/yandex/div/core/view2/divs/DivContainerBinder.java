package com.yandex.div.core.view2.divs;

import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.view.ViewGroupKt;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.core.Disposable;
import com.yandex.div.core.dagger.DivScope;
import com.yandex.div.core.downloader.DivPatchCache;
import com.yandex.div.core.downloader.DivPatchManager;
import com.yandex.div.core.state.DivStatePath;
import com.yandex.div.core.util.DivDataExtensionsKt;
import com.yandex.div.core.util.DivUtilKt;
import com.yandex.div.core.util.ExpressionSubscribersKt;
import com.yandex.div.core.util.ReleasablesKt;
import com.yandex.div.core.view2.BindingContext;
import com.yandex.div.core.view2.Div2View;
import com.yandex.div.core.view2.DivBinder;
import com.yandex.div.core.view2.DivViewBinder;
import com.yandex.div.core.view2.DivViewCreator;
import com.yandex.div.core.view2.animations.DivComparator;
import com.yandex.div.core.view2.divs.widgets.DivCollectionHolder;
import com.yandex.div.core.view2.divs.widgets.DivHolderView;
import com.yandex.div.core.view2.divs.widgets.DivLinearLayout;
import com.yandex.div.core.view2.divs.widgets.DivViewVisitorKt;
import com.yandex.div.core.view2.divs.widgets.DivWrapLayout;
import com.yandex.div.core.view2.errors.ErrorCollector;
import com.yandex.div.core.view2.errors.ErrorCollectors;
import com.yandex.div.core.view2.reuse.util.RebindUtilsKt;
import com.yandex.div.internal.core.DivCollectionExtensionsKt;
import com.yandex.div.internal.core.DivItemBuilderResult;
import com.yandex.div.internal.core.ExpressionSubscriber;
import com.yandex.div.json.expressions.Expression;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div.json.expressions.ExpressionsKt;
import com.yandex.div2.Div;
import com.yandex.div2.DivAlignmentHorizontal;
import com.yandex.div2.DivAlignmentVertical;
import com.yandex.div2.DivAspect;
import com.yandex.div2.DivBase;
import com.yandex.div2.DivCollectionItemBuilder;
import com.yandex.div2.DivContainer;
import com.yandex.div2.DivContentAlignmentHorizontal;
import com.yandex.div2.DivContentAlignmentVertical;
import com.yandex.div2.DivDrawable;
import com.yandex.div2.DivEdgeInsets;
import com.yandex.div2.DivMatchParentSize;
import com.yandex.div2.DivSize;
import com.yandex.div2.DivSizeUnit;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.sequences.SequencesKt;
import org.json.JSONException;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000Þ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0001\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001BE\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0006\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012JE\u0010\u001e\u001a\u00020\u001d*\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ3\u0010 \u001a\u00020\u001d*\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b \u0010!J[\u0010&\u001a\u00020\u001d*\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u00022\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"2\u000e\u0010%\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\"2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b&\u0010'J9\u0010)\u001a\u00020\u001d*\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00022\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"2\u0006\u0010(\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b)\u0010*JC\u0010-\u001a\u00020\u001d*\u00020\u00032\u0006\u0010+\u001a\u00020\u00132\u0006\u0010,\u001a\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u00022\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b-\u0010.JE\u00105\u001a\u000201*\u00020\u00032\u0006\u0010+\u001a\u00020\u00132\u0006\u0010,\u001a\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u00022\u0006\u00100\u001a\u00020/2\u0006\u00102\u001a\u0002012\u0006\u00104\u001a\u000203H\u0002¢\u0006\u0004\b5\u00106J7\u0010:\u001a\u00020\u001d*\u00020\u00032\u0006\u00108\u001a\u0002072\f\u0010%\u001a\b\u0012\u0004\u0012\u00020#0\"2\f\u00109\u001a\b\u0012\u0004\u0012\u00020#0\"H\u0002¢\u0006\u0004\b:\u0010;J?\u0010>\u001a\u00020\u001d\"\u0010\b\u0000\u0010=*\u00020\u0003*\u0006\u0012\u0002\b\u00030<*\u00028\u00002\u0006\u0010,\u001a\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u00022\u0006\u0010(\u001a\u00020\u0017H\u0002¢\u0006\u0004\b>\u0010?J-\u0010B\u001a\u00020\u001d\"\u0010\b\u0000\u0010=*\u00020\u0003*\u0006\u0012\u0002\b\u00030<*\u00028\u00002\u0006\u0010A\u001a\u00020@H\u0002¢\u0006\u0004\bB\u0010CJ-\u0010E\u001a\u00020\u001d*\u00020D2\u0006\u0010,\u001a\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u00022\u0006\u0010(\u001a\u00020\u0017H\u0002¢\u0006\u0004\bE\u0010FJ-\u0010G\u001a\u00020\u001d*\u00020D2\u0006\u0010,\u001a\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u00022\u0006\u0010(\u001a\u00020\u0017H\u0002¢\u0006\u0004\bG\u0010FJ-\u0010I\u001a\u00020\u001d*\u00020H2\u0006\u0010,\u001a\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u00022\u0006\u0010(\u001a\u00020\u0017H\u0002¢\u0006\u0004\bI\u0010JJ-\u0010K\u001a\u00020\u001d*\u00020H2\u0006\u0010,\u001a\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u00022\u0006\u0010(\u001a\u00020\u0017H\u0002¢\u0006\u0004\bK\u0010JJ-\u0010L\u001a\u00020\u001d*\u00020H2\u0006\u0010,\u001a\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u00022\u0006\u0010(\u001a\u00020\u0017H\u0002¢\u0006\u0004\bL\u0010JJW\u0010Q\u001a\u00020\u001d*\u00020M2\u0006\u0010,\u001a\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u00022\u0006\u0010N\u001a\u00020/2\b\u0010O\u001a\u0004\u0018\u00010/2\u0006\u0010(\u001a\u00020\u00172\u0006\u0010P\u001a\u00020\u00172\u0006\u00104\u001a\u0002032\u0006\u00108\u001a\u000207H\u0002¢\u0006\u0004\bQ\u0010RJ3\u0010S\u001a\u00020\u001d*\u00020M2\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u00100\u001a\u00020/2\u0006\u0010(\u001a\u00020\u00172\u0006\u0010P\u001a\u00020\u0017H\u0002¢\u0006\u0004\bS\u0010TJ+\u0010U\u001a\u00020\u001d*\u00020\u00022\u0006\u00100\u001a\u00020/2\u0006\u0010(\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\bU\u0010VJ#\u0010X\u001a\u00020\u001d*\u00020W2\u0006\u00100\u001a\u00020/2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\bX\u0010YJ\u001b\u0010Z\u001a\u00020@*\u00020\u00022\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\bZ\u0010[J#\u0010\\\u001a\u00020@*\u00020\u00022\u0006\u00100\u001a\u00020/2\u0006\u0010(\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\\\u0010]J\u0017\u0010^\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b^\u0010_J!\u0010b\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010a\u001a\u0004\u0018\u00010`H\u0002¢\u0006\u0004\bb\u0010cJ%\u0010h\u001a\u00020g*\u0004\u0018\u00010d2\u0006\u0010f\u001a\u00020e2\u0006\u0010(\u001a\u00020\u0017H\u0002¢\u0006\u0004\bh\u0010iJ\u0013\u0010k\u001a\u000201*\u00020jH\u0002¢\u0006\u0004\bk\u0010lJ\u0013\u0010m\u001a\u000201*\u00020jH\u0002¢\u0006\u0004\bm\u0010lJ\u001d\u0010o\u001a\u000201*\u0004\u0018\u00010n2\u0006\u0010(\u001a\u00020\u0017H\u0002¢\u0006\u0004\bo\u0010pJ/\u0010r\u001a\u00020\u001d2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010q\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\br\u0010sR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010uR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bv\u0010wR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010yR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bz\u0010{R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b|\u0010wR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b}\u0010~R\u0016\u0010\u0081\u0001\u001a\u00020g8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001¨\u0006\u0082\u0001"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/DivContainerBinder;", "Lcom/yandex/div/core/view2/DivViewBinder;", "Lcom/yandex/div2/DivContainer;", "Landroid/view/ViewGroup;", "Lcom/yandex/div/core/view2/divs/DivBaseBinder;", "baseBinder", "Ljavax/inject/Provider;", "Lcom/yandex/div/core/view2/DivViewCreator;", "divViewCreator", "Lcom/yandex/div/core/downloader/DivPatchManager;", "divPatchManager", "Lcom/yandex/div/core/downloader/DivPatchCache;", "divPatchCache", "Lcom/yandex/div/core/view2/DivBinder;", "divBinder", "Lcom/yandex/div/core/view2/errors/ErrorCollectors;", "errorCollectors", "<init>", "(Lcom/yandex/div/core/view2/divs/DivBaseBinder;Ljavax/inject/Provider;Lcom/yandex/div/core/downloader/DivPatchManager;Lcom/yandex/div/core/downloader/DivPatchCache;Ljavax/inject/Provider;Lcom/yandex/div/core/view2/errors/ErrorCollectors;)V", "Lcom/yandex/div/core/view2/BindingContext;", "context", TtmlNode.TAG_DIV, "oldDiv", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "oldResolver", "Lcom/yandex/div/core/state/DivStatePath;", "path", "Lcom/yandex/div/core/view2/errors/ErrorCollector;", "errorCollector", "", "r", "(Landroid/view/ViewGroup;Lcom/yandex/div/core/view2/BindingContext;Lcom/yandex/div2/DivContainer;Lcom/yandex/div2/DivContainer;Lcom/yandex/div/json/expressions/ExpressionResolver;Lcom/yandex/div/core/state/DivStatePath;Lcom/yandex/div/core/view2/errors/ErrorCollector;)V", CampaignEx.JSON_KEY_AD_Q, "(Landroid/view/ViewGroup;Lcom/yandex/div/core/view2/BindingContext;Lcom/yandex/div2/DivContainer;Lcom/yandex/div/core/state/DivStatePath;Lcom/yandex/div/core/view2/errors/ErrorCollector;)V", "", "Lcom/yandex/div/internal/core/DivItemBuilderResult;", "items", "oldItems", "m", "(Landroid/view/ViewGroup;Lcom/yandex/div/core/view2/BindingContext;Lcom/yandex/div2/DivContainer;Lcom/yandex/div2/DivContainer;Ljava/util/List;Ljava/util/List;Lcom/yandex/div/core/state/DivStatePath;Lcom/yandex/div/core/view2/errors/ErrorCollector;)V", "resolver", "I", "(Landroid/view/ViewGroup;Lcom/yandex/div2/DivContainer;Ljava/util/List;Lcom/yandex/div/json/expressions/ExpressionResolver;Lcom/yandex/div/core/view2/errors/ErrorCollector;)V", "bindingContext", "newDiv", "A", "(Landroid/view/ViewGroup;Lcom/yandex/div/core/view2/BindingContext;Lcom/yandex/div2/DivContainer;Lcom/yandex/div2/DivContainer;Ljava/util/List;Lcom/yandex/div/core/state/DivStatePath;)V", "Lcom/yandex/div2/DivBase;", "childDiv", "", "childIndex", "Lcom/yandex/div/internal/core/ExpressionSubscriber;", "subscriber", C13832nb.f102296q, "(Landroid/view/ViewGroup;Lcom/yandex/div/core/view2/BindingContext;Lcom/yandex/div2/DivContainer;Lcom/yandex/div2/DivContainer;Lcom/yandex/div2/DivBase;ILcom/yandex/div/internal/core/ExpressionSubscriber;)I", "Lcom/yandex/div/core/view2/Div2View;", "divView", "newItems", "D", "(Landroid/view/ViewGroup;Lcom/yandex/div/core/view2/Div2View;Ljava/util/List;Ljava/util/List;)V", "Lcom/yandex/div/core/view2/divs/widgets/DivHolderView;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, TtmlNode.TAG_P, "(Landroid/view/ViewGroup;Lcom/yandex/div2/DivContainer;Lcom/yandex/div2/DivContainer;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", "", "clip", "l", "(Landroid/view/ViewGroup;Z)V", "Lcom/yandex/div/core/view2/divs/widgets/DivLinearLayout;", "t", "(Lcom/yandex/div/core/view2/divs/widgets/DivLinearLayout;Lcom/yandex/div2/DivContainer;Lcom/yandex/div2/DivContainer;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", "v", "Lcom/yandex/div/core/view2/divs/widgets/DivWrapLayout;", "u", "(Lcom/yandex/div/core/view2/divs/widgets/DivWrapLayout;Lcom/yandex/div2/DivContainer;Lcom/yandex/div2/DivContainer;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", "w", "s", "Landroid/view/View;", "newChildDiv", "oldChildDiv", "childResolver", "o", "(Landroid/view/View;Lcom/yandex/div2/DivContainer;Lcom/yandex/div2/DivContainer;Lcom/yandex/div2/DivBase;Lcom/yandex/div2/DivBase;Lcom/yandex/div/json/expressions/ExpressionResolver;Lcom/yandex/div/json/expressions/ExpressionResolver;Lcom/yandex/div/internal/core/ExpressionSubscriber;Lcom/yandex/div/core/view2/Div2View;)V", CampaignEx.JSON_KEY_AD_K, "(Landroid/view/View;Lcom/yandex/div2/DivContainer;Lcom/yandex/div2/DivBase;Lcom/yandex/div/json/expressions/ExpressionResolver;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", "y", "(Lcom/yandex/div2/DivContainer;Lcom/yandex/div2/DivBase;Lcom/yandex/div/json/expressions/ExpressionResolver;Lcom/yandex/div/core/view2/errors/ErrorCollector;)V", "Lcom/yandex/div2/DivSize;", "z", "(Lcom/yandex/div2/DivSize;Lcom/yandex/div2/DivBase;Lcom/yandex/div/core/view2/errors/ErrorCollector;)V", "C", "(Lcom/yandex/div2/DivContainer;Lcom/yandex/div2/DivBase;)Z", "B", "(Lcom/yandex/div2/DivContainer;Lcom/yandex/div2/DivBase;Lcom/yandex/div/json/expressions/ExpressionResolver;)Z", "i", "(Lcom/yandex/div/core/view2/errors/ErrorCollector;)V", "", "childId", "j", "(Lcom/yandex/div/core/view2/errors/ErrorCollector;Ljava/lang/String;)V", "Lcom/yandex/div2/DivEdgeInsets;", "Landroid/content/res/Resources;", "resources", "Landroid/graphics/Rect;", "F", "(Lcom/yandex/div2/DivEdgeInsets;Landroid/content/res/Resources;Lcom/yandex/div/json/expressions/ExpressionResolver;)Landroid/graphics/Rect;", "Lcom/yandex/div2/DivContainer$Orientation;", "E", "(Lcom/yandex/div2/DivContainer$Orientation;)I", "H", "Lcom/yandex/div2/DivContainer$Separator;", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "(Lcom/yandex/div2/DivContainer$Separator;Lcom/yandex/div/json/expressions/ExpressionResolver;)I", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "x", "(Lcom/yandex/div/core/view2/BindingContext;Landroid/view/ViewGroup;Lcom/yandex/div2/DivContainer;Lcom/yandex/div/core/state/DivStatePath;)V", "a", "Lcom/yandex/div/core/view2/divs/DivBaseBinder;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljavax/inject/Provider;", "c", "Lcom/yandex/div/core/downloader/DivPatchManager;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/yandex/div/core/downloader/DivPatchCache;", "e", "f", "Lcom/yandex/div/core/view2/errors/ErrorCollectors;", "g", "Landroid/graphics/Rect;", "tempRect", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@DivScope
@SourceDebugExtension
public final class DivContainerBinder implements DivViewBinder<DivContainer, ViewGroup> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final DivBaseBinder baseBinder;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Provider divViewCreator;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final DivPatchManager divPatchManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final DivPatchCache divPatchCache;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Provider divBinder;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final ErrorCollectors errorCollectors;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Rect tempRect;

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f132995a;

        static {
            int[] iArr = new int[DivContainer.Orientation.values().length];
            try {
                iArr[DivContainer.Orientation.HORIZONTAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f132995a = iArr;
        }
    }

    public DivContainerBinder(DivBaseBinder baseBinder, Provider divViewCreator, DivPatchManager divPatchManager, DivPatchCache divPatchCache, Provider divBinder, ErrorCollectors errorCollectors) {
        Intrinsics.m151744j(baseBinder, "baseBinder");
        Intrinsics.m151744j(divViewCreator, "divViewCreator");
        Intrinsics.m151744j(divPatchManager, "divPatchManager");
        Intrinsics.m151744j(divPatchCache, "divPatchCache");
        Intrinsics.m151744j(divBinder, "divBinder");
        Intrinsics.m151744j(errorCollectors, "errorCollectors");
        this.baseBinder = baseBinder;
        this.divViewCreator = divViewCreator;
        this.divPatchManager = divPatchManager;
        this.divPatchCache = divPatchCache;
        this.divBinder = divBinder;
        this.errorCollectors = errorCollectors;
        this.tempRect = new Rect();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: A */
    private final void m121567A(ViewGroup viewGroup, BindingContext bindingContext, DivContainer divContainer, DivContainer divContainer2, List list, DivStatePath divStatePath) {
        int i3;
        DivBinder divBinder = (DivBinder) this.divBinder.get();
        ExpressionSubscriber expressionSubscriberM120807a = ReleasablesKt.m120807a(viewGroup);
        int i4 = 0;
        int i5 = 0;
        for (Object obj : list) {
            int i6 = i4 + 1;
            if (i4 < 0) {
                CollectionsKt.m151052x();
            }
            DivItemBuilderResult divItemBuilderResult = (DivItemBuilderResult) obj;
            int i7 = i4 + i5;
            View childView = viewGroup.getChildAt(i7);
            DivHolderView divHolderView = childView instanceof DivHolderView ? (DivHolderView) childView : null;
            DivBase div = divHolderView != null ? divHolderView.getDiv() : null;
            int iM121589n = -2;
            if (divContainer.itemBuilder != null) {
                i3 = -2;
            } else {
                i3 = -2;
                iM121589n = m121589n(viewGroup, bindingContext, divContainer, divContainer2, divItemBuilderResult.m123281c().m124531d(), i7, expressionSubscriberM120807a);
            }
            if (iM121589n > i3) {
                i5 += iM121589n;
            } else {
                String strM121347V = BaseDivViewExtensionsKt.m121347V(divItemBuilderResult.m123281c().m124531d(), i4);
                BaseDivViewExtensionsKt.m121381o0(bindingContext.getDivView(), strM121347V, divStatePath.getFullPath(), divItemBuilderResult.m123281c().m124531d().getVariables(), divItemBuilderResult.m123282d());
                Intrinsics.m151743i(childView, "childView");
                divBinder.m121056b(bindingContext, childView, divItemBuilderResult.m123281c(), divStatePath.m120571c(strM121347V));
                m121590o(childView, divContainer, divContainer2, divItemBuilderResult.m123281c().m124531d(), div, bindingContext.getExpressionResolver(), divItemBuilderResult.m123282d(), expressionSubscriberM120807a, bindingContext.getDivView());
            }
            i4 = i6;
        }
    }

    /* JADX INFO: renamed from: B */
    private final boolean m121568B(DivContainer divContainer, DivBase divBase, ExpressionResolver expressionResolver) {
        DivAspect divAspect;
        return (divContainer.getHeight() instanceof DivSize.WrapContent) && ((divAspect = divContainer.aspect) == null || ((float) ((Number) divAspect.ratio.mo124184c(expressionResolver)).doubleValue()) == 0.0f) && (divBase.getHeight() instanceof DivSize.MatchParent);
    }

    /* JADX INFO: renamed from: C */
    private final boolean m121569C(DivContainer divContainer, DivBase divBase) {
        return (divContainer.getWidth() instanceof DivSize.WrapContent) && (divBase.getWidth() instanceof DivSize.MatchParent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public final void m121570D(ViewGroup viewGroup, Div2View div2View, List list, List list2) {
        Object next;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List list3 = list;
        List listO = SequencesKt.m157807O(ViewGroupKt.m28099b(viewGroup));
        Iterator it = list3.iterator();
        Iterator it2 = listO.iterator();
        ArrayList arrayList = new ArrayList(Math.min(CollectionsKt.m151055y(list3, 10), CollectionsKt.m151055y(listO, 10)));
        while (it.hasNext() && it2.hasNext()) {
            linkedHashMap.put(((DivItemBuilderResult) it.next()).m123281c(), (View) it2.next());
            arrayList.add(Unit.f175455a);
        }
        viewGroup.removeAllViews();
        ArrayList arrayList2 = new ArrayList();
        Iterator it3 = list2.iterator();
        int i3 = 0;
        while (true) {
            Object obj = null;
            if (!it3.hasNext()) {
                break;
            }
            Object next2 = it3.next();
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.m151052x();
            }
            DivItemBuilderResult divItemBuilderResult = (DivItemBuilderResult) next2;
            for (Object obj2 : linkedHashMap.keySet()) {
                Div div = (Div) obj2;
                if (DivUtilKt.m120773g(div) ? Intrinsics.m151739e(DivUtilKt.m120772f(divItemBuilderResult.m123281c()), DivUtilKt.m120772f(div)) : DivUtilKt.m120767a(div, divItemBuilderResult.m123281c(), divItemBuilderResult.m123282d())) {
                    obj = obj2;
                    break;
                }
            }
            View view = (View) TypeIntrinsics.m151800d(linkedHashMap).remove((Div) obj);
            if (view != null) {
                viewGroup.addView(view);
            } else {
                arrayList2.add(Integer.valueOf(i3));
            }
            i3 = i4;
        }
        Iterator it4 = arrayList2.iterator();
        while (it4.hasNext()) {
            int iIntValue = ((Number) it4.next()).intValue();
            DivItemBuilderResult divItemBuilderResult2 = (DivItemBuilderResult) list2.get(iIntValue);
            Iterator it5 = linkedHashMap.keySet().iterator();
            do {
                if (!it5.hasNext()) {
                    next = null;
                    break;
                }
                next = it5.next();
            } while (!Intrinsics.m151739e(DivUtilKt.m120772f((Div) next), DivUtilKt.m120772f(divItemBuilderResult2.m123281c())));
            View viewM121133L = (View) TypeIntrinsics.m151800d(linkedHashMap).remove((Div) next);
            if (viewM121133L == null) {
                viewM121133L = ((DivViewCreator) this.divViewCreator.get()).m121133L(divItemBuilderResult2.m123281c(), divItemBuilderResult2.m123282d());
            }
            viewGroup.addView(viewM121133L, iIntValue);
        }
        Iterator it6 = linkedHashMap.values().iterator();
        while (it6.hasNext()) {
            DivViewVisitorKt.m122357a(div2View.getReleaseViewVisitor$div_release(), (View) it6.next());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E */
    public final int m121571E(DivContainer.Orientation orientation) {
        return WhenMappings.f132995a[orientation.ordinal()] == 1 ? 0 : 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public final Rect m121572F(DivEdgeInsets divEdgeInsets, Resources resources, ExpressionResolver expressionResolver) {
        if (divEdgeInsets == null) {
            this.tempRect.set(0, 0, 0, 0);
            return this.tempRect;
        }
        DisplayMetrics metrics = resources.getDisplayMetrics();
        DivSizeUnit divSizeUnit = (DivSizeUnit) divEdgeInsets.unit.mo124184c(expressionResolver);
        if (divEdgeInsets.start == null && divEdgeInsets.end == null) {
            Rect rect = this.tempRect;
            Long l2 = (Long) divEdgeInsets.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.LEFT java.lang.String.mo124184c(expressionResolver);
            Intrinsics.m151743i(metrics, "metrics");
            rect.left = BaseDivViewExtensionsKt.m121336M0(l2, metrics, divSizeUnit);
            this.tempRect.right = BaseDivViewExtensionsKt.m121336M0((Long) divEdgeInsets.right.mo124184c(expressionResolver), metrics, divSizeUnit);
        } else {
            if (resources.getConfiguration().getLayoutDirection() == 0) {
                Rect rect2 = this.tempRect;
                Expression expression = divEdgeInsets.start;
                Long l3 = expression != null ? (Long) expression.mo124184c(expressionResolver) : null;
                Intrinsics.m151743i(metrics, "metrics");
                rect2.left = BaseDivViewExtensionsKt.m121336M0(l3, metrics, divSizeUnit);
                Rect rect3 = this.tempRect;
                Expression expression2 = divEdgeInsets.end;
                rect3.right = BaseDivViewExtensionsKt.m121336M0(expression2 != null ? (Long) expression2.mo124184c(expressionResolver) : null, metrics, divSizeUnit);
            } else {
                Rect rect4 = this.tempRect;
                Expression expression3 = divEdgeInsets.end;
                Long l4 = expression3 != null ? (Long) expression3.mo124184c(expressionResolver) : null;
                Intrinsics.m151743i(metrics, "metrics");
                rect4.left = BaseDivViewExtensionsKt.m121336M0(l4, metrics, divSizeUnit);
                Rect rect5 = this.tempRect;
                Expression expression4 = divEdgeInsets.start;
                rect5.right = BaseDivViewExtensionsKt.m121336M0(expression4 != null ? (Long) expression4.mo124184c(expressionResolver) : null, metrics, divSizeUnit);
            }
        }
        this.tempRect.top = BaseDivViewExtensionsKt.m121336M0((Long) divEdgeInsets.top.mo124184c(expressionResolver), metrics, divSizeUnit);
        this.tempRect.bottom = BaseDivViewExtensionsKt.m121336M0((Long) divEdgeInsets.bottom.mo124184c(expressionResolver), metrics, divSizeUnit);
        return this.tempRect;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX INFO: renamed from: G */
    public final int m121573G(DivContainer.Separator separator, ExpressionResolver expressionResolver) {
        if (separator == null) {
            return 0;
        }
        boolean zBooleanValue = ((Boolean) separator.showAtStart.mo124184c(expressionResolver)).booleanValue();
        ?? r2 = zBooleanValue;
        if (((Boolean) separator.showBetween.mo124184c(expressionResolver)).booleanValue()) {
            r2 = (zBooleanValue ? 1 : 0) | 2;
        }
        return ((Boolean) separator.showAtEnd.mo124184c(expressionResolver)).booleanValue() ? r2 | 4 : r2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H */
    public final int m121574H(DivContainer.Orientation orientation) {
        return WhenMappings.f132995a[orientation.ordinal()] == 1 ? 0 : 1;
    }

    /* JADX INFO: renamed from: I */
    private final void m121575I(ViewGroup viewGroup, DivContainer divContainer, List list, ExpressionResolver expressionResolver, ErrorCollector errorCollector) {
        Iterator it = list.iterator();
        boolean z2 = false;
        int i3 = 0;
        int i4 = 0;
        while (it.hasNext()) {
            DivBase divBaseM124531d = ((DivItemBuilderResult) it.next()).m123281c().m124531d();
            if (viewGroup instanceof DivWrapLayout) {
                m121599y(divContainer, divBaseM124531d, expressionResolver, errorCollector);
            } else {
                if (m121569C(divContainer, divBaseM124531d)) {
                    i3++;
                }
                if (m121568B(divContainer, divBaseM124531d, expressionResolver)) {
                    i4++;
                }
            }
        }
        boolean z3 = i3 > 0;
        boolean z4 = z3 && i3 == list.size();
        boolean z5 = i4 > 0;
        if (z5 && i4 == list.size()) {
            z2 = true;
        }
        if (BaseDivViewExtensionsKt.m121371j0(divContainer, expressionResolver)) {
            return;
        }
        if (BaseDivViewExtensionsKt.m121369i0(divContainer, expressionResolver)) {
            if (!z4 && !z5) {
                return;
            }
        } else if (BaseDivViewExtensionsKt.m121367h0(divContainer, expressionResolver)) {
            if (!z2 && !z3) {
                return;
            }
        } else if (!z4 && !z2) {
            return;
        }
        m121584i(errorCollector);
    }

    /* JADX INFO: renamed from: i */
    private final void m121584i(ErrorCollector errorCollector) {
        Iterator itM122379d = errorCollector.m122379d();
        while (itM122379d.hasNext()) {
            if (Intrinsics.m151739e(((Throwable) itM122379d.next()).getMessage(), "Incorrect child size. Container with wrap_content size contains child with match_parent size.")) {
                return;
            }
        }
        errorCollector.m122381f(new Throwable("Incorrect child size. Container with wrap_content size contains child with match_parent size."));
    }

    /* JADX WARN: Code duplicated, block: B:6:0x001b  */
    /* JADX INFO: renamed from: j */
    private final void m121585j(ErrorCollector errorCollector, String childId) {
        String str;
        if (childId != null) {
            str = " with id='" + childId + '\'';
            if (str == null) {
                str = "";
            }
        } else {
            str = "";
        }
        String str2 = String.format("Incorrect child size. Container with wrap layout mode contains child%s with match_parent size along the cross axis.", Arrays.copyOf(new Object[]{str}, 1));
        Intrinsics.m151743i(str2, "format(this, *args)");
        errorCollector.m122381f(new Throwable(str2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public final void m121586k(View view, DivContainer divContainer, DivBase divBase, ExpressionResolver expressionResolver, ExpressionResolver expressionResolver2) {
        DivAlignmentHorizontal divAlignmentHorizontalM121389s0;
        Expression alignmentHorizontal = divBase.getAlignmentHorizontal();
        DivAlignmentVertical divAlignmentVerticalM121391t0 = null;
        if (alignmentHorizontal != null) {
            divAlignmentHorizontalM121389s0 = (DivAlignmentHorizontal) alignmentHorizontal.mo124184c(expressionResolver2);
        } else {
            divAlignmentHorizontalM121389s0 = BaseDivViewExtensionsKt.m121371j0(divContainer, expressionResolver) ? null : BaseDivViewExtensionsKt.m121389s0((DivContentAlignmentHorizontal) divContainer.contentAlignmentHorizontal.mo124184c(expressionResolver));
        }
        Expression alignmentVertical = divBase.getAlignmentVertical();
        if (alignmentVertical != null) {
            divAlignmentVerticalM121391t0 = (DivAlignmentVertical) alignmentVertical.mo124184c(expressionResolver2);
        } else if (!BaseDivViewExtensionsKt.m121371j0(divContainer, expressionResolver)) {
            divAlignmentVerticalM121391t0 = BaseDivViewExtensionsKt.m121391t0((DivContentAlignmentVertical) divContainer.contentAlignmentVertical.mo124184c(expressionResolver));
        }
        BaseDivViewExtensionsKt.m121358d(view, divAlignmentHorizontalM121389s0, divAlignmentVerticalM121391t0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: l */
    public final void m121587l(ViewGroup viewGroup, boolean z2) {
        ((DivHolderView) viewGroup).setNeedClipping(z2);
        ViewParent parent = viewGroup.getParent();
        if (z2 || !(parent instanceof ViewGroup)) {
            return;
        }
        ((ViewGroup) parent).setClipChildren(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: m */
    public final void m121588m(ViewGroup viewGroup, BindingContext bindingContext, DivContainer divContainer, DivContainer divContainer2, List list, List list2, DivStatePath divStatePath, ErrorCollector errorCollector) {
        Intrinsics.m151742h(viewGroup, "null cannot be cast to non-null type com.yandex.div.core.view2.divs.widgets.DivCollectionHolder");
        ((DivCollectionHolder) viewGroup).setItems(list);
        Div2View divView = bindingContext.getDivView();
        RebindUtilsKt.m122545a(viewGroup, divView, list, this.divViewCreator);
        m121575I(viewGroup, divContainer, list, bindingContext.getExpressionResolver(), errorCollector);
        m121567A(viewGroup, bindingContext, divContainer, divContainer2, list, divStatePath);
        int i3 = 0;
        for (Object obj : list) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.m151052x();
            }
            DivItemBuilderResult divItemBuilderResult = (DivItemBuilderResult) obj;
            if (BaseDivViewExtensionsKt.m121348W(divItemBuilderResult.m123281c().m124531d())) {
                View childAt = viewGroup.getChildAt(i3);
                Intrinsics.m151743i(childAt, "getChildAt(i)");
                divView.m120990J(childAt, divItemBuilderResult.m123281c());
            }
            i3 = i4;
        }
        BaseDivViewExtensionsKt.m121332K0(viewGroup, divView, list, list2);
    }

    /* JADX INFO: renamed from: n */
    private final int m121589n(ViewGroup viewGroup, BindingContext bindingContext, DivContainer divContainer, DivContainer divContainer2, DivBase divBase, int i3, ExpressionSubscriber expressionSubscriber) {
        List listM120346a;
        List listM120345b;
        Div2View divView = bindingContext.getDivView();
        String id = divBase.getId();
        if (id == null || (listM120346a = this.divPatchManager.m120346a(bindingContext, id)) == null || (listM120345b = this.divPatchCache.m120345b(divView.getDataTag(), id)) == null) {
            return -2;
        }
        viewGroup.removeViewAt(i3);
        int i4 = 0;
        for (Object obj : listM120346a) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                CollectionsKt.m151052x();
            }
            View view = (View) obj;
            DivBase divBaseM124531d = ((Div) listM120345b.get(i4)).m124531d();
            viewGroup.addView(view, i3 + i4);
            int i6 = i4;
            List list = listM120345b;
            m121590o(view, divContainer, divContainer2, divBaseM124531d, null, bindingContext.getExpressionResolver(), bindingContext.getExpressionResolver(), expressionSubscriber, divView);
            if (BaseDivViewExtensionsKt.m121348W(divBaseM124531d)) {
                divView.m120990J(view, (Div) list.get(i6));
            }
            listM120345b = list;
            i4 = i5;
        }
        return listM120346a.size() - 1;
    }

    /* JADX INFO: renamed from: o */
    private final void m121590o(final View view, final DivContainer divContainer, DivContainer divContainer2, final DivBase divBase, DivBase divBase2, final ExpressionResolver expressionResolver, final ExpressionResolver expressionResolver2, ExpressionSubscriber expressionSubscriber, Div2View div2View) {
        if (!div2View.getComplexRebindInProgress$div_release()) {
            if (ExpressionsKt.m124197a(divContainer.contentAlignmentHorizontal, divContainer2 != null ? divContainer2.contentAlignmentHorizontal : null)) {
                if (ExpressionsKt.m124197a(divContainer.contentAlignmentVertical, divContainer2 != null ? divContainer2.contentAlignmentVertical : null)) {
                    if (ExpressionsKt.m124197a(divBase.getAlignmentHorizontal(), divBase2 != null ? divBase2.getAlignmentHorizontal() : null)) {
                        if (ExpressionsKt.m124197a(divBase.getAlignmentVertical(), divBase2 != null ? divBase2.getAlignmentVertical() : null)) {
                            return;
                        }
                    }
                }
            }
        }
        m121586k(view, divContainer, divBase, expressionResolver, expressionResolver2);
        if (ExpressionsKt.m124199c(divContainer.contentAlignmentHorizontal) && ExpressionsKt.m124199c(divContainer.contentAlignmentVertical) && ExpressionsKt.m124201e(divBase.getAlignmentHorizontal()) && ExpressionsKt.m124201e(divBase.getAlignmentVertical())) {
            return;
        }
        Function1<Object, Unit> function1 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivContainerBinder$bindChildAlignment$callback$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121602b(Object obj) {
                Intrinsics.m151744j(obj, "<anonymous parameter 0>");
                this.f132996g.m121586k(view, divContainer, divBase, expressionResolver, expressionResolver2);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121602b(obj);
                return Unit.f175455a;
            }
        };
        expressionSubscriber.mo120776c(divContainer.contentAlignmentHorizontal.mo124186f(expressionResolver, function1));
        expressionSubscriber.mo120776c(divContainer.contentAlignmentVertical.mo124186f(expressionResolver, function1));
        Expression alignmentHorizontal = divBase.getAlignmentHorizontal();
        expressionSubscriber.mo120776c(alignmentHorizontal != null ? alignmentHorizontal.mo124186f(expressionResolver2, function1) : null);
        Expression alignmentVertical = divBase.getAlignmentVertical();
        expressionSubscriber.mo120776c(alignmentVertical != null ? alignmentVertical.mo124186f(expressionResolver2, function1) : null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: p */
    private final void m121591p(final ViewGroup viewGroup, DivContainer divContainer, DivContainer divContainer2, ExpressionResolver expressionResolver) {
        if (ExpressionsKt.m124197a(divContainer.clipToBounds, divContainer2 != null ? divContainer2.clipToBounds : null)) {
            return;
        }
        m121587l(viewGroup, ((Boolean) divContainer.clipToBounds.mo124184c(expressionResolver)).booleanValue());
        if (ExpressionsKt.m124199c(divContainer.clipToBounds)) {
            return;
        }
        ((DivHolderView) viewGroup).mo120776c(divContainer.clipToBounds.mo124186f(expressionResolver, new Function1<Boolean, Unit>() { // from class: com.yandex.div.core.view2.divs.DivContainerBinder$bindClipChildren$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121603b(boolean z2) {
                this.f133002g.m121587l(viewGroup, z2);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121603b(((Boolean) obj).booleanValue());
                return Unit.f175455a;
            }
        }));
    }

    /* JADX INFO: renamed from: q */
    private final void m121592q(final ViewGroup viewGroup, final BindingContext bindingContext, final DivContainer divContainer, final DivStatePath divStatePath, final ErrorCollector errorCollector) {
        final DivCollectionItemBuilder divCollectionItemBuilder = divContainer.itemBuilder;
        if (divCollectionItemBuilder == null) {
            return;
        }
        BaseDivViewExtensionsKt.m121311A(divCollectionItemBuilder, bindingContext.getExpressionResolver(), new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivContainerBinder$bindItemBuilder$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121605b(Object it) throws JSONException {
                Intrinsics.m151744j(it, "it");
                List listM123259a = DivCollectionExtensionsKt.m123259a(divCollectionItemBuilder, bindingContext.getExpressionResolver());
                ViewParent viewParent = viewGroup;
                Intrinsics.m151742h(viewParent, "null cannot be cast to non-null type com.yandex.div.core.view2.divs.widgets.DivCollectionHolder");
                List items = ((DivCollectionHolder) viewParent).getItems();
                if (items == null) {
                    items = CollectionsKt.m151042n();
                }
                List list = items;
                this.m121570D(viewGroup, bindingContext.getDivView(), list, listM123259a);
                DivContainerBinder divContainerBinder = this;
                ViewGroup viewGroup2 = viewGroup;
                BindingContext bindingContext2 = bindingContext;
                DivContainer divContainer2 = divContainer;
                divContainerBinder.m121588m(viewGroup2, bindingContext2, divContainer2, divContainer2, listM123259a, list, divStatePath, errorCollector);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) throws JSONException {
                m121605b(obj);
                return Unit.f175455a;
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0053  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: r */
    private final void m121593r(ViewGroup viewGroup, BindingContext bindingContext, DivContainer divContainer, DivContainer divContainer2, ExpressionResolver expressionResolver, DivStatePath divStatePath, ErrorCollector errorCollector) {
        List list;
        Div2View divView = bindingContext.getDivView();
        List listM123261c = DivCollectionExtensionsKt.m123261c(divContainer, bindingContext.getExpressionResolver());
        Intrinsics.m151742h(viewGroup, "null cannot be cast to non-null type com.yandex.div.core.view2.divs.widgets.DivCollectionHolder");
        List items = ((DivCollectionHolder) viewGroup).getItems();
        if (items != null) {
            if (divContainer != divContainer2) {
                if (!divView.getComplexRebindInProgress$div_release()) {
                    if (divContainer2 != null) {
                        DivComparator divComparator = DivComparator.f132722a;
                        if (!DivComparator.m121213f(divComparator, divContainer2, divContainer, expressionResolver, bindingContext.getExpressionResolver(), null, 16, null) || !DivComparator.m121211b(divComparator, items, listM123261c, null, 4, null)) {
                        }
                    }
                    m121570D(viewGroup, divView, items, listM123261c);
                }
                items = null;
            }
            list = items;
        } else {
            list = null;
        }
        m121592q(viewGroup, bindingContext, divContainer, divStatePath, errorCollector);
        m121588m(viewGroup, bindingContext, divContainer, divContainer2, listM123261c, list, divStatePath, errorCollector);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0041  */
    /* JADX WARN: Code duplicated, block: B:33:0x004a  */
    /* JADX WARN: Code duplicated, block: B:34:0x004d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0054 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x0056  */
    /* JADX WARN: Code duplicated, block: B:39:0x0059  */
    /* JADX WARN: Code duplicated, block: B:42:0x0060 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x0062  */
    /* JADX WARN: Code duplicated, block: B:44:0x0065  */
    /* JADX WARN: Code duplicated, block: B:48:0x006d  */
    /* JADX WARN: Code duplicated, block: B:50:0x007a  */
    /* JADX WARN: Code duplicated, block: B:53:0x0083  */
    /* JADX WARN: Code duplicated, block: B:56:0x0089  */
    /* JADX WARN: Code duplicated, block: B:59:0x0092  */
    /* JADX WARN: Code duplicated, block: B:62:0x0098  */
    /* JADX WARN: Code duplicated, block: B:65:0x00a1  */
    /* JADX INFO: renamed from: s */
    private final void m121594s(final DivWrapLayout divWrapLayout, DivContainer divContainer, DivContainer divContainer2, final ExpressionResolver expressionResolver) {
        Expression expression;
        Disposable disposableMo124186f;
        Disposable disposableMo124186f2;
        Disposable disposableMo124186f3;
        Expression expression2;
        Expression expression3;
        Expression expression4;
        Expression expression5;
        Expression expression6;
        Drawable drawableM121395v0;
        final DivContainer.Separator separator = divContainer.lineSeparator;
        DivContainer.Separator separator2 = divContainer2 != null ? divContainer2.lineSeparator : null;
        if (ExpressionsKt.m124197a(separator != null ? separator.showAtStart : null, separator2 != null ? separator2.showAtStart : null)) {
            if (ExpressionsKt.m124197a(separator != null ? separator.showBetween : null, separator2 != null ? separator2.showBetween : null)) {
                if (!ExpressionsKt.m124197a(separator != null ? separator.showAtEnd : null, separator2 != null ? separator2.showAtEnd : null)) {
                    divWrapLayout.setShowLineSeparators(m121573G(separator, expressionResolver));
                    if (separator != null) {
                        expression = separator.showAtStart;
                    } else {
                        expression = null;
                    }
                    if (ExpressionsKt.m124201e(expression)) {
                        if (separator != null) {
                            expression5 = separator.showBetween;
                        } else {
                            expression5 = null;
                        }
                        if (ExpressionsKt.m124201e(expression5)) {
                            if (separator != null) {
                                expression6 = separator.showAtEnd;
                            } else {
                                expression6 = null;
                            }
                            if (!ExpressionsKt.m124201e(expression6)) {
                                Function1<Object, Unit> function1 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivContainerBinder$bindLineSeparator$$inlined$bindSeparatorShowMode$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m121607b(Object it) {
                                        Intrinsics.m151744j(it, "it");
                                        divWrapLayout.setShowLineSeparators(this.m121573G(separator, expressionResolver));
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m121607b(obj);
                                        return Unit.f175455a;
                                    }
                                };
                                if (separator != null) {
                                    disposableMo124186f = null;
                                } else {
                                    disposableMo124186f = null;
                                }
                                divWrapLayout.mo120776c(disposableMo124186f);
                                if (separator != null) {
                                    disposableMo124186f2 = null;
                                } else {
                                    disposableMo124186f2 = null;
                                }
                                divWrapLayout.mo120776c(disposableMo124186f2);
                                if (separator != null) {
                                    disposableMo124186f3 = null;
                                } else {
                                    disposableMo124186f3 = null;
                                }
                                divWrapLayout.mo120776c(disposableMo124186f3);
                            }
                        } else {
                            Function1<Object, Unit> function2 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivContainerBinder$bindLineSeparator$$inlined$bindSeparatorShowMode$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m121607b(Object it) {
                                    Intrinsics.m151744j(it, "it");
                                    divWrapLayout.setShowLineSeparators(this.m121573G(separator, expressionResolver));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m121607b(obj);
                                    return Unit.f175455a;
                                }
                            };
                            if (separator != null) {
                                disposableMo124186f = null;
                            } else {
                                disposableMo124186f = null;
                            }
                            divWrapLayout.mo120776c(disposableMo124186f);
                            if (separator != null) {
                                disposableMo124186f2 = null;
                            } else {
                                disposableMo124186f2 = null;
                            }
                            divWrapLayout.mo120776c(disposableMo124186f2);
                            if (separator != null) {
                                disposableMo124186f3 = null;
                            } else {
                                disposableMo124186f3 = null;
                            }
                            divWrapLayout.mo120776c(disposableMo124186f3);
                        }
                    } else {
                        Function1<Object, Unit> function3 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivContainerBinder$bindLineSeparator$$inlined$bindSeparatorShowMode$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m121607b(Object it) {
                                Intrinsics.m151744j(it, "it");
                                divWrapLayout.setShowLineSeparators(this.m121573G(separator, expressionResolver));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m121607b(obj);
                                return Unit.f175455a;
                            }
                        };
                        if (separator != null) {
                            disposableMo124186f = null;
                        } else {
                            disposableMo124186f = null;
                        }
                        divWrapLayout.mo120776c(disposableMo124186f);
                        if (separator != null) {
                            disposableMo124186f2 = null;
                        } else {
                            disposableMo124186f2 = null;
                        }
                        divWrapLayout.mo120776c(disposableMo124186f2);
                        if (separator != null) {
                            disposableMo124186f3 = null;
                        } else {
                            disposableMo124186f3 = null;
                        }
                        divWrapLayout.mo120776c(disposableMo124186f3);
                    }
                }
            } else {
                divWrapLayout.setShowLineSeparators(m121573G(separator, expressionResolver));
                if (separator != null) {
                    expression = separator.showAtStart;
                } else {
                    expression = null;
                }
                if (ExpressionsKt.m124201e(expression)) {
                    Function1<Object, Unit> function4 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivContainerBinder$bindLineSeparator$$inlined$bindSeparatorShowMode$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m121607b(Object it) {
                            Intrinsics.m151744j(it, "it");
                            divWrapLayout.setShowLineSeparators(this.m121573G(separator, expressionResolver));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m121607b(obj);
                            return Unit.f175455a;
                        }
                    };
                    if (separator != null) {
                        disposableMo124186f = null;
                    } else {
                        disposableMo124186f = null;
                    }
                    divWrapLayout.mo120776c(disposableMo124186f);
                    if (separator != null) {
                        disposableMo124186f2 = null;
                    } else {
                        disposableMo124186f2 = null;
                    }
                    divWrapLayout.mo120776c(disposableMo124186f2);
                    if (separator != null) {
                        disposableMo124186f3 = null;
                    } else {
                        disposableMo124186f3 = null;
                    }
                    divWrapLayout.mo120776c(disposableMo124186f3);
                } else {
                    if (separator != null) {
                        expression5 = separator.showBetween;
                    } else {
                        expression5 = null;
                    }
                    if (ExpressionsKt.m124201e(expression5)) {
                        Function1<Object, Unit> function5 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivContainerBinder$bindLineSeparator$$inlined$bindSeparatorShowMode$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m121607b(Object it) {
                                Intrinsics.m151744j(it, "it");
                                divWrapLayout.setShowLineSeparators(this.m121573G(separator, expressionResolver));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m121607b(obj);
                                return Unit.f175455a;
                            }
                        };
                        if (separator != null) {
                            disposableMo124186f = null;
                        } else {
                            disposableMo124186f = null;
                        }
                        divWrapLayout.mo120776c(disposableMo124186f);
                        if (separator != null) {
                            disposableMo124186f2 = null;
                        } else {
                            disposableMo124186f2 = null;
                        }
                        divWrapLayout.mo120776c(disposableMo124186f2);
                        if (separator != null) {
                            disposableMo124186f3 = null;
                        } else {
                            disposableMo124186f3 = null;
                        }
                        divWrapLayout.mo120776c(disposableMo124186f3);
                    } else {
                        if (separator != null) {
                            expression6 = separator.showAtEnd;
                        } else {
                            expression6 = null;
                        }
                        if (!ExpressionsKt.m124201e(expression6)) {
                            Function1<Object, Unit> function6 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivContainerBinder$bindLineSeparator$$inlined$bindSeparatorShowMode$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m121607b(Object it) {
                                    Intrinsics.m151744j(it, "it");
                                    divWrapLayout.setShowLineSeparators(this.m121573G(separator, expressionResolver));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m121607b(obj);
                                    return Unit.f175455a;
                                }
                            };
                            if (separator != null) {
                                disposableMo124186f = null;
                            } else {
                                disposableMo124186f = null;
                            }
                            divWrapLayout.mo120776c(disposableMo124186f);
                            if (separator != null) {
                                disposableMo124186f2 = null;
                            } else {
                                disposableMo124186f2 = null;
                            }
                            divWrapLayout.mo120776c(disposableMo124186f2);
                            if (separator != null) {
                                disposableMo124186f3 = null;
                            } else {
                                disposableMo124186f3 = null;
                            }
                            divWrapLayout.mo120776c(disposableMo124186f3);
                        }
                    }
                }
            }
        } else {
            divWrapLayout.setShowLineSeparators(m121573G(separator, expressionResolver));
            if (separator != null) {
                expression = separator.showAtStart;
            } else {
                expression = null;
            }
            if (ExpressionsKt.m124201e(expression)) {
                Function1<Object, Unit> function7 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivContainerBinder$bindLineSeparator$$inlined$bindSeparatorShowMode$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m121607b(Object it) {
                        Intrinsics.m151744j(it, "it");
                        divWrapLayout.setShowLineSeparators(this.m121573G(separator, expressionResolver));
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m121607b(obj);
                        return Unit.f175455a;
                    }
                };
                if (separator != null || (expression4 = separator.showAtStart) == null) {
                    disposableMo124186f = null;
                } else {
                    disposableMo124186f = expression4.mo124186f(expressionResolver, function7);
                }
                divWrapLayout.mo120776c(disposableMo124186f);
                if (separator != null || (expression3 = separator.showBetween) == null) {
                    disposableMo124186f2 = null;
                } else {
                    disposableMo124186f2 = expression3.mo124186f(expressionResolver, function7);
                }
                divWrapLayout.mo120776c(disposableMo124186f2);
                if (separator != null || (expression2 = separator.showAtEnd) == null) {
                    disposableMo124186f3 = null;
                } else {
                    disposableMo124186f3 = expression2.mo124186f(expressionResolver, function7);
                }
                divWrapLayout.mo120776c(disposableMo124186f3);
            } else {
                if (separator != null) {
                    expression5 = separator.showBetween;
                } else {
                    expression5 = null;
                }
                if (ExpressionsKt.m124201e(expression5)) {
                    Function1<Object, Unit> function8 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivContainerBinder$bindLineSeparator$$inlined$bindSeparatorShowMode$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m121607b(Object it) {
                            Intrinsics.m151744j(it, "it");
                            divWrapLayout.setShowLineSeparators(this.m121573G(separator, expressionResolver));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m121607b(obj);
                            return Unit.f175455a;
                        }
                    };
                    if (separator != null) {
                        disposableMo124186f = null;
                    } else {
                        disposableMo124186f = null;
                    }
                    divWrapLayout.mo120776c(disposableMo124186f);
                    if (separator != null) {
                        disposableMo124186f2 = null;
                    } else {
                        disposableMo124186f2 = null;
                    }
                    divWrapLayout.mo120776c(disposableMo124186f2);
                    if (separator != null) {
                        disposableMo124186f3 = null;
                    } else {
                        disposableMo124186f3 = null;
                    }
                    divWrapLayout.mo120776c(disposableMo124186f3);
                } else {
                    if (separator != null) {
                        expression6 = separator.showAtEnd;
                    } else {
                        expression6 = null;
                    }
                    if (!ExpressionsKt.m124201e(expression6)) {
                        Function1<Object, Unit> function9 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivContainerBinder$bindLineSeparator$$inlined$bindSeparatorShowMode$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m121607b(Object it) {
                                Intrinsics.m151744j(it, "it");
                                divWrapLayout.setShowLineSeparators(this.m121573G(separator, expressionResolver));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m121607b(obj);
                                return Unit.f175455a;
                            }
                        };
                        if (separator != null) {
                            disposableMo124186f = null;
                        } else {
                            disposableMo124186f = null;
                        }
                        divWrapLayout.mo120776c(disposableMo124186f);
                        if (separator != null) {
                            disposableMo124186f2 = null;
                        } else {
                            disposableMo124186f2 = null;
                        }
                        divWrapLayout.mo120776c(disposableMo124186f2);
                        if (separator != null) {
                            disposableMo124186f3 = null;
                        } else {
                            disposableMo124186f3 = null;
                        }
                        divWrapLayout.mo120776c(disposableMo124186f3);
                    }
                }
            }
        }
        final DivContainer.Separator separator3 = divContainer.lineSeparator;
        DivContainer.Separator separator4 = divContainer2 != null ? divContainer2.lineSeparator : null;
        if (!DivDataExtensionsKt.m120734f(separator3 != null ? separator3.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_STYLE java.lang.String : null, separator4 != null ? separator4.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_STYLE java.lang.String : null)) {
            DivDrawable divDrawable = separator3 != null ? separator3.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_STYLE java.lang.String : null;
            if (divDrawable != null) {
                DisplayMetrics displayMetrics = divWrapLayout.getResources().getDisplayMetrics();
                Intrinsics.m151743i(displayMetrics, "resources.displayMetrics");
                drawableM121395v0 = BaseDivViewExtensionsKt.m121395v0(divDrawable, displayMetrics, expressionResolver);
            } else {
                drawableM121395v0 = null;
            }
            divWrapLayout.setLineSeparatorDrawable(drawableM121395v0);
            if (!DivDataExtensionsKt.m120753y(separator3 != null ? separator3.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_STYLE java.lang.String : null)) {
                ExpressionSubscribersKt.m120781d(divWrapLayout, separator3 != null ? separator3.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_STYLE java.lang.String : null, expressionResolver, new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivContainerBinder$bindLineSeparator$$inlined$bindSeparatorStyle$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m121608b(Object it) {
                        Intrinsics.m151744j(it, "it");
                        DivContainer.Separator separator5 = separator3;
                        Drawable drawableM121395v1 = null;
                        DivDrawable divDrawable2 = separator5 != null ? separator5.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_STYLE java.lang.String : null;
                        DivWrapLayout divWrapLayout2 = divWrapLayout;
                        if (divDrawable2 != null) {
                            DisplayMetrics displayMetrics2 = divWrapLayout2.getResources().getDisplayMetrics();
                            Intrinsics.m151743i(displayMetrics2, "resources.displayMetrics");
                            drawableM121395v1 = BaseDivViewExtensionsKt.m121395v0(divDrawable2, displayMetrics2, expressionResolver);
                        }
                        divWrapLayout2.setLineSeparatorDrawable(drawableM121395v1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m121608b(obj);
                        return Unit.f175455a;
                    }
                });
            }
        }
        DivContainer.Separator separator5 = divContainer.lineSeparator;
        DivContainer.Separator separator6 = divContainer2 != null ? divContainer2.lineSeparator : null;
        if (DivDataExtensionsKt.m120735g(separator5 != null ? separator5.margins : null, separator6 != null ? separator6.margins : null)) {
            return;
        }
        DivEdgeInsets divEdgeInsets = separator5 != null ? separator5.margins : null;
        Resources resources = divWrapLayout.getResources();
        Intrinsics.m151743i(resources, "resources");
        Rect rectM121572F = m121572F(divEdgeInsets, resources, expressionResolver);
        divWrapLayout.m122764J(rectM121572F.left, rectM121572F.top, rectM121572F.right, rectM121572F.bottom);
        DivEdgeInsets divEdgeInsets2 = separator5 != null ? separator5.margins : null;
        if (divEdgeInsets2 == null || DivDataExtensionsKt.m120754z(divEdgeInsets2)) {
            return;
        }
        final DivEdgeInsets divEdgeInsets3 = divEdgeInsets2;
        Function1<Object, Unit> function10 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivContainerBinder$bindLineSeparator$$inlined$bindSeparatorMargins$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121606b(Object obj) {
                Intrinsics.m151744j(obj, "<anonymous parameter 0>");
                DivEdgeInsets divEdgeInsets4 = divEdgeInsets3;
                DivContainerBinder divContainerBinder = this;
                Resources resources2 = divWrapLayout.getResources();
                Intrinsics.m151743i(resources2, "resources");
                Rect rectM121572F2 = divContainerBinder.m121572F(divEdgeInsets4, resources2, expressionResolver);
                divWrapLayout.m122764J(rectM121572F2.left, rectM121572F2.top, rectM121572F2.right, rectM121572F2.bottom);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121606b(obj);
                return Unit.f175455a;
            }
        };
        divWrapLayout.mo120776c(divEdgeInsets2.top.mo124186f(expressionResolver, function10));
        divWrapLayout.mo120776c(divEdgeInsets2.bottom.mo124186f(expressionResolver, function10));
        Expression expression7 = divEdgeInsets2.start;
        if (expression7 == null && divEdgeInsets2.end == null) {
            divWrapLayout.mo120776c(divEdgeInsets2.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.LEFT java.lang.String.mo124186f(expressionResolver, function10));
            divWrapLayout.mo120776c(divEdgeInsets2.right.mo124186f(expressionResolver, function10));
        } else {
            divWrapLayout.mo120776c(expression7 != null ? expression7.mo124186f(expressionResolver, function10) : null);
            Expression expression8 = divEdgeInsets2.end;
            divWrapLayout.mo120776c(expression8 != null ? expression8.mo124186f(expressionResolver, function10) : null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0051  */
    /* JADX WARN: Code duplicated, block: B:30:0x0079  */
    /* JADX INFO: renamed from: t */
    private final void m121595t(final DivLinearLayout divLinearLayout, final DivContainer divContainer, DivContainer divContainer2, final ExpressionResolver expressionResolver) {
        if (!ExpressionsKt.m124197a(divContainer.orientation, divContainer2 != null ? divContainer2.orientation : null)) {
            divLinearLayout.setOrientation(m121571E((DivContainer.Orientation) divContainer.orientation.mo124184c(expressionResolver)));
            if (!ExpressionsKt.m124199c(divContainer.orientation)) {
                divLinearLayout.mo120776c(divContainer.orientation.mo124186f(expressionResolver, new Function1<DivContainer.Orientation, Unit>() { // from class: com.yandex.div.core.view2.divs.DivContainerBinder$bindProperties$$inlined$bindOrientation$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m121612b(DivContainer.Orientation orientation) {
                        Intrinsics.m151744j(orientation, "orientation");
                        divLinearLayout.setOrientation(this.m121571E(orientation));
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m121612b((DivContainer.Orientation) obj);
                        return Unit.f175455a;
                    }
                }));
            }
        }
        if (ExpressionsKt.m124197a(divContainer.contentAlignmentHorizontal, divContainer2 != null ? divContainer2.contentAlignmentHorizontal : null)) {
            if (!ExpressionsKt.m124197a(divContainer.contentAlignmentVertical, divContainer2 != null ? divContainer2.contentAlignmentVertical : null)) {
                divLinearLayout.setGravity(BaseDivViewExtensionsKt.m121335M((DivContentAlignmentHorizontal) divContainer.contentAlignmentHorizontal.mo124184c(expressionResolver), (DivContentAlignmentVertical) divContainer.contentAlignmentVertical.mo124184c(expressionResolver)));
                if (ExpressionsKt.m124199c(divContainer.contentAlignmentHorizontal) || !ExpressionsKt.m124199c(divContainer.contentAlignmentVertical)) {
                    Function1<Object, Unit> function1 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivContainerBinder$bindProperties$$inlined$bindContentAlignment$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m121610b(Object obj) {
                            Intrinsics.m151744j(obj, "<anonymous parameter 0>");
                            Object objMo124184c = divContainer.contentAlignmentHorizontal.mo124184c(expressionResolver);
                            divLinearLayout.setGravity(BaseDivViewExtensionsKt.m121335M((DivContentAlignmentHorizontal) objMo124184c, (DivContentAlignmentVertical) divContainer.contentAlignmentVertical.mo124184c(expressionResolver)));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m121610b(obj);
                            return Unit.f175455a;
                        }
                    };
                    divLinearLayout.mo120776c(divContainer.contentAlignmentHorizontal.mo124186f(expressionResolver, function1));
                    divLinearLayout.mo120776c(divContainer.contentAlignmentVertical.mo124186f(expressionResolver, function1));
                }
            }
        } else {
            divLinearLayout.setGravity(BaseDivViewExtensionsKt.m121335M((DivContentAlignmentHorizontal) divContainer.contentAlignmentHorizontal.mo124184c(expressionResolver), (DivContentAlignmentVertical) divContainer.contentAlignmentVertical.mo124184c(expressionResolver)));
            if (ExpressionsKt.m124199c(divContainer.contentAlignmentHorizontal)) {
                Function1<Object, Unit> function2 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivContainerBinder$bindProperties$$inlined$bindContentAlignment$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m121610b(Object obj) {
                        Intrinsics.m151744j(obj, "<anonymous parameter 0>");
                        Object objMo124184c = divContainer.contentAlignmentHorizontal.mo124184c(expressionResolver);
                        divLinearLayout.setGravity(BaseDivViewExtensionsKt.m121335M((DivContentAlignmentHorizontal) objMo124184c, (DivContentAlignmentVertical) divContainer.contentAlignmentVertical.mo124184c(expressionResolver)));
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m121610b(obj);
                        return Unit.f175455a;
                    }
                };
                divLinearLayout.mo120776c(divContainer.contentAlignmentHorizontal.mo124186f(expressionResolver, function2));
                divLinearLayout.mo120776c(divContainer.contentAlignmentVertical.mo124186f(expressionResolver, function2));
            } else {
                Function1<Object, Unit> function3 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivContainerBinder$bindProperties$$inlined$bindContentAlignment$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m121610b(Object obj) {
                        Intrinsics.m151744j(obj, "<anonymous parameter 0>");
                        Object objMo124184c = divContainer.contentAlignmentHorizontal.mo124184c(expressionResolver);
                        divLinearLayout.setGravity(BaseDivViewExtensionsKt.m121335M((DivContentAlignmentHorizontal) objMo124184c, (DivContentAlignmentVertical) divContainer.contentAlignmentVertical.mo124184c(expressionResolver)));
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m121610b(obj);
                        return Unit.f175455a;
                    }
                };
                divLinearLayout.mo120776c(divContainer.contentAlignmentHorizontal.mo124186f(expressionResolver, function3));
                divLinearLayout.mo120776c(divContainer.contentAlignmentVertical.mo124186f(expressionResolver, function3));
            }
        }
        m121597v(divLinearLayout, divContainer, divContainer2, expressionResolver);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0051  */
    /* JADX WARN: Code duplicated, block: B:30:0x0079  */
    /* JADX INFO: renamed from: u */
    private final void m121596u(final DivWrapLayout divWrapLayout, final DivContainer divContainer, DivContainer divContainer2, final ExpressionResolver expressionResolver) {
        if (!ExpressionsKt.m124197a(divContainer.orientation, divContainer2 != null ? divContainer2.orientation : null)) {
            divWrapLayout.setWrapDirection(m121574H((DivContainer.Orientation) divContainer.orientation.mo124184c(expressionResolver)));
            if (!ExpressionsKt.m124199c(divContainer.orientation)) {
                divWrapLayout.mo120776c(divContainer.orientation.mo124186f(expressionResolver, new Function1<DivContainer.Orientation, Unit>() { // from class: com.yandex.div.core.view2.divs.DivContainerBinder$bindProperties$$inlined$bindOrientation$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m121613b(DivContainer.Orientation orientation) {
                        Intrinsics.m151744j(orientation, "orientation");
                        divWrapLayout.setWrapDirection(this.m121574H(orientation));
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m121613b((DivContainer.Orientation) obj);
                        return Unit.f175455a;
                    }
                }));
            }
        }
        if (ExpressionsKt.m124197a(divContainer.contentAlignmentHorizontal, divContainer2 != null ? divContainer2.contentAlignmentHorizontal : null)) {
            if (!ExpressionsKt.m124197a(divContainer.contentAlignmentVertical, divContainer2 != null ? divContainer2.contentAlignmentVertical : null)) {
                divWrapLayout.setGravity(BaseDivViewExtensionsKt.m121335M((DivContentAlignmentHorizontal) divContainer.contentAlignmentHorizontal.mo124184c(expressionResolver), (DivContentAlignmentVertical) divContainer.contentAlignmentVertical.mo124184c(expressionResolver)));
                if (ExpressionsKt.m124199c(divContainer.contentAlignmentHorizontal) || !ExpressionsKt.m124199c(divContainer.contentAlignmentVertical)) {
                    Function1<Object, Unit> function1 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivContainerBinder$bindProperties$$inlined$bindContentAlignment$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m121611b(Object obj) {
                            Intrinsics.m151744j(obj, "<anonymous parameter 0>");
                            Object objMo124184c = divContainer.contentAlignmentHorizontal.mo124184c(expressionResolver);
                            divWrapLayout.setGravity(BaseDivViewExtensionsKt.m121335M((DivContentAlignmentHorizontal) objMo124184c, (DivContentAlignmentVertical) divContainer.contentAlignmentVertical.mo124184c(expressionResolver)));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m121611b(obj);
                            return Unit.f175455a;
                        }
                    };
                    divWrapLayout.mo120776c(divContainer.contentAlignmentHorizontal.mo124186f(expressionResolver, function1));
                    divWrapLayout.mo120776c(divContainer.contentAlignmentVertical.mo124186f(expressionResolver, function1));
                }
            }
        } else {
            divWrapLayout.setGravity(BaseDivViewExtensionsKt.m121335M((DivContentAlignmentHorizontal) divContainer.contentAlignmentHorizontal.mo124184c(expressionResolver), (DivContentAlignmentVertical) divContainer.contentAlignmentVertical.mo124184c(expressionResolver)));
            if (ExpressionsKt.m124199c(divContainer.contentAlignmentHorizontal)) {
                Function1<Object, Unit> function2 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivContainerBinder$bindProperties$$inlined$bindContentAlignment$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m121611b(Object obj) {
                        Intrinsics.m151744j(obj, "<anonymous parameter 0>");
                        Object objMo124184c = divContainer.contentAlignmentHorizontal.mo124184c(expressionResolver);
                        divWrapLayout.setGravity(BaseDivViewExtensionsKt.m121335M((DivContentAlignmentHorizontal) objMo124184c, (DivContentAlignmentVertical) divContainer.contentAlignmentVertical.mo124184c(expressionResolver)));
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m121611b(obj);
                        return Unit.f175455a;
                    }
                };
                divWrapLayout.mo120776c(divContainer.contentAlignmentHorizontal.mo124186f(expressionResolver, function2));
                divWrapLayout.mo120776c(divContainer.contentAlignmentVertical.mo124186f(expressionResolver, function2));
            } else {
                Function1<Object, Unit> function3 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivContainerBinder$bindProperties$$inlined$bindContentAlignment$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m121611b(Object obj) {
                        Intrinsics.m151744j(obj, "<anonymous parameter 0>");
                        Object objMo124184c = divContainer.contentAlignmentHorizontal.mo124184c(expressionResolver);
                        divWrapLayout.setGravity(BaseDivViewExtensionsKt.m121335M((DivContentAlignmentHorizontal) objMo124184c, (DivContentAlignmentVertical) divContainer.contentAlignmentVertical.mo124184c(expressionResolver)));
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m121611b(obj);
                        return Unit.f175455a;
                    }
                };
                divWrapLayout.mo120776c(divContainer.contentAlignmentHorizontal.mo124186f(expressionResolver, function3));
                divWrapLayout.mo120776c(divContainer.contentAlignmentVertical.mo124186f(expressionResolver, function3));
            }
        }
        m121598w(divWrapLayout, divContainer, divContainer2, expressionResolver);
        m121594s(divWrapLayout, divContainer, divContainer2, expressionResolver);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0041  */
    /* JADX WARN: Code duplicated, block: B:33:0x004a  */
    /* JADX WARN: Code duplicated, block: B:34:0x004d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0054 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x0056  */
    /* JADX WARN: Code duplicated, block: B:39:0x0059  */
    /* JADX WARN: Code duplicated, block: B:42:0x0060 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x0062  */
    /* JADX WARN: Code duplicated, block: B:44:0x0065  */
    /* JADX WARN: Code duplicated, block: B:48:0x006d  */
    /* JADX WARN: Code duplicated, block: B:50:0x007a  */
    /* JADX WARN: Code duplicated, block: B:53:0x0083  */
    /* JADX WARN: Code duplicated, block: B:56:0x0089  */
    /* JADX WARN: Code duplicated, block: B:59:0x0092  */
    /* JADX WARN: Code duplicated, block: B:62:0x0098  */
    /* JADX WARN: Code duplicated, block: B:65:0x00a1  */
    /* JADX INFO: renamed from: v */
    private final void m121597v(final DivLinearLayout divLinearLayout, DivContainer divContainer, DivContainer divContainer2, final ExpressionResolver expressionResolver) {
        Expression expression;
        Disposable disposableMo124186f;
        Disposable disposableMo124186f2;
        Disposable disposableMo124186f3;
        Expression expression2;
        Expression expression3;
        Expression expression4;
        Expression expression5;
        Expression expression6;
        Drawable drawableM121395v0;
        final DivContainer.Separator separator = divContainer.separator;
        DivContainer.Separator separator2 = divContainer2 != null ? divContainer2.separator : null;
        if (ExpressionsKt.m124197a(separator != null ? separator.showAtStart : null, separator2 != null ? separator2.showAtStart : null)) {
            if (ExpressionsKt.m124197a(separator != null ? separator.showBetween : null, separator2 != null ? separator2.showBetween : null)) {
                if (!ExpressionsKt.m124197a(separator != null ? separator.showAtEnd : null, separator2 != null ? separator2.showAtEnd : null)) {
                    divLinearLayout.setShowDividers(m121573G(separator, expressionResolver));
                    if (separator != null) {
                        expression = separator.showAtStart;
                    } else {
                        expression = null;
                    }
                    if (ExpressionsKt.m124201e(expression)) {
                        if (separator != null) {
                            expression5 = separator.showBetween;
                        } else {
                            expression5 = null;
                        }
                        if (ExpressionsKt.m124201e(expression5)) {
                            if (separator != null) {
                                expression6 = separator.showAtEnd;
                            } else {
                                expression6 = null;
                            }
                            if (!ExpressionsKt.m124201e(expression6)) {
                                Function1<Object, Unit> function1 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivContainerBinder$bindSeparator$$inlined$bindSeparatorShowMode$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m121616b(Object it) {
                                        Intrinsics.m151744j(it, "it");
                                        divLinearLayout.setShowDividers(this.m121573G(separator, expressionResolver));
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m121616b(obj);
                                        return Unit.f175455a;
                                    }
                                };
                                if (separator != null) {
                                    disposableMo124186f = null;
                                } else {
                                    disposableMo124186f = null;
                                }
                                divLinearLayout.mo120776c(disposableMo124186f);
                                if (separator != null) {
                                    disposableMo124186f2 = null;
                                } else {
                                    disposableMo124186f2 = null;
                                }
                                divLinearLayout.mo120776c(disposableMo124186f2);
                                if (separator != null) {
                                    disposableMo124186f3 = null;
                                } else {
                                    disposableMo124186f3 = null;
                                }
                                divLinearLayout.mo120776c(disposableMo124186f3);
                            }
                        } else {
                            Function1<Object, Unit> function2 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivContainerBinder$bindSeparator$$inlined$bindSeparatorShowMode$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m121616b(Object it) {
                                    Intrinsics.m151744j(it, "it");
                                    divLinearLayout.setShowDividers(this.m121573G(separator, expressionResolver));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m121616b(obj);
                                    return Unit.f175455a;
                                }
                            };
                            if (separator != null) {
                                disposableMo124186f = null;
                            } else {
                                disposableMo124186f = null;
                            }
                            divLinearLayout.mo120776c(disposableMo124186f);
                            if (separator != null) {
                                disposableMo124186f2 = null;
                            } else {
                                disposableMo124186f2 = null;
                            }
                            divLinearLayout.mo120776c(disposableMo124186f2);
                            if (separator != null) {
                                disposableMo124186f3 = null;
                            } else {
                                disposableMo124186f3 = null;
                            }
                            divLinearLayout.mo120776c(disposableMo124186f3);
                        }
                    } else {
                        Function1<Object, Unit> function3 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivContainerBinder$bindSeparator$$inlined$bindSeparatorShowMode$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m121616b(Object it) {
                                Intrinsics.m151744j(it, "it");
                                divLinearLayout.setShowDividers(this.m121573G(separator, expressionResolver));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m121616b(obj);
                                return Unit.f175455a;
                            }
                        };
                        if (separator != null) {
                            disposableMo124186f = null;
                        } else {
                            disposableMo124186f = null;
                        }
                        divLinearLayout.mo120776c(disposableMo124186f);
                        if (separator != null) {
                            disposableMo124186f2 = null;
                        } else {
                            disposableMo124186f2 = null;
                        }
                        divLinearLayout.mo120776c(disposableMo124186f2);
                        if (separator != null) {
                            disposableMo124186f3 = null;
                        } else {
                            disposableMo124186f3 = null;
                        }
                        divLinearLayout.mo120776c(disposableMo124186f3);
                    }
                }
            } else {
                divLinearLayout.setShowDividers(m121573G(separator, expressionResolver));
                if (separator != null) {
                    expression = separator.showAtStart;
                } else {
                    expression = null;
                }
                if (ExpressionsKt.m124201e(expression)) {
                    Function1<Object, Unit> function4 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivContainerBinder$bindSeparator$$inlined$bindSeparatorShowMode$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m121616b(Object it) {
                            Intrinsics.m151744j(it, "it");
                            divLinearLayout.setShowDividers(this.m121573G(separator, expressionResolver));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m121616b(obj);
                            return Unit.f175455a;
                        }
                    };
                    if (separator != null) {
                        disposableMo124186f = null;
                    } else {
                        disposableMo124186f = null;
                    }
                    divLinearLayout.mo120776c(disposableMo124186f);
                    if (separator != null) {
                        disposableMo124186f2 = null;
                    } else {
                        disposableMo124186f2 = null;
                    }
                    divLinearLayout.mo120776c(disposableMo124186f2);
                    if (separator != null) {
                        disposableMo124186f3 = null;
                    } else {
                        disposableMo124186f3 = null;
                    }
                    divLinearLayout.mo120776c(disposableMo124186f3);
                } else {
                    if (separator != null) {
                        expression5 = separator.showBetween;
                    } else {
                        expression5 = null;
                    }
                    if (ExpressionsKt.m124201e(expression5)) {
                        Function1<Object, Unit> function5 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivContainerBinder$bindSeparator$$inlined$bindSeparatorShowMode$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m121616b(Object it) {
                                Intrinsics.m151744j(it, "it");
                                divLinearLayout.setShowDividers(this.m121573G(separator, expressionResolver));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m121616b(obj);
                                return Unit.f175455a;
                            }
                        };
                        if (separator != null) {
                            disposableMo124186f = null;
                        } else {
                            disposableMo124186f = null;
                        }
                        divLinearLayout.mo120776c(disposableMo124186f);
                        if (separator != null) {
                            disposableMo124186f2 = null;
                        } else {
                            disposableMo124186f2 = null;
                        }
                        divLinearLayout.mo120776c(disposableMo124186f2);
                        if (separator != null) {
                            disposableMo124186f3 = null;
                        } else {
                            disposableMo124186f3 = null;
                        }
                        divLinearLayout.mo120776c(disposableMo124186f3);
                    } else {
                        if (separator != null) {
                            expression6 = separator.showAtEnd;
                        } else {
                            expression6 = null;
                        }
                        if (!ExpressionsKt.m124201e(expression6)) {
                            Function1<Object, Unit> function6 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivContainerBinder$bindSeparator$$inlined$bindSeparatorShowMode$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m121616b(Object it) {
                                    Intrinsics.m151744j(it, "it");
                                    divLinearLayout.setShowDividers(this.m121573G(separator, expressionResolver));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m121616b(obj);
                                    return Unit.f175455a;
                                }
                            };
                            if (separator != null) {
                                disposableMo124186f = null;
                            } else {
                                disposableMo124186f = null;
                            }
                            divLinearLayout.mo120776c(disposableMo124186f);
                            if (separator != null) {
                                disposableMo124186f2 = null;
                            } else {
                                disposableMo124186f2 = null;
                            }
                            divLinearLayout.mo120776c(disposableMo124186f2);
                            if (separator != null) {
                                disposableMo124186f3 = null;
                            } else {
                                disposableMo124186f3 = null;
                            }
                            divLinearLayout.mo120776c(disposableMo124186f3);
                        }
                    }
                }
            }
        } else {
            divLinearLayout.setShowDividers(m121573G(separator, expressionResolver));
            if (separator != null) {
                expression = separator.showAtStart;
            } else {
                expression = null;
            }
            if (ExpressionsKt.m124201e(expression)) {
                Function1<Object, Unit> function7 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivContainerBinder$bindSeparator$$inlined$bindSeparatorShowMode$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m121616b(Object it) {
                        Intrinsics.m151744j(it, "it");
                        divLinearLayout.setShowDividers(this.m121573G(separator, expressionResolver));
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m121616b(obj);
                        return Unit.f175455a;
                    }
                };
                if (separator != null || (expression4 = separator.showAtStart) == null) {
                    disposableMo124186f = null;
                } else {
                    disposableMo124186f = expression4.mo124186f(expressionResolver, function7);
                }
                divLinearLayout.mo120776c(disposableMo124186f);
                if (separator != null || (expression3 = separator.showBetween) == null) {
                    disposableMo124186f2 = null;
                } else {
                    disposableMo124186f2 = expression3.mo124186f(expressionResolver, function7);
                }
                divLinearLayout.mo120776c(disposableMo124186f2);
                if (separator != null || (expression2 = separator.showAtEnd) == null) {
                    disposableMo124186f3 = null;
                } else {
                    disposableMo124186f3 = expression2.mo124186f(expressionResolver, function7);
                }
                divLinearLayout.mo120776c(disposableMo124186f3);
            } else {
                if (separator != null) {
                    expression5 = separator.showBetween;
                } else {
                    expression5 = null;
                }
                if (ExpressionsKt.m124201e(expression5)) {
                    Function1<Object, Unit> function8 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivContainerBinder$bindSeparator$$inlined$bindSeparatorShowMode$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m121616b(Object it) {
                            Intrinsics.m151744j(it, "it");
                            divLinearLayout.setShowDividers(this.m121573G(separator, expressionResolver));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m121616b(obj);
                            return Unit.f175455a;
                        }
                    };
                    if (separator != null) {
                        disposableMo124186f = null;
                    } else {
                        disposableMo124186f = null;
                    }
                    divLinearLayout.mo120776c(disposableMo124186f);
                    if (separator != null) {
                        disposableMo124186f2 = null;
                    } else {
                        disposableMo124186f2 = null;
                    }
                    divLinearLayout.mo120776c(disposableMo124186f2);
                    if (separator != null) {
                        disposableMo124186f3 = null;
                    } else {
                        disposableMo124186f3 = null;
                    }
                    divLinearLayout.mo120776c(disposableMo124186f3);
                } else {
                    if (separator != null) {
                        expression6 = separator.showAtEnd;
                    } else {
                        expression6 = null;
                    }
                    if (!ExpressionsKt.m124201e(expression6)) {
                        Function1<Object, Unit> function9 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivContainerBinder$bindSeparator$$inlined$bindSeparatorShowMode$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m121616b(Object it) {
                                Intrinsics.m151744j(it, "it");
                                divLinearLayout.setShowDividers(this.m121573G(separator, expressionResolver));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m121616b(obj);
                                return Unit.f175455a;
                            }
                        };
                        if (separator != null) {
                            disposableMo124186f = null;
                        } else {
                            disposableMo124186f = null;
                        }
                        divLinearLayout.mo120776c(disposableMo124186f);
                        if (separator != null) {
                            disposableMo124186f2 = null;
                        } else {
                            disposableMo124186f2 = null;
                        }
                        divLinearLayout.mo120776c(disposableMo124186f2);
                        if (separator != null) {
                            disposableMo124186f3 = null;
                        } else {
                            disposableMo124186f3 = null;
                        }
                        divLinearLayout.mo120776c(disposableMo124186f3);
                    }
                }
            }
        }
        final DivContainer.Separator separator3 = divContainer.separator;
        DivContainer.Separator separator4 = divContainer2 != null ? divContainer2.separator : null;
        if (!DivDataExtensionsKt.m120734f(separator3 != null ? separator3.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_STYLE java.lang.String : null, separator4 != null ? separator4.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_STYLE java.lang.String : null)) {
            DivDrawable divDrawable = separator3 != null ? separator3.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_STYLE java.lang.String : null;
            if (divDrawable != null) {
                DisplayMetrics displayMetrics = divLinearLayout.getResources().getDisplayMetrics();
                Intrinsics.m151743i(displayMetrics, "resources.displayMetrics");
                drawableM121395v0 = BaseDivViewExtensionsKt.m121395v0(divDrawable, displayMetrics, expressionResolver);
            } else {
                drawableM121395v0 = null;
            }
            divLinearLayout.setDividerDrawable(drawableM121395v0);
            if (!DivDataExtensionsKt.m120753y(separator3 != null ? separator3.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_STYLE java.lang.String : null)) {
                ExpressionSubscribersKt.m120781d(divLinearLayout, separator3 != null ? separator3.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_STYLE java.lang.String : null, expressionResolver, new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivContainerBinder$bindSeparator$$inlined$bindSeparatorStyle$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m121618b(Object it) {
                        Intrinsics.m151744j(it, "it");
                        DivContainer.Separator separator5 = separator3;
                        Drawable drawableM121395v1 = null;
                        DivDrawable divDrawable2 = separator5 != null ? separator5.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_STYLE java.lang.String : null;
                        DivLinearLayout divLinearLayout2 = divLinearLayout;
                        if (divDrawable2 != null) {
                            DisplayMetrics displayMetrics2 = divLinearLayout2.getResources().getDisplayMetrics();
                            Intrinsics.m151743i(displayMetrics2, "resources.displayMetrics");
                            drawableM121395v1 = BaseDivViewExtensionsKt.m121395v0(divDrawable2, displayMetrics2, expressionResolver);
                        }
                        divLinearLayout2.setDividerDrawable(drawableM121395v1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m121618b(obj);
                        return Unit.f175455a;
                    }
                });
            }
        }
        DivContainer.Separator separator5 = divContainer.separator;
        DivContainer.Separator separator6 = divContainer2 != null ? divContainer2.separator : null;
        if (DivDataExtensionsKt.m120735g(separator5 != null ? separator5.margins : null, separator6 != null ? separator6.margins : null)) {
            return;
        }
        DivEdgeInsets divEdgeInsets = separator5 != null ? separator5.margins : null;
        Resources resources = divLinearLayout.getResources();
        Intrinsics.m151743i(resources, "resources");
        Rect rectM121572F = m121572F(divEdgeInsets, resources, expressionResolver);
        divLinearLayout.m122709d0(rectM121572F.left, rectM121572F.top, rectM121572F.right, rectM121572F.bottom);
        DivEdgeInsets divEdgeInsets2 = separator5 != null ? separator5.margins : null;
        if (divEdgeInsets2 == null || DivDataExtensionsKt.m120754z(divEdgeInsets2)) {
            return;
        }
        final DivEdgeInsets divEdgeInsets3 = divEdgeInsets2;
        Function1<Object, Unit> function10 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivContainerBinder$bindSeparator$$inlined$bindSeparatorMargins$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121614b(Object obj) {
                Intrinsics.m151744j(obj, "<anonymous parameter 0>");
                DivEdgeInsets divEdgeInsets4 = divEdgeInsets3;
                DivContainerBinder divContainerBinder = this;
                Resources resources2 = divLinearLayout.getResources();
                Intrinsics.m151743i(resources2, "resources");
                Rect rectM121572F2 = divContainerBinder.m121572F(divEdgeInsets4, resources2, expressionResolver);
                divLinearLayout.m122709d0(rectM121572F2.left, rectM121572F2.top, rectM121572F2.right, rectM121572F2.bottom);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121614b(obj);
                return Unit.f175455a;
            }
        };
        divLinearLayout.mo120776c(divEdgeInsets2.top.mo124186f(expressionResolver, function10));
        divLinearLayout.mo120776c(divEdgeInsets2.bottom.mo124186f(expressionResolver, function10));
        Expression expression7 = divEdgeInsets2.start;
        if (expression7 == null && divEdgeInsets2.end == null) {
            divLinearLayout.mo120776c(divEdgeInsets2.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.LEFT java.lang.String.mo124186f(expressionResolver, function10));
            divLinearLayout.mo120776c(divEdgeInsets2.right.mo124186f(expressionResolver, function10));
        } else {
            divLinearLayout.mo120776c(expression7 != null ? expression7.mo124186f(expressionResolver, function10) : null);
            Expression expression8 = divEdgeInsets2.end;
            divLinearLayout.mo120776c(expression8 != null ? expression8.mo124186f(expressionResolver, function10) : null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0041  */
    /* JADX WARN: Code duplicated, block: B:33:0x004a  */
    /* JADX WARN: Code duplicated, block: B:34:0x004d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0054 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x0056  */
    /* JADX WARN: Code duplicated, block: B:39:0x0059  */
    /* JADX WARN: Code duplicated, block: B:42:0x0060 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x0062  */
    /* JADX WARN: Code duplicated, block: B:44:0x0065  */
    /* JADX WARN: Code duplicated, block: B:48:0x006d  */
    /* JADX WARN: Code duplicated, block: B:50:0x007a  */
    /* JADX WARN: Code duplicated, block: B:53:0x0083  */
    /* JADX WARN: Code duplicated, block: B:56:0x0089  */
    /* JADX WARN: Code duplicated, block: B:59:0x0092  */
    /* JADX WARN: Code duplicated, block: B:62:0x0098  */
    /* JADX WARN: Code duplicated, block: B:65:0x00a1  */
    /* JADX INFO: renamed from: w */
    private final void m121598w(final DivWrapLayout divWrapLayout, DivContainer divContainer, DivContainer divContainer2, final ExpressionResolver expressionResolver) {
        Expression expression;
        Disposable disposableMo124186f;
        Disposable disposableMo124186f2;
        Disposable disposableMo124186f3;
        Expression expression2;
        Expression expression3;
        Expression expression4;
        Expression expression5;
        Expression expression6;
        Drawable drawableM121395v0;
        final DivContainer.Separator separator = divContainer.separator;
        DivContainer.Separator separator2 = divContainer2 != null ? divContainer2.separator : null;
        if (ExpressionsKt.m124197a(separator != null ? separator.showAtStart : null, separator2 != null ? separator2.showAtStart : null)) {
            if (ExpressionsKt.m124197a(separator != null ? separator.showBetween : null, separator2 != null ? separator2.showBetween : null)) {
                if (!ExpressionsKt.m124197a(separator != null ? separator.showAtEnd : null, separator2 != null ? separator2.showAtEnd : null)) {
                    divWrapLayout.setShowSeparators(m121573G(separator, expressionResolver));
                    if (separator != null) {
                        expression = separator.showAtStart;
                    } else {
                        expression = null;
                    }
                    if (ExpressionsKt.m124201e(expression)) {
                        if (separator != null) {
                            expression5 = separator.showBetween;
                        } else {
                            expression5 = null;
                        }
                        if (ExpressionsKt.m124201e(expression5)) {
                            if (separator != null) {
                                expression6 = separator.showAtEnd;
                            } else {
                                expression6 = null;
                            }
                            if (!ExpressionsKt.m124201e(expression6)) {
                                Function1<Object, Unit> function1 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivContainerBinder$bindSeparator$$inlined$bindSeparatorShowMode$2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m121617b(Object it) {
                                        Intrinsics.m151744j(it, "it");
                                        divWrapLayout.setShowSeparators(this.m121573G(separator, expressionResolver));
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m121617b(obj);
                                        return Unit.f175455a;
                                    }
                                };
                                if (separator != null) {
                                    disposableMo124186f = null;
                                } else {
                                    disposableMo124186f = null;
                                }
                                divWrapLayout.mo120776c(disposableMo124186f);
                                if (separator != null) {
                                    disposableMo124186f2 = null;
                                } else {
                                    disposableMo124186f2 = null;
                                }
                                divWrapLayout.mo120776c(disposableMo124186f2);
                                if (separator != null) {
                                    disposableMo124186f3 = null;
                                } else {
                                    disposableMo124186f3 = null;
                                }
                                divWrapLayout.mo120776c(disposableMo124186f3);
                            }
                        } else {
                            Function1<Object, Unit> function2 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivContainerBinder$bindSeparator$$inlined$bindSeparatorShowMode$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m121617b(Object it) {
                                    Intrinsics.m151744j(it, "it");
                                    divWrapLayout.setShowSeparators(this.m121573G(separator, expressionResolver));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m121617b(obj);
                                    return Unit.f175455a;
                                }
                            };
                            if (separator != null) {
                                disposableMo124186f = null;
                            } else {
                                disposableMo124186f = null;
                            }
                            divWrapLayout.mo120776c(disposableMo124186f);
                            if (separator != null) {
                                disposableMo124186f2 = null;
                            } else {
                                disposableMo124186f2 = null;
                            }
                            divWrapLayout.mo120776c(disposableMo124186f2);
                            if (separator != null) {
                                disposableMo124186f3 = null;
                            } else {
                                disposableMo124186f3 = null;
                            }
                            divWrapLayout.mo120776c(disposableMo124186f3);
                        }
                    } else {
                        Function1<Object, Unit> function3 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivContainerBinder$bindSeparator$$inlined$bindSeparatorShowMode$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m121617b(Object it) {
                                Intrinsics.m151744j(it, "it");
                                divWrapLayout.setShowSeparators(this.m121573G(separator, expressionResolver));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m121617b(obj);
                                return Unit.f175455a;
                            }
                        };
                        if (separator != null) {
                            disposableMo124186f = null;
                        } else {
                            disposableMo124186f = null;
                        }
                        divWrapLayout.mo120776c(disposableMo124186f);
                        if (separator != null) {
                            disposableMo124186f2 = null;
                        } else {
                            disposableMo124186f2 = null;
                        }
                        divWrapLayout.mo120776c(disposableMo124186f2);
                        if (separator != null) {
                            disposableMo124186f3 = null;
                        } else {
                            disposableMo124186f3 = null;
                        }
                        divWrapLayout.mo120776c(disposableMo124186f3);
                    }
                }
            } else {
                divWrapLayout.setShowSeparators(m121573G(separator, expressionResolver));
                if (separator != null) {
                    expression = separator.showAtStart;
                } else {
                    expression = null;
                }
                if (ExpressionsKt.m124201e(expression)) {
                    Function1<Object, Unit> function4 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivContainerBinder$bindSeparator$$inlined$bindSeparatorShowMode$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m121617b(Object it) {
                            Intrinsics.m151744j(it, "it");
                            divWrapLayout.setShowSeparators(this.m121573G(separator, expressionResolver));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m121617b(obj);
                            return Unit.f175455a;
                        }
                    };
                    if (separator != null) {
                        disposableMo124186f = null;
                    } else {
                        disposableMo124186f = null;
                    }
                    divWrapLayout.mo120776c(disposableMo124186f);
                    if (separator != null) {
                        disposableMo124186f2 = null;
                    } else {
                        disposableMo124186f2 = null;
                    }
                    divWrapLayout.mo120776c(disposableMo124186f2);
                    if (separator != null) {
                        disposableMo124186f3 = null;
                    } else {
                        disposableMo124186f3 = null;
                    }
                    divWrapLayout.mo120776c(disposableMo124186f3);
                } else {
                    if (separator != null) {
                        expression5 = separator.showBetween;
                    } else {
                        expression5 = null;
                    }
                    if (ExpressionsKt.m124201e(expression5)) {
                        Function1<Object, Unit> function5 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivContainerBinder$bindSeparator$$inlined$bindSeparatorShowMode$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m121617b(Object it) {
                                Intrinsics.m151744j(it, "it");
                                divWrapLayout.setShowSeparators(this.m121573G(separator, expressionResolver));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m121617b(obj);
                                return Unit.f175455a;
                            }
                        };
                        if (separator != null) {
                            disposableMo124186f = null;
                        } else {
                            disposableMo124186f = null;
                        }
                        divWrapLayout.mo120776c(disposableMo124186f);
                        if (separator != null) {
                            disposableMo124186f2 = null;
                        } else {
                            disposableMo124186f2 = null;
                        }
                        divWrapLayout.mo120776c(disposableMo124186f2);
                        if (separator != null) {
                            disposableMo124186f3 = null;
                        } else {
                            disposableMo124186f3 = null;
                        }
                        divWrapLayout.mo120776c(disposableMo124186f3);
                    } else {
                        if (separator != null) {
                            expression6 = separator.showAtEnd;
                        } else {
                            expression6 = null;
                        }
                        if (!ExpressionsKt.m124201e(expression6)) {
                            Function1<Object, Unit> function6 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivContainerBinder$bindSeparator$$inlined$bindSeparatorShowMode$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m121617b(Object it) {
                                    Intrinsics.m151744j(it, "it");
                                    divWrapLayout.setShowSeparators(this.m121573G(separator, expressionResolver));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m121617b(obj);
                                    return Unit.f175455a;
                                }
                            };
                            if (separator != null) {
                                disposableMo124186f = null;
                            } else {
                                disposableMo124186f = null;
                            }
                            divWrapLayout.mo120776c(disposableMo124186f);
                            if (separator != null) {
                                disposableMo124186f2 = null;
                            } else {
                                disposableMo124186f2 = null;
                            }
                            divWrapLayout.mo120776c(disposableMo124186f2);
                            if (separator != null) {
                                disposableMo124186f3 = null;
                            } else {
                                disposableMo124186f3 = null;
                            }
                            divWrapLayout.mo120776c(disposableMo124186f3);
                        }
                    }
                }
            }
        } else {
            divWrapLayout.setShowSeparators(m121573G(separator, expressionResolver));
            if (separator != null) {
                expression = separator.showAtStart;
            } else {
                expression = null;
            }
            if (ExpressionsKt.m124201e(expression)) {
                Function1<Object, Unit> function7 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivContainerBinder$bindSeparator$$inlined$bindSeparatorShowMode$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m121617b(Object it) {
                        Intrinsics.m151744j(it, "it");
                        divWrapLayout.setShowSeparators(this.m121573G(separator, expressionResolver));
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m121617b(obj);
                        return Unit.f175455a;
                    }
                };
                if (separator != null || (expression4 = separator.showAtStart) == null) {
                    disposableMo124186f = null;
                } else {
                    disposableMo124186f = expression4.mo124186f(expressionResolver, function7);
                }
                divWrapLayout.mo120776c(disposableMo124186f);
                if (separator != null || (expression3 = separator.showBetween) == null) {
                    disposableMo124186f2 = null;
                } else {
                    disposableMo124186f2 = expression3.mo124186f(expressionResolver, function7);
                }
                divWrapLayout.mo120776c(disposableMo124186f2);
                if (separator != null || (expression2 = separator.showAtEnd) == null) {
                    disposableMo124186f3 = null;
                } else {
                    disposableMo124186f3 = expression2.mo124186f(expressionResolver, function7);
                }
                divWrapLayout.mo120776c(disposableMo124186f3);
            } else {
                if (separator != null) {
                    expression5 = separator.showBetween;
                } else {
                    expression5 = null;
                }
                if (ExpressionsKt.m124201e(expression5)) {
                    Function1<Object, Unit> function8 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivContainerBinder$bindSeparator$$inlined$bindSeparatorShowMode$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m121617b(Object it) {
                            Intrinsics.m151744j(it, "it");
                            divWrapLayout.setShowSeparators(this.m121573G(separator, expressionResolver));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m121617b(obj);
                            return Unit.f175455a;
                        }
                    };
                    if (separator != null) {
                        disposableMo124186f = null;
                    } else {
                        disposableMo124186f = null;
                    }
                    divWrapLayout.mo120776c(disposableMo124186f);
                    if (separator != null) {
                        disposableMo124186f2 = null;
                    } else {
                        disposableMo124186f2 = null;
                    }
                    divWrapLayout.mo120776c(disposableMo124186f2);
                    if (separator != null) {
                        disposableMo124186f3 = null;
                    } else {
                        disposableMo124186f3 = null;
                    }
                    divWrapLayout.mo120776c(disposableMo124186f3);
                } else {
                    if (separator != null) {
                        expression6 = separator.showAtEnd;
                    } else {
                        expression6 = null;
                    }
                    if (!ExpressionsKt.m124201e(expression6)) {
                        Function1<Object, Unit> function9 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivContainerBinder$bindSeparator$$inlined$bindSeparatorShowMode$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m121617b(Object it) {
                                Intrinsics.m151744j(it, "it");
                                divWrapLayout.setShowSeparators(this.m121573G(separator, expressionResolver));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m121617b(obj);
                                return Unit.f175455a;
                            }
                        };
                        if (separator != null) {
                            disposableMo124186f = null;
                        } else {
                            disposableMo124186f = null;
                        }
                        divWrapLayout.mo120776c(disposableMo124186f);
                        if (separator != null) {
                            disposableMo124186f2 = null;
                        } else {
                            disposableMo124186f2 = null;
                        }
                        divWrapLayout.mo120776c(disposableMo124186f2);
                        if (separator != null) {
                            disposableMo124186f3 = null;
                        } else {
                            disposableMo124186f3 = null;
                        }
                        divWrapLayout.mo120776c(disposableMo124186f3);
                    }
                }
            }
        }
        final DivContainer.Separator separator3 = divContainer.separator;
        DivContainer.Separator separator4 = divContainer2 != null ? divContainer2.separator : null;
        if (!DivDataExtensionsKt.m120734f(separator3 != null ? separator3.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_STYLE java.lang.String : null, separator4 != null ? separator4.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_STYLE java.lang.String : null)) {
            DivDrawable divDrawable = separator3 != null ? separator3.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_STYLE java.lang.String : null;
            if (divDrawable != null) {
                DisplayMetrics displayMetrics = divWrapLayout.getResources().getDisplayMetrics();
                Intrinsics.m151743i(displayMetrics, "resources.displayMetrics");
                drawableM121395v0 = BaseDivViewExtensionsKt.m121395v0(divDrawable, displayMetrics, expressionResolver);
            } else {
                drawableM121395v0 = null;
            }
            divWrapLayout.setSeparatorDrawable(drawableM121395v0);
            if (!DivDataExtensionsKt.m120753y(separator3 != null ? separator3.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_STYLE java.lang.String : null)) {
                ExpressionSubscribersKt.m120781d(divWrapLayout, separator3 != null ? separator3.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_STYLE java.lang.String : null, expressionResolver, new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivContainerBinder$bindSeparator$$inlined$bindSeparatorStyle$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m121619b(Object it) {
                        Intrinsics.m151744j(it, "it");
                        DivContainer.Separator separator5 = separator3;
                        Drawable drawableM121395v1 = null;
                        DivDrawable divDrawable2 = separator5 != null ? separator5.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_STYLE java.lang.String : null;
                        DivWrapLayout divWrapLayout2 = divWrapLayout;
                        if (divDrawable2 != null) {
                            DisplayMetrics displayMetrics2 = divWrapLayout2.getResources().getDisplayMetrics();
                            Intrinsics.m151743i(displayMetrics2, "resources.displayMetrics");
                            drawableM121395v1 = BaseDivViewExtensionsKt.m121395v0(divDrawable2, displayMetrics2, expressionResolver);
                        }
                        divWrapLayout2.setSeparatorDrawable(drawableM121395v1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m121619b(obj);
                        return Unit.f175455a;
                    }
                });
            }
        }
        DivContainer.Separator separator5 = divContainer.separator;
        DivContainer.Separator separator6 = divContainer2 != null ? divContainer2.separator : null;
        if (DivDataExtensionsKt.m120735g(separator5 != null ? separator5.margins : null, separator6 != null ? separator6.margins : null)) {
            return;
        }
        DivEdgeInsets divEdgeInsets = separator5 != null ? separator5.margins : null;
        Resources resources = divWrapLayout.getResources();
        Intrinsics.m151743i(resources, "resources");
        Rect rectM121572F = m121572F(divEdgeInsets, resources, expressionResolver);
        divWrapLayout.m122765K(rectM121572F.left, rectM121572F.top, rectM121572F.right, rectM121572F.bottom);
        DivEdgeInsets divEdgeInsets2 = separator5 != null ? separator5.margins : null;
        if (divEdgeInsets2 == null || DivDataExtensionsKt.m120754z(divEdgeInsets2)) {
            return;
        }
        final DivEdgeInsets divEdgeInsets3 = divEdgeInsets2;
        Function1<Object, Unit> function10 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivContainerBinder$bindSeparator$$inlined$bindSeparatorMargins$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121615b(Object obj) {
                Intrinsics.m151744j(obj, "<anonymous parameter 0>");
                DivEdgeInsets divEdgeInsets4 = divEdgeInsets3;
                DivContainerBinder divContainerBinder = this;
                Resources resources2 = divWrapLayout.getResources();
                Intrinsics.m151743i(resources2, "resources");
                Rect rectM121572F2 = divContainerBinder.m121572F(divEdgeInsets4, resources2, expressionResolver);
                divWrapLayout.m122765K(rectM121572F2.left, rectM121572F2.top, rectM121572F2.right, rectM121572F2.bottom);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121615b(obj);
                return Unit.f175455a;
            }
        };
        divWrapLayout.mo120776c(divEdgeInsets2.top.mo124186f(expressionResolver, function10));
        divWrapLayout.mo120776c(divEdgeInsets2.bottom.mo124186f(expressionResolver, function10));
        Expression expression7 = divEdgeInsets2.start;
        if (expression7 == null && divEdgeInsets2.end == null) {
            divWrapLayout.mo120776c(divEdgeInsets2.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.LEFT java.lang.String.mo124186f(expressionResolver, function10));
            divWrapLayout.mo120776c(divEdgeInsets2.right.mo124186f(expressionResolver, function10));
        } else {
            divWrapLayout.mo120776c(expression7 != null ? expression7.mo124186f(expressionResolver, function10) : null);
            Expression expression8 = divEdgeInsets2.end;
            divWrapLayout.mo120776c(expression8 != null ? expression8.mo124186f(expressionResolver, function10) : null);
        }
    }

    /* JADX INFO: renamed from: y */
    private final void m121599y(DivContainer divContainer, DivBase divBase, ExpressionResolver expressionResolver, ErrorCollector errorCollector) {
        if (BaseDivViewExtensionsKt.m121367h0(divContainer, expressionResolver)) {
            m121600z(divBase.getHeight(), divBase, errorCollector);
        } else {
            m121600z(divBase.getWidth(), divBase, errorCollector);
        }
    }

    /* JADX INFO: renamed from: z */
    private final void m121600z(DivSize divSize, DivBase divBase, ErrorCollector errorCollector) {
        if (divSize.m128098b() instanceof DivMatchParentSize) {
            m121585j(errorCollector, divBase.getId());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: x */
    public void m121601x(BindingContext context, ViewGroup view, DivContainer div, DivStatePath path) {
        ExpressionResolver oldExpressionResolver$div_release;
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(div, "div");
        Intrinsics.m151744j(path, "path");
        DivHolderView divHolderView = (DivHolderView) view;
        DivContainer divContainer = (DivContainer) divHolderView.getDiv();
        Div2View divView = context.getDivView();
        BindingContext bindingContext = divHolderView.getBindingContext();
        if (bindingContext == null || (oldExpressionResolver$div_release = bindingContext.getExpressionResolver()) == null) {
            oldExpressionResolver$div_release = divView.getOldExpressionResolver$div_release();
        }
        ExpressionResolver expressionResolver = oldExpressionResolver$div_release;
        this.baseBinder.m121553M(context, view, div, divContainer);
        BaseDivViewExtensionsKt.m121368i(view, context, div.action, div.actions, div.longtapActions, div.doubletapActions, div.actionAnimation, div.getAccessibility());
        ExpressionResolver expressionResolver2 = context.getExpressionResolver();
        ErrorCollector errorCollectorM122383a = this.errorCollectors.m122383a(divView.getDataTag(), divView.getDivData());
        BaseDivViewExtensionsKt.m121402z(view, div.aspect, divContainer != null ? divContainer.aspect : null, expressionResolver2);
        if (view instanceof DivLinearLayout) {
            m121595t((DivLinearLayout) view, div, divContainer, expressionResolver2);
        } else if (view instanceof DivWrapLayout) {
            m121596u((DivWrapLayout) view, div, divContainer, expressionResolver2);
        }
        m121591p(view, div, divContainer, expressionResolver2);
        Iterator f180295a = ViewGroupKt.m28099b(view).getF180295a();
        while (f180295a.hasNext()) {
            divView.m121010y0((View) f180295a.next());
        }
        m121593r(view, context, div, divContainer, expressionResolver, path, errorCollectorM122383a);
    }
}
