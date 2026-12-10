package com.afollestad.materialdialogs.internal.list;

import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.recyclerview.widget.RecyclerView;
import com.afollestad.materialdialogs.R;
import com.json.C13832nb;
import com.mbridge.msdk.MBridgeConstans;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0012\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0018\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR$\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006!"}, m150671d2 = {"Lcom/afollestad/materialdialogs/internal/list/SingleChoiceViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "itemView", "Lcom/afollestad/materialdialogs/internal/list/SingleChoiceDialogAdapter;", "adapter", "<init>", "(Landroid/view/View;Lcom/afollestad/materialdialogs/internal/list/SingleChoiceDialogAdapter;)V", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "", "onClick", "(Landroid/view/View;)V", "Landroidx/appcompat/widget/AppCompatRadioButton;", "l", "Landroidx/appcompat/widget/AppCompatRadioButton;", "f", "()Landroidx/appcompat/widget/AppCompatRadioButton;", "controlView", "Landroid/widget/TextView;", "m", "Landroid/widget/TextView;", "g", "()Landroid/widget/TextView;", "titleView", C13832nb.f102296q, "Lcom/afollestad/materialdialogs/internal/list/SingleChoiceDialogAdapter;", "", "value", "isEnabled", "()Z", "h", "(Z)V", "core"}, m150672k = 1, m150673mv = {1, 4, 0})
public final class SingleChoiceViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final AppCompatRadioButton controlView;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final TextView titleView;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final SingleChoiceDialogAdapter adapter;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleChoiceViewHolder(View itemView, SingleChoiceDialogAdapter adapter) {
        super(itemView);
        Intrinsics.m151745k(itemView, "itemView");
        Intrinsics.m151745k(adapter, "adapter");
        this.adapter = adapter;
        itemView.setOnClickListener(this);
        View viewFindViewById = itemView.findViewById(R.id.f50592g);
        Intrinsics.m151740f(viewFindViewById, "itemView.findViewById(R.id.md_control)");
        this.controlView = (AppCompatRadioButton) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.f50595j);
        Intrinsics.m151740f(viewFindViewById2, "itemView.findViewById(R.id.md_title)");
        this.titleView = (TextView) viewFindViewById2;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final AppCompatRadioButton getControlView() {
        return this.controlView;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final TextView getTitleView() {
        return this.titleView;
    }

    /* JADX INFO: renamed from: h */
    public final void m43487h(boolean z2) {
        View itemView = this.itemView;
        Intrinsics.m151740f(itemView, "itemView");
        itemView.setEnabled(z2);
        this.controlView.setEnabled(z2);
        this.titleView.setEnabled(z2);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Intrinsics.m151745k(view, "view");
        if (getAdapterPosition() < 0) {
            return;
        }
        this.adapter.m43481h(getAdapterPosition());
    }
}
