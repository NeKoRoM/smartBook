package com.kursx.smartbook.dictionary;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import com.kursx.smartbook.common.ContextExtensionsKt;
import com.kursx.smartbook.p211db.dao.p212sb.SBWordsDao;
import com.kursx.smartbook.p211db.dao.p213sd.SDWordsDao;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.LoggerKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\n\u0018\u0000 #2\u00020\u0001:\u0001$B+\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\r\u0010\u0019\u001a\u0004\b\u0012\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u001b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0010\u0010\u001cR\u0016\u0010 \u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010\"\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\u001f¨\u0006%"}, m150671d2 = {"Lcom/kursx/smartbook/dictionary/SDSynchronization;", "", "Landroid/content/Context;", "context", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/db/dao/sd/SDWordsDao;", "sdEnDao", "Lcom/kursx/smartbook/db/dao/sb/SBWordsDao;", "sbEnDao", "<init>", "(Landroid/content/Context;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/db/dao/sd/SDWordsDao;Lcom/kursx/smartbook/db/dao/sb/SBWordsDao;)V", "", "c", "()Z", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lcom/kursx/smartbook/prefs/Preferences;", "getPrefs", "()Lcom/kursx/smartbook/prefs/Preferences;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/kursx/smartbook/db/dao/sd/SDWordsDao;", "()Lcom/kursx/smartbook/db/dao/sd/SDWordsDao;", "Lcom/kursx/smartbook/db/dao/sb/SBWordsDao;", "()Lcom/kursx/smartbook/db/dao/sb/SBWordsDao;", "", "I", "actualSDBuild", "e", "Z", "isVersionAvailable", "f", "permission", "g", "Companion", "dictionary_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SDSynchronization {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final SDWordsDao sdEnDao;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final SBWordsDao sbEnDao;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final int actualSDBuild;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private boolean isVersionAvailable;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private boolean permission;

    public SDSynchronization(Context context, Preferences prefs, SDWordsDao sdEnDao, SBWordsDao sbEnDao) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(sdEnDao, "sdEnDao");
        Intrinsics.m151744j(sbEnDao, "sbEnDao");
        this.prefs = prefs;
        this.sdEnDao = sdEnDao;
        this.sbEnDao = sbEnDao;
        this.actualSDBuild = 404;
        int i3 = Build.VERSION.SDK_INT;
        boolean z2 = true;
        if (i3 < 30) {
            try {
                PackageInfo packageInfoM101030b = ContextExtensionsKt.m101030b(context, "kurs.englishteacher", 0);
                this.isVersionAvailable = (i3 >= 28 ? packageInfoM101030b.getLongVersionCode() : (long) packageInfoM101030b.versionCode) >= ((long) 404);
            } catch (PackageManager.NameNotFoundException unused) {
            }
        } else {
            try {
                Cursor cursorQuery = context.getContentResolver().query(Uri.parse("content://kurs.englishteacher/version"), null, null, null, null);
                if (cursorQuery != null && cursorQuery.moveToFirst()) {
                    int columnIndex = cursorQuery.getColumnIndex("version");
                    if (columnIndex >= 0) {
                        this.isVersionAvailable = cursorQuery.getInt(columnIndex) >= 404;
                    }
                    cursorQuery.close();
                }
            } catch (NullPointerException e3) {
                try {
                    LoggerKt.m108356c(e3, null, 2, null);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            } catch (SecurityException e4) {
                try {
                    LoggerKt.m108356c(e4, null, 2, null);
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            }
        }
        if (Build.VERSION.SDK_INT >= 23 && context.checkSelfPermission("kurs.englishteacher.READ_WRITE") != 0) {
            z2 = false;
        }
        this.permission = z2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final SBWordsDao getSbEnDao() {
        return this.sbEnDao;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final SDWordsDao getSdEnDao() {
        return this.sdEnDao;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m102266c() {
        return this.permission && this.isVersionAvailable;
    }

    /* JADX INFO: renamed from: d */
    public final Object m102267d(Context context, Continuation continuation) {
        if (this.isVersionAvailable) {
            Object objM158288g = BuildersKt.m158288g(Dispatchers.m158454b(), new SDSynchronization$synchronize$2(this, null), continuation);
            return objM158288g == IntrinsicsKt.m151432f() ? objM158288g : Unit.f175455a;
        }
        ContextExtensionsKt.m101034f(context, "Update SmartDictionary and restart applications", 0, 2, null);
        return Unit.f175455a;
    }
}
