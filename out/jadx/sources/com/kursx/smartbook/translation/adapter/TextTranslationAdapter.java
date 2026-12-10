package com.kursx.smartbook.translation.adapter;

import android.content.Context;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.json.C13832nb;
import com.json.C14170v8;
import com.kursx.smartbook.common.StringExtensions_androidKt;
import com.kursx.smartbook.database.repository.KnownWordsRepository;
import com.kursx.smartbook.entities.TextTranslator;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.Util;
import com.kursx.smartbook.shared.WordTop;
import com.kursx.smartbook.shared.extensions.StringExtensionsKt;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.preferences.Colors;
import com.kursx.smartbook.shared.preferences.TextPreferences;
import com.kursx.smartbook.shared.preferences.TextPreferencesKt;
import com.kursx.smartbook.translation.TranslatorExtensionsKt;
import com.kursx.smartbook.translation.adapter.TextTranslationAdapter;
import com.kursx.smartbook.translation.holder.AiTextTranslationHolder;
import com.kursx.smartbook.translation.holder.AiTextTranslationHolderFactory;
import com.kursx.smartbook.translation.holder.HorizontalButtonsHolder;
import com.kursx.smartbook.words.count.BookWordsDto;
import com.kursx.smartbook.words.count.WordsCountViewModel;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.HashMap;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b(\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B¥\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0010\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c\u0012\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c\u0012\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u001d0 ¢\u0006\u0004\b\"\u0010#J\u001f\u0010(\u001a\u00020\u00022\u0006\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&H\u0017¢\u0006\u0004\b(\u0010)J\u001f\u0010,\u001a\u00020\u001d2\u0006\u0010*\u001a\u00020\u00022\u0006\u0010+\u001a\u00020&H\u0016¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020&2\u0006\u0010+\u001a\u00020&H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020&H\u0016¢\u0006\u0004\b0\u00101R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010\u0012\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010?R\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010?R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010KR \u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u001d0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u001b\u0010S\u001a\u00020O8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\b4\u0010R¨\u0006T"}, m150671d2 = {"Lcom/kursx/smartbook/translation/adapter/TextTranslationAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/entities/TextTranslator;", "translator", "Lkotlinx/coroutines/flow/Flow;", "Lcom/kursx/smartbook/translation/vm/TranslatorEffect;", "effects", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "Lcom/kursx/smartbook/translation/holder/AiTextTranslationHolderFactory;", "aiTextTranslationHolderFactory", "", "translationVisible", "", "text", "language", "translation", "Lcom/kursx/smartbook/shared/preferences/TextPreferences;", "textPreferences", "Lcom/kursx/smartbook/database/repository/KnownWordsRepository;", "knownWordsRepository", "Lcom/kursx/smartbook/shared/preferences/Colors;", "colors", "Lcom/kursx/smartbook/words/count/WordsCountViewModel;", "wordsCountViewModel", "Lkotlin/Function0;", "", "wordStatisticsCallback", "knownWordsCallback", "Lkotlin/Function1;", "grammar", "<init>", "(Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/entities/TextTranslator;Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/CoroutineScope;Lcom/kursx/smartbook/translation/holder/AiTextTranslationHolderFactory;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/kursx/smartbook/shared/preferences/TextPreferences;Lcom/kursx/smartbook/database/repository/KnownWordsRepository;Lcom/kursx/smartbook/shared/preferences/Colors;Lcom/kursx/smartbook/words/count/WordsCountViewModel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "holder", C14170v8.h.f104147L, "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "getItemViewType", "(I)I", "getItemCount", "()I", "j", "Lcom/kursx/smartbook/prefs/Preferences;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/entities/TextTranslator;", "l", "Lkotlinx/coroutines/flow/Flow;", "m", "Lkotlinx/coroutines/CoroutineScope;", C13832nb.f102296q, "Lcom/kursx/smartbook/translation/holder/AiTextTranslationHolderFactory;", "o", "Z", TtmlNode.TAG_P, "Ljava/lang/String;", CampaignEx.JSON_KEY_AD_Q, "r", "s", "Lcom/kursx/smartbook/shared/preferences/TextPreferences;", "t", "Lcom/kursx/smartbook/database/repository/KnownWordsRepository;", "u", "Lcom/kursx/smartbook/shared/preferences/Colors;", "v", "Lcom/kursx/smartbook/words/count/WordsCountViewModel;", "w", "Lkotlin/jvm/functions/Function0;", "x", "y", "Lkotlin/jvm/functions/Function1;", "Lcom/kursx/smartbook/translation/adapter/HorizontalItem;", "z", "Lkotlin/Lazy;", "()Lcom/kursx/smartbook/translation/adapter/HorizontalItem;", "horizontalItem", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TextTranslationAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final TextTranslator translator;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final Flow effects;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final CoroutineScope coroutineScope;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final AiTextTranslationHolderFactory aiTextTranslationHolderFactory;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final boolean translationVisible;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final String text;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final String language;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final String translation;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final TextPreferences textPreferences;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final KnownWordsRepository knownWordsRepository;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final Colors colors;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private final WordsCountViewModel wordsCountViewModel;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private final Function0 wordStatisticsCallback;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private final Function0 knownWordsCallback;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final Function1 grammar;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private final Lazy horizontalItem;

    public TextTranslationAdapter(Preferences prefs, TextTranslator translator, Flow effects, CoroutineScope coroutineScope, AiTextTranslationHolderFactory aiTextTranslationHolderFactory, boolean z2, String text, String language, String translation, TextPreferences textPreferences, KnownWordsRepository knownWordsRepository, Colors colors, WordsCountViewModel wordsCountViewModel, Function0 wordStatisticsCallback, Function0 knownWordsCallback, Function1 grammar) {
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(translator, "translator");
        Intrinsics.m151744j(effects, "effects");
        Intrinsics.m151744j(coroutineScope, "coroutineScope");
        Intrinsics.m151744j(aiTextTranslationHolderFactory, "aiTextTranslationHolderFactory");
        Intrinsics.m151744j(text, "text");
        Intrinsics.m151744j(language, "language");
        Intrinsics.m151744j(translation, "translation");
        Intrinsics.m151744j(textPreferences, "textPreferences");
        Intrinsics.m151744j(knownWordsRepository, "knownWordsRepository");
        Intrinsics.m151744j(colors, "colors");
        Intrinsics.m151744j(wordsCountViewModel, "wordsCountViewModel");
        Intrinsics.m151744j(wordStatisticsCallback, "wordStatisticsCallback");
        Intrinsics.m151744j(knownWordsCallback, "knownWordsCallback");
        Intrinsics.m151744j(grammar, "grammar");
        this.prefs = prefs;
        this.translator = translator;
        this.effects = effects;
        this.coroutineScope = coroutineScope;
        this.aiTextTranslationHolderFactory = aiTextTranslationHolderFactory;
        this.translationVisible = z2;
        this.text = text;
        this.language = language;
        this.translation = translation;
        this.textPreferences = textPreferences;
        this.knownWordsRepository = knownWordsRepository;
        this.colors = colors;
        this.wordsCountViewModel = wordsCountViewModel;
        this.wordStatisticsCallback = wordStatisticsCallback;
        this.knownWordsCallback = knownWordsCallback;
        this.grammar = grammar;
        this.horizontalItem = LazyKt.m150666b(new Function0() { // from class: b1.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TextTranslationAdapter.m110203l(this.f49669b);
            }
        });
    }

    /* JADX INFO: renamed from: k */
    private final HorizontalItem m110202k() {
        return (HorizontalItem) this.horizontalItem.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final HorizontalItem m110203l(TextTranslationAdapter textTranslationAdapter) {
        Integer num;
        HashMap wordsCount;
        WordTop wordTopM108609c = WordTop.INSTANCE.m108609c(textTranslationAdapter.text, textTranslationAdapter.language);
        BookWordsDto bookWordsDtoM111206o = textTranslationAdapter.wordsCountViewModel.m111206o();
        if (bookWordsDtoM111206o == null || (wordsCount = bookWordsDtoM111206o.getWordsCount()) == null) {
            num = null;
        } else {
            String lowerCase = textTranslationAdapter.text.toLowerCase(Locale.ROOT);
            Intrinsics.m151743i(lowerCase, "toLowerCase(...)");
            num = (Integer) wordsCount.get(lowerCase);
        }
        return new HorizontalItem(textTranslationAdapter.text, textTranslationAdapter.language, wordTopM108609c, num);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final Unit m110204m(TextTranslationAdapter textTranslationAdapter, ViewGroup viewGroup, int i3) {
        Integer numM108606i;
        WordTop wordTop = textTranslationAdapter.m110202k().getWordTop();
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final boolean m110205n(Ref.BooleanRef booleanRef, TextView textView, View view, MotionEvent motionEvent) {
        if (booleanRef.f175962b) {
            return false;
        }
        Util util = Util.f118038a;
        Context context = textView.getContext();
        Intrinsics.m151743i(context, "getContext(...)");
        util.m108588c(context, ViewExtensionsKt.m108775H(textView));
        booleanRef.f175962b = true;
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [boolean, int] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        ?? M101054a = StringExtensions_androidKt.m101054a(this.text);
        int i3 = M101054a;
        if (this.translationVisible) {
            i3 = M101054a + 1;
        }
        return TranslatorExtensionsKt.m110174c(this.translator) ? i3 + 1 : i3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        if (position != 0) {
            if (position != 1) {
                if (position != 2) {
                    throw new IllegalArgumentException("Unknown position: " + position);
                }
            } else if (StringExtensions_androidKt.m101054a(this.text) && this.translationVisible) {
                return 1;
            }
        } else {
            if (StringExtensions_androidKt.m101054a(this.text)) {
                return 0;
            }
            if (this.translationVisible) {
                return 1;
            }
        }
        return 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.m151744j(holder, "holder");
        if (holder instanceof HorizontalButtonsHolder) {
            ((HorizontalButtonsHolder) holder).m110515m(m110202k());
        } else {
            if (holder instanceof AiTextTranslationHolder) {
                ((AiTextTranslationHolder) holder).m110495j(this.text, this.language);
                return;
            }
            View view = holder.itemView;
            Intrinsics.m151742h(view, "null cannot be cast to non-null type android.widget.TextView");
            ((TextView) view).setText(StringExtensionsKt.m108767f(this.translation));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(final ViewGroup parent, int viewType) {
        Intrinsics.m151744j(parent, "parent");
        if (viewType == 0) {
            KnownWordsRepository knownWordsRepository = this.knownWordsRepository;
            Preferences preferences = this.prefs;
            Colors colors = this.colors;
            Context context = parent.getContext();
            Intrinsics.m151743i(context, "getContext(...)");
            return new HorizontalButtonsHolder(knownWordsRepository, preferences, new TextPreferences(null, Integer.valueOf(colors.m108899c(context)), null, 5, null), parent, new Function1() { // from class: b1.c
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return TextTranslationAdapter.m110204m(this.f49665b, parent, ((Integer) obj).intValue());
                }
            }, this.wordStatisticsCallback, this.knownWordsCallback);
        }
        if (viewType == 1) {
            final TextView textView = new TextView(parent.getContext());
            textView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            textView.setTextIsSelectable(true);
            TextPreferencesKt.m108915a(textView, this.textPreferences);
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            textView.setOnTouchListener(new View.OnTouchListener() { // from class: b1.d
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return TextTranslationAdapter.m110205n(booleanRef, textView, view, motionEvent);
                }
            });
            return new RecyclerView.ViewHolder(textView) { // from class: com.kursx.smartbook.translation.adapter.TextTranslationAdapter.onCreateViewHolder.3
            };
        }
        if (viewType != 2) {
            throw new IllegalArgumentException("Unknown viewType: " + viewType);
        }
        AiTextTranslationHolderFactory aiTextTranslationHolderFactory = this.aiTextTranslationHolderFactory;
        CoroutineScope coroutineScope = this.coroutineScope;
        Flow flow = this.effects;
        Function1 function1 = this.grammar;
        TextPreferences textPreferences = this.textPreferences;
        Colors colors2 = this.colors;
        Context context2 = parent.getContext();
        Intrinsics.m151743i(context2, "getContext(...)");
        Integer numValueOf = Integer.valueOf(colors2.m108900d(context2));
        Float size = this.textPreferences.getSize();
        return aiTextTranslationHolderFactory.m110498a(parent, TextPreferences.m108910b(textPreferences, null, numValueOf, size != null ? Float.valueOf(size.floatValue() / 1.8f) : null, 1, null), coroutineScope, flow, function1);
    }
}
