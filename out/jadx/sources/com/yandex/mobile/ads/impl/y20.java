package com.yandex.mobile.ads.impl;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.media.AudioTrack;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.json.C14170v8;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.monetization.ads.exo.metadata.Metadata;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes9.dex */
final class y20 extends AbstractC22251pi implements u20 {

    /* JADX INFO: renamed from: A */
    private int f161183A;

    /* JADX INFO: renamed from: B */
    private int f161184B;

    /* JADX INFO: renamed from: C */
    private boolean f161185C;

    /* JADX INFO: renamed from: D */
    private int f161186D;

    /* JADX INFO: renamed from: E */
    private or1 f161187E;

    /* JADX INFO: renamed from: F */
    private gc1.C21663a f161188F;

    /* JADX INFO: renamed from: G */
    private ur0 f161189G;

    /* JADX INFO: renamed from: H */
    @Nullable
    private AudioTrack f161190H;

    /* JADX INFO: renamed from: I */
    @Nullable
    private Object f161191I;

    /* JADX INFO: renamed from: J */
    @Nullable
    private Surface f161192J;

    /* JADX INFO: renamed from: K */
    @Nullable
    private TextureView f161193K;

    /* JADX INFO: renamed from: L */
    private int f161194L;

    /* JADX INFO: renamed from: M */
    private int f161195M;

    /* JADX INFO: renamed from: N */
    private int f161196N;

    /* JADX INFO: renamed from: O */
    private int f161197O;

    /* JADX INFO: renamed from: P */
    private C22443sf f161198P;

    /* JADX INFO: renamed from: Q */
    private float f161199Q;

    /* JADX INFO: renamed from: R */
    private boolean f161200R;

    /* JADX INFO: renamed from: S */
    private boolean f161201S;

    /* JADX INFO: renamed from: T */
    private boolean f161202T;

    /* JADX INFO: renamed from: U */
    private C22280py f161203U;

    /* JADX INFO: renamed from: V */
    private ur0 f161204V;

    /* JADX INFO: renamed from: W */
    private yb1 f161205W;

    /* JADX INFO: renamed from: X */
    private int f161206X;

    /* JADX INFO: renamed from: Y */
    private long f161207Y;

    /* JADX INFO: renamed from: b */
    final zy1 f161208b;

    /* JADX INFO: renamed from: c */
    final gc1.C21663a f161209c;

    /* JADX INFO: renamed from: d */
    private final C22850yo f161210d;

    /* JADX INFO: renamed from: e */
    private final gc1 f161211e;

    /* JADX INFO: renamed from: f */
    private final ni1[] f161212f;

    /* JADX INFO: renamed from: g */
    private final yy1 f161213g;

    /* JADX INFO: renamed from: h */
    private final eb0 f161214h;

    /* JADX INFO: renamed from: i */
    private final a30 f161215i;

    /* JADX INFO: renamed from: j */
    private final kn0<gc1.InterfaceC21664b> f161216j;

    /* JADX INFO: renamed from: k */
    private final CopyOnWriteArraySet<u20.InterfaceC22536a> f161217k;

    /* JADX INFO: renamed from: l */
    private final cy1.C21439b f161218l;

    /* JADX INFO: renamed from: m */
    private final ArrayList f161219m;

    /* JADX INFO: renamed from: n */
    private final boolean f161220n;

    /* JADX INFO: renamed from: o */
    private final ds0.InterfaceC21497a f161221o;

    /* JADX INFO: renamed from: p */
    private final InterfaceC22431sb f161222p;

    /* JADX INFO: renamed from: q */
    private final Looper f161223q;

    /* JADX INFO: renamed from: r */
    private final InterfaceC22835yg f161224r;

    /* JADX INFO: renamed from: s */
    private final vw1 f161225s;

    /* JADX INFO: renamed from: t */
    private final SurfaceHolderCallbackC22805b f161226t;

    /* JADX INFO: renamed from: u */
    private final C22498tf f161227u;

    /* JADX INFO: renamed from: v */
    private final C22688wf f161228v;

    /* JADX INFO: renamed from: w */
    private final xv1 f161229w;

    /* JADX INFO: renamed from: x */
    private final gb2 f161230x;

    /* JADX INFO: renamed from: y */
    private final fc2 f161231y;

    /* JADX INFO: renamed from: z */
    private final long f161232z;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.y20$a */
    /* JADX INFO: loaded from: classes10.dex */
    @RequiresApi
    private static final class C22804a {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static lc1 m143041a(Context context, y20 y20Var, boolean z2) {
            vr0 vr0VarM142218a = vr0.m142218a(context);
            if (vr0VarM142218a == null) {
                oo0.m139506d("ExoPlayerImpl", "MediaMetricsService unavailable.");
                return new lc1(LogSessionId.LOG_SESSION_ID_NONE);
            }
            if (z2) {
                y20Var.getClass();
                y20Var.f161222p.mo139681a(vr0VarM142218a);
            }
            return new lc1(vr0VarM142218a.m142231b());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.y20$b */
    /* JADX INFO: loaded from: classes10.dex */
    final class SurfaceHolderCallbackC22805b implements w72, InterfaceC22830yf, qx1, nv0, SurfaceHolder.Callback, TextureView.SurfaceTextureListener, uu1.InterfaceC22584b, C22688wf.b, C22498tf.b, xv1.InterfaceC22787a, u20.InterfaceC22536a {
        private SurfaceHolderCallbackC22805b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void m143045a(gc1.InterfaceC21664b interfaceC21664b) {
            interfaceC21664b.mo136662a(y20.this.f161189G);
        }

        @Override // com.yandex.mobile.ads.impl.u20.InterfaceC22536a
        /* JADX INFO: renamed from: a */
        public final void mo141328a() {
            y20.this.m143018i();
        }

        /* JADX INFO: renamed from: a */
        public final void m143058a(int i3) {
            y20 y20Var = y20.this;
            y20Var.m143020j();
            boolean z2 = y20Var.f161205W.f161367l;
            y20 y20Var2 = y20.this;
            int i4 = 1;
            if (z2 && i3 != 1) {
                i4 = 2;
            }
            y20Var2.m142987a(i3, i4, z2);
        }

        @Override // com.yandex.mobile.ads.impl.w72
        /* JADX INFO: renamed from: a */
        public final void mo142310a(int i3, long j3) {
            y20.this.f161222p.mo139674a(i3, j3);
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22830yf
        /* JADX INFO: renamed from: a */
        public final void mo143059a(int i3, long j3, long j4) {
            y20.this.f161222p.mo139675a(i3, j3, j4);
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22830yf
        /* JADX INFO: renamed from: a */
        public final void mo143060a(long j3) {
            y20.this.f161222p.mo139676a(j3);
        }

        @Override // com.yandex.mobile.ads.impl.uu1.InterfaceC22584b
        /* JADX INFO: renamed from: a */
        public final void mo141787a(Surface surface) {
            y20.this.m142990a(surface);
        }

        @Override // com.yandex.mobile.ads.impl.nv0
        /* JADX INFO: renamed from: a */
        public final void mo139244a(final Metadata metadata) {
            y20 y20Var = y20.this;
            ur0.C22579a c22579aM141670a = y20Var.f161204V.m141670a();
            for (int i3 = 0; i3 < metadata.m116246c(); i3++) {
                metadata.m116243a(i3).mo116248a(c22579aM141670a);
            }
            y20Var.f161204V = c22579aM141670a.m141734a();
            y20 y20Var2 = y20.this;
            y20Var2.m143020j();
            cy1 cy1Var = y20Var2.f161205W.f161356a;
            ur0 ur0VarM141734a = cy1Var.m135140c() ? y20Var2.f161204V : y20Var2.f161204V.m141670a().m141733a(cy1Var.mo135135a(y20Var2.getCurrentMediaItemIndex(), y20Var2.f156752a, 0L).f151203d.f157885e).m141734a();
            if (!ur0VarM141734a.equals(y20.this.f161189G)) {
                y20 y20Var3 = y20.this;
                y20Var3.f161189G = ur0VarM141734a;
                y20Var3.f161216j.m138281a(14, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.dy2
                    @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
                    public final void invoke(Object obj) {
                        this.f151736a.m143045a((gc1.InterfaceC21664b) obj);
                    }
                });
            }
            y20.this.f161216j.m138281a(28, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.ey2
                @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
                public final void invoke(Object obj) {
                    ((gc1.InterfaceC21664b) obj).mo136653a(metadata);
                }
            });
            y20.this.f161216j.m138280a();
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22830yf
        /* JADX INFO: renamed from: a */
        public final void mo143061a(C21297aw c21297aw) {
            y20.this.f161222p.mo139677a(c21297aw);
            y20.this.getClass();
            y20.this.getClass();
        }

        @Override // com.yandex.mobile.ads.impl.w72
        /* JADX INFO: renamed from: a */
        public final void mo142311a(final d82 d82Var) {
            y20.this.getClass();
            kn0 kn0Var = y20.this.f161216j;
            kn0Var.m138281a(25, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.gy2
                @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
                public final void invoke(Object obj) {
                    ((gc1.InterfaceC21664b) obj).mo136655a(d82Var);
                }
            });
            kn0Var.m138280a();
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22830yf
        /* JADX INFO: renamed from: a */
        public final void mo143062a(k80 k80Var, @Nullable C21571ew c21571ew) {
            y20.this.getClass();
            y20.this.f161222p.mo139679a(k80Var, c21571ew);
        }

        @Override // com.yandex.mobile.ads.impl.qx1
        /* JADX INFO: renamed from: a */
        public final void mo140197a(final C22580us c22580us) {
            y20.this.getClass();
            kn0 kn0Var = y20.this.f161216j;
            kn0Var.m138281a(27, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.by2
                @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
                public final void invoke(Object obj) {
                    ((gc1.InterfaceC21664b) obj).mo136663a(c22580us);
                }
            });
            kn0Var.m138280a();
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22830yf
        /* JADX INFO: renamed from: a */
        public final void mo143063a(Exception exc) {
            y20.this.f161222p.mo139682a(exc);
        }

        @Override // com.yandex.mobile.ads.impl.w72
        /* JADX INFO: renamed from: a */
        public final void mo142312a(Object obj, long j3) {
            y20.this.f161222p.mo139683a(obj, j3);
            y20 y20Var = y20.this;
            if (y20Var.f161191I == obj) {
                kn0 kn0Var = y20Var.f161216j;
                kn0Var.m138281a(26, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.fy2
                    @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
                    public final void invoke(Object obj2) {
                        ((gc1.InterfaceC21664b) obj2).onRenderedFirstFrame();
                    }
                });
                kn0Var.m138280a();
            }
        }

        @Override // com.yandex.mobile.ads.impl.w72
        /* JADX INFO: renamed from: a */
        public final void mo142313a(String str) {
            y20.this.f161222p.mo139684a(str);
        }

        @Override // com.yandex.mobile.ads.impl.w72
        /* JADX INFO: renamed from: a */
        public final void mo142314a(String str, long j3, long j4) {
            y20.this.f161222p.mo139685a(str, j3, j4);
        }

        /* JADX INFO: renamed from: a */
        public final void m143064a(final boolean z2, final int i3) {
            kn0 kn0Var = y20.this.f161216j;
            kn0Var.m138281a(30, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.hy2
                @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
                public final void invoke(Object obj) {
                    gc1.InterfaceC21664b interfaceC21664b = (gc1.InterfaceC21664b) obj;
                    interfaceC21664b.mo136664a(z2, i3);
                }
            });
            kn0Var.m138280a();
        }

        @Override // com.yandex.mobile.ads.impl.uu1.InterfaceC22584b
        /* JADX INFO: renamed from: b */
        public final void mo141788b() {
            y20.this.m142990a((Surface) null);
        }

        @Override // com.yandex.mobile.ads.impl.w72
        /* JADX INFO: renamed from: b */
        public final void mo142315b(int i3, long j3) {
            y20.this.f161222p.mo139687b(i3, j3);
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22830yf
        /* JADX INFO: renamed from: b */
        public final void mo143065b(C21297aw c21297aw) {
            y20.this.getClass();
            y20.this.f161222p.mo139689b(c21297aw);
        }

        @Override // com.yandex.mobile.ads.impl.w72
        /* JADX INFO: renamed from: b */
        public final void mo142316b(k80 k80Var, @Nullable C21571ew c21571ew) {
            y20.this.getClass();
            y20.this.f161222p.mo139690b(k80Var, c21571ew);
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22830yf
        /* JADX INFO: renamed from: b */
        public final void mo143066b(Exception exc) {
            y20.this.f161222p.mo139691b(exc);
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22830yf
        /* JADX INFO: renamed from: b */
        public final void mo143067b(String str) {
            y20.this.f161222p.mo139692b(str);
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22830yf
        /* JADX INFO: renamed from: b */
        public final void mo143068b(String str, long j3, long j4) {
            y20.this.f161222p.mo139693b(str, j3, j4);
        }

        /* JADX INFO: renamed from: c */
        public final void m143069c() {
            y20.this.m142987a(-1, 3, false);
        }

        @Override // com.yandex.mobile.ads.impl.w72
        /* JADX INFO: renamed from: c */
        public final void mo142317c(C21297aw c21297aw) {
            y20.this.f161222p.mo139694c(c21297aw);
            y20.this.getClass();
            y20.this.getClass();
        }

        @Override // com.yandex.mobile.ads.impl.w72
        /* JADX INFO: renamed from: c */
        public final void mo142318c(Exception exc) {
            y20.this.f161222p.mo139695c(exc);
        }

        /* JADX INFO: renamed from: d */
        public final void m143070d() {
            final C22280py c22280pyM142981a = y20.m142981a(y20.this.f161229w);
            if (c22280pyM142981a.equals(y20.this.f161203U)) {
                return;
            }
            y20 y20Var = y20.this;
            y20Var.f161203U = c22280pyM142981a;
            kn0 kn0Var = y20Var.f161216j;
            kn0Var.m138281a(29, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.cy2
                @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
                public final void invoke(Object obj) {
                    ((gc1.InterfaceC21664b) obj).mo136658a(c22280pyM142981a);
                }
            });
            kn0Var.m138280a();
        }

        @Override // com.yandex.mobile.ads.impl.w72
        /* JADX INFO: renamed from: d */
        public final void mo142319d(C21297aw c21297aw) {
            y20.this.getClass();
            y20.this.f161222p.mo139696d(c21297aw);
        }

        /* JADX INFO: renamed from: e */
        public final void m143071e() {
            y20 y20Var = y20.this;
            y20Var.m142986a(1, 2, Float.valueOf(y20Var.f161199Q * y20Var.f161228v.m142405b()));
        }

        @Override // com.yandex.mobile.ads.impl.qx1
        public final void onCues(final List<C22460ss> list) {
            kn0 kn0Var = y20.this.f161216j;
            kn0Var.m138281a(27, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.iy2
                @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
                public final void invoke(Object obj) {
                    ((gc1.InterfaceC21664b) obj).onCues(list);
                }
            });
            kn0Var.m138280a();
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22830yf
        public final void onSkipSilenceEnabledChanged(final boolean z2) {
            y20 y20Var = y20.this;
            if (y20Var.f161200R == z2) {
                return;
            }
            y20Var.f161200R = z2;
            kn0 kn0Var = y20Var.f161216j;
            kn0Var.m138281a(23, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.ay2
                @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
                public final void invoke(Object obj) {
                    ((gc1.InterfaceC21664b) obj).onSkipSilenceEnabledChanged(z2);
                }
            });
            kn0Var.m138280a();
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i3, int i4) {
            y20.this.m142989a(surfaceTexture);
            y20.this.m142984a(i3, i4);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            y20.this.m142990a((Surface) null);
            y20.this.m142984a(0, 0);
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i3, int i4) {
            y20.this.m142984a(i3, i4);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceChanged(SurfaceHolder surfaceHolder, int i3, int i4, int i5) {
            y20.this.m142984a(i4, i5);
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceCreated(SurfaceHolder surfaceHolder) {
            y20.this.getClass();
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            y20.this.getClass();
            y20.this.m142984a(0, 0);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.y20$c */
    private static final class C22806c implements u62, InterfaceC22380rl, mc1.InterfaceC22054b {

        /* JADX INFO: renamed from: b */
        @Nullable
        private u62 f161234b;

        /* JADX INFO: renamed from: c */
        @Nullable
        private InterfaceC22380rl f161235c;

        /* JADX INFO: renamed from: d */
        @Nullable
        private u62 f161236d;

        /* JADX INFO: renamed from: e */
        @Nullable
        private InterfaceC22380rl f161237e;

        private C22806c() {
        }

        @Override // com.yandex.mobile.ads.impl.mc1.InterfaceC22054b
        /* JADX INFO: renamed from: a */
        public final void mo135930a(int i3, @Nullable Object obj) {
            if (i3 == 7) {
                this.f161234b = (u62) obj;
                return;
            }
            if (i3 == 8) {
                this.f161235c = (InterfaceC22380rl) obj;
                return;
            }
            if (i3 != 10000) {
                return;
            }
            uu1 uu1Var = (uu1) obj;
            if (uu1Var == null) {
                this.f161236d = null;
                this.f161237e = null;
            } else {
                this.f161236d = uu1Var.m141784b();
                this.f161237e = uu1Var.m141783a();
            }
        }

        @Override // com.yandex.mobile.ads.impl.u62
        /* JADX INFO: renamed from: a */
        public final void mo141366a(long j3, long j4, k80 k80Var, @Nullable MediaFormat mediaFormat) {
            u62 u62Var = this.f161236d;
            if (u62Var != null) {
                u62Var.mo141366a(j3, j4, k80Var, mediaFormat);
            }
            u62 u62Var2 = this.f161234b;
            if (u62Var2 != null) {
                u62Var2.mo141366a(j3, j4, k80Var, mediaFormat);
            }
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22380rl
        /* JADX INFO: renamed from: a */
        public final void mo140386a(long j3, float[] fArr) {
            InterfaceC22380rl interfaceC22380rl = this.f161237e;
            if (interfaceC22380rl != null) {
                interfaceC22380rl.mo140386a(j3, fArr);
            }
            InterfaceC22380rl interfaceC22380rl2 = this.f161235c;
            if (interfaceC22380rl2 != null) {
                interfaceC22380rl2.mo140386a(j3, fArr);
            }
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22380rl
        /* JADX INFO: renamed from: f */
        public final void mo140387f() {
            InterfaceC22380rl interfaceC22380rl = this.f161237e;
            if (interfaceC22380rl != null) {
                interfaceC22380rl.mo140387f();
            }
            InterfaceC22380rl interfaceC22380rl2 = this.f161235c;
            if (interfaceC22380rl2 != null) {
                interfaceC22380rl2.mo140387f();
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.y20$d */
    /* JADX INFO: loaded from: classes8.dex */
    private static final class C22807d implements fs0 {

        /* JADX INFO: renamed from: a */
        private final Object f161238a;

        /* JADX INFO: renamed from: b */
        private cy1 f161239b;

        public C22807d(cy1 cy1Var, Object obj) {
            this.f161238a = obj;
            this.f161239b = cy1Var;
        }

        @Override // com.yandex.mobile.ads.impl.fs0
        /* JADX INFO: renamed from: a */
        public final Object mo136460a() {
            return this.f161238a;
        }

        @Override // com.yandex.mobile.ads.impl.fs0
        /* JADX INFO: renamed from: b */
        public final cy1 mo136461b() {
            return this.f161239b;
        }
    }

    static {
        b30.m134178a("goog.exo.exoplayer");
    }

    @SuppressLint({"HandlerLeak"})
    public y20(u20.C22537b c22537b) {
        C22850yo c22850yo = new C22850yo();
        this.f161210d = c22850yo;
        try {
            oo0.m139505c("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [ExoPlayerLib/2.18.1] [" + u12.f159073e + C14170v8.i.f104248e);
            Context applicationContext = c22537b.f159083a.getApplicationContext();
            InterfaceC22431sb interfaceC22431sbApply = c22537b.f159090h.apply(c22537b.f159084b);
            this.f161222p = interfaceC22431sbApply;
            C22443sf c22443sf = c22537b.f159092j;
            this.f161198P = c22443sf;
            this.f161194L = c22537b.f159093k;
            this.f161200R = false;
            this.f161232z = c22537b.f159098p;
            SurfaceHolderCallbackC22805b surfaceHolderCallbackC22805b = new SurfaceHolderCallbackC22805b();
            this.f161226t = surfaceHolderCallbackC22805b;
            Object c22806c = new C22806c();
            Handler handler = new Handler(c22537b.f159091i);
            ni1[] ni1VarArrMo140080a = c22537b.f159085c.get().mo140080a(handler, surfaceHolderCallbackC22805b, surfaceHolderCallbackC22805b, surfaceHolderCallbackC22805b, surfaceHolderCallbackC22805b);
            this.f161212f = ni1VarArrMo140080a;
            C21988le.m138532b(ni1VarArrMo140080a.length > 0);
            yy1 yy1Var = c22537b.f159087e.get();
            this.f161213g = yy1Var;
            this.f161221o = c22537b.f159086d.get();
            InterfaceC22835yg interfaceC22835yg = c22537b.f159089g.get();
            this.f161224r = interfaceC22835yg;
            this.f161220n = c22537b.f159094l;
            mq1 mq1Var = c22537b.f159095m;
            Looper looper = c22537b.f159091i;
            this.f161223q = looper;
            vw1 vw1Var = c22537b.f159084b;
            this.f161225s = vw1Var;
            this.f161211e = this;
            this.f161216j = new kn0<>(looper, vw1Var, new kn0.InterfaceC21944b() { // from class: com.yandex.mobile.ads.impl.px2
                @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21944b
                /* JADX INFO: renamed from: a */
                public final void mo135887a(Object obj, c80 c80Var) {
                    this.f157010a.m142992a((gc1.InterfaceC21664b) obj, c80Var);
                }
            });
            this.f161217k = new CopyOnWriteArraySet<>();
            this.f161219m = new ArrayList();
            this.f161187E = new or1.C22207a();
            zy1 zy1Var = new zy1(new pi1[ni1VarArrMo140080a.length], new o30[ni1VarArrMo140080a.length], sz1.f158529c, null);
            this.f161208b = zy1Var;
            this.f161218l = new cy1.C21439b();
            gc1.C21663a c21663aM136651a = new gc1.C21663a.a().m136650a(1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 22, 23, 24, 25, 26, 27, 28).m136649a(yy1Var.m143457c(), 29).m136651a();
            this.f161209c = c21663aM136651a;
            this.f161188F = new gc1.C21663a.a().m136648a(c21663aM136651a).m136647a(4).m136647a(10).m136651a();
            this.f161214h = vw1Var.mo142257a(looper, null);
            a30.InterfaceC21243e interfaceC21243e = new a30.InterfaceC21243e() { // from class: com.yandex.mobile.ads.impl.rx2
                @Override // com.yandex.mobile.ads.impl.a30.InterfaceC21243e
                /* JADX INFO: renamed from: a */
                public final void mo133782a(a30.C21242d c21242d) {
                    this.f158127a.m143001b(c21242d);
                }
            };
            this.f161205W = yb1.m143140a(zy1Var);
            interfaceC22431sbApply.mo139678a(this, looper);
            int i3 = u12.f159069a;
            this.f161215i = new a30(ni1VarArrMo140080a, yy1Var, zy1Var, c22537b.f159088f.get(), interfaceC22835yg, 0, interfaceC22431sbApply, mq1Var, c22537b.f159096n, c22537b.f159097o, looper, vw1Var, interfaceC21243e, i3 < 31 ? new lc1() : C22804a.m143041a(applicationContext, this, c22537b.f159099q));
            this.f161199Q = 1.0f;
            ur0 ur0Var = ur0.f159494H;
            this.f161189G = ur0Var;
            this.f161204V = ur0Var;
            this.f161206X = -1;
            if (i3 < 21) {
                this.f161197O = m143012f();
            } else {
                this.f161197O = u12.m141279a(applicationContext);
            }
            int i4 = C22580us.f159563b;
            this.f161201S = true;
            mo136643b(interfaceC22431sbApply);
            interfaceC22835yg.mo141239a(new Handler(looper), interfaceC22431sbApply);
            m143038a(surfaceHolderCallbackC22805b);
            C22498tf c22498tf = new C22498tf(c22537b.f159083a, handler, surfaceHolderCallbackC22805b);
            this.f161227u = c22498tf;
            c22498tf.m141072a();
            C22688wf c22688wf = new C22688wf(c22537b.f159083a, handler, surfaceHolderCallbackC22805b);
            this.f161228v = c22688wf;
            c22688wf.m142407d();
            xv1 xv1Var = new xv1(c22537b.f159083a, handler, surfaceHolderCallbackC22805b);
            this.f161229w = xv1Var;
            xv1Var.m142860a(u12.m141315c(c22443sf.f158336d));
            gb2 gb2Var = new gb2(c22537b.f159083a);
            this.f161230x = gb2Var;
            gb2Var.m136633a();
            fc2 fc2Var = new fc2(c22537b.f159083a);
            this.f161231y = fc2Var;
            fc2Var.m136136a();
            this.f161203U = m142981a(xv1Var);
            int i5 = d82.f151329f;
            yy1Var.mo143383a(this.f161198P);
            m142986a(1, 10, Integer.valueOf(this.f161197O));
            m142986a(2, 10, Integer.valueOf(this.f161197O));
            m142986a(1, 3, this.f161198P);
            m142986a(2, 4, Integer.valueOf(this.f161194L));
            m142986a(2, 5, (Object) 0);
            m142986a(1, 9, Boolean.valueOf(this.f161200R));
            m142986a(2, 7, c22806c);
            m142986a(6, 8, c22806c);
            c22850yo.m143287e();
        } catch (Throwable th) {
            this.f161210d.m143287e();
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    private long m142979a(yb1 yb1Var) {
        if (yb1Var.f161356a.m135140c()) {
            return u12.m141286a(this.f161207Y);
        }
        if (yb1Var.f161357b.m143605a()) {
            return yb1Var.f161373r;
        }
        cy1 cy1Var = yb1Var.f161356a;
        ds0.C21498b c21498b = yb1Var.f161357b;
        long j3 = yb1Var.f161373r;
        cy1Var.mo135134a(c21498b.f161997a, this.f161218l);
        return j3 + this.f161218l.f151190f;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    private Pair<Object, Long> m142980a(cy1 cy1Var, int i3, long j3) {
        if (cy1Var.m135140c()) {
            this.f161206X = i3;
            if (j3 == C16907C.TIME_UNSET) {
                j3 = 0;
            }
            this.f161207Y = j3;
            return null;
        }
        if (i3 == -1 || i3 >= cy1Var.mo135137b()) {
            i3 = cy1Var.mo135129a(false);
            j3 = u12.m141309b(cy1Var.mo135135a(i3, this.f156752a, 0L).f151213n);
        }
        return cy1Var.m135130a(this.f156752a, this.f161218l, i3, u12.m141286a(j3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static C22280py m142981a(xv1 xv1Var) {
        return new C22280py(0, xv1Var.m142861b(), xv1Var.m142859a());
    }

    /* JADX INFO: renamed from: a */
    private yb1 m142982a(yb1 yb1Var, cy1 cy1Var, @Nullable Pair<Object, Long> pair) {
        yb1 yb1VarM143144a;
        if (!cy1Var.m135140c() && pair == null) {
            throw new IllegalArgumentException();
        }
        cy1 cy1Var2 = yb1Var.f161356a;
        yb1 yb1VarM143142a = yb1Var.m143142a(cy1Var);
        if (cy1Var.m135140c()) {
            ds0.C21498b c21498bM143139a = yb1.m143139a();
            long jM141286a = u12.m141286a(this.f161207Y);
            yb1 yb1VarM143143a = yb1VarM143142a.m143144a(c21498bM143139a, jM141286a, jM141286a, jM141286a, 0L, sy1.f158520e, this.f161208b, yf0.m143224h()).m143143a(c21498bM143139a);
            yb1VarM143143a.f161371p = yb1VarM143143a.f161373r;
            return yb1VarM143143a;
        }
        Object obj = yb1VarM143142a.f161357b.f161997a;
        int i3 = u12.f159069a;
        boolean zEquals = obj.equals(pair.first);
        ds0.C21498b c21498b = !zEquals ? new ds0.C21498b(pair.first) : yb1VarM143142a.f161357b;
        long jLongValue = ((Long) pair.second).longValue();
        long jM141286a2 = u12.m141286a(getContentPosition());
        if (!cy1Var2.m135140c()) {
            jM141286a2 -= cy1Var2.mo135134a(obj, this.f161218l).f151190f;
        }
        if (!zEquals || jLongValue < jM141286a2) {
            if (c21498b.m143605a()) {
                throw new IllegalStateException();
            }
            yb1 yb1VarM143143a2 = yb1VarM143142a.m143144a(r0, jLongValue, jLongValue, jLongValue, 0L, !zEquals ? sy1.f158520e : yb1VarM143142a.f161363h, !zEquals ? this.f161208b : yb1VarM143142a.f161364i, !zEquals ? yf0.m143224h() : yb1VarM143142a.f161365j).m143143a(c21498b);
            yb1VarM143143a2.f161371p = jLongValue;
            return yb1VarM143143a2;
        }
        if (jLongValue == jM141286a2) {
            int iMo135128a = cy1Var.mo135128a(yb1VarM143142a.f161366k.f161997a);
            if (iMo135128a != -1 && cy1Var.mo135133a(iMo135128a, this.f161218l, false).f151188d == cy1Var.mo135134a(c21498b.f161997a, this.f161218l).f151188d) {
                return yb1VarM143142a;
            }
            cy1Var.mo135134a(c21498b.f161997a, this.f161218l);
            long jM135147a = c21498b.m143605a() ? this.f161218l.m135147a(c21498b.f161998b, c21498b.f161999c) : this.f161218l.f151189e;
            yb1VarM143144a = yb1VarM143142a.m143144a(c21498b, yb1VarM143142a.f161373r, yb1VarM143142a.f161373r, yb1VarM143142a.f161359d, jM135147a - yb1VarM143142a.f161373r, yb1VarM143142a.f161363h, yb1VarM143142a.f161364i, yb1VarM143142a.f161365j).m143143a(c21498b);
            yb1VarM143144a.f161371p = jM135147a;
        } else {
            if (c21498b.m143605a()) {
                throw new IllegalStateException();
            }
            long jMax = Math.max(0L, yb1VarM143142a.f161372q - (jLongValue - jM141286a2));
            long j3 = yb1VarM143142a.f161371p;
            if (yb1VarM143142a.f161366k.equals(yb1VarM143142a.f161357b)) {
                j3 = jLongValue + jMax;
            }
            yb1VarM143144a = yb1VarM143142a.m143144a(c21498b, jLongValue, jLongValue, jLongValue, jMax, yb1VarM143142a.f161363h, yb1VarM143142a.f161364i, yb1VarM143142a.f161365j);
            yb1VarM143144a.f161371p = j3;
        }
        return yb1VarM143144a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m142984a(final int i3, final int i4) {
        if (i3 == this.f161195M && i4 == this.f161196N) {
            return;
        }
        this.f161195M = i3;
        this.f161196N = i4;
        kn0<gc1.InterfaceC21664b> kn0Var = this.f161216j;
        kn0Var.m138281a(24, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.fx2
            @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
            public final void invoke(Object obj) {
                ((gc1.InterfaceC21664b) obj).onSurfaceSizeChanged(i3, i4);
            }
        });
        kn0Var.m138280a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m142986a(int i3, int i4, @Nullable Object obj) {
        for (ni1 ni1Var : this.f161212f) {
            if (ni1Var.mo139154m() == i3) {
                int iM143004c = m143004c();
                a30 a30Var = this.f161215i;
                new mc1(a30Var, ni1Var, this.f161205W.f161356a, iM143004c == -1 ? 0 : iM143004c, this.f161225s, a30Var.m133770d()).m138833a(i4).m138834a(obj).m138840e();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m142987a(int i3, int i4, boolean z2) {
        int i5 = 0;
        boolean z3 = z2 && i3 != -1;
        if (z3 && i3 != 1) {
            i5 = 1;
        }
        yb1 yb1Var = this.f161205W;
        if (yb1Var.f161367l == z3 && yb1Var.f161368m == i5) {
            return;
        }
        this.f161183A++;
        yb1 yb1Var2 = new yb1(yb1Var.f161356a, yb1Var.f161357b, yb1Var.f161358c, yb1Var.f161359d, yb1Var.f161360e, yb1Var.f161361f, yb1Var.f161362g, yb1Var.f161363h, yb1Var.f161364i, yb1Var.f161365j, yb1Var.f161366k, z3, i5, yb1Var.f161369n, yb1Var.f161371p, yb1Var.f161372q, yb1Var.f161373r, yb1Var.f161370o);
        this.f161215i.m133768a(z3, i5);
        m142997a(yb1Var2, 0, i4, false, 5, C16907C.TIME_UNSET);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m142988a(int i3, gc1.C21665c c21665c, gc1.C21665c c21665c2, gc1.InterfaceC21664b interfaceC21664b) {
        interfaceC21664b.getClass();
        interfaceC21664b.mo136657a(c21665c, c21665c2, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m142989a(SurfaceTexture surfaceTexture) {
        Surface surface = new Surface(surfaceTexture);
        m142990a(surface);
        this.f161192J = surface;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m142990a(@Nullable Surface surface) {
        ArrayList arrayList = new ArrayList();
        boolean z2 = false;
        for (ni1 ni1Var : this.f161212f) {
            if (ni1Var.mo139154m() == 2) {
                int iM143004c = m143004c();
                a30 a30Var = this.f161215i;
                arrayList.add(new mc1(a30Var, ni1Var, this.f161205W.f161356a, iM143004c == -1 ? 0 : iM143004c, this.f161225s, a30Var.m133770d()).m138833a(1).m138834a(surface).m138840e());
            }
        }
        Object obj = this.f161191I;
        if (obj != null && obj != surface) {
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((mc1) it.next()).m138835a(this.f161232z);
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (TimeoutException unused2) {
                z2 = true;
            }
            Object obj2 = this.f161191I;
            Surface surface2 = this.f161192J;
            if (obj2 == surface2) {
                surface2.release();
                this.f161192J = null;
            }
        }
        this.f161191I = surface;
        if (z2) {
            m142994a(t20.m140936a(new n30(3), 1003));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m142991a(a30.C21242d c21242d) {
        long j3;
        boolean z2;
        int i3 = this.f161183A - c21242d.f149755c;
        this.f161183A = i3;
        boolean z3 = true;
        if (c21242d.f149756d) {
            this.f161184B = c21242d.f149757e;
            this.f161185C = true;
        }
        if (c21242d.f149758f) {
            this.f161186D = c21242d.f149759g;
        }
        if (i3 == 0) {
            cy1 cy1Var = c21242d.f149754b.f161356a;
            if (!this.f161205W.f161356a.m135140c() && cy1Var.m135140c()) {
                this.f161206X = -1;
                this.f161207Y = 0L;
            }
            if (!cy1Var.m135140c()) {
                List<cy1> listM136968d = ((hd1) cy1Var).m136968d();
                if (listM136968d.size() != this.f161219m.size()) {
                    throw new IllegalStateException();
                }
                for (int i4 = 0; i4 < listM136968d.size(); i4++) {
                    ((C22807d) this.f161219m.get(i4)).f161239b = listM136968d.get(i4);
                }
            }
            boolean z4 = this.f161185C;
            long j4 = C16907C.TIME_UNSET;
            if (z4) {
                if (c21242d.f149754b.f161357b.equals(this.f161205W.f161357b) && c21242d.f149754b.f161359d == this.f161205W.f161373r) {
                    z3 = false;
                }
                if (z3) {
                    if (cy1Var.m135140c() || c21242d.f149754b.f161357b.m143605a()) {
                        j4 = c21242d.f149754b.f161359d;
                    } else {
                        yb1 yb1Var = c21242d.f149754b;
                        ds0.C21498b c21498b = yb1Var.f161357b;
                        long j5 = yb1Var.f161359d;
                        cy1Var.mo135134a(c21498b.f161997a, this.f161218l);
                        j4 = j5 + this.f161218l.f151190f;
                    }
                }
                z2 = z3;
                j3 = j4;
            } else {
                j3 = -9223372036854775807L;
                z2 = false;
            }
            this.f161185C = false;
            m142997a(c21242d.f149754b, 1, this.f161186D, z2, this.f161184B, j3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m142992a(gc1.InterfaceC21664b interfaceC21664b, c80 c80Var) {
        interfaceC21664b.getClass();
    }

    /* JADX INFO: renamed from: a */
    private void m142994a(@Nullable t20 t20Var) {
        yb1 yb1Var = this.f161205W;
        yb1 yb1VarM143143a = yb1Var.m143143a(yb1Var.f161357b);
        yb1VarM143143a.f161371p = yb1VarM143143a.f161373r;
        yb1VarM143143a.f161372q = 0L;
        yb1 yb1VarM143141a = yb1VarM143143a.m143141a(1);
        if (t20Var != null) {
            yb1VarM143141a = yb1VarM143141a.m143145a(t20Var);
        }
        yb1 yb1Var2 = yb1VarM143141a;
        this.f161183A++;
        this.f161215i.m133774p();
        m142997a(yb1Var2, 0, 1, yb1Var2.f161356a.m135140c() && !this.f161205W.f161356a.m135140c(), 4, m142979a(yb1Var2));
    }

    /* JADX INFO: renamed from: a */
    private void m142997a(final yb1 yb1Var, final int i3, final int i4, boolean z2, final int i5, long j3) {
        Pair pair;
        int i6;
        final rr0 rr0Var;
        Object obj;
        int i7;
        rr0 rr0Var2;
        Object obj2;
        int i8;
        long j4;
        long j5;
        long jM143000b;
        long jM143000b2;
        Object obj3;
        rr0 rr0Var3;
        Object obj4;
        int iMo135128a;
        yb1 yb1Var2 = this.f161205W;
        this.f161205W = yb1Var;
        boolean zEquals = yb1Var2.f161356a.equals(yb1Var.f161356a);
        cy1 cy1Var = yb1Var2.f161356a;
        cy1 cy1Var2 = yb1Var.f161356a;
        if (cy1Var2.m135140c() && cy1Var.m135140c()) {
            pair = new Pair(Boolean.FALSE, -1);
        } else if (cy1Var2.m135140c() != cy1Var.m135140c()) {
            pair = new Pair(Boolean.TRUE, 3);
        } else if (cy1Var.mo135135a(cy1Var.mo135134a(yb1Var2.f161357b.f161997a, this.f161218l).f151188d, this.f156752a, 0L).f151201b.equals(cy1Var2.mo135135a(cy1Var2.mo135134a(yb1Var.f161357b.f161997a, this.f161218l).f151188d, this.f156752a, 0L).f151201b)) {
            pair = (z2 && i5 == 0 && yb1Var2.f161357b.f162000d < yb1Var.f161357b.f162000d) ? new Pair(Boolean.TRUE, 0) : new Pair(Boolean.FALSE, -1);
        } else {
            if (z2 && i5 == 0) {
                i6 = 1;
            } else if (z2 && i5 == 1) {
                i6 = 2;
            } else {
                if (zEquals) {
                    throw new IllegalStateException();
                }
                i6 = 3;
            }
            pair = new Pair(Boolean.TRUE, Integer.valueOf(i6));
        }
        boolean zBooleanValue = ((Boolean) pair.first).booleanValue();
        final int iIntValue = ((Integer) pair.second).intValue();
        ur0 ur0VarM141734a = this.f161189G;
        if (zBooleanValue) {
            rr0Var = yb1Var.f161356a.m135140c() ? null : yb1Var.f161356a.mo135135a(yb1Var.f161356a.mo135134a(yb1Var.f161357b.f161997a, this.f161218l).f151188d, this.f156752a, 0L).f151203d;
            this.f161204V = ur0.f159494H;
        } else {
            rr0Var = null;
        }
        if (zBooleanValue || !yb1Var2.f161365j.equals(yb1Var.f161365j)) {
            ur0.C22579a c22579aM141670a = this.f161204V.m141670a();
            List<Metadata> list = yb1Var.f161365j;
            for (int i9 = 0; i9 < list.size(); i9++) {
                Metadata metadata = list.get(i9);
                for (int i10 = 0; i10 < metadata.m116246c(); i10++) {
                    metadata.m116243a(i10).mo116248a(c22579aM141670a);
                }
            }
            this.f161204V = c22579aM141670a.m141734a();
            m143020j();
            cy1 cy1Var3 = this.f161205W.f161356a;
            ur0VarM141734a = cy1Var3.m135140c() ? this.f161204V : this.f161204V.m141670a().m141733a(cy1Var3.mo135135a(getCurrentMediaItemIndex(), this.f156752a, 0L).f151203d.f157885e).m141734a();
        }
        boolean zEquals2 = ur0VarM141734a.equals(this.f161189G);
        this.f161189G = ur0VarM141734a;
        boolean z3 = yb1Var2.f161367l != yb1Var.f161367l;
        boolean z4 = yb1Var2.f161360e != yb1Var.f161360e;
        if (z4 || z3) {
            m143018i();
        }
        boolean z5 = yb1Var2.f161362g != yb1Var.f161362g;
        if (!yb1Var2.f161356a.equals(yb1Var.f161356a)) {
            this.f161216j.m138281a(0, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.qx2
                @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
                public final void invoke(Object obj5) {
                    y20.m142998a(yb1Var, i3, (gc1.InterfaceC21664b) obj5);
                }
            });
        }
        if (z2) {
            cy1.C21439b c21439b = new cy1.C21439b();
            if (yb1Var2.f161356a.m135140c()) {
                obj = null;
                i7 = -1;
                rr0Var2 = null;
                obj2 = null;
                i8 = -1;
            } else {
                Object obj5 = yb1Var2.f161357b.f161997a;
                yb1Var2.f161356a.mo135134a(obj5, c21439b);
                int i11 = c21439b.f151188d;
                int iMo135128a2 = yb1Var2.f161356a.mo135128a(obj5);
                obj2 = obj5;
                obj = yb1Var2.f161356a.mo135135a(i11, this.f156752a, 0L).f151201b;
                rr0Var2 = this.f156752a.f151203d;
                i7 = i11;
                i8 = iMo135128a2;
            }
            if (i5 == 0) {
                if (yb1Var2.f161357b.m143605a()) {
                    ds0.C21498b c21498b = yb1Var2.f161357b;
                    jM143000b = c21439b.m135147a(c21498b.f161998b, c21498b.f161999c);
                    jM143000b2 = m143000b(yb1Var2);
                } else {
                    if (yb1Var2.f161357b.f162001e != -1) {
                        jM143000b = m143000b(this.f161205W);
                    } else {
                        j4 = c21439b.f151190f;
                        j5 = c21439b.f151189e;
                        jM143000b = j4 + j5;
                    }
                    jM143000b2 = jM143000b;
                }
            } else if (yb1Var2.f161357b.m143605a()) {
                jM143000b = yb1Var2.f161373r;
                jM143000b2 = m143000b(yb1Var2);
            } else {
                j4 = c21439b.f151190f;
                j5 = yb1Var2.f161373r;
                jM143000b = j4 + j5;
                jM143000b2 = jM143000b;
            }
            long jM141309b = u12.m141309b(jM143000b);
            long jM141309b2 = u12.m141309b(jM143000b2);
            ds0.C21498b c21498b2 = yb1Var2.f161357b;
            final gc1.C21665c c21665c = new gc1.C21665c(obj, i7, rr0Var2, obj2, i8, jM141309b, jM141309b2, c21498b2.f161998b, c21498b2.f161999c);
            int currentMediaItemIndex = getCurrentMediaItemIndex();
            if (this.f161205W.f161356a.m135140c()) {
                obj3 = null;
                rr0Var3 = null;
                obj4 = null;
                iMo135128a = -1;
            } else {
                yb1 yb1Var3 = this.f161205W;
                Object obj6 = yb1Var3.f161357b.f161997a;
                yb1Var3.f161356a.mo135134a(obj6, this.f161218l);
                iMo135128a = this.f161205W.f161356a.mo135128a(obj6);
                obj3 = this.f161205W.f161356a.mo135135a(currentMediaItemIndex, this.f156752a, 0L).f151201b;
                rr0Var3 = this.f156752a.f151203d;
                obj4 = obj6;
            }
            long jM141309b3 = u12.m141309b(j3);
            long jM141309b4 = this.f161205W.f161357b.m143605a() ? u12.m141309b(m143000b(this.f161205W)) : jM141309b3;
            ds0.C21498b c21498b3 = this.f161205W.f161357b;
            final gc1.C21665c c21665c2 = new gc1.C21665c(obj3, currentMediaItemIndex, rr0Var3, obj4, iMo135128a, jM141309b3, jM141309b4, c21498b3.f161998b, c21498b3.f161999c);
            this.f161216j.m138281a(11, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.wx2
                @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
                public final void invoke(Object obj7) {
                    y20.m142988a(i5, c21665c, c21665c2, (gc1.InterfaceC21664b) obj7);
                }
            });
        } else {
            zEquals2 = zEquals2;
            z4 = z4;
        }
        if (zBooleanValue) {
            this.f161216j.m138281a(1, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.xx2
                @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
                public final void invoke(Object obj7) {
                    ((gc1.InterfaceC21664b) obj7).mo136659a(rr0Var, iIntValue);
                }
            });
        }
        if (yb1Var2.f161361f != yb1Var.f161361f) {
            this.f161216j.m138281a(10, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.yx2
                @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
                public final void invoke(Object obj7) {
                    y20.m142999a(yb1Var, (gc1.InterfaceC21664b) obj7);
                }
            });
            if (yb1Var.f161361f != null) {
                this.f161216j.m138281a(10, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.zx2
                    @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
                    public final void invoke(Object obj7) {
                        y20.m143003b(yb1Var, (gc1.InterfaceC21664b) obj7);
                    }
                });
            }
        }
        zy1 zy1Var = yb1Var2.f161364i;
        zy1 zy1Var2 = yb1Var.f161364i;
        if (zy1Var != zy1Var2) {
            this.f161213g.mo138925a(zy1Var2.f162083e);
            this.f161216j.m138281a(2, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.gx2
                @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
                public final void invoke(Object obj7) {
                    y20.m143007c(yb1Var, (gc1.InterfaceC21664b) obj7);
                }
            });
        }
        if (!zEquals2) {
            final ur0 ur0Var = this.f161189G;
            this.f161216j.m138281a(14, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.hx2
                @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
                public final void invoke(Object obj7) {
                    ((gc1.InterfaceC21664b) obj7).mo136662a(ur0Var);
                }
            });
        }
        if (z5) {
            this.f161216j.m138281a(3, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.ix2
                @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
                public final void invoke(Object obj7) {
                    y20.m143009d(yb1Var, (gc1.InterfaceC21664b) obj7);
                }
            });
        }
        if (z4 || z3) {
            this.f161216j.m138281a(-1, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.jx2
                @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
                public final void invoke(Object obj7) {
                    y20.m143011e(yb1Var, (gc1.InterfaceC21664b) obj7);
                }
            });
        }
        if (z4) {
            this.f161216j.m138281a(4, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.kx2
                @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
                public final void invoke(Object obj7) {
                    y20.m143013f(yb1Var, (gc1.InterfaceC21664b) obj7);
                }
            });
        }
        if (z3) {
            this.f161216j.m138281a(5, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.sx2
                @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
                public final void invoke(Object obj7) {
                    y20.m143002b(yb1Var, i4, (gc1.InterfaceC21664b) obj7);
                }
            });
        }
        if (yb1Var2.f161368m != yb1Var.f161368m) {
            this.f161216j.m138281a(6, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.tx2
                @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
                public final void invoke(Object obj7) {
                    y20.m143015g(yb1Var, (gc1.InterfaceC21664b) obj7);
                }
            });
        }
        if ((yb1Var2.f161360e == 3 && yb1Var2.f161367l && yb1Var2.f161368m == 0) != (yb1Var.f161360e == 3 && yb1Var.f161367l && yb1Var.f161368m == 0)) {
            this.f161216j.m138281a(7, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.ux2
                @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
                public final void invoke(Object obj7) {
                    y20.m143017h(yb1Var, (gc1.InterfaceC21664b) obj7);
                }
            });
        }
        if (!yb1Var2.f161369n.equals(yb1Var.f161369n)) {
            this.f161216j.m138281a(12, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.vx2
                @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
                public final void invoke(Object obj7) {
                    y20.m143019i(yb1Var, (gc1.InterfaceC21664b) obj7);
                }
            });
        }
        m143016h();
        this.f161216j.m138280a();
        if (yb1Var2.f161370o != yb1Var.f161370o) {
            Iterator<u20.InterfaceC22536a> it = this.f161217k.iterator();
            while (it.hasNext()) {
                it.next().mo141328a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m142998a(yb1 yb1Var, int i3, gc1.InterfaceC21664b interfaceC21664b) {
        cy1 cy1Var = yb1Var.f161356a;
        interfaceC21664b.mo136652a(i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m142999a(yb1 yb1Var, gc1.InterfaceC21664b interfaceC21664b) {
        interfaceC21664b.mo136661a(yb1Var.f161361f);
    }

    /* JADX INFO: renamed from: b */
    private static long m143000b(yb1 yb1Var) {
        cy1.C21441d c21441d = new cy1.C21441d();
        cy1.C21439b c21439b = new cy1.C21439b();
        yb1Var.f161356a.mo135134a(yb1Var.f161357b.f161997a, c21439b);
        long j3 = yb1Var.f161358c;
        return j3 == C16907C.TIME_UNSET ? yb1Var.f161356a.mo135135a(c21439b.f151188d, c21441d, 0L).f151213n : c21439b.f151190f + j3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void m143001b(final a30.C21242d c21242d) {
        this.f161214h.mo135744a(new Runnable() { // from class: com.yandex.mobile.ads.impl.lx2
            @Override // java.lang.Runnable
            public final void run() {
                this.f155267b.m142991a(c21242d);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m143002b(yb1 yb1Var, int i3, gc1.InterfaceC21664b interfaceC21664b) {
        interfaceC21664b.onPlayWhenReadyChanged(yb1Var.f161367l, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m143003b(yb1 yb1Var, gc1.InterfaceC21664b interfaceC21664b) {
        interfaceC21664b.mo136665b(yb1Var.f161361f);
    }

    /* JADX INFO: renamed from: c */
    private int m143004c() {
        if (this.f161205W.f161356a.m135140c()) {
            return this.f161206X;
        }
        yb1 yb1Var = this.f161205W;
        return yb1Var.f161356a.mo135134a(yb1Var.f161357b.f161997a, this.f161218l).f151188d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m143006c(gc1.InterfaceC21664b interfaceC21664b) {
        interfaceC21664b.mo136665b(t20.m140936a(new n30(1), 1003));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m143007c(yb1 yb1Var, gc1.InterfaceC21664b interfaceC21664b) {
        interfaceC21664b.mo136660a(yb1Var.f161364i.f162082d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public /* synthetic */ void m143008d(gc1.InterfaceC21664b interfaceC21664b) {
        interfaceC21664b.mo136656a(this.f161188F);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m143009d(yb1 yb1Var, gc1.InterfaceC21664b interfaceC21664b) {
        boolean z2 = yb1Var.f161362g;
        interfaceC21664b.getClass();
        interfaceC21664b.onIsLoadingChanged(yb1Var.f161362g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m143011e(yb1 yb1Var, gc1.InterfaceC21664b interfaceC21664b) {
        interfaceC21664b.onPlayerStateChanged(yb1Var.f161367l, yb1Var.f161360e);
    }

    /* JADX INFO: renamed from: f */
    private int m143012f() {
        AudioTrack audioTrack = this.f161190H;
        if (audioTrack != null && audioTrack.getAudioSessionId() != 0) {
            this.f161190H.release();
            this.f161190H = null;
        }
        if (this.f161190H == null) {
            this.f161190H = new AudioTrack(3, 4000, 4, 2, 2, 0, 0);
        }
        return this.f161190H.getAudioSessionId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m143013f(yb1 yb1Var, gc1.InterfaceC21664b interfaceC21664b) {
        interfaceC21664b.onPlaybackStateChanged(yb1Var.f161360e);
    }

    /* JADX INFO: renamed from: g */
    private void m143014g() {
        TextureView textureView = this.f161193K;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != this.f161226t) {
                oo0.m139506d("ExoPlayerImpl", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.f161193K.setSurfaceTextureListener(null);
            }
            this.f161193K = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static /* synthetic */ void m143015g(yb1 yb1Var, gc1.InterfaceC21664b interfaceC21664b) {
        interfaceC21664b.onPlaybackSuppressionReasonChanged(yb1Var.f161368m);
    }

    /* JADX INFO: renamed from: h */
    private void m143016h() {
        gc1.C21663a c21663a = this.f161188F;
        gc1 gc1Var = this.f161211e;
        gc1.C21663a c21663a2 = this.f161209c;
        int i3 = u12.f159069a;
        boolean zIsPlayingAd = gc1Var.isPlayingAd();
        boolean zIsCurrentMediaItemSeekable = gc1Var.isCurrentMediaItemSeekable();
        boolean zHasPreviousMediaItem = gc1Var.hasPreviousMediaItem();
        boolean zHasNextMediaItem = gc1Var.hasNextMediaItem();
        boolean zIsCurrentMediaItemLive = gc1Var.isCurrentMediaItemLive();
        boolean zIsCurrentMediaItemDynamic = gc1Var.isCurrentMediaItemDynamic();
        boolean zM135140c = gc1Var.getCurrentTimeline().m135140c();
        boolean z2 = !zIsPlayingAd;
        gc1.C21663a c21663aM136651a = new gc1.C21663a.a().m136648a(c21663a2).m136649a(z2, 4).m136649a(zIsCurrentMediaItemSeekable && !zIsPlayingAd, 5).m136649a(zHasPreviousMediaItem && !zIsPlayingAd, 6).m136649a(!zM135140c && (zHasPreviousMediaItem || !zIsCurrentMediaItemLive || zIsCurrentMediaItemSeekable) && !zIsPlayingAd, 7).m136649a(zHasNextMediaItem && !zIsPlayingAd, 8).m136649a(!zM135140c && (zHasNextMediaItem || (zIsCurrentMediaItemLive && zIsCurrentMediaItemDynamic)) && !zIsPlayingAd, 9).m136649a(z2, 10).m136649a(zIsCurrentMediaItemSeekable && !zIsPlayingAd, 11).m136649a(zIsCurrentMediaItemSeekable && !zIsPlayingAd, 12).m136651a();
        this.f161188F = c21663aM136651a;
        if (c21663aM136651a.equals(c21663a)) {
            return;
        }
        this.f161216j.m138281a(13, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.mx2
            @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
            public final void invoke(Object obj) {
                this.f155742a.m143008d((gc1.InterfaceC21664b) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static void m143017h(yb1 yb1Var, gc1.InterfaceC21664b interfaceC21664b) {
        interfaceC21664b.onIsPlayingChanged(yb1Var.f161360e == 3 && yb1Var.f161367l && yb1Var.f161368m == 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public void m143018i() {
        m143020j();
        int i3 = this.f161205W.f161360e;
        if (i3 != 1) {
            if (i3 == 2 || i3 == 3) {
                m143020j();
                boolean z2 = this.f161205W.f161370o;
                gb2 gb2Var = this.f161230x;
                m143020j();
                gb2Var.m136634a(this.f161205W.f161367l && !z2);
                fc2 fc2Var = this.f161231y;
                m143020j();
                fc2Var.m136137a(this.f161205W.f161367l);
                return;
            }
            if (i3 != 4) {
                throw new IllegalStateException();
            }
        }
        this.f161230x.m136634a(false);
        this.f161231y.m136137a(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static /* synthetic */ void m143019i(yb1 yb1Var, gc1.InterfaceC21664b interfaceC21664b) {
        interfaceC21664b.mo136654a(yb1Var.f161369n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public void m143020j() {
        this.f161210d.m143284b();
        if (Thread.currentThread() != this.f161223q.getThread()) {
            String name = Thread.currentThread().getName();
            String name2 = this.f161223q.getThread().getName();
            int i3 = u12.f159069a;
            Locale locale = Locale.US;
            String str = "Player is accessed on the wrong thread.\nCurrent thread: '" + name + "'\nExpected thread: '" + name2 + "'\nSee https://exoplayer.dev/issues/player-accessed-on-wrong-thread";
            if (this.f161201S) {
                throw new IllegalStateException(str);
            }
            oo0.m139504b("ExoPlayerImpl", str, this.f161202T ? null : new IllegalStateException());
            this.f161202T = true;
        }
    }

    @Override // com.yandex.mobile.ads.impl.gc1
    @Nullable
    /* JADX INFO: renamed from: a */
    public final t20 mo136641a() {
        m143020j();
        return this.f161205W.f161361f;
    }

    @Override // com.yandex.mobile.ads.impl.gc1
    /* JADX INFO: renamed from: a */
    public final void mo136642a(gc1.InterfaceC21664b interfaceC21664b) {
        interfaceC21664b.getClass();
        this.f161216j.m138284b(interfaceC21664b);
    }

    /* JADX INFO: renamed from: a */
    public final void m143038a(u20.InterfaceC22536a interfaceC22536a) {
        this.f161217k.add(interfaceC22536a);
    }

    @Override // com.yandex.mobile.ads.impl.u20
    /* JADX INFO: renamed from: a */
    public final void mo141327a(zf1 zf1Var) {
        m143020j();
        List listSingletonList = Collections.singletonList(zf1Var);
        m143020j();
        m143020j();
        m143004c();
        m143020j();
        m142979a(this.f161205W);
        int i3 = u12.f159069a;
        this.f161183A++;
        if (!this.f161219m.isEmpty()) {
            int size = this.f161219m.size();
            for (int i4 = size - 1; i4 >= 0; i4--) {
                this.f161219m.remove(i4);
            }
            this.f161187E = this.f161187E.mo139529c(size);
        }
        ArrayList arrayList = new ArrayList();
        for (int i5 = 0; i5 < listSingletonList.size(); i5++) {
            gs0.C21689c c21689c = new gs0.C21689c((ds0) listSingletonList.get(i5), this.f161220n);
            arrayList.add(c21689c);
            this.f161219m.add(i5, new C22807d(c21689c.f152928a.m141144f(), c21689c.f152929b));
        }
        this.f161187E = this.f161187E.mo139527b(arrayList.size());
        hd1 hd1Var = new hd1(this.f161219m, this.f161187E);
        if (!hd1Var.m135140c() && -1 >= hd1Var.mo135137b()) {
            throw new ve0();
        }
        int iMo135129a = hd1Var.mo135129a(false);
        yb1 yb1VarM142982a = m142982a(this.f161205W, hd1Var, m142980a(hd1Var, iMo135129a, C16907C.TIME_UNSET));
        int i6 = yb1VarM142982a.f161360e;
        if (iMo135129a != -1 && i6 != 1) {
            i6 = (hd1Var.m135140c() || iMo135129a >= hd1Var.mo135137b()) ? 4 : 2;
        }
        yb1 yb1VarM143141a = yb1VarM142982a.m143141a(i6);
        this.f161215i.m133764a(iMo135129a, u12.m141286a(C16907C.TIME_UNSET), this.f161187E, arrayList);
        m142997a(yb1VarM143141a, 0, 1, (this.f161205W.f161357b.f161997a.equals(yb1VarM143141a.f161357b.f161997a) || this.f161205W.f161356a.m135140c()) ? false : true, 4, m142979a(yb1VarM143141a));
    }

    @Override // com.yandex.mobile.ads.impl.gc1
    /* JADX INFO: renamed from: b */
    public final void mo136643b(gc1.InterfaceC21664b interfaceC21664b) {
        interfaceC21664b.getClass();
        this.f161216j.m138282a(interfaceC21664b);
    }

    /* JADX INFO: renamed from: d */
    public final void m143039d() {
        m143020j();
    }

    /* JADX INFO: renamed from: e */
    public final void m143040e() {
        m143020j();
    }

    @Override // com.yandex.mobile.ads.impl.gc1
    public final long getContentPosition() {
        m143020j();
        m143020j();
        if (!this.f161205W.f161357b.m143605a()) {
            m143020j();
            return u12.m141309b(m142979a(this.f161205W));
        }
        yb1 yb1Var = this.f161205W;
        yb1Var.f161356a.mo135134a(yb1Var.f161357b.f161997a, this.f161218l);
        yb1 yb1Var2 = this.f161205W;
        return yb1Var2.f161358c == C16907C.TIME_UNSET ? u12.m141309b(yb1Var2.f161356a.mo135135a(getCurrentMediaItemIndex(), this.f156752a, 0L).f151213n) : u12.m141309b(this.f161218l.f151190f) + u12.m141309b(this.f161205W.f161358c);
    }

    @Override // com.yandex.mobile.ads.impl.gc1
    public final int getCurrentAdGroupIndex() {
        m143020j();
        m143020j();
        if (this.f161205W.f161357b.m143605a()) {
            return this.f161205W.f161357b.f161998b;
        }
        return -1;
    }

    @Override // com.yandex.mobile.ads.impl.gc1
    public final int getCurrentAdIndexInAdGroup() {
        m143020j();
        m143020j();
        if (this.f161205W.f161357b.m143605a()) {
            return this.f161205W.f161357b.f161999c;
        }
        return -1;
    }

    @Override // com.yandex.mobile.ads.impl.gc1
    public final int getCurrentMediaItemIndex() {
        m143020j();
        int iM143004c = m143004c();
        if (iM143004c == -1) {
            return 0;
        }
        return iM143004c;
    }

    @Override // com.yandex.mobile.ads.impl.gc1
    public final int getCurrentPeriodIndex() {
        m143020j();
        if (this.f161205W.f161356a.m135140c()) {
            return 0;
        }
        yb1 yb1Var = this.f161205W;
        return yb1Var.f161356a.mo135128a(yb1Var.f161357b.f161997a);
    }

    @Override // com.yandex.mobile.ads.impl.gc1
    public final long getCurrentPosition() {
        m143020j();
        return u12.m141309b(m142979a(this.f161205W));
    }

    @Override // com.yandex.mobile.ads.impl.gc1
    public final cy1 getCurrentTimeline() {
        m143020j();
        return this.f161205W.f161356a;
    }

    @Override // com.yandex.mobile.ads.impl.gc1
    public final sz1 getCurrentTracks() {
        m143020j();
        return this.f161205W.f161364i.f162082d;
    }

    @Override // com.yandex.mobile.ads.impl.gc1
    public final long getDuration() {
        m143020j();
        m143020j();
        if (!this.f161205W.f161357b.m143605a()) {
            m143020j();
            cy1 cy1Var = this.f161205W.f161356a;
            return cy1Var.m135140c() ? C16907C.TIME_UNSET : u12.m141309b(cy1Var.mo135135a(getCurrentMediaItemIndex(), this.f156752a, 0L).f151214o);
        }
        yb1 yb1Var = this.f161205W;
        ds0.C21498b c21498b = yb1Var.f161357b;
        yb1Var.f161356a.mo135134a(c21498b.f161997a, this.f161218l);
        return u12.m141309b(this.f161218l.m135147a(c21498b.f161998b, c21498b.f161999c));
    }

    @Override // com.yandex.mobile.ads.impl.gc1
    public final boolean getPlayWhenReady() {
        m143020j();
        return this.f161205W.f161367l;
    }

    @Override // com.yandex.mobile.ads.impl.gc1
    public final int getPlaybackState() {
        m143020j();
        return this.f161205W.f161360e;
    }

    @Override // com.yandex.mobile.ads.impl.gc1
    public final int getPlaybackSuppressionReason() {
        m143020j();
        return this.f161205W.f161368m;
    }

    @Override // com.yandex.mobile.ads.impl.gc1
    public final long getTotalBufferedDuration() {
        m143020j();
        return u12.m141309b(this.f161205W.f161372q);
    }

    @Override // com.yandex.mobile.ads.impl.gc1
    public final float getVolume() {
        m143020j();
        return this.f161199Q;
    }

    @Override // com.yandex.mobile.ads.impl.gc1
    public final boolean isPlayingAd() {
        m143020j();
        return this.f161205W.f161357b.m143605a();
    }

    @Override // com.yandex.mobile.ads.impl.gc1
    public final void prepare() {
        m143020j();
        m143020j();
        boolean z2 = this.f161205W.f161367l;
        int iM142404a = this.f161228v.m142404a(z2, 2);
        m142987a(iM142404a, (!z2 || iM142404a == 1) ? 1 : 2, z2);
        yb1 yb1Var = this.f161205W;
        if (yb1Var.f161360e != 1) {
            return;
        }
        yb1 yb1VarM143145a = yb1Var.m143145a((t20) null);
        yb1 yb1VarM143141a = yb1VarM143145a.m143141a(yb1VarM143145a.f161356a.m135140c() ? 4 : 2);
        this.f161183A++;
        this.f161215i.m133772i();
        m142997a(yb1VarM143141a, 1, 1, false, 5, C16907C.TIME_UNSET);
    }

    @Override // com.yandex.mobile.ads.impl.gc1
    public final void release() {
        AudioTrack audioTrack;
        oo0.m139505c("ExoPlayerImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [ExoPlayerLib/2.18.1] [" + u12.f159073e + "] [" + b30.m134177a() + C14170v8.i.f104248e);
        m143020j();
        if (u12.f159069a < 21 && (audioTrack = this.f161190H) != null) {
            audioTrack.release();
            this.f161190H = null;
        }
        this.f161227u.m141072a();
        this.f161229w.m142862c();
        this.f161230x.m136634a(false);
        this.f161231y.m136137a(false);
        this.f161228v.m142406c();
        if (!this.f161215i.m133773k()) {
            kn0<gc1.InterfaceC21664b> kn0Var = this.f161216j;
            kn0Var.m138281a(10, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.ox2
                @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
                public final void invoke(Object obj) {
                    y20.m143006c((gc1.InterfaceC21664b) obj);
                }
            });
            kn0Var.m138280a();
        }
        this.f161216j.m138283b();
        this.f161214h.mo135740a();
        this.f161224r.mo141242a(this.f161222p);
        yb1 yb1VarM143141a = this.f161205W.m143141a(1);
        this.f161205W = yb1VarM143141a;
        yb1 yb1VarM143143a = yb1VarM143141a.m143143a(yb1VarM143141a.f161357b);
        this.f161205W = yb1VarM143143a;
        yb1VarM143143a.f161371p = yb1VarM143143a.f161373r;
        this.f161205W.f161372q = 0L;
        this.f161222p.release();
        this.f161213g.mo143384d();
        m143014g();
        Surface surface = this.f161192J;
        if (surface != null) {
            surface.release();
            this.f161192J = null;
        }
        int i3 = C22580us.f159563b;
    }

    @Override // com.yandex.mobile.ads.impl.gc1
    public final void setPlayWhenReady(boolean z2) {
        m143020j();
        C22688wf c22688wf = this.f161228v;
        m143020j();
        int iM142404a = c22688wf.m142404a(z2, this.f161205W.f161360e);
        int i3 = 1;
        if (z2 && iM142404a != 1) {
            i3 = 2;
        }
        m142987a(iM142404a, i3, z2);
    }

    @Override // com.yandex.mobile.ads.impl.gc1
    public final void setVideoTextureView(@Nullable TextureView textureView) {
        m143020j();
        if (textureView == null) {
            m143020j();
            m143014g();
            m142990a((Surface) null);
            m142984a(0, 0);
            return;
        }
        m143014g();
        this.f161193K = textureView;
        if (textureView.getSurfaceTextureListener() != null) {
            oo0.m139506d("ExoPlayerImpl", "Replacing existing SurfaceTextureListener.");
        }
        textureView.setSurfaceTextureListener(this.f161226t);
        SurfaceTexture surfaceTexture = textureView.isAvailable() ? textureView.getSurfaceTexture() : null;
        if (surfaceTexture == null) {
            m142990a((Surface) null);
            m142984a(0, 0);
        } else {
            Surface surface = new Surface(surfaceTexture);
            m142990a(surface);
            this.f161192J = surface;
            m142984a(textureView.getWidth(), textureView.getHeight());
        }
    }

    @Override // com.yandex.mobile.ads.impl.gc1
    public final void setVolume(float f3) {
        m143020j();
        int i3 = u12.f159069a;
        final float fMax = Math.max(0.0f, Math.min(f3, 1.0f));
        if (this.f161199Q == fMax) {
            return;
        }
        this.f161199Q = fMax;
        m142986a(1, 2, Float.valueOf(this.f161228v.m142405b() * fMax));
        kn0<gc1.InterfaceC21664b> kn0Var = this.f161216j;
        kn0Var.m138281a(22, new kn0.InterfaceC21943a() { // from class: com.yandex.mobile.ads.impl.nx2
            @Override // com.yandex.mobile.ads.impl.kn0.InterfaceC21943a
            public final void invoke(Object obj) {
                ((gc1.InterfaceC21664b) obj).onVolumeChanged(fMax);
            }
        });
        kn0Var.m138280a();
    }

    @Override // com.yandex.mobile.ads.impl.gc1
    public final void stop() {
        m143020j();
        m143020j();
        C22688wf c22688wf = this.f161228v;
        m143020j();
        c22688wf.m142404a(this.f161205W.f161367l, 1);
        m142994a((t20) null);
        int i3 = C22580us.f159563b;
    }
}
