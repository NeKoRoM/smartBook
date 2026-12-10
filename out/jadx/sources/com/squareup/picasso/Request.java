package com.squareup.picasso;

import android.graphics.Bitmap;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes12.dex */
public final class Request {

    /* JADX INFO: renamed from: u */
    private static final long f131080u = TimeUnit.SECONDS.toNanos(5);

    /* JADX INFO: renamed from: a */
    int f131081a;

    /* JADX INFO: renamed from: b */
    long f131082b;

    /* JADX INFO: renamed from: c */
    int f131083c;

    /* JADX INFO: renamed from: d */
    public final Uri f131084d;

    /* JADX INFO: renamed from: e */
    public final int f131085e;

    /* JADX INFO: renamed from: f */
    public final String f131086f;

    /* JADX INFO: renamed from: g */
    public final List f131087g;

    /* JADX INFO: renamed from: h */
    public final int f131088h;

    /* JADX INFO: renamed from: i */
    public final int f131089i;

    /* JADX INFO: renamed from: j */
    public final boolean f131090j;

    /* JADX INFO: renamed from: k */
    public final int f131091k;

    /* JADX INFO: renamed from: l */
    public final boolean f131092l;

    /* JADX INFO: renamed from: m */
    public final boolean f131093m;

    /* JADX INFO: renamed from: n */
    public final float f131094n;

    /* JADX INFO: renamed from: o */
    public final float f131095o;

    /* JADX INFO: renamed from: p */
    public final float f131096p;

    /* JADX INFO: renamed from: q */
    public final boolean f131097q;

    /* JADX INFO: renamed from: r */
    public final boolean f131098r;

    /* JADX INFO: renamed from: s */
    public final Bitmap.Config f131099s;

    /* JADX INFO: renamed from: t */
    public final Picasso.Priority f131100t;

    /* JADX INFO: loaded from: classes14.dex */
    public static final class Builder {

        /* JADX INFO: renamed from: a */
        private Uri f131101a;

        /* JADX INFO: renamed from: b */
        private int f131102b;

        /* JADX INFO: renamed from: c */
        private String f131103c;

        /* JADX INFO: renamed from: d */
        private int f131104d;

        /* JADX INFO: renamed from: e */
        private int f131105e;

        /* JADX INFO: renamed from: f */
        private boolean f131106f;

        /* JADX INFO: renamed from: g */
        private int f131107g;

        /* JADX INFO: renamed from: h */
        private boolean f131108h;

        /* JADX INFO: renamed from: i */
        private boolean f131109i;

        /* JADX INFO: renamed from: j */
        private float f131110j;

        /* JADX INFO: renamed from: k */
        private float f131111k;

        /* JADX INFO: renamed from: l */
        private float f131112l;

        /* JADX INFO: renamed from: m */
        private boolean f131113m;

        /* JADX INFO: renamed from: n */
        private boolean f131114n;

        /* JADX INFO: renamed from: o */
        private List f131115o;

        /* JADX INFO: renamed from: p */
        private Bitmap.Config f131116p;

        /* JADX INFO: renamed from: q */
        private Picasso.Priority f131117q;

        Builder(Uri uri, int i3, Bitmap.Config config) {
            this.f131101a = uri;
            this.f131102b = i3;
            this.f131116p = config;
        }

        /* JADX INFO: renamed from: a */
        public Request m119625a() {
            boolean z2 = this.f131108h;
            if (z2 && this.f131106f) {
                throw new IllegalStateException("Center crop and center inside can not be used together.");
            }
            if (this.f131106f && this.f131104d == 0 && this.f131105e == 0) {
                throw new IllegalStateException("Center crop requires calling resize with positive width and height.");
            }
            if (z2 && this.f131104d == 0 && this.f131105e == 0) {
                throw new IllegalStateException("Center inside requires calling resize with positive width and height.");
            }
            if (this.f131117q == null) {
                this.f131117q = Picasso.Priority.NORMAL;
            }
            return new Request(this.f131101a, this.f131102b, this.f131103c, this.f131115o, this.f131104d, this.f131105e, this.f131106f, this.f131108h, this.f131107g, this.f131109i, this.f131110j, this.f131111k, this.f131112l, this.f131113m, this.f131114n, this.f131116p, this.f131117q);
        }

        /* JADX INFO: renamed from: b */
        boolean m119626b() {
            return (this.f131101a == null && this.f131102b == 0) ? false : true;
        }

        /* JADX INFO: renamed from: c */
        boolean m119627c() {
            return (this.f131104d == 0 && this.f131105e == 0) ? false : true;
        }

        /* JADX INFO: renamed from: d */
        public Builder m119628d(int i3, int i4) {
            if (i3 < 0) {
                throw new IllegalArgumentException("Width must be positive number or 0.");
            }
            if (i4 < 0) {
                throw new IllegalArgumentException("Height must be positive number or 0.");
            }
            if (i4 == 0 && i3 == 0) {
                throw new IllegalArgumentException("At least one dimension has to be positive number.");
            }
            this.f131104d = i3;
            this.f131105e = i4;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public Builder m119629e(Transformation transformation) {
            if (transformation == null) {
                throw new IllegalArgumentException("Transformation must not be null.");
            }
            if (transformation.key() == null) {
                throw new IllegalArgumentException("Transformation key must not be null.");
            }
            if (this.f131115o == null) {
                this.f131115o = new ArrayList(2);
            }
            this.f131115o.add(transformation);
            return this;
        }
    }

    private Request(Uri uri, int i3, String str, List list, int i4, int i5, boolean z2, boolean z3, int i6, boolean z4, float f3, float f4, float f5, boolean z5, boolean z6, Bitmap.Config config, Picasso.Priority priority) {
        this.f131084d = uri;
        this.f131085e = i3;
        this.f131086f = str;
        if (list == null) {
            this.f131087g = null;
        } else {
            this.f131087g = Collections.unmodifiableList(list);
        }
        this.f131088h = i4;
        this.f131089i = i5;
        this.f131090j = z2;
        this.f131092l = z3;
        this.f131091k = i6;
        this.f131093m = z4;
        this.f131094n = f3;
        this.f131095o = f4;
        this.f131096p = f5;
        this.f131097q = z5;
        this.f131098r = z6;
        this.f131099s = config;
        this.f131100t = priority;
    }

    /* JADX INFO: renamed from: a */
    String m119618a() {
        Uri uri = this.f131084d;
        return uri != null ? String.valueOf(uri.getPath()) : Integer.toHexString(this.f131085e);
    }

    /* JADX INFO: renamed from: b */
    boolean m119619b() {
        return this.f131087g != null;
    }

    /* JADX INFO: renamed from: c */
    public boolean m119620c() {
        return (this.f131088h == 0 && this.f131089i == 0) ? false : true;
    }

    /* JADX INFO: renamed from: d */
    String m119621d() {
        long jNanoTime = System.nanoTime() - this.f131082b;
        if (jNanoTime > f131080u) {
            return m119624g() + '+' + TimeUnit.NANOSECONDS.toSeconds(jNanoTime) + 's';
        }
        return m119624g() + '+' + TimeUnit.NANOSECONDS.toMillis(jNanoTime) + "ms";
    }

    /* JADX INFO: renamed from: e */
    boolean m119622e() {
        return m119620c() || this.f131094n != 0.0f;
    }

    /* JADX INFO: renamed from: f */
    boolean m119623f() {
        return m119622e() || m119619b();
    }

    /* JADX INFO: renamed from: g */
    String m119624g() {
        return "[R" + this.f131081a + ']';
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Request{");
        int i3 = this.f131085e;
        if (i3 > 0) {
            sb.append(i3);
        } else {
            sb.append(this.f131084d);
        }
        List list = this.f131087g;
        if (list != null && !list.isEmpty()) {
            for (Transformation transformation : this.f131087g) {
                sb.append(' ');
                sb.append(transformation.key());
            }
        }
        if (this.f131086f != null) {
            sb.append(" stableKey(");
            sb.append(this.f131086f);
            sb.append(')');
        }
        if (this.f131088h > 0) {
            sb.append(" resize(");
            sb.append(this.f131088h);
            sb.append(',');
            sb.append(this.f131089i);
            sb.append(')');
        }
        if (this.f131090j) {
            sb.append(" centerCrop");
        }
        if (this.f131092l) {
            sb.append(" centerInside");
        }
        if (this.f131094n != 0.0f) {
            sb.append(" rotation(");
            sb.append(this.f131094n);
            if (this.f131097q) {
                sb.append(" @ ");
                sb.append(this.f131095o);
                sb.append(',');
                sb.append(this.f131096p);
            }
            sb.append(')');
        }
        if (this.f131098r) {
            sb.append(" purgeable");
        }
        if (this.f131099s != null) {
            sb.append(' ');
            sb.append(this.f131099s);
        }
        sb.append('}');
        return sb.toString();
    }
}
