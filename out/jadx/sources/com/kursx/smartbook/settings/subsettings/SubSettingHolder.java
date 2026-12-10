package com.kursx.smartbook.settings.subsettings;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.recyclerview.widget.RecyclerView;
import com.kursx.smartbook.settings.R;
import com.kursx.smartbook.settings.subsettings.SubSettingHolder;
import com.kursx.smartbook.shared.Animator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes12.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0010\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0016\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m150671d2 = {"Lcom/kursx/smartbook/settings/subsettings/SubSettingHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Landroid/view/ViewGroup;)V", "Lcom/kursx/smartbook/settings/subsettings/SubSettingItem;", "item", "", "g", "(Lcom/kursx/smartbook/settings/subsettings/SubSettingItem;)V", "Landroid/widget/TextView;", "l", "Landroid/widget/TextView;", "getTextView", "()Landroid/widget/TextView;", "textView", "Landroid/widget/ImageView;", "m", "Landroid/widget/ImageView;", "getImage", "()Landroid/widget/ImageView;", "image", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public class SubSettingHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final TextView textView;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final ImageView image;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubSettingHolder(ViewGroup parent) {
        super(LayoutInflater.from(parent.getContext()).inflate(R.layout.f115406C, parent, false));
        Intrinsics.m151744j(parent, "parent");
        View viewFindViewById = this.itemView.findViewById(R.id.f115351d1);
        Intrinsics.m151743i(viewFindViewById, "findViewById(...)");
        this.textView = (TextView) viewFindViewById;
        View viewFindViewById2 = this.itemView.findViewById(R.id.f115317O0);
        Intrinsics.m151743i(viewFindViewById2, "findViewById(...)");
        this.image = (ImageView) viewFindViewById2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final void m107730h(SubSettingHolder subSettingHolder, SubSettingItem subSettingItem, View view) {
        Animator animator = Animator.f117235a;
        Context context = view.getContext();
        Intrinsics.m151743i(context, "getContext(...)");
        Animator.m108170d(animator, context, com.kursx.smartbook.shared.R.anim.f117411c, subSettingHolder.image, null, 8, null);
        subSettingItem.getCallback().invoke();
    }

    /* JADX INFO: renamed from: g */
    public final void m107731g(final SubSettingItem item) {
        Intrinsics.m151744j(item, "item");
        this.textView.setText(item.getName());
        this.itemView.setOnClickListener(new View.OnClickListener() { // from class: x0.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SubSettingHolder.m107730h(this.f195331b, item, view);
            }
        });
    }
}
