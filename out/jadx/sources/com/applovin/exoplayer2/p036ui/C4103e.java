package com.applovin.exoplayer2.p036ui;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.applovin.impl.AbstractC4198b1;
import com.applovin.impl.AbstractC4283db;
import com.applovin.impl.AbstractC4370fo;
import com.applovin.impl.AbstractC4435hf;
import com.applovin.impl.AbstractC5288xp;
import com.applovin.impl.C4175af;
import com.applovin.impl.C4759nh;
import com.applovin.impl.C4833ph;
import com.applovin.impl.C4840po;
import com.applovin.impl.C4865q6;
import com.applovin.impl.C4916rk;
import com.applovin.impl.C4922rq;
import com.applovin.impl.C4946sd;
import com.applovin.impl.C5114t;
import com.applovin.impl.C5139to;
import com.applovin.impl.C5165ud;
import com.applovin.impl.C5289xq;
import com.applovin.impl.InterfaceC4876qh;
import com.applovin.impl.InterfaceC4937s4;
import com.applovin.impl.InterfaceC4940s7;
import com.applovin.impl.InterfaceC5102so;
import com.applovin.impl.u10;
import com.applovin.impl.v10;
import com.applovin.sdk.C5388R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: renamed from: com.applovin.exoplayer2.ui.e */
/* JADX INFO: loaded from: classes13.dex */
public class C4103e extends FrameLayout {

    /* JADX INFO: renamed from: A */
    private boolean f52702A;

    /* JADX INFO: renamed from: a */
    private final a f52703a;

    /* JADX INFO: renamed from: b */
    private final AspectRatioFrameLayout f52704b;

    /* JADX INFO: renamed from: c */
    private final View f52705c;

    /* JADX INFO: renamed from: d */
    private final View f52706d;

    /* JADX INFO: renamed from: f */
    private final boolean f52707f;

    /* JADX INFO: renamed from: g */
    private final ImageView f52708g;

    /* JADX INFO: renamed from: h */
    private final SubtitleView f52709h;

    /* JADX INFO: renamed from: i */
    private final View f52710i;

    /* JADX INFO: renamed from: j */
    private final TextView f52711j;

    /* JADX INFO: renamed from: k */
    private final C4102d f52712k;

    /* JADX INFO: renamed from: l */
    private final FrameLayout f52713l;

    /* JADX INFO: renamed from: m */
    private final FrameLayout f52714m;

    /* JADX INFO: renamed from: n */
    private InterfaceC4876qh f52715n;

    /* JADX INFO: renamed from: o */
    private boolean f52716o;

    /* JADX INFO: renamed from: p */
    private C4102d.e f52717p;

    /* JADX INFO: renamed from: q */
    private boolean f52718q;

    /* JADX INFO: renamed from: r */
    private Drawable f52719r;

    /* JADX INFO: renamed from: s */
    private int f52720s;

    /* JADX INFO: renamed from: t */
    private boolean f52721t;

    /* JADX INFO: renamed from: u */
    private CharSequence f52722u;

    /* JADX INFO: renamed from: v */
    private int f52723v;

    /* JADX INFO: renamed from: w */
    private boolean f52724w;

    /* JADX INFO: renamed from: x */
    private boolean f52725x;

    /* JADX INFO: renamed from: y */
    private boolean f52726y;

    /* JADX INFO: renamed from: z */
    private int f52727z;

    /* JADX INFO: renamed from: com.applovin.exoplayer2.ui.e$a */
    /* JADX INFO: loaded from: classes7.dex */
    private final class a implements InterfaceC4876qh.e, View.OnLayoutChangeListener, View.OnClickListener, C4102d.e {

        /* JADX INFO: renamed from: a */
        private final AbstractC4370fo.b f52728a = new AbstractC4370fo.b();

        /* JADX INFO: renamed from: b */
        private Object f52729b;

        public a() {
        }

        @Override // com.applovin.impl.InterfaceC4876qh.e
        /* JADX INFO: renamed from: a */
        public void mo45521a() {
            if (C4103e.this.f52705c != null) {
                C4103e.this.f52705c.setVisibility(4);
            }
        }

        @Override // com.applovin.impl.InterfaceC4876qh.e
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo45522a(float f3) {
            v10.m53083b(this, f3);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.e, com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo45524a(int i3) {
            v10.m53084c(this, i3);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.e
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo45525a(int i3, int i4) {
            v10.m53085d(this, i3, i4);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.e
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo45526a(C4175af c4175af) {
            v10.m53086e(this, c4175af);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.e, com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo45527a(AbstractC4370fo abstractC4370fo, int i3) {
            v10.m53087f(this, abstractC4370fo, i3);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.e, com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo45528a(C4759nh c4759nh) {
            v10.m53088g(this, c4759nh);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.e, com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo45529a(C4833ph c4833ph) {
            v10.m53089h(this, c4833ph);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.e, com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: a */
        public void mo45530a(C4840po c4840po, C5139to c5139to) {
            InterfaceC4876qh interfaceC4876qh = (InterfaceC4876qh) AbstractC4198b1.m46363a(C4103e.this.f52715n);
            AbstractC4370fo abstractC4370foMo46506n = interfaceC4876qh.mo46506n();
            if (abstractC4370foMo46506n.m48074c()) {
                this.f52729b = null;
            } else if (interfaceC4876qh.mo46503k().m50724a()) {
                Object obj = this.f52729b;
                if (obj != null) {
                    int iMo46326a = abstractC4370foMo46506n.mo46326a(obj);
                    if (iMo46326a != -1) {
                        if (interfaceC4876qh.mo46512t() == abstractC4370foMo46506n.m48070a(iMo46326a, this.f52728a).f54486c) {
                            return;
                        }
                    }
                    this.f52729b = null;
                }
            } else {
                this.f52729b = abstractC4370foMo46506n.mo46328a(interfaceC4876qh.mo46513v(), this.f52728a, true).f54485b;
            }
            C4103e.this.m45652c(false);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.e
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo45531a(C4865q6 c4865q6) {
            v10.m53091j(this, c4865q6);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.e, com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo45532a(InterfaceC4876qh.b bVar) {
            v10.m53092k(this, bVar);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.e, com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: a */
        public void mo45533a(InterfaceC4876qh.f fVar, InterfaceC4876qh.f fVar2, int i3) {
            if (C4103e.this.m45653d() && C4103e.this.f52725x) {
                C4103e.this.m45674c();
            }
        }

        @Override // com.applovin.impl.InterfaceC4876qh.e, com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo45534a(InterfaceC4876qh interfaceC4876qh, InterfaceC4876qh.d dVar) {
            v10.m53094m(this, interfaceC4876qh, dVar);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.e, com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo45535a(C4946sd c4946sd, int i3) {
            v10.m53095n(this, c4946sd, i3);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.e, com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo45536a(C5165ud c5165ud) {
            v10.m53096o(this, c5165ud);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.e
        /* JADX INFO: renamed from: a */
        public void mo45537a(C5289xq c5289xq) {
            C4103e.this.m45660h();
        }

        @Override // com.applovin.impl.InterfaceC4876qh.e
        /* JADX INFO: renamed from: a */
        public void mo45538a(List list) {
            if (C4103e.this.f52709h != null) {
                C4103e.this.f52709h.setCues(list);
            }
        }

        @Override // com.applovin.impl.InterfaceC4876qh.e
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo45539a(boolean z2) {
            v10.m53099r(this, z2);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.e, com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: a */
        public void mo45540a(boolean z2, int i3) {
            C4103e.this.m45662i();
            C4103e.this.m45666k();
        }

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: b */
        public /* synthetic */ void mo45541b() {
            u10.m52803l(this);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.e, com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: b */
        public void mo45542b(int i3) {
            C4103e.this.m45662i();
            C4103e.this.m45668l();
            C4103e.this.m45666k();
        }

        @Override // com.applovin.impl.InterfaceC4876qh.e
        /* JADX INFO: renamed from: b */
        public /* synthetic */ void mo45543b(int i3, boolean z2) {
            v10.m53102u(this, i3, z2);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.e, com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: b */
        public /* synthetic */ void mo45544b(C4759nh c4759nh) {
            v10.m53103v(this, c4759nh);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.e, com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: b */
        public /* synthetic */ void mo45545b(boolean z2) {
            v10.m53104w(this, z2);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: b */
        public /* synthetic */ void mo45546b(boolean z2, int i3) {
            u10.m52806o(this, z2, i3);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.e, com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: c */
        public /* synthetic */ void mo45548c(int i3) {
            v10.m53105x(this, i3);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.e, com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: c */
        public /* synthetic */ void mo45549c(boolean z2) {
            v10.m53106y(this, z2);
        }

        @Override // com.applovin.exoplayer2.p036ui.C4102d.e
        /* JADX INFO: renamed from: d */
        public void mo45635d(int i3) {
            C4103e.this.m45664j();
        }

        @Override // com.applovin.impl.InterfaceC4876qh.e, com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: d */
        public /* synthetic */ void mo45551d(boolean z2) {
            v10.m53107z(this, z2);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: e */
        public /* synthetic */ void mo45552e(int i3) {
            u10.m52810s(this, i3);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: e */
        public /* synthetic */ void mo45553e(boolean z2) {
            u10.m52811t(this, z2);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C4103e.this.m45659g();
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
            C4103e.m45648b((TextureView) view, C4103e.this.f52727z);
        }
    }

    public C4103e(Context context) {
        this(context, null);
    }

    public C4103e(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public C4103e(Context context, AttributeSet attributeSet, int i3) {
        int i4;
        int i5;
        boolean z2;
        boolean z3;
        int i6;
        boolean z4;
        int i7;
        boolean z5;
        int i8;
        boolean z6;
        int i9;
        boolean z7;
        boolean z8;
        boolean z9;
        super(context, attributeSet, i3);
        a aVar = new a();
        this.f52703a = aVar;
        if (isInEditMode()) {
            this.f52704b = null;
            this.f52705c = null;
            this.f52706d = null;
            this.f52707f = false;
            this.f52708g = null;
            this.f52709h = null;
            this.f52710i = null;
            this.f52711j = null;
            this.f52712k = null;
            this.f52713l = null;
            this.f52714m = null;
            ImageView imageView = new ImageView(context);
            if (AbstractC5288xp.f60487a >= 23) {
                m45647b(getResources(), imageView);
            } else {
                m45638a(getResources(), imageView);
            }
            addView(imageView);
            return;
        }
        int i10 = C5388R.layout.applovin_exo_player_view;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, C5388R.styleable.AppLovinPlayerView, i3, 0);
            try {
                boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(C5388R.styleable.AppLovinPlayerView_al_shutter_background_color);
                int color = typedArrayObtainStyledAttributes.getColor(C5388R.styleable.AppLovinPlayerView_al_shutter_background_color, 0);
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(C5388R.styleable.AppLovinPlayerView_al_player_layout_id, i10);
                boolean z10 = typedArrayObtainStyledAttributes.getBoolean(C5388R.styleable.AppLovinPlayerView_al_use_artwork, true);
                int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(C5388R.styleable.AppLovinPlayerView_al_default_artwork, 0);
                boolean z11 = typedArrayObtainStyledAttributes.getBoolean(C5388R.styleable.AppLovinPlayerView_al_use_controller, true);
                int i11 = typedArrayObtainStyledAttributes.getInt(C5388R.styleable.AppLovinPlayerView_al_surface_type, 1);
                int i12 = typedArrayObtainStyledAttributes.getInt(C5388R.styleable.AppLovinPlayerView_al_resize_mode, 0);
                int i13 = typedArrayObtainStyledAttributes.getInt(C5388R.styleable.AppLovinPlayerView_al_show_timeout, 5000);
                boolean z12 = typedArrayObtainStyledAttributes.getBoolean(C5388R.styleable.AppLovinPlayerView_al_hide_on_touch, true);
                boolean z13 = typedArrayObtainStyledAttributes.getBoolean(C5388R.styleable.AppLovinPlayerView_al_auto_show, true);
                int integer = typedArrayObtainStyledAttributes.getInteger(C5388R.styleable.AppLovinPlayerView_al_show_buffering, 0);
                this.f52721t = typedArrayObtainStyledAttributes.getBoolean(C5388R.styleable.AppLovinPlayerView_al_keep_content_on_player_reset, this.f52721t);
                boolean z14 = typedArrayObtainStyledAttributes.getBoolean(C5388R.styleable.AppLovinPlayerView_al_hide_during_ads, true);
                typedArrayObtainStyledAttributes.recycle();
                i10 = resourceId;
                z4 = z12;
                i4 = i13;
                z3 = z14;
                i6 = i12;
                z2 = z13;
                i5 = integer;
                z7 = z11;
                i9 = resourceId2;
                z6 = z10;
                i8 = color;
                z5 = zHasValue;
                i7 = i11;
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        } else {
            i4 = 5000;
            i5 = 0;
            z2 = true;
            z3 = true;
            i6 = 0;
            z4 = true;
            i7 = 1;
            z5 = false;
            i8 = 0;
            z6 = true;
            i9 = 0;
            z7 = true;
        }
        LayoutInflater.from(context).inflate(i10, this);
        setDescendantFocusability(262144);
        AspectRatioFrameLayout aspectRatioFrameLayout = (AspectRatioFrameLayout) findViewById(C5388R.id.al_exo_content_frame);
        this.f52704b = aspectRatioFrameLayout;
        if (aspectRatioFrameLayout != null) {
            m45640a(aspectRatioFrameLayout, i6);
        }
        View viewFindViewById = findViewById(C5388R.id.al_exo_shutter);
        this.f52705c = viewFindViewById;
        if (viewFindViewById != null && z5) {
            viewFindViewById.setBackgroundColor(i8);
        }
        if (aspectRatioFrameLayout == null || i7 == 0) {
            this.f52706d = null;
            z8 = false;
        } else {
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            if (i7 != 2) {
                if (i7 == 3) {
                    try {
                        int i14 = C4916rk.f57822n;
                        this.f52706d = (View) C4916rk.class.getConstructor(Context.class).newInstance(context);
                        z9 = true;
                    } catch (Exception e3) {
                        throw new IllegalStateException("spherical_gl_surface_view requires an ExoPlayer dependency", e3);
                    }
                } else if (i7 != 4) {
                    this.f52706d = new SurfaceView(context);
                } else {
                    try {
                        int i15 = C4922rq.f57872b;
                        this.f52706d = (View) C4922rq.class.getConstructor(Context.class).newInstance(context);
                    } catch (Exception e4) {
                        throw new IllegalStateException("video_decoder_gl_surface_view requires an ExoPlayer dependency", e4);
                    }
                }
                this.f52706d.setLayoutParams(layoutParams);
                this.f52706d.setOnClickListener(aVar);
                this.f52706d.setClickable(false);
                aspectRatioFrameLayout.addView(this.f52706d, 0);
                z8 = z9;
            } else {
                this.f52706d = new TextureView(context);
            }
            z9 = false;
            this.f52706d.setLayoutParams(layoutParams);
            this.f52706d.setOnClickListener(aVar);
            this.f52706d.setClickable(false);
            aspectRatioFrameLayout.addView(this.f52706d, 0);
            z8 = z9;
        }
        this.f52707f = z8;
        this.f52713l = (FrameLayout) findViewById(C5388R.id.al_exo_ad_overlay);
        this.f52714m = (FrameLayout) findViewById(C5388R.id.al_exo_overlay);
        ImageView imageView2 = (ImageView) findViewById(C5388R.id.al_exo_artwork);
        this.f52708g = imageView2;
        this.f52718q = z6 && imageView2 != null;
        if (i9 != 0) {
            this.f52719r = ContextCompat.getDrawable(getContext(), i9);
        }
        SubtitleView subtitleView = (SubtitleView) findViewById(C5388R.id.al_exo_subtitles);
        this.f52709h = subtitleView;
        if (subtitleView != null) {
            subtitleView.m45547c();
            subtitleView.m45550d();
        }
        View viewFindViewById2 = findViewById(C5388R.id.al_exo_buffering);
        this.f52710i = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(8);
        }
        this.f52720s = i5;
        TextView textView = (TextView) findViewById(C5388R.id.al_exo_error_message);
        this.f52711j = textView;
        if (textView != null) {
            textView.setVisibility(8);
        }
        C4102d c4102d = (C4102d) findViewById(C5388R.id.al_exo_controller);
        View viewFindViewById3 = findViewById(C5388R.id.al_exo_controller_placeholder);
        if (c4102d != null) {
            this.f52712k = c4102d;
        } else if (viewFindViewById3 != null) {
            C4102d c4102d2 = new C4102d(context, null, 0, attributeSet);
            this.f52712k = c4102d2;
            c4102d2.setId(C5388R.id.al_exo_controller);
            c4102d2.setLayoutParams(viewFindViewById3.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) viewFindViewById3.getParent();
            int iIndexOfChild = viewGroup.indexOfChild(viewFindViewById3);
            viewGroup.removeView(viewFindViewById3);
            viewGroup.addView(c4102d2, iIndexOfChild);
        } else {
            this.f52712k = null;
        }
        C4102d c4102d3 = this.f52712k;
        this.f52723v = c4102d3 != null ? i4 : 0;
        this.f52726y = z4;
        this.f52724w = z2;
        this.f52725x = z3;
        this.f52716o = z7 && c4102d3 != null;
        m45674c();
        m45664j();
        C4102d c4102d4 = this.f52712k;
        if (c4102d4 != null) {
            c4102d4.m45626a(aVar);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m45637a() {
        View view = this.f52705c;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m45638a(Resources resources, ImageView imageView) {
        imageView.setImageDrawable(resources.getDrawable(C5388R.drawable.applovin_exo_edit_mode_logo));
        imageView.setBackgroundColor(resources.getColor(C5388R.color.al_exo_edit_mode_background_color));
    }

    /* JADX INFO: renamed from: a */
    private static void m45640a(AspectRatioFrameLayout aspectRatioFrameLayout, int i3) {
        aspectRatioFrameLayout.setResizeMode(i3);
    }

    /* JADX INFO: renamed from: a */
    private void m45642a(boolean z2) {
        if (!(m45653d() && this.f52725x) && m45671n()) {
            boolean z3 = this.f52712k.m45629c() && this.f52712k.getShowTimeoutMs() <= 0;
            boolean zM45656e = m45656e();
            if (z2 || z3 || zM45656e) {
                m45650b(zM45656e);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m45643a(int i3) {
        return i3 == 19 || i3 == 270 || i3 == 22 || i3 == 271 || i3 == 20 || i3 == 269 || i3 == 21 || i3 == 268 || i3 == 23;
    }

    /* JADX INFO: renamed from: a */
    private boolean m45644a(Drawable drawable) {
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (intrinsicWidth > 0 && intrinsicHeight > 0) {
                m45672a(this.f52704b, intrinsicWidth / intrinsicHeight);
                this.f52708g.setImageDrawable(drawable);
                this.f52708g.setVisibility(0);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private boolean m45645a(C5165ud c5165ud) {
        byte[] bArr = c5165ud.f59520l;
        if (bArr == null) {
            return false;
        }
        return m45644a(new BitmapDrawable(getResources(), BitmapFactory.decodeByteArray(bArr, 0, bArr.length)));
    }

    /* JADX INFO: renamed from: b */
    private void m45646b() {
        ImageView imageView = this.f52708g;
        if (imageView != null) {
            imageView.setImageResource(R.color.transparent);
            this.f52708g.setVisibility(4);
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m45647b(Resources resources, ImageView imageView) {
        imageView.setImageDrawable(resources.getDrawable(C5388R.drawable.applovin_exo_edit_mode_logo, null));
        imageView.setBackgroundColor(resources.getColor(C5388R.color.al_exo_edit_mode_background_color, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static void m45648b(TextureView textureView, int i3) {
        Matrix matrix = new Matrix();
        float width = textureView.getWidth();
        float height = textureView.getHeight();
        if (width != 0.0f && height != 0.0f && i3 != 0) {
            float f3 = width / 2.0f;
            float f4 = height / 2.0f;
            matrix.postRotate(i3, f3, f4);
            RectF rectF = new RectF(0.0f, 0.0f, width, height);
            RectF rectF2 = new RectF();
            matrix.mapRect(rectF2, rectF);
            matrix.postScale(width / rectF2.width(), height / rectF2.height(), f3, f4);
        }
        textureView.setTransform(matrix);
    }

    /* JADX INFO: renamed from: b */
    private void m45650b(boolean z2) {
        if (m45671n()) {
            this.f52712k.setShowTimeoutMs(z2 ? 0 : this.f52723v);
            this.f52712k.m45630g();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m45652c(boolean z2) {
        InterfaceC4876qh interfaceC4876qh = this.f52715n;
        if (interfaceC4876qh == null || interfaceC4876qh.mo46503k().m50724a()) {
            if (this.f52721t) {
                return;
            }
            m45646b();
            m45637a();
            return;
        }
        if (z2 && !this.f52721t) {
            m45637a();
        }
        C5139to c5139toMo46464A = interfaceC4876qh.mo46464A();
        for (int i3 = 0; i3 < c5139toMo46464A.f59298a; i3++) {
            InterfaceC5102so interfaceC5102soM52717a = c5139toMo46464A.m52717a(i3);
            if (interfaceC5102soM52717a != null) {
                for (int i4 = 0; i4 < interfaceC5102soM52717a.mo47763b(); i4++) {
                    if (AbstractC4435hf.m48539e(interfaceC5102soM52717a.mo47759a(i4).f54146m) == 2) {
                        m45646b();
                        return;
                    }
                }
            }
        }
        m45637a();
        if (m45670m() && (m45645a(interfaceC4876qh.mo46465C()) || m45644a(this.f52719r))) {
            return;
        }
        m45646b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public boolean m45653d() {
        InterfaceC4876qh interfaceC4876qh = this.f52715n;
        return interfaceC4876qh != null && interfaceC4876qh.mo46495d() && this.f52715n.mo46504l();
    }

    /* JADX INFO: renamed from: e */
    private boolean m45656e() {
        InterfaceC4876qh interfaceC4876qh = this.f52715n;
        if (interfaceC4876qh == null) {
            return true;
        }
        int iMo46507o = interfaceC4876qh.mo46507o();
        return this.f52724w && (iMo46507o == 1 || iMo46507o == 4 || !this.f52715n.mo46504l());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public boolean m45659g() {
        if (!m45671n() || this.f52715n == null) {
            return false;
        }
        if (!this.f52712k.m45629c()) {
            m45642a(true);
        } else if (this.f52726y) {
            this.f52712k.m45625a();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public void m45660h() {
        InterfaceC4876qh interfaceC4876qh = this.f52715n;
        C5289xq c5289xqMo46515z = interfaceC4876qh != null ? interfaceC4876qh.mo46515z() : C5289xq.f60502f;
        int i3 = c5289xqMo46515z.f60504a;
        int i4 = c5289xqMo46515z.f60505b;
        int i5 = c5289xqMo46515z.f60506c;
        float f3 = (i4 == 0 || i3 == 0) ? 0.0f : (i3 * c5289xqMo46515z.f60507d) / i4;
        View view = this.f52706d;
        if (view instanceof TextureView) {
            if (f3 > 0.0f && (i5 == 90 || i5 == 270)) {
                f3 = 1.0f / f3;
            }
            if (this.f52727z != 0) {
                view.removeOnLayoutChangeListener(this.f52703a);
            }
            this.f52727z = i5;
            if (i5 != 0) {
                this.f52706d.addOnLayoutChangeListener(this.f52703a);
            }
            m45648b((TextureView) this.f52706d, this.f52727z);
        }
        m45672a(this.f52704b, this.f52707f ? 0.0f : f3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:14:0x0020  */
    /* JADX INFO: renamed from: i */
    public void m45662i() {
        boolean z2;
        if (this.f52710i != null) {
            InterfaceC4876qh interfaceC4876qh = this.f52715n;
            if (interfaceC4876qh == null || interfaceC4876qh.mo46507o() != 2) {
                z2 = false;
            } else {
                int i3 = this.f52720s;
                z2 = true;
                if (i3 != 2 && (i3 != 1 || !this.f52715n.mo46504l())) {
                    z2 = false;
                }
            }
            this.f52710i.setVisibility(z2 ? 0 : 8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public void m45664j() {
        C4102d c4102d = this.f52712k;
        if (c4102d == null || !this.f52716o) {
            setContentDescription(null);
        } else if (c4102d.getVisibility() == 0) {
            setContentDescription(this.f52726y ? getResources().getString(C5388R.string.al_exo_controls_hide) : null);
        } else {
            setContentDescription(getResources().getString(C5388R.string.al_exo_controls_show));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public void m45666k() {
        if (m45653d() && this.f52725x) {
            m45674c();
        } else {
            m45642a(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public void m45668l() {
        TextView textView = this.f52711j;
        if (textView != null) {
            CharSequence charSequence = this.f52722u;
            if (charSequence != null) {
                textView.setText(charSequence);
                this.f52711j.setVisibility(0);
            } else {
                InterfaceC4876qh interfaceC4876qh = this.f52715n;
                if (interfaceC4876qh != null) {
                    interfaceC4876qh.mo46493c();
                }
                this.f52711j.setVisibility(8);
            }
        }
    }

    /* JADX INFO: renamed from: m */
    private boolean m45670m() {
        if (!this.f52718q) {
            return false;
        }
        AbstractC4198b1.m46368b(this.f52708g);
        return true;
    }

    /* JADX INFO: renamed from: n */
    private boolean m45671n() {
        if (!this.f52716o) {
            return false;
        }
        AbstractC4198b1.m46368b(this.f52712k);
        return true;
    }

    /* JADX INFO: renamed from: a */
    protected void m45672a(AspectRatioFrameLayout aspectRatioFrameLayout, float f3) {
        if (aspectRatioFrameLayout != null) {
            aspectRatioFrameLayout.setAspectRatio(f3);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m45673a(KeyEvent keyEvent) {
        return m45671n() && this.f52712k.m45627a(keyEvent);
    }

    /* JADX INFO: renamed from: c */
    public void m45674c() {
        C4102d c4102d = this.f52712k;
        if (c4102d != null) {
            c4102d.m45625a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        InterfaceC4876qh interfaceC4876qh = this.f52715n;
        if (interfaceC4876qh != null && interfaceC4876qh.mo46495d()) {
            return super.dispatchKeyEvent(keyEvent);
        }
        boolean zM45643a = m45643a(keyEvent.getKeyCode());
        if (zM45643a && m45671n() && !this.f52712k.m45629c()) {
            m45642a(true);
            return true;
        }
        if (m45673a(keyEvent) || super.dispatchKeyEvent(keyEvent)) {
            m45642a(true);
            return true;
        }
        if (zM45643a && m45671n()) {
            m45642a(true);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public void m45675f() {
        m45650b(m45656e());
    }

    public List<C5114t> getAdOverlayInfos() {
        ArrayList arrayList = new ArrayList();
        FrameLayout frameLayout = this.f52714m;
        if (frameLayout != null) {
            arrayList.add(new C5114t(frameLayout, 3, "Transparent overlay does not impact viewability"));
        }
        C4102d c4102d = this.f52712k;
        if (c4102d != null) {
            arrayList.add(new C5114t(c4102d, 0));
        }
        return AbstractC4283db.m47264a((Collection) arrayList);
    }

    public ViewGroup getAdViewGroup() {
        return (ViewGroup) AbstractC4198b1.m46364a(this.f52713l, "exo_ad_overlay must be present for ad playback");
    }

    public boolean getControllerAutoShow() {
        return this.f52724w;
    }

    public boolean getControllerHideOnTouch() {
        return this.f52726y;
    }

    public int getControllerShowTimeoutMs() {
        return this.f52723v;
    }

    @Nullable
    public Drawable getDefaultArtwork() {
        return this.f52719r;
    }

    @Nullable
    public FrameLayout getOverlayFrameLayout() {
        return this.f52714m;
    }

    @Nullable
    public InterfaceC4876qh getPlayer() {
        return this.f52715n;
    }

    public int getResizeMode() {
        AbstractC4198b1.m46368b(this.f52704b);
        return this.f52704b.getResizeMode();
    }

    @Nullable
    public SubtitleView getSubtitleView() {
        return this.f52709h;
    }

    public boolean getUseArtwork() {
        return this.f52718q;
    }

    public boolean getUseController() {
        return this.f52716o;
    }

    @Nullable
    public View getVideoSurfaceView() {
        return this.f52706d;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!m45671n() || this.f52715n == null) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f52702A = true;
            return true;
        }
        if (action != 1 || !this.f52702A) {
            return false;
        }
        this.f52702A = false;
        performClick();
        return true;
    }

    @Override // android.view.View
    public boolean onTrackballEvent(MotionEvent motionEvent) {
        if (!m45671n() || this.f52715n == null) {
            return false;
        }
        m45642a(true);
        return true;
    }

    @Override // android.view.View
    public boolean performClick() {
        super.performClick();
        return m45659g();
    }

    public void setAspectRatioListener(@Nullable AspectRatioFrameLayout.InterfaceC4096b interfaceC4096b) {
        AbstractC4198b1.m46368b(this.f52704b);
        this.f52704b.setAspectRatioListener(interfaceC4096b);
    }

    @Deprecated
    public void setControlDispatcher(InterfaceC4937s4 interfaceC4937s4) {
        AbstractC4198b1.m46368b(this.f52712k);
        this.f52712k.setControlDispatcher(interfaceC4937s4);
    }

    public void setControllerAutoShow(boolean z2) {
        this.f52724w = z2;
    }

    public void setControllerHideDuringAds(boolean z2) {
        this.f52725x = z2;
    }

    public void setControllerHideOnTouch(boolean z2) {
        AbstractC4198b1.m46368b(this.f52712k);
        this.f52726y = z2;
        m45664j();
    }

    public void setControllerShowTimeoutMs(int i3) {
        AbstractC4198b1.m46368b(this.f52712k);
        this.f52723v = i3;
        if (this.f52712k.m45629c()) {
            m45675f();
        }
    }

    public void setControllerVisibilityListener(@Nullable C4102d.e eVar) {
        AbstractC4198b1.m46368b(this.f52712k);
        C4102d.e eVar2 = this.f52717p;
        if (eVar2 == eVar) {
            return;
        }
        if (eVar2 != null) {
            this.f52712k.m45628b(eVar2);
        }
        this.f52717p = eVar;
        if (eVar != null) {
            this.f52712k.m45626a(eVar);
        }
    }

    public void setCustomErrorMessage(@Nullable CharSequence charSequence) {
        AbstractC4198b1.m46369b(this.f52711j != null);
        this.f52722u = charSequence;
        m45668l();
    }

    public void setDefaultArtwork(@Nullable Drawable drawable) {
        if (this.f52719r != drawable) {
            this.f52719r = drawable;
            m45652c(false);
        }
    }

    public void setErrorMessageProvider(@Nullable InterfaceC4940s7 interfaceC4940s7) {
        if (interfaceC4940s7 != null) {
            m45668l();
        }
    }

    public void setKeepContentOnPlayerReset(boolean z2) {
        if (this.f52721t != z2) {
            this.f52721t = z2;
            m45652c(false);
        }
    }

    public void setPlayer(@Nullable InterfaceC4876qh interfaceC4876qh) {
        AbstractC4198b1.m46369b(Looper.myLooper() == Looper.getMainLooper());
        AbstractC4198b1.m46366a(interfaceC4876qh == null || interfaceC4876qh.mo46508p() == Looper.getMainLooper());
        InterfaceC4876qh interfaceC4876qh2 = this.f52715n;
        if (interfaceC4876qh2 == interfaceC4876qh) {
            return;
        }
        if (interfaceC4876qh2 != null) {
            interfaceC4876qh2.mo46482a(this.f52703a);
            if (interfaceC4876qh2.mo47056b(26)) {
                View view = this.f52706d;
                if (view instanceof TextureView) {
                    interfaceC4876qh2.mo46490b((TextureView) view);
                } else if (view instanceof SurfaceView) {
                    interfaceC4876qh2.mo46489b((SurfaceView) view);
                }
            }
        }
        SubtitleView subtitleView = this.f52709h;
        if (subtitleView != null) {
            subtitleView.setCues(null);
        }
        this.f52715n = interfaceC4876qh;
        if (m45671n()) {
            this.f52712k.setPlayer(interfaceC4876qh);
        }
        m45662i();
        m45668l();
        m45652c(true);
        if (interfaceC4876qh == null) {
            m45674c();
            return;
        }
        if (interfaceC4876qh.mo47056b(26)) {
            View view2 = this.f52706d;
            if (view2 instanceof TextureView) {
                interfaceC4876qh.mo46477a((TextureView) view2);
            } else if (view2 instanceof SurfaceView) {
                interfaceC4876qh.mo46476a((SurfaceView) view2);
            }
            m45660h();
        }
        if (this.f52709h != null && interfaceC4876qh.mo47056b(27)) {
            this.f52709h.setCues(interfaceC4876qh.mo46514x());
        }
        interfaceC4876qh.mo46491b(this.f52703a);
        m45642a(false);
    }

    public void setRepeatToggleModes(int i3) {
        AbstractC4198b1.m46368b(this.f52712k);
        this.f52712k.setRepeatToggleModes(i3);
    }

    public void setResizeMode(int i3) {
        AbstractC4198b1.m46368b(this.f52704b);
        this.f52704b.setResizeMode(i3);
    }

    public void setShowBuffering(int i3) {
        if (this.f52720s != i3) {
            this.f52720s = i3;
            m45662i();
        }
    }

    public void setShowFastForwardButton(boolean z2) {
        AbstractC4198b1.m46368b(this.f52712k);
        this.f52712k.setShowFastForwardButton(z2);
    }

    public void setShowMultiWindowTimeBar(boolean z2) {
        AbstractC4198b1.m46368b(this.f52712k);
        this.f52712k.setShowMultiWindowTimeBar(z2);
    }

    public void setShowNextButton(boolean z2) {
        AbstractC4198b1.m46368b(this.f52712k);
        this.f52712k.setShowNextButton(z2);
    }

    public void setShowPreviousButton(boolean z2) {
        AbstractC4198b1.m46368b(this.f52712k);
        this.f52712k.setShowPreviousButton(z2);
    }

    public void setShowRewindButton(boolean z2) {
        AbstractC4198b1.m46368b(this.f52712k);
        this.f52712k.setShowRewindButton(z2);
    }

    public void setShowShuffleButton(boolean z2) {
        AbstractC4198b1.m46368b(this.f52712k);
        this.f52712k.setShowShuffleButton(z2);
    }

    public void setShutterBackgroundColor(int i3) {
        View view = this.f52705c;
        if (view != null) {
            view.setBackgroundColor(i3);
        }
    }

    public void setUseArtwork(boolean z2) {
        AbstractC4198b1.m46369b((z2 && this.f52708g == null) ? false : true);
        if (this.f52718q != z2) {
            this.f52718q = z2;
            m45652c(false);
        }
    }

    public void setUseController(boolean z2) {
        AbstractC4198b1.m46369b((z2 && this.f52712k == null) ? false : true);
        if (this.f52716o == z2) {
            return;
        }
        this.f52716o = z2;
        if (m45671n()) {
            this.f52712k.setPlayer(this.f52715n);
        } else {
            C4102d c4102d = this.f52712k;
            if (c4102d != null) {
                c4102d.m45625a();
                this.f52712k.setPlayer(null);
            }
        }
        m45664j();
    }

    @Override // android.view.View
    public void setVisibility(int i3) {
        super.setVisibility(i3);
        View view = this.f52706d;
        if (view instanceof SurfaceView) {
            view.setVisibility(i3);
        }
    }
}
