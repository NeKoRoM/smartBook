package com.p346my.target;

import android.content.Context;
import android.media.AudioManager;
import android.net.Uri;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.p346my.target.common.models.ImageData;
import com.p346my.target.common.models.VideoData;
import com.p346my.target.nativeads.views.MediaAdView;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.my.target.x6 */
/* JADX INFO: loaded from: classes3.dex */
public class C18106x6 implements InterfaceC18083w.a, DialogC17870k.a, C17996qa.d, C18099x.a {

    /* JADX INFO: renamed from: a */
    public final C17895l7 f129517a;

    /* JADX INFO: renamed from: b */
    public final C17757d5 f129518b;

    /* JADX INFO: renamed from: c */
    public final VideoData f129519c;

    /* JADX INFO: renamed from: d */
    public final AudioManager.OnAudioFocusChangeListener f129520d = new a();

    /* JADX INFO: renamed from: e */
    public final C17843i6 f129521e;

    /* JADX INFO: renamed from: f */
    public final C17744cb f129522f;

    /* JADX INFO: renamed from: g */
    public final C18091w7 f129523g;

    /* JADX INFO: renamed from: h */
    public WeakReference f129524h;

    /* JADX INFO: renamed from: i */
    public WeakReference f129525i;

    /* JADX INFO: renamed from: j */
    public WeakReference f129526j;

    /* JADX INFO: renamed from: k */
    public InterfaceC18083w f129527k;

    /* JADX INFO: renamed from: l */
    public boolean f129528l;

    /* JADX INFO: renamed from: m */
    public boolean f129529m;

    /* JADX INFO: renamed from: n */
    public boolean f129530n;

    /* JADX INFO: renamed from: o */
    public boolean f129531o;

    /* JADX INFO: renamed from: p */
    public boolean f129532p;

    /* JADX INFO: renamed from: q */
    public int f129533q;

    /* JADX INFO: renamed from: r */
    public Uri f129534r;

    /* JADX INFO: renamed from: s */
    public InterfaceC18026s7 f129535s;

    /* JADX INFO: renamed from: t */
    public WeakReference f129536t;

    /* JADX INFO: renamed from: u */
    public b f129537u;

    /* JADX INFO: renamed from: v */
    public long f129538v;

    /* JADX INFO: renamed from: w */
    public boolean f129539w;

    /* JADX INFO: renamed from: x */
    public boolean f129540x;

    /* JADX INFO: renamed from: com.my.target.x6$a */
    /* JADX INFO: loaded from: classes.dex */
    public final class a implements AudioManager.OnAudioFocusChangeListener {
        public a() {
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int i3) {
            if (i3 == -3) {
                C18106x6.this.m118243s();
                return;
            }
            if (i3 == -2 || i3 == -1) {
                C18106x6.this.m118247w();
                AbstractC17864ja.m117087a("NativeAdVideoController$AfChangeListener: Audiofocus loss, pausing");
            } else if ((i3 == 1 || i3 == 2 || i3 == 4) && C18106x6.this.f129530n) {
                AbstractC17864ja.m117087a("NativeAdVideoController$AfChangeListener: Audiofocus gain, unmuting");
                C18106x6.this.m118241d(false);
            }
        }
    }

    /* JADX INFO: renamed from: com.my.target.x6$b */
    /* JADX INFO: loaded from: classes5.dex */
    public interface b {
        /* JADX INFO: renamed from: b */
        void mo117547b();

        /* JADX INFO: renamed from: c */
        void mo117548c();

        /* JADX INFO: renamed from: d */
        void mo117549d();

        /* JADX INFO: renamed from: e */
        void mo117550e();
    }

    public C18106x6(C17843i6 c17843i6, C17757d5 c17757d5, VideoData videoData, C17895l7 c17895l7) {
        this.f129518b = c17757d5;
        this.f129521e = c17843i6;
        this.f129517a = c17895l7;
        this.f129519c = videoData;
        this.f129529m = c17757d5.isAutoPlay();
        this.f129532p = c17757d5.isAutoMute();
        this.f129522f = C17744cb.m116625a(c17757d5.getStatHolder());
        this.f129523g = c17895l7.m117253a(c17757d5);
        String str = (String) videoData.getData();
        this.f129534r = Uri.parse(str == null ? videoData.getUrl() : str);
    }

    @Override // com.p346my.target.C17996qa.d
    /* JADX INFO: renamed from: a */
    public void mo117703a() {
        WeakReference weakReference = this.f129525i;
        DialogC17870k dialogC17870k = weakReference == null ? null : (DialogC17870k) weakReference.get();
        if (dialogC17870k == null || !dialogC17870k.isShowing()) {
            return;
        }
        dialogC17870k.dismiss();
    }

    @Override // com.p346my.target.InterfaceC18083w.a
    /* JADX INFO: renamed from: a */
    public void mo117232a(float f3) {
        C17996qa c17996qa;
        WeakReference weakReference = this.f129526j;
        if (weakReference == null || (c17996qa = (C17996qa) weakReference.get()) == null) {
            return;
        }
        c17996qa.m117695a(f3 <= 0.0f);
    }

    @Override // com.p346my.target.InterfaceC18083w.a
    /* JADX INFO: renamed from: a */
    public void mo117233a(float f3, float f4) {
        C17996qa c17996qa;
        mo117244o();
        this.f129522f.m116628a(f3, f4);
        this.f129523g.m118163a(f3, f4);
        if (!this.f129531o) {
            b bVar = this.f129537u;
            if (bVar != null) {
                bVar.mo117550e();
            }
            this.f129531o = true;
        }
        float duration = this.f129518b.getDuration();
        WeakReference weakReference = this.f129526j;
        if (weakReference != null && (c17996qa = (C17996qa) weakReference.get()) != null) {
            c17996qa.m117693a(f3, duration);
        }
        int iM117868a = AbstractC18020s1.m117868a(f3, duration);
        if (iM117868a == 1) {
            mo117233a(duration, duration);
            return;
        }
        if (this.f129527k == null) {
            return;
        }
        if (AbstractC18020s1.m117868a(f3, 0.0f) == 1) {
            this.f129538v = this.f129527k.mo116970j();
        }
        if (iM117868a == -1) {
            return;
        }
        if (this.f129540x) {
            this.f129527k.mo116967g();
            return;
        }
        mo117241k();
        this.f129533q = 3;
        this.f129527k.stop();
        this.f129529m = false;
        if (this.f129537u != null) {
            this.f129523g.m118174e();
            this.f129537u.mo117548c();
        }
        this.f129523g.m118172c();
    }

    /* JADX INFO: renamed from: a */
    public final void m118231a(Context context) {
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        if (audioManager != null) {
            audioManager.abandonAudioFocus(this.f129520d);
        }
    }

    @Override // com.p346my.target.C17996qa.d
    /* JADX INFO: renamed from: a */
    public void mo117704a(View view) {
        if (this.f129533q == 1) {
            InterfaceC18083w interfaceC18083w = this.f129527k;
            if (interfaceC18083w != null) {
                interfaceC18083w.pause();
            }
            mo117236d();
        }
        InterfaceC18026s7 interfaceC18026s7 = this.f129535s;
        if (interfaceC18026s7 != null) {
            interfaceC18026s7.onBannerClick(view, 2);
        }
    }

    @Override // com.p346my.target.DialogC17870k.a
    /* JADX INFO: renamed from: a */
    public void mo116811a(DialogC17870k dialogC17870k, FrameLayout frameLayout) {
        m118232a(dialogC17870k, frameLayout, new C17996qa(frameLayout.getContext()));
    }

    /* JADX INFO: renamed from: a */
    public void m118232a(DialogC17870k dialogC17870k, FrameLayout frameLayout, C17996qa c17996qa) {
        this.f129533q = 4;
        this.f129525i = new WeakReference(dialogC17870k);
        c17996qa.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        frameLayout.addView(c17996qa);
        this.f129526j = new WeakReference(c17996qa);
        c17996qa.m117694a(this.f129521e, this.f129519c);
        c17996qa.setVideoDialogViewListener(this);
        c17996qa.m117695a(this.f129532p);
        this.f129523g.m118168a(true);
        m118236a(c17996qa.getAdVideoView(), this.f129532p);
    }

    /* JADX INFO: renamed from: a */
    public void m118233a(MediaAdView mediaAdView, Context context) {
        C18099x c18099x;
        WeakReference weakReference;
        AbstractC17864ja.m117087a("NativeAdVideoController: Register video ad with view " + mediaAdView);
        if (this.f129530n) {
            return;
        }
        WeakReference weakReference2 = this.f129524h;
        if (weakReference2 != null && weakReference2.get() == mediaAdView && (weakReference = this.f129536t) != null && weakReference.get() == context && (mediaAdView.getChildAt(1) instanceof C18099x)) {
            c18099x = (C18099x) mediaAdView.getChildAt(1);
        } else {
            m118249y();
            this.f129523g.m118164a(context);
            this.f129524h = new WeakReference(mediaAdView);
            this.f129536t = new WeakReference(context);
            C18099x c18099x2 = new C18099x(mediaAdView.getContext().getApplicationContext());
            mediaAdView.addView(c18099x2, 1);
            c18099x = c18099x2;
        }
        c18099x.setAdVideoViewListener(this);
        this.f129522f.m116629a(c18099x);
        if (this.f129529m) {
            mo117237e();
        } else {
            mo117241k();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m118234a(InterfaceC18026s7 interfaceC18026s7) {
        this.f129535s = interfaceC18026s7;
    }

    /* JADX INFO: renamed from: a */
    public void m118235a(b bVar) {
        this.f129537u = bVar;
    }

    /* JADX INFO: renamed from: a */
    public final void m118236a(C18099x c18099x, boolean z2) {
        if (this.f129527k == null) {
            InterfaceC18083w interfaceC18083wM117254a = this.f129517a.m117254a();
            this.f129527k = interfaceC18083wM117254a;
            interfaceC18083wM117254a.mo116960a(this);
        }
        m118241d(z2);
        this.f129527k.mo116961a(c18099x);
        c18099x.m118190a(this.f129519c.getWidth(), this.f129519c.getHeight());
        if (this.f129527k.isPlaying()) {
            mo117244o();
            return;
        }
        this.f129527k.mo116957a(this.f129534r, c18099x.getContext());
        long j3 = this.f129538v;
        if (j3 > 0) {
            this.f129527k.seekTo(j3);
        }
    }

    @Override // com.p346my.target.InterfaceC18083w.a
    /* JADX INFO: renamed from: a */
    public void mo117234a(String str) {
        this.f129523g.m118176g();
        VideoData videoData = (VideoData) this.f129518b.getMediaData();
        if (videoData == null || !this.f129534r.toString().equals(videoData.getData())) {
            b bVar = this.f129537u;
            if (bVar != null) {
                bVar.mo117547b();
                return;
            }
            return;
        }
        AbstractC17864ja.m117087a("NativeAdVideoController: Try to play video stream from URL");
        this.f129534r = Uri.parse(videoData.getUrl());
        WeakReference weakReference = this.f129536t;
        Context context = weakReference != null ? (Context) weakReference.get() : null;
        InterfaceC18083w interfaceC18083w = this.f129527k;
        if (interfaceC18083w == null || context == null) {
            return;
        }
        interfaceC18083w.mo116957a(this.f129534r, context);
    }

    /* JADX INFO: renamed from: a */
    public void m118237a(boolean z2) {
        this.f129540x = z2;
    }

    @Override // com.p346my.target.C17996qa.d
    /* JADX INFO: renamed from: b */
    public void mo117705b() {
        if (this.f129533q != 1) {
            return;
        }
        m118247w();
        this.f129533q = 2;
        WeakReference weakReference = this.f129525i;
        if (weakReference == null || ((DialogC17870k) weakReference.get()) == null) {
            return;
        }
        this.f129523g.m118175f();
    }

    /* JADX INFO: renamed from: b */
    public final void m118238b(Context context) {
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        if (audioManager != null) {
            audioManager.requestAudioFocus(this.f129520d, 3, 2);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m118239b(View view) {
        WeakReference weakReference = this.f129536t;
        Context context = weakReference != null ? (Context) weakReference.get() : null;
        if (context == null) {
            context = view.getContext();
        }
        m118238b(context);
        if (this.f129539w) {
            return;
        }
        if (this.f129533q == 1) {
            this.f129533q = 4;
        }
        try {
            DialogC17870k.m117096a(this, context).show();
            this.f129530n = true;
        } catch (Throwable th) {
            th.printStackTrace();
            AbstractC17864ja.m117088b("Unable to start video dialog! Check myTarget MediaAdView, maybe it was created with non-Activity context");
            mo116815q();
        }
    }

    @Override // com.p346my.target.DialogC17870k.a
    /* JADX INFO: renamed from: b */
    public void mo116813b(boolean z2) {
        InterfaceC18083w interfaceC18083w = this.f129527k;
        if (interfaceC18083w == null || z2) {
            return;
        }
        this.f129538v = interfaceC18083w.mo116970j();
        m118242r();
        mo117236d();
    }

    /* JADX INFO: renamed from: c */
    public void m118240c(boolean z2) {
        this.f129539w = z2;
    }

    @Override // com.p346my.target.InterfaceC18083w.a
    /* JADX INFO: renamed from: d */
    public void mo117236d() {
        Context context;
        MediaAdView mediaAdViewM118244t = m118244t();
        if (mediaAdViewM118244t != null) {
            context = mediaAdViewM118244t.getContext();
            if (!this.f129539w) {
                mediaAdViewM118244t.getPlayButtonView().setVisibility(0);
            }
            mediaAdViewM118244t.getProgressBarView().setVisibility(8);
        } else {
            context = null;
        }
        m118247w();
        if (mediaAdViewM118244t != null) {
            m118231a(context);
        }
        b bVar = this.f129537u;
        if (bVar != null) {
            bVar.mo117549d();
        }
    }

    /* JADX INFO: renamed from: d */
    public void m118241d(boolean z2) {
        InterfaceC18083w interfaceC18083w = this.f129527k;
        if (interfaceC18083w == null) {
            return;
        }
        if (z2) {
            interfaceC18083w.mo116965e();
        } else {
            interfaceC18083w.mo116969i();
        }
    }

    @Override // com.p346my.target.InterfaceC18083w.a
    /* JADX INFO: renamed from: e */
    public void mo117237e() {
        WeakReference weakReference;
        C17996qa c17996qa;
        this.f129533q = 4;
        MediaAdView mediaAdViewM118244t = m118244t();
        if (mediaAdViewM118244t != null) {
            if (!this.f129539w) {
                mediaAdViewM118244t.getProgressBarView().setVisibility(0);
            }
            mediaAdViewM118244t.getPlayButtonView().setVisibility(8);
        }
        if (!this.f129530n || (weakReference = this.f129526j) == null || (c17996qa = (C17996qa) weakReference.get()) == null) {
            return;
        }
        c17996qa.m117698d();
    }

    @Override // com.p346my.target.InterfaceC18083w.a
    /* JADX INFO: renamed from: f */
    public void mo117238f() {
    }

    @Override // com.p346my.target.C17996qa.d
    /* JADX INFO: renamed from: g */
    public void mo117706g() {
        WeakReference weakReference = this.f129525i;
        if (weakReference != null && ((DialogC17870k) weakReference.get()) != null) {
            m118248x();
            this.f129523g.m118178i();
        }
        b bVar = this.f129537u;
        if (bVar != null) {
            bVar.mo117550e();
        }
    }

    @Override // com.p346my.target.C17996qa.d
    /* JADX INFO: renamed from: i */
    public void mo117707i() {
        InterfaceC18083w interfaceC18083w = this.f129527k;
        if (interfaceC18083w == null) {
            this.f129532p = !this.f129532p;
            return;
        }
        if (interfaceC18083w.mo116968h()) {
            this.f129527k.mo116969i();
            this.f129523g.m118171b(true);
            this.f129532p = false;
        } else {
            this.f129527k.mo116965e();
            this.f129523g.m118171b(false);
            this.f129532p = true;
        }
    }

    @Override // com.p346my.target.InterfaceC18083w.a
    /* JADX INFO: renamed from: k */
    public void mo117241k() {
        Context context;
        WeakReference weakReference;
        C17996qa c17996qa;
        this.f129531o = false;
        this.f129538v = 0L;
        MediaAdView mediaAdViewM118244t = m118244t();
        if (mediaAdViewM118244t != null) {
            ImageView imageView = mediaAdViewM118244t.getImageView();
            ImageData image = this.f129518b.getImage();
            if (image != null) {
                imageView.setImageBitmap(image.getBitmap());
            }
            imageView.setVisibility(0);
            if (!this.f129539w) {
                mediaAdViewM118244t.getPlayButtonView().setVisibility(0);
            }
            mediaAdViewM118244t.getProgressBarView().setVisibility(8);
            context = mediaAdViewM118244t.getContext();
        } else {
            context = null;
        }
        if (this.f129530n && (weakReference = this.f129526j) != null && (c17996qa = (C17996qa) weakReference.get()) != null) {
            c17996qa.m117702h();
            context = c17996qa.getContext();
        }
        if (context != null) {
            m118231a(context);
        }
    }

    @Override // com.p346my.target.C17996qa.d
    /* JADX INFO: renamed from: l */
    public void mo117708l() {
        C17996qa c17996qa;
        m118248x();
        WeakReference weakReference = this.f129526j;
        if (weakReference != null && (c17996qa = (C17996qa) weakReference.get()) != null) {
            c17996qa.m117701g();
        }
        b bVar = this.f129537u;
        if (bVar != null) {
            bVar.mo117550e();
        }
    }

    @Override // com.p346my.target.InterfaceC18083w.a
    /* JADX INFO: renamed from: m */
    public void mo117242m() {
        this.f129523g.m118177h();
        b bVar = this.f129537u;
        if (bVar != null) {
            bVar.mo117547b();
        }
    }

    @Override // com.p346my.target.InterfaceC18083w.a
    /* JADX INFO: renamed from: o */
    public void mo117244o() {
        WeakReference weakReference;
        C17996qa c17996qa;
        if (this.f129533q == 1) {
            return;
        }
        this.f129533q = 1;
        MediaAdView mediaAdViewM118244t = m118244t();
        if (mediaAdViewM118244t != null) {
            mediaAdViewM118244t.getProgressBarView().setVisibility(8);
            mediaAdViewM118244t.getPlayButtonView().setVisibility(8);
        }
        if (!this.f129530n || (weakReference = this.f129526j) == null || (c17996qa = (C17996qa) weakReference.get()) == null) {
            return;
        }
        if (this.f129527k != null) {
            C18099x adVideoView = c17996qa.getAdVideoView();
            adVideoView.m118190a(this.f129519c.getWidth(), this.f129519c.getHeight());
            this.f129527k.mo116961a(adVideoView);
        }
        c17996qa.m117700f();
    }

    @Override // com.p346my.target.InterfaceC18083w.a
    public void onVideoCompleted() {
        MediaAdView mediaAdViewM118244t = m118244t();
        if (mediaAdViewM118244t != null) {
            mediaAdViewM118244t.getProgressBarView().setVisibility(8);
            if (!this.f129539w) {
                mediaAdViewM118244t.getPlayButtonView().setVisibility(0);
            }
        }
        this.f129538v = 0L;
    }

    @Override // com.p346my.target.C18099x.a
    /* JADX INFO: renamed from: p */
    public void mo117272p() {
        AbstractC17864ja.m117087a("NativeAdVideoController: Native Ad Views without hardware acceleration is not currently supported");
        b bVar = this.f129537u;
        if (bVar != null) {
            bVar.mo117547b();
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0058 A[PHI: r3
      0x0058: PHI (r3v2 android.view.View) = (r3v1 android.view.View), (r3v4 android.view.View) binds: [B:21:0x0056, B:14:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.p346my.target.DialogC17870k.a
    /* JADX INFO: renamed from: q */
    public void mo116815q() {
        View childAt;
        AbstractC17864ja.m117087a("NativeAdVideoController: Dismiss dialog");
        this.f129525i = null;
        this.f129530n = false;
        m118241d(true);
        MediaAdView mediaAdViewM118244t = m118244t();
        if (mediaAdViewM118244t == null) {
            return;
        }
        m118231a(mediaAdViewM118244t.getContext());
        int i3 = this.f129533q;
        if (i3 == 1) {
            this.f129533q = 4;
            mo117244o();
            if (this.f129518b.isAutoPlay()) {
                this.f129529m = true;
            }
            childAt = mediaAdViewM118244t.getChildAt(1);
            if (childAt instanceof C18099x) {
                m118236a((C18099x) childAt, true);
            }
        } else if (i3 == 2 || i3 == 3) {
            this.f129529m = false;
            mo117241k();
        } else if (i3 != 4) {
            this.f129529m = false;
        } else {
            this.f129529m = true;
            mo117237e();
            childAt = mediaAdViewM118244t.getChildAt(1);
            if (childAt instanceof C18099x) {
                m118236a((C18099x) childAt, true);
            }
        }
        this.f129523g.m118168a(false);
        this.f129526j = null;
    }

    /* JADX INFO: renamed from: r */
    public final void m118242r() {
        InterfaceC18083w interfaceC18083w = this.f129527k;
        if (interfaceC18083w == null) {
            return;
        }
        interfaceC18083w.mo116960a((InterfaceC18083w.a) null);
        this.f129527k.destroy();
        this.f129527k = null;
    }

    /* JADX INFO: renamed from: s */
    public void m118243s() {
        InterfaceC18083w interfaceC18083w = this.f129527k;
        if (interfaceC18083w == null || this.f129532p) {
            return;
        }
        interfaceC18083w.mo116964d();
    }

    /* JADX INFO: renamed from: t */
    public final MediaAdView m118244t() {
        WeakReference weakReference = this.f129524h;
        if (weakReference != null) {
            return (MediaAdView) weakReference.get();
        }
        return null;
    }

    /* JADX INFO: renamed from: u */
    public void m118245u() {
        InterfaceC18083w interfaceC18083w;
        if (!this.f129528l || this.f129530n) {
            return;
        }
        this.f129528l = false;
        if (this.f129533q == 1 && (interfaceC18083w = this.f129527k) != null) {
            interfaceC18083w.pause();
            this.f129533q = 2;
        }
        InterfaceC18083w interfaceC18083w2 = this.f129527k;
        if (interfaceC18083w2 != null) {
            interfaceC18083w2.mo116960a((InterfaceC18083w.a) null);
            this.f129527k.mo116961a((C18099x) null);
        }
    }

    /* JADX INFO: renamed from: v */
    public void m118246v() {
        MediaAdView mediaAdViewM118244t = m118244t();
        if (mediaAdViewM118244t == null) {
            AbstractC17864ja.m117087a("NativeAdVideoController: Trying to play video in unregistered view");
            m118242r();
            return;
        }
        if (mediaAdViewM118244t.getWindowVisibility() != 0) {
            if (this.f129533q != 1) {
                m118242r();
                return;
            }
            InterfaceC18083w interfaceC18083w = this.f129527k;
            if (interfaceC18083w != null) {
                this.f129538v = interfaceC18083w.mo116970j();
            }
            m118242r();
            this.f129533q = 4;
            this.f129528l = false;
            mo117237e();
            return;
        }
        if (this.f129528l) {
            return;
        }
        WeakReference weakReference = this.f129536t;
        Context context = weakReference != null ? (Context) weakReference.get() : null;
        if (context != null) {
            m118233a(mediaAdViewM118244t, context);
        }
        this.f129528l = true;
        C18099x c18099x = mediaAdViewM118244t.getChildAt(1) instanceof C18099x ? (C18099x) mediaAdViewM118244t.getChildAt(1) : null;
        if (c18099x == null) {
            m118242r();
            return;
        }
        InterfaceC18083w interfaceC18083w2 = this.f129527k;
        if (interfaceC18083w2 != null && !this.f129534r.equals(interfaceC18083w2.getUri())) {
            m118242r();
        }
        if (!this.f129529m) {
            if (!this.f129539w) {
                mediaAdViewM118244t.getPlayButtonView().setVisibility(0);
            }
            mediaAdViewM118244t.getProgressBarView().setVisibility(8);
        }
        if (!this.f129529m || this.f129530n) {
            return;
        }
        InterfaceC18083w interfaceC18083w3 = this.f129527k;
        if (interfaceC18083w3 == null || !interfaceC18083w3.mo116963c()) {
            m118236a(c18099x, true);
        } else {
            this.f129527k.mo116961a(c18099x);
            c18099x.m118190a(this.f129519c.getWidth(), this.f129519c.getHeight());
            this.f129527k.mo116960a(this);
            this.f129527k.mo116956a();
        }
        m118241d(true);
    }

    /* JADX INFO: renamed from: w */
    public void m118247w() {
        WeakReference weakReference;
        if (!this.f129530n || (weakReference = this.f129526j) == null) {
            return;
        }
        this.f129533q = 2;
        C17996qa c17996qa = (C17996qa) weakReference.get();
        if (c17996qa == null) {
            return;
        }
        InterfaceC18083w interfaceC18083w = this.f129527k;
        if (interfaceC18083w != null) {
            interfaceC18083w.pause();
        }
        c17996qa.m117699e();
    }

    /* JADX INFO: renamed from: x */
    public final void m118248x() {
        WeakReference weakReference;
        C18099x adVideoView;
        WeakReference weakReference2;
        InterfaceC18083w interfaceC18083w = this.f129527k;
        if (interfaceC18083w != null && interfaceC18083w.mo116963c()) {
            MediaAdView mediaAdViewM118244t = m118244t();
            if (mediaAdViewM118244t == null) {
                AbstractC17864ja.m117087a("NativeAdVideoController: Trying to play video in unregistered view");
                m118242r();
                return;
            }
            if (!this.f129530n || (weakReference2 = this.f129526j) == null) {
                adVideoView = mediaAdViewM118244t.getChildAt(1) instanceof C18099x ? (C18099x) mediaAdViewM118244t.getChildAt(1) : null;
            } else {
                adVideoView = ((C17996qa) weakReference2.get()).getAdVideoView();
            }
            if (adVideoView == null) {
                m118242r();
                return;
            } else {
                adVideoView.m118190a(this.f129519c.getWidth(), this.f129519c.getHeight());
                this.f129527k.mo116961a(adVideoView);
                this.f129527k.mo116956a();
            }
        } else if (this.f129530n && (weakReference = this.f129526j) != null) {
            m118236a(((C17996qa) weakReference.get()).getAdVideoView(), this.f129532p);
        }
        mo117237e();
    }

    /* JADX INFO: renamed from: y */
    public void m118249y() {
        MediaAdView mediaAdView;
        m118245u();
        this.f129522f.m116629a((View) null);
        this.f129523g.m118164a((Context) null);
        m118242r();
        WeakReference weakReference = this.f129524h;
        if (weakReference == null || (mediaAdView = (MediaAdView) weakReference.get()) == null || !(mediaAdView.getChildAt(1) instanceof C18099x)) {
            return;
        }
        mediaAdView.removeViewAt(1);
    }
}
