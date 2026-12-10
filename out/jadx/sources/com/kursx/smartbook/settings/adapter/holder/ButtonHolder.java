package com.kursx.smartbook.settings.adapter.holder;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableKt;
import androidx.recyclerview.widget.RecyclerView;
import com.kursx.smartbook.settings.R;
import com.kursx.smartbook.settings.adapter.SettingItem;
import com.kursx.smartbook.settings.adapter.holder.ButtonHolder;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m150671d2 = {"Lcom/kursx/smartbook/settings/adapter/holder/ButtonHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/ViewGroup;", "parent", "Lkotlin/Function1;", "", "", "onClick", "onLongClick", "<init>", "(Landroid/view/ViewGroup;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Lcom/kursx/smartbook/settings/adapter/SettingItem$Button;", "item", "j", "(Lcom/kursx/smartbook/settings/adapter/SettingItem$Button;)V", "Landroid/widget/Button;", "l", "Landroid/widget/Button;", "button", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class ButtonHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final Button button;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ButtonHolder(ViewGroup parent, final Function1 onClick, final Function1 onLongClick) {
        super(ViewExtensionsKt.m108794o(parent, R.layout.f115437x));
        Intrinsics.m151744j(parent, "parent");
        Intrinsics.m151744j(onClick, "onClick");
        Intrinsics.m151744j(onLongClick, "onLongClick");
        View view = this.itemView;
        Intrinsics.m151742h(view, "null cannot be cast to non-null type android.widget.Button");
        Button button = (Button) view;
        this.button = button;
        button.setOnClickListener(new View.OnClickListener() { // from class: v0.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ButtonHolder.m106881h(onClick, this, view2);
            }
        });
        button.setOnLongClickListener(new View.OnLongClickListener() { // from class: v0.b
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view2) {
                return ButtonHolder.m106882i(onLongClick, this, view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final void m106881h(Function1 function1, ButtonHolder buttonHolder, View view) {
        Integer numM108801v = ViewExtensionsKt.m108801v(buttonHolder);
        if (numM108801v != null) {
            function1.invoke(numM108801v);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final boolean m106882i(Function1 function1, ButtonHolder buttonHolder, View view) {
        Integer numM108801v = ViewExtensionsKt.m108801v(buttonHolder);
        if (numM108801v == null) {
            return false;
        }
        function1.invoke(numM108801v);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x008a  */
    /* JADX WARN: Code duplicated, block: B:9:0x0050  */
    /* JADX INFO: renamed from: j */
    public final void m106883j(SettingItem.Button item) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        Intrinsics.m151744j(item, "item");
        this.button.setText(item.getNameId());
        Integer drawableSize = item.getDrawableSize();
        if (drawableSize == null) {
            Button button = this.button;
            Integer drawableStart = item.getDrawableStart();
            int iIntValue = drawableStart != null ? drawableStart.intValue() : 0;
            Integer drawableEnd = item.getDrawableEnd();
            button.setCompoundDrawablesWithIntrinsicBounds(iIntValue, 0, drawableEnd != null ? drawableEnd.intValue() : 0, 0);
            return;
        }
        Integer drawableStart2 = item.getDrawableStart();
        if (drawableStart2 != null) {
            Drawable drawable = ContextCompat.getDrawable(this.button.getContext(), drawableStart2.intValue());
            Intrinsics.m151742h(drawable, "null cannot be cast to non-null type android.graphics.drawable.VectorDrawable");
            VectorDrawable vectorDrawable = (VectorDrawable) drawable;
            if (vectorDrawable != null) {
                bitmapDrawable = new BitmapDrawable(ViewExtensionsKt.m108792m(this).getResources(), DrawableKt.m27212b(vectorDrawable, drawableSize.intValue(), drawableSize.intValue(), null, 4, null));
            } else {
                bitmapDrawable = null;
            }
        } else {
            bitmapDrawable = null;
        }
        Integer drawableEnd2 = item.getDrawableEnd();
        if (drawableEnd2 != null) {
            Drawable drawable2 = ContextCompat.getDrawable(this.button.getContext(), drawableEnd2.intValue());
            Intrinsics.m151742h(drawable2, "null cannot be cast to non-null type android.graphics.drawable.VectorDrawable");
            VectorDrawable vectorDrawable2 = (VectorDrawable) drawable2;
            if (vectorDrawable2 != null) {
                bitmapDrawable2 = new BitmapDrawable(ViewExtensionsKt.m108792m(this).getResources(), DrawableKt.m27212b(vectorDrawable2, drawableSize.intValue(), drawableSize.intValue(), null, 4, null));
            } else {
                bitmapDrawable2 = null;
            }
        } else {
            bitmapDrawable2 = null;
        }
        this.button.setCompoundDrawablesWithIntrinsicBounds(bitmapDrawable, (Drawable) null, bitmapDrawable2, (Drawable) null);
    }
}
