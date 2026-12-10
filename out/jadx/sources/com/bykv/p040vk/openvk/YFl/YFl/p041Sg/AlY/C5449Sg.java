package com.bykv.p040vk.openvk.YFl.YFl.p041Sg.AlY;

import android.content.Context;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.C5497Sg;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.C5499tN;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.p051tN.C5501tN;
import com.bykv.p040vk.openvk.YFl.YFl.p041Sg.YFl.p047Sg.C5487tN;
import com.json.C14170v8;
import java.io.FileDescriptor;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;

/* JADX INFO: renamed from: com.bykv.vk.openvk.YFl.YFl.Sg.AlY.Sg */
/* JADX INFO: loaded from: classes13.dex */
public class C5449Sg extends com.bykv.p040vk.openvk.YFl.YFl.p041Sg.AlY.YFl {

    /* JADX INFO: renamed from: i */
    private final MediaPlayer f62013i;

    /* JADX INFO: renamed from: j */
    private final YFl f62014j;

    /* JADX INFO: renamed from: k */
    private com.bykv.p040vk.openvk.YFl.YFl.p041Sg.YFl.YFl f62015k;

    /* JADX INFO: renamed from: l */
    private Surface f62016l;

    /* JADX INFO: renamed from: m */
    private final Object f62017m;

    /* JADX INFO: renamed from: n */
    private volatile boolean f62018n;

    /* JADX INFO: renamed from: com.bykv.vk.openvk.YFl.YFl.Sg.AlY.Sg$YFl */
    /* JADX INFO: loaded from: classes4.dex */
    private static class YFl implements MediaPlayer.OnBufferingUpdateListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnInfoListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnSeekCompleteListener, MediaPlayer.OnVideoSizeChangedListener {

        /* JADX INFO: renamed from: b */
        private final WeakReference f62019b;

        public YFl(C5449Sg c5449Sg) {
            this.f62019b = new WeakReference(c5449Sg);
        }

        @Override // android.media.MediaPlayer.OnBufferingUpdateListener
        public void onBufferingUpdate(MediaPlayer mediaPlayer, int i3) {
            try {
                C5449Sg c5449Sg = (C5449Sg) this.f62019b.get();
                if (c5449Sg != null) {
                    c5449Sg.m55390o(i3);
                }
            } catch (Throwable unused) {
            }
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            try {
                C5449Sg c5449Sg = (C5449Sg) this.f62019b.get();
                if (c5449Sg != null) {
                    c5449Sg.m55393r();
                }
            } catch (Throwable unused) {
            }
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i3, int i4) {
            try {
                C5449Sg c5449Sg = (C5449Sg) this.f62019b.get();
                return c5449Sg != null && c5449Sg.m55392q(i3, i4);
            } catch (Throwable unused) {
                return false;
            }
        }

        @Override // android.media.MediaPlayer.OnInfoListener
        public boolean onInfo(MediaPlayer mediaPlayer, int i3, int i4) {
            try {
                C5449Sg c5449Sg = (C5449Sg) this.f62019b.get();
                return c5449Sg != null && c5449Sg.m55388m(i3, i4);
            } catch (Throwable unused) {
                return false;
            }
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            try {
                C5449Sg c5449Sg = (C5449Sg) this.f62019b.get();
                if (c5449Sg != null) {
                    c5449Sg.m55387l();
                }
            } catch (Throwable unused) {
            }
        }

        @Override // android.media.MediaPlayer.OnSeekCompleteListener
        public void onSeekComplete(MediaPlayer mediaPlayer) {
            try {
                C5449Sg c5449Sg = (C5449Sg) this.f62019b.get();
                if (c5449Sg != null) {
                    c5449Sg.m55386k();
                }
            } catch (Throwable unused) {
            }
        }

        @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
        public void onVideoSizeChanged(MediaPlayer mediaPlayer, int i3, int i4) {
            try {
                C5449Sg c5449Sg = (C5449Sg) this.f62019b.get();
                if (c5449Sg != null) {
                    c5449Sg.m55391p(i3, i4, 1, 1);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public C5449Sg() {
        MediaPlayer mediaPlayer;
        Object obj = new Object();
        this.f62017m = obj;
        synchronized (obj) {
            mediaPlayer = new MediaPlayer();
            this.f62013i = mediaPlayer;
        }
        m55366t(mediaPlayer);
        try {
            mediaPlayer.setAudioStreamType(3);
        } catch (Throwable unused) {
        }
        this.f62014j = new YFl(this);
        m55368v();
    }

    /* JADX INFO: renamed from: s */
    private void m55365s() {
        com.bykv.p040vk.openvk.YFl.YFl.p041Sg.YFl.YFl yFl;
        if (Build.VERSION.SDK_INT < 23 || (yFl = this.f62015k) == null) {
            return;
        }
        try {
            yFl.close();
        } catch (Throwable unused) {
        }
        this.f62015k = null;
    }

    /* JADX INFO: renamed from: t */
    private void m55366t(MediaPlayer mediaPlayer) {
        if (Build.VERSION.SDK_INT >= 28) {
            return;
        }
        try {
            Class<?> cls = Class.forName("android.media.MediaTimeProvider");
            Class<?> cls2 = Class.forName("android.media.SubtitleController");
            Class<?> cls3 = Class.forName("android.media.SubtitleController$Anchor");
            Object objNewInstance = cls2.getConstructor(Context.class, cls, Class.forName("android.media.SubtitleController$Listener")).newInstance(C5499tN.m55698c(), null, null);
            Field declaredField = cls2.getDeclaredField("mHandler");
            declaredField.setAccessible(true);
            try {
                declaredField.set(objNewInstance, new Handler());
                declaredField.setAccessible(false);
                mediaPlayer.getClass().getMethod("setSubtitleAnchor", cls2, cls3).invoke(mediaPlayer, objNewInstance, null);
            } catch (Throwable unused) {
                declaredField.setAccessible(false);
            }
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: renamed from: u */
    private void m55367u() {
        try {
            Surface surface = this.f62016l;
            if (surface != null) {
                surface.release();
                this.f62016l = null;
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: v */
    private void m55368v() {
        this.f62013i.setOnPreparedListener(this.f62014j);
        this.f62013i.setOnBufferingUpdateListener(this.f62014j);
        this.f62013i.setOnCompletionListener(this.f62014j);
        this.f62013i.setOnSeekCompleteListener(this.f62014j);
        this.f62013i.setOnVideoSizeChangedListener(this.f62014j);
        this.f62013i.setOnErrorListener(this.f62014j);
        this.f62013i.setOnInfoListener(this.f62014j);
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.p041Sg.AlY.InterfaceC5454tN
    public void AlY(boolean z2) {
        MediaPlayer mediaPlayer = this.f62013i;
        if (mediaPlayer == null) {
            return;
        }
        if (z2) {
            mediaPlayer.setVolume(0.0f, 0.0f);
        } else {
            mediaPlayer.setVolume(1.0f, 1.0f);
        }
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.p041Sg.AlY.InterfaceC5454tN
    public void DSW() {
        this.f62013i.pause();
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.p041Sg.AlY.InterfaceC5454tN
    /* JADX INFO: renamed from: GA */
    public int mo55369GA() {
        MediaPlayer mediaPlayer = this.f62013i;
        if (mediaPlayer != null) {
            return mediaPlayer.getVideoWidth();
        }
        return 0;
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.p041Sg.AlY.InterfaceC5454tN
    public long NjR() {
        try {
            return this.f62013i.getCurrentPosition();
        } catch (Throwable unused) {
            return 0L;
        }
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.p041Sg.AlY.InterfaceC5454tN
    /* JADX INFO: renamed from: Sg */
    public void mo55370Sg(boolean z2) {
        this.f62013i.setScreenOnWhilePlaying(z2);
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.p041Sg.AlY.InterfaceC5454tN
    public void YFl(long j3, int i3) {
        if (Build.VERSION.SDK_INT < 26) {
            this.f62013i.seekTo((int) j3);
            return;
        }
        if (i3 == 0) {
            this.f62013i.seekTo((int) j3, 0);
            return;
        }
        if (i3 == 1) {
            this.f62013i.seekTo((int) j3, 1);
            return;
        }
        if (i3 == 2) {
            this.f62013i.seekTo((int) j3, 2);
        } else if (i3 != 3) {
            this.f62013i.seekTo((int) j3);
        } else {
            this.f62013i.seekTo((int) j3, 3);
        }
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.p041Sg.AlY.InterfaceC5454tN
    public void YFl(SurfaceHolder surfaceHolder) {
        synchronized (this.f62017m) {
            try {
                if (!this.f62018n && surfaceHolder != null && surfaceHolder.getSurface() != null && this.f62027h) {
                    this.f62013i.setDisplay(surfaceHolder);
                }
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.p041Sg.AlY.InterfaceC5454tN
    public synchronized void YFl(C5501tN c5501tN) {
        this.f62015k = com.bykv.p040vk.openvk.YFl.YFl.p041Sg.YFl.YFl.m55597a(C5499tN.m55698c(), c5501tN);
        C5487tN.m55596b(c5501tN);
        this.f62013i.setDataSource(this.f62015k);
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.p041Sg.AlY.InterfaceC5454tN
    public void YFl(String str) throws IOException {
        Uri uri = Uri.parse(str);
        String scheme = uri.getScheme();
        if (TextUtils.isEmpty(scheme) || !scheme.equalsIgnoreCase(C14170v8.h.f104164b)) {
            this.f62013i.setDataSource(str);
        } else {
            this.f62013i.setDataSource(uri.getPath());
        }
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.p041Sg.AlY.InterfaceC5454tN
    public void YoT() {
        try {
            this.f62013i.reset();
        } catch (Throwable unused) {
        }
        m55365s();
        m55389n();
        m55368v();
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.p041Sg.AlY.InterfaceC5454tN
    /* JADX INFO: renamed from: c */
    public void mo55371c(C5497Sg c5497Sg) {
        if (Build.VERSION.SDK_INT >= 23) {
            this.f62013i.setPlaybackParams(this.f62013i.getPlaybackParams().setSpeed(c5497Sg.m55688a()));
        }
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.p041Sg.AlY.InterfaceC5454tN
    /* JADX INFO: renamed from: e */
    public void mo55372e(Surface surface) {
        m55367u();
        this.f62016l = surface;
        this.f62013i.setSurface(surface);
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.p041Sg.AlY.InterfaceC5454tN
    /* JADX INFO: renamed from: eT */
    public void mo55373eT() {
        synchronized (this.f62017m) {
            try {
                if (!this.f62018n) {
                    this.f62013i.release();
                    this.f62018n = true;
                    m55367u();
                    m55365s();
                    m55389n();
                    m55368v();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected void finalize() throws Throwable {
        super.finalize();
        m55367u();
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.p041Sg.AlY.InterfaceC5454tN
    /* JADX INFO: renamed from: g */
    public void mo55374g(FileDescriptor fileDescriptor) throws IOException {
        this.f62013i.setDataSource(fileDescriptor);
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.p041Sg.AlY.InterfaceC5454tN
    /* JADX INFO: renamed from: nc */
    public long mo55375nc() {
        try {
            return this.f62013i.getDuration();
        } catch (Throwable unused) {
            return 0L;
        }
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.p041Sg.AlY.InterfaceC5454tN
    public int pDU() {
        MediaPlayer mediaPlayer = this.f62013i;
        if (mediaPlayer != null) {
            return mediaPlayer.getVideoHeight();
        }
        return 0;
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.p041Sg.AlY.InterfaceC5454tN
    public void qsH() {
        MediaPlayer mediaPlayer = this.f62013i;
        if (mediaPlayer != null) {
            mediaPlayer.prepareAsync();
        }
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.p041Sg.AlY.InterfaceC5454tN
    /* JADX INFO: renamed from: tN */
    public void mo55376tN(boolean z2) {
        this.f62013i.setLooping(z2);
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.p041Sg.AlY.InterfaceC5454tN
    /* JADX INFO: renamed from: vc */
    public void mo55377vc() {
        this.f62013i.stop();
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.p041Sg.AlY.InterfaceC5454tN
    /* JADX INFO: renamed from: wN */
    public void mo55378wN() {
        this.f62013i.start();
    }
}
