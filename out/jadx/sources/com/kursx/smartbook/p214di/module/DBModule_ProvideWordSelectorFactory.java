package com.kursx.smartbook.p214di.module;

import com.kursx.smartbook.p211db.dao.WordSelector;
import com.kursx.smartbook.reader.StaticWordSelector;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes11.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class DBModule_ProvideWordSelectorFactory implements Factory<WordSelector> {

    /* JADX INFO: renamed from: a */
    private final Provider f108421a;

    /* JADX INFO: renamed from: b */
    public static WordSelector m101982b(StaticWordSelector staticWordSelector) {
        return (WordSelector) Preconditions.m143820e(DBModule.f108387a.m101933y(staticWordSelector));
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public WordSelector get() {
        return m101982b((StaticWordSelector) this.f108421a.get());
    }
}
