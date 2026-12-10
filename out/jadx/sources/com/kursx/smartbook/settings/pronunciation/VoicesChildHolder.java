package com.kursx.smartbook.settings.pronunciation;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import androidx.annotation.RequiresApi;
import androidx.compose.runtime.internal.StabilityInferred;
import com.kursx.smartbook.settings.R;
import com.thoughtbot.expandablerecyclerview.viewholders.ChildViewHolder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@StabilityInferred
@RequiresApi
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/settings/pronunciation/VoicesChildHolder;", "Lcom/thoughtbot/expandablerecyclerview/viewholders/ChildViewHolder;", "Landroid/view/ViewGroup;", "viewGroup", "<init>", "(Landroid/view/ViewGroup;)V", "Landroid/widget/RadioButton;", "l", "Landroid/widget/RadioButton;", "f", "()Landroid/widget/RadioButton;", "radio", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class VoicesChildHolder extends ChildViewHolder {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final RadioButton radio;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoicesChildHolder(ViewGroup viewGroup) {
        super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.f115410G, viewGroup, false));
        Intrinsics.m151744j(viewGroup, "viewGroup");
        View viewFindViewById = this.itemView.findViewById(R.id.f115385q0);
        Intrinsics.m151743i(viewFindViewById, "findViewById(...)");
        this.radio = (RadioButton) viewFindViewById;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final RadioButton getRadio() {
        return this.radio;
    }
}
