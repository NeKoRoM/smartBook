package com.kursx.smartbook.prefs;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C14170v8;
import com.russhwolf.settings.ObservableSettings;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\r\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001c\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001e\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010 \u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\tH\u0016¢\u0006\u0004\b \u0010!J\u001f\u0010\"\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\"\u0010#J\u0019\u0010$\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006/"}, m150671d2 = {"Lcom/kursx/smartbook/prefs/PreferencesImpl;", "Lcom/kursx/smartbook/prefs/Preferences;", "Lcom/russhwolf/settings/ObservableSettings;", "settings", "", "interfaceLanguage", "<init>", "(Lcom/russhwolf/settings/ObservableSettings;Ljava/lang/String;)V", C14170v8.h.f104159W, "", "defaultValue", "o", "(Ljava/lang/String;I)I", "t", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "m", "(Ljava/lang/String;Z)Z", "", "s", "(Ljava/lang/String;J)J", "", "w", "()Ljava/util/Set;", "", "J", "(Ljava/lang/String;)V", "value", "H", "(Ljava/lang/String;Z)V", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "(Ljava/lang/String;Ljava/lang/String;)V", "E", "(Ljava/lang/String;I)V", "F", "(Ljava/lang/String;J)V", "i", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/kursx/smartbook/prefs/SBKey;", "a", "(Lcom/kursx/smartbook/prefs/SBKey;)Z", "e", "Lcom/russhwolf/settings/ObservableSettings;", "Lkotlinx/coroutines/sync/Mutex;", "f", "Lkotlinx/coroutines/sync/Mutex;", "mutex", "prefs_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class PreferencesImpl extends Preferences {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final ObservableSettings settings;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Mutex mutex;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreferencesImpl(ObservableSettings settings, String interfaceLanguage) {
        super(interfaceLanguage);
        Intrinsics.m151744j(settings, "settings");
        Intrinsics.m151744j(interfaceLanguage, "interfaceLanguage");
        this.settings = settings;
        this.mutex = MutexKt.m159734b(false, 1, null);
    }

    @Override // com.kursx.smartbook.prefs.Preferences
    /* JADX INFO: renamed from: E */
    public void mo104933E(String key, int value) {
        Intrinsics.m151744j(key, "key");
        BuildersKt__BuildersKt.m158290b(null, new PreferencesImpl$put$3(this, key, value, null), 1, null);
    }

    @Override // com.kursx.smartbook.prefs.Preferences
    /* JADX INFO: renamed from: F */
    public void mo104934F(String key, long value) {
        Intrinsics.m151744j(key, "key");
        BuildersKt__BuildersKt.m158290b(null, new PreferencesImpl$put$4(this, key, value, null), 1, null);
    }

    @Override // com.kursx.smartbook.prefs.Preferences
    /* JADX INFO: renamed from: G */
    public void mo104935G(String key, String value) {
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(value, "value");
        BuildersKt__BuildersKt.m158290b(null, new PreferencesImpl$put$2(this, key, value, null), 1, null);
    }

    @Override // com.kursx.smartbook.prefs.Preferences
    /* JADX INFO: renamed from: H */
    public void mo104936H(String key, boolean value) {
        Intrinsics.m151744j(key, "key");
        BuildersKt__BuildersKt.m158290b(null, new PreferencesImpl$put$1(this, key, value, null), 1, null);
    }

    @Override // com.kursx.smartbook.prefs.Preferences
    /* JADX INFO: renamed from: J */
    public void mo104938J(String key) {
        Intrinsics.m151744j(key, "key");
        BuildersKt__BuildersKt.m158290b(null, new PreferencesImpl$remove$1(this, key, null), 1, null);
    }

    @Override // com.kursx.smartbook.prefs.Preferences
    /* JADX INFO: renamed from: a */
    public boolean mo104940a(SBKey key) {
        Intrinsics.m151744j(key, "key");
        return this.settings.mo119393g(key.m104991a());
    }

    @Override // com.kursx.smartbook.prefs.Preferences
    /* JADX INFO: renamed from: i */
    public String mo104948i(String key) {
        Intrinsics.m151744j(key, "key");
        return this.settings.mo119390c(key);
    }

    @Override // com.kursx.smartbook.prefs.Preferences
    /* JADX INFO: renamed from: m */
    protected boolean mo104951m(String key, boolean defaultValue) {
        Intrinsics.m151744j(key, "key");
        return this.settings.getBoolean(key, defaultValue);
    }

    @Override // com.kursx.smartbook.prefs.Preferences
    /* JADX INFO: renamed from: o */
    protected int mo104953o(String key, int defaultValue) {
        Intrinsics.m151744j(key, "key");
        return this.settings.getInt(key, defaultValue);
    }

    @Override // com.kursx.smartbook.prefs.Preferences
    /* JADX INFO: renamed from: s */
    protected long mo104956s(String key, long defaultValue) {
        Intrinsics.m151744j(key, "key");
        return this.settings.getLong(key, defaultValue);
    }

    @Override // com.kursx.smartbook.prefs.Preferences
    /* JADX INFO: renamed from: t */
    protected String mo104957t(String key, String defaultValue) {
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(defaultValue, "defaultValue");
        return this.settings.getString(key, defaultValue);
    }

    @Override // com.kursx.smartbook.prefs.Preferences
    /* JADX INFO: renamed from: w */
    public Set mo104960w() {
        return this.settings.getKeys();
    }
}
