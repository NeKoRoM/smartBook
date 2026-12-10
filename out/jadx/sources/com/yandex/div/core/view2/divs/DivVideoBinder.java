package com.yandex.div.core.view2.divs;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.core.DecodeBase64ImageTask;
import com.yandex.div.core.dagger.DivScope;
import com.yandex.div.core.expression.variables.TwoWayIntegerVariableBinder;
import com.yandex.div.core.player.DivPlayer;
import com.yandex.div.core.player.DivPlayerFactory;
import com.yandex.div.core.player.DivPlayerPlaybackConfig;
import com.yandex.div.core.player.DivPlayerView;
import com.yandex.div.core.player.DivVideoViewMapper;
import com.yandex.div.core.state.DivStatePath;
import com.yandex.div.core.util.ImageRepresentation;
import com.yandex.div.core.view2.BindingContext;
import com.yandex.div.core.view2.Div2View;
import com.yandex.div.core.view2.DivViewBinder;
import com.yandex.div.core.view2.divs.widgets.DivVideoView;
import com.yandex.div.json.expressions.Expression;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div2.DivVideo;
import com.yandex.div2.DivVideoScale;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B1\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ3\u0010\u0018\u001a\u00020\u0017*\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J+\u0010\u001c\u001a\u00020\u0017*\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ+\u0010 \u001a\u00020\u0017*\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J1\u0010%\u001a\u00020\u0017*\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001a2\u0014\u0010$\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010#\u0012\u0004\u0012\u00020\u00170\"H\u0002¢\u0006\u0004\b%\u0010&J/\u0010*\u001a\u00020\u00172\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b*\u0010+R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010,R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010-R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010.R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010/R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u00100¨\u00061"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/DivVideoBinder;", "Lcom/yandex/div/core/view2/DivViewBinder;", "Lcom/yandex/div2/DivVideo;", "Lcom/yandex/div/core/view2/divs/widgets/DivVideoView;", "Lcom/yandex/div/core/view2/divs/DivBaseBinder;", "baseBinder", "Lcom/yandex/div/core/expression/variables/TwoWayIntegerVariableBinder;", "variableBinder", "Lcom/yandex/div/core/view2/divs/DivActionBinder;", "divActionBinder", "Lcom/yandex/div/core/player/DivVideoViewMapper;", "videoViewMapper", "Ljava/util/concurrent/ExecutorService;", "executorService", "<init>", "(Lcom/yandex/div/core/view2/divs/DivBaseBinder;Lcom/yandex/div/core/expression/variables/TwoWayIntegerVariableBinder;Lcom/yandex/div/core/view2/divs/DivActionBinder;Lcom/yandex/div/core/player/DivVideoViewMapper;Ljava/util/concurrent/ExecutorService;)V", TtmlNode.TAG_DIV, "Lcom/yandex/div/core/view2/Div2View;", "divView", "Lcom/yandex/div/core/player/DivPlayer;", "player", "Lcom/yandex/div/core/state/DivStatePath;", "path", "", "c", "(Lcom/yandex/div/core/view2/divs/widgets/DivVideoView;Lcom/yandex/div2/DivVideo;Lcom/yandex/div/core/view2/Div2View;Lcom/yandex/div/core/player/DivPlayer;Lcom/yandex/div/core/state/DivStatePath;)V", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/yandex/div/core/view2/divs/widgets/DivVideoView;Lcom/yandex/div2/DivVideo;Lcom/yandex/div/json/expressions/ExpressionResolver;Lcom/yandex/div/core/player/DivPlayer;)V", "Lcom/yandex/div/core/player/DivPlayerView;", "playerView", "e", "(Lcom/yandex/div/core/view2/divs/widgets/DivVideoView;Lcom/yandex/div2/DivVideo;Lcom/yandex/div/json/expressions/ExpressionResolver;Lcom/yandex/div/core/player/DivPlayerView;)V", "Lkotlin/Function1;", "Lcom/yandex/div/core/util/ImageRepresentation;", "onPreviewDecoded", "a", "(Lcom/yandex/div2/DivVideo;Lcom/yandex/div/json/expressions/ExpressionResolver;Lkotlin/jvm/functions/Function1;)V", "Lcom/yandex/div/core/view2/BindingContext;", "context", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/yandex/div/core/view2/BindingContext;Lcom/yandex/div/core/view2/divs/widgets/DivVideoView;Lcom/yandex/div2/DivVideo;Lcom/yandex/div/core/state/DivStatePath;)V", "Lcom/yandex/div/core/view2/divs/DivBaseBinder;", "Lcom/yandex/div/core/expression/variables/TwoWayIntegerVariableBinder;", "Lcom/yandex/div/core/view2/divs/DivActionBinder;", "Lcom/yandex/div/core/player/DivVideoViewMapper;", "Ljava/util/concurrent/ExecutorService;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@DivScope
public final class DivVideoBinder implements DivViewBinder<DivVideo, DivVideoView> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final DivBaseBinder baseBinder;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final TwoWayIntegerVariableBinder variableBinder;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final DivActionBinder divActionBinder;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final DivVideoViewMapper videoViewMapper;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final ExecutorService executorService;

    public DivVideoBinder(DivBaseBinder baseBinder, TwoWayIntegerVariableBinder variableBinder, DivActionBinder divActionBinder, DivVideoViewMapper videoViewMapper, ExecutorService executorService) {
        Intrinsics.m151744j(baseBinder, "baseBinder");
        Intrinsics.m151744j(variableBinder, "variableBinder");
        Intrinsics.m151744j(divActionBinder, "divActionBinder");
        Intrinsics.m151744j(videoViewMapper, "videoViewMapper");
        Intrinsics.m151744j(executorService, "executorService");
        this.baseBinder = baseBinder;
        this.variableBinder = variableBinder;
        this.divActionBinder = divActionBinder;
        this.videoViewMapper = videoViewMapper;
        this.executorService = executorService;
    }

    /* JADX INFO: renamed from: a */
    private final void m122011a(DivVideo divVideo, ExpressionResolver expressionResolver, Function1 function1) {
        Expression expression = divVideo.preview;
        String str = expression != null ? (String) expression.mo124184c(expressionResolver) : null;
        if (str == null) {
            function1.invoke(null);
        } else {
            this.executorService.submit(new DecodeBase64ImageTask(str, false, function1));
        }
    }

    /* JADX INFO: renamed from: c */
    private final void m122012c(DivVideoView divVideoView, DivVideo divVideo, Div2View div2View, final DivPlayer divPlayer, DivStatePath divStatePath) {
        String str = divVideo.elapsedTimeVariable;
        if (str == null) {
            return;
        }
        divVideoView.mo120776c(this.variableBinder.m120482a(div2View, str, new TwoWayIntegerVariableBinder.Callbacks() { // from class: com.yandex.div.core.view2.divs.DivVideoBinder$observeElapsedTime$callbacks$1
            @Override // com.yandex.div.core.expression.variables.TwoWayVariableBinder.Callbacks
            /* JADX INFO: renamed from: b */
            public void mo120484b(final Function1 valueUpdater) {
                Intrinsics.m151744j(valueUpdater, "valueUpdater");
                divPlayer.mo120528a(new DivPlayer.Observer() { // from class: com.yandex.div.core.view2.divs.DivVideoBinder$observeElapsedTime$callbacks$1$setViewStateChangeListener$1
                });
            }

            @Override // com.yandex.div.core.expression.variables.TwoWayVariableBinder.Callbacks
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public void mo120483a(Long value) {
                if (value != null) {
                    divPlayer.seek(value.longValue());
                }
            }
        }, divStatePath));
    }

    /* JADX INFO: renamed from: d */
    private final void m122013d(DivVideoView divVideoView, DivVideo divVideo, ExpressionResolver expressionResolver, final DivPlayer divPlayer) {
        divVideoView.mo120776c(divVideo.muted.mo124187g(expressionResolver, new Function1<Boolean, Unit>() { // from class: com.yandex.div.core.view2.divs.DivVideoBinder$observeMuted$1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m122018b(boolean z2) {
                divPlayer.setMuted(z2);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m122018b(((Boolean) obj).booleanValue());
                return Unit.f175455a;
            }
        }));
    }

    /* JADX INFO: renamed from: e */
    private final void m122014e(DivVideoView divVideoView, DivVideo divVideo, ExpressionResolver expressionResolver, final DivPlayerView divPlayerView) {
        divVideoView.mo120776c(divVideo.scale.mo124187g(expressionResolver, new Function1<DivVideoScale, Unit>() { // from class: com.yandex.div.core.view2.divs.DivVideoBinder$observeScale$1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m122019b(DivVideoScale it) {
                Intrinsics.m151744j(it, "it");
                divPlayerView.setScale(it);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m122019b((DivVideoScale) obj);
                return Unit.f175455a;
            }
        }));
    }

    /* JADX INFO: renamed from: b */
    public void m122015b(BindingContext context, DivVideoView view, final DivVideo div, DivStatePath path) {
        ImageView imageView;
        final DivPlayerView divPlayerView;
        final ImageView imageView2;
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(div, "div");
        Intrinsics.m151744j(path, "path");
        DivVideo div2 = view.getDiv();
        final Div2View divView = context.getDivView();
        final ExpressionResolver expressionResolver = context.getExpressionResolver();
        this.baseBinder.m121553M(context, view, div, div2);
        DivPlayer divPlayerMo120530b = divView.getDiv2Component().mo120164C().mo120530b(DivVideoBinderKt.m122020a(div, expressionResolver), new DivPlayerPlaybackConfig(((Boolean) div.autostart.mo124184c(expressionResolver)).booleanValue(), ((Boolean) div.muted.mo124184c(expressionResolver)).booleanValue(), ((Boolean) div.repeatable.mo124184c(expressionResolver)).booleanValue(), div.playerSettingsPayload));
        DivPlayerView playerView = view.getPlayerView();
        int childCount = view.getChildCount();
        int i3 = 0;
        while (true) {
            if (i3 >= childCount) {
                imageView = null;
                break;
            }
            View childAt = view.getChildAt(i3);
            if (childAt instanceof ImageView) {
                imageView = (ImageView) childAt;
                break;
            }
            i3++;
        }
        if (playerView == null) {
            DivPlayerFactory divPlayerFactoryMo120164C = divView.getDiv2Component().mo120164C();
            Context context2 = view.getContext();
            Intrinsics.m151743i(context2, "view.context");
            DivPlayerView divPlayerViewMo120529a = divPlayerFactoryMo120164C.mo120529a(context2);
            divPlayerViewMo120529a.setVisibility(4);
            divPlayerView = divPlayerViewMo120529a;
        } else {
            divPlayerView = playerView;
        }
        if (imageView == null) {
            ImageView imageView3 = new ImageView(view.getContext());
            imageView3.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            imageView3.setScaleType(ImageView.ScaleType.FIT_CENTER);
            imageView3.setBackgroundColor(0);
            imageView3.setVisibility(4);
            imageView2 = imageView3;
        } else {
            imageView2 = imageView;
        }
        m122011a(div, expressionResolver, new Function1<ImageRepresentation, Unit>() { // from class: com.yandex.div.core.view2.divs.DivVideoBinder$bindView$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m122016b(ImageRepresentation imageRepresentation) {
                if (imageRepresentation != null) {
                    ImageView imageView4 = imageView2;
                    imageView4.setVisibility(0);
                    if (imageRepresentation instanceof ImageRepresentation.PictureDrawable) {
                        imageView4.setImageDrawable(((ImageRepresentation.PictureDrawable) imageRepresentation).getValue());
                    } else if (imageRepresentation instanceof ImageRepresentation.Bitmap) {
                        imageView4.setImageBitmap(((ImageRepresentation.Bitmap) imageRepresentation).getValue());
                    }
                }
                divPlayerView.setVisibility(0);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m122016b((ImageRepresentation) obj);
                return Unit.f175455a;
            }
        });
        final ImageView imageView4 = imageView2;
        DivPlayerView divPlayerView2 = divPlayerView;
        divPlayerMo120530b.mo120528a(new DivPlayer.Observer() { // from class: com.yandex.div.core.view2.divs.DivVideoBinder$bindView$playerListener$1
        });
        divPlayerView2.m120535a(divPlayerMo120530b);
        if (div == div2) {
            m122012c(view, div, divView, divPlayerMo120530b, path);
            m122013d(view, div, expressionResolver, divPlayerMo120530b);
            m122014e(view, div, expressionResolver, divPlayerView2);
            return;
        }
        m122012c(view, div, divView, divPlayerMo120530b, path);
        m122013d(view, div, expressionResolver, divPlayerMo120530b);
        m122014e(view, div, expressionResolver, divPlayerView2);
        if (imageView == null && playerView == null) {
            view.removeAllViews();
            view.addView(divPlayerView2);
            view.addView(imageView4);
        }
        this.videoViewMapper.m120540a(view, div);
        BaseDivViewExtensionsKt.m121402z(view, div.aspect, div2 != null ? div2.aspect : null, expressionResolver);
    }
}
