package com.kursx.smartbook.translation.google;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.json.C14170v8;
import com.kursx.smartbook.shared.preferences.Colors;
import com.kursx.smartbook.shared.preferences.TextPreferences;
import com.kursx.smartbook.translation.google.GoogleSynonymsAdapter;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B;\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001cR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R \u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006#"}, m150671d2 = {"Lcom/kursx/smartbook/translation/google/GoogleSynonymsAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/kursx/smartbook/translation/google/SynonymHolder;", "Lcom/kursx/smartbook/shared/preferences/TextPreferences;", "textPreferences", "Lcom/kursx/smartbook/shared/preferences/Colors;", "colors", "", "Lcom/kursx/smartbook/translation/google/SynonymItem;", "items", "Lkotlin/Function1;", "", "", "translateWord", "<init>", "(Lcom/kursx/smartbook/shared/preferences/TextPreferences;Lcom/kursx/smartbook/shared/preferences/Colors;Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "j", "(Landroid/view/ViewGroup;I)Lcom/kursx/smartbook/translation/google/SynonymHolder;", "holder", C14170v8.h.f104147L, "i", "(Lcom/kursx/smartbook/translation/google/SynonymHolder;I)V", "getItemCount", "()I", "Lcom/kursx/smartbook/shared/preferences/TextPreferences;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/shared/preferences/Colors;", "l", "Ljava/util/List;", "m", "Lkotlin/jvm/functions/Function1;", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class GoogleSynonymsAdapter extends RecyclerView.Adapter<SynonymHolder> {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final TextPreferences textPreferences;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final Colors colors;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final List items;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final Function1 translateWord;

    public GoogleSynonymsAdapter(TextPreferences textPreferences, Colors colors, List items, Function1 translateWord) {
        Intrinsics.m151744j(colors, "colors");
        Intrinsics.m151744j(items, "items");
        Intrinsics.m151744j(translateWord, "translateWord");
        this.textPreferences = textPreferences;
        this.colors = colors;
        this.items = items;
        this.translateWord = translateWord;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final Unit m110444k(GoogleSynonymsAdapter googleSynonymsAdapter, int i3) {
        googleSynonymsAdapter.translateWord.invoke(((SynonymItem) googleSynonymsAdapter.items.get(i3)).getSynonym());
        return Unit.f175455a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.items.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(SynonymHolder holder, int position) {
        Intrinsics.m151744j(holder, "holder");
        holder.m110454h((SynonymItem) this.items.get(position));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public SynonymHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.m151744j(parent, "parent");
        return new SynonymHolder(this.textPreferences, this.colors, parent, new Function1() { // from class: e1.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GoogleSynonymsAdapter.m110444k(this.f162419b, ((Integer) obj).intValue());
            }
        });
    }
}
