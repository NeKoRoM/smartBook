package com.kursx.smartbook.translation.holder;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.json.C13832nb;
import com.kursx.smartbook.common.StringExtensions_androidKt;
import com.kursx.smartbook.database.repository.KnownWordsRepository;
import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.WordTop;
import com.kursx.smartbook.shared.extensions.KotlinExtensionsKt;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.preferences.TextPreferences;
import com.kursx.smartbook.shared.preferences.TextPreferencesKt;
import com.kursx.smartbook.translation.R;
import com.kursx.smartbook.translation.adapter.HorizontalItem;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000e\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001dR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\"\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010!R\u0014\u0010$\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010!R\u0014\u0010&\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010!¨\u0006'"}, m150671d2 = {"Lcom/kursx/smartbook/translation/holder/HorizontalButtonsHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/kursx/smartbook/database/repository/KnownWordsRepository;", "knownWordsRepository", "Lcom/kursx/smartbook/prefs/Preferences;", "preferences", "Lcom/kursx/smartbook/shared/preferences/TextPreferences;", "buttonTextPreferences", "Landroid/view/ViewGroup;", "parent", "Lkotlin/Function1;", "", "", "onClickTag", "Lkotlin/Function0;", "onClickCount", "onLongClickKnown", "<init>", "(Lcom/kursx/smartbook/database/repository/KnownWordsRepository;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/shared/preferences/TextPreferences;Landroid/view/ViewGroup;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "", "checked", "o", "(Z)V", "Lcom/kursx/smartbook/translation/adapter/HorizontalItem;", "item", "m", "(Lcom/kursx/smartbook/translation/adapter/HorizontalItem;)V", "l", "Lcom/kursx/smartbook/database/repository/KnownWordsRepository;", "Lcom/kursx/smartbook/prefs/Preferences;", C13832nb.f102296q, "Lkotlin/jvm/functions/Function0;", "Landroid/widget/TextView;", "Landroid/widget/TextView;", "topText", TtmlNode.TAG_P, "count", CampaignEx.JSON_KEY_AD_Q, "learnt", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class HorizontalButtonsHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final KnownWordsRepository knownWordsRepository;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final Preferences preferences;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final Function0 onLongClickKnown;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final TextView topText;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final TextView count;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final TextView learnt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HorizontalButtonsHolder(KnownWordsRepository knownWordsRepository, Preferences preferences, TextPreferences textPreferences, ViewGroup parent, final Function1 onClickTag, final Function0 onClickCount, Function0 onLongClickKnown) {
        super(ViewExtensionsKt.m108794o(parent, R.layout.f119854k));
        Intrinsics.m151744j(knownWordsRepository, "knownWordsRepository");
        Intrinsics.m151744j(preferences, "preferences");
        Intrinsics.m151744j(parent, "parent");
        Intrinsics.m151744j(onClickTag, "onClickTag");
        Intrinsics.m151744j(onClickCount, "onClickCount");
        Intrinsics.m151744j(onLongClickKnown, "onLongClickKnown");
        this.knownWordsRepository = knownWordsRepository;
        this.preferences = preferences;
        this.onLongClickKnown = onLongClickKnown;
        View viewFindViewById = this.itemView.findViewById(R.id.f119811k0);
        Intrinsics.m151743i(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        this.topText = textView;
        View viewFindViewById2 = this.itemView.findViewById(R.id.f119808j);
        Intrinsics.m151743i(viewFindViewById2, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById2;
        this.count = textView2;
        View viewFindViewById3 = this.itemView.findViewById(R.id.f119745C);
        Intrinsics.m151743i(viewFindViewById3, "findViewById(...)");
        TextView textView3 = (TextView) viewFindViewById3;
        this.learnt = textView3;
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.translation.holder.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HorizontalButtonsHolder.m110510j(onClickTag, this, view);
            }
        });
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.translation.holder.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HorizontalButtonsHolder.m110511k(onClickCount, view);
            }
        });
        textView3.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.kursx.smartbook.translation.holder.j
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return HorizontalButtonsHolder.m110512l(this.f120575b, view);
            }
        });
        TextPreferencesKt.m108915a(textView, textPreferences);
        TextPreferencesKt.m108915a(textView2, textPreferences);
        TextPreferencesKt.m108915a(textView3, textPreferences);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final void m110510j(Function1 function1, HorizontalButtonsHolder horizontalButtonsHolder, View view) {
        Integer numM108801v = ViewExtensionsKt.m108801v(horizontalButtonsHolder);
        if (numM108801v != null) {
            function1.invoke(numM108801v);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final void m110511k(Function0 function0, View view) {
        function0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final boolean m110512l(HorizontalButtonsHolder horizontalButtonsHolder, View view) {
        horizontalButtonsHolder.onLongClickKnown.invoke();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final void m110513n(HorizontalButtonsHolder horizontalButtonsHolder, Direction direction, HorizontalItem horizontalItem, View view) {
        boolean zM108754i = KotlinExtensionsKt.m108754i(horizontalButtonsHolder.knownWordsRepository.mo101299k(direction, horizontalItem.getWord()));
        if (zM108754i) {
            horizontalButtonsHolder.knownWordsRepository.mo101300l(horizontalItem.getWord(), direction);
        } else {
            if (horizontalButtonsHolder.knownWordsRepository.mo101297i(direction)) {
                horizontalButtonsHolder.onLongClickKnown.invoke();
            }
            horizontalButtonsHolder.knownWordsRepository.mo101296h(horizontalItem.getWord(), direction);
        }
        horizontalButtonsHolder.m110514o(!zM108754i);
    }

    /* JADX INFO: renamed from: o */
    private final void m110514o(boolean checked) {
        this.learnt.setCompoundDrawablesWithIntrinsicBounds(0, 0, checked ? com.kursx.smartbook.res.R.drawable.f114257q : 0, 0);
    }

    /* JADX INFO: renamed from: m */
    public final void m110515m(final HorizontalItem item) {
        Intrinsics.m151744j(item, "item");
        final Direction direction = new Direction(item.getLanguage(), this.preferences.m104959v());
        WordTop wordTop = item.getWordTop();
        if (wordTop != null) {
            this.topText.setText(wordTop.getTag() + " " + wordTop.getTop());
        }
        Integer bookWordCount = item.getBookWordCount();
        Integer num = null;
        if (bookWordCount != null) {
            if (bookWordCount.intValue() <= 1) {
                bookWordCount = null;
            }
            if (bookWordCount != null) {
                this.count.setText(this.itemView.getContext().getString(com.kursx.smartbook.shared.R.string.f117806m0, Integer.valueOf(bookWordCount.intValue())));
            }
        }
        this.topText.setVisibility(item.getWordTop() != null ? 0 : 8);
        TextView textView = this.count;
        Integer bookWordCount2 = item.getBookWordCount();
        if (bookWordCount2 != null && bookWordCount2.intValue() > 1) {
            num = bookWordCount2;
        }
        textView.setVisibility(num != null ? 0 : 8);
        ViewExtensionsKt.m108795p(this.learnt);
        Boolean boolMo101299k = this.knownWordsRepository.mo101299k(direction, item.getWord());
        if (boolMo101299k != null) {
            boolean zBooleanValue = boolMo101299k.booleanValue();
            if (StringExtensions_androidKt.m101054a(item.getWord())) {
                ViewExtensionsKt.m108797r(this.learnt);
            }
            m110514o(zBooleanValue);
        }
        this.learnt.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.translation.holder.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HorizontalButtonsHolder.m110513n(this.f120569b, direction, item, view);
            }
        });
    }
}
