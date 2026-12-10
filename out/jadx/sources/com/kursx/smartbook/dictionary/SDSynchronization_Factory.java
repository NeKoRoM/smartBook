package com.kursx.smartbook.dictionary;

import android.content.Context;
import com.kursx.smartbook.p211db.dao.p212sb.SBWordsDao;
import com.kursx.smartbook.p211db.dao.p213sd.SDWordsDao;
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
public final class SDSynchronization_Factory implements Factory<SDSynchronization> {

    /* JADX INFO: renamed from: a */
    private final Provider f108740a;

    /* JADX INFO: renamed from: b */
    private final Provider f108741b;

    /* JADX INFO: renamed from: c */
    private final Provider f108742c;

    /* JADX INFO: renamed from: d */
    private final Provider f108743d;

    /* JADX INFO: renamed from: b */
    public static SDSynchronization m102268b(Context context, Preferences preferences, SDWordsDao sDWordsDao, SBWordsDao sBWordsDao) {
        return new SDSynchronization(context, preferences, sDWordsDao, sBWordsDao);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public SDSynchronization get() {
        return m102268b((Context) this.f108740a.get(), (Preferences) this.f108741b.get(), (SDWordsDao) this.f108742c.get(), (SBWordsDao) this.f108743d.get());
    }
}
