package androidx.core.os;

import android.os.Environment;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import java.io.File;

/* JADX INFO: loaded from: classes10.dex */
public final class EnvironmentCompat {

    /* JADX INFO: loaded from: classes11.dex */
    @RequiresApi
    static class Api21Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static String m27431a(File file) {
            return Environment.getExternalStorageState(file);
        }
    }
}
