package androidx.core.view;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsAnimationControlListener;
import android.view.WindowInsetsAnimationController;
import android.view.WindowInsetsController;
import androidx.annotation.RequiresApi;
import androidx.collection.SimpleArrayMap;
import com.json.mediationsdk.metadata.C13781a;
import okio.Segment;

/* JADX INFO: loaded from: classes14.dex */
public final class WindowInsetsControllerCompat {

    /* JADX INFO: renamed from: a */
    private final Impl f36088a;

    private static class Impl {
        Impl() {
        }

        /* JADX INFO: renamed from: a */
        void mo28267a(int i3) {
        }

        /* JADX INFO: renamed from: b */
        public boolean mo28268b() {
            return false;
        }

        /* JADX INFO: renamed from: c */
        public void mo28269c(boolean z2) {
        }

        /* JADX INFO: renamed from: d */
        public void mo28270d(boolean z2) {
        }

        /* JADX INFO: renamed from: e */
        void mo28271e(int i3) {
        }

        /* JADX INFO: renamed from: f */
        void mo28272f(int i3) {
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    @RequiresApi
    private static class Impl20 extends Impl {

        /* JADX INFO: renamed from: a */
        protected final Window f36089a;

        /* JADX INFO: renamed from: b */
        private final SoftwareKeyboardControllerCompat f36090b;

        Impl20(Window window, SoftwareKeyboardControllerCompat softwareKeyboardControllerCompat) {
            this.f36089a = window;
            this.f36090b = softwareKeyboardControllerCompat;
        }

        /* JADX INFO: renamed from: g */
        private void m28273g(int i3) {
            if (i3 == 1) {
                m28275h(4);
            } else if (i3 == 2) {
                m28275h(2);
            } else {
                if (i3 != 8) {
                    return;
                }
                this.f36090b.m27837a();
            }
        }

        /* JADX INFO: renamed from: j */
        private void m28274j(int i3) {
            if (i3 == 1) {
                m28277k(4);
                m28278l(1024);
            } else if (i3 == 2) {
                m28277k(2);
            } else {
                if (i3 != 8) {
                    return;
                }
                this.f36090b.m27838b();
            }
        }

        @Override // androidx.core.view.WindowInsetsControllerCompat.Impl
        /* JADX INFO: renamed from: a */
        void mo28267a(int i3) {
            for (int i4 = 1; i4 <= 256; i4 <<= 1) {
                if ((i3 & i4) != 0) {
                    m28273g(i4);
                }
            }
        }

        @Override // androidx.core.view.WindowInsetsControllerCompat.Impl
        /* JADX INFO: renamed from: e */
        void mo28271e(int i3) {
            if (i3 == 0) {
                m28277k(6144);
                return;
            }
            if (i3 == 1) {
                m28277k(4096);
                m28275h(C13781a.f101803n);
            } else {
                if (i3 != 2) {
                    return;
                }
                m28277k(C13781a.f101803n);
                m28275h(4096);
            }
        }

        @Override // androidx.core.view.WindowInsetsControllerCompat.Impl
        /* JADX INFO: renamed from: f */
        void mo28272f(int i3) {
            for (int i4 = 1; i4 <= 256; i4 <<= 1) {
                if ((i3 & i4) != 0) {
                    m28274j(i4);
                }
            }
        }

        /* JADX INFO: renamed from: h */
        protected void m28275h(int i3) {
            View decorView = this.f36089a.getDecorView();
            decorView.setSystemUiVisibility(i3 | decorView.getSystemUiVisibility());
        }

        /* JADX INFO: renamed from: i */
        protected void m28276i(int i3) {
            this.f36089a.addFlags(i3);
        }

        /* JADX INFO: renamed from: k */
        protected void m28277k(int i3) {
            View decorView = this.f36089a.getDecorView();
            decorView.setSystemUiVisibility((~i3) & decorView.getSystemUiVisibility());
        }

        /* JADX INFO: renamed from: l */
        protected void m28278l(int i3) {
            this.f36089a.clearFlags(i3);
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @RequiresApi
    private static class Impl23 extends Impl20 {
        Impl23(Window window, SoftwareKeyboardControllerCompat softwareKeyboardControllerCompat) {
            super(window, softwareKeyboardControllerCompat);
        }

        @Override // androidx.core.view.WindowInsetsControllerCompat.Impl
        /* JADX INFO: renamed from: b */
        public boolean mo28268b() {
            return (this.f36089a.getDecorView().getSystemUiVisibility() & Segment.SIZE) != 0;
        }

        @Override // androidx.core.view.WindowInsetsControllerCompat.Impl
        /* JADX INFO: renamed from: d */
        public void mo28270d(boolean z2) {
            if (!z2) {
                m28277k(Segment.SIZE);
                return;
            }
            m28278l(67108864);
            m28276i(Integer.MIN_VALUE);
            m28275h(Segment.SIZE);
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @RequiresApi
    private static class Impl26 extends Impl23 {
        Impl26(Window window, SoftwareKeyboardControllerCompat softwareKeyboardControllerCompat) {
            super(window, softwareKeyboardControllerCompat);
        }

        @Override // androidx.core.view.WindowInsetsControllerCompat.Impl
        /* JADX INFO: renamed from: c */
        public void mo28269c(boolean z2) {
            if (!z2) {
                m28277k(16);
                return;
            }
            m28278l(134217728);
            m28276i(Integer.MIN_VALUE);
            m28275h(16);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @RequiresApi
    private static class Impl30 extends Impl {

        /* JADX INFO: renamed from: a */
        final WindowInsetsControllerCompat f36091a;

        /* JADX INFO: renamed from: b */
        final WindowInsetsController f36092b;

        /* JADX INFO: renamed from: c */
        final SoftwareKeyboardControllerCompat f36093c;

        /* JADX INFO: renamed from: d */
        private final SimpleArrayMap f36094d;

        /* JADX INFO: renamed from: e */
        protected Window f36095e;

        /* JADX INFO: renamed from: androidx.core.view.WindowInsetsControllerCompat$Impl30$1 */
        /* JADX INFO: loaded from: classes14.dex */
        class WindowInsetsAnimationControlListenerC20441 implements WindowInsetsAnimationControlListener {

            /* JADX INFO: renamed from: b */
            private WindowInsetsAnimationControllerCompat f36096b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ WindowInsetsAnimationControlListenerCompat f36097c;

            @Override // android.view.WindowInsetsAnimationControlListener
            public void onCancelled(WindowInsetsAnimationController windowInsetsAnimationController) {
                this.f36097c.m28179a(windowInsetsAnimationController == null ? null : this.f36096b);
            }

            @Override // android.view.WindowInsetsAnimationControlListener
            public void onFinished(WindowInsetsAnimationController windowInsetsAnimationController) {
                this.f36097c.m28181c(this.f36096b);
            }

            @Override // android.view.WindowInsetsAnimationControlListener
            public void onReady(WindowInsetsAnimationController windowInsetsAnimationController, int i3) {
                WindowInsetsAnimationControllerCompat windowInsetsAnimationControllerCompat = new WindowInsetsAnimationControllerCompat(windowInsetsAnimationController);
                this.f36096b = windowInsetsAnimationControllerCompat;
                this.f36097c.m28180b(windowInsetsAnimationControllerCompat, i3);
            }
        }

        Impl30(Window window, WindowInsetsControllerCompat windowInsetsControllerCompat, SoftwareKeyboardControllerCompat softwareKeyboardControllerCompat) {
            this(window.getInsetsController(), windowInsetsControllerCompat, softwareKeyboardControllerCompat);
            this.f36095e = window;
        }

        Impl30(WindowInsetsController windowInsetsController, WindowInsetsControllerCompat windowInsetsControllerCompat, SoftwareKeyboardControllerCompat softwareKeyboardControllerCompat) {
            this.f36094d = new SimpleArrayMap();
            this.f36092b = windowInsetsController;
            this.f36091a = windowInsetsControllerCompat;
            this.f36093c = softwareKeyboardControllerCompat;
        }

        @Override // androidx.core.view.WindowInsetsControllerCompat.Impl
        /* JADX INFO: renamed from: a */
        void mo28267a(int i3) {
            if ((i3 & 8) != 0) {
                this.f36093c.m27837a();
            }
            this.f36092b.hide(i3 & (-9));
        }

        @Override // androidx.core.view.WindowInsetsControllerCompat.Impl
        /* JADX INFO: renamed from: b */
        public boolean mo28268b() {
            this.f36092b.setSystemBarsAppearance(0, 0);
            return (this.f36092b.getSystemBarsAppearance() & 8) != 0;
        }

        @Override // androidx.core.view.WindowInsetsControllerCompat.Impl
        /* JADX INFO: renamed from: c */
        public void mo28269c(boolean z2) {
            if (z2) {
                if (this.f36095e != null) {
                    m28279g(16);
                }
                this.f36092b.setSystemBarsAppearance(16, 16);
            } else {
                if (this.f36095e != null) {
                    m28280h(16);
                }
                this.f36092b.setSystemBarsAppearance(0, 16);
            }
        }

        @Override // androidx.core.view.WindowInsetsControllerCompat.Impl
        /* JADX INFO: renamed from: d */
        public void mo28270d(boolean z2) {
            if (z2) {
                if (this.f36095e != null) {
                    m28279g(Segment.SIZE);
                }
                this.f36092b.setSystemBarsAppearance(8, 8);
            } else {
                if (this.f36095e != null) {
                    m28280h(Segment.SIZE);
                }
                this.f36092b.setSystemBarsAppearance(0, 8);
            }
        }

        @Override // androidx.core.view.WindowInsetsControllerCompat.Impl
        /* JADX INFO: renamed from: e */
        void mo28271e(int i3) {
            this.f36092b.setSystemBarsBehavior(i3);
        }

        @Override // androidx.core.view.WindowInsetsControllerCompat.Impl
        /* JADX INFO: renamed from: f */
        void mo28272f(int i3) {
            if ((i3 & 8) != 0) {
                this.f36093c.m27838b();
            }
            this.f36092b.show(i3 & (-9));
        }

        /* JADX INFO: renamed from: g */
        protected void m28279g(int i3) {
            View decorView = this.f36095e.getDecorView();
            decorView.setSystemUiVisibility(i3 | decorView.getSystemUiVisibility());
        }

        /* JADX INFO: renamed from: h */
        protected void m28280h(int i3) {
            View decorView = this.f36095e.getDecorView();
            decorView.setSystemUiVisibility((~i3) & decorView.getSystemUiVisibility());
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    public interface OnControllableInsetsChangedListener {
    }

    public WindowInsetsControllerCompat(Window window, View view) {
        SoftwareKeyboardControllerCompat softwareKeyboardControllerCompat = new SoftwareKeyboardControllerCompat(view);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 30) {
            this.f36088a = new Impl30(window, this, softwareKeyboardControllerCompat);
            return;
        }
        if (i3 >= 26) {
            this.f36088a = new Impl26(window, softwareKeyboardControllerCompat);
        } else if (i3 >= 23) {
            this.f36088a = new Impl23(window, softwareKeyboardControllerCompat);
        } else {
            this.f36088a = new Impl20(window, softwareKeyboardControllerCompat);
        }
    }

    private WindowInsetsControllerCompat(WindowInsetsController windowInsetsController) {
        this.f36088a = new Impl30(windowInsetsController, this, new SoftwareKeyboardControllerCompat(windowInsetsController));
    }

    /* JADX INFO: renamed from: g */
    public static WindowInsetsControllerCompat m28260g(WindowInsetsController windowInsetsController) {
        return new WindowInsetsControllerCompat(windowInsetsController);
    }

    /* JADX INFO: renamed from: a */
    public void m28261a(int i3) {
        this.f36088a.mo28267a(i3);
    }

    /* JADX INFO: renamed from: b */
    public boolean m28262b() {
        return this.f36088a.mo28268b();
    }

    /* JADX INFO: renamed from: c */
    public void m28263c(boolean z2) {
        this.f36088a.mo28269c(z2);
    }

    /* JADX INFO: renamed from: d */
    public void m28264d(boolean z2) {
        this.f36088a.mo28270d(z2);
    }

    /* JADX INFO: renamed from: e */
    public void m28265e(int i3) {
        this.f36088a.mo28271e(i3);
    }

    /* JADX INFO: renamed from: f */
    public void m28266f(int i3) {
        this.f36088a.mo28272f(i3);
    }
}
