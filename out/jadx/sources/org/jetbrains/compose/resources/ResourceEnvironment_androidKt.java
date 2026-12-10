package org.jetbrains.compose.resources;

import android.content.res.Configuration;
import android.content.res.Resources;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, m150671d2 = {"Lorg/jetbrains/compose/resources/ResourceEnvironment;", "a", "()Lorg/jetbrains/compose/resources/ResourceEnvironment;", "library_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class ResourceEnvironment_androidKt {
    /* JADX INFO: renamed from: a */
    public static final ResourceEnvironment m163680a() {
        Locale locale = Locale.getDefault();
        Configuration configuration = Resources.getSystem().getConfiguration();
        boolean z2 = (configuration.uiMode & 48) == 32;
        int i3 = configuration.densityDpi;
        String language = locale.getLanguage();
        Intrinsics.m151743i(language, "getLanguage(...)");
        LanguageQualifier languageQualifier = new LanguageQualifier(language);
        String country = locale.getCountry();
        Intrinsics.m151743i(country, "getCountry(...)");
        return new ResourceEnvironment(languageQualifier, new RegionQualifier(country), ThemeQualifier.INSTANCE.m163729a(z2), DensityQualifier.INSTANCE.m163623b(i3));
    }
}
