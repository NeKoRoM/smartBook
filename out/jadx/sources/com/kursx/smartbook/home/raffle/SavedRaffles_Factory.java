package com.kursx.smartbook.home.raffle;

import com.kursx.smartbook.prefs.Preferences;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class SavedRaffles_Factory implements Factory<SavedRaffles> {

    /* JADX INFO: renamed from: a */
    private final Provider f110122a;

    /* JADX INFO: renamed from: b */
    public static SavedRaffles m103360b(Preferences preferences) {
        return new SavedRaffles(preferences);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public SavedRaffles get() {
        return m103360b((Preferences) this.f110122a.get());
    }
}
