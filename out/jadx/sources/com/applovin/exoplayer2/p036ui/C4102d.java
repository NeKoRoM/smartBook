package com.applovin.exoplayer2.p036ui;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.applovin.impl.AbstractC4198b1;
import com.applovin.impl.AbstractC4317e8;
import com.applovin.impl.AbstractC4370fo;
import com.applovin.impl.AbstractC5117t2;
import com.applovin.impl.AbstractC5170ui;
import com.applovin.impl.AbstractC5288xp;
import com.applovin.impl.C4175af;
import com.applovin.impl.C4759nh;
import com.applovin.impl.C4833ph;
import com.applovin.impl.C4840po;
import com.applovin.impl.C4865q6;
import com.applovin.impl.C4946sd;
import com.applovin.impl.C5120t5;
import com.applovin.impl.C5139to;
import com.applovin.impl.C5165ud;
import com.applovin.impl.C5289xq;
import com.applovin.impl.InterfaceC4876qh;
import com.applovin.impl.InterfaceC4937s4;
import com.applovin.impl.u10;
import com.applovin.impl.v10;
import com.applovin.sdk.C5388R;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.Arrays;
import java.util.Formatter;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.applovin.exoplayer2.ui.d */
/* JADX INFO: loaded from: classes5.dex */
public class C4102d extends FrameLayout {

    /* JADX INFO: renamed from: A */
    private final String f52647A;

    /* JADX INFO: renamed from: B */
    private final Drawable f52648B;

    /* JADX INFO: renamed from: C */
    private final Drawable f52649C;

    /* JADX INFO: renamed from: D */
    private final float f52650D;

    /* JADX INFO: renamed from: E */
    private final float f52651E;

    /* JADX INFO: renamed from: F */
    private final String f52652F;

    /* JADX INFO: renamed from: G */
    private final String f52653G;

    /* JADX INFO: renamed from: H */
    private InterfaceC4876qh f52654H;

    /* JADX INFO: renamed from: I */
    private InterfaceC4937s4 f52655I;

    /* JADX INFO: renamed from: J */
    private boolean f52656J;

    /* JADX INFO: renamed from: K */
    private boolean f52657K;

    /* JADX INFO: renamed from: L */
    private boolean f52658L;

    /* JADX INFO: renamed from: M */
    private boolean f52659M;

    /* JADX INFO: renamed from: N */
    private int f52660N;

    /* JADX INFO: renamed from: O */
    private int f52661O;

    /* JADX INFO: renamed from: P */
    private int f52662P;

    /* JADX INFO: renamed from: Q */
    private boolean f52663Q;

    /* JADX INFO: renamed from: R */
    private boolean f52664R;

    /* JADX INFO: renamed from: S */
    private boolean f52665S;

    /* JADX INFO: renamed from: T */
    private boolean f52666T;

    /* JADX INFO: renamed from: U */
    private boolean f52667U;

    /* JADX INFO: renamed from: V */
    private long f52668V;

    /* JADX INFO: renamed from: W */
    private long[] f52669W;

    /* JADX INFO: renamed from: a */
    private final c f52670a;

    /* JADX INFO: renamed from: a0 */
    private boolean[] f52671a0;

    /* JADX INFO: renamed from: b */
    private final CopyOnWriteArrayList f52672b;

    /* JADX INFO: renamed from: b0 */
    private long[] f52673b0;

    /* JADX INFO: renamed from: c */
    private final View f52674c;

    /* JADX INFO: renamed from: c0 */
    private boolean[] f52675c0;

    /* JADX INFO: renamed from: d */
    private final View f52676d;

    /* JADX INFO: renamed from: d0 */
    private long f52677d0;

    /* JADX INFO: renamed from: e0 */
    private long f52678e0;

    /* JADX INFO: renamed from: f */
    private final View f52679f;

    /* JADX INFO: renamed from: f0 */
    private long f52680f0;

    /* JADX INFO: renamed from: g */
    private final View f52681g;

    /* JADX INFO: renamed from: h */
    private final View f52682h;

    /* JADX INFO: renamed from: i */
    private final View f52683i;

    /* JADX INFO: renamed from: j */
    private final ImageView f52684j;

    /* JADX INFO: renamed from: k */
    private final ImageView f52685k;

    /* JADX INFO: renamed from: l */
    private final View f52686l;

    /* JADX INFO: renamed from: m */
    private final TextView f52687m;

    /* JADX INFO: renamed from: n */
    private final TextView f52688n;

    /* JADX INFO: renamed from: o */
    private final InterfaceC4107i f52689o;

    /* JADX INFO: renamed from: p */
    private final StringBuilder f52690p;

    /* JADX INFO: renamed from: q */
    private final Formatter f52691q;

    /* JADX INFO: renamed from: r */
    private final AbstractC4370fo.b f52692r;

    /* JADX INFO: renamed from: s */
    private final AbstractC4370fo.d f52693s;

    /* JADX INFO: renamed from: t */
    private final Runnable f52694t;

    /* JADX INFO: renamed from: u */
    private final Runnable f52695u;

    /* JADX INFO: renamed from: v */
    private final Drawable f52696v;

    /* JADX INFO: renamed from: w */
    private final Drawable f52697w;

    /* JADX INFO: renamed from: x */
    private final Drawable f52698x;

    /* JADX INFO: renamed from: y */
    private final String f52699y;

    /* JADX INFO: renamed from: z */
    private final String f52700z;

    /* JADX INFO: renamed from: com.applovin.exoplayer2.ui.d$b */
    /* JADX INFO: loaded from: classes11.dex */
    private static final class b {
        /* JADX INFO: renamed from: a */
        public static boolean m45631a(View view) {
            return view.isAccessibilityFocused();
        }
    }

    /* JADX INFO: renamed from: com.applovin.exoplayer2.ui.d$c */
    /* JADX INFO: loaded from: classes10.dex */
    private final class c implements InterfaceC4876qh.e, InterfaceC4107i.a, View.OnClickListener {
        private c() {
        }

        @Override // com.applovin.impl.InterfaceC4876qh.e
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo45521a() {
            v10.m53082a(this);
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

        @Override // com.applovin.exoplayer2.p036ui.InterfaceC4107i.a
        /* JADX INFO: renamed from: a */
        public void mo45632a(InterfaceC4107i interfaceC4107i, long j3) {
            C4102d.this.f52659M = true;
            if (C4102d.this.f52688n != null) {
                C4102d.this.f52688n.setText(AbstractC5288xp.m53935a(C4102d.this.f52690p, C4102d.this.f52691q, j3));
            }
        }

        @Override // com.applovin.exoplayer2.p036ui.InterfaceC4107i.a
        /* JADX INFO: renamed from: a */
        public void mo45633a(InterfaceC4107i interfaceC4107i, long j3, boolean z2) {
            C4102d.this.f52659M = false;
            if (z2 || C4102d.this.f52654H == null) {
                return;
            }
            C4102d c4102d = C4102d.this;
            c4102d.m45585a(c4102d.f52654H, j3);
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
        public /* synthetic */ void mo45530a(C4840po c4840po, C5139to c5139to) {
            v10.m53090i(this, c4840po, c5139to);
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
        public /* synthetic */ void mo45533a(InterfaceC4876qh.f fVar, InterfaceC4876qh.f fVar2, int i3) {
            v10.m53093l(this, fVar, fVar2, i3);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.e, com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: a */
        public void mo45534a(InterfaceC4876qh interfaceC4876qh, InterfaceC4876qh.d dVar) {
            if (dVar.m50869a(4, 5)) {
                C4102d.this.m45608j();
            }
            if (dVar.m50869a(4, 5, 7)) {
                C4102d.this.m45611k();
            }
            if (dVar.m50868a(8)) {
                C4102d.this.m45613l();
            }
            if (dVar.m50868a(9)) {
                C4102d.this.m45615m();
            }
            if (dVar.m50869a(8, 9, 11, 0, 13)) {
                C4102d.this.m45607i();
            }
            if (dVar.m50869a(11, 0)) {
                C4102d.this.m45617n();
            }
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
        public /* synthetic */ void mo45537a(C5289xq c5289xq) {
            v10.m53097p(this, c5289xq);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.e
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo45538a(List list) {
            v10.m53098q(this, list);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.e
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo45539a(boolean z2) {
            v10.m53099r(this, z2);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.e, com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo45540a(boolean z2, int i3) {
            v10.m53100s(this, z2, i3);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: b */
        public /* synthetic */ void mo45541b() {
            u10.m52803l(this);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.e, com.applovin.impl.InterfaceC4876qh.c
        /* JADX INFO: renamed from: b */
        public /* synthetic */ void mo45542b(int i3) {
            v10.m53101t(this, i3);
        }

        @Override // com.applovin.impl.InterfaceC4876qh.e
        /* JADX INFO: renamed from: b */
        public /* synthetic */ void mo45543b(int i3, boolean z2) {
            v10.m53102u(this, i3, z2);
        }

        @Override // com.applovin.exoplayer2.p036ui.InterfaceC4107i.a
        /* JADX INFO: renamed from: b */
        public void mo45634b(InterfaceC4107i interfaceC4107i, long j3) {
            if (C4102d.this.f52688n != null) {
                C4102d.this.f52688n.setText(AbstractC5288xp.m53935a(C4102d.this.f52690p, C4102d.this.f52691q, j3));
            }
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
            InterfaceC4876qh interfaceC4876qh = C4102d.this.f52654H;
            if (interfaceC4876qh == null) {
                return;
            }
            if (C4102d.this.f52676d == view) {
                C4102d.this.f52655I.mo51404a(interfaceC4876qh);
                return;
            }
            if (C4102d.this.f52674c == view) {
                C4102d.this.f52655I.mo51413e(interfaceC4876qh);
                return;
            }
            if (C4102d.this.f52682h == view) {
                if (interfaceC4876qh.mo46507o() != 4) {
                    C4102d.this.f52655I.mo51412d(interfaceC4876qh);
                    return;
                }
                return;
            }
            if (C4102d.this.f52683i == view) {
                C4102d.this.f52655I.mo51411c(interfaceC4876qh);
                return;
            }
            if (C4102d.this.f52679f == view) {
                C4102d.this.m45594b(interfaceC4876qh);
                return;
            }
            if (C4102d.this.f52681g == view) {
                C4102d.this.m45584a(interfaceC4876qh);
            } else if (C4102d.this.f52684j == view) {
                C4102d.this.f52655I.mo51405a(interfaceC4876qh, AbstractC5170ui.m53003a(interfaceC4876qh.mo46505m(), C4102d.this.f52662P));
            } else if (C4102d.this.f52685k == view) {
                C4102d.this.f52655I.mo51407a(interfaceC4876qh, !interfaceC4876qh.mo46510r());
            }
        }
    }

    /* JADX INFO: renamed from: com.applovin.exoplayer2.ui.d$d */
    /* JADX INFO: loaded from: classes11.dex */
    public interface d {
    }

    /* JADX INFO: renamed from: com.applovin.exoplayer2.ui.d$e */
    /* JADX INFO: loaded from: classes11.dex */
    public interface e {
        /* JADX INFO: renamed from: d */
        void mo45635d(int i3);
    }

    static {
        AbstractC4317e8.m47500a("goog.exo.ui");
    }

    public C4102d(Context context, AttributeSet attributeSet, int i3, AttributeSet attributeSet2) {
        super(context, attributeSet, i3);
        int resourceId = C5388R.layout.applovin_exo_player_control_view;
        this.f52660N = 5000;
        this.f52662P = 0;
        this.f52661O = 200;
        this.f52668V = C16907C.TIME_UNSET;
        this.f52663Q = true;
        this.f52664R = true;
        this.f52665S = true;
        this.f52666T = true;
        this.f52667U = false;
        if (attributeSet2 != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet2, C5388R.styleable.AppLovinPlayerControlView, i3, 0);
            try {
                this.f52660N = typedArrayObtainStyledAttributes.getInt(C5388R.styleable.AppLovinPlayerControlView_al_show_timeout, this.f52660N);
                resourceId = typedArrayObtainStyledAttributes.getResourceId(C5388R.styleable.AppLovinPlayerControlView_al_controller_layout_id, resourceId);
                this.f52662P = m45580a(typedArrayObtainStyledAttributes, this.f52662P);
                this.f52663Q = typedArrayObtainStyledAttributes.getBoolean(C5388R.styleable.AppLovinPlayerControlView_al_show_rewind_button, this.f52663Q);
                this.f52664R = typedArrayObtainStyledAttributes.getBoolean(C5388R.styleable.AppLovinPlayerControlView_al_show_fastforward_button, this.f52664R);
                this.f52665S = typedArrayObtainStyledAttributes.getBoolean(C5388R.styleable.AppLovinPlayerControlView_al_show_previous_button, this.f52665S);
                this.f52666T = typedArrayObtainStyledAttributes.getBoolean(C5388R.styleable.AppLovinPlayerControlView_al_show_next_button, this.f52666T);
                this.f52667U = typedArrayObtainStyledAttributes.getBoolean(C5388R.styleable.AppLovinPlayerControlView_al_show_shuffle_button, this.f52667U);
                setTimeBarMinUpdateInterval(typedArrayObtainStyledAttributes.getInt(C5388R.styleable.AppLovinPlayerControlView_al_time_bar_min_update_interval, this.f52661O));
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        }
        this.f52672b = new CopyOnWriteArrayList();
        this.f52692r = new AbstractC4370fo.b();
        this.f52693s = new AbstractC4370fo.d();
        StringBuilder sb = new StringBuilder();
        this.f52690p = sb;
        this.f52691q = new Formatter(sb, Locale.getDefault());
        this.f52669W = new long[0];
        this.f52671a0 = new boolean[0];
        this.f52673b0 = new long[0];
        this.f52675c0 = new boolean[0];
        c cVar = new c();
        this.f52670a = cVar;
        this.f52655I = new C5120t5();
        this.f52694t = new Runnable() { // from class: com.applovin.exoplayer2.ui.n
            @Override // java.lang.Runnable
            public final void run() {
                this.f52789b.m45611k();
            }
        };
        this.f52695u = new Runnable() { // from class: com.applovin.exoplayer2.ui.o
            @Override // java.lang.Runnable
            public final void run() {
                this.f52790b.m45625a();
            }
        };
        LayoutInflater.from(context).inflate(resourceId, this);
        setDescendantFocusability(262144);
        InterfaceC4107i interfaceC4107i = (InterfaceC4107i) findViewById(C5388R.id.al_exo_progress);
        View viewFindViewById = findViewById(C5388R.id.al_exo_progress_placeholder);
        if (interfaceC4107i != null) {
            this.f52689o = interfaceC4107i;
        } else if (viewFindViewById != null) {
            C4100b c4100b = new C4100b(context, null, 0, attributeSet2);
            c4100b.setId(C5388R.id.al_exo_progress);
            c4100b.setLayoutParams(viewFindViewById.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) viewFindViewById.getParent();
            int iIndexOfChild = viewGroup.indexOfChild(viewFindViewById);
            viewGroup.removeView(viewFindViewById);
            viewGroup.addView(c4100b, iIndexOfChild);
            this.f52689o = c4100b;
        } else {
            this.f52689o = null;
        }
        this.f52687m = (TextView) findViewById(C5388R.id.al_exo_duration);
        this.f52688n = (TextView) findViewById(C5388R.id.al_exo_position);
        InterfaceC4107i interfaceC4107i2 = this.f52689o;
        if (interfaceC4107i2 != null) {
            interfaceC4107i2.mo45576a(cVar);
        }
        View viewFindViewById2 = findViewById(C5388R.id.al_exo_play);
        this.f52679f = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(cVar);
        }
        View viewFindViewById3 = findViewById(C5388R.id.al_exo_pause);
        this.f52681g = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.setOnClickListener(cVar);
        }
        View viewFindViewById4 = findViewById(C5388R.id.al_exo_prev);
        this.f52674c = viewFindViewById4;
        if (viewFindViewById4 != null) {
            viewFindViewById4.setOnClickListener(cVar);
        }
        View viewFindViewById5 = findViewById(C5388R.id.al_exo_next);
        this.f52676d = viewFindViewById5;
        if (viewFindViewById5 != null) {
            viewFindViewById5.setOnClickListener(cVar);
        }
        View viewFindViewById6 = findViewById(C5388R.id.al_exo_rew);
        this.f52683i = viewFindViewById6;
        if (viewFindViewById6 != null) {
            viewFindViewById6.setOnClickListener(cVar);
        }
        View viewFindViewById7 = findViewById(C5388R.id.al_exo_ffwd);
        this.f52682h = viewFindViewById7;
        if (viewFindViewById7 != null) {
            viewFindViewById7.setOnClickListener(cVar);
        }
        ImageView imageView = (ImageView) findViewById(C5388R.id.al_exo_repeat_toggle);
        this.f52684j = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(cVar);
        }
        ImageView imageView2 = (ImageView) findViewById(C5388R.id.al_exo_shuffle);
        this.f52685k = imageView2;
        if (imageView2 != null) {
            imageView2.setOnClickListener(cVar);
        }
        View viewFindViewById8 = findViewById(C5388R.id.al_exo_vr);
        this.f52686l = viewFindViewById8;
        setShowVrButton(false);
        m45586a(false, false, viewFindViewById8);
        Resources resources = context.getResources();
        this.f52650D = resources.getInteger(C5388R.integer.al_exo_media_button_opacity_percentage_enabled) / 100.0f;
        this.f52651E = resources.getInteger(C5388R.integer.al_exo_media_button_opacity_percentage_disabled) / 100.0f;
        this.f52696v = resources.getDrawable(C5388R.drawable.al_exo_controls_repeat_off);
        this.f52697w = resources.getDrawable(C5388R.drawable.al_exo_controls_repeat_one);
        this.f52698x = resources.getDrawable(C5388R.drawable.al_exo_controls_repeat_all);
        this.f52648B = resources.getDrawable(C5388R.drawable.al_exo_controls_shuffle_on);
        this.f52649C = resources.getDrawable(C5388R.drawable.al_exo_controls_shuffle_off);
        this.f52699y = resources.getString(C5388R.string.al_exo_controls_repeat_off_description);
        this.f52700z = resources.getString(C5388R.string.al_exo_controls_repeat_one_description);
        this.f52647A = resources.getString(C5388R.string.al_exo_controls_repeat_all_description);
        this.f52652F = resources.getString(C5388R.string.al_exo_controls_shuffle_on_description);
        this.f52653G = resources.getString(C5388R.string.al_exo_controls_shuffle_off_description);
    }

    /* JADX INFO: renamed from: a */
    private static int m45580a(TypedArray typedArray, int i3) {
        return typedArray.getInt(C5388R.styleable.AppLovinPlayerControlView_al_repeat_toggle_modes, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m45584a(InterfaceC4876qh interfaceC4876qh) {
        this.f52655I.mo51410b(interfaceC4876qh, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m45585a(InterfaceC4876qh interfaceC4876qh, long j3) {
        int iMo46512t;
        AbstractC4370fo abstractC4370foMo46506n = interfaceC4876qh.mo46506n();
        if (this.f52658L && !abstractC4370foMo46506n.m48074c()) {
            int iMo48072b = abstractC4370foMo46506n.mo48072b();
            iMo46512t = 0;
            while (true) {
                long jM48104d = abstractC4370foMo46506n.m48071a(iMo46512t, this.f52693s).m48104d();
                if (j3 < jM48104d) {
                    break;
                }
                if (iMo46512t == iMo48072b - 1) {
                    j3 = jM48104d;
                    break;
                } else {
                    j3 -= jM48104d;
                    iMo46512t++;
                }
            }
        } else {
            iMo46512t = interfaceC4876qh.mo46512t();
        }
        m45590a(interfaceC4876qh, iMo46512t, j3);
        m45611k();
    }

    /* JADX INFO: renamed from: a */
    private void m45586a(boolean z2, boolean z3, View view) {
        if (view == null) {
            return;
        }
        view.setEnabled(z3);
        view.setAlpha(z3 ? this.f52650D : this.f52651E);
        view.setVisibility(z2 ? 0 : 8);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m45587a(int i3) {
        return i3 == 90 || i3 == 89 || i3 == 85 || i3 == 79 || i3 == 126 || i3 == 127 || i3 == 87 || i3 == 88;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m45589a(AbstractC4370fo abstractC4370fo, AbstractC4370fo.d dVar) {
        if (abstractC4370fo.mo48072b() > 100) {
            return false;
        }
        int iMo48072b = abstractC4370fo.mo48072b();
        for (int i3 = 0; i3 < iMo48072b; i3++) {
            if (abstractC4370fo.m48071a(i3, dVar).f54512o == C16907C.TIME_UNSET) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    private boolean m45590a(InterfaceC4876qh interfaceC4876qh, int i3, long j3) {
        return this.f52655I.mo51406a(interfaceC4876qh, i3, j3);
    }

    /* JADX INFO: renamed from: b */
    private void m45592b() {
        removeCallbacks(this.f52695u);
        if (this.f52660N <= 0) {
            this.f52668V = C16907C.TIME_UNSET;
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        long j3 = this.f52660N;
        this.f52668V = jUptimeMillis + j3;
        if (this.f52656J) {
            postDelayed(this.f52695u, j3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m45594b(InterfaceC4876qh interfaceC4876qh) {
        int iMo46507o = interfaceC4876qh.mo46507o();
        if (iMo46507o == 1) {
            this.f52655I.mo51409b(interfaceC4876qh);
        } else if (iMo46507o == 4) {
            m45590a(interfaceC4876qh, interfaceC4876qh.mo46512t(), C16907C.TIME_UNSET);
        }
        this.f52655I.mo51410b(interfaceC4876qh, true);
    }

    /* JADX INFO: renamed from: c */
    private void m45596c(InterfaceC4876qh interfaceC4876qh) {
        int iMo46507o = interfaceC4876qh.mo46507o();
        if (iMo46507o == 1 || iMo46507o == 4 || !interfaceC4876qh.mo46504l()) {
            m45594b(interfaceC4876qh);
        } else {
            m45584a(interfaceC4876qh);
        }
    }

    /* JADX INFO: renamed from: d */
    private void m45598d() {
        View view;
        View view2;
        boolean zM45602f = m45602f();
        if (!zM45602f && (view2 = this.f52679f) != null) {
            view2.sendAccessibilityEvent(8);
        } else {
            if (!zM45602f || (view = this.f52681g) == null) {
                return;
            }
            view.sendAccessibilityEvent(8);
        }
    }

    /* JADX INFO: renamed from: e */
    private void m45600e() {
        View view;
        View view2;
        boolean zM45602f = m45602f();
        if (!zM45602f && (view2 = this.f52679f) != null) {
            view2.requestFocus();
        } else {
            if (!zM45602f || (view = this.f52681g) == null) {
                return;
            }
            view.requestFocus();
        }
    }

    /* JADX INFO: renamed from: f */
    private boolean m45602f() {
        InterfaceC4876qh interfaceC4876qh = this.f52654H;
        return (interfaceC4876qh == null || interfaceC4876qh.mo46507o() == 4 || this.f52654H.mo46507o() == 1 || !this.f52654H.mo46504l()) ? false : true;
    }

    /* JADX INFO: renamed from: h */
    private void m45605h() {
        m45608j();
        m45607i();
        m45613l();
        m45615m();
        m45617n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public void m45607i() {
        boolean z2;
        boolean zMo47056b;
        boolean z3;
        boolean z4;
        if (m45629c() && this.f52656J) {
            InterfaceC4876qh interfaceC4876qh = this.f52654H;
            boolean z5 = false;
            if (interfaceC4876qh != null) {
                boolean zMo47056b2 = interfaceC4876qh.mo47056b(4);
                boolean zMo47056b3 = interfaceC4876qh.mo47056b(6);
                z4 = interfaceC4876qh.mo47056b(10) && this.f52655I.mo51408b();
                if (interfaceC4876qh.mo47056b(11) && this.f52655I.mo51403a()) {
                    z5 = true;
                }
                zMo47056b = interfaceC4876qh.mo47056b(8);
                z2 = z5;
                z5 = zMo47056b3;
                z3 = zMo47056b2;
            } else {
                z2 = false;
                zMo47056b = false;
                z3 = false;
                z4 = false;
            }
            m45586a(this.f52665S, z5, this.f52674c);
            m45586a(this.f52663Q, z4, this.f52683i);
            m45586a(this.f52664R, z2, this.f52682h);
            m45586a(this.f52666T, zMo47056b, this.f52676d);
            InterfaceC4107i interfaceC4107i = this.f52689o;
            if (interfaceC4107i != null) {
                interfaceC4107i.setEnabled(z3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public void m45608j() {
        boolean z2;
        boolean z3;
        if (m45629c() && this.f52656J) {
            boolean zM45602f = m45602f();
            View view = this.f52679f;
            boolean z4 = true;
            if (view != null) {
                z2 = zM45602f && view.isFocused();
                if (AbstractC5288xp.f60487a < 21) {
                    z3 = z2;
                } else {
                    z3 = zM45602f && b.m45631a(this.f52679f);
                }
                this.f52679f.setVisibility(zM45602f ? 8 : 0);
            } else {
                z2 = false;
                z3 = false;
            }
            View view2 = this.f52681g;
            if (view2 != null) {
                z2 |= !zM45602f && view2.isFocused();
                if (AbstractC5288xp.f60487a < 21) {
                    z4 = z2;
                } else if (zM45602f || !b.m45631a(this.f52681g)) {
                    z4 = false;
                }
                z3 |= z4;
                this.f52681g.setVisibility(zM45602f ? 0 : 8);
            }
            if (z2) {
                m45600e();
            }
            if (z3) {
                m45598d();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public void m45611k() {
        long jMo46499g;
        long jMo46511s;
        if (m45629c() && this.f52656J) {
            InterfaceC4876qh interfaceC4876qh = this.f52654H;
            if (interfaceC4876qh != null) {
                jMo46499g = this.f52677d0 + interfaceC4876qh.mo46499g();
                jMo46511s = this.f52677d0 + interfaceC4876qh.mo46511s();
            } else {
                jMo46499g = 0;
                jMo46511s = 0;
            }
            boolean z2 = jMo46499g != this.f52678e0;
            this.f52678e0 = jMo46499g;
            this.f52680f0 = jMo46511s;
            TextView textView = this.f52688n;
            if (textView != null && !this.f52659M && z2) {
                textView.setText(AbstractC5288xp.m53935a(this.f52690p, this.f52691q, jMo46499g));
            }
            InterfaceC4107i interfaceC4107i = this.f52689o;
            if (interfaceC4107i != null) {
                interfaceC4107i.setPosition(jMo46499g);
                this.f52689o.setBufferedPosition(jMo46511s);
            }
            removeCallbacks(this.f52694t);
            int iMo46507o = interfaceC4876qh == null ? 1 : interfaceC4876qh.mo46507o();
            if (interfaceC4876qh == null || !interfaceC4876qh.isPlaying()) {
                if (iMo46507o == 4 || iMo46507o == 1) {
                    return;
                }
                postDelayed(this.f52694t, 1000L);
                return;
            }
            InterfaceC4107i interfaceC4107i2 = this.f52689o;
            long jMin = Math.min(interfaceC4107i2 != null ? interfaceC4107i2.getPreferredUpdateDelay() : 1000L, 1000 - (jMo46499g % 1000));
            float f3 = interfaceC4876qh.mo46472a().f57376a;
            postDelayed(this.f52694t, AbstractC5288xp.m53964b(f3 > 0.0f ? (long) (jMin / f3) : 1000L, this.f52661O, 1000L));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public void m45613l() {
        ImageView imageView;
        if (m45629c() && this.f52656J && (imageView = this.f52684j) != null) {
            if (this.f52662P == 0) {
                m45586a(false, false, (View) imageView);
                return;
            }
            InterfaceC4876qh interfaceC4876qh = this.f52654H;
            if (interfaceC4876qh == null) {
                m45586a(true, false, (View) imageView);
                this.f52684j.setImageDrawable(this.f52696v);
                this.f52684j.setContentDescription(this.f52699y);
                return;
            }
            m45586a(true, true, (View) imageView);
            int iMo46505m = interfaceC4876qh.mo46505m();
            if (iMo46505m == 0) {
                this.f52684j.setImageDrawable(this.f52696v);
                this.f52684j.setContentDescription(this.f52699y);
            } else if (iMo46505m == 1) {
                this.f52684j.setImageDrawable(this.f52697w);
                this.f52684j.setContentDescription(this.f52700z);
            } else if (iMo46505m == 2) {
                this.f52684j.setImageDrawable(this.f52698x);
                this.f52684j.setContentDescription(this.f52647A);
            }
            this.f52684j.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public void m45615m() {
        ImageView imageView;
        if (m45629c() && this.f52656J && (imageView = this.f52685k) != null) {
            InterfaceC4876qh interfaceC4876qh = this.f52654H;
            if (!this.f52667U) {
                m45586a(false, false, (View) imageView);
                return;
            }
            if (interfaceC4876qh == null) {
                m45586a(true, false, (View) imageView);
                this.f52685k.setImageDrawable(this.f52649C);
                this.f52685k.setContentDescription(this.f52653G);
            } else {
                m45586a(true, true, (View) imageView);
                this.f52685k.setImageDrawable(interfaceC4876qh.mo46510r() ? this.f52648B : this.f52649C);
                this.f52685k.setContentDescription(interfaceC4876qh.mo46510r() ? this.f52652F : this.f52653G);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:40:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d5 A[SYNTHETIC] */
    /* JADX INFO: renamed from: n */
    public void m45617n() {
        int i3;
        AbstractC4370fo.d dVar;
        long jM48093e;
        long[] jArr;
        int length;
        InterfaceC4876qh interfaceC4876qh = this.f52654H;
        if (interfaceC4876qh == null) {
            return;
        }
        boolean z2 = true;
        this.f52658L = this.f52657K && m45589a(interfaceC4876qh.mo46506n(), this.f52693s);
        long j3 = 0;
        this.f52677d0 = 0L;
        AbstractC4370fo abstractC4370foMo46506n = interfaceC4876qh.mo46506n();
        if (abstractC4370foMo46506n.m48074c()) {
            i3 = 0;
        } else {
            int iMo46512t = interfaceC4876qh.mo46512t();
            boolean z3 = this.f52658L;
            int i4 = z3 ? 0 : iMo46512t;
            int iMo48072b = z3 ? abstractC4370foMo46506n.mo48072b() - 1 : iMo46512t;
            long j4 = 0;
            i3 = 0;
            while (i4 <= iMo48072b) {
                if (i4 == iMo46512t) {
                    this.f52677d0 = AbstractC5117t2.m52560b(j4);
                }
                abstractC4370foMo46506n.m48071a(i4, this.f52693s);
                AbstractC4370fo.d dVar2 = this.f52693s;
                if (dVar2.f54512o == C16907C.TIME_UNSET) {
                    AbstractC4198b1.m46369b(this.f52658L ^ z2);
                    break;
                }
                int i5 = dVar2.f54513p;
                while (true) {
                    dVar = this.f52693s;
                    if (i5 <= dVar.f54514q) {
                        abstractC4370foMo46506n.m48070a(i5, this.f52692r);
                        int iM48079a = this.f52692r.m48079a();
                        for (int iM48095f = this.f52692r.m48095f(); iM48095f < iM48079a; iM48095f++) {
                            long jM48088b = this.f52692r.m48088b(iM48095f);
                            if (jM48088b == Long.MIN_VALUE) {
                                long j5 = this.f52692r.f54487d;
                                if (j5 != C16907C.TIME_UNSET) {
                                    jM48088b = j5;
                                    jM48093e = jM48088b + this.f52692r.m48093e();
                                    if (jM48093e >= 0) {
                                        jArr = this.f52669W;
                                        if (i3 == jArr.length) {
                                            if (jArr.length == 0) {
                                                length = 1;
                                            } else {
                                                length = jArr.length * 2;
                                            }
                                            this.f52669W = Arrays.copyOf(jArr, length);
                                            this.f52671a0 = Arrays.copyOf(this.f52671a0, length);
                                        }
                                        this.f52669W[i3] = AbstractC5117t2.m52560b(j4 + jM48093e);
                                        this.f52671a0[i3] = this.f52692r.m48094e(iM48095f);
                                        i3++;
                                    }
                                }
                            } else {
                                jM48093e = jM48088b + this.f52692r.m48093e();
                                if (jM48093e >= 0) {
                                    jArr = this.f52669W;
                                    if (i3 == jArr.length) {
                                        if (jArr.length == 0) {
                                            length = 1;
                                        } else {
                                            length = jArr.length * 2;
                                        }
                                        this.f52669W = Arrays.copyOf(jArr, length);
                                        this.f52671a0 = Arrays.copyOf(this.f52671a0, length);
                                    }
                                    this.f52669W[i3] = AbstractC5117t2.m52560b(j4 + jM48093e);
                                    this.f52671a0[i3] = this.f52692r.m48094e(iM48095f);
                                    i3++;
                                }
                            }
                        }
                        i5++;
                    }
                }
                j4 += dVar.f54512o;
                i4++;
                z2 = true;
            }
            j3 = j4;
        }
        long jM52560b = AbstractC5117t2.m52560b(j3);
        TextView textView = this.f52687m;
        if (textView != null) {
            textView.setText(AbstractC5288xp.m53935a(this.f52690p, this.f52691q, jM52560b));
        }
        InterfaceC4107i interfaceC4107i = this.f52689o;
        if (interfaceC4107i != null) {
            interfaceC4107i.setDuration(jM52560b);
            int length2 = this.f52673b0.length;
            int i6 = i3 + length2;
            long[] jArr2 = this.f52669W;
            if (i6 > jArr2.length) {
                this.f52669W = Arrays.copyOf(jArr2, i6);
                this.f52671a0 = Arrays.copyOf(this.f52671a0, i6);
            }
            System.arraycopy(this.f52673b0, 0, this.f52669W, i3, length2);
            System.arraycopy(this.f52675c0, 0, this.f52671a0, i3, length2);
            this.f52689o.mo45577a(this.f52669W, this.f52671a0, i6);
        }
        m45611k();
    }

    /* JADX INFO: renamed from: a */
    public void m45625a() {
        if (m45629c()) {
            setVisibility(8);
            Iterator it = this.f52672b.iterator();
            while (it.hasNext()) {
                ((e) it.next()).mo45635d(getVisibility());
            }
            removeCallbacks(this.f52694t);
            removeCallbacks(this.f52695u);
            this.f52668V = C16907C.TIME_UNSET;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m45626a(e eVar) {
        AbstractC4198b1.m46363a(eVar);
        this.f52672b.add(eVar);
    }

    /* JADX INFO: renamed from: a */
    public boolean m45627a(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        InterfaceC4876qh interfaceC4876qh = this.f52654H;
        if (interfaceC4876qh == null || !m45587a(keyCode)) {
            return false;
        }
        if (keyEvent.getAction() != 0) {
            return true;
        }
        if (keyCode == 90) {
            if (interfaceC4876qh.mo46507o() == 4) {
                return true;
            }
            this.f52655I.mo51412d(interfaceC4876qh);
            return true;
        }
        if (keyCode == 89) {
            this.f52655I.mo51411c(interfaceC4876qh);
            return true;
        }
        if (keyEvent.getRepeatCount() != 0) {
            return true;
        }
        if (keyCode == 79 || keyCode == 85) {
            m45596c(interfaceC4876qh);
            return true;
        }
        if (keyCode == 87) {
            this.f52655I.mo51404a(interfaceC4876qh);
            return true;
        }
        if (keyCode == 88) {
            this.f52655I.mo51413e(interfaceC4876qh);
            return true;
        }
        if (keyCode == 126) {
            m45594b(interfaceC4876qh);
            return true;
        }
        if (keyCode != 127) {
            return true;
        }
        m45584a(interfaceC4876qh);
        return true;
    }

    /* JADX INFO: renamed from: b */
    public void m45628b(e eVar) {
        this.f52672b.remove(eVar);
    }

    /* JADX INFO: renamed from: c */
    public boolean m45629c() {
        return getVisibility() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return m45627a(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            removeCallbacks(this.f52695u);
        } else if (motionEvent.getAction() == 1) {
            m45592b();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX INFO: renamed from: g */
    public void m45630g() {
        if (!m45629c()) {
            setVisibility(0);
            Iterator it = this.f52672b.iterator();
            while (it.hasNext()) {
                ((e) it.next()).mo45635d(getVisibility());
            }
            m45605h();
            m45600e();
            m45598d();
        }
        m45592b();
    }

    @Nullable
    public InterfaceC4876qh getPlayer() {
        return this.f52654H;
    }

    public int getRepeatToggleModes() {
        return this.f52662P;
    }

    public boolean getShowShuffleButton() {
        return this.f52667U;
    }

    public int getShowTimeoutMs() {
        return this.f52660N;
    }

    public boolean getShowVrButton() {
        View view = this.f52686l;
        return view != null && view.getVisibility() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f52656J = true;
        long j3 = this.f52668V;
        if (j3 != C16907C.TIME_UNSET) {
            long jUptimeMillis = j3 - SystemClock.uptimeMillis();
            if (jUptimeMillis <= 0) {
                m45625a();
            } else {
                postDelayed(this.f52695u, jUptimeMillis);
            }
        } else if (m45629c()) {
            m45592b();
        }
        m45605h();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f52656J = false;
        removeCallbacks(this.f52694t);
        removeCallbacks(this.f52695u);
    }

    @Deprecated
    public void setControlDispatcher(InterfaceC4937s4 interfaceC4937s4) {
        if (this.f52655I != interfaceC4937s4) {
            this.f52655I = interfaceC4937s4;
            m45607i();
        }
    }

    public void setPlayer(@Nullable InterfaceC4876qh interfaceC4876qh) {
        AbstractC4198b1.m46369b(Looper.myLooper() == Looper.getMainLooper());
        AbstractC4198b1.m46366a(interfaceC4876qh == null || interfaceC4876qh.mo46508p() == Looper.getMainLooper());
        InterfaceC4876qh interfaceC4876qh2 = this.f52654H;
        if (interfaceC4876qh2 == interfaceC4876qh) {
            return;
        }
        if (interfaceC4876qh2 != null) {
            interfaceC4876qh2.mo46482a(this.f52670a);
        }
        this.f52654H = interfaceC4876qh;
        if (interfaceC4876qh != null) {
            interfaceC4876qh.mo46491b(this.f52670a);
        }
        m45605h();
    }

    public void setProgressUpdateListener(@Nullable d dVar) {
    }

    public void setRepeatToggleModes(int i3) {
        this.f52662P = i3;
        InterfaceC4876qh interfaceC4876qh = this.f52654H;
        if (interfaceC4876qh != null) {
            int iMo46505m = interfaceC4876qh.mo46505m();
            if (i3 == 0 && iMo46505m != 0) {
                this.f52655I.mo51405a(this.f52654H, 0);
            } else if (i3 == 1 && iMo46505m == 2) {
                this.f52655I.mo51405a(this.f52654H, 1);
            } else if (i3 == 2 && iMo46505m == 1) {
                this.f52655I.mo51405a(this.f52654H, 2);
            }
        }
        m45613l();
    }

    public void setShowFastForwardButton(boolean z2) {
        this.f52664R = z2;
        m45607i();
    }

    public void setShowMultiWindowTimeBar(boolean z2) {
        this.f52657K = z2;
        m45617n();
    }

    public void setShowNextButton(boolean z2) {
        this.f52666T = z2;
        m45607i();
    }

    public void setShowPreviousButton(boolean z2) {
        this.f52665S = z2;
        m45607i();
    }

    public void setShowRewindButton(boolean z2) {
        this.f52663Q = z2;
        m45607i();
    }

    public void setShowShuffleButton(boolean z2) {
        this.f52667U = z2;
        m45615m();
    }

    public void setShowTimeoutMs(int i3) {
        this.f52660N = i3;
        if (m45629c()) {
            m45592b();
        }
    }

    public void setShowVrButton(boolean z2) {
        View view = this.f52686l;
        if (view != null) {
            view.setVisibility(z2 ? 0 : 8);
        }
    }

    public void setTimeBarMinUpdateInterval(int i3) {
        this.f52661O = AbstractC5288xp.m53913a(i3, 16, 1000);
    }

    public void setVrButtonListener(@Nullable View.OnClickListener onClickListener) {
        View view = this.f52686l;
        if (view != null) {
            view.setOnClickListener(onClickListener);
            m45586a(getShowVrButton(), onClickListener != null, this.f52686l);
        }
    }
}
