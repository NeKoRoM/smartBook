package com.kursx.smartbook;

import com.kursx.smartbook.common.InstalledFrom;
import com.kursx.smartbook.p211db.DatabaseHelper;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes10.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class AppDataLoader_Factory implements Factory<AppDataLoader> {

    /* JADX INFO: renamed from: a */
    private final Provider f105116a;

    /* JADX INFO: renamed from: b */
    private final Provider f105117b;

    /* JADX INFO: renamed from: c */
    private final Provider f105118c;

    /* JADX INFO: renamed from: d */
    private final Provider f105119d;

    /* JADX INFO: renamed from: e */
    private final Provider f105120e;

    /* JADX INFO: renamed from: f */
    private final Provider f105121f;

    /* JADX INFO: renamed from: g */
    private final Provider f105122g;

    /* JADX INFO: renamed from: h */
    private final Provider f105123h;

    /* JADX INFO: renamed from: i */
    private final Provider f105124i;

    /* JADX INFO: renamed from: j */
    private final Provider f105125j;

    /* JADX INFO: renamed from: k */
    private final Provider f105126k;

    /* JADX INFO: renamed from: l */
    private final Provider f105127l;

    /* JADX INFO: renamed from: m */
    private final Provider f105128m;

    /* JADX INFO: renamed from: n */
    private final Provider f105129n;

    /* JADX INFO: renamed from: o */
    private final Provider f105130o;

    /* JADX INFO: renamed from: p */
    private final Provider f105131p;

    /* JADX INFO: renamed from: q */
    private final Provider f105132q;

    /* JADX INFO: renamed from: r */
    private final Provider f105133r;

    /* JADX INFO: renamed from: s */
    private final Provider f105134s;

    /* JADX INFO: renamed from: t */
    private final Provider f105135t;

    /* JADX INFO: renamed from: u */
    private final Provider f105136u;

    /* JADX INFO: renamed from: v */
    private final Provider f105137v;

    /* JADX INFO: renamed from: w */
    private final Provider f105138w;

    /* JADX INFO: renamed from: b */
    public static AppDataLoader m99364b(CoroutineScope coroutineScope, DatabaseHelper databaseHelper, Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11, Provider provider12, Provider provider13, Provider provider14, Provider provider15, Provider provider16, Provider provider17, Provider provider18, Provider provider19, Provider provider20, InstalledFrom installedFrom) {
        return new AppDataLoader(coroutineScope, databaseHelper, provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12, provider13, provider14, provider15, provider16, provider17, provider18, provider19, provider20, installedFrom);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public AppDataLoader get() {
        return m99364b((CoroutineScope) this.f105116a.get(), (DatabaseHelper) this.f105117b.get(), this.f105118c, this.f105119d, this.f105120e, this.f105121f, this.f105122g, this.f105123h, this.f105124i, this.f105125j, this.f105126k, this.f105127l, this.f105128m, this.f105129n, this.f105130o, this.f105131p, this.f105132q, this.f105133r, this.f105134s, this.f105135t, this.f105136u, this.f105137v, (InstalledFrom) this.f105138w.get());
    }
}
