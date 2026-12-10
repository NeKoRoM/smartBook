package com.russhwolf.settings;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.DoubleCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0002]^B\u001b\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0017¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0017¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0016\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00112\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u001aH\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010!\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000bH\u0017¢\u0006\u0004\b!\u0010\"J\u001f\u0010#\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u000bH\u0016¢\u0006\u0004\b#\u0010$J\u0019\u0010%\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b%\u0010&J\u001f\u0010(\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020'H\u0017¢\u0006\u0004\b(\u0010)J\u001f\u0010*\u001a\u00020'2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020'H\u0016¢\u0006\u0004\b*\u0010+J\u0019\u0010,\u001a\u0004\u0018\u00010'2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b,\u0010-J\u001f\u0010/\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020.H\u0017¢\u0006\u0004\b/\u00100J\u001f\u00101\u001a\u00020.2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020.H\u0016¢\u0006\u0004\b1\u00102J\u0019\u00103\u001a\u0004\u0018\u00010.2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b3\u00104J\u001f\u00105\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0004H\u0017¢\u0006\u0004\b5\u00106J\u001f\u00107\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0004H\u0016¢\u0006\u0004\b7\u00108J\u0019\u00109\u001a\u0004\u0018\u00010\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b9\u0010:J3\u0010>\u001a\u00020=2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00112\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\b0;H\u0016¢\u0006\u0004\b>\u0010?J3\u0010@\u001a\u00020=2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u001a2\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\b0;H\u0016¢\u0006\u0004\b@\u0010AJ3\u0010B\u001a\u00020=2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u000b2\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\b0;H\u0016¢\u0006\u0004\bB\u0010CJ3\u0010D\u001a\u00020=2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020'2\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\b0;H\u0016¢\u0006\u0004\bD\u0010EJ3\u0010F\u001a\u00020=2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020.2\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\b0;H\u0016¢\u0006\u0004\bF\u0010GJ3\u0010H\u001a\u00020=2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00042\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b0;H\u0016¢\u0006\u0004\bH\u0010IJ-\u0010J\u001a\u00020=2\u0006\u0010\f\u001a\u00020\u000b2\u0014\u0010<\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0004\u0012\u00020\b0;H\u0016¢\u0006\u0004\bJ\u0010KJ-\u0010L\u001a\u00020=2\u0006\u0010\f\u001a\u00020\u000b2\u0014\u0010<\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0012\u0004\u0012\u00020\b0;H\u0016¢\u0006\u0004\bL\u0010KJ-\u0010M\u001a\u00020=2\u0006\u0010\f\u001a\u00020\u000b2\u0014\u0010<\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\b0;H\u0016¢\u0006\u0004\bM\u0010KJ-\u0010N\u001a\u00020=2\u0006\u0010\f\u001a\u00020\u000b2\u0014\u0010<\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010'\u0012\u0004\u0012\u00020\b0;H\u0016¢\u0006\u0004\bN\u0010KJ-\u0010O\u001a\u00020=2\u0006\u0010\f\u001a\u00020\u000b2\u0014\u0010<\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010.\u0012\u0004\u0012\u00020\b0;H\u0016¢\u0006\u0004\bO\u0010KJ-\u0010P\u001a\u00020=2\u0006\u0010\f\u001a\u00020\u000b2\u0014\u0010<\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\b0;H\u0016¢\u0006\u0004\bP\u0010KJ%\u0010R\u001a\u00020=2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\b0QH\u0002¢\u0006\u0004\bR\u0010SR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010TR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010UR\u001a\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u000b0V8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bW\u0010XR\u0014\u0010\\\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010[¨\u0006_"}, m150671d2 = {"Lcom/russhwolf/settings/SharedPreferencesSettings;", "Lcom/russhwolf/settings/ObservableSettings;", "Landroid/content/SharedPreferences;", "delegate", "", "commit", "<init>", "(Landroid/content/SharedPreferences;Z)V", "", "clear", "()V", "", C14170v8.h.f104159W, "remove", "(Ljava/lang/String;)V", "g", "(Ljava/lang/String;)Z", "", "value", "putInt", "(Ljava/lang/String;I)V", "defaultValue", "getInt", "(Ljava/lang/String;I)I", "e", "(Ljava/lang/String;)Ljava/lang/Integer;", "", "putLong", "(Ljava/lang/String;J)V", "getLong", "(Ljava/lang/String;J)J", "m", "(Ljava/lang/String;)Ljava/lang/Long;", "putString", "(Ljava/lang/String;Ljava/lang/String;)V", "getString", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "c", "(Ljava/lang/String;)Ljava/lang/String;", "", "putFloat", "(Ljava/lang/String;F)V", "getFloat", "(Ljava/lang/String;F)F", "a", "(Ljava/lang/String;)Ljava/lang/Float;", "", "o", "(Ljava/lang/String;D)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;D)D", "f", "(Ljava/lang/String;)Ljava/lang/Double;", "putBoolean", "(Ljava/lang/String;Z)V", "getBoolean", "(Ljava/lang/String;Z)Z", "l", "(Ljava/lang/String;)Ljava/lang/Boolean;", "Lkotlin/Function1;", "callback", "Lcom/russhwolf/settings/SettingsListener;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;ILkotlin/jvm/functions/Function1;)Lcom/russhwolf/settings/SettingsListener;", CampaignEx.JSON_KEY_AD_K, "(Ljava/lang/String;JLkotlin/jvm/functions/Function1;)Lcom/russhwolf/settings/SettingsListener;", "i", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lcom/russhwolf/settings/SettingsListener;", "j", "(Ljava/lang/String;FLkotlin/jvm/functions/Function1;)Lcom/russhwolf/settings/SettingsListener;", "t", "(Ljava/lang/String;DLkotlin/jvm/functions/Function1;)Lcom/russhwolf/settings/SettingsListener;", "r", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function1;)Lcom/russhwolf/settings/SettingsListener;", CampaignEx.JSON_KEY_AD_Q, "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lcom/russhwolf/settings/SettingsListener;", TtmlNode.TAG_P, C13832nb.f102296q, "s", "h", "u", "Lkotlin/Function0;", "w", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Lcom/russhwolf/settings/SettingsListener;", "Landroid/content/SharedPreferences;", "Z", "", "getKeys", "()Ljava/util/Set;", "keys", "getSize", "()I", "size", "Factory", "Listener", "multiplatform-settings_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SharedPreferencesSettings implements ObservableSettings {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final SharedPreferences delegate;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final boolean commit;

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\r\u001a\n \u000b*\u0004\u0018\u00010\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\f¨\u0006\u000e"}, m150671d2 = {"Lcom/russhwolf/settings/SharedPreferencesSettings$Factory;", "Lcom/russhwolf/settings/Settings$Factory;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "name", "Lcom/russhwolf/settings/SharedPreferencesSettings;", "a", "(Ljava/lang/String;)Lcom/russhwolf/settings/SharedPreferencesSettings;", "kotlin.jvm.PlatformType", "Landroid/content/Context;", "appContext", "multiplatform-settings_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    public static final class Factory implements Settings.Factory {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final Context appContext;

        public Factory(Context context) {
            Intrinsics.m151744j(context, "context");
            this.appContext = context.getApplicationContext();
        }

        /* JADX INFO: renamed from: a */
        public SharedPreferencesSettings m119400a(String name) {
            if (name == null) {
                name = this.appContext.getPackageName() + "_preferences";
            }
            SharedPreferences sharedPreferences = this.appContext.getSharedPreferences(name, 0);
            Intrinsics.m151741g(sharedPreferences);
            return new SharedPreferencesSettings(sharedPreferences, false, 2, null);
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m150671d2 = {"Lcom/russhwolf/settings/SharedPreferencesSettings$Listener;", "Lcom/russhwolf/settings/SettingsListener;", "Landroid/content/SharedPreferences;", "preferences", "Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "(Landroid/content/SharedPreferences;Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;)V", "", "deactivate", "()V", "a", "Landroid/content/SharedPreferences;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;", "multiplatform-settings_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    public static final class Listener implements SettingsListener {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final SharedPreferences preferences;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final SharedPreferences.OnSharedPreferenceChangeListener listener;

        public Listener(SharedPreferences preferences, SharedPreferences.OnSharedPreferenceChangeListener listener) {
            Intrinsics.m151744j(preferences, "preferences");
            Intrinsics.m151744j(listener, "listener");
            this.preferences = preferences;
            this.listener = listener;
        }

        @Override // com.russhwolf.settings.SettingsListener
        public void deactivate() {
            this.preferences.unregisterOnSharedPreferenceChangeListener(this.listener);
        }
    }

    public SharedPreferencesSettings(SharedPreferences delegate, boolean z2) {
        Intrinsics.m151744j(delegate, "delegate");
        this.delegate = delegate;
        this.commit = z2;
    }

    public /* synthetic */ SharedPreferencesSettings(SharedPreferences sharedPreferences, boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(sharedPreferences, (i3 & 2) != 0 ? false : z2);
    }

    /* JADX INFO: renamed from: w */
    private final SettingsListener m119398w(final String key, final Function0 callback) {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.f175969b = this.delegate.getAll().get(key);
        SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.russhwolf.settings.a
            @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
            public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
                SharedPreferencesSettings.m119399x(key, this, objectRef, callback, sharedPreferences, str);
            }
        };
        this.delegate.registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
        return new Listener(this.delegate, onSharedPreferenceChangeListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public static final void m119399x(String key, SharedPreferencesSettings this$0, Ref.ObjectRef prev, Function0 callback, SharedPreferences sharedPreferences, String str) {
        Intrinsics.m151744j(key, "$key");
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(prev, "$prev");
        Intrinsics.m151744j(callback, "$callback");
        Intrinsics.m151744j(sharedPreferences, "<anonymous parameter 0>");
        if (Intrinsics.m151739e(str, key)) {
            Object obj = this$0.delegate.getAll().get(key);
            if (Intrinsics.m151739e(prev.f175969b, obj)) {
                return;
            }
            callback.invoke();
            prev.f175969b = obj;
        }
    }

    @Override // com.russhwolf.settings.Settings
    /* JADX INFO: renamed from: a */
    public Float mo119388a(String key) {
        Intrinsics.m151744j(key, "key");
        if (this.delegate.contains(key)) {
            return Float.valueOf(this.delegate.getFloat(key, 0.0f));
        }
        return null;
    }

    @Override // com.russhwolf.settings.Settings
    /* JADX INFO: renamed from: b */
    public double mo119389b(String key, double defaultValue) {
        Intrinsics.m151744j(key, "key");
        DoubleCompanionObject doubleCompanionObject = DoubleCompanionObject.f175954a;
        return Double.longBitsToDouble(this.delegate.getLong(key, Double.doubleToRawLongBits(defaultValue)));
    }

    @Override // com.russhwolf.settings.Settings
    /* JADX INFO: renamed from: c */
    public String mo119390c(String key) {
        Intrinsics.m151744j(key, "key");
        if (this.delegate.contains(key)) {
            return this.delegate.getString(key, "");
        }
        return null;
    }

    @Override // com.russhwolf.settings.Settings
    public void clear() {
        SharedPreferences.Editor editorEdit = this.delegate.edit();
        Iterator<String> it = this.delegate.getAll().keySet().iterator();
        while (it.hasNext()) {
            editorEdit.remove(it.next());
        }
        Intrinsics.m151743i(editorEdit, "apply(...)");
        if (this.commit) {
            editorEdit.commit();
        } else {
            editorEdit.apply();
        }
    }

    @Override // com.russhwolf.settings.ObservableSettings
    /* JADX INFO: renamed from: d */
    public SettingsListener mo119376d(final String key, final int defaultValue, final Function1 callback) {
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(callback, "callback");
        return m119398w(key, new Function0<Unit>() { // from class: com.russhwolf.settings.SharedPreferencesSettings$addIntListener$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168407invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168407invoke() {
                callback.invoke(Integer.valueOf(this.getInt(key, defaultValue)));
            }
        });
    }

    @Override // com.russhwolf.settings.Settings
    /* JADX INFO: renamed from: e */
    public Integer mo119391e(String key) {
        Intrinsics.m151744j(key, "key");
        if (this.delegate.contains(key)) {
            return Integer.valueOf(this.delegate.getInt(key, 0));
        }
        return null;
    }

    @Override // com.russhwolf.settings.Settings
    /* JADX INFO: renamed from: f */
    public Double mo119392f(String key) {
        Intrinsics.m151744j(key, "key");
        if (!this.delegate.contains(key)) {
            return null;
        }
        DoubleCompanionObject doubleCompanionObject = DoubleCompanionObject.f175954a;
        return Double.valueOf(Double.longBitsToDouble(this.delegate.getLong(key, Double.doubleToRawLongBits(0.0d))));
    }

    @Override // com.russhwolf.settings.Settings
    /* JADX INFO: renamed from: g */
    public boolean mo119393g(String key) {
        Intrinsics.m151744j(key, "key");
        return this.delegate.contains(key);
    }

    @Override // com.russhwolf.settings.Settings
    public boolean getBoolean(String key, boolean defaultValue) {
        Intrinsics.m151744j(key, "key");
        return this.delegate.getBoolean(key, defaultValue);
    }

    @Override // com.russhwolf.settings.Settings
    public float getFloat(String key, float defaultValue) {
        Intrinsics.m151744j(key, "key");
        return this.delegate.getFloat(key, defaultValue);
    }

    @Override // com.russhwolf.settings.Settings
    public int getInt(String key, int defaultValue) {
        Intrinsics.m151744j(key, "key");
        return this.delegate.getInt(key, defaultValue);
    }

    @Override // com.russhwolf.settings.Settings
    public Set getKeys() {
        return this.delegate.getAll().keySet();
    }

    @Override // com.russhwolf.settings.Settings
    public long getLong(String key, long defaultValue) {
        Intrinsics.m151744j(key, "key");
        return this.delegate.getLong(key, defaultValue);
    }

    @Override // com.russhwolf.settings.Settings
    public int getSize() {
        return this.delegate.getAll().size();
    }

    @Override // com.russhwolf.settings.Settings
    public String getString(String key, String defaultValue) {
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(defaultValue, "defaultValue");
        String string = this.delegate.getString(key, defaultValue);
        return string == null ? defaultValue : string;
    }

    @Override // com.russhwolf.settings.ObservableSettings
    /* JADX INFO: renamed from: h */
    public SettingsListener mo119377h(final String key, final Function1 callback) {
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(callback, "callback");
        return m119398w(key, new Function0<Unit>() { // from class: com.russhwolf.settings.SharedPreferencesSettings$addDoubleOrNullListener$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168404invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168404invoke() {
                callback.invoke(this.mo119392f(key));
            }
        });
    }

    @Override // com.russhwolf.settings.ObservableSettings
    /* JADX INFO: renamed from: i */
    public SettingsListener mo119378i(final String key, final String defaultValue, final Function1 callback) {
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(defaultValue, "defaultValue");
        Intrinsics.m151744j(callback, "callback");
        return m119398w(key, new Function0<Unit>() { // from class: com.russhwolf.settings.SharedPreferencesSettings$addStringListener$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168411invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168411invoke() {
                callback.invoke(this.getString(key, defaultValue));
            }
        });
    }

    @Override // com.russhwolf.settings.ObservableSettings
    /* JADX INFO: renamed from: j */
    public SettingsListener mo119379j(final String key, final float defaultValue, final Function1 callback) {
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(callback, "callback");
        return m119398w(key, new Function0<Unit>() { // from class: com.russhwolf.settings.SharedPreferencesSettings$addFloatListener$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168405invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168405invoke() {
                callback.invoke(Float.valueOf(this.getFloat(key, defaultValue)));
            }
        });
    }

    @Override // com.russhwolf.settings.ObservableSettings
    /* JADX INFO: renamed from: k */
    public SettingsListener mo119380k(final String key, final long defaultValue, final Function1 callback) {
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(callback, "callback");
        return m119398w(key, new Function0<Unit>() { // from class: com.russhwolf.settings.SharedPreferencesSettings$addLongListener$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168409invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168409invoke() {
                callback.invoke(Long.valueOf(this.getLong(key, defaultValue)));
            }
        });
    }

    @Override // com.russhwolf.settings.Settings
    /* JADX INFO: renamed from: l */
    public Boolean mo119394l(String key) {
        Intrinsics.m151744j(key, "key");
        if (this.delegate.contains(key)) {
            return Boolean.valueOf(this.delegate.getBoolean(key, false));
        }
        return null;
    }

    @Override // com.russhwolf.settings.Settings
    /* JADX INFO: renamed from: m */
    public Long mo119395m(String key) {
        Intrinsics.m151744j(key, "key");
        if (this.delegate.contains(key)) {
            return Long.valueOf(this.delegate.getLong(key, 0L));
        }
        return null;
    }

    @Override // com.russhwolf.settings.ObservableSettings
    /* JADX INFO: renamed from: n */
    public SettingsListener mo119381n(final String key, final Function1 callback) {
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(callback, "callback");
        return m119398w(key, new Function0<Unit>() { // from class: com.russhwolf.settings.SharedPreferencesSettings$addStringOrNullListener$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168412invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168412invoke() {
                callback.invoke(this.mo119390c(key));
            }
        });
    }

    @Override // com.russhwolf.settings.Settings
    /* JADX INFO: renamed from: o */
    public void mo119396o(String key, double value) {
        Intrinsics.m151744j(key, "key");
        SharedPreferences.Editor editorPutLong = this.delegate.edit().putLong(key, Double.doubleToRawLongBits(value));
        Intrinsics.m151743i(editorPutLong, "putLong(...)");
        if (this.commit) {
            editorPutLong.commit();
        } else {
            editorPutLong.apply();
        }
    }

    @Override // com.russhwolf.settings.ObservableSettings
    /* JADX INFO: renamed from: p */
    public SettingsListener mo119382p(final String key, final Function1 callback) {
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(callback, "callback");
        return m119398w(key, new Function0<Unit>() { // from class: com.russhwolf.settings.SharedPreferencesSettings$addLongOrNullListener$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168410invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168410invoke() {
                callback.invoke(this.mo119395m(key));
            }
        });
    }

    @Override // com.russhwolf.settings.Settings
    public void putBoolean(String key, boolean value) {
        Intrinsics.m151744j(key, "key");
        SharedPreferences.Editor editorPutBoolean = this.delegate.edit().putBoolean(key, value);
        Intrinsics.m151743i(editorPutBoolean, "putBoolean(...)");
        if (this.commit) {
            editorPutBoolean.commit();
        } else {
            editorPutBoolean.apply();
        }
    }

    @Override // com.russhwolf.settings.Settings
    public void putFloat(String key, float value) {
        Intrinsics.m151744j(key, "key");
        SharedPreferences.Editor editorPutFloat = this.delegate.edit().putFloat(key, value);
        Intrinsics.m151743i(editorPutFloat, "putFloat(...)");
        if (this.commit) {
            editorPutFloat.commit();
        } else {
            editorPutFloat.apply();
        }
    }

    @Override // com.russhwolf.settings.Settings
    public void putInt(String key, int value) {
        Intrinsics.m151744j(key, "key");
        SharedPreferences.Editor editorPutInt = this.delegate.edit().putInt(key, value);
        Intrinsics.m151743i(editorPutInt, "putInt(...)");
        if (this.commit) {
            editorPutInt.commit();
        } else {
            editorPutInt.apply();
        }
    }

    @Override // com.russhwolf.settings.Settings
    public void putLong(String key, long value) {
        Intrinsics.m151744j(key, "key");
        SharedPreferences.Editor editorPutLong = this.delegate.edit().putLong(key, value);
        Intrinsics.m151743i(editorPutLong, "putLong(...)");
        if (this.commit) {
            editorPutLong.commit();
        } else {
            editorPutLong.apply();
        }
    }

    @Override // com.russhwolf.settings.Settings
    public void putString(String key, String value) {
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(value, "value");
        SharedPreferences.Editor editorPutString = this.delegate.edit().putString(key, value);
        Intrinsics.m151743i(editorPutString, "putString(...)");
        if (this.commit) {
            editorPutString.commit();
        } else {
            editorPutString.apply();
        }
    }

    @Override // com.russhwolf.settings.ObservableSettings
    /* JADX INFO: renamed from: q */
    public SettingsListener mo119383q(final String key, final Function1 callback) {
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(callback, "callback");
        return m119398w(key, new Function0<Unit>() { // from class: com.russhwolf.settings.SharedPreferencesSettings$addIntOrNullListener$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168408invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168408invoke() {
                callback.invoke(this.mo119391e(key));
            }
        });
    }

    @Override // com.russhwolf.settings.ObservableSettings
    /* JADX INFO: renamed from: r */
    public SettingsListener mo119384r(final String key, final boolean defaultValue, final Function1 callback) {
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(callback, "callback");
        return m119398w(key, new Function0<Unit>() { // from class: com.russhwolf.settings.SharedPreferencesSettings$addBooleanListener$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168401invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168401invoke() {
                callback.invoke(Boolean.valueOf(this.getBoolean(key, defaultValue)));
            }
        });
    }

    @Override // com.russhwolf.settings.Settings
    public void remove(String key) {
        Intrinsics.m151744j(key, "key");
        SharedPreferences.Editor editorRemove = this.delegate.edit().remove(key);
        Intrinsics.m151743i(editorRemove, "remove(...)");
        if (this.commit) {
            editorRemove.commit();
        } else {
            editorRemove.apply();
        }
    }

    @Override // com.russhwolf.settings.ObservableSettings
    /* JADX INFO: renamed from: s */
    public SettingsListener mo119385s(final String key, final Function1 callback) {
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(callback, "callback");
        return m119398w(key, new Function0<Unit>() { // from class: com.russhwolf.settings.SharedPreferencesSettings$addFloatOrNullListener$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168406invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168406invoke() {
                callback.invoke(this.mo119388a(key));
            }
        });
    }

    @Override // com.russhwolf.settings.ObservableSettings
    /* JADX INFO: renamed from: t */
    public SettingsListener mo119386t(final String key, final double defaultValue, final Function1 callback) {
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(callback, "callback");
        return m119398w(key, new Function0<Unit>() { // from class: com.russhwolf.settings.SharedPreferencesSettings$addDoubleListener$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168403invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168403invoke() {
                callback.invoke(Double.valueOf(this.mo119389b(key, defaultValue)));
            }
        });
    }

    @Override // com.russhwolf.settings.ObservableSettings
    /* JADX INFO: renamed from: u */
    public SettingsListener mo119387u(final String key, final Function1 callback) {
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(callback, "callback");
        return m119398w(key, new Function0<Unit>() { // from class: com.russhwolf.settings.SharedPreferencesSettings$addBooleanOrNullListener$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168402invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168402invoke() {
                callback.invoke(this.mo119394l(key));
            }
        });
    }
}
