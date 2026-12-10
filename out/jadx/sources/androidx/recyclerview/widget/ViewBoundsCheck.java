package androidx.recyclerview.widget;

import android.view.View;
import com.json.InterfaceC13347c3;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes12.dex */
class ViewBoundsCheck {

    /* JADX INFO: renamed from: a */
    final Callback f46934a;

    /* JADX INFO: renamed from: b */
    BoundFlags f46935b = new BoundFlags();

    /* JADX INFO: loaded from: classes8.dex */
    static class BoundFlags {

        /* JADX INFO: renamed from: a */
        int f46936a = 0;

        /* JADX INFO: renamed from: b */
        int f46937b;

        /* JADX INFO: renamed from: c */
        int f46938c;

        /* JADX INFO: renamed from: d */
        int f46939d;

        /* JADX INFO: renamed from: e */
        int f46940e;

        BoundFlags() {
        }

        /* JADX INFO: renamed from: a */
        void m40273a(int i3) {
            this.f46936a = i3 | this.f46936a;
        }

        /* JADX INFO: renamed from: b */
        boolean m40274b() {
            int i3 = this.f46936a;
            if ((i3 & 7) != 0 && (i3 & m40275c(this.f46939d, this.f46937b)) == 0) {
                return false;
            }
            int i4 = this.f46936a;
            if ((i4 & InterfaceC13347c3.d.b.f99519j) != 0 && (i4 & (m40275c(this.f46939d, this.f46938c) << 4)) == 0) {
                return false;
            }
            int i5 = this.f46936a;
            if ((i5 & 1792) != 0 && (i5 & (m40275c(this.f46940e, this.f46937b) << 8)) == 0) {
                return false;
            }
            int i6 = this.f46936a;
            return (i6 & 28672) == 0 || (i6 & (m40275c(this.f46940e, this.f46938c) << 12)) != 0;
        }

        /* JADX INFO: renamed from: c */
        int m40275c(int i3, int i4) {
            if (i3 > i4) {
                return 1;
            }
            return i3 == i4 ? 2 : 4;
        }

        /* JADX INFO: renamed from: d */
        void m40276d() {
            this.f46936a = 0;
        }

        /* JADX INFO: renamed from: e */
        void m40277e(int i3, int i4, int i5, int i6) {
            this.f46937b = i3;
            this.f46938c = i4;
            this.f46939d = i5;
            this.f46940e = i6;
        }
    }

    interface Callback {
        /* JADX INFO: renamed from: K */
        View mo40033K(int i3);

        /* JADX INFO: renamed from: a */
        int mo40034a();

        /* JADX INFO: renamed from: b */
        int mo40035b();

        /* JADX INFO: renamed from: c */
        int mo40036c(View view);

        /* JADX INFO: renamed from: d */
        int mo40037d(View view);
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ViewBounds {
    }

    ViewBoundsCheck(Callback callback) {
        this.f46934a = callback;
    }

    /* JADX INFO: renamed from: a */
    View m40271a(int i3, int i4, int i5, int i6) {
        int iMo40034a = this.f46934a.mo40034a();
        int iMo40035b = this.f46934a.mo40035b();
        int i7 = i4 > i3 ? 1 : -1;
        View view = null;
        while (i3 != i4) {
            View viewMo40033K = this.f46934a.mo40033K(i3);
            this.f46935b.m40277e(iMo40034a, iMo40035b, this.f46934a.mo40036c(viewMo40033K), this.f46934a.mo40037d(viewMo40033K));
            if (i5 != 0) {
                this.f46935b.m40276d();
                this.f46935b.m40273a(i5);
                if (this.f46935b.m40274b()) {
                    return viewMo40033K;
                }
            }
            if (i6 != 0) {
                this.f46935b.m40276d();
                this.f46935b.m40273a(i6);
                if (this.f46935b.m40274b()) {
                    view = viewMo40033K;
                }
            }
            i3 += i7;
        }
        return view;
    }

    /* JADX INFO: renamed from: b */
    boolean m40272b(View view, int i3) {
        this.f46935b.m40277e(this.f46934a.mo40034a(), this.f46934a.mo40035b(), this.f46934a.mo40036c(view), this.f46934a.mo40037d(view));
        if (i3 == 0) {
            return false;
        }
        this.f46935b.m40276d();
        this.f46935b.m40273a(i3);
        return this.f46935b.m40274b();
    }
}
