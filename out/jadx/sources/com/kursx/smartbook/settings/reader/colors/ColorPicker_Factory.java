package com.kursx.smartbook.settings.reader.colors;

import android.content.Context;
import com.kursx.smartbook.colors.ColorPreferences;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.preferences.Colors;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes12.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class ColorPicker_Factory implements Factory<ColorPicker> {

    /* JADX INFO: renamed from: a */
    private final Provider f116485a;

    /* JADX INFO: renamed from: b */
    private final Provider f116486b;

    /* JADX INFO: renamed from: c */
    private final Provider f116487c;

    /* JADX INFO: renamed from: d */
    private final Provider f116488d;

    /* JADX INFO: renamed from: b */
    public static ColorPicker m107602b(Context context, Preferences preferences, Colors colors, ColorPreferences colorPreferences) {
        return new ColorPicker(context, preferences, colors, colorPreferences);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ColorPicker get() {
        return m107602b((Context) this.f116485a.get(), (Preferences) this.f116486b.get(), (Colors) this.f116487c.get(), (ColorPreferences) this.f116488d.get());
    }
}
