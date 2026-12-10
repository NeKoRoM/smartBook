package androidx.core.database;

import android.database.CursorWindow;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes4.dex */
public final class CursorWindowCompat {

    @RequiresApi
    static class Api28Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static CursorWindow m27062a(String str, long j3) {
            return new CursorWindow(str, j3);
        }
    }
}
