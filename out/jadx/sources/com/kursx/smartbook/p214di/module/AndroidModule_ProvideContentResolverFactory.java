package com.kursx.smartbook.p214di.module;

import android.content.ContentResolver;
import android.content.Context;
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
public final class AndroidModule_ProvideContentResolverFactory implements Factory<ContentResolver> {

    /* JADX INFO: renamed from: a */
    private final Provider f108371a;

    /* JADX INFO: renamed from: b */
    public static ContentResolver m101869b(Context context) {
        return (ContentResolver) Preconditions.m143820e(AndroidModule.f108370a.m101868a(context));
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ContentResolver get() {
        return m101869b((Context) this.f108371a.get());
    }
}
