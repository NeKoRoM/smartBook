package com.kursx.smartbook.p211db.dao.p213sd;

import android.content.ContentResolver;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class SDWordsDao_Factory implements Factory<SDWordsDao> {

    /* JADX INFO: renamed from: a */
    private final Provider f107915a;

    /* JADX INFO: renamed from: b */
    public static SDWordsDao m101523b(ContentResolver contentResolver) {
        return new SDWordsDao(contentResolver);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public SDWordsDao get() {
        return m101523b((ContentResolver) this.f107915a.get());
    }
}
