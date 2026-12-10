package androidx.core.view;

import android.R;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.inputmethod.InputMethodManager;
import androidx.annotation.RequiresApi;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes6.dex */
public final class SoftwareKeyboardControllerCompat {

    /* JADX INFO: renamed from: a */
    private final Impl f35964a;

    /* JADX INFO: loaded from: classes12.dex */
    private static class Impl {
        Impl() {
        }

        /* JADX INFO: renamed from: a */
        void mo27839a() {
        }

        /* JADX INFO: renamed from: b */
        void mo27840b() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes13.dex */
    @RequiresApi
    static class Impl20 extends Impl {

        /* JADX INFO: renamed from: a */
        private final View f35965a;

        Impl20(View view) {
            this.f35965a = view;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public static /* synthetic */ void m27842d(View view) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
        }

        @Override // androidx.core.view.SoftwareKeyboardControllerCompat.Impl
        /* JADX INFO: renamed from: a */
        void mo27839a() {
            View view = this.f35965a;
            if (view != null) {
                ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.f35965a.getWindowToken(), 0);
            }
        }

        @Override // androidx.core.view.SoftwareKeyboardControllerCompat.Impl
        /* JADX INFO: renamed from: b */
        void mo27840b() {
            final View viewFindViewById = this.f35965a;
            if (viewFindViewById == null) {
                return;
            }
            if (viewFindViewById.isInEditMode() || viewFindViewById.onCheckIsTextEditor()) {
                viewFindViewById.requestFocus();
            } else {
                viewFindViewById = viewFindViewById.getRootView().findFocus();
            }
            if (viewFindViewById == null) {
                viewFindViewById = this.f35965a.getRootView().findViewById(R.id.content);
            }
            if (viewFindViewById == null || !viewFindViewById.hasWindowFocus()) {
                return;
            }
            viewFindViewById.post(new Runnable() { // from class: androidx.core.view.p
                @Override // java.lang.Runnable
                public final void run() {
                    SoftwareKeyboardControllerCompat.Impl20.m27842d(viewFindViewById);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes4.dex */
    @RequiresApi
    static class Impl30 extends Impl20 {

        /* JADX INFO: renamed from: b */
        private View f35966b;

        /* JADX INFO: renamed from: c */
        private WindowInsetsController f35967c;

        Impl30(View view) {
            super(view);
            this.f35966b = view;
        }

        Impl30(WindowInsetsController windowInsetsController) {
            super(null);
            this.f35967c = windowInsetsController;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: f */
        public static /* synthetic */ void m27844f(AtomicBoolean atomicBoolean, WindowInsetsController windowInsetsController, int i3) {
            atomicBoolean.set((i3 & 8) != 0);
        }

        @Override // androidx.core.view.SoftwareKeyboardControllerCompat.Impl20, androidx.core.view.SoftwareKeyboardControllerCompat.Impl
        /* JADX INFO: renamed from: a */
        void mo27839a() {
            View view;
            WindowInsetsController windowInsetsController = this.f35967c;
            if (windowInsetsController == null) {
                View view2 = this.f35966b;
                windowInsetsController = view2 != null ? view2.getWindowInsetsController() : null;
            }
            if (windowInsetsController == null) {
                super.mo27839a();
                return;
            }
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            WindowInsetsController.OnControllableInsetsChangedListener onControllableInsetsChangedListener = new WindowInsetsController.OnControllableInsetsChangedListener() { // from class: androidx.core.view.v
                @Override // android.view.WindowInsetsController.OnControllableInsetsChangedListener
                public final void onControllableInsetsChanged(WindowInsetsController windowInsetsController2, int i3) {
                    SoftwareKeyboardControllerCompat.Impl30.m27844f(atomicBoolean, windowInsetsController2, i3);
                }
            };
            windowInsetsController.addOnControllableInsetsChangedListener(onControllableInsetsChangedListener);
            if (!atomicBoolean.get() && (view = this.f35966b) != null) {
                ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.f35966b.getWindowToken(), 0);
            }
            windowInsetsController.removeOnControllableInsetsChangedListener(onControllableInsetsChangedListener);
            windowInsetsController.hide(WindowInsets.Type.ime());
        }

        @Override // androidx.core.view.SoftwareKeyboardControllerCompat.Impl20, androidx.core.view.SoftwareKeyboardControllerCompat.Impl
        /* JADX INFO: renamed from: b */
        void mo27840b() {
            View view = this.f35966b;
            if (view != null && Build.VERSION.SDK_INT < 33) {
                ((InputMethodManager) view.getContext().getSystemService("input_method")).isActive();
            }
            WindowInsetsController windowInsetsController = this.f35967c;
            if (windowInsetsController == null) {
                View view2 = this.f35966b;
                windowInsetsController = view2 != null ? view2.getWindowInsetsController() : null;
            }
            if (windowInsetsController != null) {
                windowInsetsController.show(WindowInsets.Type.ime());
            }
            super.mo27840b();
        }
    }

    public SoftwareKeyboardControllerCompat(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.f35964a = new Impl30(view);
        } else {
            this.f35964a = new Impl20(view);
        }
    }

    SoftwareKeyboardControllerCompat(WindowInsetsController windowInsetsController) {
        this.f35964a = new Impl30(windowInsetsController);
    }

    /* JADX INFO: renamed from: a */
    public void m27837a() {
        this.f35964a.mo27839a();
    }

    /* JADX INFO: renamed from: b */
    public void m27838b() {
        this.f35964a.mo27840b();
    }
}
