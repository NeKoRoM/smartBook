package androidx.core.app;

import android.app.Dialog;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes5.dex */
public class DialogCompat {

    /* JADX INFO: loaded from: classes9.dex */
    @RequiresApi
    static class Api28Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static <T> T m26419a(Dialog dialog, int i3) {
            return (T) dialog.requireViewById(i3);
        }
    }
}
