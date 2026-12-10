package com.yandex.div.core.view2;

import android.view.View;
import android.view.ViewGroup;
import com.json.C13832nb;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.core.dagger.DivScope;
import com.yandex.div.core.expression.ExpressionFallbacksHelperKt;
import com.yandex.div.core.expression.ExpressionsRuntime;
import com.yandex.div.core.extension.DivExtensionController;
import com.yandex.div.core.state.DivStatePath;
import com.yandex.div.core.view2.divs.BaseDivViewExtensionsKt;
import com.yandex.div.core.view2.divs.DivContainerBinder;
import com.yandex.div.core.view2.divs.DivCustomBinder;
import com.yandex.div.core.view2.divs.DivGifImageBinder;
import com.yandex.div.core.view2.divs.DivGridBinder;
import com.yandex.div.core.view2.divs.DivImageBinder;
import com.yandex.div.core.view2.divs.DivIndicatorBinder;
import com.yandex.div.core.view2.divs.DivInputBinder;
import com.yandex.div.core.view2.divs.DivSelectBinder;
import com.yandex.div.core.view2.divs.DivSeparatorBinder;
import com.yandex.div.core.view2.divs.DivSliderBinder;
import com.yandex.div.core.view2.divs.DivStateBinder;
import com.yandex.div.core.view2.divs.DivTextBinder;
import com.yandex.div.core.view2.divs.DivVideoBinder;
import com.yandex.div.core.view2.divs.gallery.DivGalleryBinder;
import com.yandex.div.core.view2.divs.pager.DivPagerBinder;
import com.yandex.div.core.view2.divs.pager.PagerIndicatorConnector;
import com.yandex.div.core.view2.divs.tabs.DivTabsBinder;
import com.yandex.div.core.view2.divs.widgets.DivCustomWrapper;
import com.yandex.div.core.view2.divs.widgets.DivGifImageView;
import com.yandex.div.core.view2.divs.widgets.DivGridLayout;
import com.yandex.div.core.view2.divs.widgets.DivHolderView;
import com.yandex.div.core.view2.divs.widgets.DivImageView;
import com.yandex.div.core.view2.divs.widgets.DivInputView;
import com.yandex.div.core.view2.divs.widgets.DivLineHeightTextView;
import com.yandex.div.core.view2.divs.widgets.DivPagerIndicatorView;
import com.yandex.div.core.view2.divs.widgets.DivPagerView;
import com.yandex.div.core.view2.divs.widgets.DivRecyclerView;
import com.yandex.div.core.view2.divs.widgets.DivSelectView;
import com.yandex.div.core.view2.divs.widgets.DivSeparatorView;
import com.yandex.div.core.view2.divs.widgets.DivSliderView;
import com.yandex.div.core.view2.divs.widgets.DivStateLayout;
import com.yandex.div.core.view2.divs.widgets.DivTabsLayout;
import com.yandex.div.core.view2.divs.widgets.DivVideoView;
import com.yandex.div.core.view2.reuse.ReusableTokenList;
import com.yandex.div.json.ParsingException;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div2.Div;
import com.yandex.div2.DivBase;
import com.yandex.div2.DivContainer;
import com.yandex.div2.DivCustom;
import com.yandex.div2.DivGallery;
import com.yandex.div2.DivGifImage;
import com.yandex.div2.DivGrid;
import com.yandex.div2.DivImage;
import com.yandex.div2.DivIndicator;
import com.yandex.div2.DivInput;
import com.yandex.div2.DivPager;
import com.yandex.div2.DivSelect;
import com.yandex.div2.DivSeparator;
import com.yandex.div2.DivSlider;
import com.yandex.div2.DivState;
import com.yandex.div2.DivTabs;
import com.yandex.div2.DivText;
import com.yandex.div2.DivVideo;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000¦\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0011\u0018\u00002\u00020\u0001B¡\u0001\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"\u0012\u0006\u0010%\u001a\u00020$\u0012\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)J'\u00101\u001a\u0002002\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,2\u0006\u0010/\u001a\u00020.H\u0012¢\u0006\u0004\b1\u00102J'\u00104\u001a\u0002002\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,2\u0006\u0010/\u001a\u000203H\u0012¢\u0006\u0004\b4\u00105J'\u00107\u001a\u0002002\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,2\u0006\u0010/\u001a\u000206H\u0012¢\u0006\u0004\b7\u00108J'\u0010:\u001a\u0002002\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,2\u0006\u0010/\u001a\u000209H\u0012¢\u0006\u0004\b:\u0010;J/\u0010?\u001a\u0002002\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,2\u0006\u0010/\u001a\u00020<2\u0006\u0010>\u001a\u00020=H\u0012¢\u0006\u0004\b?\u0010@J/\u0010B\u001a\u0002002\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,2\u0006\u0010/\u001a\u00020A2\u0006\u0010>\u001a\u00020=H\u0012¢\u0006\u0004\bB\u0010CJ/\u0010E\u001a\u0002002\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,2\u0006\u0010/\u001a\u00020D2\u0006\u0010>\u001a\u00020=H\u0012¢\u0006\u0004\bE\u0010FJ/\u0010H\u001a\u0002002\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,2\u0006\u0010/\u001a\u00020G2\u0006\u0010>\u001a\u00020=H\u0012¢\u0006\u0004\bH\u0010IJ/\u0010K\u001a\u0002002\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,2\u0006\u0010/\u001a\u00020J2\u0006\u0010>\u001a\u00020=H\u0012¢\u0006\u0004\bK\u0010LJ/\u0010N\u001a\u0002002\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,2\u0006\u0010/\u001a\u00020M2\u0006\u0010>\u001a\u00020=H\u0012¢\u0006\u0004\bN\u0010OJ/\u0010Q\u001a\u0002002\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,2\u0006\u0010/\u001a\u00020P2\u0006\u0010>\u001a\u00020=H\u0012¢\u0006\u0004\bQ\u0010RJ'\u0010T\u001a\u0002002\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,2\u0006\u0010/\u001a\u00020SH\u0012¢\u0006\u0004\bT\u0010UJ/\u0010W\u001a\u0002002\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,2\u0006\u0010/\u001a\u00020V2\u0006\u0010>\u001a\u00020=H\u0012¢\u0006\u0004\bW\u0010XJ/\u0010Z\u001a\u0002002\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,2\u0006\u0010/\u001a\u00020Y2\u0006\u0010>\u001a\u00020=H\u0012¢\u0006\u0004\bZ\u0010[J/\u0010]\u001a\u0002002\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,2\u0006\u0010/\u001a\u00020\\2\u0006\u0010>\u001a\u00020=H\u0012¢\u0006\u0004\b]\u0010^J/\u0010`\u001a\u0002002\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,2\u0006\u0010/\u001a\u00020_2\u0006\u0010>\u001a\u00020=H\u0012¢\u0006\u0004\b`\u0010aJ'\u0010e\u001a\u0002002\u0006\u0010-\u001a\u00020,2\u0006\u0010/\u001a\u00020b2\u0006\u0010d\u001a\u00020cH\u0012¢\u0006\u0004\be\u0010fJ'\u0010h\u001a\u00020c2\u0006\u0010g\u001a\u00020b2\u0006\u0010>\u001a\u00020=2\u0006\u0010+\u001a\u00020*H\u0012¢\u0006\u0004\bh\u0010iJ/\u0010l\u001a\u0002002\u0006\u0010j\u001a\u00020*2\u0006\u0010-\u001a\u00020,2\u0006\u0010g\u001a\u00020k2\u0006\u0010>\u001a\u00020=H\u0017¢\u0006\u0004\bl\u0010mJ\u000f\u0010n\u001a\u000200H\u0011¢\u0006\u0004\bn\u0010oR\u0014\u0010\u0003\u001a\u00020\u00028\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\bn\u0010pR\u0014\u0010\u0005\u001a\u00020\u00048\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\bl\u0010qR\u0014\u0010\u0007\u001a\u00020\u00068\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b?\u0010rR\u0014\u0010\t\u001a\u00020\b8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\bQ\u0010sR\u0014\u0010\u000b\u001a\u00020\n8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\bE\u0010tR\u0014\u0010\r\u001a\u00020\f8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b7\u0010uR\u0014\u0010\u000f\u001a\u00020\u000e8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\bB\u0010vR\u0014\u0010\u0011\u001a\u00020\u00108\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b4\u0010wR\u0014\u0010\u0013\u001a\u00020\u00128\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\bT\u0010xR\u0014\u0010\u0015\u001a\u00020\u00148\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\bZ\u0010yR\u0014\u0010\u0017\u001a\u00020\u00168\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\be\u0010zR\u0014\u0010\u0019\u001a\u00020\u00188\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\bH\u0010{R\u0014\u0010\u001b\u001a\u00020\u001a8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b]\u0010|R\u0014\u0010\u001d\u001a\u00020\u001c8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b:\u0010}R\u0014\u0010\u001f\u001a\u00020\u001e8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\bW\u0010~R\u0014\u0010!\u001a\u00020 8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\bN\u0010\u007fR\u0015\u0010#\u001a\u00020\"8\u0012X\u0092\u0004¢\u0006\u0007\n\u0005\bK\u0010\u0080\u0001R\u0015\u0010%\u001a\u00020$8\u0012X\u0092\u0004¢\u0006\u0007\n\u0005\b1\u0010\u0081\u0001R\u0015\u0010'\u001a\u00020&8\u0012X\u0092\u0004¢\u0006\u0007\n\u0005\b`\u0010\u0082\u0001¨\u0006\u0083\u0001"}, m150671d2 = {"Lcom/yandex/div/core/view2/DivBinder;", "", "Lcom/yandex/div/core/view2/DivValidator;", "validator", "Lcom/yandex/div/core/view2/divs/DivTextBinder;", "textBinder", "Lcom/yandex/div/core/view2/divs/DivContainerBinder;", "containerBinder", "Lcom/yandex/div/core/view2/divs/DivSeparatorBinder;", "separatorBinder", "Lcom/yandex/div/core/view2/divs/DivImageBinder;", "imageBinder", "Lcom/yandex/div/core/view2/divs/DivGifImageBinder;", "gifImageBinder", "Lcom/yandex/div/core/view2/divs/DivGridBinder;", "gridBinder", "Lcom/yandex/div/core/view2/divs/gallery/DivGalleryBinder;", "galleryBinder", "Lcom/yandex/div/core/view2/divs/pager/DivPagerBinder;", "pagerBinder", "Lcom/yandex/div/core/view2/divs/tabs/DivTabsBinder;", "tabsBinder", "Lcom/yandex/div/core/view2/divs/DivStateBinder;", "stateBinder", "Lcom/yandex/div/core/view2/divs/DivCustomBinder;", "customBinder", "Lcom/yandex/div/core/view2/divs/DivIndicatorBinder;", "indicatorBinder", "Lcom/yandex/div/core/view2/divs/DivSliderBinder;", "sliderBinder", "Lcom/yandex/div/core/view2/divs/DivInputBinder;", "inputBinder", "Lcom/yandex/div/core/view2/divs/DivSelectBinder;", "selectBinder", "Lcom/yandex/div/core/view2/divs/DivVideoBinder;", "videoBinder", "Lcom/yandex/div/core/extension/DivExtensionController;", "extensionController", "Lcom/yandex/div/core/view2/divs/pager/PagerIndicatorConnector;", "pagerIndicatorConnector", "<init>", "(Lcom/yandex/div/core/view2/DivValidator;Lcom/yandex/div/core/view2/divs/DivTextBinder;Lcom/yandex/div/core/view2/divs/DivContainerBinder;Lcom/yandex/div/core/view2/divs/DivSeparatorBinder;Lcom/yandex/div/core/view2/divs/DivImageBinder;Lcom/yandex/div/core/view2/divs/DivGifImageBinder;Lcom/yandex/div/core/view2/divs/DivGridBinder;Lcom/yandex/div/core/view2/divs/gallery/DivGalleryBinder;Lcom/yandex/div/core/view2/divs/pager/DivPagerBinder;Lcom/yandex/div/core/view2/divs/tabs/DivTabsBinder;Lcom/yandex/div/core/view2/divs/DivStateBinder;Lcom/yandex/div/core/view2/divs/DivCustomBinder;Lcom/yandex/div/core/view2/divs/DivIndicatorBinder;Lcom/yandex/div/core/view2/divs/DivSliderBinder;Lcom/yandex/div/core/view2/divs/DivInputBinder;Lcom/yandex/div/core/view2/divs/DivSelectBinder;Lcom/yandex/div/core/view2/divs/DivVideoBinder;Lcom/yandex/div/core/extension/DivExtensionController;Lcom/yandex/div/core/view2/divs/pager/PagerIndicatorConnector;)V", "Lcom/yandex/div/core/view2/BindingContext;", "context", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Lcom/yandex/div2/DivText;", "data", "", "r", "(Lcom/yandex/div/core/view2/BindingContext;Landroid/view/View;Lcom/yandex/div2/DivText;)V", "Lcom/yandex/div2/DivImage;", "h", "(Lcom/yandex/div/core/view2/BindingContext;Landroid/view/View;Lcom/yandex/div2/DivImage;)V", "Lcom/yandex/div2/DivGifImage;", "f", "(Lcom/yandex/div/core/view2/BindingContext;Landroid/view/View;Lcom/yandex/div2/DivGifImage;)V", "Lcom/yandex/div2/DivSeparator;", C13832nb.f102296q, "(Lcom/yandex/div/core/view2/BindingContext;Landroid/view/View;Lcom/yandex/div2/DivSeparator;)V", "Lcom/yandex/div2/DivContainer;", "Lcom/yandex/div/core/state/DivStatePath;", "path", "c", "(Lcom/yandex/div/core/view2/BindingContext;Landroid/view/View;Lcom/yandex/div2/DivContainer;Lcom/yandex/div/core/state/DivStatePath;)V", "Lcom/yandex/div2/DivGrid;", "g", "(Lcom/yandex/div/core/view2/BindingContext;Landroid/view/View;Lcom/yandex/div2/DivGrid;Lcom/yandex/div/core/state/DivStatePath;)V", "Lcom/yandex/div2/DivGallery;", "e", "(Lcom/yandex/div/core/view2/BindingContext;Landroid/view/View;Lcom/yandex/div2/DivGallery;Lcom/yandex/div/core/state/DivStatePath;)V", "Lcom/yandex/div2/DivPager;", "l", "(Lcom/yandex/div/core/view2/BindingContext;Landroid/view/View;Lcom/yandex/div2/DivPager;Lcom/yandex/div/core/state/DivStatePath;)V", "Lcom/yandex/div2/DivTabs;", CampaignEx.JSON_KEY_AD_Q, "(Lcom/yandex/div/core/view2/BindingContext;Landroid/view/View;Lcom/yandex/div2/DivTabs;Lcom/yandex/div/core/state/DivStatePath;)V", "Lcom/yandex/div2/DivState;", TtmlNode.TAG_P, "(Lcom/yandex/div/core/view2/BindingContext;Landroid/view/View;Lcom/yandex/div2/DivState;Lcom/yandex/div/core/state/DivStatePath;)V", "Lcom/yandex/div2/DivCustom;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/yandex/div/core/view2/BindingContext;Landroid/view/View;Lcom/yandex/div2/DivCustom;Lcom/yandex/div/core/state/DivStatePath;)V", "Lcom/yandex/div2/DivIndicator;", "i", "(Lcom/yandex/div/core/view2/BindingContext;Landroid/view/View;Lcom/yandex/div2/DivIndicator;)V", "Lcom/yandex/div2/DivSlider;", "o", "(Lcom/yandex/div/core/view2/BindingContext;Landroid/view/View;Lcom/yandex/div2/DivSlider;Lcom/yandex/div/core/state/DivStatePath;)V", "Lcom/yandex/div2/DivInput;", "j", "(Lcom/yandex/div/core/view2/BindingContext;Landroid/view/View;Lcom/yandex/div2/DivInput;Lcom/yandex/div/core/state/DivStatePath;)V", "Lcom/yandex/div2/DivSelect;", "m", "(Lcom/yandex/div/core/view2/BindingContext;Landroid/view/View;Lcom/yandex/div2/DivSelect;Lcom/yandex/div/core/state/DivStatePath;)V", "Lcom/yandex/div2/DivVideo;", "s", "(Lcom/yandex/div/core/view2/BindingContext;Landroid/view/View;Lcom/yandex/div2/DivVideo;Lcom/yandex/div/core/state/DivStatePath;)V", "Lcom/yandex/div2/DivBase;", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", CampaignEx.JSON_KEY_AD_K, "(Landroid/view/View;Lcom/yandex/div2/DivBase;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", TtmlNode.TAG_DIV, "t", "(Lcom/yandex/div2/DivBase;Lcom/yandex/div/core/state/DivStatePath;Lcom/yandex/div/core/view2/BindingContext;)Lcom/yandex/div/json/expressions/ExpressionResolver;", "parentContext", "Lcom/yandex/div2/Div;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/yandex/div/core/view2/BindingContext;Landroid/view/View;Lcom/yandex/div2/Div;Lcom/yandex/div/core/state/DivStatePath;)V", "a", "()V", "Lcom/yandex/div/core/view2/DivValidator;", "Lcom/yandex/div/core/view2/divs/DivTextBinder;", "Lcom/yandex/div/core/view2/divs/DivContainerBinder;", "Lcom/yandex/div/core/view2/divs/DivSeparatorBinder;", "Lcom/yandex/div/core/view2/divs/DivImageBinder;", "Lcom/yandex/div/core/view2/divs/DivGifImageBinder;", "Lcom/yandex/div/core/view2/divs/DivGridBinder;", "Lcom/yandex/div/core/view2/divs/gallery/DivGalleryBinder;", "Lcom/yandex/div/core/view2/divs/pager/DivPagerBinder;", "Lcom/yandex/div/core/view2/divs/tabs/DivTabsBinder;", "Lcom/yandex/div/core/view2/divs/DivStateBinder;", "Lcom/yandex/div/core/view2/divs/DivCustomBinder;", "Lcom/yandex/div/core/view2/divs/DivIndicatorBinder;", "Lcom/yandex/div/core/view2/divs/DivSliderBinder;", "Lcom/yandex/div/core/view2/divs/DivInputBinder;", "Lcom/yandex/div/core/view2/divs/DivSelectBinder;", "Lcom/yandex/div/core/view2/divs/DivVideoBinder;", "Lcom/yandex/div/core/extension/DivExtensionController;", "Lcom/yandex/div/core/view2/divs/pager/PagerIndicatorConnector;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@DivScope
@SourceDebugExtension
public class DivBinder {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final DivValidator validator;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final DivTextBinder textBinder;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final DivContainerBinder containerBinder;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final DivSeparatorBinder separatorBinder;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final DivImageBinder imageBinder;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final DivGifImageBinder gifImageBinder;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final DivGridBinder gridBinder;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final DivGalleryBinder galleryBinder;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final DivPagerBinder pagerBinder;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final DivTabsBinder tabsBinder;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final DivStateBinder stateBinder;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final DivCustomBinder customBinder;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final DivIndicatorBinder indicatorBinder;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final DivSliderBinder sliderBinder;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final DivInputBinder inputBinder;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final DivSelectBinder selectBinder;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final DivVideoBinder videoBinder;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final DivExtensionController extensionController;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final PagerIndicatorConnector pagerIndicatorConnector;

    public DivBinder(DivValidator validator, DivTextBinder textBinder, DivContainerBinder containerBinder, DivSeparatorBinder separatorBinder, DivImageBinder imageBinder, DivGifImageBinder gifImageBinder, DivGridBinder gridBinder, DivGalleryBinder galleryBinder, DivPagerBinder pagerBinder, DivTabsBinder tabsBinder, DivStateBinder stateBinder, DivCustomBinder customBinder, DivIndicatorBinder indicatorBinder, DivSliderBinder sliderBinder, DivInputBinder inputBinder, DivSelectBinder selectBinder, DivVideoBinder videoBinder, DivExtensionController extensionController, PagerIndicatorConnector pagerIndicatorConnector) {
        Intrinsics.m151744j(validator, "validator");
        Intrinsics.m151744j(textBinder, "textBinder");
        Intrinsics.m151744j(containerBinder, "containerBinder");
        Intrinsics.m151744j(separatorBinder, "separatorBinder");
        Intrinsics.m151744j(imageBinder, "imageBinder");
        Intrinsics.m151744j(gifImageBinder, "gifImageBinder");
        Intrinsics.m151744j(gridBinder, "gridBinder");
        Intrinsics.m151744j(galleryBinder, "galleryBinder");
        Intrinsics.m151744j(pagerBinder, "pagerBinder");
        Intrinsics.m151744j(tabsBinder, "tabsBinder");
        Intrinsics.m151744j(stateBinder, "stateBinder");
        Intrinsics.m151744j(customBinder, "customBinder");
        Intrinsics.m151744j(indicatorBinder, "indicatorBinder");
        Intrinsics.m151744j(sliderBinder, "sliderBinder");
        Intrinsics.m151744j(inputBinder, "inputBinder");
        Intrinsics.m151744j(selectBinder, "selectBinder");
        Intrinsics.m151744j(videoBinder, "videoBinder");
        Intrinsics.m151744j(extensionController, "extensionController");
        Intrinsics.m151744j(pagerIndicatorConnector, "pagerIndicatorConnector");
        this.validator = validator;
        this.textBinder = textBinder;
        this.containerBinder = containerBinder;
        this.separatorBinder = separatorBinder;
        this.imageBinder = imageBinder;
        this.gifImageBinder = gifImageBinder;
        this.gridBinder = gridBinder;
        this.galleryBinder = galleryBinder;
        this.pagerBinder = pagerBinder;
        this.tabsBinder = tabsBinder;
        this.stateBinder = stateBinder;
        this.customBinder = customBinder;
        this.indicatorBinder = indicatorBinder;
        this.sliderBinder = sliderBinder;
        this.inputBinder = inputBinder;
        this.selectBinder = selectBinder;
        this.videoBinder = videoBinder;
        this.extensionController = extensionController;
        this.pagerIndicatorConnector = pagerIndicatorConnector;
    }

    /* JADX INFO: renamed from: c */
    private void m121037c(BindingContext context, View view, DivContainer data, DivStatePath path) {
        DivContainerBinder divContainerBinder = this.containerBinder;
        Intrinsics.m151742h(view, "null cannot be cast to non-null type android.view.ViewGroup");
        divContainerBinder.m121601x(context, (ViewGroup) view, data, path);
    }

    /* JADX INFO: renamed from: d */
    private void m121038d(BindingContext context, View view, DivCustom data, DivStatePath path) {
        DivCustomBinder divCustomBinder = this.customBinder;
        Intrinsics.m151742h(view, "null cannot be cast to non-null type com.yandex.div.core.view2.divs.widgets.DivCustomWrapper");
        divCustomBinder.m121628d(context, (DivCustomWrapper) view, data, path);
    }

    /* JADX INFO: renamed from: e */
    private void m121039e(BindingContext context, View view, DivGallery data, DivStatePath path) {
        DivGalleryBinder divGalleryBinder = this.galleryBinder;
        Intrinsics.m151742h(view, "null cannot be cast to non-null type com.yandex.div.core.view2.divs.widgets.DivRecyclerView");
        divGalleryBinder.m122050d(context, (DivRecyclerView) view, data, path);
    }

    /* JADX INFO: renamed from: f */
    private void m121040f(BindingContext context, View view, DivGifImage data) {
        DivGifImageBinder divGifImageBinder = this.gifImageBinder;
        Intrinsics.m151742h(view, "null cannot be cast to non-null type com.yandex.div.core.view2.divs.widgets.DivGifImageView");
        divGifImageBinder.m121653f(context, (DivGifImageView) view, data);
    }

    /* JADX INFO: renamed from: g */
    private void m121041g(BindingContext context, View view, DivGrid data, DivStatePath path) {
        DivGridBinder divGridBinder = this.gridBinder;
        Intrinsics.m151742h(view, "null cannot be cast to non-null type com.yandex.div.core.view2.divs.widgets.DivGridLayout");
        divGridBinder.m121669f(context, (DivGridLayout) view, data, path);
    }

    /* JADX INFO: renamed from: h */
    private void m121042h(BindingContext context, View view, DivImage data) {
        DivImageBinder divImageBinder = this.imageBinder;
        Intrinsics.m151742h(view, "null cannot be cast to non-null type com.yandex.div.core.view2.divs.widgets.DivImageView");
        divImageBinder.m121698w(context, (DivImageView) view, data);
    }

    /* JADX INFO: renamed from: i */
    private void m121043i(BindingContext context, View view, DivIndicator data) {
        DivIndicatorBinder divIndicatorBinder = this.indicatorBinder;
        Intrinsics.m151742h(view, "null cannot be cast to non-null type com.yandex.div.core.view2.divs.widgets.DivPagerIndicatorView");
        divIndicatorBinder.m121717c(context, (DivPagerIndicatorView) view, data);
    }

    /* JADX INFO: renamed from: j */
    private void m121044j(BindingContext context, View view, DivInput data, DivStatePath path) {
        DivInputBinder divInputBinder = this.inputBinder;
        Intrinsics.m151742h(view, "null cannot be cast to non-null type com.yandex.div.core.view2.divs.widgets.DivInputView");
        divInputBinder.m121752n(context, (DivInputView) view, data, path);
    }

    /* JADX INFO: renamed from: k */
    private void m121045k(View view, DivBase data, ExpressionResolver resolver) {
        BaseDivViewExtensionsKt.m121384q(view, data.getMargins(), resolver);
    }

    /* JADX INFO: renamed from: l */
    private void m121046l(BindingContext context, View view, DivPager data, DivStatePath path) {
        DivPagerBinder divPagerBinder = this.pagerBinder;
        Intrinsics.m151742h(view, "null cannot be cast to non-null type com.yandex.div.core.view2.divs.widgets.DivPagerView");
        divPagerBinder.m122127g(context, (DivPagerView) view, data, path);
    }

    /* JADX INFO: renamed from: m */
    private void m121047m(BindingContext context, View view, DivSelect data, DivStatePath path) {
        DivSelectBinder divSelectBinder = this.selectBinder;
        Intrinsics.m151742h(view, "null cannot be cast to non-null type com.yandex.div.core.view2.divs.widgets.DivSelectView");
        divSelectBinder.m121803d(context, (DivSelectView) view, data, path);
    }

    /* JADX INFO: renamed from: n */
    private void m121048n(BindingContext context, View view, DivSeparator data) {
        DivSeparatorBinder divSeparatorBinder = this.separatorBinder;
        Intrinsics.m151742h(view, "null cannot be cast to non-null type com.yandex.div.core.view2.divs.widgets.DivSeparatorView");
        divSeparatorBinder.m121815d(context, (DivSeparatorView) view, data);
    }

    /* JADX INFO: renamed from: o */
    private void m121049o(BindingContext context, View view, DivSlider data, DivStatePath path) {
        DivSliderBinder divSliderBinder = this.sliderBinder;
        Intrinsics.m151742h(view, "null cannot be cast to non-null type com.yandex.div.core.view2.divs.widgets.DivSliderView");
        divSliderBinder.m121854u(context, (DivSliderView) view, data, path);
    }

    /* JADX INFO: renamed from: p */
    private void m121050p(BindingContext context, View view, DivState data, DivStatePath path) {
        DivStateBinder divStateBinder = this.stateBinder;
        Intrinsics.m151742h(view, "null cannot be cast to non-null type com.yandex.div.core.view2.divs.widgets.DivStateLayout");
        divStateBinder.m121891f(context, (DivStateLayout) view, data, path);
    }

    /* JADX INFO: renamed from: q */
    private void m121051q(BindingContext context, View view, DivTabs data, DivStatePath path) {
        DivTabsBinder divTabsBinder = this.tabsBinder;
        Intrinsics.m151742h(view, "null cannot be cast to non-null type com.yandex.div.core.view2.divs.widgets.DivTabsLayout");
        divTabsBinder.m122212r(context, (DivTabsLayout) view, data, this, path);
    }

    /* JADX INFO: renamed from: r */
    private void m121052r(BindingContext context, View view, DivText data) {
        DivTextBinder divTextBinder = this.textBinder;
        Intrinsics.m151742h(view, "null cannot be cast to non-null type com.yandex.div.core.view2.divs.widgets.DivLineHeightTextView");
        divTextBinder.m121970k0(context, (DivLineHeightTextView) view, data);
    }

    /* JADX INFO: renamed from: s */
    private void m121053s(BindingContext context, View view, DivVideo data, DivStatePath path) {
        DivVideoBinder divVideoBinder = this.videoBinder;
        Intrinsics.m151742h(view, "null cannot be cast to non-null type com.yandex.div.core.view2.divs.widgets.DivVideoView");
        divVideoBinder.m122015b(context, (DivVideoView) view, data, path);
    }

    /* JADX INFO: renamed from: t */
    private ExpressionResolver m121054t(DivBase div, DivStatePath path, BindingContext context) {
        ExpressionResolver expressionResolverM120378c;
        ExpressionsRuntime expressionsRuntimeM121350Y = BaseDivViewExtensionsKt.m121350Y(context.getDivView(), path.getFullPath(), path.getParentFullPath(), div.getVariables());
        return (expressionsRuntimeM121350Y == null || (expressionResolverM120378c = expressionsRuntimeM121350Y.getExpressionResolver()) == null) ? context.getExpressionResolver() : expressionResolverM120378c;
    }

    /* JADX INFO: renamed from: a */
    public void m121055a() {
        this.pagerIndicatorConnector.m122155a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public void m121056b(BindingContext parentContext, View view, Div div, DivStatePath path) {
        DivBase div2;
        Intrinsics.m151744j(parentContext, "parentContext");
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(div, "div");
        Intrinsics.m151744j(path, "path");
        try {
            Div2View divView = parentContext.getDivView();
            ExpressionResolver expressionResolverM121054t = m121054t(div.m124531d(), path, parentContext);
            BindingContext bindingContextM120944c = parentContext.m120944c(expressionResolverM121054t);
            ReusableTokenList currentRebindReusableList$div_release = divView.getCurrentRebindReusableList$div_release();
            if (currentRebindReusableList$div_release == null || currentRebindReusableList$div_release.m122538f(div) == null) {
                if (!this.validator.m121098v(div, expressionResolverM121054t)) {
                    m121045k(view, div.m124531d(), expressionResolverM121054t);
                    return;
                }
                this.extensionController.m120506a(divView, expressionResolverM121054t, view, div.m124531d());
                if (!(div instanceof Div.Custom) && (div2 = ((DivHolderView) view).getDiv()) != null) {
                    this.extensionController.m120509e(divView, expressionResolverM121054t, view, div2);
                }
                if (div instanceof Div.Text) {
                    m121052r(bindingContextM120944c, view, ((Div.Text) div).getValue());
                } else if (div instanceof Div.Image) {
                    m121042h(bindingContextM120944c, view, ((Div.Image) div).getValue());
                } else if (div instanceof Div.GifImage) {
                    m121040f(bindingContextM120944c, view, ((Div.GifImage) div).getValue());
                } else if (div instanceof Div.Separator) {
                    m121048n(bindingContextM120944c, view, ((Div.Separator) div).getValue());
                } else if (div instanceof Div.Container) {
                    m121037c(bindingContextM120944c, view, ((Div.Container) div).getValue(), path);
                } else if (div instanceof Div.Grid) {
                    m121041g(bindingContextM120944c, view, ((Div.Grid) div).getValue(), path);
                } else if (div instanceof Div.Gallery) {
                    m121039e(bindingContextM120944c, view, ((Div.Gallery) div).getValue(), path);
                } else if (div instanceof Div.Pager) {
                    m121046l(bindingContextM120944c, view, ((Div.Pager) div).getValue(), path);
                } else if (div instanceof Div.Tabs) {
                    m121051q(bindingContextM120944c, view, ((Div.Tabs) div).getValue(), path);
                } else if (div instanceof Div.State) {
                    m121050p(bindingContextM120944c, view, ((Div.State) div).getValue(), path);
                } else if (div instanceof Div.Custom) {
                    m121038d(bindingContextM120944c, view, ((Div.Custom) div).getValue(), path);
                } else if (div instanceof Div.Indicator) {
                    m121043i(bindingContextM120944c, view, ((Div.Indicator) div).getValue());
                } else if (div instanceof Div.Slider) {
                    m121049o(bindingContextM120944c, view, ((Div.Slider) div).getValue(), path);
                } else if (div instanceof Div.Input) {
                    m121044j(bindingContextM120944c, view, ((Div.Input) div).getValue(), path);
                } else if (div instanceof Div.Select) {
                    m121047m(bindingContextM120944c, view, ((Div.Select) div).getValue(), path);
                } else {
                    if (!(div instanceof Div.Video)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    m121053s(bindingContextM120944c, view, ((Div.Video) div).getValue(), path);
                }
                Unit unit = Unit.f175455a;
                if (div instanceof Div.Custom) {
                    return;
                }
                this.extensionController.m120507b(divView, expressionResolverM121054t, view, div.m124531d());
            }
        } catch (ParsingException e3) {
            if (!ExpressionFallbacksHelperKt.m120355b(e3)) {
                throw e3;
            }
        }
    }
}
