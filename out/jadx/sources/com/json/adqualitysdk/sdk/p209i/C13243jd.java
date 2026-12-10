package com.json.adqualitysdk.sdk.p209i;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import com.json.InterfaceC13347c3;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.jd */
/* JADX INFO: loaded from: classes12.dex */
public final class C13243jd {

    /* JADX INFO: renamed from: ﻛ */
    private static C13243jd f98835;

    /* JADX INFO: renamed from: ﺙ */
    private AbstractC13249jj f98836;

    /* JADX INFO: renamed from: ｋ */
    private Choreographer.FrameCallback f98838;

    /* JADX INFO: renamed from: ﾇ */
    private boolean f98839;

    /* JADX INFO: renamed from: ﻐ */
    private HashMap<InterfaceC13225im, AbstractRunnableC13227io> f98837 = new HashMap<>();

    /* JADX INFO: renamed from: ﾒ */
    private Handler f98840 = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.jd$1, reason: invalid class name */
    final class AnonymousClass1 extends AbstractRunnableC13227io {

        /* JADX INFO: renamed from: ｋ */
        final /* synthetic */ InterfaceC13225im f98842;

        AnonymousClass1(InterfaceC13225im interfaceC13225im) {
            this.f98842 = interfaceC13225im;
        }

        @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
        /* JADX INFO: renamed from: ｋ */
        public final void mo90808() {
            C13243jd.this.f98837.put(this.f98842, new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.jd.1.2
                @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
                /* JADX INFO: renamed from: ｋ */
                public final void mo90808() {
                    AnonymousClass1.this.f98842.mo92251();
                }
            });
            C13243jd.m93056(C13243jd.this);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.jd$2, reason: invalid class name */
    /* JADX INFO: loaded from: classes6.dex */
    final class AnonymousClass2 extends AbstractRunnableC13227io {

        /* JADX INFO: renamed from: ﻐ */
        private /* synthetic */ InterfaceC13225im f98844;

        AnonymousClass2(InterfaceC13225im interfaceC13225im) {
            this.f98844 = interfaceC13225im;
        }

        @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
        /* JADX INFO: renamed from: ｋ */
        public final void mo90808() {
            C13243jd.this.f98837.remove(this.f98844);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.jd$3, reason: invalid class name */
    /* JADX INFO: loaded from: classes11.dex */
    final class AnonymousClass3 extends AbstractRunnableC13227io {
        AnonymousClass3() {
        }

        @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
        /* JADX INFO: renamed from: ｋ */
        public final void mo90808() {
            if (C13243jd.this.f98836 == null) {
                C13243jd.this.f98836 = new AbstractC13249jj() { // from class: com.ironsource.adqualitysdk.sdk.i.jd.3.4
                    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13249jj, com.json.adqualitysdk.sdk.p209i.InterfaceC13245jf
                    /* JADX INFO: renamed from: ﻐ */
                    public final void mo90878(Activity activity) {
                        C13278t.m93387(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.jd.3.4.2
                            @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
                            /* JADX INFO: renamed from: ｋ */
                            public final void mo90808() {
                                C13243jd.m93056(C13243jd.this);
                            }
                        });
                    }

                    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13249jj, com.json.adqualitysdk.sdk.p209i.InterfaceC13245jf
                    /* JADX INFO: renamed from: ｋ */
                    public final void mo90879(Activity activity) {
                        C13278t.m93387(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.jd.3.4.1
                            @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
                            /* JADX INFO: renamed from: ｋ */
                            public final void mo90808() {
                                final C13243jd c13243jd = C13243jd.this;
                                C13278t.m93387(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.jd.5
                                    @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
                                    /* JADX INFO: renamed from: ｋ */
                                    public final void mo90808() {
                                        C13243jd.m93053(C13243jd.this);
                                    }
                                });
                            }
                        });
                    }
                };
                C13243jd.this.f98840.post(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.jd.3.1
                    @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
                    /* JADX INFO: renamed from: ｋ */
                    public final void mo90808() {
                        AbstractC13240ja.m93009().m93014(C13243jd.this.f98836);
                        C13278t.m93387(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.jd.3.1.5
                            @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
                            /* JADX INFO: renamed from: ｋ */
                            public final void mo90808() {
                                C13243jd.m93056(C13243jd.this);
                            }
                        });
                    }
                });
            }
        }
    }

    private C13243jd() {
    }

    /* JADX INFO: renamed from: ﮐ */
    static /* synthetic */ boolean m93053(C13243jd c13243jd) {
        c13243jd.f98839 = false;
        return false;
    }

    /* JADX INFO: renamed from: ﺙ */
    static /* synthetic */ HashMap m93055(C13243jd c13243jd) {
        return new HashMap(c13243jd.f98837);
    }

    /* JADX INFO: renamed from: ﻐ */
    static /* synthetic */ void m93056(C13243jd c13243jd) {
        if (c13243jd.f98839 || new HashMap(c13243jd.f98837).isEmpty()) {
            return;
        }
        c13243jd.f98839 = true;
        C13278t.m93387(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.jd.4
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
            /* JADX INFO: renamed from: ｋ */
            public final void mo90808() {
                if (!C13243jd.this.f98839) {
                    C13243jd.this.f98838 = null;
                    return;
                }
                HashMap mapM93055 = C13243jd.m93055(C13243jd.this);
                Iterator it = mapM93055.keySet().iterator();
                while (it.hasNext()) {
                    C13243jd.this.f98840.post((Runnable) mapM93055.get((InterfaceC13225im) it.next()));
                }
                if (C13243jd.this.f98838 == null) {
                    C13243jd.this.f98838 = new Choreographer.FrameCallback() { // from class: com.ironsource.adqualitysdk.sdk.i.jd.4.2

                        /* JADX INFO: renamed from: ﻛ */
                        private static int f98853 = 0;

                        /* JADX INFO: renamed from: ｋ */
                        private static int f98854 = 1;

                        /* JADX INFO: renamed from: ﾇ */
                        private static char[] f98855 = {'_', 199, 191, 179, 180, 184, 211, 227, 219, 215, 211, 216, '2', 'B', 'B', 'i', 'Z', '\\', 'i', 'g', 'i', 'e', 'c', 'e', 'j', 'h'};

                        /* JADX INFO: renamed from: ﾒ */
                        private static String m93067(String str, boolean z2, int[] iArr) throws UnsupportedEncodingException {
                            String str2;
                            Object bytes = str;
                            if (str != null) {
                                bytes = str.getBytes("ISO-8859-1");
                            }
                            byte[] bArr = (byte[]) bytes;
                            synchronized (C13158g.f98230) {
                                try {
                                    int i3 = iArr[0];
                                    int i4 = iArr[1];
                                    int i5 = iArr[2];
                                    int i6 = iArr[3];
                                    char[] cArr = new char[i4];
                                    System.arraycopy(f98855, i3, cArr, 0, i4);
                                    if (bArr != null) {
                                        char[] cArr2 = new char[i4];
                                        C13158g.f98229 = 0;
                                        char c3 = 0;
                                        while (true) {
                                            int i7 = C13158g.f98229;
                                            if (i7 >= i4) {
                                                break;
                                            }
                                            if (bArr[i7] == 1) {
                                                cArr2[i7] = (char) (((cArr[i7] << 1) + 1) - c3);
                                            } else {
                                                cArr2[i7] = (char) ((cArr[i7] << 1) - c3);
                                            }
                                            c3 = cArr2[i7];
                                            C13158g.f98229 = i7 + 1;
                                        }
                                        cArr = cArr2;
                                    }
                                    if (i6 > 0) {
                                        char[] cArr3 = new char[i4];
                                        System.arraycopy(cArr, 0, cArr3, 0, i4);
                                        int i8 = i4 - i6;
                                        System.arraycopy(cArr3, 0, cArr, i8, i6);
                                        System.arraycopy(cArr3, i6, cArr, 0, i8);
                                    }
                                    if (z2) {
                                        char[] cArr4 = new char[i4];
                                        C13158g.f98229 = 0;
                                        while (true) {
                                            int i9 = C13158g.f98229;
                                            if (i9 >= i4) {
                                                break;
                                            }
                                            cArr4[i9] = cArr[(i4 - i9) - 1];
                                            C13158g.f98229 = i9 + 1;
                                        }
                                        cArr = cArr4;
                                    }
                                    if (i5 > 0) {
                                        C13158g.f98229 = 0;
                                        while (true) {
                                            int i10 = C13158g.f98229;
                                            if (i10 >= i4) {
                                                break;
                                            }
                                            cArr[i10] = (char) (cArr[i10] - iArr[2]);
                                            C13158g.f98229 = i10 + 1;
                                        }
                                    }
                                    str2 = new String(cArr);
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            return str2;
                        }

                        @Override // android.view.Choreographer.FrameCallback
                        public final void doFrame(long j3) {
                            f98853 = (f98854 + 53) % 128;
                            try {
                                C13278t.m93381(this);
                                f98854 = (f98853 + 45) % 128;
                            } catch (Throwable th) {
                                C13270l.m93300(m93067("\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000", true, new int[]{0, 12, InterfaceC13347c3.d.b.f99516g, 3}).intern(), m93067("\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001", false, new int[]{12, 14, 0, 9}).intern(), th, false);
                            }
                        }
                    };
                }
                Choreographer.getInstance().postFrameCallback(C13243jd.this.f98838);
            }
        });
    }

    /* JADX INFO: renamed from: ｋ */
    public static synchronized C13243jd m93059() {
        try {
            if (f98835 == null) {
                f98835 = new C13243jd();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f98835;
    }

    /* JADX INFO: renamed from: ﻐ */
    public final void m93064(InterfaceC13225im interfaceC13225im) {
        C13278t.m93387(new AnonymousClass1(interfaceC13225im));
    }

    /* JADX INFO: renamed from: ﻛ */
    public final void m93065(InterfaceC13225im interfaceC13225im) {
        C13278t.m93387(new AnonymousClass2(interfaceC13225im));
    }

    /* JADX INFO: renamed from: ﾒ */
    public final synchronized void m93066() {
        C13278t.m93387(new AnonymousClass3());
    }
}
