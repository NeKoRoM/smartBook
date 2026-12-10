package androidx.media;

import android.media.VolumeProvider;
import android.os.Build;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes9.dex */
public abstract class VolumeProviderCompat {

    /* JADX INFO: renamed from: a */
    private final int f38764a;

    /* JADX INFO: renamed from: b */
    private final int f38765b;

    /* JADX INFO: renamed from: c */
    private final String f38766c;

    /* JADX INFO: renamed from: d */
    private int f38767d;

    /* JADX INFO: renamed from: e */
    private Callback f38768e;

    /* JADX INFO: renamed from: f */
    private VolumeProvider f38769f;

    /* JADX INFO: loaded from: classes8.dex */
    @RequiresApi
    private static class Api21Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static void m31709a(VolumeProvider volumeProvider, int i3) {
            volumeProvider.setCurrentVolume(i3);
        }
    }

    public static abstract class Callback {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface ControlType {
    }

    /* JADX INFO: renamed from: a */
    public final int m31702a() {
        return this.f38767d;
    }

    /* JADX INFO: renamed from: b */
    public final int m31703b() {
        return this.f38765b;
    }

    /* JADX INFO: renamed from: c */
    public final int m31704c() {
        return this.f38764a;
    }

    /* JADX INFO: renamed from: d */
    public Object m31705d() {
        if (this.f38769f == null) {
            if (Build.VERSION.SDK_INT >= 30) {
                this.f38769f = new VolumeProvider(this.f38764a, this.f38765b, this.f38767d, this.f38766c) { // from class: androidx.media.VolumeProviderCompat.1
                    @Override // android.media.VolumeProvider
                    public void onAdjustVolume(int i3) {
                        VolumeProviderCompat.this.m31706e(i3);
                    }

                    @Override // android.media.VolumeProvider
                    public void onSetVolumeTo(int i3) {
                        VolumeProviderCompat.this.m31707f(i3);
                    }
                };
            } else {
                this.f38769f = new VolumeProvider(this.f38764a, this.f38765b, this.f38767d) { // from class: androidx.media.VolumeProviderCompat.2
                    @Override // android.media.VolumeProvider
                    public void onAdjustVolume(int i3) {
                        VolumeProviderCompat.this.m31706e(i3);
                    }

                    @Override // android.media.VolumeProvider
                    public void onSetVolumeTo(int i3) {
                        VolumeProviderCompat.this.m31707f(i3);
                    }
                };
            }
        }
        return this.f38769f;
    }

    /* JADX INFO: renamed from: e */
    public void m31706e(int i3) {
    }

    /* JADX INFO: renamed from: f */
    public void m31707f(int i3) {
    }

    /* JADX INFO: renamed from: g */
    public void m31708g(Callback callback) {
        this.f38768e = callback;
    }
}
