package com.kursx.smartbook.sharing;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.server.Sharing;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.sharing.databinding.ItemSharingBinding;
import com.mbridge.msdk.MBridgeConstans;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0018\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m150671d2 = {"Lcom/kursx/smartbook/sharing/SharingHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/ViewGroup;", "parent", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "<init>", "(Landroid/view/ViewGroup;Lcom/kursx/smartbook/prefs/Preferences;)V", "Lcom/kursx/smartbook/sharing/SharingItem;", "item", "Lcom/kursx/smartbook/server/Sharing;", "sharing", "", "f", "(Lcom/kursx/smartbook/sharing/SharingItem;Lcom/kursx/smartbook/server/Sharing;)V", "l", "Lcom/kursx/smartbook/prefs/Preferences;", "g", "()Lcom/kursx/smartbook/prefs/Preferences;", "Lcom/kursx/smartbook/sharing/databinding/ItemSharingBinding;", "m", "Lcom/kursx/smartbook/sharing/databinding/ItemSharingBinding;", "getView", "()Lcom/kursx/smartbook/sharing/databinding/ItemSharingBinding;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "sharing_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class SharingHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final ItemSharingBinding view;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharingHolder(ViewGroup parent, Preferences prefs) {
        super(LayoutInflater.from(parent.getContext()).inflate(R.layout.f118471b, parent, false));
        Intrinsics.m151744j(parent, "parent");
        Intrinsics.m151744j(prefs, "prefs");
        this.prefs = prefs;
        ItemSharingBinding itemSharingBindingM109108a = ItemSharingBinding.m109108a(this.itemView);
        Intrinsics.m151743i(itemSharingBindingM109108a, "bind(...)");
        this.view = itemSharingBindingM109108a;
    }

    /* JADX INFO: renamed from: f */
    public final void m109100f(SharingItem item, Sharing sharing) {
        Intrinsics.m151744j(item, "item");
        Intrinsics.m151744j(sharing, "sharing");
        this.view.f118566d.setText(this.itemView.getContext().getString(item.getNameRes()));
        AppCompatImageView image = this.view.f118564b;
        Intrinsics.m151743i(image, "image");
        ViewExtensionsKt.m108773F(image, Integer.valueOf(item.getImageRes()));
        int count = sharing.getCount() - this.prefs.m104944e(SBKey.SHARING_USED_COUNT.f112720c, 0);
        this.view.f118567e.setMax(item.getMax());
        if (count >= item.getMax()) {
            this.view.f118565c.setText(this.itemView.getContext().getString(com.kursx.smartbook.shared.R.string.f117744f1));
            this.view.f118567e.setProgress(item.getMax());
            return;
        }
        this.view.f118567e.setProgress(count);
        TextView textView = this.view.f118565c;
        String string = this.itemView.getContext().getString(com.kursx.smartbook.shared.R.string.f117815n0);
        Intrinsics.m151743i(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{String.valueOf(count), Integer.valueOf(item.getMax())}, 2));
        Intrinsics.m151743i(str, "format(...)");
        textView.setText(str);
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Preferences getPrefs() {
        return this.prefs;
    }
}
