package com.kursx.smartbook;

import android.content.Context;
import com.kursx.smartbook.prefs.Preferences;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes6.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class Migrations_Factory implements Factory<Migrations> {

    /* JADX INFO: renamed from: a */
    private final Provider f105518a;

    /* JADX INFO: renamed from: b */
    private final Provider f105519b;

    /* JADX INFO: renamed from: c */
    private final Provider f105520c;

    /* JADX INFO: renamed from: d */
    private final Provider f105521d;

    /* JADX INFO: renamed from: e */
    private final Provider f105522e;

    /* JADX INFO: renamed from: f */
    private final Provider f105523f;

    /* JADX INFO: renamed from: g */
    private final Provider f105524g;

    /* JADX INFO: renamed from: h */
    private final Provider f105525h;

    /* JADX INFO: renamed from: i */
    private final Provider f105526i;

    /* JADX INFO: renamed from: j */
    private final Provider f105527j;

    /* JADX INFO: renamed from: k */
    private final Provider f105528k;

    /* JADX INFO: renamed from: l */
    private final Provider f105529l;

    /* JADX INFO: renamed from: b */
    public static Migrations m100043b(CoroutineScope coroutineScope, Context context, Preferences preferences, Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9) {
        return new Migrations(coroutineScope, context, preferences, provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Migrations get() {
        return m100043b((CoroutineScope) this.f105518a.get(), (Context) this.f105519b.get(), (Preferences) this.f105520c.get(), this.f105521d, this.f105522e, this.f105523f, this.f105524g, this.f105525h, this.f105526i, this.f105527j, this.f105528k, this.f105529l);
    }
}
