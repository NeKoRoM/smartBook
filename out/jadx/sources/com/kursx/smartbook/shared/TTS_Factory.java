package com.kursx.smartbook.shared;

import android.content.Context;
import com.kursx.smartbook.prefs.Preferences;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class TTS_Factory implements Factory<TTS> {

    /* JADX INFO: renamed from: a */
    private final Provider f118011a;

    /* JADX INFO: renamed from: b */
    private final Provider f118012b;

    /* JADX INFO: renamed from: b */
    public static TTS m108546b(Context context, Preferences preferences) {
        return new TTS(context, preferences);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public TTS get() {
        return m108546b((Context) this.f118011a.get(), (Preferences) this.f118012b.get());
    }
}
