package com.kursx.smartbook.translation.adapter;

import android.content.Context;
import android.net.Uri;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.json.C14170v8;
import com.kursx.smartbook.common.StringExtensions_androidKt;
import com.kursx.smartbook.database.repository.KnownWordsRepository;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.Util;
import com.kursx.smartbook.shared.WordTop;
import com.kursx.smartbook.shared.preferences.Colors;
import com.kursx.smartbook.shared.preferences.TextPreferences;
import com.kursx.smartbook.translation.adapter.AiTranslationAdapter;
import com.kursx.smartbook.translation.holder.AiContextTranslationHolder;
import com.kursx.smartbook.translation.holder.AiContextTranslationHolderFactory;
import com.kursx.smartbook.translation.holder.HorizontalButtonsHolder;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b2\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BÅ\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u000f\u0012\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0013\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0017\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c\u0012\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f\u0012\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020 0\u001f\u0012\f\u0010#\u001a\b\u0012\u0004\u0012\u00020 0\u001f\u0012\f\u0010$\u001a\b\u0012\u0004\u0012\u00020 0\u001f\u0012\f\u0010%\u001a\b\u0012\u0004\u0012\u00020 0\u001f\u0012\f\u0010&\u001a\b\u0012\u0004\u0012\u00020 0\u001f\u0012\f\u0010'\u001a\b\u0012\u0004\u0012\u00020 0\u001f\u0012\f\u0010(\u001a\b\u0012\u0004\u0012\u00020 0\u001f\u0012\f\u0010)\u001a\b\u0012\u0004\u0012\u00020 0\u001f\u0012\f\u0010*\u001a\b\u0012\u0004\u0012\u00020 0\u001f\u0012\f\u0010+\u001a\b\u0012\u0004\u0012\u00020 0\u001f\u0012\f\u0010,\u001a\b\u0012\u0004\u0012\u00020 0\u001f¢\u0006\u0004\b-\u0010.J\u0017\u00101\u001a\u00020/2\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b1\u00102J\u001f\u00106\u001a\u00020\u00022\u0006\u00104\u001a\u0002032\u0006\u00105\u001a\u00020/H\u0016¢\u0006\u0004\b6\u00107J\u001f\u00109\u001a\u00020 2\u0006\u00108\u001a\u00020\u00022\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020/H\u0016¢\u0006\u0004\b;\u0010<R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010JR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010JR\u001c\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010JR\u0016\u0010\u0016\u001a\u0004\u0018\u00010\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010JR\u0016\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010\u0019\u001a\u0004\u0018\u00010\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010RR\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010YR\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010YR\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010YR\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010YR\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010YR\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010YR\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010YR\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010YR\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010YR\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010YR\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010Y¨\u0006e"}, m150671d2 = {"Lcom/kursx/smartbook/translation/adapter/AiTranslationAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/kursx/smartbook/shared/preferences/Colors;", "colors", "", "isShort", "Lcom/kursx/smartbook/translation/holder/AiContextTranslationHolderFactory;", "aiContextTranslationHolderFactory", "Lcom/kursx/smartbook/prefs/Preferences;", "preferences", "Lcom/kursx/smartbook/translation/adapter/HorizontalItem;", "horizontalItem", "Lcom/kursx/smartbook/database/repository/KnownWordsRepository;", "knownWordsRepository", "", "text", "translation", "translations", "", "transcriptions", "initial", "wordContext", "Lcom/kursx/smartbook/shared/preferences/TextPreferences;", "sourceTextPreferences", "translationTextPreferences", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "Lkotlinx/coroutines/flow/Flow;", "Lcom/kursx/smartbook/translation/vm/TranslatorEffect;", "effects", "Lkotlin/Function0;", "", "wordStatisticsCallback", "knownWordsCallback", "synonyms", "examples", "definitions", "translatedDefinitions", "transcription", "explanation", "initialForm", "grammar", "etymology", "translatedEtymology", "<init>", "(Lcom/kursx/smartbook/shared/preferences/Colors;ZLcom/kursx/smartbook/translation/holder/AiContextTranslationHolderFactory;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/translation/adapter/HorizontalItem;Lcom/kursx/smartbook/database/repository/KnownWordsRepository;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;Ljava/lang/String;Ljava/lang/String;Lcom/kursx/smartbook/shared/preferences/TextPreferences;Lcom/kursx/smartbook/shared/preferences/TextPreferences;Lkotlinx/coroutines/CoroutineScope;Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "", C14170v8.h.f104147L, "getItemViewType", "(I)I", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "holder", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "getItemCount", "()I", "j", "Lcom/kursx/smartbook/shared/preferences/Colors;", CampaignEx.JSON_KEY_AD_K, "Z", "l", "Lcom/kursx/smartbook/translation/holder/AiContextTranslationHolderFactory;", "m", "Lcom/kursx/smartbook/prefs/Preferences;", C13832nb.f102296q, "Lcom/kursx/smartbook/translation/adapter/HorizontalItem;", "o", "Lcom/kursx/smartbook/database/repository/KnownWordsRepository;", TtmlNode.TAG_P, "Ljava/lang/String;", CampaignEx.JSON_KEY_AD_Q, "r", "s", "Ljava/util/Set;", "t", "u", "v", "Lcom/kursx/smartbook/shared/preferences/TextPreferences;", "w", "x", "Lkotlinx/coroutines/CoroutineScope;", "y", "Lkotlinx/coroutines/flow/Flow;", "z", "Lkotlin/jvm/functions/Function0;", "A", "B", "C", "D", "E", "F", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "H", "I", "J", "K", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AiTranslationAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final Function0 knownWordsCallback;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final Function0 synonyms;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private final Function0 examples;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private final Function0 definitions;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private final Function0 translatedDefinitions;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private final Function0 transcription;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private final Function0 explanation;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final Function0 initialForm;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final Function0 grammar;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private final Function0 etymology;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    private final Function0 translatedEtymology;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final Colors colors;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final boolean isShort;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final AiContextTranslationHolderFactory aiContextTranslationHolderFactory;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final Preferences preferences;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final HorizontalItem horizontalItem;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final KnownWordsRepository knownWordsRepository;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final String text;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final String translation;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final String translations;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final Set transcriptions;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final String initial;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final String wordContext;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private final TextPreferences sourceTextPreferences;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private final TextPreferences translationTextPreferences;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private final CoroutineScope coroutineScope;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final Flow effects;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private final Function0 wordStatisticsCallback;

    public AiTranslationAdapter(Colors colors, boolean z2, AiContextTranslationHolderFactory aiContextTranslationHolderFactory, Preferences preferences, HorizontalItem horizontalItem, KnownWordsRepository knownWordsRepository, String text, String translation, String translations, Set set, String str, String str2, TextPreferences textPreferences, TextPreferences textPreferences2, CoroutineScope coroutineScope, Flow effects, Function0 wordStatisticsCallback, Function0 knownWordsCallback, Function0 synonyms, Function0 examples, Function0 definitions, Function0 translatedDefinitions, Function0 transcription, Function0 explanation, Function0 initialForm, Function0 grammar, Function0 etymology, Function0 translatedEtymology) {
        Intrinsics.m151744j(colors, "colors");
        Intrinsics.m151744j(aiContextTranslationHolderFactory, "aiContextTranslationHolderFactory");
        Intrinsics.m151744j(preferences, "preferences");
        Intrinsics.m151744j(horizontalItem, "horizontalItem");
        Intrinsics.m151744j(knownWordsRepository, "knownWordsRepository");
        Intrinsics.m151744j(text, "text");
        Intrinsics.m151744j(translation, "translation");
        Intrinsics.m151744j(translations, "translations");
        Intrinsics.m151744j(coroutineScope, "coroutineScope");
        Intrinsics.m151744j(effects, "effects");
        Intrinsics.m151744j(wordStatisticsCallback, "wordStatisticsCallback");
        Intrinsics.m151744j(knownWordsCallback, "knownWordsCallback");
        Intrinsics.m151744j(synonyms, "synonyms");
        Intrinsics.m151744j(examples, "examples");
        Intrinsics.m151744j(definitions, "definitions");
        Intrinsics.m151744j(translatedDefinitions, "translatedDefinitions");
        Intrinsics.m151744j(transcription, "transcription");
        Intrinsics.m151744j(explanation, "explanation");
        Intrinsics.m151744j(initialForm, "initialForm");
        Intrinsics.m151744j(grammar, "grammar");
        Intrinsics.m151744j(etymology, "etymology");
        Intrinsics.m151744j(translatedEtymology, "translatedEtymology");
        this.colors = colors;
        this.isShort = z2;
        this.aiContextTranslationHolderFactory = aiContextTranslationHolderFactory;
        this.preferences = preferences;
        this.horizontalItem = horizontalItem;
        this.knownWordsRepository = knownWordsRepository;
        this.text = text;
        this.translation = translation;
        this.translations = translations;
        this.transcriptions = set;
        this.initial = str;
        this.wordContext = str2;
        this.sourceTextPreferences = textPreferences;
        this.translationTextPreferences = textPreferences2;
        this.coroutineScope = coroutineScope;
        this.effects = effects;
        this.wordStatisticsCallback = wordStatisticsCallback;
        this.knownWordsCallback = knownWordsCallback;
        this.synonyms = synonyms;
        this.examples = examples;
        this.definitions = definitions;
        this.translatedDefinitions = translatedDefinitions;
        this.transcription = transcription;
        this.explanation = explanation;
        this.initialForm = initialForm;
        this.grammar = grammar;
        this.etymology = etymology;
        this.translatedEtymology = translatedEtymology;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final Unit m110185i(AiTranslationAdapter aiTranslationAdapter, ViewGroup viewGroup, int i3) {
        Integer numM108606i;
        WordTop wordTop = aiTranslationAdapter.horizontalItem.getWordTop();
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
        return StringExtensions_androidKt.m101054a(this.horizontalItem.getWord()) ? 2 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return (position == 0 && StringExtensions_androidKt.m101054a(this.horizontalItem.getWord())) ? 0 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.m151744j(holder, "holder");
        if (holder instanceof AiContextTranslationHolder) {
            ((AiContextTranslationHolder) holder).m110484l(this.text, this.translation, this.translations, this.transcriptions, this.initial, this.wordContext, this.isShort);
        } else if (holder instanceof HorizontalButtonsHolder) {
            ((HorizontalButtonsHolder) holder).m110515m(this.horizontalItem);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(final ViewGroup parent, int viewType) {
        TextPreferences textPreferencesM108910b;
        Integer color;
        Intrinsics.m151744j(parent, "parent");
        if (viewType == 0) {
            KnownWordsRepository knownWordsRepository = this.knownWordsRepository;
            Preferences preferences = this.preferences;
            Colors colors = this.colors;
            Context context = parent.getContext();
            Intrinsics.m151743i(context, "getContext(...)");
            return new HorizontalButtonsHolder(knownWordsRepository, preferences, new TextPreferences(null, Integer.valueOf(colors.m108899c(context)), null, 5, null), parent, new Function1() { // from class: b1.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AiTranslationAdapter.m110185i(this.f49661b, parent, ((Integer) obj).intValue());
                }
            }, this.wordStatisticsCallback, this.knownWordsCallback);
        }
        AiContextTranslationHolderFactory aiContextTranslationHolderFactory = this.aiContextTranslationHolderFactory;
        TextPreferences textPreferences = this.translationTextPreferences;
        if (textPreferences != null) {
            TextPreferences textPreferences2 = this.sourceTextPreferences;
            if (textPreferences2 == null || (color = textPreferences2.getColor()) == null) {
                color = this.translationTextPreferences.getColor();
            }
            textPreferencesM108910b = TextPreferences.m108910b(textPreferences, null, color, null, 5, null);
        } else {
            textPreferencesM108910b = null;
        }
        return aiContextTranslationHolderFactory.m110487a(parent, textPreferencesM108910b, this.translationTextPreferences, this.coroutineScope, this.effects, this.synonyms, this.examples, this.definitions, this.translatedDefinitions, this.transcription, this.explanation, this.initialForm, this.grammar, this.etymology, this.translatedEtymology);
    }
}
