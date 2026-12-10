package androidx.core.view.inputmethod;

import android.content.ClipDescription;
import android.net.Uri;
import android.os.Build;
import android.view.inputmethod.InputContentInfo;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes14.dex */
public final class InputContentInfoCompat {

    /* JADX INFO: renamed from: a */
    private final InputContentInfoCompatImpl f36174a;

    /* JADX INFO: loaded from: classes2.dex */
    @RequiresApi
    private static final class InputContentInfoCompatApi25Impl implements InputContentInfoCompatImpl {

        /* JADX INFO: renamed from: a */
        final InputContentInfo f36175a;

        InputContentInfoCompatApi25Impl(Uri uri, ClipDescription clipDescription, Uri uri2) {
            this.f36175a = new InputContentInfo(uri, clipDescription, uri2);
        }

        InputContentInfoCompatApi25Impl(Object obj) {
            this.f36175a = (InputContentInfo) obj;
        }

        @Override // androidx.core.view.inputmethod.InputContentInfoCompat.InputContentInfoCompatImpl
        /* JADX INFO: renamed from: a */
        public Object mo28573a() {
            return this.f36175a;
        }

        @Override // androidx.core.view.inputmethod.InputContentInfoCompat.InputContentInfoCompatImpl
        /* JADX INFO: renamed from: b */
        public Uri mo28574b() {
            return this.f36175a.getContentUri();
        }

        @Override // androidx.core.view.inputmethod.InputContentInfoCompat.InputContentInfoCompatImpl
        /* JADX INFO: renamed from: c */
        public void mo28575c() {
            this.f36175a.requestPermission();
        }

        @Override // androidx.core.view.inputmethod.InputContentInfoCompat.InputContentInfoCompatImpl
        /* JADX INFO: renamed from: d */
        public Uri mo28576d() {
            return this.f36175a.getLinkUri();
        }

        @Override // androidx.core.view.inputmethod.InputContentInfoCompat.InputContentInfoCompatImpl
        public ClipDescription getDescription() {
            return this.f36175a.getDescription();
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    private static final class InputContentInfoCompatBaseImpl implements InputContentInfoCompatImpl {

        /* JADX INFO: renamed from: a */
        private final Uri f36176a;

        /* JADX INFO: renamed from: b */
        private final ClipDescription f36177b;

        /* JADX INFO: renamed from: c */
        private final Uri f36178c;

        InputContentInfoCompatBaseImpl(Uri uri, ClipDescription clipDescription, Uri uri2) {
            this.f36176a = uri;
            this.f36177b = clipDescription;
            this.f36178c = uri2;
        }

        @Override // androidx.core.view.inputmethod.InputContentInfoCompat.InputContentInfoCompatImpl
        /* JADX INFO: renamed from: a */
        public Object mo28573a() {
            return null;
        }

        @Override // androidx.core.view.inputmethod.InputContentInfoCompat.InputContentInfoCompatImpl
        /* JADX INFO: renamed from: b */
        public Uri mo28574b() {
            return this.f36176a;
        }

        @Override // androidx.core.view.inputmethod.InputContentInfoCompat.InputContentInfoCompatImpl
        /* JADX INFO: renamed from: c */
        public void mo28575c() {
        }

        @Override // androidx.core.view.inputmethod.InputContentInfoCompat.InputContentInfoCompatImpl
        /* JADX INFO: renamed from: d */
        public Uri mo28576d() {
            return this.f36178c;
        }

        @Override // androidx.core.view.inputmethod.InputContentInfoCompat.InputContentInfoCompatImpl
        public ClipDescription getDescription() {
            return this.f36177b;
        }
    }

    private interface InputContentInfoCompatImpl {
        /* JADX INFO: renamed from: a */
        Object mo28573a();

        /* JADX INFO: renamed from: b */
        Uri mo28574b();

        /* JADX INFO: renamed from: c */
        void mo28575c();

        /* JADX INFO: renamed from: d */
        Uri mo28576d();

        ClipDescription getDescription();
    }

    public InputContentInfoCompat(Uri uri, ClipDescription clipDescription, Uri uri2) {
        if (Build.VERSION.SDK_INT >= 25) {
            this.f36174a = new InputContentInfoCompatApi25Impl(uri, clipDescription, uri2);
        } else {
            this.f36174a = new InputContentInfoCompatBaseImpl(uri, clipDescription, uri2);
        }
    }

    private InputContentInfoCompat(InputContentInfoCompatImpl inputContentInfoCompatImpl) {
        this.f36174a = inputContentInfoCompatImpl;
    }

    /* JADX INFO: renamed from: f */
    public static InputContentInfoCompat m28567f(Object obj) {
        if (obj != null && Build.VERSION.SDK_INT >= 25) {
            return new InputContentInfoCompat(new InputContentInfoCompatApi25Impl(obj));
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public Uri m28568a() {
        return this.f36174a.mo28574b();
    }

    /* JADX INFO: renamed from: b */
    public ClipDescription m28569b() {
        return this.f36174a.getDescription();
    }

    /* JADX INFO: renamed from: c */
    public Uri m28570c() {
        return this.f36174a.mo28576d();
    }

    /* JADX INFO: renamed from: d */
    public void m28571d() {
        this.f36174a.mo28575c();
    }

    /* JADX INFO: renamed from: e */
    public Object m28572e() {
        return this.f36174a.mo28573a();
    }
}
