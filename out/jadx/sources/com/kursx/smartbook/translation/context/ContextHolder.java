package com.kursx.smartbook.translation.context;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.json.C13832nb;
import com.kursx.smartbook.shared.extensions.StringExtensionsKt;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.preferences.Colors;
import com.kursx.smartbook.translation.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0018\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u001b\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\u0017¨\u0006\u001c"}, m150671d2 = {"Lcom/kursx/smartbook/translation/context/ContextHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/kursx/smartbook/shared/preferences/Colors;", "colors", "", "recolor", "Landroid/view/ViewGroup;", "parent", "<init>", "(Lcom/kursx/smartbook/shared/preferences/Colors;ZLandroid/view/ViewGroup;)V", "Lcom/kursx/smartbook/translation/context/ContextItem;", "contextItem", "", "f", "(Lcom/kursx/smartbook/translation/context/ContextItem;)V", "l", "Lcom/kursx/smartbook/shared/preferences/Colors;", "getColors", "()Lcom/kursx/smartbook/shared/preferences/Colors;", "Landroid/widget/TextView;", "m", "Landroid/widget/TextView;", "g", "()Landroid/widget/TextView;", "source", C13832nb.f102296q, "h", "target", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ContextHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final Colors colors;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final TextView source;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final TextView target;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContextHolder(Colors colors, boolean z2, ViewGroup parent) {
        super(LayoutInflater.from(parent.getContext()).inflate(R.layout.f119851h, parent, false));
        Intrinsics.m151744j(colors, "colors");
        Intrinsics.m151744j(parent, "parent");
        this.colors = colors;
        View viewFindViewById = this.itemView.findViewById(R.id.f119777S);
        Intrinsics.m151743i(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        this.source = textView;
        View viewFindViewById2 = this.itemView.findViewById(R.id.f119779T);
        Intrinsics.m151743i(viewFindViewById2, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById2;
        this.target = textView2;
        if (z2) {
            textView.setTextColor(colors.m108900d(ViewExtensionsKt.m108792m(this)));
            textView2.setTextColor(colors.m108905j(ViewExtensionsKt.m108792m(this)));
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m110221f(ContextItem contextItem) {
        Intrinsics.m151744j(contextItem, "contextItem");
        this.source.setText(StringExtensionsKt.m108767f(contextItem.getSource()));
        this.target.setText(StringExtensionsKt.m108767f(contextItem.getTarget()));
        this.target.setVisibility(contextItem.getTarget().length() > 0 ? 0 : 8);
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final TextView getSource() {
        return this.source;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final TextView getTarget() {
        return this.target;
    }
}
