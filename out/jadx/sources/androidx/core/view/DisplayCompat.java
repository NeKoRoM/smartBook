package androidx.core.view;

import android.view.Display;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes8.dex */
public final class DisplayCompat {

    /* JADX INFO: loaded from: classes4.dex */
    @RequiresApi
    static class Api23Impl {
    }

    public static final class ModeCompat {

        /* JADX INFO: loaded from: classes4.dex */
        @RequiresApi
        static class Api23Impl {
            @DoNotInline
            /* JADX INFO: renamed from: a */
            static int m27730a(Display.Mode mode) {
                return mode.getPhysicalHeight();
            }

            @DoNotInline
            /* JADX INFO: renamed from: b */
            static int m27731b(Display.Mode mode) {
                return mode.getPhysicalWidth();
            }
        }
    }
}
