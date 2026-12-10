package com.kursx.smartbook.shared;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlinx.serialization.json.Json;

/* JADX INFO: loaded from: classes.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class Profile_Factory implements Factory<Profile> {

    /* JADX INFO: renamed from: a */
    private final Provider f117399a;

    /* JADX INFO: renamed from: b */
    private final Provider f117400b;

    /* JADX INFO: renamed from: b */
    public static Profile m108400b(EncrDataImpl encrDataImpl, Json json) {
        return new Profile(encrDataImpl, json);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Profile get() {
        return m108400b((EncrDataImpl) this.f117399a.get(), (Json) this.f117400b.get());
    }
}
