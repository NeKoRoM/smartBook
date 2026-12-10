package com.yandex.div.internal.core;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div2.Div;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0004¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H$¢\u0006\u0004\b\f\u0010\nJ\u001f\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0011\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0014\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0017\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\u00162\u0006\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001a\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\u00192\u0006\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001d\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\u001c2\u0006\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010 \u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\u001f2\u0006\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b \u0010!J\u001f\u0010#\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\"2\u0006\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b#\u0010$J\u001f\u0010&\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020%2\u0006\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b&\u0010'J\u001f\u0010)\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020(2\u0006\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b)\u0010*J\u001f\u0010,\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020+2\u0006\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b,\u0010-J\u001f\u0010/\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020.2\u0006\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b/\u00100J\u001f\u00102\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u0002012\u0006\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b2\u00103J\u001f\u00105\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u0002042\u0006\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b5\u00106J\u001f\u00108\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u0002072\u0006\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b8\u00109J\u001f\u0010;\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020:2\u0006\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b;\u0010<¨\u0006="}, m150671d2 = {"Lcom/yandex/div/internal/core/DivVisitor;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "<init>", "()V", "Lcom/yandex/div2/Div;", TtmlNode.TAG_DIV, "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", "t", "(Lcom/yandex/div2/Div;Lcom/yandex/div/json/expressions/ExpressionResolver;)Ljava/lang/Object;", "data", "a", "Lcom/yandex/div2/Div$Text;", "r", "(Lcom/yandex/div2/Div$Text;Lcom/yandex/div/json/expressions/ExpressionResolver;)Ljava/lang/Object;", "Lcom/yandex/div2/Div$Image;", "i", "(Lcom/yandex/div2/Div$Image;Lcom/yandex/div/json/expressions/ExpressionResolver;)Ljava/lang/Object;", "Lcom/yandex/div2/Div$GifImage;", "g", "(Lcom/yandex/div2/Div$GifImage;Lcom/yandex/div/json/expressions/ExpressionResolver;)Ljava/lang/Object;", "Lcom/yandex/div2/Div$Separator;", C13832nb.f102296q, "(Lcom/yandex/div2/Div$Separator;Lcom/yandex/div/json/expressions/ExpressionResolver;)Ljava/lang/Object;", "Lcom/yandex/div2/Div$Container;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/yandex/div2/Div$Container;Lcom/yandex/div/json/expressions/ExpressionResolver;)Ljava/lang/Object;", "Lcom/yandex/div2/Div$Grid;", "h", "(Lcom/yandex/div2/Div$Grid;Lcom/yandex/div/json/expressions/ExpressionResolver;)Ljava/lang/Object;", "Lcom/yandex/div2/Div$Gallery;", "e", "(Lcom/yandex/div2/Div$Gallery;Lcom/yandex/div/json/expressions/ExpressionResolver;)Ljava/lang/Object;", "Lcom/yandex/div2/Div$Pager;", "l", "(Lcom/yandex/div2/Div$Pager;Lcom/yandex/div/json/expressions/ExpressionResolver;)Ljava/lang/Object;", "Lcom/yandex/div2/Div$Tabs;", CampaignEx.JSON_KEY_AD_Q, "(Lcom/yandex/div2/Div$Tabs;Lcom/yandex/div/json/expressions/ExpressionResolver;)Ljava/lang/Object;", "Lcom/yandex/div2/Div$State;", TtmlNode.TAG_P, "(Lcom/yandex/div2/Div$State;Lcom/yandex/div/json/expressions/ExpressionResolver;)Ljava/lang/Object;", "Lcom/yandex/div2/Div$Custom;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/yandex/div2/Div$Custom;Lcom/yandex/div/json/expressions/ExpressionResolver;)Ljava/lang/Object;", "Lcom/yandex/div2/Div$Indicator;", "j", "(Lcom/yandex/div2/Div$Indicator;Lcom/yandex/div/json/expressions/ExpressionResolver;)Ljava/lang/Object;", "Lcom/yandex/div2/Div$Slider;", "o", "(Lcom/yandex/div2/Div$Slider;Lcom/yandex/div/json/expressions/ExpressionResolver;)Ljava/lang/Object;", "Lcom/yandex/div2/Div$Input;", CampaignEx.JSON_KEY_AD_K, "(Lcom/yandex/div2/Div$Input;Lcom/yandex/div/json/expressions/ExpressionResolver;)Ljava/lang/Object;", "Lcom/yandex/div2/Div$Select;", "m", "(Lcom/yandex/div2/Div$Select;Lcom/yandex/div/json/expressions/ExpressionResolver;)Ljava/lang/Object;", "Lcom/yandex/div2/Div$Video;", "s", "(Lcom/yandex/div2/Div$Video;Lcom/yandex/div/json/expressions/ExpressionResolver;)Ljava/lang/Object;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public abstract class DivVisitor<T> {
    /* JADX INFO: renamed from: a */
    protected abstract Object mo120060a(Div data, ExpressionResolver resolver);

    /* JADX INFO: renamed from: b */
    protected Object mo120061b(Div.Container data, ExpressionResolver resolver) {
        Intrinsics.m151744j(data, "data");
        Intrinsics.m151744j(resolver, "resolver");
        return mo120060a(data, resolver);
    }

    /* JADX INFO: renamed from: d */
    protected Object mo120062d(Div.Custom data, ExpressionResolver resolver) {
        Intrinsics.m151744j(data, "data");
        Intrinsics.m151744j(resolver, "resolver");
        return mo120060a(data, resolver);
    }

    /* JADX INFO: renamed from: e */
    protected Object mo120063e(Div.Gallery data, ExpressionResolver resolver) {
        Intrinsics.m151744j(data, "data");
        Intrinsics.m151744j(resolver, "resolver");
        return mo120060a(data, resolver);
    }

    /* JADX INFO: renamed from: g */
    protected Object mo121072g(Div.GifImage data, ExpressionResolver resolver) {
        Intrinsics.m151744j(data, "data");
        Intrinsics.m151744j(resolver, "resolver");
        return mo120060a(data, resolver);
    }

    /* JADX INFO: renamed from: h */
    protected Object mo120064h(Div.Grid data, ExpressionResolver resolver) {
        Intrinsics.m151744j(data, "data");
        Intrinsics.m151744j(resolver, "resolver");
        return mo120060a(data, resolver);
    }

    /* JADX INFO: renamed from: i */
    protected Object mo121073i(Div.Image data, ExpressionResolver resolver) {
        Intrinsics.m151744j(data, "data");
        Intrinsics.m151744j(resolver, "resolver");
        return mo120060a(data, resolver);
    }

    /* JADX INFO: renamed from: j */
    protected Object m123283j(Div.Indicator data, ExpressionResolver resolver) {
        Intrinsics.m151744j(data, "data");
        Intrinsics.m151744j(resolver, "resolver");
        return mo120060a(data, resolver);
    }

    /* JADX INFO: renamed from: k */
    protected Object m123284k(Div.Input data, ExpressionResolver resolver) {
        Intrinsics.m151744j(data, "data");
        Intrinsics.m151744j(resolver, "resolver");
        return mo120060a(data, resolver);
    }

    /* JADX INFO: renamed from: l */
    protected Object mo120065l(Div.Pager data, ExpressionResolver resolver) {
        Intrinsics.m151744j(data, "data");
        Intrinsics.m151744j(resolver, "resolver");
        return mo120060a(data, resolver);
    }

    /* JADX INFO: renamed from: m */
    protected Object m123285m(Div.Select data, ExpressionResolver resolver) {
        Intrinsics.m151744j(data, "data");
        Intrinsics.m151744j(resolver, "resolver");
        return mo120060a(data, resolver);
    }

    /* JADX INFO: renamed from: n */
    protected Object mo121140n(Div.Separator data, ExpressionResolver resolver) {
        Intrinsics.m151744j(data, "data");
        Intrinsics.m151744j(resolver, "resolver");
        return mo120060a(data, resolver);
    }

    /* JADX INFO: renamed from: o */
    protected Object m123286o(Div.Slider data, ExpressionResolver resolver) {
        Intrinsics.m151744j(data, "data");
        Intrinsics.m151744j(resolver, "resolver");
        return mo120060a(data, resolver);
    }

    /* JADX INFO: renamed from: p */
    protected Object mo120066p(Div.State data, ExpressionResolver resolver) {
        Intrinsics.m151744j(data, "data");
        Intrinsics.m151744j(resolver, "resolver");
        return mo120060a(data, resolver);
    }

    /* JADX INFO: renamed from: q */
    protected Object mo120067q(Div.Tabs data, ExpressionResolver resolver) {
        Intrinsics.m151744j(data, "data");
        Intrinsics.m151744j(resolver, "resolver");
        return mo120060a(data, resolver);
    }

    /* JADX INFO: renamed from: r */
    protected Object mo121074r(Div.Text data, ExpressionResolver resolver) {
        Intrinsics.m151744j(data, "data");
        Intrinsics.m151744j(resolver, "resolver");
        return mo120060a(data, resolver);
    }

    /* JADX INFO: renamed from: s */
    protected Object mo120068s(Div.Video data, ExpressionResolver resolver) {
        Intrinsics.m151744j(data, "data");
        Intrinsics.m151744j(resolver, "resolver");
        return mo120060a(data, resolver);
    }

    /* JADX INFO: renamed from: t */
    protected final Object m123287t(Div div, ExpressionResolver resolver) {
        Intrinsics.m151744j(div, "div");
        Intrinsics.m151744j(resolver, "resolver");
        if (div instanceof Div.Text) {
            return mo121074r((Div.Text) div, resolver);
        }
        if (div instanceof Div.Image) {
            return mo121073i((Div.Image) div, resolver);
        }
        if (div instanceof Div.GifImage) {
            return mo121072g((Div.GifImage) div, resolver);
        }
        if (div instanceof Div.Separator) {
            return mo121140n((Div.Separator) div, resolver);
        }
        if (div instanceof Div.Container) {
            return mo120061b((Div.Container) div, resolver);
        }
        if (div instanceof Div.Grid) {
            return mo120064h((Div.Grid) div, resolver);
        }
        if (div instanceof Div.Gallery) {
            return mo120063e((Div.Gallery) div, resolver);
        }
        if (div instanceof Div.Pager) {
            return mo120065l((Div.Pager) div, resolver);
        }
        if (div instanceof Div.Tabs) {
            return mo120067q((Div.Tabs) div, resolver);
        }
        if (div instanceof Div.State) {
            return mo120066p((Div.State) div, resolver);
        }
        if (div instanceof Div.Custom) {
            return mo120062d((Div.Custom) div, resolver);
        }
        if (div instanceof Div.Indicator) {
            return m123283j((Div.Indicator) div, resolver);
        }
        if (div instanceof Div.Slider) {
            return m123286o((Div.Slider) div, resolver);
        }
        if (div instanceof Div.Input) {
            return m123284k((Div.Input) div, resolver);
        }
        if (div instanceof Div.Select) {
            return m123285m((Div.Select) div, resolver);
        }
        if (div instanceof Div.Video) {
            return mo120068s((Div.Video) div, resolver);
        }
        throw new NoWhenBranchMatchedException();
    }
}
