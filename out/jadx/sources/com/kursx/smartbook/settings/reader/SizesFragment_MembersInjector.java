package com.kursx.smartbook.settings.reader;

import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.ABTesting;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;

/* JADX INFO: loaded from: classes6.dex */
@DaggerGenerated
@QualifierMetadata
public final class SizesFragment_MembersInjector implements MembersInjector<SizesFragment> {
    /* JADX INFO: renamed from: a */
    public static void m107555a(SizesFragment sizesFragment, ABTesting aBTesting) {
        sizesFragment.abTesting = aBTesting;
    }

    /* JADX INFO: renamed from: b */
    public static void m107556b(SizesFragment sizesFragment, Preferences preferences) {
        sizesFragment.prefs = preferences;
    }
}
