package com.kursx.smartbook.shared;

import android.content.Context;
import android.content.res.Resources;
import com.kursx.smartbook.prefs.KeyValue;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.pddstudio.preferences.encrypted.EncryptedPreferences;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u000b¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u000b¢\u0006\u0004\b\u0017\u0010\u0016J\r\u0010\u0018\u001a\u00020\u0012¢\u0006\u0004\b\u0018\u0010\u0003R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\f\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010$\u001a\u00020\u001e8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0017\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006%"}, m150671d2 = {"Lcom/kursx/smartbook/shared/SBResources;", "", "<init>", "()V", "Landroid/content/res/Resources;", "resources", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "", "h", "(Landroid/content/res/Resources;Lcom/kursx/smartbook/prefs/Preferences;)Z", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/content/res/Resources;Lcom/kursx/smartbook/prefs/Preferences;)I", "i", "(Landroid/content/res/Resources;)Z", "Landroid/content/Context;", "context", "", "g", "(Landroid/content/Context;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()I", "c", "a", "Landroid/content/res/Resources;", "f", "()Landroid/content/res/Resources;", CampaignEx.JSON_KEY_AD_K, "(Landroid/content/res/Resources;)V", "Lcom/pddstudio/preferences/encrypted/EncryptedPreferences;", "Lcom/pddstudio/preferences/encrypted/EncryptedPreferences;", "e", "()Lcom/pddstudio/preferences/encrypted/EncryptedPreferences;", "j", "(Lcom/pddstudio/preferences/encrypted/EncryptedPreferences;)V", "encryptedPreferences", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class SBResources {

    /* JADX INFO: renamed from: a */
    public static final SBResources f117956a = new SBResources();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static Resources resources;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static EncryptedPreferences encryptedPreferences;

    private SBResources() {
    }

    /* JADX INFO: renamed from: a */
    public final void m108440a() {
        m108444e().m119166l().m119185f("code_462", 0).m119183a();
        m108444e().m119166l().m119185f("code_262", 0).m119183a();
    }

    /* JADX INFO: renamed from: b */
    public final int m108441b(Resources resources2, Preferences prefs) {
        Intrinsics.m151744j(resources2, "resources");
        Intrinsics.m151744j(prefs, "prefs");
        return m108448i(resources2) ? prefs.m104943d(new KeyValue(SBKey.NIGHT_BCG.f112620c, 0)) : prefs.m104943d(new KeyValue(SBKey.BCG.f112576c, 0));
    }

    /* JADX INFO: renamed from: c */
    public final int m108442c() {
        return m108444e().m119169q("code_262", 0);
    }

    /* JADX INFO: renamed from: d */
    public final int m108443d() {
        return m108444e().m119169q("code_462", 0);
    }

    /* JADX INFO: renamed from: e */
    public final EncryptedPreferences m108444e() {
        EncryptedPreferences encryptedPreferences2 = encryptedPreferences;
        if (encryptedPreferences2 != null) {
            return encryptedPreferences2;
        }
        Intrinsics.m151734B("encryptedPreferences");
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final Resources m108445f() {
        Resources resources2 = resources;
        if (resources2 != null) {
            return resources2;
        }
        Intrinsics.m151734B("resources");
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final void m108446g(Context context) {
        Intrinsics.m151744j(context, "context");
        m108449j(new EncryptedPreferences.Builder(context).m119178g("PERSONAL_DATA").m119177f());
        m108450k(context.getResources());
    }

    /* JADX INFO: renamed from: h */
    public final boolean m108447h(Resources resources2, Preferences prefs) {
        Intrinsics.m151744j(resources2, "resources");
        Intrinsics.m151744j(prefs, "prefs");
        return m108448i(resources2) ? prefs.m104949j(new KeyValue(SBKey.NIGHT_IMAGE_BCG.f112626c, Boolean.FALSE)) : prefs.m104949j(new KeyValue(SBKey.IMAGE_BCG.f112605c, Boolean.FALSE));
    }

    /* JADX INFO: renamed from: i */
    public final boolean m108448i(Resources resources2) {
        Intrinsics.m151744j(resources2, "resources");
        return (resources2.getConfiguration().uiMode & 48) == 32;
    }

    /* JADX INFO: renamed from: j */
    public final void m108449j(EncryptedPreferences encryptedPreferences2) {
        Intrinsics.m151744j(encryptedPreferences2, "<set-?>");
        encryptedPreferences = encryptedPreferences2;
    }

    /* JADX INFO: renamed from: k */
    public final void m108450k(Resources resources2) {
        Intrinsics.m151744j(resources2, "<set-?>");
        resources = resources2;
    }
}
