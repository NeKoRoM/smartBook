package com.kursx.smartbook.translation.google;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.json.C13832nb;
import com.json.C14170v8;
import com.kursx.smartbook.shared.preferences.Colors;
import com.kursx.smartbook.shared.preferences.TextPreferences;
import com.kursx.smartbook.translation.adapter.HeaderItem;
import com.kursx.smartbook.translation.adapter.TranslationHeaderItem;
import com.kursx.smartbook.translation.holder.WordHeaderHolder;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001a\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BM\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001f\u0010 R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\"R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R \u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010.\u001a\u00020\u00138\u0002X\u0082D¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u00100\u001a\u00020\u00138\u0002X\u0082D¢\u0006\u0006\n\u0004\b/\u0010-¨\u00061"}, m150671d2 = {"Lcom/kursx/smartbook/translation/google/GoogleDefinitionsAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/kursx/smartbook/shared/preferences/TextPreferences;", "sourceTextPreferences", "translationTextPreferences", "", "recolor", "Lcom/kursx/smartbook/shared/preferences/Colors;", "colors", "", "", "items", "Lkotlin/Function1;", "", "", "translateWord", "<init>", "(Lcom/kursx/smartbook/shared/preferences/TextPreferences;Lcom/kursx/smartbook/shared/preferences/TextPreferences;ZLcom/kursx/smartbook/shared/preferences/Colors;Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "", C14170v8.h.f104147L, "getItemViewType", "(I)I", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "holder", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "getItemCount", "()I", "j", "Lcom/kursx/smartbook/shared/preferences/TextPreferences;", CampaignEx.JSON_KEY_AD_K, "l", "Z", "m", "Lcom/kursx/smartbook/shared/preferences/Colors;", C13832nb.f102296q, "Ljava/util/List;", "o", "Lkotlin/jvm/functions/Function1;", TtmlNode.TAG_P, "I", "parentType", CampaignEx.JSON_KEY_AD_Q, "childType", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class GoogleDefinitionsAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final TextPreferences sourceTextPreferences;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final TextPreferences translationTextPreferences;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final boolean recolor;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final Colors colors;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final List items;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final Function1 translateWord;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final int parentType;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final int childType;

    public GoogleDefinitionsAdapter(TextPreferences textPreferences, TextPreferences textPreferences2, boolean z2, Colors colors, List items, Function1 translateWord) {
        Intrinsics.m151744j(colors, "colors");
        Intrinsics.m151744j(items, "items");
        Intrinsics.m151744j(translateWord, "translateWord");
        this.sourceTextPreferences = textPreferences;
        this.translationTextPreferences = textPreferences2;
        this.recolor = z2;
        this.colors = colors;
        this.items = items;
        this.translateWord = translateWord;
        this.childType = 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.items.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return this.items.get(position) instanceof HeaderItem ? this.parentType : this.childType;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.m151744j(holder, "holder");
        if (!(holder instanceof WordHeaderHolder)) {
            if (holder instanceof GoogleDefinitionHolder) {
                Object obj = this.items.get(position);
                Intrinsics.m151742h(obj, "null cannot be cast to non-null type com.kursx.smartbook.translation.google.GoogleDefinitionItem");
                ((GoogleDefinitionHolder) holder).m110439g((GoogleDefinitionItem) obj);
                return;
            }
            return;
        }
        Object obj2 = this.items.get(position);
        Intrinsics.m151742h(obj2, "null cannot be cast to non-null type com.kursx.smartbook.translation.adapter.TranslationHeaderItem");
        TranslationHeaderItem translationHeaderItem = (TranslationHeaderItem) obj2;
        WordHeaderHolder wordHeaderHolder = (WordHeaderHolder) holder;
        String strM110215f = translationHeaderItem.getText();
        String strM110214e = translationHeaderItem.getPos();
        if (strM110214e == null) {
            strM110214e = "";
        }
        wordHeaderHolder.m110525f(strM110215f, strM110214e);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.m151744j(parent, "parent");
        if (viewType == this.parentType) {
            return new WordHeaderHolder(parent, this.sourceTextPreferences, this.translationTextPreferences);
        }
        if (viewType == this.childType) {
            return new GoogleDefinitionHolder(this.sourceTextPreferences, this.translationTextPreferences, this.colors, parent, this.translateWord);
        }
        throw new IllegalArgumentException("Wrong view type: " + viewType + ". It must be in [0,1]");
    }
}
