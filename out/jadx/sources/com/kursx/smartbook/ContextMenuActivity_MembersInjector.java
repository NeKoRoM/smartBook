package com.kursx.smartbook;

import com.kursx.smartbook.p211db.dao.BooksDao;
import com.kursx.smartbook.translation.SharedTranslationTextReceiver;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;

/* JADX INFO: loaded from: classes7.dex */
@DaggerGenerated
@QualifierMetadata
public final class ContextMenuActivity_MembersInjector implements MembersInjector<ContextMenuActivity> {
    /* JADX INFO: renamed from: a */
    public static void m99397a(ContextMenuActivity contextMenuActivity, BooksDao booksDao) {
        contextMenuActivity.booksDao = booksDao;
    }

    /* JADX INFO: renamed from: b */
    public static void m99398b(ContextMenuActivity contextMenuActivity, SharedTranslationTextReceiver sharedTranslationTextReceiver) {
        contextMenuActivity.sharedTranslationTextReceiver = sharedTranslationTextReceiver;
    }
}
