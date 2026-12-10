package androidx.core.view;

import android.view.WindowInsetsAnimationController;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes12.dex */
public final class WindowInsetsAnimationControllerCompat {

    /* JADX INFO: renamed from: a */
    private final Impl f36053a;

    private static class Impl {
        Impl() {
        }
    }

    @RequiresApi
    private static class Impl30 extends Impl {

        /* JADX INFO: renamed from: a */
        private final WindowInsetsAnimationController f36054a;

        Impl30(WindowInsetsAnimationController windowInsetsAnimationController) {
            this.f36054a = windowInsetsAnimationController;
        }
    }

    WindowInsetsAnimationControllerCompat(WindowInsetsAnimationController windowInsetsAnimationController) {
        this.f36053a = new Impl30(windowInsetsAnimationController);
    }
}
