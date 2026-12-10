package com.yandex.div.internal.util;

import android.database.Cursor;
import com.yandex.div.core.annotations.InternalApi;

/* JADX INFO: loaded from: classes5.dex */
@InternalApi
public final class IOUtils {
    /* JADX INFO: renamed from: a */
    public static void m123532a(Cursor cursor) {
        if (cursor == null || cursor.isClosed()) {
            return;
        }
        cursor.close();
    }
}
