package com.kursx.smartbook.files;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.json.C13832nb;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.view.SwipeLayout;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0012\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0018\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u001a\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u0014\u0010\u0017R\u0017\u0010\u001b\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\t\u0010\u0017R\u0017\u0010\u001c\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\n\u001a\u0004\b\u0019\u0010\fR\u0017\u0010\"\u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006#"}, m150671d2 = {"Lcom/kursx/smartbook/files/FileViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/kursx/smartbook/files/FilesMvpView;", "filesView", "Landroid/view/ViewGroup;", "parent", "<init>", "(Lcom/kursx/smartbook/files/FilesMvpView;Landroid/view/ViewGroup;)V", "Landroid/widget/ImageView;", "l", "Landroid/widget/ImageView;", "m", "()Landroid/widget/ImageView;", "delete", "Lcom/kursx/smartbook/shared/view/SwipeLayout;", "Lcom/kursx/smartbook/shared/view/SwipeLayout;", CampaignEx.JSON_KEY_AD_Q, "()Lcom/kursx/smartbook/shared/view/SwipeLayout;", "swipeLayout", "Landroid/widget/TextView;", C13832nb.f102296q, "Landroid/widget/TextView;", TtmlNode.TAG_P, "()Landroid/widget/TextView;", "name", "o", "filesNumber", "changeDate", "image", "Landroid/view/View;", "r", "Landroid/view/View;", "getLayout", "()Landroid/view/View;", TtmlNode.TAG_LAYOUT, "files_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class FileViewHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final ImageView delete;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final SwipeLayout swipeLayout;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final TextView name;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final TextView filesNumber;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final TextView changeDate;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final ImageView image;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final View layout;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileViewHolder(final FilesMvpView filesView, ViewGroup parent) {
        super(LayoutInflater.from(parent.getContext()).inflate(R.layout.f109625b, parent, false));
        Intrinsics.m151744j(filesView, "filesView");
        Intrinsics.m151744j(parent, "parent");
        View viewFindViewById = this.itemView.findViewById(R.id.f109618d);
        Intrinsics.m151743i(viewFindViewById, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById;
        this.delete = imageView;
        View viewFindViewById2 = this.itemView.findViewById(R.id.f109620f);
        Intrinsics.m151743i(viewFindViewById2, "findViewById(...)");
        this.swipeLayout = (SwipeLayout) viewFindViewById2;
        View viewFindViewById3 = this.itemView.findViewById(R.id.f109622h);
        Intrinsics.m151743i(viewFindViewById3, "findViewById(...)");
        this.name = (TextView) viewFindViewById3;
        View viewFindViewById4 = this.itemView.findViewById(R.id.f109616b);
        Intrinsics.m151743i(viewFindViewById4, "findViewById(...)");
        this.filesNumber = (TextView) viewFindViewById4;
        View viewFindViewById5 = this.itemView.findViewById(R.id.f109615a);
        Intrinsics.m151743i(viewFindViewById5, "findViewById(...)");
        this.changeDate = (TextView) viewFindViewById5;
        View viewFindViewById6 = this.itemView.findViewById(R.id.f109617c);
        Intrinsics.m151743i(viewFindViewById6, "findViewById(...)");
        this.image = (ImageView) viewFindViewById6;
        View viewFindViewById7 = this.itemView.findViewById(R.id.f109619e);
        Intrinsics.m151743i(viewFindViewById7, "findViewById(...)");
        this.layout = viewFindViewById7;
        ViewExtensionsKt.m108803x(viewFindViewById7, 0L, new Function1() { // from class: com.kursx.smartbook.files.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FileViewHolder.m102924i(this.f109629b, filesView, (View) obj);
            }
        }, 1, null);
        ViewExtensionsKt.m108803x(imageView, 0L, new Function1() { // from class: com.kursx.smartbook.files.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FileViewHolder.m102925j(this.f109631b, filesView, (View) obj);
            }
        }, 1, null);
        viewFindViewById7.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.kursx.smartbook.files.c
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return FileViewHolder.m102926k(this.f109633b, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final Unit m102924i(FileViewHolder fileViewHolder, FilesMvpView filesMvpView, View it) {
        Intrinsics.m151744j(it, "it");
        Integer numM108801v = ViewExtensionsKt.m108801v(fileViewHolder);
        if (numM108801v == null) {
            return Unit.f175455a;
        }
        filesMvpView.mo102942q(numM108801v.intValue());
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final Unit m102925j(FileViewHolder fileViewHolder, FilesMvpView filesMvpView, View it) {
        Intrinsics.m151744j(it, "it");
        Integer numM108801v = ViewExtensionsKt.m108801v(fileViewHolder);
        if (numM108801v == null) {
            return Unit.f175455a;
        }
        filesMvpView.mo102941p(numM108801v.intValue());
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final boolean m102926k(FileViewHolder fileViewHolder, View view) {
        fileViewHolder.swipeLayout.m109015I(SwipeLayout.DragEdge.Right);
        return true;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final TextView getChangeDate() {
        return this.changeDate;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final ImageView getDelete() {
        return this.delete;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final TextView getFilesNumber() {
        return this.filesNumber;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final ImageView getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final TextView getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final SwipeLayout getSwipeLayout() {
        return this.swipeLayout;
    }
}
