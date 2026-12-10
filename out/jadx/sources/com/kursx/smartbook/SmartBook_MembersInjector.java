package com.kursx.smartbook;

import androidx.hilt.work.HiltWorkerFactory;
import com.kursx.smartbook.common.InstalledFrom;
import dagger.Lazy;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes4.dex */
@DaggerGenerated
@QualifierMetadata
public final class SmartBook_MembersInjector implements MembersInjector<SmartBook> {
    /* JADX INFO: renamed from: a */
    public static void m100058a(SmartBook smartBook, Lazy lazy) {
        smartBook.appDataLoader = lazy;
    }

    /* JADX INFO: renamed from: b */
    public static void m100059b(SmartBook smartBook, CoroutineScope coroutineScope) {
        smartBook.applicationScope = coroutineScope;
    }

    /* JADX INFO: renamed from: c */
    public static void m100060c(SmartBook smartBook, Lazy lazy) {
        smartBook.firebaseToken = lazy;
    }

    /* JADX INFO: renamed from: d */
    public static void m100061d(SmartBook smartBook, InstalledFrom installedFrom) {
        smartBook.installedFrom = installedFrom;
    }

    /* JADX INFO: renamed from: e */
    public static void m100062e(SmartBook smartBook, Lazy lazy) {
        smartBook.koinInitializer = lazy;
    }

    /* JADX INFO: renamed from: f */
    public static void m100063f(SmartBook smartBook, Lazy lazy) {
        smartBook.migrations = lazy;
    }

    /* JADX INFO: renamed from: g */
    public static void m100064g(SmartBook smartBook, HiltWorkerFactory hiltWorkerFactory) {
        smartBook.workerFactory = hiltWorkerFactory;
    }
}
