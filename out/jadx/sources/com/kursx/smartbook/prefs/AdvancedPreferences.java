package com.kursx.smartbook.prefs;

import com.json.C13474fc;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0014\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\f¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000f0\f¢\u0006\u0004\b\u0016\u0010\u0015J\r\u0010\u0017\u001a\u00020\u000f¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000f0\f¢\u0006\u0004\b\u0019\u0010\u0015J\r\u0010\u001a\u001a\u00020\u000f¢\u0006\u0004\b\u001a\u0010\u0018J\r\u0010\u001b\u001a\u00020\u000f¢\u0006\u0004\b\u001b\u0010\u0018J\u0013\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000f0\f¢\u0006\u0004\b\u001c\u0010\u0015J\r\u0010\u001d\u001a\u00020\u000f¢\u0006\u0004\b\u001d\u0010\u0018J\u0013\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000f0\f¢\u0006\u0004\b\u001e\u0010\u0015J\r\u0010\u001f\u001a\u00020\u000f¢\u0006\u0004\b\u001f\u0010\u0018J\r\u0010 \u001a\u00020\u000f¢\u0006\u0004\b \u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010!R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\"¨\u0006#"}, m150671d2 = {"Lcom/kursx/smartbook/prefs/AdvancedPreferences;", "", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "", C13474fc.c.f100190b, "<init>", "(Lcom/kursx/smartbook/prefs/Preferences;Ljava/lang/String;)V", "Lcom/kursx/smartbook/prefs/SBKey;", "sbKey", "", "defaultValue", "Lcom/kursx/smartbook/prefs/KeyValue;", CampaignEx.JSON_KEY_AD_K, "(Lcom/kursx/smartbook/prefs/SBKey;I)Lcom/kursx/smartbook/prefs/KeyValue;", "", "l", "(Lcom/kursx/smartbook/prefs/SBKey;Z)Lcom/kursx/smartbook/prefs/KeyValue;", "a", "()I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/kursx/smartbook/prefs/KeyValue;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "g", "()Z", "c", "f", "e", C13832nb.f102296q, "j", "m", "i", "h", "Lcom/kursx/smartbook/prefs/Preferences;", "Ljava/lang/String;", "prefs_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AdvancedPreferences {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final String fileName;

    public AdvancedPreferences(Preferences prefs, String str) {
        Intrinsics.m151744j(prefs, "prefs");
        this.prefs = prefs;
        this.fileName = str;
    }

    /* JADX INFO: renamed from: k */
    private final KeyValue m104855k(SBKey sbKey, int defaultValue) {
        KeyValue keyValue = new KeyValue(sbKey, Integer.valueOf(defaultValue));
        if (!(this.fileName != null)) {
            return keyValue;
        }
        SBKey key = keyValue.getCom.ironsource.v8.h.W java.lang.String();
        String str = this.fileName;
        if (str != null) {
            return new KeyValue(key.m104992b(str), Integer.valueOf(this.prefs.m104944e(keyValue.getCom.ironsource.v8.h.W java.lang.String(), ((Number) keyValue.getDefaultValue()).intValue())));
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    /* JADX INFO: renamed from: l */
    private final KeyValue m104856l(SBKey sbKey, boolean defaultValue) {
        KeyValue keyValue = new KeyValue(sbKey, Boolean.valueOf(defaultValue));
        if (!(this.fileName != null)) {
            return keyValue;
        }
        SBKey key = keyValue.getCom.ironsource.v8.h.W java.lang.String();
        String str = this.fileName;
        if (str != null) {
            return new KeyValue(key.m104992b(str), Boolean.valueOf(this.prefs.m104950k(keyValue.getCom.ironsource.v8.h.W java.lang.String(), ((Boolean) keyValue.getDefaultValue()).booleanValue())));
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    /* JADX INFO: renamed from: a */
    public final int m104857a() {
        return this.prefs.m104943d(m104858b());
    }

    /* JADX INFO: renamed from: b */
    public final KeyValue m104858b() {
        return m104855k(SBKey.SETTING_BIONIC_FIXATION.f112716c, 5);
    }

    /* JADX INFO: renamed from: c */
    public final KeyValue m104859c() {
        return m104856l(SBKey.SETTINGS_BIONIC_FUNCTION.f112677c, false);
    }

    /* JADX INFO: renamed from: d */
    public final KeyValue m104860d() {
        return m104856l(SBKey.SETTINGS_BIONIC_TRANSLATION.f112678c, false);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m104861e() {
        List listM104954p = this.prefs.m104954p(SBKey.SETTINGS_BIONIC_FUNCTION.f112677c);
        if ((listM104954p instanceof Collection) && listM104954p.isEmpty()) {
            return false;
        }
        Iterator it = listM104954p.iterator();
        while (it.hasNext()) {
            if (this.prefs.m104950k((SBKey) it.next(), false)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m104862f() {
        return this.prefs.m104949j(m104859c());
    }

    /* JADX INFO: renamed from: g */
    public final boolean m104863g() {
        return this.prefs.m104949j(m104860d());
    }

    /* JADX INFO: renamed from: h */
    public final boolean m104864h() {
        return this.prefs.m104958u(SBKey.SETTINGS_PAGER.f112691c) != null;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m104865i() {
        return this.prefs.m104949j(m104867m());
    }

    /* JADX INFO: renamed from: j */
    public final boolean m104866j() {
        return this.prefs.m104949j(m104868n());
    }

    /* JADX INFO: renamed from: m */
    public final KeyValue m104867m() {
        return m104856l(SBKey.SETTINGS_FRANK.f112684c, false);
    }

    /* JADX INFO: renamed from: n */
    public final KeyValue m104868n() {
        return m104856l(SBKey.SETTINGS_REPLACE_MOD.f112697c, false);
    }
}
