package com.kursx.smartbook.server;

import com.kursx.smartbook.server.google.GoogleTextTranslator;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class SingleShotTranslator_Factory implements Factory<SingleShotTranslator> {

    /* JADX INFO: renamed from: a */
    private final Provider f114577a;

    /* JADX INFO: renamed from: b */
    public static SingleShotTranslator m106120b(GoogleTextTranslator googleTextTranslator) {
        return new SingleShotTranslator(googleTextTranslator);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public SingleShotTranslator get() {
        return m106120b((GoogleTextTranslator) this.f114577a.get());
    }
}
