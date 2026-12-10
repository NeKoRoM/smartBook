package com.kursx.smartbook.offline;

import android.content.Context;
import androidx.work.WorkerParameters;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.database.repository.NotTranslatableRepository;
import com.kursx.smartbook.database.repository.OfflineTranslationRepository;
import com.kursx.smartbook.p211db.DatabaseHelper;
import com.kursx.smartbook.p211db.dao.BooksDao;
import com.kursx.smartbook.server.Server;
import com.kursx.smartbook.server.google.GoogleWordTranslator;
import com.kursx.smartbook.server.reverso.ReversoTranslator;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.StringResource;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.serialization.json.Json;

/* JADX INFO: loaded from: classes.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class WordTranslationWorker_Factory {

    /* JADX INFO: renamed from: a */
    private final Provider f111885a;

    /* JADX INFO: renamed from: b */
    private final Provider f111886b;

    /* JADX INFO: renamed from: c */
    private final Provider f111887c;

    /* JADX INFO: renamed from: d */
    private final Provider f111888d;

    /* JADX INFO: renamed from: e */
    private final Provider f111889e;

    /* JADX INFO: renamed from: f */
    private final Provider f111890f;

    /* JADX INFO: renamed from: g */
    private final Provider f111891g;

    /* JADX INFO: renamed from: h */
    private final Provider f111892h;

    /* JADX INFO: renamed from: i */
    private final Provider f111893i;

    /* JADX INFO: renamed from: j */
    private final Provider f111894j;

    /* JADX INFO: renamed from: k */
    private final Provider f111895k;

    /* JADX INFO: renamed from: l */
    private final Provider f111896l;

    /* JADX INFO: renamed from: b */
    public static WordTranslationWorker m104487b(Context context, WorkerParameters workerParameters, Server server, OfflineTranslationRepository offlineTranslationRepository, BooksDao booksDao, StringResource stringResource, FirebaseRemoteConfig firebaseRemoteConfig, NotTranslatableRepository notTranslatableRepository, GoogleWordTranslator googleWordTranslator, ReversoTranslator reversoTranslator, CoroutineScope coroutineScope, FilesManager filesManager, DatabaseHelper databaseHelper, Json json) {
        return new WordTranslationWorker(context, workerParameters, server, offlineTranslationRepository, booksDao, stringResource, firebaseRemoteConfig, notTranslatableRepository, googleWordTranslator, reversoTranslator, coroutineScope, filesManager, databaseHelper, json);
    }

    /* JADX INFO: renamed from: a */
    public WordTranslationWorker m104488a(Context context, WorkerParameters workerParameters) {
        return m104487b(context, workerParameters, (Server) this.f111885a.get(), (OfflineTranslationRepository) this.f111886b.get(), (BooksDao) this.f111887c.get(), (StringResource) this.f111888d.get(), (FirebaseRemoteConfig) this.f111889e.get(), (NotTranslatableRepository) this.f111890f.get(), (GoogleWordTranslator) this.f111891g.get(), (ReversoTranslator) this.f111892h.get(), (CoroutineScope) this.f111893i.get(), (FilesManager) this.f111894j.get(), (DatabaseHelper) this.f111895k.get(), (Json) this.f111896l.get());
    }
}
