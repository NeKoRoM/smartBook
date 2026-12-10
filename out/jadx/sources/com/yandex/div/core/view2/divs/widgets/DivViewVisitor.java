package com.yandex.div.core.view2.divs.widgets;

import android.view.View;
import com.json.C13832nb;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b \u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020*H\u0016¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020-H\u0016¢\u0006\u0004\b.\u0010/J\u0017\u00101\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u000200H\u0016¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u000203H\u0016¢\u0006\u0004\b4\u00105J\u0017\u00107\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u000206H\u0016¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u000209H\u0016¢\u0006\u0004\b:\u0010;J\u0017\u0010=\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020<H\u0016¢\u0006\u0004\b=\u0010>¨\u0006?"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/widgets/DivViewVisitor;", "", "<init>", "()V", "Lcom/yandex/div/core/view2/divs/widgets/DivHolderView;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "", "a", "(Lcom/yandex/div/core/view2/divs/widgets/DivHolderView;)V", "Lcom/yandex/div/core/view2/divs/widgets/DivWrapLayout;", "s", "(Lcom/yandex/div/core/view2/divs/widgets/DivWrapLayout;)V", "Lcom/yandex/div/core/view2/divs/widgets/DivFrameLayout;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/yandex/div/core/view2/divs/widgets/DivFrameLayout;)V", "Lcom/yandex/div/core/view2/divs/widgets/DivGifImageView;", "e", "(Lcom/yandex/div/core/view2/divs/widgets/DivGifImageView;)V", "Lcom/yandex/div/core/view2/divs/widgets/DivGridLayout;", "f", "(Lcom/yandex/div/core/view2/divs/widgets/DivGridLayout;)V", "Lcom/yandex/div/core/view2/divs/widgets/DivImageView;", "g", "(Lcom/yandex/div/core/view2/divs/widgets/DivImageView;)V", "Lcom/yandex/div/core/view2/divs/widgets/DivLinearLayout;", "i", "(Lcom/yandex/div/core/view2/divs/widgets/DivLinearLayout;)V", "Lcom/yandex/div/core/view2/divs/widgets/DivLineHeightTextView;", "h", "(Lcom/yandex/div/core/view2/divs/widgets/DivLineHeightTextView;)V", "Lcom/yandex/div/core/view2/divs/widgets/DivPagerIndicatorView;", "j", "(Lcom/yandex/div/core/view2/divs/widgets/DivPagerIndicatorView;)V", "Lcom/yandex/div/core/view2/divs/widgets/DivPagerView;", CampaignEx.JSON_KEY_AD_K, "(Lcom/yandex/div/core/view2/divs/widgets/DivPagerView;)V", "Lcom/yandex/div/core/view2/divs/widgets/DivRecyclerView;", "l", "(Lcom/yandex/div/core/view2/divs/widgets/DivRecyclerView;)V", "Lcom/yandex/div/core/view2/divs/widgets/DivSeparatorView;", C13832nb.f102296q, "(Lcom/yandex/div/core/view2/divs/widgets/DivSeparatorView;)V", "Lcom/yandex/div/core/view2/divs/widgets/DivStateLayout;", TtmlNode.TAG_P, "(Lcom/yandex/div/core/view2/divs/widgets/DivStateLayout;)V", "Lcom/yandex/div/core/view2/divs/widgets/DivTabsLayout;", CampaignEx.JSON_KEY_AD_Q, "(Lcom/yandex/div/core/view2/divs/widgets/DivTabsLayout;)V", "Lcom/yandex/div/core/view2/divs/widgets/DivSliderView;", "o", "(Lcom/yandex/div/core/view2/divs/widgets/DivSliderView;)V", "Lcom/yandex/div/core/view2/divs/widgets/DivSelectView;", "m", "(Lcom/yandex/div/core/view2/divs/widgets/DivSelectView;)V", "Lcom/yandex/div/core/view2/divs/widgets/DivVideoView;", "r", "(Lcom/yandex/div/core/view2/divs/widgets/DivVideoView;)V", "Lcom/yandex/div/core/view2/divs/widgets/DivCustomWrapper;", "c", "(Lcom/yandex/div/core/view2/divs/widgets/DivCustomWrapper;)V", "Landroid/view/View;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/view/View;)V", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public abstract class DivViewVisitor {
    /* JADX INFO: renamed from: a */
    public void mo122338a(DivHolderView view) {
        Intrinsics.m151744j(view, "view");
    }

    /* JADX INFO: renamed from: b */
    public void mo122339b(View view) {
        Intrinsics.m151744j(view, "view");
    }

    /* JADX INFO: renamed from: c */
    public void mo122340c(DivCustomWrapper view) {
        Intrinsics.m151744j(view, "view");
        mo122338a(view);
    }

    /* JADX INFO: renamed from: d */
    public void m122341d(DivFrameLayout view) {
        Intrinsics.m151744j(view, "view");
        mo122338a(view);
    }

    /* JADX INFO: renamed from: e */
    public void m122342e(DivGifImageView view) {
        Intrinsics.m151744j(view, "view");
        mo122338a(view);
    }

    /* JADX INFO: renamed from: f */
    public void m122343f(DivGridLayout view) {
        Intrinsics.m151744j(view, "view");
        mo122338a(view);
    }

    /* JADX INFO: renamed from: g */
    public void m122344g(DivImageView view) {
        Intrinsics.m151744j(view, "view");
        mo122338a(view);
    }

    /* JADX INFO: renamed from: h */
    public void m122345h(DivLineHeightTextView view) {
        Intrinsics.m151744j(view, "view");
        mo122338a(view);
    }

    /* JADX INFO: renamed from: i */
    public void m122346i(DivLinearLayout view) {
        Intrinsics.m151744j(view, "view");
        mo122338a(view);
    }

    /* JADX INFO: renamed from: j */
    public void m122347j(DivPagerIndicatorView view) {
        Intrinsics.m151744j(view, "view");
        mo122338a(view);
    }

    /* JADX INFO: renamed from: k */
    public void m122348k(DivPagerView view) {
        Intrinsics.m151744j(view, "view");
        mo122338a(view);
    }

    /* JADX INFO: renamed from: l */
    public void m122349l(DivRecyclerView view) {
        Intrinsics.m151744j(view, "view");
        mo122338a(view);
    }

    /* JADX INFO: renamed from: m */
    public void m122350m(DivSelectView view) {
        Intrinsics.m151744j(view, "view");
        mo122338a(view);
    }

    /* JADX INFO: renamed from: n */
    public void m122351n(DivSeparatorView view) {
        Intrinsics.m151744j(view, "view");
        mo122338a(view);
    }

    /* JADX INFO: renamed from: o */
    public void m122352o(DivSliderView view) {
        Intrinsics.m151744j(view, "view");
        mo122338a(view);
    }

    /* JADX INFO: renamed from: p */
    public void m122353p(DivStateLayout view) {
        Intrinsics.m151744j(view, "view");
        mo122338a(view);
    }

    /* JADX INFO: renamed from: q */
    public void m122354q(DivTabsLayout view) {
        Intrinsics.m151744j(view, "view");
        mo122338a(view);
    }

    /* JADX INFO: renamed from: r */
    public void mo122355r(DivVideoView view) {
        Intrinsics.m151744j(view, "view");
        mo122338a(view);
    }

    /* JADX INFO: renamed from: s */
    public void m122356s(DivWrapLayout view) {
        Intrinsics.m151744j(view, "view");
        mo122338a(view);
    }
}
