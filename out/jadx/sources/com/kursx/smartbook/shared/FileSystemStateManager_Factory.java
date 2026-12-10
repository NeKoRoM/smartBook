package com.kursx.smartbook.shared;

import com.kursx.smartbook.prefs.Preferences;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes3.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class FileSystemStateManager_Factory implements Factory<FileSystemStateManager> {

    /* JADX INFO: renamed from: a */
    private final Provider f117324a;

    /* JADX INFO: renamed from: b */
    private final Provider f117325b;

    /* JADX INFO: renamed from: b */
    public static FileSystemStateManager m108290b(CoroutineScope coroutineScope, Preferences preferences) {
        return new FileSystemStateManager(coroutineScope, preferences);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public FileSystemStateManager get() {
        return m108290b((CoroutineScope) this.f117324a.get(), (Preferences) this.f117325b.get());
    }
}
