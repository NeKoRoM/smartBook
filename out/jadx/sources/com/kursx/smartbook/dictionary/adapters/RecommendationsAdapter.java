package com.kursx.smartbook.dictionary.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.json.C14170v8;
import com.kursx.smartbook.dictionary.DictionaryMvpPresenter;
import com.kursx.smartbook.dictionary.DictionaryMvpView;
import com.kursx.smartbook.dictionary.R;
import com.kursx.smartbook.dictionary.RecommendationViewHolder;
import com.kursx.smartbook.p211db.table.RecommendationEntity;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\b\u0007\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006¢\u0006\f\n\u0004\b\f\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R2\u0010 \u001a\u0012\u0012\u0004\u0012\u00020\u00190\u0018j\b\u0012\u0004\u0012\u00020\u0019`\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001b\u0010\u001f¨\u0006!"}, m150671d2 = {"Lcom/kursx/smartbook/dictionary/adapters/RecommendationsAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/kursx/smartbook/dictionary/RecommendationViewHolder;", "Lcom/kursx/smartbook/dictionary/DictionaryMvpPresenter;", "Lcom/kursx/smartbook/dictionary/DictionaryMvpView;", "presenter", "<init>", "(Lcom/kursx/smartbook/dictionary/DictionaryMvpPresenter;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "j", "(Landroid/view/ViewGroup;I)Lcom/kursx/smartbook/dictionary/RecommendationViewHolder;", "getItemCount", "()I", "holder", C14170v8.h.f104147L, "", "i", "(Lcom/kursx/smartbook/dictionary/RecommendationViewHolder;I)V", "Lcom/kursx/smartbook/dictionary/DictionaryMvpPresenter;", "getPresenter", "()Lcom/kursx/smartbook/dictionary/DictionaryMvpPresenter;", "Ljava/util/ArrayList;", "Lcom/kursx/smartbook/db/table/RecommendationEntity;", "Lkotlin/collections/ArrayList;", CampaignEx.JSON_KEY_AD_K, "Ljava/util/ArrayList;", "h", "()Ljava/util/ArrayList;", "(Ljava/util/ArrayList;)V", "words", "dictionary_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class RecommendationsAdapter extends RecyclerView.Adapter<RecommendationViewHolder> {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final DictionaryMvpPresenter presenter;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private ArrayList words;

    public RecommendationsAdapter(DictionaryMvpPresenter presenter) {
        Intrinsics.m151744j(presenter, "presenter");
        this.presenter = presenter;
        this.words = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.words.size();
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final ArrayList getWords() {
        return this.words;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(RecommendationViewHolder holder, int position) {
        Intrinsics.m151744j(holder, "holder");
        holder.m102243j(((RecommendationEntity) this.words.get(position)).getWord(), position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public RecommendationViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.m151744j(parent, "parent");
        DictionaryMvpView dictionaryMvpView = (DictionaryMvpView) this.presenter.mo108887s();
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.f108681d, parent, false);
        Intrinsics.m151743i(viewInflate, "inflate(...)");
        return new RecommendationViewHolder(dictionaryMvpView, viewInflate);
    }

    /* JADX INFO: renamed from: k */
    public final void m102299k(ArrayList arrayList) {
        Intrinsics.m151744j(arrayList, "<set-?>");
        this.words = arrayList;
    }
}
