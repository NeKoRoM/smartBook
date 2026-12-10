package androidx.media3.decoder;

import androidx.media3.common.util.UnstableApi;
import com.google.android.gms.drive.DriveFile;

/* JADX INFO: loaded from: classes12.dex */
@UnstableApi
public abstract class Buffer {

    /* JADX INFO: renamed from: b */
    private int f40310b;

    /* JADX INFO: renamed from: a */
    public final void m33349a(int i3) {
        this.f40310b = i3 | this.f40310b;
    }

    /* JADX INFO: renamed from: b */
    public void mo33350b() {
        this.f40310b = 0;
    }

    /* JADX INFO: renamed from: c */
    public final void m33351c(int i3) {
        this.f40310b = (~i3) & this.f40310b;
    }

    /* JADX INFO: renamed from: d */
    protected final boolean m33352d(int i3) {
        return (this.f40310b & i3) == i3;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m33353e() {
        return m33352d(DriveFile.MODE_READ_ONLY);
    }

    /* JADX INFO: renamed from: g */
    public final boolean m33354g() {
        return m33352d(Integer.MIN_VALUE);
    }

    /* JADX INFO: renamed from: h */
    public final boolean m33355h() {
        return m33352d(4);
    }

    /* JADX INFO: renamed from: i */
    public final boolean m33356i() {
        return m33352d(134217728);
    }

    /* JADX INFO: renamed from: j */
    public final boolean m33357j() {
        return m33352d(1);
    }

    /* JADX INFO: renamed from: k */
    public final boolean m33358k() {
        return m33352d(DriveFile.MODE_WRITE_ONLY);
    }

    /* JADX INFO: renamed from: l */
    public final void m33359l(int i3) {
        this.f40310b = i3;
    }
}
