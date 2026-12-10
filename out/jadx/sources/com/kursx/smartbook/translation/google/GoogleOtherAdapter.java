package com.kursx.smartbook.translation.google;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.json.C13832nb;
import com.json.C14170v8;
import com.kursx.smartbook.shared.preferences.Colors;
import com.kursx.smartbook.shared.preferences.TextPreferences;
import com.kursx.smartbook.translation.adapter.HeaderItem;
import com.kursx.smartbook.translation.adapter.TranslationHeaderItem;
import com.kursx.smartbook.translation.context.ContextHolder;
import com.kursx.smartbook.translation.context.ContextItem;
import com.kursx.smartbook.translation.google.GoogleOtherAdapter;
import com.kursx.smartbook.translation.holder.WordHeaderHolder;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0017\u001a\u0004\u0018\u00010\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020!0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R \u0010)\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u000f0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010,\u001a\u00020\u00038\u0002X\u0082D¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010.\u001a\u00020\u00038\u0002X\u0082D¢\u0006\u0006\n\u0004\b-\u0010+R\u0014\u00100\u001a\u00020\u00038\u0002X\u0082D¢\u0006\u0006\n\u0004\b/\u0010+¨\u00061"}, m150671d2 = {"Lcom/kursx/smartbook/translation/google/GoogleOtherAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "", C14170v8.h.f104147L, "getItemViewType", "(I)I", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "getItemCount", "()I", "holder", "", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "Lcom/kursx/smartbook/shared/preferences/TextPreferences;", "j", "Lcom/kursx/smartbook/shared/preferences/TextPreferences;", "sourceTextPreferences", CampaignEx.JSON_KEY_AD_K, "translationTextPreferences", "", "l", "Z", "recolor", "Lcom/kursx/smartbook/shared/preferences/Colors;", "m", "Lcom/kursx/smartbook/shared/preferences/Colors;", "colors", "", "", C13832nb.f102296q, "Ljava/util/List;", "items", "Lkotlin/Function1;", "", "o", "Lkotlin/jvm/functions/Function1;", "translateWord", TtmlNode.TAG_P, "I", "parentType", CampaignEx.JSON_KEY_AD_Q, "exampleType", "r", "similarType", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class GoogleOtherAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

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
    private final int exampleType;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final int similarType;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final Unit m110442i(GoogleOtherAdapter googleOtherAdapter, int i3) {
        Function1 function1 = googleOtherAdapter.translateWord;
        Object obj = googleOtherAdapter.items.get(i3);
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type com.kursx.smartbook.translation.google.SynonymItem");
        function1.invoke(((SynonymItem) obj).getSynonym());
        return Unit.f175455a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.items.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        if (this.items.get(position) instanceof HeaderItem) {
            return this.parentType;
        }
        return this.items.get(position) instanceof SynonymItem ? this.similarType : this.exampleType;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.m151744j(holder, "holder");
        if (holder instanceof WordHeaderHolder) {
            Object obj = this.items.get(position);
            Intrinsics.m151742h(obj, "null cannot be cast to non-null type com.kursx.smartbook.translation.adapter.TranslationHeaderItem");
            TranslationHeaderItem translationHeaderItem = (TranslationHeaderItem) obj;
            WordHeaderHolder wordHeaderHolder = (WordHeaderHolder) holder;
            String text = translationHeaderItem.getText();
            String pos = translationHeaderItem.getPos();
            if (pos == null) {
                pos = "";
            }
            wordHeaderHolder.m110525f(text, pos);
            return;
        }
        if (holder instanceof ContextHolder) {
            Object obj2 = this.items.get(position);
            Intrinsics.m151742h(obj2, "null cannot be cast to non-null type com.kursx.smartbook.translation.context.ContextItem");
            ((ContextHolder) holder).m110221f((ContextItem) obj2);
        } else if (holder instanceof SynonymHolder) {
            Object obj3 = this.items.get(position);
            Intrinsics.m151742h(obj3, "null cannot be cast to non-null type com.kursx.smartbook.translation.google.SynonymItem");
            ((SynonymHolder) holder).m110454h((SynonymItem) obj3);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        TextPreferences textPreferencesM108910b;
        Intrinsics.m151744j(parent, "parent");
        if (viewType == this.parentType) {
            return new WordHeaderHolder(parent, this.sourceTextPreferences, this.translationTextPreferences);
        }
        if (viewType == this.exampleType) {
            return new ContextHolder(this.colors, this.recolor, parent);
        }
        if (viewType != this.similarType) {
            throw new IllegalArgumentException("Wrong view type: " + viewType + ". It must be in [0,1,2]");
        }
        TextPreferences textPreferences = this.sourceTextPreferences;
        if (textPreferences != null) {
            Colors colors = this.colors;
            Context context = parent.getContext();
            Intrinsics.m151743i(context, "getContext(...)");
            textPreferencesM108910b = TextPreferences.m108910b(textPreferences, null, Integer.valueOf(colors.m108899c(context)), null, 5, null);
        } else {
            textPreferencesM108910b = null;
        }
        return new SynonymHolder(textPreferencesM108910b, this.colors, parent, new Function1() { // from class: e1.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GoogleOtherAdapter.m110442i(this.f162418b, ((Integer) obj).intValue());
            }
        });
    }
}
