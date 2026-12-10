package com.kursx.smartbook.prefs;

import com.json.C13474fc;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\r¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\r¢\u0006\u0004\b\u0014\u0010\u0011J\r\u0010\u0015\u001a\u00020\n¢\u0006\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0016R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0017¨\u0006\u0018"}, m150671d2 = {"Lcom/kursx/smartbook/prefs/InterfacePreferences;", "", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "", C13474fc.c.f100190b, "<init>", "(Lcom/kursx/smartbook/prefs/Preferences;Ljava/lang/String;)V", "Lcom/kursx/smartbook/prefs/SBKey;", "sbKey", "", "defaultValue", "bookNameId", "Lcom/kursx/smartbook/prefs/KeyValue;", "e", "(Lcom/kursx/smartbook/prefs/SBKey;ZLjava/lang/String;)Lcom/kursx/smartbook/prefs/KeyValue;", "a", "()Lcom/kursx/smartbook/prefs/KeyValue;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "Lcom/kursx/smartbook/prefs/Preferences;", "Ljava/lang/String;", "prefs_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class InterfacePreferences {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final String fileName;

    public InterfacePreferences(Preferences prefs, String str) {
        Intrinsics.m151744j(prefs, "prefs");
        this.prefs = prefs;
        this.fileName = str;
    }

    /* JADX INFO: renamed from: e */
    private final KeyValue m104869e(SBKey sbKey, boolean defaultValue, String bookNameId) {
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
    public final KeyValue m104870a() {
        return m104869e(SBKey.HIDE_TRANSLATE.f112600c, false, this.fileName);
    }

    /* JADX INFO: renamed from: b */
    public final KeyValue m104871b() {
        return m104869e(SBKey.SETTINGS_HORIZONTAL_INDENTS.f112686c, true, this.fileName);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m104872c() {
        return this.prefs.m104949j(m104871b());
    }

    /* JADX INFO: renamed from: d */
    public final boolean m104873d() {
        return this.prefs.m104949j(m104870a());
    }
}
