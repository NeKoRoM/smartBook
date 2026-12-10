package com.p346my.target;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.p346my.target.common.models.ImageData;
import com.p346my.target.common.models.VideoData;

/* JADX INFO: renamed from: com.my.target.i8 */
/* JADX INFO: loaded from: classes7.dex */
public class C17845i8 extends RelativeLayout implements InterfaceC18072v4 {

    /* JADX INFO: renamed from: v */
    public static final int f128258v = C17881ka.m117173c();

    /* JADX INFO: renamed from: a */
    public final InterfaceC18026s7 f128259a;

    /* JADX INFO: renamed from: b */
    public final View.OnClickListener f128260b;

    /* JADX INFO: renamed from: c */
    public final C17995q9 f128261c;

    /* JADX INFO: renamed from: d */
    public final C17979pa f128262d;

    /* JADX INFO: renamed from: e */
    public final C17896l8 f128263e;

    /* JADX INFO: renamed from: f */
    public final C18075v7 f128264f;

    /* JADX INFO: renamed from: g */
    public final C17907m2 f128265g;

    /* JADX INFO: renamed from: h */
    public final C18062ua f128266h;

    /* JADX INFO: renamed from: i */
    public final C17881ka f128267i;

    /* JADX INFO: renamed from: j */
    public final C17907m2 f128268j;

    /* JADX INFO: renamed from: k */
    public final C17836i f128269k;

    /* JADX INFO: renamed from: l */
    public final Bitmap f128270l;

    /* JADX INFO: renamed from: m */
    public final Bitmap f128271m;

    /* JADX INFO: renamed from: n */
    public final int f128272n;

    /* JADX INFO: renamed from: o */
    public final int f128273o;

    /* JADX INFO: renamed from: p */
    public final int f128274p;

    /* JADX INFO: renamed from: q */
    public final int f128275q;

    /* JADX INFO: renamed from: r */
    public final int f128276r;

    /* JADX INFO: renamed from: s */
    public InterfaceC18088w4.a f128277s;

    /* JADX INFO: renamed from: t */
    public float f128278t;

    /* JADX INFO: renamed from: u */
    public C17892l4.a f128279u;

    public C17845i8(Context context, C17862j8 c17862j8) {
        super(context);
        boolean z2 = (getContext().getResources().getConfiguration().screenLayout & 15) >= 3;
        C17881ka c17881kaM117180e = C17881ka.m117180e(context);
        this.f128267i = c17881kaM117180e;
        C17995q9 c17995q9 = new C17995q9(context);
        this.f128261c = c17995q9;
        C17979pa c17979paM117083b = c17862j8.m117083b(c17881kaM117180e, z2);
        this.f128262d = c17979paM117083b;
        C17896l8 c17896l8M117079a = c17862j8.m117079a(c17881kaM117180e, z2);
        this.f128263e = c17896l8M117079a;
        int i3 = f128258v;
        c17896l8M117079a.setId(i3);
        C17907m2 c17907m2 = new C17907m2(context);
        this.f128265g = c17907m2;
        C18062ua c18062ua = new C18062ua(context);
        this.f128266h = c18062ua;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(3, i3);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(14, -1);
        C18075v7 c18075v7 = new C18075v7(context, c17881kaM117180e);
        this.f128264f = c18075v7;
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams3.addRule(12, -1);
        c18075v7.setLayoutParams(layoutParams3);
        C17907m2 c17907m3 = new C17907m2(context);
        this.f128268j = c17907m3;
        this.f128270l = AbstractC17756d4.m116662f(context);
        this.f128271m = AbstractC17756d4.m116661e(context);
        this.f128259a = new InterfaceC18026s7() { // from class: com.my.target.ic
            @Override // com.p346my.target.InterfaceC18026s7
            public final void onBannerClick(View view, int i4) {
                this.f128288a.m117000a(view, i4);
            }
        };
        this.f128260b = new View.OnClickListener() { // from class: com.my.target.jc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f128339b.m117008c(view);
            }
        };
        this.f128272n = c17881kaM117180e.m117183b(64);
        this.f128273o = c17881kaM117180e.m117183b(20);
        C17836i c17836i = new C17836i(context);
        this.f128269k = c17836i;
        int iM117183b = c17881kaM117180e.m117183b(28);
        this.f128276r = iM117183b;
        c17836i.setFixedHeight(iM117183b);
        C17881ka.m117172b(c17995q9, "icon_image");
        C17881ka.m117172b(c17907m3, "sound_button");
        C17881ka.m117172b(c17979paM117083b, "vertical_view");
        C17881ka.m117172b(c17896l8M117079a, "media_view");
        C17881ka.m117172b(c18075v7, "panel_view");
        C17881ka.m117172b(c17907m2, "close_button");
        C17881ka.m117172b(c18062ua, "progress_wheel");
        addView(c18075v7, 0);
        addView(c17995q9, 0);
        addView(c17979paM117083b, 0, layoutParams);
        addView(c17896l8M117079a, 0, layoutParams2);
        addView(c17907m3);
        addView(c17836i);
        addView(c17907m2);
        addView(c18062ua);
        this.f128274p = c17881kaM117180e.m117183b(28);
        this.f128275q = c17881kaM117180e.m117183b(10);
    }

    @Override // com.p346my.target.InterfaceC18072v4
    /* JADX INFO: renamed from: a */
    public void mo116997a() {
        this.f128264f.m118075a(this.f128268j);
        this.f128263e.m117269g();
    }

    @Override // com.p346my.target.InterfaceC18072v4
    /* JADX INFO: renamed from: a */
    public void mo116998a(int i3) {
        this.f128263e.m117257a(i3);
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m116999a(View view) {
        InterfaceC18088w4.a aVar = this.f128277s;
        if (aVar != null) {
            aVar.mo117895c();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m117000a(View view, int i3) {
        InterfaceC18088w4.a aVar;
        if (!view.isEnabled() || (aVar = this.f128277s) == null) {
            return;
        }
        aVar.mo117894a(i3);
    }

    @Override // com.p346my.target.InterfaceC18072v4
    /* JADX INFO: renamed from: a */
    public void mo117001a(C17720b4 c17720b4) {
        this.f128268j.setVisibility(8);
        this.f128265g.setVisibility(0);
        mo117003a(false);
        this.f128263e.m117262b(c17720b4);
    }

    /* JADX INFO: renamed from: a */
    public final void m117002a(C17732c c17732c) {
        this.f128269k.setImageBitmap(c17732c.m116544c().getBitmap());
        this.f128269k.setOnClickListener(new View.OnClickListener() { // from class: com.my.target.fc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f128112b.m116999a(view);
            }
        });
    }

    @Override // com.p346my.target.InterfaceC18072v4
    /* JADX INFO: renamed from: a */
    public void mo117003a(boolean z2) {
        this.f128266h.setVisibility(8);
        this.f128264f.m118079e(this.f128268j);
        this.f128263e.m117264b(z2);
    }

    @Override // com.p346my.target.InterfaceC18072v4
    /* JADX INFO: renamed from: b */
    public void mo117004b() {
        this.f128263e.m117271i();
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ void m117005b(View view) {
        C17892l4.a aVar = this.f128279u;
        if (aVar != null) {
            aVar.m117231a();
        }
    }

    @Override // com.p346my.target.InterfaceC18072v4
    /* JADX INFO: renamed from: b */
    public final void mo117006b(boolean z2) {
        C17907m2 c17907m2;
        String str;
        if (z2) {
            this.f128268j.m117307a(this.f128271m, false);
            c17907m2 = this.f128268j;
            str = "sound_off";
        } else {
            this.f128268j.m117307a(this.f128270l, false);
            c17907m2 = this.f128268j;
            str = "sound_on";
        }
        c17907m2.setContentDescription(str);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m117007b(C17720b4 c17720b4) {
        AbstractC17774e5 image;
        int height;
        int width;
        C17757d5 videoBanner = c17720b4.getVideoBanner();
        if (videoBanner == null ? (image = c17720b4.getImage()) == null : (image = (VideoData) videoBanner.getMediaData()) == null) {
            width = 0;
            height = 0;
        } else {
            height = image.getHeight();
            width = image.getWidth();
        }
        if (height <= 0 || width <= 0) {
            return false;
        }
        return height > width || ((float) width) / ((float) height) < 1.4f;
    }

    /* JADX INFO: renamed from: c */
    public void m117008c(View view) {
        m117000a(view, 1);
    }

    @Override // com.p346my.target.InterfaceC18072v4
    /* JADX INFO: renamed from: c */
    public void mo117009c(boolean z2) {
        this.f128264f.m118075a(this.f128268j);
        this.f128263e.m117260a(z2);
    }

    @Override // com.p346my.target.InterfaceC18072v4
    /* JADX INFO: renamed from: c */
    public boolean mo117010c() {
        return this.f128263e.m117266d();
    }

    @Override // com.p346my.target.InterfaceC18088w4
    /* JADX INFO: renamed from: d */
    public void mo117011d() {
        this.f128265g.setVisibility(0);
    }

    @Override // com.p346my.target.InterfaceC18072v4
    public void destroy() {
        this.f128263e.m117256a();
    }

    @Override // com.p346my.target.InterfaceC18072v4
    /* JADX INFO: renamed from: e */
    public void mo117012e() {
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ void m117013f() {
        this.f128264f.m118076b(this.f128268j);
    }

    @Override // com.p346my.target.InterfaceC18088w4
    @NonNull
    public View getCloseButton() {
        return this.f128265g;
    }

    @Override // com.p346my.target.InterfaceC18072v4
    @NonNull
    public C17896l8 getPromoMediaView() {
        return this.f128263e;
    }

    @Override // com.p346my.target.InterfaceC18088w4
    @NonNull
    public View getView() {
        return this;
    }

    @Override // com.p346my.target.InterfaceC18072v4
    public boolean isPlaying() {
        return this.f128263e.m117267e();
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        C17907m2 c17907m2 = this.f128265g;
        c17907m2.layout(i5 - c17907m2.getMeasuredWidth(), 0, i5, this.f128265g.getMeasuredHeight());
        C18062ua c18062ua = this.f128266h;
        int i7 = this.f128275q;
        c18062ua.layout(i7, i7, c18062ua.getMeasuredWidth() + this.f128275q, this.f128266h.getMeasuredHeight() + this.f128275q);
        C17881ka.m117163a(this.f128269k, this.f128265g.getLeft() - this.f128269k.getMeasuredWidth(), this.f128265g.getTop(), this.f128265g.getLeft(), this.f128265g.getBottom());
        if (i6 <= i5) {
            setBackgroundColor(-16777216);
            int measuredWidth = (i5 - this.f128263e.getMeasuredWidth()) / 2;
            int measuredHeight = (i6 - this.f128263e.getMeasuredHeight()) / 2;
            C17896l8 c17896l8 = this.f128263e;
            c17896l8.layout(measuredWidth, measuredHeight, c17896l8.getMeasuredWidth() + measuredWidth, this.f128263e.getMeasuredHeight() + measuredHeight);
            this.f128261c.layout(0, 0, 0, 0);
            this.f128262d.layout(0, 0, 0, 0);
            C18075v7 c18075v7 = this.f128264f;
            c18075v7.layout(0, i6 - c18075v7.getMeasuredHeight(), i5, i6);
            C17907m2 c17907m3 = this.f128268j;
            c17907m3.layout(i5 - c17907m3.getMeasuredWidth(), this.f128264f.getTop() - this.f128268j.getMeasuredHeight(), i5, this.f128264f.getTop());
            if (this.f128263e.m117267e()) {
                this.f128264f.m118076b(this.f128268j);
                return;
            }
            return;
        }
        if (this.f128268j.getTranslationY() > 0.0f) {
            this.f128268j.setTranslationY(0.0f);
        }
        setBackgroundColor(-1);
        int measuredWidth2 = (i5 - this.f128263e.getMeasuredWidth()) / 2;
        C17896l8 c17896l9 = this.f128263e;
        c17896l9.layout(measuredWidth2, 0, c17896l9.getMeasuredWidth() + measuredWidth2, this.f128263e.getMeasuredHeight());
        this.f128262d.layout(0, this.f128263e.getBottom(), i5, i6);
        int bottom = this.f128273o;
        if (this.f128263e.getMeasuredHeight() != 0) {
            bottom = this.f128263e.getBottom() - (this.f128261c.getMeasuredHeight() / 2);
        }
        C17995q9 c17995q9 = this.f128261c;
        int i8 = this.f128273o;
        c17995q9.layout(i8, bottom, c17995q9.getMeasuredWidth() + i8, this.f128261c.getMeasuredHeight() + bottom);
        this.f128264f.layout(0, 0, 0, 0);
        C17907m2 c17907m4 = this.f128268j;
        c17907m4.layout(i5 - c17907m4.getMeasuredWidth(), this.f128263e.getBottom() - this.f128268j.getMeasuredHeight(), i5, this.f128263e.getBottom());
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i3, int i4) {
        this.f128268j.measure(i3, i4);
        this.f128265g.measure(i3, i4);
        this.f128266h.measure(View.MeasureSpec.makeMeasureSpec(this.f128274p, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f128274p, 1073741824));
        int size = View.MeasureSpec.getSize(i3);
        int size2 = View.MeasureSpec.getSize(i4);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE);
        C17836i c17836i = this.f128269k;
        int i5 = this.f128276r;
        C17881ka.m117162a(c17836i, i5, i5, 1073741824);
        if (size2 > size) {
            this.f128263e.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            this.f128262d.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2 - this.f128263e.getMeasuredHeight(), Integer.MIN_VALUE));
            this.f128261c.measure(View.MeasureSpec.makeMeasureSpec(this.f128272n, Integer.MIN_VALUE), iMakeMeasureSpec2);
            this.f128264f.setVisibility(8);
        } else {
            this.f128264f.setVisibility(0);
            this.f128263e.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            this.f128264f.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), iMakeMeasureSpec2);
        }
        setMeasuredDimension(i3, i4);
    }

    @Override // com.p346my.target.InterfaceC18072v4
    public void pause() {
        this.f128264f.m118079e(this.f128268j);
        this.f128263e.m117268f();
    }

    @Override // com.p346my.target.InterfaceC18088w4
    public void setBanner(@NonNull C17720b4 c17720b4) {
        int width;
        int height;
        C17907m2 c17907m2;
        String str;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(this.f128274p, this.f128267i.m117183b(28));
        layoutParams.addRule(9);
        layoutParams.topMargin = this.f128267i.m117183b(10);
        layoutParams.leftMargin = this.f128267i.m117183b(10);
        this.f128266h.setLayoutParams(layoutParams);
        this.f128266h.setVisibility(8);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(11);
        this.f128265g.setVisibility(8);
        this.f128265g.setLayoutParams(layoutParams2);
        C17757d5 videoBanner = c17720b4.getVideoBanner();
        if (videoBanner == null) {
            this.f128268j.setVisibility(8);
        }
        Point pointM117169b = C17881ka.m117169b(getContext());
        boolean z2 = pointM117169b.x + pointM117169b.y < 1280 || m117007b(c17720b4);
        this.f128264f.m118071a();
        this.f128264f.setBanner(c17720b4);
        this.f128262d.m117606a(pointM117169b.x, pointM117169b.y, z2);
        this.f128262d.setBanner(c17720b4);
        this.f128263e.m117265c();
        this.f128263e.m117263b(c17720b4, 0);
        ImageData closeIcon = c17720b4.getCloseIcon();
        if (closeIcon == null || closeIcon.getData() == null) {
            Bitmap bitmapM116819a = AbstractC17803g0.m116819a(this.f128276r);
            if (bitmapM116819a != null) {
                this.f128265g.m117307a(bitmapM116819a, false);
            }
        } else {
            this.f128265g.m117307a(closeIcon.getData(), true);
        }
        ImageData icon = c17720b4.getIcon();
        if (icon != null) {
            width = icon.getWidth();
            height = icon.getHeight();
        } else {
            width = 0;
            height = 0;
        }
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.bottomMargin = this.f128267i.m117183b(4);
        if (width != 0 && height != 0) {
            int iM117183b = (int) (this.f128267i.m117183b(64) * (height / width));
            layoutParams3.width = this.f128272n;
            layoutParams3.height = iM117183b;
            if (!z2) {
                layoutParams3.bottomMargin = (-iM117183b) / 2;
            }
        }
        layoutParams3.addRule(8, f128258v);
        layoutParams3.setMarginStart(this.f128267i.m117183b(20));
        this.f128261c.setLayoutParams(layoutParams3);
        if (icon != null) {
            this.f128261c.setImageBitmap(icon.getData());
        }
        if (videoBanner != null && videoBanner.isAutoPlay()) {
            mo117009c(true);
            post(new Runnable() { // from class: com.my.target.gc
                @Override // java.lang.Runnable
                public final void run() {
                    this.f128177b.m117013f();
                }
            });
        }
        if (videoBanner != null) {
            this.f128278t = videoBanner.getDuration();
            if (videoBanner.isAutoMute()) {
                this.f128268j.m117307a(this.f128271m, false);
                c17907m2 = this.f128268j;
                str = "sound_off";
            } else {
                this.f128268j.m117307a(this.f128270l, false);
                c17907m2 = this.f128268j;
                str = "sound_on";
            }
            c17907m2.setContentDescription(str);
        }
        this.f128268j.setOnClickListener(new View.OnClickListener() { // from class: com.my.target.hc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f128213b.m117005b(view);
            }
        });
        C17732c adChoices = c17720b4.getAdChoices();
        if (adChoices != null) {
            m117002a(adChoices);
        } else {
            this.f128269k.setVisibility(8);
        }
    }

    @Override // com.p346my.target.InterfaceC18088w4
    public void setClickArea(@NonNull C18100x0 c18100x0) {
        AbstractC17864ja.m117087a("PromoDefaultStyleView: Apply click area " + c18100x0.m118192a() + " to view");
        this.f128261c.setOnClickListener((c18100x0.f129433c || c18100x0.f129443m) ? this.f128260b : null);
        this.f128263e.getImageView().setOnClickListener((c18100x0.f129443m || c18100x0.f129434d) ? this.f128260b : null);
        if (c18100x0.f129443m || c18100x0.f129444n) {
            this.f128263e.getClickableLayout().setOnClickListener(this.f128260b);
        } else {
            this.f128263e.m117261b();
        }
        this.f128262d.m117608a(c18100x0, this.f128259a);
        this.f128264f.m118074a(c18100x0, this.f128259a);
    }

    @Override // com.p346my.target.InterfaceC18088w4
    public void setInterstitialPromoViewListener(@Nullable InterfaceC18088w4.a aVar) {
        this.f128277s = aVar;
    }

    @Override // com.p346my.target.InterfaceC18072v4
    public void setMediaListener(C17892l4.a aVar) {
        this.f128279u = aVar;
        this.f128263e.setInterstitialPromoViewListener(aVar);
        this.f128263e.m117270h();
    }

    @Override // com.p346my.target.InterfaceC18072v4
    public void setTimeChanged(float f3) {
        this.f128266h.setVisibility(0);
        float f4 = this.f128278t;
        if (f4 > 0.0f) {
            this.f128266h.setProgress(f3 / f4);
        }
        this.f128266h.setDigit((int) ((this.f128278t - f3) + 1.0f));
    }
}
