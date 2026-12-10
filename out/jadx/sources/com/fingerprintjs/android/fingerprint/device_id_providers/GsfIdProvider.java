package com.fingerprintjs.android.fingerprint.device_id_providers;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import com.fingerprintjs.android.fingerprint.tools.ExceptionSafeExecutorKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, m150671d2 = {"Lcom/fingerprintjs/android/fingerprint/device_id_providers/GsfIdProvider;", "", "Landroid/content/ContentResolver;", "contentResolver", "<init>", "(Landroid/content/ContentResolver;)V", "", "c", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "a", "Landroid/content/ContentResolver;", "fingerprint_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class GsfIdProvider {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final ContentResolver contentResolver;

    public GsfIdProvider(ContentResolver contentResolver) {
        Intrinsics.m151744j(contentResolver, "contentResolver");
        this.contentResolver = contentResolver;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public final String m65864c() {
        String str = null;
        try {
            Cursor cursorQuery = this.contentResolver.query(Uri.parse("content://com.google.android.gsf.gservices"), null, null, new String[]{"android_id"}, null);
            if (cursorQuery == null) {
                return null;
            }
            if (!cursorQuery.moveToFirst() || cursorQuery.getColumnCount() < 2) {
                cursorQuery.close();
            } else {
                try {
                    String string = cursorQuery.getString(1);
                    Intrinsics.m151743i(string, "cursor.getString(1)");
                    String hexString = Long.toHexString(Long.parseLong(string));
                    cursorQuery.close();
                    str = hexString;
                } catch (NumberFormatException unused) {
                    cursorQuery.close();
                }
            }
        } catch (Exception unused2) {
        }
        return str;
    }

    /* JADX INFO: renamed from: b */
    public final String m65865b() {
        return (String) ExceptionSafeExecutorKt.m66378a(new Function0<String>() { // from class: com.fingerprintjs.android.fingerprint.device_id_providers.GsfIdProvider$getGsfAndroidId$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return this.f71823g.m65864c();
            }
        }, "");
    }
}
