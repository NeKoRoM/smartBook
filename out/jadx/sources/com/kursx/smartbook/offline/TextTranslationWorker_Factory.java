package com.kursx.smartbook.offline;

import android.content.Context;
import androidx.work.WorkerParameters;
import com.kursx.smartbook.database.repository.OfflineTranslationRepository;
import com.kursx.smartbook.database.repository.TextTranslationRepository;
import com.kursx.smartbook.p211db.dao.BookmarksDao;
import com.kursx.smartbook.p211db.dao.BooksDao;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.server.Server;
import com.kursx.smartbook.server.SingleShotTranslator;
import com.kursx.smartbook.server.p220ai.claude.ClaudeTextTranslator;
import com.kursx.smartbook.server.p220ai.gpt.ChatGptTextTranslator;
import com.kursx.smartbook.server.p220ai.open.router.OpenRouterTextTranslator;
import com.kursx.smartbook.server.text.deepl.DeeplTextTranslator;
import com.kursx.smartbook.server.usecase.OfflineTranslationResponseUseCase;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.NetworkManager;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.StringResource;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes13.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class TextTranslationWorker_Factory {

    /* JADX INFO: renamed from: a */
    private final Provider f111820a;

    /* JADX INFO: renamed from: b */
    private final Provider f111821b;

    /* JADX INFO: renamed from: c */
    private final Provider f111822c;

    /* JADX INFO: renamed from: d */
    private final Provider f111823d;

    /* JADX INFO: renamed from: e */
    private final Provider f111824e;

    /* JADX INFO: renamed from: f */
    private final Provider f111825f;

    /* JADX INFO: renamed from: g */
    private final Provider f111826g;

    /* JADX INFO: renamed from: h */
    private final Provider f111827h;

    /* JADX INFO: renamed from: i */
    private final Provider f111828i;

    /* JADX INFO: renamed from: j */
    private final Provider f111829j;

    /* JADX INFO: renamed from: k */
    private final Provider f111830k;

    /* JADX INFO: renamed from: l */
    private final Provider f111831l;

    /* JADX INFO: renamed from: m */
    private final Provider f111832m;

    /* JADX INFO: renamed from: n */
    private final Provider f111833n;

    /* JADX INFO: renamed from: o */
    private final Provider f111834o;

    /* JADX INFO: renamed from: p */
    private final Provider f111835p;

    /* JADX INFO: renamed from: q */
    private final Provider f111836q;

    /* JADX INFO: renamed from: b */
    public static TextTranslationWorker m104443b(Context context, WorkerParameters workerParameters, SingleShotTranslator singleShotTranslator, TextTranslationRepository textTranslationRepository, BookmarksDao bookmarksDao, Preferences preferences, PurchasesChecker purchasesChecker, EncrDataImpl encrDataImpl, NetworkManager networkManager, Server server, OfflineTranslationRepository offlineTranslationRepository, BooksDao booksDao, StringResource stringResource, OfflineTranslationResponseUseCase offlineTranslationResponseUseCase, ChatGptTextTranslator chatGptTextTranslator, DeeplTextTranslator deeplTextTranslator, ClaudeTextTranslator claudeTextTranslator, OpenRouterTextTranslator openRouterTextTranslator, CoroutineScope coroutineScope) {
        return new TextTranslationWorker(context, workerParameters, singleShotTranslator, textTranslationRepository, bookmarksDao, preferences, purchasesChecker, encrDataImpl, networkManager, server, offlineTranslationRepository, booksDao, stringResource, offlineTranslationResponseUseCase, chatGptTextTranslator, deeplTextTranslator, claudeTextTranslator, openRouterTextTranslator, coroutineScope);
    }

    /* JADX INFO: renamed from: a */
    public TextTranslationWorker m104444a(Context context, WorkerParameters workerParameters) {
        return m104443b(context, workerParameters, (SingleShotTranslator) this.f111820a.get(), (TextTranslationRepository) this.f111821b.get(), (BookmarksDao) this.f111822c.get(), (Preferences) this.f111823d.get(), (PurchasesChecker) this.f111824e.get(), (EncrDataImpl) this.f111825f.get(), (NetworkManager) this.f111826g.get(), (Server) this.f111827h.get(), (OfflineTranslationRepository) this.f111828i.get(), (BooksDao) this.f111829j.get(), (StringResource) this.f111830k.get(), (OfflineTranslationResponseUseCase) this.f111831l.get(), (ChatGptTextTranslator) this.f111832m.get(), (DeeplTextTranslator) this.f111833n.get(), (ClaudeTextTranslator) this.f111834o.get(), (OpenRouterTextTranslator) this.f111835p.get(), (CoroutineScope) this.f111836q.get());
    }
}
