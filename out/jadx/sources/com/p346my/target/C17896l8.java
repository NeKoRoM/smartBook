package com.p346my.target;

import android.R;
import android.content.Context;
import android.graphics.Bitmap;
import android.media.AudioManager;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.p346my.target.common.models.ImageData;
import com.p346my.target.common.models.VideoData;

/* JADX INFO: renamed from: com.my.target.l8 */
/* JADX INFO: loaded from: classes6.dex */
public class C17896l8 extends ViewGroup implements C18099x.a {

    /* JADX INFO: renamed from: a */
    public final C17995q9 f128465a;

    /* JADX INFO: renamed from: b */
    public final C17881ka f128466b;

    /* JADX INFO: renamed from: c */
    public final C17907m2 f128467c;

    /* JADX INFO: renamed from: d */
    public final b f128468d;

    /* JADX INFO: renamed from: e */
    public final C18099x f128469e;

    /* JADX INFO: renamed from: f */
    public final FrameLayout f128470f;

    /* JADX INFO: renamed from: g */
    public final ProgressBar f128471g;

    /* JADX INFO: renamed from: h */
    public final boolean f128472h;

    /* JADX INFO: renamed from: i */
    public final boolean f128473i;

    /* JADX INFO: renamed from: j */
    public a f128474j;

    /* JADX INFO: renamed from: k */
    public InterfaceC18083w f128475k;

    /* JADX INFO: renamed from: l */
    public VideoData f128476l;

    /* JADX INFO: renamed from: m */
    public Bitmap f128477m;

    /* JADX INFO: renamed from: n */
    public int f128478n;

    /* JADX INFO: renamed from: o */
    public int f128479o;

    /* JADX INFO: renamed from: p */
    public boolean f128480p;

    /* JADX INFO: renamed from: com.my.target.l8$a */
    /* JADX INFO: loaded from: classes2.dex */
    public interface a extends AudioManager.OnAudioFocusChangeListener, InterfaceC18083w.a {
        /* JADX INFO: renamed from: c */
        void mo117235c();

        /* JADX INFO: renamed from: h */
        void mo117239h();

        /* JADX INFO: renamed from: j */
        void mo117240j();

        /* JADX INFO: renamed from: n */
        void mo117243n();
    }

    /* JADX INFO: renamed from: com.my.target.l8$b */
    /* JADX INFO: loaded from: classes11.dex */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C17896l8 c17896l8 = C17896l8.this;
            if (c17896l8.f128474j == null) {
                return;
            }
            if (!c17896l8.m117267e() && !C17896l8.this.m117266d()) {
                C17896l8.this.f128474j.mo117243n();
            } else if (C17896l8.this.m117266d()) {
                C17896l8.this.f128474j.mo117239h();
            } else {
                C17896l8.this.f128474j.mo117235c();
            }
        }
    }

    public C17896l8(Context context, C17881ka c17881ka, boolean z2, boolean z3) {
        super(context);
        this.f128480p = true;
        this.f128466b = c17881ka;
        this.f128472h = z2;
        this.f128473i = z3;
        this.f128465a = new C17995q9(context);
        this.f128467c = new C17907m2(context);
        this.f128471g = new ProgressBar(context, null, R.attr.progressBarStyleLarge);
        this.f128470f = new FrameLayout(context);
        C18099x c18099x = new C18099x(context);
        this.f128469e = c18099x;
        c18099x.setAdVideoViewListener(this);
        this.f128468d = new b();
    }

    /* JADX INFO: renamed from: a */
    public void m117256a() {
        InterfaceC18083w interfaceC18083w = this.f128475k;
        if (interfaceC18083w != null) {
            interfaceC18083w.destroy();
        }
        this.f128475k = null;
    }

    /* JADX INFO: renamed from: a */
    public void m117257a(int i3) {
        InterfaceC18083w interfaceC18083w = this.f128475k;
        if (interfaceC18083w != null) {
            if (i3 == 0) {
                interfaceC18083w.mo116965e();
            } else if (i3 != 1) {
                interfaceC18083w.mo116969i();
            } else {
                interfaceC18083w.mo116964d();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m117258a(C17720b4 c17720b4) {
        this.f128470f.setVisibility(8);
        this.f128467c.setVisibility(8);
        this.f128471g.setVisibility(8);
        this.f128469e.setVisibility(8);
        this.f128465a.setVisibility(0);
        ImageData image = c17720b4.getImage();
        if (image == null || image.getData() == null) {
            return;
        }
        this.f128479o = image.getWidth();
        int height = image.getHeight();
        this.f128478n = height;
        if (this.f128479o == 0 || height == 0) {
            this.f128479o = image.getData().getWidth();
            this.f128478n = image.getData().getHeight();
        }
        this.f128465a.setImageBitmap(image.getData());
        this.f128465a.setClickable(false);
    }

    /* JADX INFO: renamed from: a */
    public final void m117259a(C17720b4 c17720b4, int i3) {
        C17881ka c17881ka;
        int i4;
        C17757d5 videoBanner = c17720b4.getVideoBanner();
        if (videoBanner == null) {
            return;
        }
        VideoData videoData = (VideoData) videoBanner.getMediaData();
        this.f128476l = videoData;
        if (videoData == null) {
            return;
        }
        InterfaceC18083w interfaceC18083wM116917a = AbstractC17825h5.m116917a(this.f128473i, getContext());
        this.f128475k = interfaceC18083wM116917a;
        interfaceC18083wM116917a.mo116960a(this.f128474j);
        if (videoBanner.isAutoMute()) {
            this.f128475k.setVolume(0.0f);
        }
        this.f128479o = this.f128476l.getWidth();
        this.f128478n = this.f128476l.getHeight();
        ImageData preview = videoBanner.getPreview();
        if (preview != null) {
            this.f128477m = preview.getData();
            if (this.f128479o <= 0 || this.f128478n <= 0) {
                this.f128479o = preview.getWidth();
                this.f128478n = preview.getHeight();
            }
            this.f128465a.setImageBitmap(this.f128477m);
        } else {
            ImageData image = c17720b4.getImage();
            if (image != null) {
                if (this.f128479o <= 0 || this.f128478n <= 0) {
                    this.f128479o = image.getWidth();
                    this.f128478n = image.getHeight();
                }
                Bitmap data = image.getData();
                this.f128477m = data;
                this.f128465a.setImageBitmap(data);
            }
        }
        if (i3 != 1) {
            if (this.f128472h) {
                c17881ka = this.f128466b;
                i4 = IronSourceConstants.USING_CACHE_FOR_INIT_EVENT;
            } else {
                c17881ka = this.f128466b;
                i4 = 96;
            }
            this.f128467c.m117307a(AbstractC17756d4.m116655a(c17881ka.m117183b(i4)), false);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m117260a(boolean z2) {
        InterfaceC18083w interfaceC18083w;
        InterfaceC18083w interfaceC18083w2;
        this.f128467c.setVisibility(8);
        this.f128471g.setVisibility(0);
        if (this.f128476l == null || (interfaceC18083w = this.f128475k) == null) {
            return;
        }
        interfaceC18083w.mo116960a(this.f128474j);
        this.f128475k.mo116961a(this.f128469e);
        this.f128469e.m118190a(this.f128476l.getWidth(), this.f128476l.getHeight());
        String url = (String) this.f128476l.getData();
        if (!z2 || url == null) {
            interfaceC18083w2 = this.f128475k;
            url = this.f128476l.getUrl();
        } else {
            interfaceC18083w2 = this.f128475k;
        }
        interfaceC18083w2.mo116957a(Uri.parse(url), this.f128469e.getContext());
    }

    /* JADX INFO: renamed from: b */
    public void m117261b() {
        getClickableLayout().setOnClickListener(this.f128468d);
    }

    /* JADX INFO: renamed from: b */
    public void m117262b(C17720b4 c17720b4) {
        m117256a();
        m117258a(c17720b4);
    }

    /* JADX INFO: renamed from: b */
    public void m117263b(C17720b4 c17720b4, int i3) {
        if (c17720b4.getVideoBanner() != null) {
            m117259a(c17720b4, i3);
        } else {
            m117258a(c17720b4);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m117264b(boolean z2) {
        InterfaceC18083w interfaceC18083w = this.f128475k;
        if (interfaceC18083w != null) {
            interfaceC18083w.stop();
        }
        this.f128471g.setVisibility(8);
        this.f128465a.setVisibility(0);
        this.f128465a.setImageBitmap(this.f128477m);
        this.f128480p = z2;
        if (z2) {
            this.f128467c.setVisibility(0);
            return;
        }
        this.f128465a.setOnClickListener(null);
        this.f128467c.setOnClickListener(null);
        setOnClickListener(null);
    }

    /* JADX INFO: renamed from: c */
    public void m117265c() {
        C17881ka.m117172b(this.f128467c, "play_button");
        C17881ka.m117172b(this.f128465a, "media_image");
        C17881ka.m117172b(this.f128469e, "video_texture");
        C17881ka.m117172b(this.f128470f, "clickable_layout");
        this.f128465a.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.f128465a.setAdjustViewBounds(true);
        addView(this.f128469e);
        this.f128471g.setVisibility(8);
        addView(this.f128465a);
        addView(this.f128471g);
        addView(this.f128470f);
        addView(this.f128467c);
    }

    /* JADX INFO: renamed from: d */
    public boolean m117266d() {
        InterfaceC18083w interfaceC18083w = this.f128475k;
        return interfaceC18083w != null && interfaceC18083w.mo116963c();
    }

    /* JADX INFO: renamed from: e */
    public boolean m117267e() {
        InterfaceC18083w interfaceC18083w = this.f128475k;
        return interfaceC18083w != null && interfaceC18083w.isPlaying();
    }

    /* JADX INFO: renamed from: f */
    public void m117268f() {
        InterfaceC18083w interfaceC18083w = this.f128475k;
        if (interfaceC18083w == null) {
            return;
        }
        interfaceC18083w.pause();
        this.f128465a.setVisibility(0);
        Bitmap screenShot = this.f128469e.getScreenShot();
        if (screenShot != null && this.f128475k.mo116966f()) {
            this.f128465a.setImageBitmap(screenShot);
        }
        if (this.f128480p) {
            this.f128467c.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: g */
    public void m117269g() {
        this.f128467c.setVisibility(8);
        InterfaceC18083w interfaceC18083w = this.f128475k;
        if (interfaceC18083w == null || this.f128476l == null) {
            return;
        }
        interfaceC18083w.mo116956a();
        this.f128465a.setVisibility(8);
    }

    @NonNull
    public FrameLayout getClickableLayout() {
        return this.f128470f;
    }

    @NonNull
    public C17995q9 getImageView() {
        return this.f128465a;
    }

    @Nullable
    public InterfaceC18083w getVideoPlayer() {
        return this.f128475k;
    }

    /* JADX INFO: renamed from: h */
    public void m117270h() {
        this.f128467c.setOnClickListener(this.f128468d);
    }

    /* JADX INFO: renamed from: i */
    public void m117271i() {
        this.f128465a.setVisibility(8);
        this.f128471g.setVisibility(8);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8) {
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i8 = ((i5 - i3) - measuredWidth) / 2;
                int i9 = ((i6 - i4) - measuredHeight) / 2;
                childAt.layout(i8, i9, measuredWidth + i8, measuredHeight + i9);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i3, int i4) {
        int i5;
        int mode = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i3);
        int mode2 = View.MeasureSpec.getMode(i4);
        int size2 = View.MeasureSpec.getSize(i4);
        int i6 = this.f128478n;
        if (i6 == 0 || (i5 = this.f128479o) == 0) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(0, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 1073741824));
            return;
        }
        if (mode2 == 0 && size2 == 0) {
            size2 = i6;
            size = i5;
            mode = Integer.MIN_VALUE;
            mode2 = Integer.MIN_VALUE;
        }
        if (size2 == 0 || mode2 == 0) {
            size2 = (int) ((size / i5) * i6);
        }
        if (size == 0 || mode == 0) {
            size = (int) ((size2 / i6) * i5);
        }
        float f3 = i5 / i6;
        float f4 = size / f3;
        float f5 = size2;
        if (f4 > f5) {
            size = (int) (f3 * f5);
        } else {
            size2 = (int) f4;
        }
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8) {
                int i8 = (childAt == this.f128465a || childAt == this.f128470f || childAt == this.f128469e) ? 1073741824 : Integer.MIN_VALUE;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, i8), View.MeasureSpec.makeMeasureSpec(size2, i8));
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override // com.p346my.target.C18099x.a
    /* JADX INFO: renamed from: p */
    public void mo117272p() {
        a aVar;
        if (!(this.f128475k instanceof C17970p1)) {
            a aVar2 = this.f128474j;
            if (aVar2 != null) {
                aVar2.mo117234a("Playback within no hardware accelerated view is available only with ExoPlayer");
                return;
            }
            return;
        }
        this.f128469e.setViewMode(1);
        VideoData videoData = this.f128476l;
        if (videoData != null) {
            this.f128469e.m118190a(videoData.getWidth(), this.f128476l.getHeight());
        }
        this.f128475k.mo116961a(this.f128469e);
        if (!this.f128475k.isPlaying() || (aVar = this.f128474j) == null) {
            return;
        }
        aVar.mo117240j();
    }

    public void setInterstitialPromoViewListener(@Nullable a aVar) {
        this.f128474j = aVar;
        InterfaceC18083w interfaceC18083w = this.f128475k;
        if (interfaceC18083w != null) {
            interfaceC18083w.mo116960a(aVar);
        }
    }
}
