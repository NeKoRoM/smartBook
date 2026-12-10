package com.p346my.tracker.obfuscated;

import android.location.Location;
import com.p346my.tracker.MyTracker;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.my.tracker.obfuscated.s0 */
/* JADX INFO: loaded from: classes.dex */
public final class C18242s0 implements AbstractC18275z.a {

    /* JADX INFO: renamed from: a */
    final a f130085a;

    /* JADX INFO: renamed from: b */
    final r f130086b;

    /* JADX INFO: renamed from: c */
    final k f130087c;

    /* JADX INFO: renamed from: d */
    final m f130088d;

    /* JADX INFO: renamed from: e */
    final n f130089e;

    /* JADX INFO: renamed from: f */
    final q f130090f;

    /* JADX INFO: renamed from: g */
    final l f130091g;

    /* JADX INFO: renamed from: h */
    final List<p> f130092h;

    /* JADX INFO: renamed from: i */
    final ByteArrayOutputStream f130093i;

    /* JADX INFO: renamed from: j */
    final ByteArrayOutputStream f130094j;

    /* JADX INFO: renamed from: k */
    String f130095k;

    /* JADX INFO: renamed from: l */
    byte[] f130096l;

    /* JADX INFO: renamed from: m */
    Map<String, String> f130097m;

    /* JADX INFO: renamed from: n */
    long f130098n;

    /* JADX INFO: renamed from: o */
    long f130099o;

    /* JADX INFO: renamed from: p */
    int f130100p;

    /* JADX INFO: renamed from: com.my.tracker.obfuscated.s0$a */
    /* JADX INFO: loaded from: classes11.dex */
    static final class a extends p {

        /* JADX INFO: renamed from: b */
        final C28377a f130101b;

        /* JADX INFO: renamed from: c */
        String f130102c;

        /* JADX INFO: renamed from: d */
        String f130103d;

        /* JADX INFO: renamed from: e */
        String f130104e;

        /* JADX INFO: renamed from: f */
        String f130105f;

        /* JADX INFO: renamed from: com.my.tracker.obfuscated.s0$a$a, reason: collision with other inner class name */
        static final class C28377a {

            /* JADX INFO: renamed from: a */
            String f130106a;

            /* JADX INFO: renamed from: b */
            long f130107b = -1;

            C28377a() {
            }

            /* JADX INFO: renamed from: a */
            void m119007a(ByteArrayOutputStream byteArrayOutputStream) {
                C18252u0.m119049a(1, this.f130106a, byteArrayOutputStream);
                long j3 = this.f130107b;
                if (j3 != -1) {
                    C18252u0.m119046a(2, j3, (OutputStream) byteArrayOutputStream);
                }
            }
        }

        a() {
            super(21);
            this.f130101b = new C28377a();
        }

        @Override // com.p346my.tracker.obfuscated.C18242s0.p
        /* JADX INFO: renamed from: a */
        void mo119006a(ByteArrayOutputStream byteArrayOutputStream, ByteArrayOutputStream byteArrayOutputStream2) {
            this.f130101b.m119007a(byteArrayOutputStream2);
            if (byteArrayOutputStream2.size() > 0) {
                C18252u0.m119047a(31, byteArrayOutputStream2, byteArrayOutputStream);
            }
            C18252u0.m119049a(1, this.f130102c, byteArrayOutputStream);
            C18252u0.m119049a(2, this.f130103d, byteArrayOutputStream);
            C18252u0.m119049a(3, this.f130104e, byteArrayOutputStream);
            C18252u0.m119049a(4, this.f130105f, byteArrayOutputStream);
        }
    }

    /* JADX INFO: renamed from: com.my.tracker.obfuscated.s0$b */
    /* JADX INFO: loaded from: classes12.dex */
    static final class b extends i {

        /* JADX INFO: renamed from: b */
        final int f130108b;

        /* JADX INFO: renamed from: c */
        final int f130109c;

        /* JADX INFO: renamed from: d */
        final int f130110d;

        /* JADX INFO: renamed from: e */
        final int f130111e;

        /* JADX INFO: renamed from: f */
        final int f130112f;

        /* JADX INFO: renamed from: g */
        final int f130113g;

        /* JADX INFO: renamed from: h */
        final int f130114h;

        /* JADX INFO: renamed from: i */
        final int f130115i;

        /* JADX INFO: renamed from: j */
        final int f130116j;

        /* JADX INFO: renamed from: k */
        final int f130117k;

        /* JADX INFO: renamed from: l */
        final int f130118l;

        /* JADX INFO: renamed from: m */
        final int f130119m;

        b(int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14) {
            super(32);
            this.f130108b = i3;
            this.f130109c = i4;
            this.f130110d = i5;
            this.f130111e = i6;
            this.f130112f = i7;
            this.f130113g = i8;
            this.f130114h = i9;
            this.f130115i = i10;
            this.f130116j = i11;
            this.f130117k = i12;
            this.f130118l = i13;
            this.f130119m = i14;
        }

        @Override // com.p346my.tracker.obfuscated.C18242s0.p
        /* JADX INFO: renamed from: a */
        void mo119006a(ByteArrayOutputStream byteArrayOutputStream, ByteArrayOutputStream byteArrayOutputStream2) {
            i.m119008a(1, this.f130108b, (OutputStream) byteArrayOutputStream);
            i.m119008a(2, this.f130109c, (OutputStream) byteArrayOutputStream);
            i.m119008a(3, this.f130110d, (OutputStream) byteArrayOutputStream);
            i.m119008a(4, this.f130111e, (OutputStream) byteArrayOutputStream);
            i.m119008a(5, this.f130112f, (OutputStream) byteArrayOutputStream);
            i.m119008a(6, this.f130113g, (OutputStream) byteArrayOutputStream);
            i.m119008a(7, this.f130114h, (OutputStream) byteArrayOutputStream);
            i.m119008a(8, this.f130115i, (OutputStream) byteArrayOutputStream);
            i.m119008a(9, this.f130116j, (OutputStream) byteArrayOutputStream);
            i.m119008a(10, this.f130117k, (OutputStream) byteArrayOutputStream);
            i.m119008a(11, this.f130118l, (OutputStream) byteArrayOutputStream);
            i.m119008a(12, this.f130119m, (OutputStream) byteArrayOutputStream);
        }
    }

    /* JADX INFO: renamed from: com.my.tracker.obfuscated.s0$c */
    static final class c extends e {

        /* JADX INFO: renamed from: g */
        final int f130120g;

        /* JADX INFO: renamed from: h */
        final int f130121h;

        /* JADX INFO: renamed from: i */
        final int f130122i;

        /* JADX INFO: renamed from: j */
        final int f130123j;

        /* JADX INFO: renamed from: k */
        final int f130124k;

        c(String str, String str2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
            super(33, str, str2, i7, i8, i9);
            this.f130120g = i3;
            this.f130121h = i4;
            this.f130122i = i5;
            this.f130123j = i6;
            this.f130124k = i10;
        }

        @Override // com.p346my.tracker.obfuscated.C18242s0.e, com.p346my.tracker.obfuscated.C18242s0.p
        /* JADX INFO: renamed from: a */
        void mo119006a(ByteArrayOutputStream byteArrayOutputStream, ByteArrayOutputStream byteArrayOutputStream2) {
            super.mo119006a(byteArrayOutputStream, byteArrayOutputStream2);
            i.m119008a(3, this.f130120g, (OutputStream) byteArrayOutputStream);
            i.m119008a(4, this.f130121h, (OutputStream) byteArrayOutputStream);
            i.m119008a(5, this.f130122i, (OutputStream) byteArrayOutputStream);
            i.m119008a(6, this.f130123j, (OutputStream) byteArrayOutputStream);
            i.m119008a(10, this.f130124k, (OutputStream) byteArrayOutputStream);
        }
    }

    /* JADX INFO: renamed from: com.my.tracker.obfuscated.s0$d */
    /* JADX INFO: loaded from: classes13.dex */
    static final class d extends e {

        /* JADX INFO: renamed from: g */
        final int f130125g;

        /* JADX INFO: renamed from: h */
        final int f130126h;

        /* JADX INFO: renamed from: i */
        final int f130127i;

        /* JADX INFO: renamed from: j */
        final int f130128j;

        /* JADX INFO: renamed from: k */
        final int f130129k;

        d(String str, String str2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
            super(34, str, str2, i7, i8, i9);
            this.f130125g = i3;
            this.f130126h = i4;
            this.f130127i = i5;
            this.f130128j = i6;
            this.f130129k = i10;
        }

        @Override // com.p346my.tracker.obfuscated.C18242s0.e, com.p346my.tracker.obfuscated.C18242s0.p
        /* JADX INFO: renamed from: a */
        void mo119006a(ByteArrayOutputStream byteArrayOutputStream, ByteArrayOutputStream byteArrayOutputStream2) {
            super.mo119006a(byteArrayOutputStream, byteArrayOutputStream2);
            i.m119008a(3, this.f130125g, (OutputStream) byteArrayOutputStream);
            i.m119008a(4, this.f130126h, (OutputStream) byteArrayOutputStream);
            i.m119008a(5, this.f130127i, (OutputStream) byteArrayOutputStream);
            i.m119008a(6, this.f130128j, (OutputStream) byteArrayOutputStream);
            i.m119008a(10, this.f130129k, (OutputStream) byteArrayOutputStream);
        }
    }

    /* JADX INFO: renamed from: com.my.tracker.obfuscated.s0$e */
    /* JADX INFO: loaded from: classes12.dex */
    static abstract class e extends i {

        /* JADX INFO: renamed from: b */
        final String f130130b;

        /* JADX INFO: renamed from: c */
        final String f130131c;

        /* JADX INFO: renamed from: d */
        final int f130132d;

        /* JADX INFO: renamed from: e */
        final int f130133e;

        /* JADX INFO: renamed from: f */
        final int f130134f;

        protected e(int i3, String str, String str2, int i4, int i5, int i6) {
            super(i3);
            this.f130130b = str;
            this.f130131c = str2;
            this.f130132d = i4;
            this.f130133e = i5;
            this.f130134f = i6;
        }

        @Override // com.p346my.tracker.obfuscated.C18242s0.p
        /* JADX INFO: renamed from: a */
        void mo119006a(ByteArrayOutputStream byteArrayOutputStream, ByteArrayOutputStream byteArrayOutputStream2) {
            C18252u0.m119049a(1, this.f130130b, byteArrayOutputStream);
            C18252u0.m119049a(2, this.f130131c, byteArrayOutputStream);
            i.m119008a(7, this.f130132d, (OutputStream) byteArrayOutputStream);
            i.m119008a(8, this.f130133e, (OutputStream) byteArrayOutputStream);
            i.m119008a(9, this.f130134f, (OutputStream) byteArrayOutputStream);
        }
    }

    /* JADX INFO: renamed from: com.my.tracker.obfuscated.s0$f */
    /* JADX INFO: loaded from: classes3.dex */
    static final class f extends e {

        /* JADX INFO: renamed from: g */
        final long f130135g;

        /* JADX INFO: renamed from: h */
        final int f130136h;

        /* JADX INFO: renamed from: i */
        final int f130137i;

        /* JADX INFO: renamed from: j */
        final int f130138j;

        f(String str, String str2, long j3, int i3, int i4, int i5, int i6, int i7, int i8) {
            super(37, str, str2, i6, i7, i8);
            this.f130135g = j3;
            this.f130136h = i3;
            this.f130137i = i4;
            this.f130138j = i5;
        }

        @Override // com.p346my.tracker.obfuscated.C18242s0.e, com.p346my.tracker.obfuscated.C18242s0.p
        /* JADX INFO: renamed from: a */
        void mo119006a(ByteArrayOutputStream byteArrayOutputStream, ByteArrayOutputStream byteArrayOutputStream2) {
            super.mo119006a(byteArrayOutputStream, byteArrayOutputStream2);
            i.m119009a(3, this.f130135g, byteArrayOutputStream);
            i.m119008a(4, this.f130136h, (OutputStream) byteArrayOutputStream);
            i.m119008a(5, this.f130137i, (OutputStream) byteArrayOutputStream);
            i.m119008a(6, this.f130138j, (OutputStream) byteArrayOutputStream);
        }
    }

    /* JADX INFO: renamed from: com.my.tracker.obfuscated.s0$g */
    /* JADX INFO: loaded from: classes11.dex */
    static final class g extends e {

        /* JADX INFO: renamed from: g */
        final int f130139g;

        /* JADX INFO: renamed from: h */
        final int f130140h;

        /* JADX INFO: renamed from: i */
        final int f130141i;

        /* JADX INFO: renamed from: j */
        final int f130142j;

        g(String str, String str2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
            super(36, str, str2, i7, i8, i9);
            this.f130139g = i3;
            this.f130140h = i4;
            this.f130141i = i5;
            this.f130142j = i6;
        }

        @Override // com.p346my.tracker.obfuscated.C18242s0.e, com.p346my.tracker.obfuscated.C18242s0.p
        /* JADX INFO: renamed from: a */
        void mo119006a(ByteArrayOutputStream byteArrayOutputStream, ByteArrayOutputStream byteArrayOutputStream2) {
            super.mo119006a(byteArrayOutputStream, byteArrayOutputStream2);
            i.m119008a(3, this.f130139g, (OutputStream) byteArrayOutputStream);
            i.m119008a(4, this.f130140h, (OutputStream) byteArrayOutputStream);
            i.m119008a(5, this.f130141i, (OutputStream) byteArrayOutputStream);
            i.m119008a(6, this.f130142j, (OutputStream) byteArrayOutputStream);
        }
    }

    /* JADX INFO: renamed from: com.my.tracker.obfuscated.s0$h */
    /* JADX INFO: loaded from: classes12.dex */
    static final class h extends e {

        /* JADX INFO: renamed from: g */
        final int f130143g;

        /* JADX INFO: renamed from: h */
        final int f130144h;

        /* JADX INFO: renamed from: i */
        final int f130145i;

        /* JADX INFO: renamed from: j */
        final int f130146j;

        h(String str, String str2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
            super(35, str, str2, i7, i8, i9);
            this.f130143g = i3;
            this.f130144h = i4;
            this.f130145i = i5;
            this.f130146j = i6;
        }

        @Override // com.p346my.tracker.obfuscated.C18242s0.e, com.p346my.tracker.obfuscated.C18242s0.p
        /* JADX INFO: renamed from: a */
        void mo119006a(ByteArrayOutputStream byteArrayOutputStream, ByteArrayOutputStream byteArrayOutputStream2) {
            super.mo119006a(byteArrayOutputStream, byteArrayOutputStream2);
            i.m119008a(3, this.f130143g, (OutputStream) byteArrayOutputStream);
            i.m119008a(4, this.f130144h, (OutputStream) byteArrayOutputStream);
            i.m119008a(5, this.f130145i, (OutputStream) byteArrayOutputStream);
            i.m119008a(6, this.f130146j, (OutputStream) byteArrayOutputStream);
        }
    }

    /* JADX INFO: renamed from: com.my.tracker.obfuscated.s0$i */
    /* JADX INFO: loaded from: classes9.dex */
    static abstract class i extends p {
        protected i(int i3) {
            super(i3);
        }

        /* JADX INFO: renamed from: a */
        protected static void m119008a(int i3, int i4, OutputStream outputStream) {
            if (C18221o.m118736a(i4)) {
                C18252u0.m119056b(i3, i4, outputStream);
            }
        }

        /* JADX INFO: renamed from: a */
        protected static void m119009a(int i3, long j3, OutputStream outputStream) {
            if (C18221o.m118737a(j3)) {
                C18252u0.m119046a(i3, j3, outputStream);
            }
        }
    }

    /* JADX INFO: renamed from: com.my.tracker.obfuscated.s0$j */
    /* JADX INFO: loaded from: classes7.dex */
    static final class j extends p {

        /* JADX INFO: renamed from: b */
        final String f130147b;

        /* JADX INFO: renamed from: c */
        final String f130148c;

        /* JADX INFO: renamed from: d */
        final int f130149d;

        /* JADX INFO: renamed from: e */
        final int f130150e;

        /* JADX INFO: renamed from: f */
        final int f130151f;

        j(String str, String str2, int i3, int i4, int i5) {
            super(28);
            this.f130147b = str;
            this.f130148c = str2;
            this.f130149d = i3;
            this.f130150e = i4;
            this.f130151f = i5;
        }

        @Override // com.p346my.tracker.obfuscated.C18242s0.p
        /* JADX INFO: renamed from: a */
        void mo119006a(ByteArrayOutputStream byteArrayOutputStream, ByteArrayOutputStream byteArrayOutputStream2) {
            C18252u0.m119049a(1, this.f130148c, byteArrayOutputStream);
            C18252u0.m119049a(2, this.f130147b, byteArrayOutputStream);
            C18252u0.m119056b(3, this.f130149d, byteArrayOutputStream);
            C18252u0.m119056b(5, this.f130150e, byteArrayOutputStream);
            C18252u0.m119056b(6, this.f130151f, byteArrayOutputStream);
        }
    }

    /* JADX INFO: renamed from: com.my.tracker.obfuscated.s0$k */
    /* JADX INFO: loaded from: classes9.dex */
    static final class k extends p {

        /* JADX INFO: renamed from: b */
        final a f130152b;

        /* JADX INFO: renamed from: c */
        int f130153c;

        /* JADX INFO: renamed from: d */
        String f130154d;

        /* JADX INFO: renamed from: e */
        String f130155e;

        /* JADX INFO: renamed from: f */
        String f130156f;

        /* JADX INFO: renamed from: g */
        String f130157g;

        /* JADX INFO: renamed from: h */
        String f130158h;

        /* JADX INFO: renamed from: i */
        String f130159i;

        /* JADX INFO: renamed from: j */
        String f130160j;

        /* JADX INFO: renamed from: k */
        int f130161k;

        /* JADX INFO: renamed from: l */
        int f130162l;

        /* JADX INFO: renamed from: m */
        int f130163m;

        /* JADX INFO: renamed from: n */
        int f130164n;

        /* JADX INFO: renamed from: o */
        float f130165o;

        /* JADX INFO: renamed from: p */
        float f130166p;

        /* JADX INFO: renamed from: q */
        float f130167q;

        /* JADX INFO: renamed from: r */
        String f130168r;

        /* JADX INFO: renamed from: s */
        int f130169s;

        /* JADX INFO: renamed from: t */
        int f130170t;

        /* JADX INFO: renamed from: u */
        long f130171u;

        /* JADX INFO: renamed from: v */
        long f130172v;

        /* JADX INFO: renamed from: w */
        int f130173w;

        /* JADX INFO: renamed from: x */
        int f130174x;

        /* JADX INFO: renamed from: y */
        String f130175y;

        /* JADX INFO: renamed from: com.my.tracker.obfuscated.s0$k$a */
        static final class a {

            /* JADX INFO: renamed from: a */
            String f130176a;

            /* JADX INFO: renamed from: b */
            String f130177b;

            /* JADX INFO: renamed from: d */
            String f130179d;

            /* JADX INFO: renamed from: c */
            int f130178c = -1;

            /* JADX INFO: renamed from: e */
            int f130180e = -1;

            a() {
            }

            /* JADX INFO: renamed from: a */
            void m119010a(ByteArrayOutputStream byteArrayOutputStream) {
                C18252u0.m119049a(1, this.f130176a, byteArrayOutputStream);
                C18252u0.m119049a(2, this.f130177b, byteArrayOutputStream);
                int i3 = this.f130178c;
                if (i3 != -1) {
                    C18252u0.m119056b(3, i3, byteArrayOutputStream);
                }
                C18252u0.m119049a(4, this.f130179d, byteArrayOutputStream);
                int i4 = this.f130180e;
                if (i4 != -1) {
                    C18252u0.m119056b(5, i4, byteArrayOutputStream);
                }
            }
        }

        k() {
            super(23);
            this.f130152b = new a();
            this.f130153c = -1;
            this.f130161k = -1;
            this.f130162l = -1;
            this.f130163m = -1;
            this.f130164n = -1;
            this.f130165o = Float.NaN;
            this.f130166p = Float.NaN;
            this.f130167q = Float.NaN;
            this.f130169s = -1;
            this.f130170t = -1;
            this.f130171u = -1L;
            this.f130172v = -1L;
            this.f130173w = -1;
            this.f130174x = -1;
        }

        @Override // com.p346my.tracker.obfuscated.C18242s0.p
        /* JADX INFO: renamed from: a */
        void mo119006a(ByteArrayOutputStream byteArrayOutputStream, ByteArrayOutputStream byteArrayOutputStream2) {
            this.f130152b.m119010a(byteArrayOutputStream2);
            if (byteArrayOutputStream2.size() > 0) {
                C18252u0.m119047a(31, byteArrayOutputStream2, byteArrayOutputStream);
            }
            int i3 = this.f130153c;
            if (i3 != -1) {
                C18252u0.m119056b(1, i3, byteArrayOutputStream);
            }
            C18252u0.m119049a(2, this.f130154d, byteArrayOutputStream);
            C18252u0.m119049a(3, this.f130155e, byteArrayOutputStream);
            C18252u0.m119049a(4, this.f130156f, byteArrayOutputStream);
            C18252u0.m119049a(5, this.f130157g, byteArrayOutputStream);
            C18252u0.m119049a(6, this.f130158h, byteArrayOutputStream);
            C18252u0.m119049a(7, this.f130159i, byteArrayOutputStream);
            C18252u0.m119049a(8, this.f130160j, byteArrayOutputStream);
            int i4 = this.f130161k;
            if (i4 != -1) {
                C18252u0.m119056b(9, i4, byteArrayOutputStream);
            }
            int i5 = this.f130162l;
            if (i5 > -1) {
                C18252u0.m119056b(10, i5, byteArrayOutputStream);
            }
            int i6 = this.f130163m;
            if (i6 > -1) {
                C18252u0.m119056b(11, i6, byteArrayOutputStream);
            }
            int i7 = this.f130164n;
            if (i7 > -1) {
                C18252u0.m119056b(12, i7, byteArrayOutputStream);
            }
            if (!Float.isNaN(this.f130165o)) {
                C18252u0.m119044a(13, this.f130165o, (OutputStream) byteArrayOutputStream);
            }
            if (!Float.isNaN(this.f130166p)) {
                C18252u0.m119044a(14, this.f130166p, (OutputStream) byteArrayOutputStream);
            }
            if (!Float.isNaN(this.f130167q)) {
                C18252u0.m119044a(15, this.f130167q, (OutputStream) byteArrayOutputStream);
            }
            C18252u0.m119049a(16, this.f130168r, byteArrayOutputStream);
            int i8 = this.f130169s;
            if (i8 > -1) {
                C18252u0.m119056b(17, i8, byteArrayOutputStream);
            }
            int i9 = this.f130170t;
            if (i9 > -1) {
                C18252u0.m119056b(18, i9, byteArrayOutputStream);
            }
            long j3 = this.f130171u;
            if (j3 > -1) {
                C18252u0.m119046a(19, j3, (OutputStream) byteArrayOutputStream);
            }
            long j4 = this.f130172v;
            if (j4 > -1) {
                C18252u0.m119046a(20, j4, (OutputStream) byteArrayOutputStream);
            }
            int i10 = this.f130173w;
            if (i10 != -1) {
                C18252u0.m119056b(23, i10, byteArrayOutputStream);
            }
            int i11 = this.f130174x;
            if (i11 > -1) {
                C18252u0.m119056b(24, i11, byteArrayOutputStream);
            }
            C18252u0.m119049a(25, this.f130175y, byteArrayOutputStream);
        }
    }

    /* JADX INFO: renamed from: com.my.tracker.obfuscated.s0$l */
    static final class l extends p {

        /* JADX INFO: renamed from: b */
        int f130181b;

        /* JADX INFO: renamed from: c */
        double f130182c;

        /* JADX INFO: renamed from: d */
        double f130183d;

        /* JADX INFO: renamed from: e */
        double f130184e;

        /* JADX INFO: renamed from: f */
        double f130185f;

        /* JADX INFO: renamed from: g */
        long f130186g;

        l() {
            super(26);
            this.f130181b = -1;
            this.f130182c = Double.NaN;
            this.f130183d = Double.NaN;
            this.f130184e = Double.NaN;
            this.f130185f = Double.NaN;
            this.f130186g = -1L;
        }

        @Override // com.p346my.tracker.obfuscated.C18242s0.p
        /* JADX INFO: renamed from: a */
        void mo119006a(ByteArrayOutputStream byteArrayOutputStream, ByteArrayOutputStream byteArrayOutputStream2) {
            if (!Double.isNaN(this.f130182c)) {
                C18252u0.m119043a(1, this.f130182c, byteArrayOutputStream);
            }
            if (!Double.isNaN(this.f130183d)) {
                C18252u0.m119043a(2, this.f130183d, byteArrayOutputStream);
            }
            if (!Double.isNaN(this.f130184e)) {
                C18252u0.m119043a(3, this.f130184e, byteArrayOutputStream);
            }
            if (!Double.isNaN(this.f130185f)) {
                C18252u0.m119043a(4, this.f130185f, byteArrayOutputStream);
            }
            long j3 = this.f130186g;
            if (j3 > -1) {
                C18252u0.m119046a(5, j3, (OutputStream) byteArrayOutputStream);
            }
            int i3 = this.f130181b;
            if (i3 != -1) {
                C18252u0.m119056b(6, i3, byteArrayOutputStream);
            }
        }
    }

    /* JADX INFO: renamed from: com.my.tracker.obfuscated.s0$m */
    /* JADX INFO: loaded from: classes11.dex */
    static final class m extends p {

        /* JADX INFO: renamed from: b */
        String f130187b;

        /* JADX INFO: renamed from: c */
        String f130188c;

        /* JADX INFO: renamed from: d */
        String f130189d;

        m() {
            super(24);
        }

        @Override // com.p346my.tracker.obfuscated.C18242s0.p
        /* JADX INFO: renamed from: a */
        void mo119006a(ByteArrayOutputStream byteArrayOutputStream, ByteArrayOutputStream byteArrayOutputStream2) {
            C18252u0.m119049a(1, this.f130187b, byteArrayOutputStream);
            C18252u0.m119049a(2, this.f130188c, byteArrayOutputStream);
            C18252u0.m119049a(3, this.f130189d, byteArrayOutputStream);
        }
    }

    /* JADX INFO: renamed from: com.my.tracker.obfuscated.s0$n */
    /* JADX INFO: loaded from: classes7.dex */
    static final class n extends p {

        /* JADX INFO: renamed from: b */
        int f130190b;

        /* JADX INFO: renamed from: c */
        int f130191c;

        /* JADX INFO: renamed from: d */
        String f130192d;

        /* JADX INFO: renamed from: e */
        String f130193e;

        /* JADX INFO: renamed from: f */
        String f130194f;

        /* JADX INFO: renamed from: g */
        String f130195g;

        /* JADX INFO: renamed from: h */
        String f130196h;

        /* JADX INFO: renamed from: i */
        byte[] f130197i;

        n() {
            super(25);
            this.f130190b = -1;
            this.f130191c = -1;
        }

        @Override // com.p346my.tracker.obfuscated.C18242s0.p
        /* JADX INFO: renamed from: a */
        void mo119006a(ByteArrayOutputStream byteArrayOutputStream, ByteArrayOutputStream byteArrayOutputStream2) {
            int i3 = this.f130190b;
            if (i3 != -1) {
                C18252u0.m119056b(1, i3, byteArrayOutputStream);
            }
            int i4 = this.f130191c;
            if (i4 != -1) {
                C18252u0.m119056b(7, i4, byteArrayOutputStream);
            }
            C18252u0.m119049a(2, this.f130192d, byteArrayOutputStream);
            C18252u0.m119049a(3, this.f130193e, byteArrayOutputStream);
            C18252u0.m119049a(4, this.f130194f, byteArrayOutputStream);
            C18252u0.m119049a(5, this.f130195g, byteArrayOutputStream);
            C18252u0.m119049a(6, this.f130196h, byteArrayOutputStream);
            C18252u0.m119050a(8, this.f130197i, byteArrayOutputStream);
        }
    }

    /* JADX INFO: renamed from: com.my.tracker.obfuscated.s0$o */
    /* JADX INFO: loaded from: classes11.dex */
    static final class o extends p {

        /* JADX INFO: renamed from: b */
        final C18176f.a f130198b;

        o(C18176f.a aVar) {
            super(31);
            this.f130198b = aVar;
        }

        @Override // com.p346my.tracker.obfuscated.C18242s0.p
        /* JADX INFO: renamed from: a */
        void mo119006a(ByteArrayOutputStream byteArrayOutputStream, ByteArrayOutputStream byteArrayOutputStream2) {
            C18252u0.m119049a(1, this.f130198b.f129817a, byteArrayOutputStream);
            C18252u0.m119046a(2, this.f130198b.f129818b, (OutputStream) byteArrayOutputStream);
        }
    }

    /* JADX INFO: renamed from: com.my.tracker.obfuscated.s0$p */
    static abstract class p {

        /* JADX INFO: renamed from: a */
        final int f130199a;

        protected p(int i3) {
            this.f130199a = i3;
        }

        /* JADX INFO: renamed from: a */
        abstract void mo119006a(ByteArrayOutputStream byteArrayOutputStream, ByteArrayOutputStream byteArrayOutputStream2);

        /* JADX INFO: renamed from: a */
        final void m119011a(ByteArrayOutputStream byteArrayOutputStream, ByteArrayOutputStream byteArrayOutputStream2, OutputStream outputStream) {
            mo119006a(byteArrayOutputStream, byteArrayOutputStream2);
            if (byteArrayOutputStream.size() <= 0) {
                return;
            }
            C18252u0.m119047a(this.f130199a, byteArrayOutputStream, outputStream);
        }
    }

    /* JADX INFO: renamed from: com.my.tracker.obfuscated.s0$q */
    /* JADX INFO: loaded from: classes13.dex */
    static final class q extends p {

        /* JADX INFO: renamed from: b */
        int f130200b;

        /* JADX INFO: renamed from: c */
        int f130201c;

        /* JADX INFO: renamed from: d */
        int f130202d;

        /* JADX INFO: renamed from: e */
        int f130203e;

        /* JADX INFO: renamed from: f */
        int f130204f;

        /* JADX INFO: renamed from: g */
        int f130205g;

        /* JADX INFO: renamed from: h */
        int f130206h;

        /* JADX INFO: renamed from: i */
        int f130207i;

        /* JADX INFO: renamed from: j */
        int f130208j;

        /* JADX INFO: renamed from: k */
        int f130209k;

        /* JADX INFO: renamed from: l */
        int f130210l;

        /* JADX INFO: renamed from: m */
        int f130211m;

        /* JADX INFO: renamed from: n */
        int f130212n;

        /* JADX INFO: renamed from: o */
        int f130213o;

        q() {
            super(27);
            this.f130200b = -1;
            this.f130201c = -1;
            this.f130202d = -1;
            this.f130203e = -1;
            this.f130204f = -1;
            this.f130205g = -1;
            this.f130206h = -1;
            this.f130207i = -1;
            this.f130208j = -1;
            this.f130209k = -1;
            this.f130210l = -1;
            this.f130211m = -1;
            this.f130212n = -1;
            this.f130213o = -1;
        }

        @Override // com.p346my.tracker.obfuscated.C18242s0.p
        /* JADX INFO: renamed from: a */
        void mo119006a(ByteArrayOutputStream byteArrayOutputStream, ByteArrayOutputStream byteArrayOutputStream2) {
            int i3 = this.f130200b;
            if (i3 > -1) {
                C18252u0.m119056b(1, i3, byteArrayOutputStream);
            }
            int i4 = this.f130201c;
            if (i4 != -1) {
                C18252u0.m119056b(2, i4, byteArrayOutputStream);
            }
            int i5 = this.f130202d;
            if (i5 != -1) {
                C18252u0.m119056b(3, i5, byteArrayOutputStream);
            }
            int i6 = this.f130203e;
            if (i6 != -1) {
                C18252u0.m119056b(4, i6, byteArrayOutputStream);
            }
            int i7 = this.f130204f;
            if (i7 > -1) {
                C18252u0.m119056b(5, i7, byteArrayOutputStream);
            }
            int i8 = this.f130205g;
            if (i8 > -1) {
                C18252u0.m119056b(6, i8, byteArrayOutputStream);
            }
            int i9 = this.f130206h;
            if (i9 != -1) {
                C18252u0.m119056b(7, i9, byteArrayOutputStream);
            }
            int i10 = this.f130207i;
            if (i10 != -1) {
                C18252u0.m119056b(8, i10, byteArrayOutputStream);
            }
            int i11 = this.f130208j;
            if (i11 != -1) {
                C18252u0.m119056b(9, i11, byteArrayOutputStream);
            }
            int i12 = this.f130209k;
            if (i12 != -1) {
                C18252u0.m119056b(11, i12, byteArrayOutputStream);
            }
            int i13 = this.f130210l;
            if (i13 != -1) {
                C18252u0.m119056b(12, i13, byteArrayOutputStream);
            }
            int i14 = this.f130211m;
            if (i14 != -1) {
                C18252u0.m119056b(13, i14, byteArrayOutputStream);
            }
            int i15 = this.f130212n;
            if (i15 != -1) {
                C18252u0.m119056b(14, i15, byteArrayOutputStream);
            }
            int i16 = this.f130213o;
            if (i16 != -1) {
                C18252u0.m119056b(15, i16, byteArrayOutputStream);
            }
        }
    }

    /* JADX INFO: renamed from: com.my.tracker.obfuscated.s0$r */
    /* JADX INFO: loaded from: classes12.dex */
    static final class r extends p {

        /* JADX INFO: renamed from: b */
        int f130214b;

        /* JADX INFO: renamed from: c */
        int f130215c;

        /* JADX INFO: renamed from: d */
        String[] f130216d;

        /* JADX INFO: renamed from: e */
        String[] f130217e;

        /* JADX INFO: renamed from: f */
        String[] f130218f;

        /* JADX INFO: renamed from: g */
        String[] f130219g;

        /* JADX INFO: renamed from: h */
        String[] f130220h;

        /* JADX INFO: renamed from: i */
        String[] f130221i;

        /* JADX INFO: renamed from: j */
        String[] f130222j;

        r() {
            super(22);
            this.f130214b = -1;
            this.f130215c = -1;
        }

        @Override // com.p346my.tracker.obfuscated.C18242s0.p
        /* JADX INFO: renamed from: a */
        void mo119006a(ByteArrayOutputStream byteArrayOutputStream, ByteArrayOutputStream byteArrayOutputStream2) {
            int i3 = this.f130214b;
            if (i3 != -1) {
                C18252u0.m119056b(1, i3, byteArrayOutputStream);
            }
            int i4 = this.f130215c;
            if (i4 > -1) {
                C18252u0.m119056b(2, i4, byteArrayOutputStream);
            }
            C18252u0.m119051a(3, this.f130216d, byteArrayOutputStream);
            C18252u0.m119051a(4, this.f130217e, byteArrayOutputStream);
            C18252u0.m119051a(5, this.f130218f, byteArrayOutputStream);
            C18252u0.m119051a(6, this.f130219g, byteArrayOutputStream);
            C18252u0.m119051a(7, this.f130220h, byteArrayOutputStream);
            C18252u0.m119051a(8, this.f130221i, byteArrayOutputStream);
            C18252u0.m119051a(9, this.f130222j, byteArrayOutputStream);
        }
    }

    /* JADX INFO: renamed from: com.my.tracker.obfuscated.s0$s */
    /* JADX INFO: loaded from: classes3.dex */
    static final class s extends p {

        /* JADX INFO: renamed from: b */
        final String f130223b;

        /* JADX INFO: renamed from: c */
        final String f130224c;

        /* JADX INFO: renamed from: d */
        final int f130225d;

        s(String str, String str2, int i3) {
            super(29);
            this.f130223b = str;
            this.f130224c = str2;
            this.f130225d = i3;
        }

        @Override // com.p346my.tracker.obfuscated.C18242s0.p
        /* JADX INFO: renamed from: a */
        void mo119006a(ByteArrayOutputStream byteArrayOutputStream, ByteArrayOutputStream byteArrayOutputStream2) {
            C18252u0.m119049a(1, this.f130224c, byteArrayOutputStream);
            C18252u0.m119049a(2, this.f130223b, byteArrayOutputStream);
            C18252u0.m119056b(3, this.f130225d, byteArrayOutputStream);
        }
    }

    private C18242s0(ByteArrayOutputStream byteArrayOutputStream, ByteArrayOutputStream byteArrayOutputStream2) {
        a aVar = new a();
        this.f130085a = aVar;
        r rVar = new r();
        this.f130086b = rVar;
        k kVar = new k();
        this.f130087c = kVar;
        m mVar = new m();
        this.f130088d = mVar;
        n nVar = new n();
        this.f130089e = nVar;
        q qVar = new q();
        this.f130090f = qVar;
        l lVar = new l();
        this.f130091g = lVar;
        this.f130092h = C18196j.m118667a(aVar, rVar, kVar, mVar, nVar, qVar, lVar);
        this.f130098n = -1L;
        this.f130099o = -1L;
        this.f130100p = -1;
        this.f130093i = byteArrayOutputStream;
        this.f130094j = byteArrayOutputStream2;
    }

    /* JADX INFO: renamed from: a */
    public static C18242s0 m118923a(ByteArrayOutputStream byteArrayOutputStream, ByteArrayOutputStream byteArrayOutputStream2) {
        return new C18242s0(byteArrayOutputStream, byteArrayOutputStream2);
    }

    @Override // com.p346my.tracker.obfuscated.AbstractC18275z.a
    /* JADX INFO: renamed from: a */
    public String mo118924a() {
        return "application/octet-stream";
    }

    /* JADX INFO: renamed from: a */
    public void m118925a(float f3) {
        this.f130087c.f130167q = f3;
    }

    /* JADX INFO: renamed from: a */
    public void m118926a(int i3) {
        this.f130090f.f130204f = i3;
    }

    /* JADX INFO: renamed from: a */
    public void m118927a(int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14) {
        this.f130092h.add(new b(i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14));
    }

    /* JADX INFO: renamed from: a */
    public void m118928a(int i3, String str) {
        n nVar = this.f130089e;
        nVar.f130190b = i3;
        nVar.f130192d = str;
    }

    /* JADX INFO: renamed from: a */
    public void m118929a(long j3) {
        this.f130087c.f130172v = j3;
    }

    /* JADX INFO: renamed from: a */
    public void m118930a(Location location, int i3) {
        this.f130091g.f130183d = location.getLongitude();
        this.f130091g.f130182c = location.getLatitude();
        this.f130091g.f130185f = location.getAccuracy();
        this.f130091g.f130184e = location.getSpeed();
        this.f130091g.f130186g = C18272y0.m119106b(location.getTime());
        this.f130091g.f130181b = i3;
    }

    @Override // com.p346my.tracker.obfuscated.AbstractC18275z.a
    /* JADX INFO: renamed from: a */
    public void mo118931a(OutputStream outputStream) throws IOException {
        C18252u0.m119049a(1, MyTracker.VERSION, outputStream);
        C18252u0.m119049a(2, this.f130095k, outputStream);
        long j3 = this.f130098n;
        if (j3 > -1) {
            C18252u0.m119046a(3, j3, outputStream);
        }
        long j4 = this.f130099o;
        if (j4 > -1) {
            C18252u0.m119046a(4, j4, outputStream);
        }
        int i3 = this.f130100p;
        if (i3 > -1) {
            C18252u0.m119056b(5, i3, outputStream);
        }
        byte[] bArr = this.f130096l;
        if (bArr != null) {
            outputStream.write(bArr);
        }
        Map<String, String> map = this.f130097m;
        if (map != null && !map.isEmpty()) {
            String str = this.f130097m.get("android_id");
            if (str != null) {
                m118932a(str);
            }
            String str2 = this.f130097m.get("mac");
            if (str2 != null) {
                m118988k(str2);
            }
            C18172e0.m118558a(43, this.f130097m, this.f130093i, outputStream);
        }
        for (p pVar : this.f130092h) {
            this.f130093i.reset();
            this.f130094j.reset();
            pVar.m119011a(this.f130093i, this.f130094j, outputStream);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m118932a(String str) {
        this.f130087c.f130152b.f130176a = str;
    }

    /* JADX INFO: renamed from: a */
    public void m118933a(String str, int i3) {
        a.C28377a c28377a = this.f130085a.f130101b;
        c28377a.f130106a = str;
        c28377a.f130107b = i3;
    }

    /* JADX INFO: renamed from: a */
    public void m118934a(String str, String str2, int i3) {
        this.f130092h.add(new s(str, str2, i3));
    }

    /* JADX INFO: renamed from: a */
    public void m118935a(String str, String str2, int i3, int i4, int i5) {
        this.f130092h.add(new j(str, str2, i3, i4, i5));
    }

    /* JADX INFO: renamed from: a */
    public void m118936a(String str, String str2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        this.f130092h.add(new g(str, str2, i3, i4, i5, i6, i7, i8, i9));
    }

    /* JADX INFO: renamed from: a */
    public void m118937a(String str, String str2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        this.f130092h.add(new c(str, str2, i3, i4, i5, i6, i7, i8, i9, i10));
    }

    /* JADX INFO: renamed from: a */
    public void m118938a(String str, String str2, long j3, int i3, int i4, int i5, int i6, int i7, int i8) {
        this.f130092h.add(new f(str, str2, j3, i3, i4, i5, i6, i7, i8));
    }

    /* JADX INFO: renamed from: a */
    public void m118939a(String str, boolean z2) {
        k.a aVar = this.f130087c.f130152b;
        aVar.f130177b = str;
        aVar.f130178c = z2 ? 1 : 0;
    }

    /* JADX INFO: renamed from: a */
    public void m118940a(List<C18176f.a> list) {
        Iterator<C18176f.a> it = list.iterator();
        while (it.hasNext()) {
            this.f130092h.add(new o(it.next()));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m118941a(Map<String, String> map) {
        this.f130097m = map;
    }

    /* JADX INFO: renamed from: a */
    public void m118942a(byte[] bArr) {
        this.f130096l = bArr;
    }

    /* JADX INFO: renamed from: a */
    public void m118943a(String[] strArr) {
        this.f130086b.f130220h = strArr;
    }

    /* JADX INFO: renamed from: b */
    public void m118944b() {
        this.f130090f.f130206h = 0;
    }

    /* JADX INFO: renamed from: b */
    public void m118945b(float f3) {
        this.f130087c.f130165o = f3;
    }

    /* JADX INFO: renamed from: b */
    public void m118946b(int i3) {
        this.f130090f.f130205g = i3;
    }

    /* JADX INFO: renamed from: b */
    public void m118947b(long j3) {
        this.f130087c.f130171u = j3;
    }

    /* JADX INFO: renamed from: b */
    public void m118948b(String str) {
        this.f130085a.f130103d = str;
    }

    /* JADX INFO: renamed from: b */
    public void m118949b(String str, String str2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        this.f130092h.add(new h(str, str2, i3, i4, i5, i6, i7, i8, i9));
    }

    /* JADX INFO: renamed from: b */
    public void m118950b(String str, String str2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        this.f130092h.add(new d(str, str2, i3, i4, i5, i6, i7, i8, i9, i10));
    }

    /* JADX INFO: renamed from: b */
    public void m118951b(String str, boolean z2) {
        k.a aVar = this.f130087c.f130152b;
        aVar.f130179d = str;
        aVar.f130180e = z2 ? 1 : 0;
    }

    /* JADX INFO: renamed from: b */
    public void m118952b(byte[] bArr) {
        this.f130089e.f130197i = bArr;
    }

    /* JADX INFO: renamed from: b */
    public void m118953b(String[] strArr) {
        this.f130086b.f130218f = strArr;
    }

    /* JADX INFO: renamed from: c */
    public void m118954c() {
        this.f130090f.f130211m = 0;
    }

    /* JADX INFO: renamed from: c */
    public void m118955c(float f3) {
        this.f130087c.f130166p = f3;
    }

    /* JADX INFO: renamed from: c */
    public void m118956c(int i3) {
        this.f130090f.f130200b = i3;
    }

    /* JADX INFO: renamed from: c */
    public void m118957c(long j3) {
        this.f130098n = j3;
    }

    /* JADX INFO: renamed from: c */
    public void m118958c(String str) {
        this.f130095k = str;
    }

    /* JADX INFO: renamed from: c */
    public void m118959c(String[] strArr) {
        this.f130086b.f130219g = strArr;
    }

    /* JADX INFO: renamed from: d */
    public void m118960d() {
        this.f130090f.f130209k = 0;
    }

    /* JADX INFO: renamed from: d */
    public void m118961d(int i3) {
        this.f130086b.f130215c = i3;
    }

    /* JADX INFO: renamed from: d */
    public void m118962d(long j3) {
        this.f130099o = j3;
    }

    /* JADX INFO: renamed from: d */
    public void m118963d(String str) {
        this.f130085a.f130104e = str;
    }

    /* JADX INFO: renamed from: d */
    public void m118964d(String[] strArr) {
        this.f130086b.f130216d = strArr;
    }

    /* JADX INFO: renamed from: e */
    public void m118965e() {
        this.f130090f.f130210l = 0;
    }

    /* JADX INFO: renamed from: e */
    public void m118966e(int i3) {
        this.f130087c.f130170t = i3;
    }

    /* JADX INFO: renamed from: e */
    public void m118967e(String str) {
        this.f130085a.f130105f = str;
    }

    /* JADX INFO: renamed from: e */
    public void m118968e(String[] strArr) {
        this.f130086b.f130221i = strArr;
    }

    /* JADX INFO: renamed from: f */
    public void m118969f() {
        this.f130090f.f130207i = 0;
    }

    /* JADX INFO: renamed from: f */
    public void m118970f(int i3) {
        this.f130087c.f130169s = i3;
    }

    /* JADX INFO: renamed from: f */
    public void m118971f(String str) {
        this.f130085a.f130102c = str;
    }

    /* JADX INFO: renamed from: f */
    public void m118972f(String[] strArr) {
        this.f130086b.f130222j = strArr;
    }

    /* JADX INFO: renamed from: g */
    public void m118973g() {
        this.f130090f.f130208j = 0;
    }

    /* JADX INFO: renamed from: g */
    public void m118974g(int i3) {
        this.f130089e.f130191c = i3;
    }

    /* JADX INFO: renamed from: g */
    public void m118975g(String str) {
        this.f130087c.f130158h = str;
    }

    /* JADX INFO: renamed from: g */
    public void m118976g(String[] strArr) {
        this.f130086b.f130217e = strArr;
    }

    /* JADX INFO: renamed from: h */
    public void m118977h() {
        this.f130090f.f130212n = 0;
    }

    /* JADX INFO: renamed from: h */
    public void m118978h(int i3) {
        this.f130100p = i3;
    }

    /* JADX INFO: renamed from: h */
    public void m118979h(String str) {
        this.f130087c.f130159i = str;
    }

    /* JADX INFO: renamed from: i */
    public void m118980i() {
        this.f130090f.f130213o = 0;
    }

    /* JADX INFO: renamed from: i */
    public void m118981i(int i3) {
        this.f130087c.f130164n = i3;
    }

    /* JADX INFO: renamed from: i */
    public void m118982i(String str) {
        this.f130087c.f130175y = str;
    }

    /* JADX INFO: renamed from: j */
    public void m118983j() {
        this.f130090f.f130202d = 0;
    }

    /* JADX INFO: renamed from: j */
    public void m118984j(int i3) {
        this.f130086b.f130214b = i3;
    }

    /* JADX INFO: renamed from: j */
    public void m118985j(String str) {
        this.f130087c.f130157g = str;
    }

    /* JADX INFO: renamed from: k */
    public void m118986k() {
        this.f130090f.f130203e = 0;
    }

    /* JADX INFO: renamed from: k */
    public void m118987k(int i3) {
        this.f130087c.f130163m = i3;
    }

    /* JADX INFO: renamed from: k */
    public void m118988k(String str) {
        this.f130087c.f130168r = str;
    }

    /* JADX INFO: renamed from: l */
    public void m118989l() {
        this.f130090f.f130201c = 0;
    }

    /* JADX INFO: renamed from: l */
    public void m118990l(int i3) {
        this.f130087c.f130153c = i3;
    }

    /* JADX INFO: renamed from: l */
    public void m118991l(String str) {
        this.f130087c.f130160j = str;
    }

    /* JADX INFO: renamed from: m */
    public void m118992m(int i3) {
        if (i3 == 1) {
            this.f130087c.f130161k = i3;
        }
    }

    /* JADX INFO: renamed from: m */
    public void m118993m(String str) {
        this.f130088d.f130187b = str;
    }

    /* JADX INFO: renamed from: n */
    public void m118994n(int i3) {
        this.f130087c.f130173w = i3;
    }

    /* JADX INFO: renamed from: n */
    public void m118995n(String str) {
        this.f130088d.f130188c = str;
    }

    /* JADX INFO: renamed from: o */
    public void m118996o(int i3) {
        this.f130087c.f130174x = i3;
    }

    /* JADX INFO: renamed from: o */
    public void m118997o(String str) {
        this.f130088d.f130189d = str;
    }

    /* JADX INFO: renamed from: p */
    public void m118998p(int i3) {
        this.f130087c.f130162l = i3;
    }

    /* JADX INFO: renamed from: p */
    public void m118999p(String str) {
        this.f130087c.f130155e = str;
    }

    /* JADX INFO: renamed from: q */
    public void m119000q(String str) {
        this.f130087c.f130154d = str;
    }

    /* JADX INFO: renamed from: r */
    public void m119001r(String str) {
        this.f130089e.f130194f = str;
    }

    /* JADX INFO: renamed from: s */
    public void m119002s(String str) {
        this.f130089e.f130195g = str;
    }

    /* JADX INFO: renamed from: t */
    public void m119003t(String str) {
        this.f130089e.f130193e = str;
    }

    /* JADX INFO: renamed from: u */
    public void m119004u(String str) {
        this.f130089e.f130196h = str;
    }

    /* JADX INFO: renamed from: v */
    public void m119005v(String str) {
        this.f130087c.f130156f = str;
    }
}
