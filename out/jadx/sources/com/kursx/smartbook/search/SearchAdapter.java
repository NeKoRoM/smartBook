package com.kursx.smartbook.search;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.json.C13832nb;
import com.json.C14170v8;
import com.kursx.smartbook.search.SearchAdapter;
import com.kursx.smartbook.shared.extensions.ExtensionsKt;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.preferences.Colors;
import com.kursx.smartbook.shared.preferences.TextPreferences;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B1\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010!R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R&\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010(\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010*\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b)\u0010'R$\u0010/\u001a\u0012\u0012\u0004\u0012\u00020\u00100+j\b\u0012\u0004\u0012\u00020\u0010`,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.¨\u00060"}, m150671d2 = {"Lcom/kursx/smartbook/search/SearchAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/kursx/smartbook/shared/preferences/TextPreferences;", "textPreferences", "Lcom/kursx/smartbook/shared/preferences/Colors;", "colors", "Lkotlin/Function2;", "", "", "", "showChapter", "<init>", "(Lcom/kursx/smartbook/shared/preferences/TextPreferences;Lcom/kursx/smartbook/shared/preferences/Colors;Lkotlin/jvm/functions/Function2;)V", "j", "()V", "Lcom/kursx/smartbook/search/SearchItem;", "searchItem", "i", "(Lcom/kursx/smartbook/search/SearchItem;)V", C14170v8.h.f104147L, "getItemViewType", "(I)I", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "holder", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "getItemCount", "()I", "Lcom/kursx/smartbook/shared/preferences/TextPreferences;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/shared/preferences/Colors;", "l", "Lkotlin/jvm/functions/Function2;", "m", "I", "textItem", C13832nb.f102296q, "chapterItem", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "o", "Ljava/util/ArrayList;", "data", "search_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class SearchAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final TextPreferences textPreferences;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final Colors colors;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final Function2 showChapter;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final int textItem;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final int chapterItem;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final ArrayList data;

    public SearchAdapter(TextPreferences textPreferences, Colors colors, Function2 showChapter) {
        Intrinsics.m151744j(textPreferences, "textPreferences");
        Intrinsics.m151744j(colors, "colors");
        Intrinsics.m151744j(showChapter, "showChapter");
        this.textPreferences = textPreferences;
        this.colors = colors;
        this.showChapter = showChapter;
        this.chapterItem = 1;
        this.data = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final void m105937k(SearchAdapter searchAdapter, SearchTextHolder searchTextHolder, View view) {
        ArrayList arrayList = searchAdapter.data;
        Integer numM108801v = ViewExtensionsKt.m108801v(searchTextHolder);
        if (numM108801v != null) {
            Object obj = arrayList.get(numM108801v.intValue());
            Intrinsics.m151743i(obj, "get(...)");
            SearchItem searchItem = (SearchItem) obj;
            searchAdapter.showChapter.invoke(searchItem.getChapterPath(), Integer.valueOf(searchItem.getPosition()));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.data.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return Intrinsics.m151739e(((SearchItem) this.data.get(position)).getChapterPath(), "") ? this.chapterItem : this.textItem;
    }

    /* JADX INFO: renamed from: i */
    public final void m105938i(SearchItem searchItem) {
        Intrinsics.m151744j(searchItem, "searchItem");
        this.data.add(searchItem);
        ExtensionsKt.m108738j(this);
    }

    /* JADX INFO: renamed from: j */
    public final void m105939j() {
        int size = this.data.size();
        this.data.clear();
        notifyItemRangeRemoved(0, size);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.m151744j(holder, "holder");
        if (holder instanceof SearchTextHolder) {
            Object obj = this.data.get(position);
            Intrinsics.m151743i(obj, "get(...)");
            ((SearchTextHolder) holder).m105979f((SearchItem) obj);
        } else if (holder instanceof SearchChapterHolder) {
            Object obj2 = this.data.get(position);
            Intrinsics.m151743i(obj2, "get(...)");
            ((SearchChapterHolder) holder).m105940f((SearchItem) obj2);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.m151744j(parent, "parent");
        if (viewType == this.textItem) {
            final SearchTextHolder searchTextHolder = new SearchTextHolder(this.textPreferences, this.colors, parent);
            searchTextHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: r0.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SearchAdapter.m105937k(this.f187585b, searchTextHolder, view);
                }
            });
            return searchTextHolder;
        }
        if (viewType == this.chapterItem) {
            return new SearchChapterHolder(this.textPreferences, parent);
        }
        throw new IllegalArgumentException();
    }
}
