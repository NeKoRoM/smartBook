package com.kursx.smartbook.reader.holder;

import android.content.Context;
import com.kursx.smartbook.colors.ColorPreferences;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.ABTesting;
import com.kursx.smartbook.shared.IFonts;
import com.kursx.smartbook.shared.preferences.Colors;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class ParagraphConfigurator_Factory implements Factory<ParagraphConfigurator> {

    /* JADX INFO: renamed from: a */
    private final Provider f113397a;

    /* JADX INFO: renamed from: b */
    private final Provider f113398b;

    /* JADX INFO: renamed from: c */
    private final Provider f113399c;

    /* JADX INFO: renamed from: d */
    private final Provider f113400d;

    /* JADX INFO: renamed from: e */
    private final Provider f113401e;

    /* JADX INFO: renamed from: f */
    private final Provider f113402f;

    /* JADX INFO: renamed from: b */
    public static ParagraphConfigurator m105470b(Context context, Preferences preferences, Colors colors, ABTesting aBTesting, IFonts iFonts, ColorPreferences colorPreferences) {
        return new ParagraphConfigurator(context, preferences, colors, aBTesting, iFonts, colorPreferences);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ParagraphConfigurator get() {
        return m105470b((Context) this.f113397a.get(), (Preferences) this.f113398b.get(), (Colors) this.f113399c.get(), (ABTesting) this.f113400d.get(), (IFonts) this.f113401e.get(), (ColorPreferences) this.f113402f.get());
    }
}
