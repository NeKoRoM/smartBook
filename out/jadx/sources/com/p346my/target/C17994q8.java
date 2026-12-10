package com.p346my.target;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.p346my.target.common.views.StarsRatingView;

/* JADX INFO: renamed from: com.my.target.q8 */
/* JADX INFO: loaded from: classes7.dex */
public class C17994q8 extends ViewGroup implements InterfaceC18072v4 {

    /* JADX INFO: renamed from: A */
    public C17892l4.a f128908A;

    /* JADX INFO: renamed from: B */
    public int f128909B;

    /* JADX INFO: renamed from: C */
    public float f128910C;

    /* JADX INFO: renamed from: D */
    public float f128911D;

    /* JADX INFO: renamed from: E */
    public boolean f128912E;

    /* JADX INFO: renamed from: F */
    public boolean f128913F;

    /* JADX INFO: renamed from: G */
    public String f128914G;

    /* JADX INFO: renamed from: H */
    public String f128915H;

    /* JADX INFO: renamed from: I */
    public boolean f128916I;

    /* JADX INFO: renamed from: a */
    public final LinearLayout f128917a;

    /* JADX INFO: renamed from: b */
    public final C17896l8 f128918b;

    /* JADX INFO: renamed from: c */
    public final C18053u1 f128919c;

    /* JADX INFO: renamed from: d */
    public final C18053u1 f128920d;

    /* JADX INFO: renamed from: e */
    public final C17836i f128921e;

    /* JADX INFO: renamed from: f */
    public final Runnable f128922f;

    /* JADX INFO: renamed from: g */
    public final c f128923g;

    /* JADX INFO: renamed from: h */
    public final TextView f128924h;

    /* JADX INFO: renamed from: i */
    public final StarsRatingView f128925i;

    /* JADX INFO: renamed from: j */
    public final Button f128926j;

    /* JADX INFO: renamed from: k */
    public final TextView f128927k;

    /* JADX INFO: renamed from: l */
    public final C17881ka f128928l;

    /* JADX INFO: renamed from: m */
    public final TextView f128929m;

    /* JADX INFO: renamed from: n */
    public final C18062ua f128930n;

    /* JADX INFO: renamed from: o */
    public final C17907m2 f128931o;

    /* JADX INFO: renamed from: p */
    public final C18053u1 f128932p;

    /* JADX INFO: renamed from: q */
    public final d f128933q;

    /* JADX INFO: renamed from: r */
    public final a f128934r;

    /* JADX INFO: renamed from: s */
    public final TextView f128935s;

    /* JADX INFO: renamed from: t */
    public final FrameLayout f128936t;

    /* JADX INFO: renamed from: u */
    public final int f128937u;

    /* JADX INFO: renamed from: v */
    public final int f128938v;

    /* JADX INFO: renamed from: w */
    public final Bitmap f128939w;

    /* JADX INFO: renamed from: x */
    public final Bitmap f128940x;

    /* JADX INFO: renamed from: y */
    public final int f128941y;

    /* JADX INFO: renamed from: z */
    public InterfaceC18088w4.a f128942z;

    /* JADX INFO: renamed from: com.my.target.q8$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            InterfaceC18088w4.a aVar;
            C17892l4.a aVar2;
            C17892l4.a aVar3;
            C17994q8 c17994q8 = C17994q8.this;
            if (view == c17994q8.f128917a) {
                aVar2 = c17994q8.f128908A;
                if (aVar2 != null) {
                    aVar2.mo117243n();
                }
            } else {
                if (view == c17994q8.f128919c) {
                    if (!c17994q8.f128918b.m117267e() || (aVar3 = C17994q8.this.f128908A) == null) {
                        return;
                    }
                    aVar3.mo117235c();
                    return;
                }
                if (view != c17994q8.f128920d) {
                    if (view != c17994q8.f128921e || (aVar = c17994q8.f128942z) == null) {
                        return;
                    }
                    aVar.mo117895c();
                    return;
                }
                if (c17994q8.f128908A != null) {
                    if (c17994q8.mo117010c()) {
                        C17994q8.this.f128908A.mo117239h();
                    } else {
                        aVar2 = C17994q8.this.f128908A;
                        aVar2.mo117243n();
                    }
                }
            }
            C17994q8.this.m117685f();
        }
    }

    /* JADX INFO: renamed from: com.my.target.q8$b */
    /* JADX INFO: loaded from: classes5.dex */
    public final class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C17994q8 c17994q8 = C17994q8.this;
            int i3 = c17994q8.f128909B;
            if (i3 == 2 || i3 == 0) {
                c17994q8.m117685f();
            }
        }
    }

    /* JADX INFO: renamed from: com.my.target.q8$c */
    /* JADX INFO: loaded from: classes5.dex */
    public final class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            InterfaceC18088w4.a aVar;
            int i3 = view == C17994q8.this.f128926j ? 2 : 1;
            if (!view.isEnabled() || (aVar = C17994q8.this.f128942z) == null) {
                return;
            }
            aVar.mo117894a(i3);
        }
    }

    /* JADX INFO: renamed from: com.my.target.q8$d */
    /* JADX INFO: loaded from: classes2.dex */
    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C17994q8 c17994q8 = C17994q8.this;
            c17994q8.removeCallbacks(c17994q8.f128922f);
            C17994q8 c17994q9 = C17994q8.this;
            int i3 = c17994q9.f128909B;
            if (i3 == 2) {
                c17994q9.m117685f();
                C17994q8 c17994q10 = C17994q8.this;
                c17994q10.postDelayed(c17994q10.f128922f, 4000L);
            } else if (i3 == 0 || i3 == 3) {
                c17994q9.m117687h();
                C17994q8 c17994q11 = C17994q8.this;
                c17994q11.postDelayed(c17994q11.f128922f, 4000L);
            }
        }
    }

    public C17994q8(Context context, boolean z2) {
        super(context);
        TextView textView = new TextView(context);
        this.f128927k = textView;
        TextView textView2 = new TextView(context);
        this.f128924h = textView2;
        StarsRatingView starsRatingView = new StarsRatingView(context);
        this.f128925i = starsRatingView;
        Button button = new Button(context);
        this.f128926j = button;
        TextView textView3 = new TextView(context);
        this.f128935s = textView3;
        FrameLayout frameLayout = new FrameLayout(context);
        this.f128936t = frameLayout;
        C18053u1 c18053u1 = new C18053u1(context);
        this.f128919c = c18053u1;
        C18053u1 c18053u2 = new C18053u1(context);
        this.f128920d = c18053u2;
        C18053u1 c18053u3 = new C18053u1(context);
        this.f128932p = c18053u3;
        TextView textView4 = new TextView(context);
        this.f128929m = textView4;
        C17896l8 c17896l8 = new C17896l8(context, C17881ka.m117180e(context), false, z2);
        this.f128918b = c17896l8;
        C18062ua c18062ua = new C18062ua(context);
        this.f128930n = c18062ua;
        C17907m2 c17907m2 = new C17907m2(context);
        this.f128931o = c17907m2;
        this.f128917a = new LinearLayout(context);
        C17881ka c17881kaM117180e = C17881ka.m117180e(context);
        this.f128928l = c17881kaM117180e;
        this.f128922f = new b();
        this.f128933q = new d();
        this.f128934r = new a();
        this.f128921e = new C17836i(context);
        C17881ka.m117172b(textView, "dismiss_button");
        C17881ka.m117172b(textView2, "title_text");
        C17881ka.m117172b(starsRatingView, "stars_view");
        C17881ka.m117172b(button, "cta_button");
        C17881ka.m117172b(textView3, "replay_text");
        C17881ka.m117172b(frameLayout, "shadow");
        C17881ka.m117172b(c18053u1, "pause_button");
        C17881ka.m117172b(c18053u2, "play_button");
        C17881ka.m117172b(c18053u3, "replay_button");
        C17881ka.m117172b(textView4, "domain_text");
        C17881ka.m117172b(c17896l8, "media_view");
        C17881ka.m117172b(c18062ua, "video_progress_wheel");
        C17881ka.m117172b(c17907m2, "sound_button");
        this.f128941y = c17881kaM117180e.m117183b(28);
        this.f128937u = c17881kaM117180e.m117183b(16);
        this.f128938v = c17881kaM117180e.m117183b(4);
        this.f128939w = AbstractC17756d4.m116662f(context);
        this.f128940x = AbstractC17756d4.m116661e(context);
        this.f128923g = new c();
        m117686g();
    }

    /* JADX INFO: renamed from: a */
    private void m117683a(C17732c c17732c) {
        this.f128921e.setImageBitmap(c17732c.m116544c().getBitmap());
        this.f128921e.setOnClickListener(this.f128934r);
    }

    @Override // com.p346my.target.InterfaceC18072v4
    /* JADX INFO: renamed from: a */
    public void mo116997a() {
        this.f128918b.m117269g();
    }

    @Override // com.p346my.target.InterfaceC18072v4
    /* JADX INFO: renamed from: a */
    public void mo116998a(int i3) {
        this.f128918b.m117257a(i3);
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m117684a(View view) {
        C17892l4.a aVar = this.f128908A;
        if (aVar != null) {
            aVar.m117231a();
        }
    }

    @Override // com.p346my.target.InterfaceC18072v4
    /* JADX INFO: renamed from: a */
    public void mo117001a(C17720b4 c17720b4) {
        this.f128918b.setOnClickListener(null);
        this.f128931o.setVisibility(8);
        this.f128918b.m117262b(c17720b4);
        mo117011d();
        this.f128909B = 4;
        this.f128917a.setVisibility(8);
        this.f128920d.setVisibility(8);
        this.f128919c.setVisibility(8);
        this.f128936t.setVisibility(8);
        this.f128930n.setVisibility(8);
    }

    @Override // com.p346my.target.InterfaceC18072v4
    /* JADX INFO: renamed from: a */
    public void mo117003a(boolean z2) {
        this.f128918b.m117264b(true);
    }

    @Override // com.p346my.target.InterfaceC18072v4
    /* JADX INFO: renamed from: b */
    public void mo117004b() {
        this.f128918b.m117271i();
        m117689j();
    }

    @Override // com.p346my.target.InterfaceC18072v4
    /* JADX INFO: renamed from: b */
    public final void mo117006b(boolean z2) {
        String str;
        C17907m2 c17907m2 = this.f128931o;
        if (z2) {
            c17907m2.m117307a(this.f128940x, false);
            str = "sound_off";
        } else {
            c17907m2.m117307a(this.f128939w, false);
            str = "sound_on";
        }
        c17907m2.setContentDescription(str);
    }

    @Override // com.p346my.target.InterfaceC18072v4
    /* JADX INFO: renamed from: c */
    public void mo117009c(boolean z2) {
        this.f128918b.m117260a(z2);
        m117685f();
    }

    @Override // com.p346my.target.InterfaceC18072v4
    /* JADX INFO: renamed from: c */
    public boolean mo117010c() {
        return this.f128918b.m117266d();
    }

    @Override // com.p346my.target.InterfaceC18088w4
    /* JADX INFO: renamed from: d */
    public void mo117011d() {
        this.f128927k.setText(this.f128914G);
        this.f128927k.setTextSize(2, 16.0f);
        this.f128927k.setVisibility(0);
        this.f128927k.setTextColor(-1);
        this.f128927k.setEnabled(true);
        TextView textView = this.f128927k;
        int i3 = this.f128937u;
        textView.setPadding(i3, i3, i3, i3);
        C17881ka.m117164a(this.f128927k, -2013265920, -1, -1, this.f128928l.m117183b(1), this.f128928l.m117183b(4));
        this.f128916I = true;
    }

    @Override // com.p346my.target.InterfaceC18072v4
    public void destroy() {
        this.f128918b.m117256a();
    }

    @Override // com.p346my.target.InterfaceC18072v4
    /* JADX INFO: renamed from: e */
    public void mo117012e() {
        this.f128930n.setVisibility(8);
        m117690k();
    }

    /* JADX INFO: renamed from: f */
    public void m117685f() {
        this.f128909B = 0;
        this.f128917a.setVisibility(8);
        this.f128920d.setVisibility(8);
        this.f128919c.setVisibility(8);
        this.f128936t.setVisibility(8);
    }

    /* JADX INFO: renamed from: g */
    public final void m117686g() {
        setBackgroundColor(-16777216);
        int i3 = this.f128937u;
        this.f128918b.setBackgroundColor(-16777216);
        this.f128918b.m117265c();
        this.f128936t.setBackgroundColor(-1728053248);
        this.f128936t.setVisibility(8);
        this.f128927k.setTextSize(2, 16.0f);
        this.f128927k.setTransformationMethod(null);
        TextView textView = this.f128927k;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        this.f128927k.setVisibility(8);
        this.f128927k.setTextAlignment(4);
        this.f128927k.setTextColor(-1);
        C17881ka.m117164a(this.f128927k, -2013265920, -1, -1, this.f128928l.m117183b(1), this.f128928l.m117183b(4));
        this.f128924h.setMaxLines(2);
        this.f128924h.setEllipsize(truncateAt);
        this.f128924h.setTextSize(2, 18.0f);
        this.f128924h.setTextColor(-1);
        C17881ka.m117164a(this.f128926j, -2013265920, -1, -1, this.f128928l.m117183b(1), this.f128928l.m117183b(4));
        this.f128926j.setTextColor(-1);
        this.f128926j.setTransformationMethod(null);
        this.f128926j.setGravity(1);
        this.f128926j.setTextSize(2, 16.0f);
        this.f128926j.setMinimumWidth(this.f128928l.m117183b(100));
        this.f128926j.setPadding(i3, i3, i3, i3);
        this.f128924h.setShadowLayer(this.f128928l.m117183b(1), this.f128928l.m117183b(1), this.f128928l.m117183b(1), -16777216);
        this.f128929m.setTextColor(-3355444);
        this.f128929m.setMaxEms(10);
        this.f128929m.setShadowLayer(this.f128928l.m117183b(1), this.f128928l.m117183b(1), this.f128928l.m117183b(1), -16777216);
        this.f128917a.setOnClickListener(this.f128934r);
        this.f128917a.setGravity(17);
        this.f128917a.setVisibility(8);
        this.f128917a.setPadding(this.f128928l.m117183b(8), 0, this.f128928l.m117183b(8), 0);
        this.f128935s.setSingleLine();
        this.f128935s.setEllipsize(truncateAt);
        TextView textView2 = this.f128935s;
        textView2.setTypeface(textView2.getTypeface(), 1);
        this.f128935s.setTextColor(-1);
        this.f128935s.setTextSize(2, 16.0f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = this.f128928l.m117183b(4);
        this.f128932p.setPadding(this.f128928l.m117183b(16), this.f128928l.m117183b(16), this.f128928l.m117183b(16), this.f128928l.m117183b(16));
        this.f128919c.setOnClickListener(this.f128934r);
        this.f128919c.setVisibility(8);
        this.f128919c.setPadding(this.f128928l.m117183b(16), this.f128928l.m117183b(16), this.f128928l.m117183b(16), this.f128928l.m117183b(16));
        this.f128920d.setOnClickListener(this.f128934r);
        this.f128920d.setVisibility(8);
        this.f128920d.setPadding(this.f128928l.m117183b(16), this.f128928l.m117183b(16), this.f128928l.m117183b(16), this.f128928l.m117183b(16));
        Bitmap bitmapM116659c = AbstractC17756d4.m116659c(getContext());
        if (bitmapM116659c != null) {
            this.f128920d.setImageBitmap(bitmapM116659c);
        }
        Bitmap bitmapM116658b = AbstractC17756d4.m116658b(getContext());
        if (bitmapM116658b != null) {
            this.f128919c.setImageBitmap(bitmapM116658b);
        }
        C17881ka.m117164a(this.f128919c, -2013265920, -1, -1, this.f128928l.m117183b(1), this.f128928l.m117183b(4));
        C17881ka.m117164a(this.f128920d, -2013265920, -1, -1, this.f128928l.m117183b(1), this.f128928l.m117183b(4));
        C17881ka.m117164a(this.f128932p, -2013265920, -1, -1, this.f128928l.m117183b(1), this.f128928l.m117183b(4));
        this.f128925i.setStarSize(this.f128928l.m117183b(12));
        this.f128930n.setVisibility(8);
        this.f128921e.setFixedHeight(this.f128941y);
        addView(this.f128918b);
        addView(this.f128936t);
        addView(this.f128931o);
        addView(this.f128927k);
        addView(this.f128930n);
        addView(this.f128917a);
        addView(this.f128919c);
        addView(this.f128920d);
        addView(this.f128925i);
        addView(this.f128929m);
        addView(this.f128926j);
        addView(this.f128924h);
        addView(this.f128921e);
        this.f128917a.addView(this.f128932p);
        this.f128917a.addView(this.f128935s, layoutParams);
    }

    @Override // com.p346my.target.InterfaceC18088w4
    @NonNull
    public View getCloseButton() {
        return this.f128927k;
    }

    @Override // com.p346my.target.InterfaceC18072v4
    @NonNull
    public C17896l8 getPromoMediaView() {
        return this.f128918b;
    }

    @Override // com.p346my.target.InterfaceC18088w4
    @NonNull
    public View getView() {
        return this;
    }

    /* JADX INFO: renamed from: h */
    public void m117687h() {
        this.f128909B = 2;
        this.f128917a.setVisibility(8);
        this.f128920d.setVisibility(8);
        this.f128919c.setVisibility(0);
        this.f128936t.setVisibility(8);
    }

    /* JADX INFO: renamed from: i */
    public final void m117688i() {
        this.f128909B = 1;
        this.f128917a.setVisibility(8);
        this.f128920d.setVisibility(0);
        this.f128919c.setVisibility(8);
        this.f128936t.setVisibility(0);
    }

    @Override // com.p346my.target.InterfaceC18072v4
    public boolean isPlaying() {
        return this.f128918b.m117267e();
    }

    /* JADX INFO: renamed from: j */
    public final void m117689j() {
        this.f128917a.setVisibility(8);
        this.f128920d.setVisibility(8);
        if (this.f128909B != 2) {
            this.f128919c.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m117690k() {
        this.f128909B = 4;
        if (this.f128913F) {
            this.f128917a.setVisibility(0);
            this.f128936t.setVisibility(0);
        }
        this.f128920d.setVisibility(8);
        this.f128919c.setVisibility(8);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        int i7 = i5 - i3;
        int i8 = i6 - i4;
        int measuredWidth = this.f128918b.getMeasuredWidth();
        int measuredHeight = this.f128918b.getMeasuredHeight();
        int i9 = (i7 - measuredWidth) >> 1;
        int i10 = (i8 - measuredHeight) >> 1;
        this.f128918b.layout(i9, i10, measuredWidth + i9, measuredHeight + i10);
        this.f128936t.layout(this.f128918b.getLeft(), this.f128918b.getTop(), this.f128918b.getRight(), this.f128918b.getBottom());
        int measuredWidth2 = this.f128920d.getMeasuredWidth();
        int i11 = i5 >> 1;
        int i12 = measuredWidth2 >> 1;
        int i13 = i6 >> 1;
        int measuredHeight2 = this.f128920d.getMeasuredHeight() >> 1;
        this.f128920d.layout(i11 - i12, i13 - measuredHeight2, i12 + i11, measuredHeight2 + i13);
        int measuredWidth3 = this.f128919c.getMeasuredWidth();
        int i14 = measuredWidth3 >> 1;
        int measuredHeight3 = this.f128919c.getMeasuredHeight() >> 1;
        this.f128919c.layout(i11 - i14, i13 - measuredHeight3, i14 + i11, measuredHeight3 + i13);
        int measuredWidth4 = this.f128917a.getMeasuredWidth();
        int i15 = measuredWidth4 >> 1;
        int measuredHeight4 = this.f128917a.getMeasuredHeight() >> 1;
        this.f128917a.layout(i11 - i15, i13 - measuredHeight4, i11 + i15, i13 + measuredHeight4);
        TextView textView = this.f128927k;
        int i16 = this.f128937u;
        textView.layout(i16, i16, textView.getMeasuredWidth() + i16, this.f128937u + this.f128927k.getMeasuredHeight());
        if (i7 <= i8) {
            this.f128931o.layout(((this.f128918b.getRight() - this.f128937u) - this.f128931o.getMeasuredWidth()) + this.f128931o.getPadding(), ((this.f128918b.getBottom() - this.f128937u) - this.f128931o.getMeasuredHeight()) + this.f128931o.getPadding(), (this.f128918b.getRight() - this.f128937u) + this.f128931o.getPadding(), (this.f128918b.getBottom() - this.f128937u) + this.f128931o.getPadding());
            this.f128921e.layout((this.f128918b.getRight() - this.f128937u) - this.f128921e.getMeasuredWidth(), this.f128918b.getTop() + this.f128937u, this.f128918b.getRight() - this.f128937u, this.f128918b.getTop() + this.f128937u + this.f128921e.getMeasuredHeight());
            int i17 = this.f128937u;
            int measuredHeight5 = this.f128924h.getMeasuredHeight() + this.f128925i.getMeasuredHeight() + this.f128929m.getMeasuredHeight() + this.f128926j.getMeasuredHeight();
            int bottom = getBottom() - this.f128918b.getBottom();
            if ((i17 * 3) + measuredHeight5 > bottom) {
                i17 = (bottom - measuredHeight5) / 3;
            }
            TextView textView2 = this.f128924h;
            int i18 = i7 >> 1;
            textView2.layout(i18 - (textView2.getMeasuredWidth() >> 1), this.f128918b.getBottom() + i17, (this.f128924h.getMeasuredWidth() >> 1) + i18, this.f128918b.getBottom() + i17 + this.f128924h.getMeasuredHeight());
            StarsRatingView starsRatingView = this.f128925i;
            starsRatingView.layout(i18 - (starsRatingView.getMeasuredWidth() >> 1), this.f128924h.getBottom() + i17, (this.f128925i.getMeasuredWidth() >> 1) + i18, this.f128924h.getBottom() + i17 + this.f128925i.getMeasuredHeight());
            TextView textView3 = this.f128929m;
            textView3.layout(i18 - (textView3.getMeasuredWidth() >> 1), this.f128924h.getBottom() + i17, (this.f128929m.getMeasuredWidth() >> 1) + i18, this.f128924h.getBottom() + i17 + this.f128929m.getMeasuredHeight());
            Button button = this.f128926j;
            button.layout(i18 - (button.getMeasuredWidth() >> 1), this.f128925i.getBottom() + i17, i18 + (this.f128926j.getMeasuredWidth() >> 1), this.f128925i.getBottom() + i17 + this.f128926j.getMeasuredHeight());
            this.f128930n.layout(this.f128937u, (this.f128918b.getBottom() - this.f128937u) - this.f128930n.getMeasuredHeight(), this.f128937u + this.f128930n.getMeasuredWidth(), this.f128918b.getBottom() - this.f128937u);
            return;
        }
        int iMax = Math.max(this.f128926j.getMeasuredHeight(), Math.max(this.f128924h.getMeasuredHeight(), this.f128925i.getMeasuredHeight()));
        Button button2 = this.f128926j;
        int measuredWidth5 = (i7 - this.f128937u) - button2.getMeasuredWidth();
        int measuredHeight6 = ((i8 - this.f128937u) - this.f128926j.getMeasuredHeight()) - ((iMax - this.f128926j.getMeasuredHeight()) >> 1);
        int i19 = this.f128937u;
        button2.layout(measuredWidth5, measuredHeight6, i7 - i19, (i8 - i19) - ((iMax - this.f128926j.getMeasuredHeight()) >> 1));
        this.f128931o.layout((this.f128926j.getRight() - this.f128931o.getMeasuredWidth()) + this.f128931o.getPadding(), (((this.f128918b.getBottom() - (this.f128937u << 1)) - this.f128931o.getMeasuredHeight()) - iMax) + this.f128931o.getPadding(), this.f128926j.getRight() + this.f128931o.getPadding(), ((this.f128918b.getBottom() - (this.f128937u << 1)) - iMax) + this.f128931o.getPadding());
        this.f128921e.layout(this.f128926j.getRight() - this.f128921e.getMeasuredWidth(), this.f128937u, this.f128926j.getRight(), this.f128937u + this.f128921e.getMeasuredHeight());
        StarsRatingView starsRatingView2 = this.f128925i;
        int left = (this.f128926j.getLeft() - this.f128937u) - this.f128925i.getMeasuredWidth();
        int measuredHeight7 = ((i8 - this.f128937u) - this.f128925i.getMeasuredHeight()) - ((iMax - this.f128925i.getMeasuredHeight()) >> 1);
        int left2 = this.f128926j.getLeft();
        int i20 = this.f128937u;
        starsRatingView2.layout(left, measuredHeight7, left2 - i20, (i8 - i20) - ((iMax - this.f128925i.getMeasuredHeight()) >> 1));
        TextView textView4 = this.f128929m;
        int left3 = (this.f128926j.getLeft() - this.f128937u) - this.f128929m.getMeasuredWidth();
        int measuredHeight8 = ((i8 - this.f128937u) - this.f128929m.getMeasuredHeight()) - ((iMax - this.f128929m.getMeasuredHeight()) >> 1);
        int left4 = this.f128926j.getLeft();
        int i21 = this.f128937u;
        textView4.layout(left3, measuredHeight8, left4 - i21, (i8 - i21) - ((iMax - this.f128929m.getMeasuredHeight()) >> 1));
        int iMin = Math.min(this.f128925i.getLeft(), this.f128929m.getLeft());
        TextView textView5 = this.f128924h;
        int measuredWidth6 = (iMin - this.f128937u) - textView5.getMeasuredWidth();
        int measuredHeight9 = ((i8 - this.f128937u) - this.f128924h.getMeasuredHeight()) - ((iMax - this.f128924h.getMeasuredHeight()) >> 1);
        int i22 = this.f128937u;
        textView5.layout(measuredWidth6, measuredHeight9, iMin - i22, (i8 - i22) - ((iMax - this.f128924h.getMeasuredHeight()) >> 1));
        C18062ua c18062ua = this.f128930n;
        int i23 = this.f128937u;
        c18062ua.layout(i23, ((i8 - i23) - c18062ua.getMeasuredHeight()) - ((iMax - this.f128930n.getMeasuredHeight()) >> 1), this.f128937u + this.f128930n.getMeasuredWidth(), (i8 - this.f128937u) - ((iMax - this.f128930n.getMeasuredHeight()) >> 1));
    }

    @Override // android.view.View
    public void onMeasure(int i3, int i4) {
        View view;
        this.f128931o.measure(View.MeasureSpec.makeMeasureSpec(this.f128941y, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f128941y, 1073741824));
        this.f128930n.measure(View.MeasureSpec.makeMeasureSpec(this.f128941y, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f128941y, 1073741824));
        int size = View.MeasureSpec.getSize(i3);
        int size2 = View.MeasureSpec.getSize(i4);
        this.f128918b.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
        int i5 = this.f128937u << 1;
        int measuredWidth = size - i5;
        int i6 = size2 - i5;
        this.f128927k.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth / 2, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i6, Integer.MIN_VALUE));
        this.f128921e.measure(View.MeasureSpec.makeMeasureSpec(this.f128941y, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(this.f128941y, Integer.MIN_VALUE));
        this.f128919c.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i6, Integer.MIN_VALUE));
        this.f128920d.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i6, Integer.MIN_VALUE));
        this.f128917a.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i6, Integer.MIN_VALUE));
        this.f128925i.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i6, Integer.MIN_VALUE));
        this.f128936t.measure(View.MeasureSpec.makeMeasureSpec(this.f128918b.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(this.f128918b.getMeasuredHeight(), 1073741824));
        this.f128926j.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i6, Integer.MIN_VALUE));
        this.f128924h.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i6, Integer.MIN_VALUE));
        this.f128929m.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i6, Integer.MIN_VALUE));
        if (size > size2) {
            int measuredWidth2 = this.f128926j.getMeasuredWidth();
            int measuredWidth3 = this.f128924h.getMeasuredWidth();
            if (this.f128930n.getMeasuredWidth() + measuredWidth3 + Math.max(this.f128925i.getMeasuredWidth(), this.f128929m.getMeasuredWidth()) + measuredWidth2 + (this.f128937u * 3) > measuredWidth) {
                int measuredWidth4 = (measuredWidth - this.f128930n.getMeasuredWidth()) - (this.f128937u * 3);
                int i7 = measuredWidth4 / 3;
                this.f128926j.measure(View.MeasureSpec.makeMeasureSpec(i7, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i6, Integer.MIN_VALUE));
                this.f128925i.measure(View.MeasureSpec.makeMeasureSpec(i7, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i6, Integer.MIN_VALUE));
                this.f128929m.measure(View.MeasureSpec.makeMeasureSpec(i7, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i6, Integer.MIN_VALUE));
                measuredWidth = ((measuredWidth4 - this.f128926j.getMeasuredWidth()) - this.f128929m.getMeasuredWidth()) - this.f128925i.getMeasuredWidth();
                view = this.f128924h;
                view.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i6, Integer.MIN_VALUE));
            }
        } else {
            int measuredHeight = this.f128924h.getMeasuredHeight() + this.f128925i.getMeasuredHeight() + this.f128929m.getMeasuredHeight() + this.f128926j.getMeasuredHeight();
            int measuredHeight2 = (size2 - this.f128918b.getMeasuredHeight()) / 2;
            int i8 = this.f128937u;
            if (measuredHeight + (i8 * 3) > measuredHeight2) {
                int i9 = i8 / 2;
                this.f128926j.setPadding(i8, i9, i8, i9);
                view = this.f128926j;
                view.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i6, Integer.MIN_VALUE));
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override // com.p346my.target.InterfaceC18072v4
    public void pause() {
        int i3 = this.f128909B;
        if (i3 == 0 || i3 == 2) {
            m117688i();
            this.f128918b.m117268f();
        }
    }

    @Override // com.p346my.target.InterfaceC18088w4
    public void setBanner(@NonNull C17720b4 c17720b4) {
        String str;
        this.f128918b.m117263b(c17720b4, 1);
        C17757d5 videoBanner = c17720b4.getVideoBanner();
        if (videoBanner == null) {
            return;
        }
        this.f128930n.setMax(c17720b4.getDuration());
        this.f128913F = videoBanner.isAllowReplay();
        this.f128912E = c17720b4.isAllowClose();
        this.f128926j.setText(c17720b4.getCtaText());
        this.f128924h.setText(c17720b4.getTitle());
        if ("store".equals(c17720b4.getNavigationType())) {
            if (c17720b4.getRating() > 0.0f) {
                this.f128925i.setVisibility(0);
                this.f128925i.setRating(c17720b4.getRating());
            } else {
                this.f128925i.setVisibility(8);
            }
            this.f128929m.setVisibility(8);
        } else {
            this.f128925i.setVisibility(8);
            this.f128929m.setVisibility(0);
            this.f128929m.setText(c17720b4.getDomain());
        }
        this.f128914G = videoBanner.getCloseActionText();
        this.f128915H = videoBanner.getCloseDelayActionText();
        this.f128927k.setText(this.f128914G);
        if (videoBanner.isAllowClose() && videoBanner.isAutoPlay()) {
            if (videoBanner.getAllowCloseDelay() > 0.0f) {
                this.f128911D = videoBanner.getAllowCloseDelay();
                this.f128927k.setEnabled(false);
                this.f128927k.setTextColor(-3355444);
                TextView textView = this.f128927k;
                int i3 = this.f128938v;
                textView.setPadding(i3, i3, i3, i3);
                C17881ka.m117164a(this.f128927k, -2013265920, -2013265920, -3355444, this.f128928l.m117183b(1), this.f128928l.m117183b(4));
                this.f128927k.setTextSize(2, 12.0f);
            } else {
                TextView textView2 = this.f128927k;
                int i4 = this.f128937u;
                textView2.setPadding(i4, i4, i4, i4);
                this.f128927k.setVisibility(0);
            }
        }
        this.f128935s.setText(videoBanner.getReplayActionText());
        Bitmap bitmapM116660d = AbstractC17756d4.m116660d(getContext());
        if (bitmapM116660d != null) {
            this.f128932p.setImageBitmap(bitmapM116660d);
        }
        if (videoBanner.isAutoPlay()) {
            mo117009c(true);
            m117685f();
        } else {
            m117688i();
        }
        this.f128910C = videoBanner.getDuration();
        C17907m2 c17907m2 = this.f128931o;
        c17907m2.setOnClickListener(new View.OnClickListener() { // from class: com.my.target.je
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f128340b.m117684a(view);
            }
        });
        if (videoBanner.isAutoMute()) {
            c17907m2.m117307a(this.f128940x, false);
            str = "sound_off";
        } else {
            c17907m2.m117307a(this.f128939w, false);
            str = "sound_on";
        }
        c17907m2.setContentDescription(str);
        C17732c adChoices = c17720b4.getAdChoices();
        if (adChoices != null) {
            m117683a(adChoices);
        } else {
            this.f128921e.setVisibility(8);
        }
    }

    @Override // com.p346my.target.InterfaceC18088w4
    public void setClickArea(@NonNull C18100x0 c18100x0) {
        AbstractC17864ja.m117087a("PromoStyle1View: Apply click area " + c18100x0.m118192a() + " to view");
        setOnClickListener((c18100x0.f129442l || c18100x0.f129443m) ? this.f128923g : null);
        this.f128926j.setOnClickListener((c18100x0.f129437g || c18100x0.f129443m) ? this.f128923g : null);
        this.f128924h.setOnClickListener((c18100x0.f129431a || c18100x0.f129443m) ? this.f128923g : null);
        this.f128925i.setOnClickListener((c18100x0.f129435e || c18100x0.f129443m) ? this.f128923g : null);
        this.f128929m.setOnClickListener((c18100x0.f129440j || c18100x0.f129443m) ? this.f128923g : null);
        this.f128918b.getClickableLayout().setOnClickListener((c18100x0.f129444n || c18100x0.f129443m) ? this.f128923g : this.f128933q);
    }

    @Override // com.p346my.target.InterfaceC18088w4
    public void setInterstitialPromoViewListener(@Nullable InterfaceC18088w4.a aVar) {
        this.f128942z = aVar;
    }

    @Override // com.p346my.target.InterfaceC18072v4
    public void setMediaListener(@Nullable C17892l4.a aVar) {
        this.f128908A = aVar;
        this.f128918b.setInterstitialPromoViewListener(aVar);
    }

    @Override // com.p346my.target.InterfaceC18072v4
    public void setTimeChanged(float f3) {
        if (!this.f128916I && this.f128912E) {
            float f4 = this.f128911D;
            if (f4 > 0.0f && f4 >= f3) {
                if (this.f128927k.getVisibility() != 0) {
                    this.f128927k.setVisibility(0);
                }
                if (this.f128915H != null) {
                    int iCeil = (int) Math.ceil(this.f128911D - f3);
                    String strValueOf = String.valueOf(iCeil);
                    if (this.f128911D > 9.0f && iCeil <= 9) {
                        strValueOf = "0" + strValueOf;
                    }
                    this.f128927k.setText(this.f128915H.replace("%d", strValueOf));
                }
            }
        }
        if (this.f128930n.getVisibility() != 0) {
            this.f128930n.setVisibility(0);
        }
        this.f128930n.setProgress(f3 / this.f128910C);
        this.f128930n.setDigit((int) Math.ceil(this.f128910C - f3));
    }
}
