package com.kursx.smartbook.dictionary.adapters;

import android.database.Cursor;
import android.widget.TextView;
import com.kursx.smartbook.dictionary.DictionaryMvpPresenter;
import com.kursx.smartbook.dictionary.WordViewHolder;
import com.kursx.smartbook.export.anki.AnkiCardsDao;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.dto.WordCard;
import com.kursx.smartbook.shared.extensions.StringExtensionsKt;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m150671d2 = {"Lcom/kursx/smartbook/dictionary/adapters/AnkiDictionaryAdapter;", "Lcom/kursx/smartbook/dictionary/adapters/WordCardsAdapter;", "Lcom/kursx/smartbook/dictionary/DictionaryMvpPresenter;", "Lcom/kursx/smartbook/dictionary/DictionaryMvpView;", "presenter", "Lcom/kursx/smartbook/export/anki/AnkiCardsDao;", "ankiCardsDao", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "<init>", "(Lcom/kursx/smartbook/dictionary/DictionaryMvpPresenter;Lcom/kursx/smartbook/export/anki/AnkiCardsDao;Lcom/kursx/smartbook/prefs/Preferences;)V", "", "adapterPos", "Lcom/kursx/smartbook/shared/dto/WordCard;", TtmlNode.TAG_P, "(I)Lcom/kursx/smartbook/shared/dto/WordCard;", "Lcom/kursx/smartbook/dictionary/WordViewHolder;", "holder", "Landroid/database/Cursor;", "cursor", "", CampaignEx.JSON_KEY_AD_Q, "(Lcom/kursx/smartbook/dictionary/WordViewHolder;Landroid/database/Cursor;)V", "o", "Lcom/kursx/smartbook/export/anki/AnkiCardsDao;", "Lcom/kursx/smartbook/prefs/Preferences;", "getPrefs", "()Lcom/kursx/smartbook/prefs/Preferences;", "dictionary_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AnkiDictionaryAdapter extends WordCardsAdapter {

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final AnkiCardsDao ankiCardsDao;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnkiDictionaryAdapter(DictionaryMvpPresenter presenter, AnkiCardsDao ankiCardsDao, Preferences prefs) {
        super(presenter);
        Intrinsics.m151744j(presenter, "presenter");
        Intrinsics.m151744j(ankiCardsDao, "ankiCardsDao");
        Intrinsics.m151744j(prefs, "prefs");
        this.ankiCardsDao = ankiCardsDao;
        this.prefs = prefs;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static final CharSequence m102279t(WordCard.Translation it) {
        Intrinsics.m151744j(it, "it");
        return it.getText();
    }

    @Override // com.kursx.smartbook.dictionary.adapters.WordCardsAdapter
    /* JADX INFO: renamed from: p */
    public WordCard mo102281p(int adapterPos) {
        m102286i().moveToPosition(adapterPos);
        AnkiCardsDao ankiCardsDao = this.ankiCardsDao;
        Cursor cursorM102286i = m102286i();
        Intrinsics.m151743i(cursorM102286i, "getCursor(...)");
        WordCard wordCardM102691f = ankiCardsDao.m102691f(cursorM102286i);
        Intrinsics.m151741g(wordCardM102691f);
        return wordCardM102691f;
    }

    @Override // com.kursx.smartbook.dictionary.adapters.WordCardsAdapter, com.kursx.smartbook.dictionary.adapters.CursorRecyclerViewAdapter
    /* JADX INFO: renamed from: q */
    public void mo102280j(WordViewHolder holder, Cursor cursor) {
        Intrinsics.m151744j(holder, "holder");
        Intrinsics.m151744j(cursor, "cursor");
        super.mo102280j(holder, cursor);
        WordCard wordCardMo102281p = mo102281p(cursor.getPosition());
        holder.getBinding().f108852h.setText(StringExtensionsKt.m108767f(wordCardMo102281p.getText()));
        TextView pos = holder.getBinding().f108848d;
        Intrinsics.m151743i(pos, "pos");
        pos.setVisibility(wordCardMo102281p.getPartOfSpeechIndex() != 0 && wordCardMo102281p.getPartOfSpeechIndex() != 13 ? 0 : 8);
        holder.getBinding().f108848d.setText((wordCardMo102281p.getPartOfSpeechIndex() == 0 || wordCardMo102281p.getPartOfSpeechIndex() == 13) ? "" : StringExtensionsKt.m108767f(wordCardMo102281p.m108683d()));
        holder.getBinding().f108846b.setText(StringExtensionsKt.m108767f(wordCardMo102281p.getLang()));
        holder.getBinding().f108851g.setText(CollectionsKt.m151091E0(wordCardMo102281p.getTranslations(), "\n", null, null, 0, null, new Function1() { // from class: com.kursx.smartbook.dictionary.adapters.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AnkiDictionaryAdapter.m102279t((WordCard.Translation) obj);
            }
        }, 30, null));
    }
}
