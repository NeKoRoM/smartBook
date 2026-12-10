package com.p346my.target;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.net.Uri;
import android.util.Log;
import android.view.Surface;
import android.view.TextureView;

/* JADX INFO: renamed from: com.my.target.i1 */
/* JADX INFO: loaded from: classes.dex */
public class TextureViewSurfaceTextureListenerC17838i1 implements InterfaceC18083w, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnPreparedListener, TextureView.SurfaceTextureListener, MediaPlayer.OnInfoListener {

    /* JADX INFO: renamed from: a */
    public final C18124y8 f128219a;

    /* JADX INFO: renamed from: b */
    public final a f128220b;

    /* JADX INFO: renamed from: c */
    public final MediaPlayer f128221c;

    /* JADX INFO: renamed from: d */
    public InterfaceC18083w.a f128222d;

    /* JADX INFO: renamed from: e */
    public Surface f128223e;

    /* JADX INFO: renamed from: f */
    public int f128224f;

    /* JADX INFO: renamed from: g */
    public float f128225g;

    /* JADX INFO: renamed from: h */
    public int f128226h;

    /* JADX INFO: renamed from: i */
    public long f128227i;

    /* JADX INFO: renamed from: j */
    public C18099x f128228j;

    /* JADX INFO: renamed from: k */
    public Uri f128229k;

    /* JADX INFO: renamed from: com.my.target.i1$a */
    /* JADX INFO: loaded from: classes12.dex */
    public static class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final int f128230a;

        /* JADX INFO: renamed from: b */
        public TextureViewSurfaceTextureListenerC17838i1 f128231b;

        /* JADX INFO: renamed from: c */
        public InterfaceC18083w.a f128232c;

        /* JADX INFO: renamed from: d */
        public int f128233d;

        /* JADX INFO: renamed from: e */
        public float f128234e;

        public a(int i3) {
            this.f128230a = i3;
        }

        /* JADX INFO: renamed from: a */
        public void m116973a(TextureViewSurfaceTextureListenerC17838i1 textureViewSurfaceTextureListenerC17838i1) {
            this.f128231b = textureViewSurfaceTextureListenerC17838i1;
        }

        /* JADX INFO: renamed from: a */
        public void m116974a(InterfaceC18083w.a aVar) {
            this.f128232c = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            TextureViewSurfaceTextureListenerC17838i1 textureViewSurfaceTextureListenerC17838i1 = this.f128231b;
            if (textureViewSurfaceTextureListenerC17838i1 == null) {
                return;
            }
            float fMo116970j = textureViewSurfaceTextureListenerC17838i1.mo116970j() / 1000.0f;
            float duration = this.f128231b.getDuration();
            if (this.f128234e == fMo116970j) {
                this.f128233d++;
            } else {
                InterfaceC18083w.a aVar = this.f128232c;
                if (aVar != null) {
                    aVar.mo117233a(fMo116970j, duration);
                }
                this.f128234e = fMo116970j;
                if (this.f128233d > 0) {
                    this.f128233d = 0;
                }
            }
            if (this.f128233d > this.f128230a) {
                InterfaceC18083w.a aVar2 = this.f128232c;
                if (aVar2 != null) {
                    aVar2.mo117242m();
                }
                this.f128233d = 0;
            }
        }
    }

    public TextureViewSurfaceTextureListenerC17838i1() {
        this(new MediaPlayer(), new a(50));
    }

    public TextureViewSurfaceTextureListenerC17838i1(MediaPlayer mediaPlayer, a aVar) {
        this.f128219a = C18124y8.m118361a(200);
        this.f128224f = 0;
        this.f128225g = 1.0f;
        this.f128227i = 0L;
        this.f128221c = mediaPlayer;
        this.f128220b = aVar;
        aVar.m116973a(this);
    }

    /* JADX INFO: renamed from: k */
    public static InterfaceC18083w m116955k() {
        return new TextureViewSurfaceTextureListenerC17838i1();
    }

    @Override // com.p346my.target.InterfaceC18083w
    /* JADX INFO: renamed from: a */
    public void mo116956a() {
        if (this.f128224f == 2) {
            this.f128219a.m118363a(this.f128220b);
            try {
                this.f128221c.start();
            } catch (Throwable unused) {
                AbstractC17864ja.m117087a("DefaultVideoPlayer: Media player's start method called in wrong state");
            }
            int i3 = this.f128226h;
            if (i3 > 0) {
                try {
                    this.f128221c.seekTo(i3);
                } catch (Throwable unused2) {
                    AbstractC17864ja.m117087a("DefaultVideoPlayer: Media player's seek to method called in wrong state");
                }
                this.f128226h = 0;
            }
            this.f128224f = 1;
            InterfaceC18083w.a aVar = this.f128222d;
            if (aVar != null) {
                aVar.mo117238f();
            }
        }
    }

    @Override // com.p346my.target.InterfaceC18083w
    /* JADX INFO: renamed from: a */
    public void mo116957a(Uri uri, Context context) {
        this.f128229k = uri;
        AbstractC17864ja.m117087a("DefaultVideoPlayer: Play video in Android MediaPlayer - " + uri);
        if (this.f128224f != 0) {
            try {
                this.f128221c.reset();
            } catch (Throwable unused) {
                AbstractC17864ja.m117087a("DefaultVideoPlayer: Media player's reset method called in wrong state");
            }
            this.f128224f = 0;
        }
        this.f128221c.setOnCompletionListener(this);
        this.f128221c.setOnErrorListener(this);
        this.f128221c.setOnPreparedListener(this);
        this.f128221c.setOnInfoListener(this);
        try {
            this.f128221c.setDataSource(context, uri);
            InterfaceC18083w.a aVar = this.f128222d;
            if (aVar != null) {
                aVar.mo117237e();
            }
            try {
                this.f128221c.prepareAsync();
            } catch (Throwable th) {
                AbstractC17864ja.m117087a("DefaultVideoPlayer: Media player's prepare async method called in wrong state, " + th.getMessage());
            }
            this.f128219a.m118363a(this.f128220b);
        } catch (Throwable th2) {
            if (this.f128222d != null) {
                this.f128222d.mo117234a("DefaultVideoPlayer data source error: " + th2.getMessage());
            }
            AbstractC17864ja.m117087a("DefaultVideoPlayer: Unable to parse video source, " + th2.getMessage());
            this.f128224f = 5;
            th2.printStackTrace();
        }
    }

    @Override // com.p346my.target.InterfaceC18083w
    /* JADX INFO: renamed from: a */
    public void mo116958a(Uri uri, C18099x c18099x) {
        mo116961a(c18099x);
        mo116957a(uri, c18099x.getContext());
    }

    /* JADX INFO: renamed from: a */
    public final void m116959a(Surface surface) {
        try {
            this.f128221c.setSurface(surface);
        } catch (Throwable th) {
            AbstractC17864ja.m117087a("DefaultVideoPlayer: Media player's set surface method called in wrong state, " + th.getMessage());
        }
        Surface surface2 = this.f128223e;
        if (surface2 != null && surface2 != surface) {
            surface2.release();
        }
        this.f128223e = surface;
    }

    @Override // com.p346my.target.InterfaceC18083w
    /* JADX INFO: renamed from: a */
    public void mo116960a(InterfaceC18083w.a aVar) {
        this.f128222d = aVar;
        this.f128220b.m116974a(aVar);
    }

    @Override // com.p346my.target.InterfaceC18083w
    /* JADX INFO: renamed from: a */
    public void mo116961a(C18099x c18099x) {
        m116971l();
        if (!(c18099x instanceof C18099x)) {
            this.f128228j = null;
            m116959a((Surface) null);
            return;
        }
        this.f128228j = c18099x;
        TextureView textureView = c18099x.getTextureView();
        if (textureView.getSurfaceTextureListener() != null) {
            Log.w("DefaultVideoPlayer", "Replacing existing SurfaceTextureListener");
        }
        textureView.setSurfaceTextureListener(this);
        SurfaceTexture surfaceTexture = textureView.isAvailable() ? textureView.getSurfaceTexture() : null;
        m116959a(surfaceTexture != null ? new Surface(surfaceTexture) : null);
    }

    @Override // com.p346my.target.InterfaceC18083w
    /* JADX INFO: renamed from: b */
    public void mo116962b() {
        if (this.f128225g == 1.0f) {
            setVolume(0.0f);
        } else {
            setVolume(1.0f);
        }
    }

    @Override // com.p346my.target.InterfaceC18083w
    /* JADX INFO: renamed from: c */
    public boolean mo116963c() {
        return this.f128224f == 2;
    }

    @Override // com.p346my.target.InterfaceC18083w
    /* JADX INFO: renamed from: d */
    public void mo116964d() {
        setVolume(0.2f);
    }

    @Override // com.p346my.target.InterfaceC18083w
    public void destroy() {
        this.f128222d = null;
        this.f128224f = 5;
        this.f128219a.m118365b(this.f128220b);
        m116971l();
        if (m116972m()) {
            try {
                this.f128221c.stop();
            } catch (Throwable th) {
                AbstractC17864ja.m117087a("DefaultVideoPlayer: Media player's stop method called in wrong state, " + th.getMessage());
            }
        }
        try {
            this.f128221c.release();
        } catch (Throwable th2) {
            AbstractC17864ja.m117087a("DefaultVideoPlayer: Media player's release method called in wrong state, " + th2.getMessage());
        }
        this.f128228j = null;
    }

    @Override // com.p346my.target.InterfaceC18083w
    /* JADX INFO: renamed from: e */
    public void mo116965e() {
        setVolume(0.0f);
    }

    @Override // com.p346my.target.InterfaceC18083w
    /* JADX INFO: renamed from: f */
    public boolean mo116966f() {
        int i3 = this.f128224f;
        return i3 >= 1 && i3 < 3;
    }

    @Override // com.p346my.target.InterfaceC18083w
    /* JADX INFO: renamed from: g */
    public void mo116967g() {
        try {
            this.f128221c.start();
            this.f128224f = 1;
        } catch (Throwable th) {
            AbstractC17864ja.m117087a("DefaultVideoPlayer: Media player's start method called in wrong state, " + th.getMessage());
        }
        seekTo(0L);
    }

    @Override // com.p346my.target.InterfaceC18083w
    public float getDuration() {
        if (!m116972m()) {
            return 0.0f;
        }
        try {
            return this.f128221c.getDuration() / 1000.0f;
        } catch (Throwable th) {
            AbstractC17864ja.m117087a("DefaultVideoPlayer: Media player's get duration method called in wrong state, " + th.getMessage());
            return 0.0f;
        }
    }

    @Override // com.p346my.target.InterfaceC18083w
    public Uri getUri() {
        return this.f128229k;
    }

    @Override // com.p346my.target.InterfaceC18083w
    /* JADX INFO: renamed from: h */
    public boolean mo116968h() {
        return this.f128225g == 0.0f;
    }

    @Override // com.p346my.target.InterfaceC18083w
    /* JADX INFO: renamed from: i */
    public void mo116969i() {
        setVolume(1.0f);
    }

    @Override // com.p346my.target.InterfaceC18083w
    public boolean isPlaying() {
        return this.f128224f == 1;
    }

    @Override // com.p346my.target.InterfaceC18083w
    /* JADX INFO: renamed from: j */
    public long mo116970j() {
        if (!m116972m() || this.f128224f == 3) {
            return 0L;
        }
        try {
            return this.f128221c.getCurrentPosition();
        } catch (Throwable th) {
            AbstractC17864ja.m117087a("DefaultVideoPlayer: media player's get current position method called in wrong state, " + th.getMessage());
            return 0L;
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m116971l() {
        C18099x c18099x = this.f128228j;
        TextureView textureView = c18099x != null ? c18099x.getTextureView() : null;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != this) {
                Log.w("DefaultVideoPlayer", "SurfaceTextureListener already unset or replaced.");
            } else {
                textureView.setSurfaceTextureListener(null);
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final boolean m116972m() {
        int i3 = this.f128224f;
        return i3 >= 1 && i3 <= 4;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        InterfaceC18083w.a aVar;
        float duration = getDuration();
        this.f128224f = 4;
        if (duration > 0.0f && (aVar = this.f128222d) != null) {
            aVar.mo117233a(duration, duration);
        }
        InterfaceC18083w.a aVar2 = this.f128222d;
        if (aVar2 != null) {
            aVar2.onVideoCompleted();
        }
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int i3, int i4) {
        String str;
        this.f128219a.m118365b(this.f128220b);
        m116971l();
        m116959a((Surface) null);
        String str2 = i3 == 100 ? "Server died" : "Unknown error";
        if (i4 == -1004) {
            str = "IO error";
        } else if (i4 == -1007) {
            str = "Malformed error";
        } else if (i4 == -1010) {
            str = "Unsupported error";
        } else if (i4 == -110) {
            str = "Timed out error";
        } else {
            str = i4 == Integer.MIN_VALUE ? "Low-level system error" : "Unknown";
        }
        String str3 = str2 + " (reason: " + str + ")";
        AbstractC17864ja.m117087a("DefaultVideoPlayer: Video error - " + str3);
        InterfaceC18083w.a aVar = this.f128222d;
        if (aVar != null) {
            aVar.mo117234a(str3);
        }
        if (this.f128224f > 0) {
            try {
                this.f128221c.reset();
            } catch (Throwable th) {
                AbstractC17864ja.m117087a("DefaultVideoPlayer: Media player's reset method called in wrong state, " + th.getMessage());
            }
        }
        this.f128224f = 0;
        return true;
    }

    @Override // android.media.MediaPlayer.OnInfoListener
    public boolean onInfo(MediaPlayer mediaPlayer, int i3, int i4) {
        if (i3 != 3) {
            return false;
        }
        InterfaceC18083w.a aVar = this.f128222d;
        if (aVar == null) {
            return true;
        }
        aVar.mo117244o();
        return true;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public void onPrepared(MediaPlayer mediaPlayer) {
        try {
            float f3 = this.f128225g;
            mediaPlayer.setVolume(f3, f3);
            this.f128224f = 1;
            mediaPlayer.start();
            long j3 = this.f128227i;
            if (j3 > 0) {
                seekTo(j3);
            }
        } catch (Throwable th) {
            AbstractC17864ja.m117087a("DefaultVideoPlayer: Media player's start method called in wrong state, " + th.getMessage());
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i3, int i4) {
        m116959a(new Surface(surfaceTexture));
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        m116959a((Surface) null);
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i3, int i4) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // com.p346my.target.InterfaceC18083w
    public void pause() {
        if (this.f128224f == 1) {
            this.f128219a.m118365b(this.f128220b);
            try {
                this.f128226h = this.f128221c.getCurrentPosition();
                this.f128221c.pause();
            } catch (Throwable th) {
                AbstractC17864ja.m117087a("DefaultVideoPlayer: Media player's pause or get current position method called in wrong state, " + th.getMessage());
            }
            this.f128224f = 2;
            InterfaceC18083w.a aVar = this.f128222d;
            if (aVar != null) {
                aVar.mo117236d();
            }
        }
    }

    @Override // com.p346my.target.InterfaceC18083w
    public void seekTo(long j3) {
        this.f128227i = j3;
        if (m116972m()) {
            try {
                this.f128221c.seekTo((int) j3);
                this.f128227i = 0L;
            } catch (Throwable th) {
                AbstractC17864ja.m117087a("DefaultVideoPlayer: media player's seek to method called in wrong state, " + th.getMessage());
            }
        }
    }

    @Override // com.p346my.target.InterfaceC18083w
    public void setVolume(float f3) {
        this.f128225g = f3;
        if (m116972m()) {
            try {
                this.f128221c.setVolume(f3, f3);
            } catch (Throwable th) {
                AbstractC17864ja.m117087a("DefaultVideoPlayer: Media player's set volume method called in wrong state, " + th.getMessage());
            }
        }
        InterfaceC18083w.a aVar = this.f128222d;
        if (aVar != null) {
            aVar.mo117232a(f3);
        }
    }

    @Override // com.p346my.target.InterfaceC18083w
    public void stop() {
        this.f128219a.m118365b(this.f128220b);
        try {
            this.f128221c.stop();
        } catch (Throwable th) {
            AbstractC17864ja.m117087a("DefaultVideoPlayer: Media player's stop method called in wrong state, " + th.getMessage());
        }
        InterfaceC18083w.a aVar = this.f128222d;
        if (aVar != null) {
            aVar.mo117241k();
        }
        this.f128224f = 3;
    }
}
