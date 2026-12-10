package com.kursx.smartbook.export.anki;

import android.content.Context;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.StringResource;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes12.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class AnkiApi_Factory implements Factory<AnkiApi> {

    /* JADX INFO: renamed from: a */
    private final Provider f109243a;

    /* JADX INFO: renamed from: b */
    private final Provider f109244b;

    /* JADX INFO: renamed from: c */
    private final Provider f109245c;

    /* JADX INFO: renamed from: d */
    private final Provider f109246d;

    /* JADX INFO: renamed from: e */
    private final Provider f109247e;

    /* JADX INFO: renamed from: b */
    public static AnkiApi m102689b(Context context, StringResource stringResource, Preferences preferences, Profile profile, FirebaseRemoteConfig firebaseRemoteConfig) {
        return new AnkiApi(context, stringResource, preferences, profile, firebaseRemoteConfig);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public AnkiApi get() {
        return m102689b((Context) this.f109243a.get(), (StringResource) this.f109244b.get(), (Preferences) this.f109245c.get(), (Profile) this.f109246d.get(), (FirebaseRemoteConfig) this.f109247e.get());
    }
}
