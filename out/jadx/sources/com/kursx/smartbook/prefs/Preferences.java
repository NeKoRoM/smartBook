package com.kursx.smartbook.prefs;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.json.C14170v8;
import com.kursx.smartbook.common.Expects_androidKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0012\b&\u0018\u0000 O2\u00020\u0001:\u0001YB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\u0005J\u001f\u0010\u000e\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0002H&¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0013\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0012H&¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0016\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0015H&¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0012H$¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0002H$¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001d\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\fH$¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\u001f\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0015H$¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010\"\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020!2\u0006\u0010\u0018\u001a\u00020\u0012¢\u0006\u0004\b\"\u0010#J\u001d\u0010$\u001a\u00020\f2\u0006\u0010\t\u001a\u00020!2\u0006\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b$\u0010%J\u001f\u0010&\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020!2\b\b\u0002\u0010\u0018\u001a\u00020\u0002¢\u0006\u0004\b&\u0010'J\u001b\u0010)\u001a\u00020\f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\f0(¢\u0006\u0004\b)\u0010*J\u001b\u0010+\u001a\u00020\u00022\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020(¢\u0006\u0004\b+\u0010,J%\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00020-2\u0006\u0010\t\u001a\u00020!2\b\b\u0002\u0010\u0018\u001a\u00020\u0002¢\u0006\u0004\b.\u0010/J\u001d\u00100\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020!2\u0006\u0010\u0018\u001a\u00020\u0015¢\u0006\u0004\b0\u00101J\u001b\u00102\u001a\u00020\u00122\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00120(¢\u0006\u0004\b2\u00103J\u0015\u00104\u001a\u00020\n2\u0006\u0010\t\u001a\u00020!¢\u0006\u0004\b4\u00105J#\u00106\u001a\u00020\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020(2\u0006\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b6\u00107J#\u00108\u001a\u00020\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\f0(2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b8\u00109J#\u0010:\u001a\u00020\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00120(2\u0006\u0010\r\u001a\u00020\u0012¢\u0006\u0004\b:\u0010;J\u001d\u0010<\u001a\u00020\n2\u0006\u0010\t\u001a\u00020!2\u0006\u0010\r\u001a\u00020\u0015¢\u0006\u0004\b<\u0010=J\u001d\u0010>\u001a\u00020\n2\u0006\u0010\t\u001a\u00020!2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b>\u0010?J\u001d\u0010@\u001a\u00020\n2\u0006\u0010\t\u001a\u00020!2\u0006\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b@\u0010AJ\u001d\u0010B\u001a\u00020\n2\u0006\u0010\t\u001a\u00020!2\u0006\u0010\r\u001a\u00020\u0012¢\u0006\u0004\bB\u0010CJ\u0017\u0010D\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020!¢\u0006\u0004\bD\u0010EJ\r\u0010F\u001a\u00020\n¢\u0006\u0004\bF\u0010GJ\u0015\u0010J\u001a\u00020\n2\u0006\u0010I\u001a\u00020H¢\u0006\u0004\bJ\u0010KJ\u001b\u0010M\u001a\b\u0012\u0004\u0012\u00020!0-2\u0006\u0010L\u001a\u00020!¢\u0006\u0004\bM\u0010NJ\u0015\u0010O\u001a\u00020\n2\u0006\u0010L\u001a\u00020!¢\u0006\u0004\bO\u00105J\u0019\u0010P\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\u0002H&¢\u0006\u0004\bP\u0010QJ\u0017\u0010R\u001a\u00020\f2\u0006\u0010\t\u001a\u00020!H&¢\u0006\u0004\bR\u0010SJ\r\u0010T\u001a\u00020\u0002¢\u0006\u0004\bT\u0010UR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010VR\u0011\u0010X\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bW\u0010U¨\u0006Z"}, m150671d2 = {"Lcom/kursx/smartbook/prefs/Preferences;", "", "", "interfaceLanguage", "<init>", "(Ljava/lang/String;)V", "", "w", "()Ljava/util/Set;", C14170v8.h.f104159W, "", "J", "", "value", "H", "(Ljava/lang/String;Z)V", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "(Ljava/lang/String;Ljava/lang/String;)V", "", "E", "(Ljava/lang/String;I)V", "", "F", "(Ljava/lang/String;J)V", "defaultValue", "o", "(Ljava/lang/String;I)I", "t", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "m", "(Ljava/lang/String;Z)Z", "s", "(Ljava/lang/String;J)J", "Lcom/kursx/smartbook/prefs/SBKey;", "e", "(Lcom/kursx/smartbook/prefs/SBKey;I)I", CampaignEx.JSON_KEY_AD_K, "(Lcom/kursx/smartbook/prefs/SBKey;Z)Z", "h", "(Lcom/kursx/smartbook/prefs/SBKey;Ljava/lang/String;)Ljava/lang/String;", "Lcom/kursx/smartbook/prefs/KeyValue;", "j", "(Lcom/kursx/smartbook/prefs/KeyValue;)Z", "g", "(Lcom/kursx/smartbook/prefs/KeyValue;)Ljava/lang/String;", "", CampaignEx.JSON_KEY_AD_Q, "(Lcom/kursx/smartbook/prefs/SBKey;Ljava/lang/String;)Ljava/util/List;", "f", "(Lcom/kursx/smartbook/prefs/SBKey;J)J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/kursx/smartbook/prefs/KeyValue;)I", "I", "(Lcom/kursx/smartbook/prefs/SBKey;)V", "y", "(Lcom/kursx/smartbook/prefs/KeyValue;Ljava/lang/String;)V", "z", "(Lcom/kursx/smartbook/prefs/KeyValue;Z)V", "x", "(Lcom/kursx/smartbook/prefs/KeyValue;I)V", "B", "(Lcom/kursx/smartbook/prefs/SBKey;J)V", "D", "(Lcom/kursx/smartbook/prefs/SBKey;Z)V", "C", "(Lcom/kursx/smartbook/prefs/SBKey;Ljava/lang/String;)V", "A", "(Lcom/kursx/smartbook/prefs/SBKey;I)V", "u", "(Lcom/kursx/smartbook/prefs/SBKey;)Ljava/lang/String;", "K", "()V", "Lkotlin/text/Regex;", "regex", "c", "(Lkotlin/text/Regex;)V", "sbKey", TtmlNode.TAG_P, "(Lcom/kursx/smartbook/prefs/SBKey;)Ljava/util/List;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "i", "(Ljava/lang/String;)Ljava/lang/String;", "a", "(Lcom/kursx/smartbook/prefs/SBKey;)Z", "v", "()Ljava/lang/String;", "Ljava/lang/String;", C13832nb.f102296q, "defaultWordsTranslator", "Companion", "prefs_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public abstract class Preferences {

    /* JADX INFO: renamed from: c */
    private static final SBKey[] f112518c = {SBKey.NEW_VERSION_NAME.f112619c, SBKey.NEW_VERSION_CODE.f112618c, SBKey.SETTINGS_VERTICAL_INDENTS.f112712c, SBKey.SETTINGS_TEXT_SIZE.f112702c, SBKey.SETTINGS_THEME.f112704c, SBKey.SETTINGS_SAVE_TO_SD.f112699c, SBKey.SETTINGS_VOLUME.f112714c, SBKey.SETTINGS_TYPEFACE.f112711c, SBKey.SETTINGS_TRANSLATION_TYPEFACE.f112709c, SBKey.SETTINGS_PAGER.f112691c, SBKey.SETTINGS_LEFT.f112687c, SBKey.NOTIFICATIONS_VERSIONS.f112635c, SBKey.NOTIFICATIONS_OTHER.f112633c, SBKey.SETTINGS_AUDIO_SCROLLING.f112671c, SBKey.SETTINGS_TRANSLATION_IN_TOP.f112705c, SBKey.AUTO_BOOKMARK.f112572c, SBKey.TEXT_COLOR.f112725c, SBKey.NIGHT_TEXT_COLOR.f112630c, SBKey.BUTTONS_COLOR.f112584c, SBKey.NIGHT_BUTTONS_COLOR.f112624c, SBKey.TRANSLATED_TEXT_COLOR.f112727c, SBKey.NIGHT_TRANSLATED_TEXT_COLOR.f112631c, SBKey.BCG_COLOR.f112577c, SBKey.NIGHT_BCG_COLOR.f112621c, SBKey.SAVED_COLOR.f112665c, SBKey.NIGHT_SAVED_COLOR.f112629c, SBKey.BCG.f112576c, SBKey.NIGHT_BCG.f112620c, SBKey.IMAGE_BCG.f112605c, SBKey.NIGHT_IMAGE_BCG.f112626c, SBKey.BOOKMARK_WITH_BACKGROUND.f112580c, SBKey.SETTINGS_BOOK_ON_START.f112680c, SBKey.SETTINGS_SPACING.f112700c, SBKey.SETTINGS_VOICES.f112713c, SBKey.SETTINGS_ALIGNMENT.f112670c, SBKey.SETTINGS_BRIGHTNESS.f112681c, SBKey.SETTINGS_NIGHT_BRIGHTNESS.f112690c, SBKey.RECOMMENDATIONS_COLOR.f112655c, SBKey.NIGHT_RECOMMENDATIONS_COLOR.f112628c, SBKey.SETTINGS_ADD_SPEAKER_SWAP.f112669c, SBKey.LANGUAGE_SELECTION_HISTORY.f112607c, SBKey.TRANSLATION_LANGUAGE_SELECTION_HISTORY.f112731c, SBKey.PIN_OXFORD_LOOKUP.f112641c, SBKey.SETTINGS_HIDE_TRANSLATION_IN_PANEL.f112685c, SBKey.SETTINGS_AUTO_EXPAND_TRANSLATION.f112672c, SBKey.SLEEP_TIMER.f112721c, SBKey.SETTING_SHOW_RECOMMENDATIONS.f112718c, SBKey.SETTING_HIGHLIGHT_LEARNT.f112717c, SBKey.NIGHT_LEARNT_COLOR.f112627c, SBKey.LEARNT_COLOR.f112615c, SBKey.SETTINGS_TRANSLATION_SPEED.f112708c, SBKey.SETTINGS_PRONUNCIATIONS_DELAY.f112694c, SBKey.SETTINGS_RECOMMENDATIONS_CLICKS.f112696c, SBKey.BIONIC_COLOR.f112578c, SBKey.BIONIC_TRANSLATION_COLOR.f112579c, SBKey.SETTINGS_BIONIC_TYPEFACE.f112679c, SBKey.SETTINGS_ZH_TYPEFACE.f112715c, SBKey.SETTINGS_PAGER_BOTTOM_SPACE.f112692c};

    /* JADX INFO: renamed from: d */
    private static final SBKey[] f112519d = {SBKey.EMPHASISES.f112594c, SBKey.ONLINE_TRANSLATOR.f112637c, SBKey.SETTINGS_REVERSE_READING.f112698c, SBKey.SETTINGS_DISABLE_FB2_DIVIDING.f112683c, SBKey.SETTINGS_LINE.f112688c, SBKey.SETTINGS_NARRATOR.f112689c, SBKey.SETTINGS_TRANSLATION_PRONUNCIATION.f112706c, SBKey.SETTINGS_PRONUNCIATION_HIGHLIGHT.f112695c, SBKey.SETTINGS_AUTO_TTS_WORD.f112676c, SBKey.SETTINGS_SPEED.f112701c, SBKey.SETTINGS_REPLACE_MOD.f112697c, SBKey.SETTINGS_FRANK.f112684c, SBKey.HIDE_TRANSLATE.f112600c, SBKey.SETTINGS_HORIZONTAL_INDENTS.f112686c, SBKey.SETTINGS_TEXT_TO_SPEECH.f112703c, SBKey.SETTINGS_AUTO_TRANSLATE.f112674c, SBKey.SETTINGS_BIONIC_FUNCTION.f112677c, SBKey.SETTINGS_BIONIC_TRANSLATION.f112678c, SBKey.SETTING_BIONIC_FIXATION.f112716c};

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String interfaceLanguage;

    public Preferences(String interfaceLanguage) {
        Intrinsics.m151744j(interfaceLanguage, "interfaceLanguage");
        this.interfaceLanguage = interfaceLanguage;
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ String m104927l(Preferences preferences, SBKey sBKey, String str, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: get");
        }
        if ((i3 & 2) != 0) {
            str = "";
        }
        return preferences.m104947h(sBKey, str);
    }

    /* JADX INFO: renamed from: r */
    public static /* synthetic */ List m104928r(Preferences preferences, SBKey sBKey, String str, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getList");
        }
        if ((i3 & 2) != 0) {
            str = "";
        }
        return preferences.m104955q(sBKey, str);
    }

    /* JADX INFO: renamed from: A */
    public final void m104929A(SBKey key, int value) {
        Intrinsics.m151744j(key, "key");
        mo104933E(key.m104991a(), value);
    }

    /* JADX INFO: renamed from: B */
    public final void m104930B(SBKey key, long value) {
        Intrinsics.m151744j(key, "key");
        mo104934F(key.m104991a(), value);
    }

    /* JADX INFO: renamed from: C */
    public final void m104931C(SBKey key, String value) {
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(value, "value");
        mo104935G(key.m104991a(), value);
    }

    /* JADX INFO: renamed from: D */
    public final void m104932D(SBKey key, boolean value) {
        Intrinsics.m151744j(key, "key");
        mo104936H(key.m104991a(), value);
    }

    /* JADX INFO: renamed from: E */
    public abstract void mo104933E(String key, int value);

    /* JADX INFO: renamed from: F */
    public abstract void mo104934F(String key, long value);

    /* JADX INFO: renamed from: G */
    public abstract void mo104935G(String key, String value);

    /* JADX INFO: renamed from: H */
    public abstract void mo104936H(String key, boolean value);

    /* JADX INFO: renamed from: I */
    public final void m104937I(SBKey key) {
        Intrinsics.m151744j(key, "key");
        mo104938J(key.m104991a());
    }

    /* JADX INFO: renamed from: J */
    public abstract void mo104938J(String key);

    /* JADX INFO: renamed from: K */
    public final void m104939K() {
        for (SBKey sBKey : f112518c) {
            m104937I(sBKey);
        }
        for (String str : mo104960w()) {
            if (StringsKt.m157971R(str, SBKey.SETTINGS_VOICES.f112713c.m104991a(), false, 2, null)) {
                mo104938J(str);
            }
            for (SBKey sBKey2 : f112519d) {
                if (StringsKt.m157971R(str, sBKey2.m104991a(), false, 2, null)) {
                    mo104938J(str);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract boolean mo104940a(SBKey key);

    /* JADX INFO: renamed from: b */
    public final void m104941b(SBKey sbKey) {
        Intrinsics.m151744j(sbKey, "sbKey");
        m104942c(new Regex(sbKey.m104991a() + ".*"));
    }

    /* JADX INFO: renamed from: c */
    public final void m104942c(Regex regex) {
        Intrinsics.m151744j(regex, "regex");
        for (String str : mo104960w()) {
            if (regex.m157911i(str)) {
                mo104938J(str);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final int m104943d(KeyValue key) {
        Intrinsics.m151744j(key, "key");
        return mo104953o(key.getCom.ironsource.v8.h.W java.lang.String().m104991a(), ((Number) key.getDefaultValue()).intValue());
    }

    /* JADX INFO: renamed from: e */
    public final int m104944e(SBKey key, int defaultValue) {
        Intrinsics.m151744j(key, "key");
        return mo104953o(key.m104991a(), defaultValue);
    }

    /* JADX INFO: renamed from: f */
    public final long m104945f(SBKey key, long defaultValue) {
        Intrinsics.m151744j(key, "key");
        return mo104956s(key.m104991a(), defaultValue);
    }

    /* JADX INFO: renamed from: g */
    public final String m104946g(KeyValue key) {
        Intrinsics.m151744j(key, "key");
        return mo104957t(key.getCom.ironsource.v8.h.W java.lang.String().m104991a(), (String) key.getDefaultValue());
    }

    /* JADX INFO: renamed from: h */
    public final String m104947h(SBKey key, String defaultValue) {
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(defaultValue, "defaultValue");
        try {
            return mo104957t(key.m104991a(), defaultValue);
        } catch (ClassCastException e3) {
            Expects_androidKt.m101041c(e3, null, 2, null);
            m104937I(key);
            return defaultValue;
        }
    }

    /* JADX INFO: renamed from: i */
    public abstract String mo104948i(String key);

    /* JADX INFO: renamed from: j */
    public final boolean m104949j(KeyValue key) {
        Object objM150685b;
        Intrinsics.m151744j(key, "key");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM150685b = Result.m150685b(Boolean.valueOf(mo104951m(key.getCom.ironsource.v8.h.W java.lang.String().m104991a(), ((Boolean) key.getDefaultValue()).booleanValue())));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM150685b = Result.m150685b(ResultKt.m150694a(th));
        }
        Throwable thM150688e = Result.m150688e(objM150685b);
        if (thM150688e != null) {
            Expects_androidKt.m101040b(thM150688e, key.getCom.ironsource.v8.h.W java.lang.String().m104991a());
        }
        Object defaultValue = key.getDefaultValue();
        if (Result.m150690g(objM150685b)) {
            objM150685b = defaultValue;
        }
        return ((Boolean) objM150685b).booleanValue();
    }

    /* JADX INFO: renamed from: k */
    public final boolean m104950k(SBKey key, boolean defaultValue) {
        Intrinsics.m151744j(key, "key");
        return mo104951m(key.m104991a(), defaultValue);
    }

    /* JADX INFO: renamed from: m */
    protected abstract boolean mo104951m(String key, boolean defaultValue);

    /* JADX INFO: renamed from: n */
    public final String m104952n() {
        return !Intrinsics.m151739e(m104959v(), "ru") ? "google-word" : "yandex";
    }

    /* JADX INFO: renamed from: o */
    protected abstract int mo104953o(String key, int defaultValue);

    /* JADX INFO: renamed from: p */
    public final List m104954p(SBKey sbKey) {
        Intrinsics.m151744j(sbKey, "sbKey");
        Regex regex = new Regex(sbKey.m104991a() + ".*");
        Set setMo104960w = mo104960w();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setMo104960w) {
            if (regex.m157911i((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new SBKey((String) it.next(), null, 2, null));
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: q */
    public final List m104955q(SBKey key, String defaultValue) {
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(defaultValue, "defaultValue");
        List listO0 = StringsKt.m157995O0(mo104957t(key.m104991a(), defaultValue), new String[]{StringUtils.COMMA}, false, 0, 6, null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listO0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: s */
    protected abstract long mo104956s(String key, long defaultValue);

    /* JADX INFO: renamed from: t */
    protected abstract String mo104957t(String key, String defaultValue);

    /* JADX INFO: renamed from: u */
    public final String m104958u(SBKey key) {
        Intrinsics.m151744j(key, "key");
        try {
            return mo104948i(key.m104991a());
        } catch (ClassCastException e3) {
            Expects_androidKt.m101041c(e3, null, 2, null);
            m104937I(key);
            return null;
        }
    }

    /* JADX INFO: renamed from: v */
    public final String m104959v() {
        return m104947h(SBKey.TO_LANGUAGE_NAME.f112726c, this.interfaceLanguage);
    }

    /* JADX INFO: renamed from: w */
    public abstract Set mo104960w();

    /* JADX INFO: renamed from: x */
    public final void m104961x(KeyValue key, int value) {
        Intrinsics.m151744j(key, "key");
        m104929A(key.getCom.ironsource.v8.h.W java.lang.String(), value);
    }

    /* JADX INFO: renamed from: y */
    public final void m104962y(KeyValue key, String value) {
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(value, "value");
        m104931C(key.getCom.ironsource.v8.h.W java.lang.String(), value);
    }

    /* JADX INFO: renamed from: z */
    public final void m104963z(KeyValue key, boolean value) {
        Intrinsics.m151744j(key, "key");
        m104932D(key.getCom.ironsource.v8.h.W java.lang.String(), value);
    }
}
