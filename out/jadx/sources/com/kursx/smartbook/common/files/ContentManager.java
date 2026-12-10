package com.kursx.smartbook.common.files;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p400io.ByteStreamsKt;
import kotlin.p400io.CloseableKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ6\u0010\u000e\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\f0\u000bH\u0086@¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m150671d2 = {"Lcom/kursx/smartbook/common/files/ContentManager;", "", "<init>", "()V", "Landroid/net/Uri;", "uri", "Landroid/content/Context;", "context", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/net/Uri;Landroid/content/Context;)Ljava/lang/String;", "Lkotlin/Function1;", "Ljava/io/File;", "destination", "c", "(Landroid/net/Uri;Landroid/content/Context;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/io/InputStream;", "inputStream", C14170v8.h.f104164b, "", "a", "(Ljava/io/InputStream;Ljava/io/File;)V", "common_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class ContentManager {

    /* JADX INFO: renamed from: a */
    public static final ContentManager f107101a = new ContentManager();

    private ContentManager() {
    }

    /* JADX INFO: renamed from: a */
    public final void m101079a(InputStream inputStream, File file) {
        Intrinsics.m151744j(inputStream, "inputStream");
        Intrinsics.m151744j(file, "file");
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            ByteStreamsKt.m151478b(inputStream, fileOutputStream, 0, 2, null);
            CloseableKt.m151481a(fileOutputStream, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.m151481a(fileOutputStream, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final String m101080b(Uri uri, Context context) {
        Intrinsics.m151744j(uri, "uri");
        Intrinsics.m151744j(context, "context");
        try {
            Cursor cursorQuery = context.getContentResolver().query(uri, null, null, null, null);
            if (cursorQuery != null) {
                try {
                    int columnIndex = cursorQuery.getColumnIndex("_display_name");
                    if (cursorQuery.moveToFirst() && columnIndex != -1) {
                        String string = cursorQuery.getString(columnIndex);
                        CloseableKt.m151481a(cursorQuery, null);
                        return string;
                    }
                    Unit unit = Unit.f175455a;
                    CloseableKt.m151481a(cursorQuery, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.m151481a(cursorQuery, th);
                        throw th2;
                    }
                }
            }
        } catch (IllegalArgumentException e3) {
            e3.printStackTrace();
        } catch (NullPointerException e4) {
            e4.printStackTrace();
        } catch (SecurityException e5) {
            e5.printStackTrace();
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final Object m101081c(Uri uri, Context context, Function1 function1, Continuation continuation) {
        return BuildersKt.m158288g(Dispatchers.m158454b(), new ContentManager$importContent$2(context, uri, function1, null), continuation);
    }
}
