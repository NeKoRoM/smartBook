package com.kursx.smartbook.translation.google;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.json.C14170v8;
import com.kursx.smartbook.shared.preferences.TextPreferences;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m150671d2 = {"Lcom/kursx/smartbook/translation/google/CategoriesAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/kursx/smartbook/translation/google/CategoryHolder;", "Lcom/kursx/smartbook/shared/preferences/TextPreferences;", "sourceTextPreferences", "", "", "categories", "<init>", "(Lcom/kursx/smartbook/shared/preferences/TextPreferences;Ljava/util/List;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "i", "(Landroid/view/ViewGroup;I)Lcom/kursx/smartbook/translation/google/CategoryHolder;", "getItemCount", "()I", "holder", C14170v8.h.f104147L, "", "h", "(Lcom/kursx/smartbook/translation/google/CategoryHolder;I)V", "j", "Lcom/kursx/smartbook/shared/preferences/TextPreferences;", CampaignEx.JSON_KEY_AD_K, "Ljava/util/List;", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class CategoriesAdapter extends RecyclerView.Adapter<CategoryHolder> {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final TextPreferences sourceTextPreferences;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final List categories;

    public CategoriesAdapter(TextPreferences textPreferences, List categories) {
        Intrinsics.m151744j(categories, "categories");
        this.sourceTextPreferences = textPreferences;
        this.categories = categories;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.categories.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(CategoryHolder holder, int position) {
        Intrinsics.m151744j(holder, "holder");
        holder.m110435f((String) this.categories.get(position));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public CategoryHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.m151744j(parent, "parent");
        return new CategoryHolder(this.sourceTextPreferences, parent);
    }
}
