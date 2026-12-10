package com.kursx.smartbook.news;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.kursx.smartbook.news.databinding.ItemUpdateLinkBinding;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.RegionManagerImpl;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.mbridge.msdk.MBridgeConstans;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m150671d2 = {"Lcom/kursx/smartbook/news/UpdateHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/kursx/smartbook/shared/RegionManagerImpl;", "regionManager", "Landroid/view/ViewGroup;", "parent", "<init>", "(Lcom/kursx/smartbook/shared/RegionManagerImpl;Landroid/view/ViewGroup;)V", "Lcom/kursx/smartbook/news/InnovationItem;", "item", "Lcom/kursx/smartbook/news/UpdatesPrefs;", "updatesPrefs", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "", "f", "(Lcom/kursx/smartbook/news/InnovationItem;Lcom/kursx/smartbook/news/UpdatesPrefs;Lcom/kursx/smartbook/prefs/Preferences;)V", "l", "Lcom/kursx/smartbook/shared/RegionManagerImpl;", "g", "()Lcom/kursx/smartbook/shared/RegionManagerImpl;", "Lcom/kursx/smartbook/news/databinding/ItemUpdateLinkBinding;", "m", "Lcom/kursx/smartbook/news/databinding/ItemUpdateLinkBinding;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "news_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class UpdateHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final RegionManagerImpl regionManager;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final ItemUpdateLinkBinding view;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpdateHolder(RegionManagerImpl regionManager, ViewGroup parent) {
        super(LayoutInflater.from(parent.getContext()).inflate(R.layout.f111328b, parent, false));
        Intrinsics.m151744j(regionManager, "regionManager");
        Intrinsics.m151744j(parent, "parent");
        this.regionManager = regionManager;
        ItemUpdateLinkBinding itemUpdateLinkBindingM104183a = ItemUpdateLinkBinding.m104183a(this.itemView);
        Intrinsics.m151743i(itemUpdateLinkBindingM104183a, "bind(...)");
        this.view = itemUpdateLinkBindingM104183a;
    }

    /* JADX INFO: renamed from: f */
    public final void m104133f(InnovationItem item, UpdatesPrefs updatesPrefs, Preferences prefs) {
        Intrinsics.m151744j(item, "item");
        Intrinsics.m151744j(updatesPrefs, "updatesPrefs");
        Intrinsics.m151744j(prefs, "prefs");
        Context context = this.itemView.getContext();
        this.view.f111511d.setText(context.getString(item.getText()));
        this.view.f111511d.setTextColor(ContextCompat.getColor(context, item.m104128c(updatesPrefs) ? com.kursx.smartbook.res.R.color.f114183H : com.kursx.smartbook.res.R.color.f114182G));
        String strM104129d = item.m104129d(prefs, this.regionManager);
        if (strM104129d == null) {
            AppCompatImageView next = this.view.f111509b;
            Intrinsics.m151743i(next, "next");
            ViewExtensionsKt.m108795p(next);
            AppCompatImageView question = this.view.f111510c;
            Intrinsics.m151743i(question, "question");
            ViewExtensionsKt.m108795p(question);
            return;
        }
        AppCompatImageView next2 = this.view.f111509b;
        Intrinsics.m151743i(next2, "next");
        ViewExtensionsKt.m108797r(next2);
        AppCompatImageView question2 = this.view.f111510c;
        Intrinsics.m151743i(question2, "question");
        ViewExtensionsKt.m108797r(question2);
        if (StringsKt.m157971R(strM104129d, "https://t.me", false, 2, null)) {
            this.view.f111510c.setImageResource(com.kursx.smartbook.res.R.drawable.f114260t);
        } else if (StringsKt.m157971R(strM104129d, "https://youtu", false, 2, null)) {
            this.view.f111510c.setImageResource(com.kursx.smartbook.res.R.drawable.f114239T);
        } else if (StringsKt.m157971R(strM104129d, "https://x.com", false, 2, null)) {
            this.view.f111510c.setImageResource(com.kursx.smartbook.res.R.drawable.f114261u);
        }
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final RegionManagerImpl getRegionManager() {
        return this.regionManager;
    }
}
