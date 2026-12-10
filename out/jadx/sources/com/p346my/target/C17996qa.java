package com.p346my.target;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.p346my.target.common.models.ImageData;
import com.p346my.target.common.models.VideoData;
import com.p346my.target.common.views.StarsRatingView;
import com.p346my.target.nativeads.views.MediaAdView;

/* JADX INFO: renamed from: com.my.target.qa */
/* JADX INFO: loaded from: classes3.dex */
public class C17996qa extends ViewGroup {

    /* JADX INFO: renamed from: A */
    public static final int f128947A = C17881ka.m117173c();

    /* JADX INFO: renamed from: B */
    public static final int f128948B = C17881ka.m117173c();

    /* JADX INFO: renamed from: C */
    public static final int f128949C = C17881ka.m117173c();

    /* JADX INFO: renamed from: D */
    public static final int f128950D = C17881ka.m117173c();

    /* JADX INFO: renamed from: E */
    public static final int f128951E = C17881ka.m117173c();

    /* JADX INFO: renamed from: F */
    public static final int f128952F = C17881ka.m117173c();

    /* JADX INFO: renamed from: G */
    public static final int f128953G = C17881ka.m117173c();

    /* JADX INFO: renamed from: H */
    public static final int f128954H = C17881ka.m117173c();

    /* JADX INFO: renamed from: I */
    public static final int f128955I = C17881ka.m117173c();

    /* JADX INFO: renamed from: J */
    public static final int f128956J = C17881ka.m117173c();

    /* JADX INFO: renamed from: K */
    public static final int f128957K = C17881ka.m117173c();

    /* JADX INFO: renamed from: L */
    public static final int f128958L = C17881ka.m117173c();

    /* JADX INFO: renamed from: M */
    public static final int f128959M = C17881ka.m117173c();

    /* JADX INFO: renamed from: a */
    public final TextView f128960a;

    /* JADX INFO: renamed from: b */
    public final StarsRatingView f128961b;

    /* JADX INFO: renamed from: c */
    public final Button f128962c;

    /* JADX INFO: renamed from: d */
    public final Button f128963d;

    /* JADX INFO: renamed from: e */
    public final C17881ka f128964e;

    /* JADX INFO: renamed from: f */
    public final LinearLayout f128965f;

    /* JADX INFO: renamed from: g */
    public final TextView f128966g;

    /* JADX INFO: renamed from: h */
    public final FrameLayout f128967h;

    /* JADX INFO: renamed from: i */
    public final MediaAdView f128968i;

    /* JADX INFO: renamed from: j */
    public final TextView f128969j;

    /* JADX INFO: renamed from: k */
    public final C18078va f128970k;

    /* JADX INFO: renamed from: l */
    public final C17907m2 f128971l;

    /* JADX INFO: renamed from: m */
    public final C18099x f128972m;

    /* JADX INFO: renamed from: n */
    public final C18069v1 f128973n;

    /* JADX INFO: renamed from: o */
    public final C18069v1 f128974o;

    /* JADX INFO: renamed from: p */
    public final C18069v1 f128975p;

    /* JADX INFO: renamed from: q */
    public final Runnable f128976q;

    /* JADX INFO: renamed from: r */
    public final c f128977r;

    /* JADX INFO: renamed from: s */
    public final View.OnClickListener f128978s;

    /* JADX INFO: renamed from: t */
    public final Bitmap f128979t;

    /* JADX INFO: renamed from: u */
    public final Bitmap f128980u;

    /* JADX INFO: renamed from: v */
    public final int f128981v;

    /* JADX INFO: renamed from: w */
    public final int f128982w;

    /* JADX INFO: renamed from: x */
    public d f128983x;

    /* JADX INFO: renamed from: y */
    public int f128984y;

    /* JADX INFO: renamed from: z */
    public boolean f128985z;

    /* JADX INFO: renamed from: com.my.target.qa$a */
    /* JADX INFO: loaded from: classes4.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C17996qa.this.f128983x != null) {
                int id = view.getId();
                if (id == C17996qa.f128948B) {
                    C17996qa.this.f128983x.mo117704a(view);
                    return;
                }
                if (id == C17996qa.f128949C) {
                    C17996qa.this.f128983x.mo117708l();
                    return;
                }
                if (id == C17996qa.f128951E) {
                    C17996qa.this.f128983x.mo117705b();
                    return;
                }
                if (id == C17996qa.f128950D) {
                    C17996qa.this.f128983x.mo117706g();
                } else if (id == C17996qa.f128947A) {
                    C17996qa.this.f128983x.mo117703a();
                } else if (id == C17996qa.f128956J) {
                    C17996qa.this.f128983x.mo117707i();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.my.target.qa$b */
    /* JADX INFO: loaded from: classes5.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C17996qa c17996qa = C17996qa.this;
            if (c17996qa.f128984y == 2) {
                c17996qa.m117692a();
            }
        }
    }

    /* JADX INFO: renamed from: com.my.target.qa$c */
    /* JADX INFO: loaded from: classes5.dex */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C17996qa c17996qa = C17996qa.this;
            c17996qa.removeCallbacks(c17996qa.f128976q);
            C17996qa c17996qa2 = C17996qa.this;
            int i3 = c17996qa2.f128984y;
            if (i3 == 2) {
                c17996qa2.m117692a();
                return;
            }
            if (i3 == 0) {
                c17996qa2.m117697c();
            }
            C17996qa c17996qa3 = C17996qa.this;
            c17996qa3.postDelayed(c17996qa3.f128976q, 4000L);
        }
    }

    /* JADX INFO: renamed from: com.my.target.qa$d */
    /* JADX INFO: loaded from: classes4.dex */
    public interface d {
        /* JADX INFO: renamed from: a */
        void mo117703a();

        /* JADX INFO: renamed from: a */
        void mo117704a(View view);

        /* JADX INFO: renamed from: b */
        void mo117705b();

        /* JADX INFO: renamed from: g */
        void mo117706g();

        /* JADX INFO: renamed from: i */
        void mo117707i();

        /* JADX INFO: renamed from: l */
        void mo117708l();
    }

    public C17996qa(Context context) {
        super(context);
        Button button = new Button(context);
        this.f128963d = button;
        TextView textView = new TextView(context);
        this.f128960a = textView;
        StarsRatingView starsRatingView = new StarsRatingView(context);
        this.f128961b = starsRatingView;
        Button button2 = new Button(context);
        this.f128962c = button2;
        TextView textView2 = new TextView(context);
        this.f128966g = textView2;
        FrameLayout frameLayout = new FrameLayout(context);
        this.f128967h = frameLayout;
        C18069v1 c18069v1 = new C18069v1(context);
        this.f128973n = c18069v1;
        C18069v1 c18069v2 = new C18069v1(context);
        this.f128974o = c18069v2;
        C18069v1 c18069v3 = new C18069v1(context);
        this.f128975p = c18069v3;
        TextView textView3 = new TextView(context);
        this.f128969j = textView3;
        MediaAdView mediaAdView = new MediaAdView(context);
        this.f128968i = mediaAdView;
        C18078va c18078va = new C18078va(context);
        this.f128970k = c18078va;
        C17907m2 c17907m2 = new C17907m2(context);
        this.f128971l = c17907m2;
        this.f128965f = new LinearLayout(context);
        C17881ka c17881kaM117180e = C17881ka.m117180e(context);
        this.f128964e = c17881kaM117180e;
        this.f128976q = new b();
        this.f128977r = new c();
        this.f128978s = new a();
        this.f128972m = new C18099x(context);
        this.f128979t = AbstractC18025s6.m117914c(c17881kaM117180e.m117183b(28));
        this.f128980u = AbstractC18025s6.m117912b(c17881kaM117180e.m117183b(28));
        C17881ka.m117172b(button, "dismiss_button");
        C17881ka.m117172b(textView, "title_text");
        C17881ka.m117172b(starsRatingView, "stars_view");
        C17881ka.m117172b(button2, "cta_button");
        C17881ka.m117172b(textView2, "replay_text");
        C17881ka.m117172b(frameLayout, "shadow");
        C17881ka.m117172b(c18069v1, "pause_button");
        C17881ka.m117172b(c18069v2, "play_button");
        C17881ka.m117172b(c18069v3, "replay_button");
        C17881ka.m117172b(textView3, "domain_text");
        C17881ka.m117172b(mediaAdView, "media_view");
        C17881ka.m117172b(c18078va, "video_progress_wheel");
        C17881ka.m117172b(c17907m2, "sound_button");
        this.f128982w = c17881kaM117180e.m117183b(28);
        this.f128981v = c17881kaM117180e.m117183b(16);
        m117696b();
    }

    /* JADX INFO: renamed from: a */
    public final void m117692a() {
        if (this.f128984y != 0) {
            this.f128984y = 0;
            this.f128968i.getImageView().setVisibility(8);
            this.f128968i.getProgressBarView().setVisibility(8);
            this.f128965f.setVisibility(8);
            this.f128974o.setVisibility(8);
            this.f128973n.setVisibility(8);
            this.f128967h.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m117693a(float f3, float f4) {
        if (this.f128970k.getVisibility() != 0) {
            this.f128970k.setVisibility(0);
        }
        this.f128970k.setProgress(f3 / f4);
        this.f128970k.setDigit((int) Math.ceil(f4 - f3));
    }

    /* JADX INFO: renamed from: a */
    public void m117694a(C17843i6 c17843i6, VideoData videoData) {
        C17757d5 videoBanner = c17843i6.getVideoBanner();
        if (videoBanner == null) {
            return;
        }
        this.f128970k.setMax(c17843i6.getDuration());
        this.f128985z = videoBanner.isAllowReplay();
        this.f128962c.setText(c17843i6.getCtaText());
        this.f128960a.setText(c17843i6.getTitle());
        if ("store".equals(c17843i6.getNavigationType())) {
            this.f128969j.setVisibility(8);
            if (c17843i6.getVotes() == 0 || c17843i6.getRating() <= 0.0f) {
                this.f128961b.setVisibility(8);
            } else {
                this.f128961b.setVisibility(0);
                this.f128961b.setRating(c17843i6.getRating());
            }
        } else {
            this.f128961b.setVisibility(8);
            this.f128969j.setVisibility(0);
            this.f128969j.setText(c17843i6.getDomain());
        }
        this.f128963d.setText(videoBanner.getCloseActionText());
        this.f128966g.setText(videoBanner.getReplayActionText());
        Bitmap bitmapM117913c = AbstractC18025s6.m117913c();
        if (bitmapM117913c != null) {
            this.f128975p.setImageBitmap(bitmapM117913c);
        }
        this.f128968i.setPlaceHolderDimension(videoData.getWidth(), videoData.getHeight());
        ImageData image = c17843i6.getImage();
        if (image != null) {
            this.f128968i.getImageView().setImageBitmap(image.getBitmap());
        }
    }

    /* JADX INFO: renamed from: a */
    public void m117695a(boolean z2) {
        C17907m2 c17907m2;
        String str;
        if (z2) {
            this.f128971l.m117307a(this.f128980u, false);
            c17907m2 = this.f128971l;
            str = "sound off";
        } else {
            this.f128971l.m117307a(this.f128979t, false);
            c17907m2 = this.f128971l;
            str = "sound on";
        }
        c17907m2.setContentDescription(str);
    }

    /* JADX INFO: renamed from: b */
    public final void m117696b() {
        setBackgroundColor(-16777216);
        int i3 = this.f128981v;
        this.f128971l.setId(f128956J);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13, -1);
        this.f128968i.setId(f128959M);
        this.f128968i.setLayoutParams(layoutParams);
        this.f128968i.setId(f128955I);
        this.f128968i.setOnClickListener(this.f128977r);
        this.f128968i.setBackgroundColor(-16777216);
        this.f128967h.setBackgroundColor(-1728053248);
        this.f128967h.setVisibility(8);
        this.f128963d.setId(f128947A);
        this.f128963d.setTextSize(2, 16.0f);
        this.f128963d.setTransformationMethod(null);
        Button button = this.f128963d;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        button.setEllipsize(truncateAt);
        this.f128963d.setMaxLines(2);
        this.f128963d.setPadding(i3, i3, i3, i3);
        this.f128963d.setTextColor(-1);
        C17881ka.m117164a(this.f128963d, -2013265920, -1, -1, this.f128964e.m117183b(1), this.f128964e.m117183b(4));
        this.f128960a.setId(f128953G);
        this.f128960a.setMaxLines(2);
        this.f128960a.setEllipsize(truncateAt);
        this.f128960a.setTextSize(2, 18.0f);
        this.f128960a.setTextColor(-1);
        C17881ka.m117164a(this.f128962c, -2013265920, -1, -1, this.f128964e.m117183b(1), this.f128964e.m117183b(4));
        this.f128962c.setId(f128948B);
        this.f128962c.setTextColor(-1);
        this.f128962c.setTransformationMethod(null);
        this.f128962c.setGravity(1);
        this.f128962c.setTextSize(2, 16.0f);
        this.f128962c.setLines(1);
        this.f128962c.setEllipsize(truncateAt);
        this.f128962c.setMinimumWidth(this.f128964e.m117183b(100));
        this.f128962c.setPadding(i3, i3, i3, i3);
        this.f128960a.setShadowLayer(this.f128964e.m117183b(1), this.f128964e.m117183b(1), this.f128964e.m117183b(1), -16777216);
        this.f128969j.setId(f128954H);
        this.f128969j.setTextColor(-3355444);
        this.f128969j.setMaxEms(10);
        this.f128969j.setShadowLayer(this.f128964e.m117183b(1), this.f128964e.m117183b(1), this.f128964e.m117183b(1), -16777216);
        this.f128965f.setId(f128949C);
        this.f128965f.setOnClickListener(this.f128978s);
        this.f128965f.setGravity(17);
        this.f128965f.setVisibility(8);
        this.f128965f.setPadding(this.f128964e.m117183b(8), 0, this.f128964e.m117183b(8), 0);
        this.f128966g.setSingleLine();
        this.f128966g.setEllipsize(truncateAt);
        TextView textView = this.f128966g;
        textView.setTypeface(textView.getTypeface(), 1);
        this.f128966g.setTextColor(-1);
        this.f128966g.setTextSize(2, 16.0f);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.leftMargin = this.f128964e.m117183b(4);
        this.f128975p.setPadding(this.f128964e.m117183b(16), this.f128964e.m117183b(16), this.f128964e.m117183b(16), this.f128964e.m117183b(16));
        this.f128973n.setId(f128951E);
        this.f128973n.setOnClickListener(this.f128978s);
        this.f128973n.setVisibility(8);
        this.f128973n.setPadding(this.f128964e.m117183b(16), this.f128964e.m117183b(16), this.f128964e.m117183b(16), this.f128964e.m117183b(16));
        this.f128974o.setId(f128950D);
        this.f128974o.setOnClickListener(this.f128978s);
        this.f128974o.setVisibility(8);
        this.f128974o.setPadding(this.f128964e.m117183b(16), this.f128964e.m117183b(16), this.f128964e.m117183b(16), this.f128964e.m117183b(16));
        this.f128967h.setId(f128957K);
        Bitmap bitmapM117911b = AbstractC18025s6.m117911b();
        if (bitmapM117911b != null) {
            this.f128974o.setImageBitmap(bitmapM117911b);
        }
        Bitmap bitmapM117908a = AbstractC18025s6.m117908a();
        if (bitmapM117908a != null) {
            this.f128973n.setImageBitmap(bitmapM117908a);
        }
        C17881ka.m117164a(this.f128973n, -2013265920, -1, -1, this.f128964e.m117183b(1), this.f128964e.m117183b(4));
        C17881ka.m117164a(this.f128974o, -2013265920, -1, -1, this.f128964e.m117183b(1), this.f128964e.m117183b(4));
        C17881ka.m117164a(this.f128975p, -2013265920, -1, -1, this.f128964e.m117183b(1), this.f128964e.m117183b(4));
        this.f128961b.setId(f128958L);
        this.f128961b.setStarSize(this.f128964e.m117183b(12));
        this.f128970k.setId(f128952F);
        this.f128970k.setVisibility(8);
        this.f128968i.addView(this.f128972m, new ViewGroup.LayoutParams(-1, -1));
        addView(this.f128968i);
        addView(this.f128967h);
        addView(this.f128971l);
        addView(this.f128963d);
        addView(this.f128970k);
        addView(this.f128965f);
        addView(this.f128973n);
        addView(this.f128974o);
        addView(this.f128961b);
        addView(this.f128969j);
        addView(this.f128962c);
        addView(this.f128960a);
        this.f128965f.addView(this.f128975p);
        this.f128965f.addView(this.f128966g, layoutParams2);
        this.f128962c.setOnClickListener(this.f128978s);
        this.f128963d.setOnClickListener(this.f128978s);
        this.f128971l.setOnClickListener(this.f128978s);
    }

    /* JADX INFO: renamed from: c */
    public final void m117697c() {
        if (this.f128984y != 2) {
            this.f128984y = 2;
            this.f128968i.getImageView().setVisibility(8);
            this.f128968i.getProgressBarView().setVisibility(8);
            this.f128965f.setVisibility(8);
            this.f128974o.setVisibility(8);
            this.f128973n.setVisibility(0);
            this.f128967h.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m117698d() {
        if (this.f128984y != 3) {
            this.f128984y = 3;
            this.f128968i.getProgressBarView().setVisibility(0);
            this.f128965f.setVisibility(8);
            this.f128974o.setVisibility(8);
            this.f128973n.setVisibility(8);
            this.f128967h.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: e */
    public void m117699e() {
        if (this.f128984y != 1) {
            this.f128984y = 1;
            this.f128968i.getImageView().setVisibility(0);
            this.f128968i.getProgressBarView().setVisibility(8);
            this.f128965f.setVisibility(8);
            this.f128974o.setVisibility(0);
            this.f128973n.setVisibility(8);
            this.f128967h.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: f */
    public void m117700f() {
        int i3 = this.f128984y;
        if (i3 == 0 || i3 == 2) {
            return;
        }
        this.f128984y = 0;
        this.f128968i.getImageView().setVisibility(8);
        this.f128968i.getProgressBarView().setVisibility(8);
        this.f128965f.setVisibility(8);
        this.f128974o.setVisibility(8);
        if (this.f128984y != 2) {
            this.f128973n.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: g */
    public void m117701g() {
        this.f128968i.getImageView().setVisibility(0);
    }

    @NonNull
    public C18099x getAdVideoView() {
        return this.f128972m;
    }

    @NonNull
    public MediaAdView getMediaAdView() {
        return this.f128968i;
    }

    /* JADX INFO: renamed from: h */
    public void m117702h() {
        if (this.f128984y != 4) {
            this.f128984y = 4;
            this.f128968i.getImageView().setVisibility(0);
            this.f128968i.getProgressBarView().setVisibility(8);
            if (this.f128985z) {
                this.f128965f.setVisibility(0);
                this.f128967h.setVisibility(0);
            }
            this.f128974o.setVisibility(8);
            this.f128973n.setVisibility(8);
            this.f128970k.setVisibility(8);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        int i7 = i5 - i3;
        int i8 = i6 - i4;
        int measuredWidth = this.f128968i.getMeasuredWidth();
        int measuredHeight = this.f128968i.getMeasuredHeight();
        int i9 = (i7 - measuredWidth) >> 1;
        int i10 = (i8 - measuredHeight) >> 1;
        this.f128968i.layout(i9, i10, measuredWidth + i9, measuredHeight + i10);
        this.f128967h.layout(this.f128968i.getLeft(), this.f128968i.getTop(), this.f128968i.getRight(), this.f128968i.getBottom());
        int measuredWidth2 = this.f128974o.getMeasuredWidth();
        int i11 = i5 >> 1;
        int i12 = measuredWidth2 >> 1;
        int i13 = i6 >> 1;
        int measuredHeight2 = this.f128974o.getMeasuredHeight() >> 1;
        this.f128974o.layout(i11 - i12, i13 - measuredHeight2, i12 + i11, measuredHeight2 + i13);
        int measuredWidth3 = this.f128973n.getMeasuredWidth();
        int i14 = measuredWidth3 >> 1;
        int measuredHeight3 = this.f128973n.getMeasuredHeight() >> 1;
        this.f128973n.layout(i11 - i14, i13 - measuredHeight3, i14 + i11, measuredHeight3 + i13);
        int measuredWidth4 = this.f128965f.getMeasuredWidth();
        int i15 = measuredWidth4 >> 1;
        int measuredHeight4 = this.f128965f.getMeasuredHeight() >> 1;
        this.f128965f.layout(i11 - i15, i13 - measuredHeight4, i11 + i15, i13 + measuredHeight4);
        Button button = this.f128963d;
        int i16 = this.f128981v;
        button.layout(i16, i16, button.getMeasuredWidth() + i16, this.f128981v + this.f128963d.getMeasuredHeight());
        if (i7 <= i8) {
            this.f128971l.layout(((this.f128968i.getRight() - this.f128981v) - this.f128971l.getMeasuredWidth()) + this.f128971l.getPadding(), ((this.f128968i.getBottom() - this.f128981v) - this.f128971l.getMeasuredHeight()) + this.f128971l.getPadding(), (this.f128968i.getRight() - this.f128981v) + this.f128971l.getPadding(), (this.f128968i.getBottom() - this.f128981v) + this.f128971l.getPadding());
            TextView textView = this.f128960a;
            int i17 = i7 >> 1;
            textView.layout(i17 - (textView.getMeasuredWidth() >> 1), this.f128968i.getBottom() + this.f128981v, (this.f128960a.getMeasuredWidth() >> 1) + i17, this.f128968i.getBottom() + this.f128981v + this.f128960a.getMeasuredHeight());
            StarsRatingView starsRatingView = this.f128961b;
            starsRatingView.layout(i17 - (starsRatingView.getMeasuredWidth() >> 1), this.f128960a.getBottom() + this.f128981v, (this.f128961b.getMeasuredWidth() >> 1) + i17, this.f128960a.getBottom() + this.f128981v + this.f128961b.getMeasuredHeight());
            TextView textView2 = this.f128969j;
            textView2.layout(i17 - (textView2.getMeasuredWidth() >> 1), this.f128960a.getBottom() + this.f128981v, (this.f128969j.getMeasuredWidth() >> 1) + i17, this.f128960a.getBottom() + this.f128981v + this.f128969j.getMeasuredHeight());
            Button button2 = this.f128962c;
            button2.layout(i17 - (button2.getMeasuredWidth() >> 1), this.f128961b.getBottom() + this.f128981v, i17 + (this.f128962c.getMeasuredWidth() >> 1), this.f128961b.getBottom() + this.f128981v + this.f128962c.getMeasuredHeight());
            this.f128970k.layout(this.f128981v, (this.f128968i.getBottom() - this.f128981v) - this.f128970k.getMeasuredHeight(), this.f128981v + this.f128970k.getMeasuredWidth(), this.f128968i.getBottom() - this.f128981v);
            return;
        }
        int iMax = Math.max(this.f128962c.getMeasuredHeight(), Math.max(this.f128960a.getMeasuredHeight(), this.f128961b.getMeasuredHeight()));
        Button button3 = this.f128962c;
        int measuredWidth5 = (i7 - this.f128981v) - button3.getMeasuredWidth();
        int measuredHeight5 = ((i8 - this.f128981v) - this.f128962c.getMeasuredHeight()) - ((iMax - this.f128962c.getMeasuredHeight()) >> 1);
        int i18 = this.f128981v;
        button3.layout(measuredWidth5, measuredHeight5, i7 - i18, (i8 - i18) - ((iMax - this.f128962c.getMeasuredHeight()) >> 1));
        this.f128971l.layout((this.f128962c.getRight() - this.f128971l.getMeasuredWidth()) + this.f128971l.getPadding(), (((this.f128968i.getBottom() - (this.f128981v << 1)) - this.f128971l.getMeasuredHeight()) - iMax) + this.f128971l.getPadding(), this.f128962c.getRight() + this.f128971l.getPadding(), ((this.f128968i.getBottom() - (this.f128981v << 1)) - iMax) + this.f128971l.getPadding());
        StarsRatingView starsRatingView2 = this.f128961b;
        int left = (this.f128962c.getLeft() - this.f128981v) - this.f128961b.getMeasuredWidth();
        int measuredHeight6 = ((i8 - this.f128981v) - this.f128961b.getMeasuredHeight()) - ((iMax - this.f128961b.getMeasuredHeight()) >> 1);
        int left2 = this.f128962c.getLeft();
        int i19 = this.f128981v;
        starsRatingView2.layout(left, measuredHeight6, left2 - i19, (i8 - i19) - ((iMax - this.f128961b.getMeasuredHeight()) >> 1));
        TextView textView3 = this.f128969j;
        int left3 = (this.f128962c.getLeft() - this.f128981v) - this.f128969j.getMeasuredWidth();
        int measuredHeight7 = ((i8 - this.f128981v) - this.f128969j.getMeasuredHeight()) - ((iMax - this.f128969j.getMeasuredHeight()) >> 1);
        int left4 = this.f128962c.getLeft();
        int i20 = this.f128981v;
        textView3.layout(left3, measuredHeight7, left4 - i20, (i8 - i20) - ((iMax - this.f128969j.getMeasuredHeight()) >> 1));
        int iMin = Math.min(this.f128961b.getLeft(), this.f128969j.getLeft());
        TextView textView4 = this.f128960a;
        int measuredWidth6 = (iMin - this.f128981v) - textView4.getMeasuredWidth();
        int measuredHeight8 = ((i8 - this.f128981v) - this.f128960a.getMeasuredHeight()) - ((iMax - this.f128960a.getMeasuredHeight()) >> 1);
        int i21 = this.f128981v;
        textView4.layout(measuredWidth6, measuredHeight8, iMin - i21, (i8 - i21) - ((iMax - this.f128960a.getMeasuredHeight()) >> 1));
        C18078va c18078va = this.f128970k;
        int i22 = this.f128981v;
        c18078va.layout(i22, ((i8 - i22) - c18078va.getMeasuredHeight()) - ((iMax - this.f128970k.getMeasuredHeight()) >> 1), this.f128981v + this.f128970k.getMeasuredWidth(), (i8 - this.f128981v) - ((iMax - this.f128970k.getMeasuredHeight()) >> 1));
    }

    @Override // android.view.View
    public void onMeasure(int i3, int i4) {
        this.f128971l.measure(View.MeasureSpec.makeMeasureSpec(this.f128982w, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f128982w, 1073741824));
        this.f128970k.measure(View.MeasureSpec.makeMeasureSpec(this.f128982w, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f128982w, 1073741824));
        int size = View.MeasureSpec.getSize(i3);
        int size2 = View.MeasureSpec.getSize(i4);
        this.f128968i.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
        int i5 = this.f128981v << 1;
        int i6 = size - i5;
        int i7 = size2 - i5;
        this.f128963d.measure(View.MeasureSpec.makeMeasureSpec(i6 / 2, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i7, Integer.MIN_VALUE));
        this.f128973n.measure(View.MeasureSpec.makeMeasureSpec(i6, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i7, Integer.MIN_VALUE));
        this.f128974o.measure(View.MeasureSpec.makeMeasureSpec(i6, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i7, Integer.MIN_VALUE));
        this.f128965f.measure(View.MeasureSpec.makeMeasureSpec(i6 - (this.f128981v * 4), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i7, Integer.MIN_VALUE));
        this.f128961b.measure(View.MeasureSpec.makeMeasureSpec(i6, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i7, Integer.MIN_VALUE));
        this.f128967h.measure(View.MeasureSpec.makeMeasureSpec(this.f128968i.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(this.f128968i.getMeasuredHeight(), 1073741824));
        this.f128962c.measure(View.MeasureSpec.makeMeasureSpec(i6 - (this.f128981v * 4), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i7, Integer.MIN_VALUE));
        this.f128960a.measure(View.MeasureSpec.makeMeasureSpec(i6, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i7, Integer.MIN_VALUE));
        this.f128969j.measure(View.MeasureSpec.makeMeasureSpec(i6, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i7, Integer.MIN_VALUE));
        if (size > size2) {
            int measuredWidth = this.f128962c.getMeasuredWidth();
            int measuredWidth2 = this.f128960a.getMeasuredWidth();
            if (this.f128970k.getMeasuredWidth() + measuredWidth2 + Math.max(this.f128961b.getMeasuredWidth(), this.f128969j.getMeasuredWidth()) + measuredWidth + (this.f128981v * 3) > i6) {
                int measuredWidth3 = (i6 - this.f128970k.getMeasuredWidth()) - (this.f128981v * 3);
                int i8 = measuredWidth3 / 3;
                this.f128962c.measure(View.MeasureSpec.makeMeasureSpec(i8, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i7, Integer.MIN_VALUE));
                this.f128961b.measure(View.MeasureSpec.makeMeasureSpec(i8, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i7, Integer.MIN_VALUE));
                this.f128969j.measure(View.MeasureSpec.makeMeasureSpec(i8, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i7, Integer.MIN_VALUE));
                this.f128960a.measure(View.MeasureSpec.makeMeasureSpec(((measuredWidth3 - this.f128962c.getMeasuredWidth()) - this.f128969j.getMeasuredWidth()) - this.f128961b.getMeasuredWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i7, Integer.MIN_VALUE));
            }
        }
        setMeasuredDimension(size, size2);
    }

    public void setVideoDialogViewListener(@Nullable d dVar) {
        this.f128983x = dVar;
    }
}
