package com.kursx.smartbook.shared.holder;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.kursx.smartbook.shared.DisplayManager;
import com.kursx.smartbook.shared.R;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.view.RecyclerViewHolder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\b\b\u0001\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m150671d2 = {"Lcom/kursx/smartbook/shared/holder/SubTitleHolder;", "Lcom/kursx/smartbook/shared/view/RecyclerViewHolder;", "Landroid/view/ViewGroup;", "parent", "", "horizontalPadding", "<init>", "(Landroid/view/ViewGroup;I)V", "", "title", "", "g", "(Ljava/lang/String;)V", "titleRes", "f", "(I)V", "Landroid/widget/TextView;", "m", "Landroid/widget/TextView;", "textView", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class SubTitleHolder extends RecyclerViewHolder {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final TextView textView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubTitleHolder(ViewGroup parent, int i3) {
        super(parent, R.layout.f117455n);
        Intrinsics.m151744j(parent, "parent");
        View view = this.itemView;
        Intrinsics.m151742h(view, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) view;
        this.textView = textView;
        int iM108240b = DisplayManager.f117298a.m108240b(i3);
        textView.setPadding(iM108240b, textView.getPaddingTop(), iM108240b, textView.getPaddingBottom());
    }

    public /* synthetic */ SubTitleHolder(ViewGroup viewGroup, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(viewGroup, (i4 & 2) != 0 ? 0 : i3);
    }

    /* JADX INFO: renamed from: f */
    public final void m108818f(int titleRes) {
        this.textView.setText(ViewExtensionsKt.m108792m(this).getString(titleRes));
    }

    /* JADX INFO: renamed from: g */
    public final void m108819g(String title) {
        Intrinsics.m151744j(title, "title");
        this.textView.setText(title);
    }
}
