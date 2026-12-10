package androidx.core.view;

import android.view.Menu;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes3.dex */
public final class MenuCompat {

    /* JADX INFO: loaded from: classes12.dex */
    @RequiresApi
    static class Api28Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static void m27764a(Menu menu, boolean z2) {
            menu.setGroupDividerEnabled(z2);
        }
    }
}
