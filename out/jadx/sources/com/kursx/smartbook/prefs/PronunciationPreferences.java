package com.kursx.smartbook.prefs;

import com.applovin.sdk.AppLovinMediationProvider;
import com.json.C13474fc;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b%\u0018\u0000 \u00192\u00020\u0001:\u00016B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00122\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\f¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0012¢\u0006\u0004\b\u0019\u0010\u001aJ\u0013\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00120\f¢\u0006\u0004\b\u001b\u0010\u0016J\r\u0010\u001c\u001a\u00020\u0012¢\u0006\u0004\b\u001c\u0010\u001aJ\u0013\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00120\f¢\u0006\u0004\b\u001d\u0010\u0016J\r\u0010\u001e\u001a\u00020\u0012¢\u0006\u0004\b\u001e\u0010\u001aJ\u0013\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00120\f¢\u0006\u0004\b\u001f\u0010\u0016J\r\u0010 \u001a\u00020\u0012¢\u0006\u0004\b \u0010\u001aJ\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00120\f2\b\u0010!\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00122\b\u0010!\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b$\u0010%J\u0013\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00120\f¢\u0006\u0004\b&\u0010\u0016J\r\u0010'\u001a\u00020\u0012¢\u0006\u0004\b'\u0010\u001aJ\u0013\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000f0\f¢\u0006\u0004\b(\u0010\u0016J\r\u0010)\u001a\u00020\u000f¢\u0006\u0004\b)\u0010*J\u0013\u0010+\u001a\b\u0012\u0004\u0012\u00020\u000f0\f¢\u0006\u0004\b+\u0010\u0016J\r\u0010,\u001a\u00020\u000f¢\u0006\u0004\b,\u0010*J\u001b\u0010.\u001a\b\u0012\u0004\u0012\u00020\u000f0\f2\u0006\u0010-\u001a\u00020\u000f¢\u0006\u0004\b.\u0010/J\u0015\u00100\u001a\u00020\u000f2\u0006\u0010-\u001a\u00020\u000f¢\u0006\u0004\b0\u00101J\u0013\u00102\u001a\b\u0012\u0004\u0012\u00020\u00040\f¢\u0006\u0004\b2\u0010\u0016J\r\u00103\u001a\u00020\u0004¢\u0006\u0004\b3\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00105¨\u00067"}, m150671d2 = {"Lcom/kursx/smartbook/prefs/PronunciationPreferences;", "", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "", C13474fc.c.f100190b, "<init>", "(Lcom/kursx/smartbook/prefs/Preferences;Ljava/lang/String;)V", "Lcom/kursx/smartbook/prefs/SBKey;", "sbKey", "defaultValue", "bookNameId", "Lcom/kursx/smartbook/prefs/KeyValue;", "j", "(Lcom/kursx/smartbook/prefs/SBKey;Ljava/lang/String;Ljava/lang/String;)Lcom/kursx/smartbook/prefs/KeyValue;", "", "i", "(Lcom/kursx/smartbook/prefs/SBKey;ILjava/lang/String;)Lcom/kursx/smartbook/prefs/KeyValue;", "", CampaignEx.JSON_KEY_AD_K, "(Lcom/kursx/smartbook/prefs/SBKey;ZLjava/lang/String;)Lcom/kursx/smartbook/prefs/KeyValue;", "l", "()Lcom/kursx/smartbook/prefs/KeyValue;", "m", "()Ljava/lang/String;", "c", "()Z", TtmlNode.TAG_P, "f", "x", "h", "s", "g", "isTranslatable", C13832nb.f102296q, "(Ljava/lang/Boolean;)Lcom/kursx/smartbook/prefs/KeyValue;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/Boolean;)Z", "o", "e", "r", CampaignEx.JSON_KEY_AD_Q, "()I", "u", "t", AppLovinMediationProvider.MAX, "w", "(I)Lcom/kursx/smartbook/prefs/KeyValue;", "v", "(I)I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "a", "Lcom/kursx/smartbook/prefs/Preferences;", "Ljava/lang/String;", "Companion", "prefs_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class PronunciationPreferences {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final String fileName;

    public PronunciationPreferences(Preferences prefs, String str) {
        Intrinsics.m151744j(prefs, "prefs");
        this.prefs = prefs;
        this.fileName = str;
    }

    /* JADX INFO: renamed from: i */
    private final KeyValue m104967i(SBKey sbKey, int defaultValue, String bookNameId) {
        KeyValue keyValue = new KeyValue(sbKey, Integer.valueOf(defaultValue));
        if (!(bookNameId != null)) {
            return keyValue;
        }
        SBKey sBKey = keyValue.getCom.ironsource.v8.h.W java.lang.String();
        if (bookNameId != null) {
            return new KeyValue(sBKey.m104992b(bookNameId), Integer.valueOf(this.prefs.m104944e(keyValue.getCom.ironsource.v8.h.W java.lang.String(), ((Number) keyValue.getDefaultValue()).intValue())));
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    /* JADX INFO: renamed from: j */
    private final KeyValue m104968j(SBKey sbKey, String defaultValue, String bookNameId) {
        KeyValue keyValue = new KeyValue(sbKey, defaultValue);
        if (!(bookNameId != null)) {
            return keyValue;
        }
        SBKey sBKey = keyValue.getCom.ironsource.v8.h.W java.lang.String();
        if (bookNameId != null) {
            return new KeyValue(sBKey.m104992b(bookNameId), this.prefs.m104947h(keyValue.getCom.ironsource.v8.h.W java.lang.String(), (String) keyValue.getDefaultValue()));
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    /* JADX INFO: renamed from: k */
    private final KeyValue m104969k(SBKey sbKey, boolean defaultValue, String bookNameId) {
        KeyValue keyValue = new KeyValue(sbKey, Boolean.valueOf(defaultValue));
        if (!(bookNameId != null)) {
            return keyValue;
        }
        SBKey sBKey = keyValue.getCom.ironsource.v8.h.W java.lang.String();
        if (bookNameId != null) {
            return new KeyValue(sBKey.m104992b(bookNameId), Boolean.valueOf(this.prefs.m104950k(keyValue.getCom.ironsource.v8.h.W java.lang.String(), ((Boolean) keyValue.getDefaultValue()).booleanValue())));
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    /* JADX INFO: renamed from: a */
    public final String m104970a() {
        return this.prefs.m104946g(m104971b());
    }

    /* JADX INFO: renamed from: b */
    public final KeyValue m104971b() {
        return m104968j(SBKey.SETTINGS_PRONUNCIATIONS_DELAY.f112694c, "0", this.fileName);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m104972c() {
        return !Intrinsics.m151739e(m104979m(), "disabled");
    }

    /* JADX INFO: renamed from: d */
    public final boolean m104973d(Boolean isTranslatable) {
        return this.prefs.m104949j(m104980n(isTranslatable));
    }

    /* JADX INFO: renamed from: e */
    public final boolean m104974e() {
        return this.prefs.m104949j(m104981o());
    }

    /* JADX INFO: renamed from: f */
    public final boolean m104975f() {
        return this.prefs.m104949j(m104982p());
    }

    /* JADX INFO: renamed from: g */
    public final boolean m104976g() {
        return this.prefs.m104949j(m104985s());
    }

    /* JADX INFO: renamed from: h */
    public final boolean m104977h() {
        return this.prefs.m104949j(m104990x());
    }

    /* JADX INFO: renamed from: l */
    public final KeyValue m104978l() {
        KeyValue keyValue = new KeyValue(SBKey.SETTINGS_NARRATOR.f112689c, "disabled");
        if (!(this.fileName != null)) {
            return keyValue;
        }
        SBKey sBKey = keyValue.getCom.ironsource.v8.h.W java.lang.String();
        String str = this.fileName;
        if (str != null) {
            return new KeyValue(sBKey.m104992b(str), this.prefs.m104947h(keyValue.getCom.ironsource.v8.h.W java.lang.String(), (String) keyValue.getDefaultValue()));
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    /* JADX INFO: renamed from: m */
    public final String m104979m() {
        return this.prefs.m104946g(m104978l());
    }

    /* JADX INFO: renamed from: n */
    public final KeyValue m104980n(Boolean isTranslatable) {
        return m104969k(SBKey.SETTINGS_TEXT_TO_SPEECH.f112703c, !Intrinsics.m151739e(isTranslatable, Boolean.FALSE), this.fileName);
    }

    /* JADX INFO: renamed from: o */
    public final KeyValue m104981o() {
        return m104969k(SBKey.SETTINGS_TRANSLATION_PRONUNCIATION.f112706c, false, this.fileName);
    }

    /* JADX INFO: renamed from: p */
    public final KeyValue m104982p() {
        return m104969k(SBKey.SETTINGS_PRONUNCIATION_HIGHLIGHT.f112695c, false, this.fileName);
    }

    /* JADX INFO: renamed from: q */
    public final int m104983q() {
        return this.prefs.m104943d(m104984r());
    }

    /* JADX INFO: renamed from: r */
    public final KeyValue m104984r() {
        return m104967i(SBKey.SETTINGS_SPEED.f112701c, 5, this.fileName);
    }

    /* JADX INFO: renamed from: s */
    public final KeyValue m104985s() {
        return m104969k(SBKey.SETTINGS_AUTO_TTS_TEXT.f112675c, false, this.fileName);
    }

    /* JADX INFO: renamed from: t */
    public final int m104986t() {
        return this.prefs.m104943d(m104987u());
    }

    /* JADX INFO: renamed from: u */
    public final KeyValue m104987u() {
        return m104967i(SBKey.SETTINGS_TRANSLATION_SPEED.f112708c, 5, this.fileName);
    }

    /* JADX INFO: renamed from: v */
    public final int m104988v(int max) {
        return this.prefs.m104943d(m104989w(max));
    }

    /* JADX INFO: renamed from: w */
    public final KeyValue m104989w(int max) {
        return m104967i(SBKey.SETTINGS_VOLUME.f112714c, max, this.fileName);
    }

    /* JADX INFO: renamed from: x */
    public final KeyValue m104990x() {
        return m104969k(SBKey.SETTINGS_AUTO_TTS_WORD.f112676c, false, this.fileName);
    }
}
