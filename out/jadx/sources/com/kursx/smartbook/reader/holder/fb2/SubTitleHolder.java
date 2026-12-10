package com.kursx.smartbook.reader.holder.fb2;

import android.view.ViewGroup;
import com.google.android.gms.ads.RequestConfiguration;
import com.kursx.smartbook.p211db.repository.WordsRepository;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.reader.adapter.ReaderAdapter;
import com.kursx.smartbook.reader.holder.ParagraphConfigurator;
import com.kursx.smartbook.reader.holder.ParagraphsCommonData;
import com.kursx.smartbook.reader.provider.reader_model.ReaderUIState;
import com.kursx.smartbook.reader.provider.source.ChapterTextProvider;
import com.kursx.smartbook.reader.provider.translation.ChapterTranslationProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u0001*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0001\u0017Ba\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, m150671d2 = {"Lcom/kursx/smartbook/reader/holder/fb2/SubTitleHolder;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/kursx/smartbook/reader/holder/fb2/PHolder;", "Landroid/view/ViewGroup;", "parent", "Lcom/kursx/smartbook/reader/adapter/ReaderAdapter;", "adapter", "Lcom/kursx/smartbook/reader/provider/reader_model/ReaderUIState;", "model", "Lcom/kursx/smartbook/reader/provider/source/ChapterTextProvider;", "chapterTextProvider", "Lcom/kursx/smartbook/reader/provider/translation/ChapterTranslationProvider;", "chapterTranslationProvider", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/db/repository/WordsRepository;", "wordSelector", "Lcom/kursx/smartbook/reader/holder/ParagraphsCommonData;", "paragraphsCommonData", "Lcom/kursx/smartbook/reader/holder/ParagraphConfigurator;", "paragraphConfigurator", "<init>", "(Landroid/view/ViewGroup;Lcom/kursx/smartbook/reader/adapter/ReaderAdapter;Lcom/kursx/smartbook/reader/provider/reader_model/ReaderUIState;Lcom/kursx/smartbook/reader/provider/source/ChapterTextProvider;Lcom/kursx/smartbook/reader/provider/translation/ChapterTranslationProvider;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/db/repository/WordsRepository;Lcom/kursx/smartbook/reader/holder/ParagraphsCommonData;Lcom/kursx/smartbook/reader/holder/ParagraphConfigurator;)V", "Companion", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class SubTitleHolder<T> extends PHolder<T> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubTitleHolder(ViewGroup parent, ReaderAdapter adapter, ReaderUIState model, ChapterTextProvider chapterTextProvider, ChapterTranslationProvider chapterTranslationProvider, Preferences prefs, WordsRepository wordSelector, ParagraphsCommonData paragraphsCommonData, ParagraphConfigurator paragraphConfigurator) {
        super(parent, adapter, model, chapterTextProvider, chapterTranslationProvider, prefs, wordSelector, paragraphsCommonData, paragraphConfigurator);
        Intrinsics.m151744j(parent, "parent");
        Intrinsics.m151744j(adapter, "adapter");
        Intrinsics.m151744j(model, "model");
        Intrinsics.m151744j(chapterTextProvider, "chapterTextProvider");
        Intrinsics.m151744j(chapterTranslationProvider, "chapterTranslationProvider");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(wordSelector, "wordSelector");
        Intrinsics.m151744j(paragraphsCommonData, "paragraphsCommonData");
        Intrinsics.m151744j(paragraphConfigurator, "paragraphConfigurator");
        getEn().setTextSize(model.getSettings().m108127j(model.getChapterModel().getSourceLanguage()) * 1.15f);
        getEn().setGravity(1);
    }
}
