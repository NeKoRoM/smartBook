package com.kursx.smartbook.translation.google;

import android.content.Context;
import android.net.Uri;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.json.C13832nb;
import com.json.C14170v8;
import com.kursx.smartbook.database.repository.KnownWordsRepository;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.Util;
import com.kursx.smartbook.shared.WordTop;
import com.kursx.smartbook.shared.preferences.Colors;
import com.kursx.smartbook.shared.preferences.TextPreferences;
import com.kursx.smartbook.translation.WordCardManagerButtonController;
import com.kursx.smartbook.translation.adapter.HeaderItem;
import com.kursx.smartbook.translation.adapter.HorizontalItem;
import com.kursx.smartbook.translation.adapter.TranslationHeaderItem;
import com.kursx.smartbook.translation.google.GoogleWordAdapter;
import com.kursx.smartbook.translation.holder.GoogleTranslationHolder;
import com.kursx.smartbook.translation.holder.HorizontalButtonsHolder;
import com.kursx.smartbook.translation.holder.TranslationHeaderHolder;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b%\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u008f\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\u001a\u0010\u001b\u001a\u0016\u0012\u0004\u0012\u00020\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0012\u0004\u0012\u00020\u00150\u0018¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010$\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u0019H\u0016¢\u0006\u0004\b$\u0010%J\u001f\u0010'\u001a\u00020\u00152\u0006\u0010&\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u0019H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0019H\u0016¢\u0006\u0004\b)\u0010*R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u0010\t\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00100R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010;R(\u0010\u001b\u001a\u0016\u0012\u0004\u0012\u00020\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0012\u0004\u0012\u00020\u00150\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010A\u001a\u00020\u00198\u0002X\u0082D¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010C\u001a\u00020\u00198\u0002X\u0082D¢\u0006\u0006\n\u0004\bB\u0010@R\u0014\u0010E\u001a\u00020\u00198\u0002X\u0082D¢\u0006\u0006\n\u0004\bD\u0010@¨\u0006F"}, m150671d2 = {"Lcom/kursx/smartbook/translation/google/GoogleWordAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/kursx/smartbook/prefs/Preferences;", "preferences", "Lcom/kursx/smartbook/database/repository/KnownWordsRepository;", "knownWordsRepository", "Lcom/kursx/smartbook/shared/preferences/TextPreferences;", "sourceTextPreferences", "translationTextPreferences", "Lcom/kursx/smartbook/shared/preferences/Colors;", "colors", "", "", "items", "Ljavax/inject/Provider;", "Lcom/kursx/smartbook/translation/WordCardManagerButtonController;", "wordCardManagerButtonController", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "Lkotlin/Function0;", "", "wordStatisticsCallback", "knownWordsCallback", "Lkotlin/Function2;", "", "Lcom/kursx/smartbook/shared/dto/WordCard;", "callback", "<init>", "(Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/database/repository/KnownWordsRepository;Lcom/kursx/smartbook/shared/preferences/TextPreferences;Lcom/kursx/smartbook/shared/preferences/TextPreferences;Lcom/kursx/smartbook/shared/preferences/Colors;Ljava/util/List;Ljavax/inject/Provider;Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;)V", C14170v8.h.f104147L, "getItemViewType", "(I)I", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "holder", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "getItemCount", "()I", "j", "Lcom/kursx/smartbook/prefs/Preferences;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/database/repository/KnownWordsRepository;", "l", "Lcom/kursx/smartbook/shared/preferences/TextPreferences;", "m", C13832nb.f102296q, "Lcom/kursx/smartbook/shared/preferences/Colors;", "o", "Ljava/util/List;", TtmlNode.TAG_P, "Ljavax/inject/Provider;", CampaignEx.JSON_KEY_AD_Q, "Lkotlinx/coroutines/CoroutineScope;", "r", "Lkotlin/jvm/functions/Function0;", "s", "t", "Lkotlin/jvm/functions/Function2;", "u", "I", "variantType", "v", "translationType", "w", "horizontalType", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class GoogleWordAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final Preferences preferences;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final KnownWordsRepository knownWordsRepository;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final TextPreferences sourceTextPreferences;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final TextPreferences translationTextPreferences;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final Colors colors;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final List items;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final Provider wordCardManagerButtonController;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final CoroutineScope coroutineScope;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final Function0 wordStatisticsCallback;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final Function0 knownWordsCallback;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final Function2 callback;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final int variantType;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private final int translationType;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private final int horizontalType;

    public GoogleWordAdapter(Preferences preferences, KnownWordsRepository knownWordsRepository, TextPreferences textPreferences, TextPreferences textPreferences2, Colors colors, List items, Provider wordCardManagerButtonController, CoroutineScope coroutineScope, Function0 wordStatisticsCallback, Function0 knownWordsCallback, Function2 callback) {
        Intrinsics.m151744j(preferences, "preferences");
        Intrinsics.m151744j(knownWordsRepository, "knownWordsRepository");
        Intrinsics.m151744j(colors, "colors");
        Intrinsics.m151744j(items, "items");
        Intrinsics.m151744j(wordCardManagerButtonController, "wordCardManagerButtonController");
        Intrinsics.m151744j(coroutineScope, "coroutineScope");
        Intrinsics.m151744j(wordStatisticsCallback, "wordStatisticsCallback");
        Intrinsics.m151744j(knownWordsCallback, "knownWordsCallback");
        Intrinsics.m151744j(callback, "callback");
        this.preferences = preferences;
        this.knownWordsRepository = knownWordsRepository;
        this.sourceTextPreferences = textPreferences;
        this.translationTextPreferences = textPreferences2;
        this.colors = colors;
        this.items = items;
        this.wordCardManagerButtonController = wordCardManagerButtonController;
        this.coroutineScope = coroutineScope;
        this.wordStatisticsCallback = wordStatisticsCallback;
        this.knownWordsCallback = knownWordsCallback;
        this.callback = callback;
        this.translationType = 1;
        this.horizontalType = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final Unit m110451i(GoogleWordAdapter googleWordAdapter, ViewGroup viewGroup, int i3) {
        Integer numM108606i;
        Object obj = googleWordAdapter.items.get(i3);
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type com.kursx.smartbook.translation.adapter.HorizontalItem");
        WordTop wordTop = ((HorizontalItem) obj).getWordTop();
        if (wordTop != null && (numM108606i = wordTop.m108606i()) != null) {
            int iIntValue = numM108606i.intValue();
            Util util = Util.f118038a;
            Context context = viewGroup.getContext();
            Intrinsics.m151743i(context, "getContext(...)");
            String string = viewGroup.getContext().getString(iIntValue);
            Intrinsics.m151743i(string, "getString(...)");
            util.m108595j(context, Uri.parse(string));
        }
        return Unit.f175455a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.items.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        if (this.items.get(position) instanceof HorizontalItem) {
            return this.horizontalType;
        }
        return this.items.get(position) instanceof HeaderItem ? this.variantType : this.translationType;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.m151744j(holder, "holder");
        if (holder instanceof TranslationHeaderHolder) {
            Object obj = this.items.get(position);
            Intrinsics.m151742h(obj, "null cannot be cast to non-null type com.kursx.smartbook.translation.adapter.TranslationHeaderItem");
            ((TranslationHeaderHolder) holder).m110522i((TranslationHeaderItem) obj, this.coroutineScope);
        } else if (holder instanceof GoogleTranslationHolder) {
            Object obj2 = this.items.get(position);
            Intrinsics.m151742h(obj2, "null cannot be cast to non-null type com.kursx.smartbook.translation.google.GoogleTranslationItem");
            ((GoogleTranslationHolder) holder).m110505j((GoogleTranslationItem) obj2);
        } else if (holder instanceof HorizontalButtonsHolder) {
            Object obj3 = this.items.get(position);
            Intrinsics.m151742h(obj3, "null cannot be cast to non-null type com.kursx.smartbook.translation.adapter.HorizontalItem");
            ((HorizontalButtonsHolder) holder).m110515m((HorizontalItem) obj3);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(final ViewGroup parent, int viewType) {
        TextPreferences textPreferencesM108910b;
        TextPreferences textPreferencesM108910b2;
        Intrinsics.m151744j(parent, "parent");
        if (viewType == this.variantType) {
            TextPreferences textPreferences = this.sourceTextPreferences;
            TextPreferences textPreferences2 = this.translationTextPreferences;
            Colors colors = this.colors;
            Object obj = this.wordCardManagerButtonController.get();
            Intrinsics.m151743i(obj, "get(...)");
            return new TranslationHeaderHolder(parent, textPreferences, textPreferences2, colors, (WordCardManagerButtonController) obj);
        }
        if (viewType == this.translationType) {
            TextPreferences textPreferences3 = this.translationTextPreferences;
            if (textPreferences3 != null) {
                TextPreferences textPreferences4 = this.sourceTextPreferences;
                textPreferencesM108910b = TextPreferences.m108910b(textPreferences3, null, textPreferences4 != null ? textPreferences4.getColor() : null, null, 5, null);
            } else {
                textPreferencesM108910b = null;
            }
            TextPreferences textPreferences5 = this.sourceTextPreferences;
            if (textPreferences5 != null) {
                TextPreferences textPreferences6 = this.translationTextPreferences;
                textPreferencesM108910b2 = TextPreferences.m108910b(textPreferences5, null, textPreferences6 != null ? textPreferences6.getColor() : null, null, 5, null);
            } else {
                textPreferencesM108910b2 = null;
            }
            return new GoogleTranslationHolder(textPreferencesM108910b, textPreferencesM108910b2, parent, this.colors, this.callback);
        }
        if (viewType != this.horizontalType) {
            throw new IllegalArgumentException("Wrong view type: " + viewType + ". It must be in [0, 1, 2]");
        }
        KnownWordsRepository knownWordsRepository = this.knownWordsRepository;
        Preferences preferences = this.preferences;
        Colors colors2 = this.colors;
        Context context = parent.getContext();
        Intrinsics.m151743i(context, "getContext(...)");
        return new HorizontalButtonsHolder(knownWordsRepository, preferences, new TextPreferences(null, Integer.valueOf(colors2.m108899c(context)), null, 5, null), parent, new Function1() { // from class: e1.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return GoogleWordAdapter.m110451i(this.f162420b, parent, ((Integer) obj2).intValue());
            }
        }, this.wordStatisticsCallback, this.knownWordsCallback);
    }
}
