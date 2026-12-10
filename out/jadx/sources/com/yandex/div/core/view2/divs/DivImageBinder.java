package com.yandex.div.core.view2.divs;

import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.PictureDrawable;
import android.net.Uri;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import com.json.C13832nb;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.core.DivIdLoggingImageDownloadCallback;
import com.yandex.div.core.dagger.DivScope;
import com.yandex.div.core.images.BitmapSource;
import com.yandex.div.core.images.CachedBitmap;
import com.yandex.div.core.images.DivImageLoader;
import com.yandex.div.core.images.LoadReference;
import com.yandex.div.core.util.DivDataExtensionsKt;
import com.yandex.div.core.util.DivUtilKt;
import com.yandex.div.core.util.ImageRepresentation;
import com.yandex.div.core.util.ImageUtilsKt;
import com.yandex.div.core.view2.BindingContext;
import com.yandex.div.core.view2.Div2View;
import com.yandex.div.core.view2.DivPlaceholderLoader;
import com.yandex.div.core.view2.DivViewBinder;
import com.yandex.div.core.view2.divs.widgets.DivImageView;
import com.yandex.div.core.view2.errors.ErrorCollector;
import com.yandex.div.core.view2.errors.ErrorCollectors;
import com.yandex.div.core.widget.LoadableImageView;
import com.yandex.div.internal.widget.AspectImageView;
import com.yandex.div.json.expressions.Expression;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div.json.expressions.ExpressionsKt;
import com.yandex.div2.DivAlignmentHorizontal;
import com.yandex.div2.DivAlignmentVertical;
import com.yandex.div2.DivAnimationInterpolator;
import com.yandex.div2.DivBlendMode;
import com.yandex.div2.DivFadeTransition;
import com.yandex.div2.DivFilter;
import com.yandex.div2.DivImage;
import com.yandex.div2.DivImageScale;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0001\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B)\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ-\u0010\u0013\u001a\u00020\u0012*\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0017\u001a\u00020\u0012*\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J-\u0010\u0019\u001a\u00020\u0012*\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0019\u0010\u0014J#\u0010\u001f\u001a\u00020\u0012*\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J-\u0010#\u001a\u00020\u0012*\u00020\u00032\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u000e\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b#\u0010$J+\u0010(\u001a\u00020\u0012*\u00020\u00032\u0006\u0010\"\u001a\u00020!2\u000e\u0010'\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010%H\u0002¢\u0006\u0004\b(\u0010)J5\u0010,\u001a\u00020\u0012*\u00020\u00032\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u000e\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b,\u0010-J3\u00101\u001a\u00020\u0012*\u00020\u00032\u0006\u0010\"\u001a\u00020!2\u0006\u0010.\u001a\u00020\u00022\u0006\u00100\u001a\u00020/2\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b1\u00102J5\u00103\u001a\u00020\u0012*\u00020\u00032\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u000e\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b3\u0010-J+\u00104\u001a\u00020\u0012*\u00020\u00032\u0006\u0010\"\u001a\u00020!2\u0006\u0010.\u001a\u00020\u00022\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b4\u00105J\u0013\u00106\u001a\u00020/*\u00020\u0002H\u0002¢\u0006\u0004\b6\u00107J-\u0010:\u001a\u00020\u0012*\u00020\u00032\u0006\u0010.\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\b\u00109\u001a\u0004\u0018\u000108H\u0002¢\u0006\u0004\b:\u0010;J'\u0010=\u001a\u00020/2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010<\u001a\u00020\u00032\u0006\u0010.\u001a\u00020\u0002H\u0002¢\u0006\u0004\b=\u0010>J-\u0010?\u001a\u00020\u0012*\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b?\u0010\u0014J%\u0010E\u001a\u00020\u0012*\u00020@2\b\u0010B\u001a\u0004\u0018\u00010A2\u0006\u0010D\u001a\u00020CH\u0002¢\u0006\u0004\bE\u0010FJ\u0013\u0010H\u001a\u00020\u0012*\u00020GH\u0002¢\u0006\u0004\bH\u0010IJ'\u0010K\u001a\u00020\u00122\u0006\u0010J\u001a\u00020!2\u0006\u0010<\u001a\u00020\u00032\u0006\u0010.\u001a\u00020\u0002H\u0016¢\u0006\u0004\bK\u0010LR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010T¨\u0006U"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/DivImageBinder;", "Lcom/yandex/div/core/view2/DivViewBinder;", "Lcom/yandex/div2/DivImage;", "Lcom/yandex/div/core/view2/divs/widgets/DivImageView;", "Lcom/yandex/div/core/view2/divs/DivBaseBinder;", "baseBinder", "Lcom/yandex/div/core/images/DivImageLoader;", "imageLoader", "Lcom/yandex/div/core/view2/DivPlaceholderLoader;", "placeholderLoader", "Lcom/yandex/div/core/view2/errors/ErrorCollectors;", "errorCollectors", "<init>", "(Lcom/yandex/div/core/view2/divs/DivBaseBinder;Lcom/yandex/div/core/images/DivImageLoader;Lcom/yandex/div/core/view2/DivPlaceholderLoader;Lcom/yandex/div/core/view2/errors/ErrorCollectors;)V", "newDiv", "oldDiv", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", "", "t", "(Lcom/yandex/div/core/view2/divs/widgets/DivImageView;Lcom/yandex/div2/DivImage;Lcom/yandex/div2/DivImage;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", "Lcom/yandex/div2/DivImageScale;", "scale", "m", "(Lcom/yandex/div/core/view2/divs/widgets/DivImageView;Lcom/yandex/div2/DivImageScale;)V", CampaignEx.JSON_KEY_AD_Q, "Lcom/yandex/div/internal/widget/AspectImageView;", "Lcom/yandex/div2/DivAlignmentHorizontal;", "horizontalAlignment", "Lcom/yandex/div2/DivAlignmentVertical;", "verticalAlignment", "j", "(Lcom/yandex/div/internal/widget/AspectImageView;Lcom/yandex/div2/DivAlignmentHorizontal;Lcom/yandex/div2/DivAlignmentVertical;)V", "Lcom/yandex/div/core/view2/BindingContext;", "bindingContext", "r", "(Lcom/yandex/div/core/view2/divs/widgets/DivImageView;Lcom/yandex/div/core/view2/BindingContext;Lcom/yandex/div2/DivImage;Lcom/yandex/div2/DivImage;)V", "", "Lcom/yandex/div2/DivFilter;", "filters", CampaignEx.JSON_KEY_AD_K, "(Lcom/yandex/div/core/view2/divs/widgets/DivImageView;Lcom/yandex/div/core/view2/BindingContext;Ljava/util/List;)V", "Lcom/yandex/div/core/view2/errors/ErrorCollector;", "errorCollector", "u", "(Lcom/yandex/div/core/view2/divs/widgets/DivImageView;Lcom/yandex/div/core/view2/BindingContext;Lcom/yandex/div2/DivImage;Lcom/yandex/div2/DivImage;Lcom/yandex/div/core/view2/errors/ErrorCollector;)V", TtmlNode.TAG_DIV, "", "synchronous", "o", "(Lcom/yandex/div/core/view2/divs/widgets/DivImageView;Lcom/yandex/div/core/view2/BindingContext;Lcom/yandex/div2/DivImage;ZLcom/yandex/div/core/view2/errors/ErrorCollector;)V", "s", "l", "(Lcom/yandex/div/core/view2/divs/widgets/DivImageView;Lcom/yandex/div/core/view2/BindingContext;Lcom/yandex/div2/DivImage;Lcom/yandex/div/core/view2/errors/ErrorCollector;)V", "z", "(Lcom/yandex/div2/DivImage;)Z", "Lcom/yandex/div/core/images/BitmapSource;", "bitmapSource", C13832nb.f102296q, "(Lcom/yandex/div/core/view2/divs/widgets/DivImageView;Lcom/yandex/div2/DivImage;Lcom/yandex/div/json/expressions/ExpressionResolver;Lcom/yandex/div/core/images/BitmapSource;)V", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "y", "(Lcom/yandex/div/json/expressions/ExpressionResolver;Lcom/yandex/div/core/view2/divs/widgets/DivImageView;Lcom/yandex/div2/DivImage;)Z", "v", "Lcom/yandex/div/core/widget/LoadableImageView;", "", "tintColor", "Lcom/yandex/div2/DivBlendMode;", "tintMode", TtmlNode.TAG_P, "(Lcom/yandex/div/core/widget/LoadableImageView;Ljava/lang/Integer;Lcom/yandex/div2/DivBlendMode;)V", "Landroid/widget/ImageView;", "x", "(Landroid/widget/ImageView;)V", "context", "w", "(Lcom/yandex/div/core/view2/BindingContext;Lcom/yandex/div/core/view2/divs/widgets/DivImageView;Lcom/yandex/div2/DivImage;)V", "a", "Lcom/yandex/div/core/view2/divs/DivBaseBinder;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div/core/images/DivImageLoader;", "c", "Lcom/yandex/div/core/view2/DivPlaceholderLoader;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/yandex/div/core/view2/errors/ErrorCollectors;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@DivScope
@SourceDebugExtension
public final class DivImageBinder implements DivViewBinder<DivImage, DivImageView> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final DivBaseBinder baseBinder;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final DivImageLoader imageLoader;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final DivPlaceholderLoader placeholderLoader;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final ErrorCollectors errorCollectors;

    public DivImageBinder(DivBaseBinder baseBinder, DivImageLoader imageLoader, DivPlaceholderLoader placeholderLoader, ErrorCollectors errorCollectors) {
        Intrinsics.m151744j(baseBinder, "baseBinder");
        Intrinsics.m151744j(imageLoader, "imageLoader");
        Intrinsics.m151744j(placeholderLoader, "placeholderLoader");
        Intrinsics.m151744j(errorCollectors, "errorCollectors");
        this.baseBinder = baseBinder;
        this.imageLoader = imageLoader;
        this.placeholderLoader = placeholderLoader;
        this.errorCollectors = errorCollectors;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public final void m121682j(AspectImageView aspectImageView, DivAlignmentHorizontal divAlignmentHorizontal, DivAlignmentVertical divAlignmentVertical) {
        aspectImageView.setGravity(BaseDivViewExtensionsKt.m121333L(divAlignmentHorizontal, divAlignmentVertical));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public final void m121683k(final DivImageView divImageView, BindingContext bindingContext, List list) {
        Bitmap currentBitmapWithoutFilters = divImageView.getCurrentBitmapWithoutFilters();
        if (currentBitmapWithoutFilters == null) {
            divImageView.setImageBitmap(null);
        } else {
            BaseDivViewExtensionsKt.m121366h(divImageView, bindingContext, currentBitmapWithoutFilters, list, new Function1<Bitmap, Unit>() { // from class: com.yandex.div.core.view2.divs.DivImageBinder$applyFiltersAndSetBitmap$1
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m121699b(Bitmap it) {
                    Intrinsics.m151744j(it, "it");
                    divImageView.setImageBitmap(it);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m121699b((Bitmap) obj);
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public final void m121684l(final DivImageView divImageView, final BindingContext bindingContext, final DivImage divImage, ErrorCollector errorCollector) {
        final ExpressionResolver expressionResolver = bindingContext.getExpressionResolver();
        final Uri uri = (Uri) divImage.imageUrl.mo124184c(expressionResolver);
        if (Intrinsics.m151739e(uri, divImageView.getImageUrl())) {
            return;
        }
        boolean zM121696y = m121696y(expressionResolver, divImageView, divImage);
        divImageView.mo122300t();
        m121695x(divImageView);
        LoadReference loadReference = divImageView.getLoadReference();
        if (loadReference != null) {
            loadReference.cancel();
        }
        m121687o(divImageView, bindingContext, divImage, zM121696y, errorCollector);
        divImageView.setImageUrl$div_release(uri);
        DivImageLoader divImageLoader = this.imageLoader;
        String string = uri.toString();
        final Div2View divView = bindingContext.getDivView();
        LoadReference loadReferenceLoadImage = divImageLoader.loadImage(string, new DivIdLoggingImageDownloadCallback(divView) { // from class: com.yandex.div.core.view2.divs.DivImageBinder$applyImage$reference$1
            @Override // com.yandex.div.core.images.DivImageDownloadCallback
            /* JADX INFO: renamed from: a */
            public void mo120048a() {
                super.mo120048a();
                divImageView.setImageUrl$div_release(null);
            }

            @Override // com.yandex.div.core.images.DivImageDownloadCallback
            /* JADX INFO: renamed from: b */
            public void mo120049b(PictureDrawable pictureDrawable) {
                Intrinsics.m151744j(pictureDrawable, "pictureDrawable");
                if (!this.m121697z(divImage)) {
                    mo120050c(ImageUtilsKt.m120806b(pictureDrawable, uri, null, 2, null));
                    return;
                }
                super.mo120049b(pictureDrawable);
                divImageView.setImageDrawable(pictureDrawable);
                this.m121686n(divImageView, divImage, expressionResolver, null);
                divImageView.m122714p();
                divImageView.invalidate();
            }

            @Override // com.yandex.div.core.images.DivImageDownloadCallback
            /* JADX INFO: renamed from: c */
            public void mo120050c(CachedBitmap cachedBitmap) {
                Intrinsics.m151744j(cachedBitmap, "cachedBitmap");
                super.mo120050c(cachedBitmap);
                divImageView.setCurrentBitmapWithoutFilters$div_release(cachedBitmap.m120518a());
                this.m121683k(divImageView, bindingContext, divImage.filters);
                this.m121686n(divImageView, divImage, expressionResolver, cachedBitmap.m120521d());
                divImageView.m122714p();
                DivImageBinder divImageBinder = this;
                DivImageView divImageView2 = divImageView;
                Expression expression = divImage.tintColor;
                divImageBinder.m121688p(divImageView2, expression != null ? (Integer) expression.mo124184c(expressionResolver) : null, (DivBlendMode) divImage.tintMode.mo124184c(expressionResolver));
                divImageView.invalidate();
            }
        });
        Intrinsics.m151743i(loadReferenceLoadImage, "private fun DivImageView…ference = reference\n    }");
        bindingContext.getDivView().m120986C(loadReferenceLoadImage, divImageView);
        divImageView.setLoadReference$div_release(loadReferenceLoadImage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public final void m121685m(DivImageView divImageView, DivImageScale divImageScale) {
        divImageView.setImageScale(BaseDivViewExtensionsKt.m121401y0(divImageScale));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public final void m121686n(DivImageView divImageView, DivImage divImage, ExpressionResolver expressionResolver, BitmapSource bitmapSource) {
        divImageView.animate().cancel();
        DivFadeTransition divFadeTransition = divImage.appearanceAnimation;
        float fDoubleValue = (float) ((Number) divImage.getAlpha().mo124184c(expressionResolver)).doubleValue();
        if (divFadeTransition == null || bitmapSource == BitmapSource.MEMORY) {
            divImageView.setAlpha(fDoubleValue);
            return;
        }
        long jLongValue = ((Number) divFadeTransition.getDuration().mo124184c(expressionResolver)).longValue();
        Interpolator interpolatorM120769c = DivUtilKt.m120769c((DivAnimationInterpolator) divFadeTransition.getInterpolator().mo124184c(expressionResolver));
        divImageView.setAlpha((float) ((Number) divFadeTransition.alpha.mo124184c(expressionResolver)).doubleValue());
        divImageView.animate().alpha(fDoubleValue).setDuration(jLongValue).setInterpolator(interpolatorM120769c).setStartDelay(((Number) divFadeTransition.getStartDelay().mo124184c(expressionResolver)).longValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public final void m121687o(final DivImageView divImageView, final BindingContext bindingContext, final DivImage divImage, boolean z2, ErrorCollector errorCollector) {
        final ExpressionResolver expressionResolver = bindingContext.getExpressionResolver();
        DivPlaceholderLoader divPlaceholderLoader = this.placeholderLoader;
        Expression expression = divImage.preview;
        divPlaceholderLoader.m121084b(divImageView, errorCollector, expression != null ? (String) expression.mo124184c(expressionResolver) : null, ((Number) divImage.placeholderColor.mo124184c(expressionResolver)).intValue(), z2, new Function1<Drawable, Unit>() { // from class: com.yandex.div.core.view2.divs.DivImageBinder$applyPreview$1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121700b(Drawable drawable) {
                if (divImageView.m122715q() || divImageView.m122716r()) {
                    return;
                }
                divImageView.setPlaceholder(drawable);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121700b((Drawable) obj);
                return Unit.f175455a;
            }
        }, new Function1<ImageRepresentation, Unit>() { // from class: com.yandex.div.core.view2.divs.DivImageBinder$applyPreview$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121701b(ImageRepresentation imageRepresentation) {
                if (divImageView.m122715q()) {
                    return;
                }
                if (!(imageRepresentation instanceof ImageRepresentation.Bitmap)) {
                    if (imageRepresentation instanceof ImageRepresentation.PictureDrawable) {
                        divImageView.m122717s();
                        divImageView.setImageDrawable(((ImageRepresentation.PictureDrawable) imageRepresentation).getValue());
                        return;
                    }
                    return;
                }
                divImageView.setCurrentBitmapWithoutFilters$div_release(((ImageRepresentation.Bitmap) imageRepresentation).getValue());
                this.m121683k(divImageView, bindingContext, divImage.filters);
                divImageView.m122717s();
                DivImageBinder divImageBinder = this;
                DivImageView divImageView2 = divImageView;
                Expression expression2 = divImage.tintColor;
                divImageBinder.m121688p(divImageView2, expression2 != null ? (Integer) expression2.mo124184c(expressionResolver) : null, (DivBlendMode) divImage.tintMode.mo124184c(expressionResolver));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121701b((ImageRepresentation) obj);
                return Unit.f175455a;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public final void m121688p(LoadableImageView loadableImageView, Integer num, DivBlendMode divBlendMode) {
        if ((loadableImageView.m122715q() || loadableImageView.m122716r()) && num != null) {
            loadableImageView.setColorFilter(num.intValue(), BaseDivViewExtensionsKt.m121314B0(divBlendMode));
        } else {
            m121695x(loadableImageView);
        }
    }

    /* JADX INFO: renamed from: q */
    private final void m121689q(final DivImageView divImageView, final DivImage divImage, DivImage divImage2, final ExpressionResolver expressionResolver) {
        if (ExpressionsKt.m124197a(divImage.contentAlignmentHorizontal, divImage2 != null ? divImage2.contentAlignmentHorizontal : null)) {
            if (ExpressionsKt.m124197a(divImage.contentAlignmentVertical, divImage2 != null ? divImage2.contentAlignmentVertical : null)) {
                return;
            }
        }
        m121682j(divImageView, (DivAlignmentHorizontal) divImage.contentAlignmentHorizontal.mo124184c(expressionResolver), (DivAlignmentVertical) divImage.contentAlignmentVertical.mo124184c(expressionResolver));
        if (ExpressionsKt.m124199c(divImage.contentAlignmentHorizontal) && ExpressionsKt.m124199c(divImage.contentAlignmentVertical)) {
            return;
        }
        Function1<Object, Unit> function1 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivImageBinder$bindContentAlignment$callback$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121702b(Object obj) {
                Intrinsics.m151744j(obj, "<anonymous parameter 0>");
                this.f133159g.m121682j(divImageView, (DivAlignmentHorizontal) divImage.contentAlignmentHorizontal.mo124184c(expressionResolver), (DivAlignmentVertical) divImage.contentAlignmentVertical.mo124184c(expressionResolver));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121702b(obj);
                return Unit.f175455a;
            }
        };
        divImageView.mo120776c(divImage.contentAlignmentHorizontal.mo124186f(expressionResolver, function1));
        divImageView.mo120776c(divImage.contentAlignmentVertical.mo124186f(expressionResolver, function1));
    }

    /* JADX WARN: Code duplicated, block: B:31:0x005e  */
    /* JADX INFO: renamed from: r */
    private final void m121690r(final DivImageView divImageView, final BindingContext bindingContext, final DivImage divImage, DivImage divImage2) {
        boolean z2;
        List list;
        List list2;
        List list3 = divImage.filters;
        Boolean boolValueOf = null;
        boolean zM151739e = Intrinsics.m151739e(list3 != null ? Integer.valueOf(list3.size()) : null, (divImage2 == null || (list2 = divImage2.filters) == null) ? null : Integer.valueOf(list2.size()));
        boolean z3 = false;
        if (zM151739e) {
            List list4 = divImage.filters;
            if (list4 != null) {
                z2 = true;
                int i3 = 0;
                for (Object obj : list4) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt.m151052x();
                    }
                    DivFilter divFilter = (DivFilter) obj;
                    if (!z2) {
                        z2 = false;
                    } else if (DivDataExtensionsKt.m120736h(divFilter, (divImage2 == null || (list = divImage2.filters) == null) ? null : (DivFilter) list.get(i3))) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    i3 = i4;
                }
            } else {
                z2 = true;
            }
            if (z2) {
                return;
            }
        }
        m121683k(divImageView, bindingContext, divImage.filters);
        List list5 = divImage.filters;
        if (list5 != null) {
            List list6 = list5;
            if (!(list6 instanceof Collection) || !list6.isEmpty()) {
                Iterator it = list6.iterator();
                do {
                    if (!it.hasNext()) {
                        z3 = true;
                        break;
                    }
                } while (DivDataExtensionsKt.m120717A((DivFilter) it.next()));
            } else {
                z3 = true;
                break;
            }
            boolValueOf = Boolean.valueOf(z3);
        }
        if (Intrinsics.m151739e(boolValueOf, Boolean.FALSE)) {
            Function1<Object, Unit> function1 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivImageBinder$bindFilters$callback$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m121703b(Object obj2) {
                    Intrinsics.m151744j(obj2, "<anonymous parameter 0>");
                    this.f133163g.m121683k(divImageView, bindingContext, divImage.filters);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    m121703b(obj2);
                    return Unit.f175455a;
                }
            };
            List<DivFilter> list7 = divImage.filters;
            if (list7 != null) {
                for (DivFilter divFilter2 : list7) {
                    if (divFilter2 instanceof DivFilter.Blur) {
                        divImageView.mo120776c(((DivFilter.Blur) divFilter2).getValue().radius.mo124186f(bindingContext.getExpressionResolver(), function1));
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: s */
    private final void m121691s(final DivImageView divImageView, final BindingContext bindingContext, final DivImage divImage, DivImage divImage2, final ErrorCollector errorCollector) {
        if (ExpressionsKt.m124197a(divImage.imageUrl, divImage2 != null ? divImage2.imageUrl : null)) {
            return;
        }
        m121684l(divImageView, bindingContext, divImage, errorCollector);
        if (ExpressionsKt.m124201e(divImage.imageUrl)) {
            return;
        }
        divImageView.mo120776c(divImage.imageUrl.mo124186f(bindingContext.getExpressionResolver(), new Function1<Uri, Unit>() { // from class: com.yandex.div.core.view2.divs.DivImageBinder$bindImage$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121704b(Uri it) {
                Intrinsics.m151744j(it, "it");
                this.f133167g.m121684l(divImageView, bindingContext, divImage, errorCollector);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121704b((Uri) obj);
                return Unit.f175455a;
            }
        }));
    }

    /* JADX INFO: renamed from: t */
    private final void m121692t(final DivImageView divImageView, DivImage divImage, DivImage divImage2, ExpressionResolver expressionResolver) {
        if (ExpressionsKt.m124197a(divImage.scale, divImage2 != null ? divImage2.scale : null)) {
            return;
        }
        m121685m(divImageView, (DivImageScale) divImage.scale.mo124184c(expressionResolver));
        if (ExpressionsKt.m124199c(divImage.scale)) {
            return;
        }
        divImageView.mo120776c(divImage.scale.mo124186f(expressionResolver, new Function1<DivImageScale, Unit>() { // from class: com.yandex.div.core.view2.divs.DivImageBinder$bindImageScale$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121705b(DivImageScale scale) {
                Intrinsics.m151744j(scale, "scale");
                this.f133172g.m121685m(divImageView, scale);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121705b((DivImageScale) obj);
                return Unit.f175455a;
            }
        }));
    }

    /* JADX INFO: renamed from: u */
    private final void m121693u(final DivImageView divImageView, final BindingContext bindingContext, final DivImage divImage, DivImage divImage2, final ErrorCollector errorCollector) {
        if (divImageView.m122715q()) {
            return;
        }
        if (ExpressionsKt.m124197a(divImage.preview, divImage2 != null ? divImage2.preview : null)) {
            if (ExpressionsKt.m124197a(divImage.placeholderColor, divImage2 != null ? divImage2.placeholderColor : null)) {
                return;
            }
        }
        if (ExpressionsKt.m124201e(divImage.preview) && ExpressionsKt.m124199c(divImage.placeholderColor)) {
            return;
        }
        Expression expression = divImage.preview;
        divImageView.mo120776c(expression != null ? expression.mo124186f(bindingContext.getExpressionResolver(), new Function1<String, Unit>() { // from class: com.yandex.div.core.view2.divs.DivImageBinder$bindPreview$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return Unit.f175455a;
            }

            public final void invoke(String newPreview) {
                Intrinsics.m151744j(newPreview, "newPreview");
                if (divImageView.m122715q() || Intrinsics.m151739e(newPreview, divImageView.getPreview())) {
                    return;
                }
                divImageView.mo122300t();
                DivImageBinder divImageBinder = this;
                DivImageView divImageView2 = divImageView;
                BindingContext bindingContext2 = bindingContext;
                divImageBinder.m121687o(divImageView2, bindingContext2, divImage, divImageBinder.m121696y(bindingContext2.getExpressionResolver(), divImageView, divImage), errorCollector);
            }
        }) : null);
    }

    /* JADX INFO: renamed from: v */
    private final void m121694v(final DivImageView divImageView, final DivImage divImage, DivImage divImage2, final ExpressionResolver expressionResolver) {
        if (ExpressionsKt.m124197a(divImage.tintColor, divImage2 != null ? divImage2.tintColor : null)) {
            if (ExpressionsKt.m124197a(divImage.tintMode, divImage2 != null ? divImage2.tintMode : null)) {
                return;
            }
        }
        Expression expression = divImage.tintColor;
        m121688p(divImageView, expression != null ? (Integer) expression.mo124184c(expressionResolver) : null, (DivBlendMode) divImage.tintMode.mo124184c(expressionResolver));
        if (ExpressionsKt.m124201e(divImage.tintColor) && ExpressionsKt.m124199c(divImage.tintMode)) {
            return;
        }
        Function1<Object, Unit> function1 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivImageBinder$bindTint$callback$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121706b(Object obj) {
                Intrinsics.m151744j(obj, "<anonymous parameter 0>");
                DivImageBinder divImageBinder = this.f133179g;
                DivImageView divImageView2 = divImageView;
                Expression expression2 = divImage.tintColor;
                divImageBinder.m121688p(divImageView2, expression2 != null ? (Integer) expression2.mo124184c(expressionResolver) : null, (DivBlendMode) divImage.tintMode.mo124184c(expressionResolver));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121706b(obj);
                return Unit.f175455a;
            }
        };
        Expression expression2 = divImage.tintColor;
        divImageView.mo120776c(expression2 != null ? expression2.mo124186f(expressionResolver, function1) : null);
        divImageView.mo120776c(divImage.tintMode.mo124186f(expressionResolver, function1));
    }

    /* JADX INFO: renamed from: x */
    private final void m121695x(ImageView imageView) {
        imageView.setColorFilter((ColorFilter) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public final boolean m121696y(ExpressionResolver resolver, DivImageView view, DivImage div) {
        return !view.m122715q() && ((Boolean) div.highPriorityPreviewShow.mo124184c(resolver)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public final boolean m121697z(DivImage divImage) {
        List list;
        return divImage.tintColor == null && ((list = divImage.filters) == null || list.isEmpty());
    }

    /* JADX INFO: renamed from: w */
    public void m121698w(BindingContext context, DivImageView view, DivImage div) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(div, "div");
        DivImage div2 = view.getDiv();
        if (div == div2) {
            return;
        }
        this.baseBinder.m121553M(context, view, div, div2);
        BaseDivViewExtensionsKt.m121368i(view, context, div.action, div.actions, div.longtapActions, div.doubletapActions, div.actionAnimation, div.getAccessibility());
        Div2View divView = context.getDivView();
        ExpressionResolver expressionResolver = context.getExpressionResolver();
        ErrorCollector errorCollectorM122383a = this.errorCollectors.m122383a(divView.getDataTag(), divView.getDivData());
        BaseDivViewExtensionsKt.m121402z(view, div.aspect, div2 != null ? div2.aspect : null, expressionResolver);
        m121692t(view, div, div2, expressionResolver);
        m121689q(view, div, div2, expressionResolver);
        m121693u(view, context, div, div2, errorCollectorM122383a);
        m121691s(view, context, div, div2, errorCollectorM122383a);
        m121694v(view, div, div2, expressionResolver);
        m121690r(view, context, div, div2);
    }
}
