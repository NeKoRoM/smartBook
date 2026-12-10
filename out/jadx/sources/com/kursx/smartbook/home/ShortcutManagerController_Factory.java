package com.kursx.smartbook.home;

import android.content.Context;
import com.kursx.smartbook.common.files.FilesManager;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class ShortcutManagerController_Factory implements Factory<ShortcutManagerController> {

    /* JADX INFO: renamed from: a */
    private final Provider f109835a;

    /* JADX INFO: renamed from: b */
    private final Provider f109836b;

    /* JADX INFO: renamed from: b */
    public static ShortcutManagerController m103080b(Context context, FilesManager filesManager) {
        return new ShortcutManagerController(context, filesManager);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ShortcutManagerController get() {
        return m103080b((Context) this.f109835a.get(), (FilesManager) this.f109836b.get());
    }
}
