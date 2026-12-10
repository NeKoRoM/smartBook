package com.kursx.smartbook.reader.holder;

import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.app.NotificationCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.json.C13832nb;
import com.kursx.smartbook.reader.R;
import com.kursx.smartbook.shared.ReaderText;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0017\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u001c\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010!\u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010$\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u0019\u001a\u0004\b#\u0010\u001bR\u0017\u0010&\u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001e\u001a\u0004\b%\u0010 R\u0017\u0010'\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b#\u0010\u0014\u001a\u0004\b\u0013\u0010\u0016R\u0017\u0010(\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b%\u0010\u0014\u001a\u0004\b\r\u0010\u0016R\u0017\u0010-\u001a\u00020)8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b\u0018\u0010,R\u0017\u0010/\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b.\u0010\u0019\u001a\u0004\b\u0007\u0010\u001bR\u0017\u00102\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b0\u0010\u0019\u001a\u0004\b1\u0010\u001bR\u0017\u00105\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b3\u0010\u0019\u001a\u0004\b4\u0010\u001bR\u0019\u00108\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b6\u0010\u0019\u001a\u0004\b7\u0010\u001bR\u0019\u0010:\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b9\u0010\u0019\u001a\u0004\b\"\u0010\u001b¨\u0006;"}, m150671d2 = {"Lcom/kursx/smartbook/reader/holder/ParagraphLayout;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "<init>", "(Landroid/view/View;)V", "Lcom/kursx/smartbook/shared/ReaderText;", "l", "Lcom/kursx/smartbook/shared/ReaderText;", CampaignEx.JSON_KEY_AD_K, "()Lcom/kursx/smartbook/shared/ReaderText;", "en", "Landroid/widget/TextView;", "m", "Landroid/widget/TextView;", TtmlNode.TAG_P, "()Landroid/widget/TextView;", "ru", "Landroid/widget/ImageView;", C13832nb.f102296q, "Landroid/widget/ImageView;", "g", "()Landroid/widget/ImageView;", "bookmark", "o", "Landroid/view/View;", "h", "()Landroid/view/View;", "bookmarkLine", "Landroidx/appcompat/widget/AppCompatImageView;", "Landroidx/appcompat/widget/AppCompatImageView;", "r", "()Landroidx/appcompat/widget/AppCompatImageView;", "translate", CampaignEx.JSON_KEY_AD_Q, "s", "translateLayout", "t", "translator", "playTranslation", "playSource", "Landroid/widget/ProgressBar;", "u", "Landroid/widget/ProgressBar;", "()Landroid/widget/ProgressBar;", NotificationCompat.CATEGORY_PROGRESS, "v", "line", "w", "j", "divider", "x", "f", "body", "y", "i", "bottomLine", "z", "scrollView", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public class ParagraphLayout extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final ReaderText en;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final TextView ru;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final ImageView bookmark;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final View bookmarkLine;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final AppCompatImageView translate;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final View translateLayout;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final AppCompatImageView translator;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final ImageView playTranslation;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final ImageView playSource;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final ProgressBar progress;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private final View line;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private final View divider;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private final View body;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final View bottomLine;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private final View scrollView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ParagraphLayout(View view) {
        super(view);
        Intrinsics.m151744j(view, "view");
        View viewFindViewById = this.itemView.findViewById(R.id.f112793C);
        Intrinsics.m151743i(viewFindViewById, "findViewById(...)");
        this.en = (ReaderText) viewFindViewById;
        View viewFindViewById2 = this.itemView.findViewById(R.id.f112797G);
        Intrinsics.m151743i(viewFindViewById2, "findViewById(...)");
        this.ru = (TextView) viewFindViewById2;
        View viewFindViewById3 = this.itemView.findViewById(R.id.f112853y);
        Intrinsics.m151743i(viewFindViewById3, "findViewById(...)");
        this.bookmark = (ImageView) viewFindViewById3;
        View viewFindViewById4 = this.itemView.findViewById(R.id.f112854z);
        Intrinsics.m151743i(viewFindViewById4, "findViewById(...)");
        this.bookmarkLine = viewFindViewById4;
        View viewFindViewById5 = this.itemView.findViewById(R.id.f112800J);
        Intrinsics.m151743i(viewFindViewById5, "findViewById(...)");
        this.translate = (AppCompatImageView) viewFindViewById5;
        View viewFindViewById6 = this.itemView.findViewById(R.id.f112801K);
        Intrinsics.m151743i(viewFindViewById6, "findViewById(...)");
        this.translateLayout = viewFindViewById6;
        View viewFindViewById7 = this.itemView.findViewById(R.id.f112798H);
        Intrinsics.m151743i(viewFindViewById7, "findViewById(...)");
        this.translator = (AppCompatImageView) viewFindViewById7;
        View viewFindViewById8 = this.itemView.findViewById(R.id.f112803M);
        Intrinsics.m151743i(viewFindViewById8, "findViewById(...)");
        this.playTranslation = (ImageView) viewFindViewById8;
        View viewFindViewById9 = this.itemView.findViewById(R.id.f112795E);
        Intrinsics.m151743i(viewFindViewById9, "findViewById(...)");
        this.playSource = (ImageView) viewFindViewById9;
        View viewFindViewById10 = this.itemView.findViewById(R.id.f112796F);
        Intrinsics.m151743i(viewFindViewById10, "findViewById(...)");
        this.progress = (ProgressBar) viewFindViewById10;
        View itemView = this.itemView;
        Intrinsics.m151743i(itemView, "itemView");
        this.line = ViewExtensionsKt.m108791l(itemView, R.id.f112794D);
        View itemView2 = this.itemView;
        Intrinsics.m151743i(itemView2, "itemView");
        this.divider = ViewExtensionsKt.m108791l(itemView2, R.id.f112792B);
        View itemView3 = this.itemView;
        Intrinsics.m151743i(itemView3, "itemView");
        this.body = ViewExtensionsKt.m108791l(itemView3, R.id.f112791A);
        this.bottomLine = this.itemView.findViewById(R.id.f112835j);
        this.scrollView = this.itemView.findViewById(R.id.f112828f0);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final View getBody() {
        return this.body;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final ImageView getBookmark() {
        return this.bookmark;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final View getBookmarkLine() {
        return this.bookmarkLine;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final View getBottomLine() {
        return this.bottomLine;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final View getDivider() {
        return this.divider;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final ReaderText getEn() {
        return this.en;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final View getLine() {
        return this.line;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final ImageView getPlaySource() {
        return this.playSource;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final ImageView getPlayTranslation() {
        return this.playTranslation;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final ProgressBar getProgress() {
        return this.progress;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final TextView getRu() {
        return this.ru;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final View getScrollView() {
        return this.scrollView;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final AppCompatImageView getTranslate() {
        return this.translate;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final View getTranslateLayout() {
        return this.translateLayout;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final AppCompatImageView getTranslator() {
        return this.translator;
    }
}
