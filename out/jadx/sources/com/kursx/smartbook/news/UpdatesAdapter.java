package com.kursx.smartbook.news;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.json.C13832nb;
import com.json.C14170v8;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.RegionManagerImpl;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.routing.Router;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B=\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006*"}, m150671d2 = {"Lcom/kursx/smartbook/news/UpdatesAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/kursx/smartbook/news/UpdateHolder;", "", "Lcom/kursx/smartbook/news/InnovationItem;", "items", "Lcom/kursx/smartbook/news/UpdatesPrefs;", "updatesPrefs", "Lcom/kursx/smartbook/shared/RegionManagerImpl;", "regionManager", "", "autoApply", "Lcom/kursx/smartbook/shared/routing/Router;", "router", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "<init>", "(Ljava/util/List;Lcom/kursx/smartbook/news/UpdatesPrefs;Lcom/kursx/smartbook/shared/RegionManagerImpl;ZLcom/kursx/smartbook/shared/routing/Router;Lcom/kursx/smartbook/prefs/Preferences;)V", "holder", "", C14170v8.h.f104147L, "", "i", "(Lcom/kursx/smartbook/news/UpdateHolder;I)V", "Landroid/view/ViewGroup;", "parent", "viewType", "j", "(Landroid/view/ViewGroup;I)Lcom/kursx/smartbook/news/UpdateHolder;", "getItemCount", "()I", "Ljava/util/List;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/news/UpdatesPrefs;", "l", "Lcom/kursx/smartbook/shared/RegionManagerImpl;", "m", "Z", C13832nb.f102296q, "Lcom/kursx/smartbook/shared/routing/Router;", "o", "Lcom/kursx/smartbook/prefs/Preferences;", "news_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class UpdatesAdapter extends RecyclerView.Adapter<UpdateHolder> {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final List items;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final UpdatesPrefs updatesPrefs;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final RegionManagerImpl regionManager;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final boolean autoApply;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final Router router;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final Preferences prefs;

    public UpdatesAdapter(List items, UpdatesPrefs updatesPrefs, RegionManagerImpl regionManager, boolean z2, Router router, Preferences prefs) {
        Intrinsics.m151744j(items, "items");
        Intrinsics.m151744j(updatesPrefs, "updatesPrefs");
        Intrinsics.m151744j(regionManager, "regionManager");
        Intrinsics.m151744j(router, "router");
        Intrinsics.m151744j(prefs, "prefs");
        this.items = items;
        this.updatesPrefs = updatesPrefs;
        this.regionManager = regionManager;
        this.autoApply = z2;
        this.router = router;
        this.prefs = prefs;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final void m104136k(UpdateHolder updateHolder, UpdatesAdapter updatesAdapter, View view) {
        Integer numM108801v = ViewExtensionsKt.m108801v(updateHolder);
        if (numM108801v != null) {
            int iIntValue = numM108801v.intValue();
            String strM104129d = ((InnovationItem) updatesAdapter.items.get(iIntValue)).m104129d(updatesAdapter.prefs, updateHolder.getRegionManager());
            if (strM104129d != null) {
                Router.DefaultImpls.m108933b(updatesAdapter.router, strM104129d, null, 2, null);
            }
            updatesAdapter.updatesPrefs.m104165c(((InnovationItem) updatesAdapter.items.get(iIntValue)).getUpdate().getValue());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.items.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(UpdateHolder holder, int position) {
        Intrinsics.m151744j(holder, "holder");
        InnovationItem innovationItem = (InnovationItem) this.items.get(position);
        holder.m104133f(innovationItem, this.updatesPrefs, this.prefs);
        if (this.autoApply) {
            this.updatesPrefs.m104165c(innovationItem.getUpdate().getValue());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public UpdateHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.m151744j(parent, "parent");
        final UpdateHolder updateHolder = new UpdateHolder(this.regionManager, parent);
        updateHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.news.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UpdatesAdapter.m104136k(updateHolder, this, view);
            }
        });
        return updateHolder;
    }
}
