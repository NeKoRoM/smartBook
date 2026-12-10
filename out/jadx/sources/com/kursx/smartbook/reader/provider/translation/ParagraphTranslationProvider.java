package com.kursx.smartbook.reader.provider.translation;

import androidx.appcompat.widget.AppCompatImageView;
import com.json.C14170v8;
import com.json.C14330zk;
import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.p211db.repository.RecommendationsRepository;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.reader.binder.ReaderItemBinder;
import com.kursx.smartbook.reader.binder.SbParagraphBinder;
import com.kursx.smartbook.reader.binder.TxtBinder;
import com.kursx.smartbook.reader.item.ParagraphItem;
import com.kursx.smartbook.reader.item.SbParagraphItem;
import com.kursx.smartbook.reader.provider.source.ChapterTextProvider;
import com.kursx.smartbook.server.Server;
import com.kursx.smartbook.server.TranslateInspector;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.NetworkManager;
import com.kursx.smartbook.shared.StringResource;
import com.kursx.smartbook.translation.TranslationManager;
import com.kursx.smartbook.translation.TranslationType;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013JN\u0010\"\u001a\u00020\u00182\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\n\u0010\u001b\u001a\u0006\u0012\u0002\b\u00030\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0096@¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'¨\u0006("}, m150671d2 = {"Lcom/kursx/smartbook/reader/provider/translation/ParagraphTranslationProvider;", "Lcom/kursx/smartbook/reader/provider/translation/ChapterTranslationProvider;", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/server/TranslateInspector;", "translateInspector", "Lcom/kursx/smartbook/server/Server;", C14330zk.f104882a, "Lcom/kursx/smartbook/shared/NetworkManager;", "networkManager", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "remoteConfig", "Lcom/kursx/smartbook/db/repository/RecommendationsRepository;", "recommendationsRepository", "Lcom/kursx/smartbook/translation/TranslationManager;", "translationManager", "Lcom/kursx/smartbook/shared/StringResource;", "stringResource", "<init>", "(Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/server/TranslateInspector;Lcom/kursx/smartbook/server/Server;Lcom/kursx/smartbook/shared/NetworkManager;Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;Lcom/kursx/smartbook/db/repository/RecommendationsRepository;Lcom/kursx/smartbook/translation/TranslationManager;Lcom/kursx/smartbook/shared/StringResource;)V", "Landroidx/appcompat/widget/AppCompatImageView;", "translator", "Lcom/kursx/smartbook/db/table/BookEntity;", "bookEntity", "", "text", "Lcom/kursx/smartbook/reader/provider/source/ChapterTextProvider;", "chapterTextProvider", "", C14170v8.h.f104147L, "Lcom/kursx/smartbook/translation/TranslationType;", "translationType", "Lcom/kursx/smartbook/entities/Direction;", "direction", "c", "(Landroidx/appcompat/widget/AppCompatImageView;Lcom/kursx/smartbook/db/table/BookEntity;Ljava/lang/String;Lcom/kursx/smartbook/reader/provider/source/ChapterTextProvider;ILcom/kursx/smartbook/translation/TranslationType;Lcom/kursx/smartbook/entities/Direction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "i", "Lcom/kursx/smartbook/prefs/Preferences;", "getPrefs", "()Lcom/kursx/smartbook/prefs/Preferences;", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class ParagraphTranslationProvider extends ChapterTranslationProvider {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ParagraphTranslationProvider(Preferences prefs, TranslateInspector translateInspector, Server server, NetworkManager networkManager, FirebaseRemoteConfig remoteConfig, RecommendationsRepository recommendationsRepository, TranslationManager translationManager, StringResource stringResource) {
        super(translateInspector, server, networkManager, remoteConfig, recommendationsRepository, translationManager, stringResource);
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(translateInspector, "translateInspector");
        Intrinsics.m151744j(server, "server");
        Intrinsics.m151744j(networkManager, "networkManager");
        Intrinsics.m151744j(remoteConfig, "remoteConfig");
        Intrinsics.m151744j(recommendationsRepository, "recommendationsRepository");
        Intrinsics.m151744j(translationManager, "translationManager");
        Intrinsics.m151744j(stringResource, "stringResource");
        this.prefs = prefs;
    }

    @Override // com.kursx.smartbook.reader.provider.translation.ChapterTranslationProvider
    /* JADX INFO: renamed from: c */
    public Object mo105866c(AppCompatImageView appCompatImageView, BookEntity bookEntity, String str, ChapterTextProvider chapterTextProvider, int i3, TranslationType translationType, Direction direction, Continuation continuation) {
        String strMo105243b;
        String strMo105242a;
        boolean zM104950k = this.prefs.m104950k(SBKey.ONLINE_TRANSLATOR.f112637c.m104992b(bookEntity.getFilename()), false);
        Object objMo105813d = chapterTextProvider.mo105813d(i3);
        ReaderItemBinder binder = chapterTextProvider.getBinder();
        if (binder instanceof SbParagraphBinder) {
            Intrinsics.m151742h(objMo105813d, "null cannot be cast to non-null type com.kursx.smartbook.reader.item.SbParagraphItem");
            strMo105243b = ((SbParagraphBinder) binder).mo105243b((SbParagraphItem) objMo105813d);
        } else if (binder instanceof TxtBinder) {
            Intrinsics.m151742h(objMo105813d, "null cannot be cast to non-null type com.kursx.smartbook.reader.item.ParagraphItem");
            strMo105243b = ((TxtBinder) binder).mo105243b((ParagraphItem) objMo105813d);
        } else {
            LoggerKt.m108356c(new IllegalArgumentException("Unknown binder in ParagraphTranslationProvider"), null, 2, null);
            strMo105243b = null;
        }
        ReaderItemBinder binder2 = chapterTextProvider.getBinder();
        if (binder2 instanceof SbParagraphBinder) {
            Intrinsics.m151742h(objMo105813d, "null cannot be cast to non-null type com.kursx.smartbook.reader.item.SbParagraphItem");
            strMo105242a = ((SbParagraphBinder) binder2).mo105242a((SbParagraphItem) objMo105813d);
        } else if (binder2 instanceof TxtBinder) {
            Intrinsics.m151742h(objMo105813d, "null cannot be cast to non-null type com.kursx.smartbook.reader.item.ParagraphItem");
            strMo105242a = ((TxtBinder) binder2).mo105242a((ParagraphItem) objMo105813d);
        } else {
            strMo105242a = "";
        }
        return (zM104950k || strMo105243b == null || strMo105243b.length() == 0) ? m105868e(appCompatImageView, strMo105242a, translationType, direction, bookEntity, continuation) : strMo105243b;
    }
}
