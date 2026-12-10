package com.yandex.div.core.player;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.core.dagger.DivScope;
import com.yandex.div.core.view2.Div2View;
import com.yandex.div.internal.Assert;
import com.yandex.div.internal.KAssert;
import com.yandex.div.internal.core.DivCollectionExtensionsKt;
import com.yandex.div.internal.core.DivItemBuilderResult;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div2.Div;
import com.yandex.div2.DivBase;
import com.yandex.div2.DivContainer;
import com.yandex.div2.DivCustom;
import com.yandex.div2.DivData;
import com.yandex.div2.DivGallery;
import com.yandex.div2.DivGrid;
import com.yandex.div2.DivPager;
import com.yandex.div2.DivState;
import com.yandex.div2.DivTabs;
import com.yandex.div2.DivVideo;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0001\u0018\u0000 \u00192\u00020\u0001:\u0001\u001cB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0011\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J-\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\n¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001b¨\u0006\u001d"}, m150671d2 = {"Lcom/yandex/div/core/player/DivVideoActionHandler;", "", "Lcom/yandex/div/core/player/DivVideoViewMapper;", "videoViewMapper", "<init>", "(Lcom/yandex/div/core/player/DivVideoViewMapper;)V", "Lcom/yandex/div2/DivData;", "divData", "", "id", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", "Lcom/yandex/div2/DivVideo;", "c", "(Lcom/yandex/div2/DivData;Ljava/lang/String;Lcom/yandex/div/json/expressions/ExpressionResolver;)Lcom/yandex/div2/DivVideo;", "Lcom/yandex/div2/DivBase;", TtmlNode.TAG_DIV, "a", "(Lcom/yandex/div2/DivBase;Ljava/lang/String;Lcom/yandex/div/json/expressions/ExpressionResolver;)Lcom/yandex/div2/DivVideo;", "Lcom/yandex/div/core/view2/Div2View;", "div2View", "divId", "action", "expressionResolver", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/yandex/div/core/view2/Div2View;Ljava/lang/String;Ljava/lang/String;Lcom/yandex/div/json/expressions/ExpressionResolver;)Z", "Lcom/yandex/div/core/player/DivVideoViewMapper;", "Companion", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@DivScope
@SourceDebugExtension
public final class DivVideoActionHandler {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final DivVideoViewMapper videoViewMapper;

    public DivVideoActionHandler(DivVideoViewMapper videoViewMapper) {
        Intrinsics.m151744j(videoViewMapper, "videoViewMapper");
        this.videoViewMapper = videoViewMapper;
    }

    /* JADX INFO: renamed from: a */
    private final DivVideo m120537a(DivBase div, String id, ExpressionResolver resolver) {
        DivBase divBaseM124531d;
        if (div instanceof DivVideo) {
            if (Intrinsics.m151739e(div.getId(), id)) {
                return (DivVideo) div;
            }
            return null;
        }
        if (div instanceof DivGallery) {
            for (DivItemBuilderResult divItemBuilderResult : DivCollectionExtensionsKt.m123262d((DivGallery) div, resolver)) {
                DivVideo divVideoM120537a = m120537a(divItemBuilderResult.getDiv().m124531d(), id, divItemBuilderResult.getExpressionResolver());
                if (divVideoM120537a != null) {
                    return divVideoM120537a;
                }
            }
            return null;
        }
        if (div instanceof DivContainer) {
            for (DivItemBuilderResult divItemBuilderResult2 : DivCollectionExtensionsKt.m123261c((DivContainer) div, resolver)) {
                DivVideo divVideoM120537a2 = m120537a(divItemBuilderResult2.getDiv().m124531d(), id, divItemBuilderResult2.getExpressionResolver());
                if (divVideoM120537a2 != null) {
                    return divVideoM120537a2;
                }
            }
            return null;
        }
        if (div instanceof DivGrid) {
            Iterator it = DivCollectionExtensionsKt.m123272n((DivGrid) div).iterator();
            while (it.hasNext()) {
                DivVideo divVideoM120537a3 = m120537a(((Div) it.next()).m124531d(), id, resolver);
                if (divVideoM120537a3 != null) {
                    return divVideoM120537a3;
                }
            }
            return null;
        }
        if (div instanceof DivPager) {
            for (DivItemBuilderResult divItemBuilderResult3 : DivCollectionExtensionsKt.m123263e((DivPager) div, resolver)) {
                DivVideo divVideoM120537a4 = m120537a(divItemBuilderResult3.getDiv().m124531d(), id, divItemBuilderResult3.getExpressionResolver());
                if (divVideoM120537a4 != null) {
                    return divVideoM120537a4;
                }
            }
            return null;
        }
        if (div instanceof DivTabs) {
            Iterator it2 = ((DivTabs) div).items.iterator();
            while (it2.hasNext()) {
                DivVideo divVideoM120537a5 = m120537a(((DivTabs.Item) it2.next()).com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_DIV java.lang.String.m124531d(), id, resolver);
                if (divVideoM120537a5 != null) {
                    return divVideoM120537a5;
                }
            }
            return null;
        }
        if (div instanceof DivCustom) {
            List list = ((DivCustom) div).items;
            if (list != null) {
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    DivVideo divVideoM120537a6 = m120537a(((Div) it3.next()).m124531d(), id, resolver);
                    if (divVideoM120537a6 != null) {
                        return divVideoM120537a6;
                    }
                }
            }
            return null;
        }
        if (div instanceof DivState) {
            Iterator it4 = ((DivState) div).states.iterator();
            while (it4.hasNext()) {
                Div div2 = ((DivState.State) it4.next()).com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_DIV java.lang.String;
                if (div2 != null && (divBaseM124531d = div2.m124531d()) != null) {
                    DivVideo divVideoM120537a7 = m120537a(divBaseM124531d, id, resolver);
                    if (divVideoM120537a7 != null) {
                        return divVideoM120537a7;
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    private final DivVideo m120538c(DivData divData, String id, ExpressionResolver resolver) {
        Iterator it = divData.states.iterator();
        while (it.hasNext()) {
            DivVideo divVideoM120537a = m120537a(((DivData.State) it.next()).com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_DIV java.lang.String.m124531d(), id, resolver);
            if (divVideoM120537a != null) {
                return divVideoM120537a;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m120539b(Div2View div2View, String divId, String action, ExpressionResolver expressionResolver) {
        DivVideo divVideoM120538c;
        DivPlayerView divPlayerViewM120541b;
        DivPlayer attachedPlayer;
        Intrinsics.m151744j(div2View, "div2View");
        Intrinsics.m151744j(divId, "divId");
        Intrinsics.m151744j(action, "action");
        Intrinsics.m151744j(expressionResolver, "expressionResolver");
        DivData divData = div2View.getDivData();
        if (divData != null && (divVideoM120538c = m120538c(divData, divId, expressionResolver)) != null && (divPlayerViewM120541b = this.videoViewMapper.m120541b(divVideoM120538c)) != null && (attachedPlayer = divPlayerViewM120541b.getAttachedPlayer()) != null) {
            if (Intrinsics.m151739e(action, "start")) {
                attachedPlayer.play();
                return true;
            }
            if (Intrinsics.m151739e(action, CampaignEx.JSON_NATIVE_VIDEO_PAUSE)) {
                attachedPlayer.pause();
                return true;
            }
            KAssert kAssert = KAssert.f135472a;
            if (Assert.m123228q()) {
                Assert.m123222k("No such video action: " + action);
            }
        }
        return false;
    }
}
