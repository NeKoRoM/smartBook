package com.kursx.smartbook.sharing;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.applovin.sdk.AppLovinEventTypes;
import com.json.C13832nb;
import com.json.C14170v8;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.server.Sharing;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u000e\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B?\u0012\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR$\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001eR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006'"}, m150671d2 = {"Lcom/kursx/smartbook/sharing/SharingAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/kursx/smartbook/sharing/SharingHolder;", "Ljava/util/ArrayList;", "Lcom/kursx/smartbook/sharing/SharingItem;", "Lkotlin/collections/ArrayList;", "list", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/server/Sharing;", "sharing", "Lcom/kursx/smartbook/shared/EncrDataImpl;", "encrData", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "analytics", "<init>", "(Ljava/util/ArrayList;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/server/Sharing;Lcom/kursx/smartbook/shared/EncrDataImpl;Lcom/kursx/smartbook/shared/AnalyticsImpl;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "j", "(Landroid/view/ViewGroup;I)Lcom/kursx/smartbook/sharing/SharingHolder;", "holder", C14170v8.h.f104147L, "", "i", "(Lcom/kursx/smartbook/sharing/SharingHolder;I)V", "getItemCount", "()I", "Ljava/util/ArrayList;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/prefs/Preferences;", "l", "Lcom/kursx/smartbook/server/Sharing;", "m", "Lcom/kursx/smartbook/shared/EncrDataImpl;", C13832nb.f102296q, "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "sharing_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class SharingAdapter extends RecyclerView.Adapter<SharingHolder> {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final ArrayList list;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final Sharing sharing;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final EncrDataImpl encrData;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final AnalyticsImpl analytics;

    public SharingAdapter(ArrayList list, Preferences prefs, Sharing sharing, EncrDataImpl encrData, AnalyticsImpl analytics) {
        Intrinsics.m151744j(list, "list");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(sharing, "sharing");
        Intrinsics.m151744j(encrData, "encrData");
        Intrinsics.m151744j(analytics, "analytics");
        this.list = list;
        this.prefs = prefs;
        this.sharing = sharing;
        this.encrData = encrData;
        this.analytics = analytics;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final void m109047k(SharingHolder sharingHolder, SharingAdapter sharingAdapter, View view) {
        Integer numM108801v = ViewExtensionsKt.m108801v(sharingHolder);
        if (numM108801v != null) {
            int iIntValue = numM108801v.intValue();
            Preferences preferencesM109101g = sharingHolder.getPrefs();
            SBKey.SHARING_USED_COUNT sharing_used_count = SBKey.SHARING_USED_COUNT.f112720c;
            int iM104944e = preferencesM109101g.m104944e(sharing_used_count, 0);
            int count = sharingAdapter.sharing.getCount() - iM104944e;
            Object obj = sharingAdapter.list.get(iIntValue);
            Intrinsics.m151743i(obj, "get(...)");
            SharingItem sharingItem = (SharingItem) obj;
            if (count >= sharingItem.getMax()) {
                sharingAdapter.encrData.m108267w(sharingItem.getCom.applovin.sdk.AppLovinEventTypes.USER_VIEWED_PRODUCT java.lang.String(), true);
                sharingHolder.getPrefs().m104929A(sharing_used_count, iM104944e + sharingItem.getMax());
                sharingAdapter.list.remove(iIntValue);
                sharingAdapter.notifyItemRemoved(iIntValue);
                sharingAdapter.analytics.mo101014a("SHARING", TuplesKt.m150704a(AppLovinEventTypes.USER_VIEWED_PRODUCT, sharingItem.getCom.applovin.sdk.AppLovinEventTypes.USER_VIEWED_PRODUCT java.lang.String().mo108386d()));
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(SharingHolder holder, int position) {
        Intrinsics.m151744j(holder, "holder");
        Object obj = this.list.get(position);
        Intrinsics.m151743i(obj, "get(...)");
        holder.m109100f((SharingItem) obj, this.sharing);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public SharingHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.m151744j(parent, "parent");
        final SharingHolder sharingHolder = new SharingHolder(parent, this.prefs);
        sharingHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.sharing.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SharingAdapter.m109047k(sharingHolder, this, view);
            }
        });
        return sharingHolder;
    }
}
