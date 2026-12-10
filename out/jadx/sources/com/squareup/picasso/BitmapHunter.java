package com.squareup.picasso;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.net.NetworkInfo;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;
import okio.BufferedSource;
import okio.Okio;
import okio.Source;

/* JADX INFO: loaded from: classes10.dex */
class BitmapHunter implements Runnable {

    /* JADX INFO: renamed from: v */
    private static final Object f130926v = new Object();

    /* JADX INFO: renamed from: w */
    private static final ThreadLocal f130927w = new ThreadLocal<StringBuilder>() { // from class: com.squareup.picasso.BitmapHunter.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public StringBuilder initialValue() {
            return new StringBuilder("Picasso-");
        }
    };

    /* JADX INFO: renamed from: x */
    private static final AtomicInteger f130928x = new AtomicInteger();

    /* JADX INFO: renamed from: y */
    private static final RequestHandler f130929y = new RequestHandler() { // from class: com.squareup.picasso.BitmapHunter.2
        @Override // com.squareup.picasso.RequestHandler
        /* JADX INFO: renamed from: c */
        public boolean mo119512c(Request request) {
            return true;
        }

        @Override // com.squareup.picasso.RequestHandler
        /* JADX INFO: renamed from: f */
        public RequestHandler.Result mo119513f(Request request, int i3) {
            throw new IllegalStateException("Unrecognized type of request: " + request);
        }
    };

    /* JADX INFO: renamed from: b */
    final int f130930b = f130928x.incrementAndGet();

    /* JADX INFO: renamed from: c */
    final Picasso f130931c;

    /* JADX INFO: renamed from: d */
    final Dispatcher f130932d;

    /* JADX INFO: renamed from: f */
    final Cache f130933f;

    /* JADX INFO: renamed from: g */
    final Stats f130934g;

    /* JADX INFO: renamed from: h */
    final String f130935h;

    /* JADX INFO: renamed from: i */
    final Request f130936i;

    /* JADX INFO: renamed from: j */
    final int f130937j;

    /* JADX INFO: renamed from: k */
    int f130938k;

    /* JADX INFO: renamed from: l */
    final RequestHandler f130939l;

    /* JADX INFO: renamed from: m */
    Action f130940m;

    /* JADX INFO: renamed from: n */
    List f130941n;

    /* JADX INFO: renamed from: o */
    Bitmap f130942o;

    /* JADX INFO: renamed from: p */
    Future f130943p;

    /* JADX INFO: renamed from: q */
    Picasso.LoadedFrom f130944q;

    /* JADX INFO: renamed from: r */
    Exception f130945r;

    /* JADX INFO: renamed from: s */
    int f130946s;

    /* JADX INFO: renamed from: t */
    int f130947t;

    /* JADX INFO: renamed from: u */
    Picasso.Priority f130948u;

    BitmapHunter(Picasso picasso, Dispatcher dispatcher, Cache cache, Stats stats, Action action, RequestHandler requestHandler) {
        this.f130931c = picasso;
        this.f130932d = dispatcher;
        this.f130933f = cache;
        this.f130934g = stats;
        this.f130940m = action;
        this.f130935h = action.m119501d();
        this.f130936i = action.m119506i();
        this.f130948u = action.m119505h();
        this.f130937j = action.m119502e();
        this.f130938k = action.m119503f();
        this.f130939l = requestHandler;
        this.f130947t = requestHandler.mo119588e();
    }

    /* JADX INFO: renamed from: a */
    static Bitmap m119514a(List list, Bitmap bitmap) {
        int size = list.size();
        int i3 = 0;
        while (i3 < size) {
            final Transformation transformation = (Transformation) list.get(i3);
            try {
                Bitmap bitmapTransform = transformation.transform(bitmap);
                if (bitmapTransform == null) {
                    final StringBuilder sb = new StringBuilder();
                    sb.append("Transformation ");
                    sb.append(transformation.key());
                    sb.append(" returned null after ");
                    sb.append(i3);
                    sb.append(" previous transformation(s).\n\nTransformation list:\n");
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        sb.append(((Transformation) it.next()).key());
                        sb.append('\n');
                    }
                    Picasso.f131019p.post(new Runnable() { // from class: com.squareup.picasso.BitmapHunter.4
                        @Override // java.lang.Runnable
                        public void run() {
                            throw new NullPointerException(sb.toString());
                        }
                    });
                    return null;
                }
                if (bitmapTransform == bitmap && bitmap.isRecycled()) {
                    Picasso.f131019p.post(new Runnable() { // from class: com.squareup.picasso.BitmapHunter.5
                        @Override // java.lang.Runnable
                        public void run() {
                            throw new IllegalStateException("Transformation " + transformation.key() + " returned input Bitmap but recycled it.");
                        }
                    });
                    return null;
                }
                if (bitmapTransform != bitmap && !bitmap.isRecycled()) {
                    Picasso.f131019p.post(new Runnable() { // from class: com.squareup.picasso.BitmapHunter.6
                        @Override // java.lang.Runnable
                        public void run() {
                            throw new IllegalStateException("Transformation " + transformation.key() + " mutated input Bitmap but failed to recycle the original.");
                        }
                    });
                    return null;
                }
                i3++;
                bitmap = bitmapTransform;
            } catch (RuntimeException e3) {
                Picasso.f131019p.post(new Runnable() { // from class: com.squareup.picasso.BitmapHunter.3
                    @Override // java.lang.Runnable
                    public void run() {
                        throw new RuntimeException("Transformation " + transformation.key() + " crashed with exception.", e3);
                    }
                });
                return null;
            }
        }
        return bitmap;
    }

    /* JADX INFO: renamed from: d */
    private Picasso.Priority m119515d() {
        Picasso.Priority priorityM119505h = Picasso.Priority.LOW;
        List list = this.f130941n;
        boolean z2 = (list == null || list.isEmpty()) ? false : true;
        Action action = this.f130940m;
        if (action == null && !z2) {
            return priorityM119505h;
        }
        if (action != null) {
            priorityM119505h = action.m119505h();
        }
        if (z2) {
            int size = this.f130941n.size();
            for (int i3 = 0; i3 < size; i3++) {
                Picasso.Priority priorityM119505h2 = ((Action) this.f130941n.get(i3)).m119505h();
                if (priorityM119505h2.ordinal() > priorityM119505h.ordinal()) {
                    priorityM119505h = priorityM119505h2;
                }
            }
        }
        return priorityM119505h;
    }

    /* JADX INFO: renamed from: e */
    static Bitmap m119516e(Source source, Request request) throws IOException {
        BufferedSource bufferedSourceBuffer = Okio.buffer(source);
        boolean zM119681r = Utils.m119681r(bufferedSourceBuffer);
        boolean z2 = request.f131098r;
        BitmapFactory.Options optionsM119643d = RequestHandler.m119643d(request);
        boolean zM119644g = RequestHandler.m119644g(optionsM119643d);
        if (zM119681r) {
            byte[] byteArray = bufferedSourceBuffer.readByteArray();
            if (zM119644g) {
                BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length, optionsM119643d);
                RequestHandler.m119642b(request.f131088h, request.f131089i, optionsM119643d, request);
            }
            return BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length, optionsM119643d);
        }
        InputStream inputStream = bufferedSourceBuffer.inputStream();
        if (zM119644g) {
            MarkableInputStream markableInputStream = new MarkableInputStream(inputStream);
            markableInputStream.m119577a(false);
            long jM119579c = markableInputStream.m119579c(1024);
            BitmapFactory.decodeStream(markableInputStream, null, optionsM119643d);
            RequestHandler.m119642b(request.f131088h, request.f131089i, optionsM119643d, request);
            markableInputStream.m119578b(jM119579c);
            markableInputStream.m119577a(true);
            inputStream = markableInputStream;
        }
        Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStream, null, optionsM119643d);
        if (bitmapDecodeStream != null) {
            return bitmapDecodeStream;
        }
        throw new IOException("Failed to decode stream.");
    }

    /* JADX INFO: renamed from: g */
    static BitmapHunter m119517g(Picasso picasso, Dispatcher dispatcher, Cache cache, Stats stats, Action action) {
        Request requestM119506i = action.m119506i();
        List listM119599i = picasso.m119599i();
        int size = listM119599i.size();
        for (int i3 = 0; i3 < size; i3++) {
            RequestHandler requestHandler = (RequestHandler) listM119599i.get(i3);
            if (requestHandler.mo119512c(requestM119506i)) {
                return new BitmapHunter(picasso, dispatcher, cache, stats, action, requestHandler);
            }
        }
        return new BitmapHunter(picasso, dispatcher, cache, stats, action, f130929y);
    }

    /* JADX INFO: renamed from: l */
    static int m119518l(int i3) {
        switch (i3) {
            case 3:
            case 4:
                return 180;
            case 5:
            case 6:
                return 90;
            case 7:
            case 8:
                return 270;
            default:
                return 0;
        }
    }

    /* JADX INFO: renamed from: m */
    static int m119519m(int i3) {
        return (i3 == 2 || i3 == 7 || i3 == 4 || i3 == 5) ? -1 : 1;
    }

    /* JADX INFO: renamed from: v */
    private static boolean m119520v(boolean z2, int i3, int i4, int i5, int i6) {
        return !z2 || (i5 != 0 && i3 > i5) || (i6 != 0 && i4 > i6);
    }

    /* JADX WARN: Code duplicated, block: B:94:0x0266  */
    /* JADX WARN: Code duplicated, block: B:95:0x026a  */
    /* JADX INFO: renamed from: y */
    static Bitmap m119521y(Request request, Bitmap bitmap, int i3) {
        Matrix matrix;
        int i4;
        int i5;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        int i6;
        int i7;
        float f11;
        float f12;
        float f13;
        int i8;
        int i9;
        float f14;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        Bitmap bitmapCreateBitmap;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        boolean z2 = request.f131093m;
        Matrix matrix2 = new Matrix();
        if (request.m119622e() || i3 != 0) {
            int iFloor = request.f131088h;
            int iFloor2 = request.f131089i;
            float f15 = request.f131094n;
            if (f15 != 0.0f) {
                double d3 = f15;
                double dCos = Math.cos(Math.toRadians(d3));
                double dSin = Math.sin(Math.toRadians(d3));
                if (request.f131097q) {
                    matrix2.setRotate(f15, request.f131095o, request.f131096p);
                    float f16 = request.f131095o;
                    double d4 = 1.0d - dCos;
                    float f17 = request.f131096p;
                    double d5 = (((double) f16) * d4) + (((double) f17) * dSin);
                    double d6 = (((double) f17) * d4) - (((double) f16) * dSin);
                    int i18 = request.f131088h;
                    double d7 = (((double) i18) * dCos) + d5;
                    double d8 = (((double) i18) * dSin) + d6;
                    int i19 = request.f131089i;
                    double d9 = (d5 + (((double) i18) * dCos)) - (((double) i19) * dSin);
                    double d10 = (((double) i18) * dSin) + d6 + (((double) i19) * dCos);
                    double d11 = d5 - (((double) i19) * dSin);
                    double d12 = (((double) i19) * dCos) + d6;
                    double dMax = Math.max(d11, Math.max(d9, Math.max(d5, d7)));
                    double dMin = Math.min(d11, Math.min(d9, Math.min(d5, d7)));
                    double dMax2 = Math.max(d12, Math.max(d10, Math.max(d6, d8)));
                    double dMin2 = Math.min(d12, Math.min(d10, Math.min(d6, d8)));
                    iFloor = (int) Math.floor(dMax - dMin);
                    iFloor2 = (int) Math.floor(dMax2 - dMin2);
                    matrix = matrix2;
                } else {
                    matrix = matrix2;
                    matrix.setRotate(f15);
                    int i20 = request.f131088h;
                    double d13 = ((double) i20) * dCos;
                    double d14 = ((double) i20) * dSin;
                    int i21 = request.f131089i;
                    double d15 = (((double) i20) * dCos) - (((double) i21) * dSin);
                    double d16 = (((double) i20) * dSin) + (((double) i21) * dCos);
                    double d17 = -(((double) i21) * dSin);
                    double d18 = ((double) i21) * dCos;
                    double dMax3 = Math.max(d17, Math.max(d15, Math.max(0.0d, d13)));
                    double dMin3 = Math.min(d17, Math.min(d15, Math.min(0.0d, d13)));
                    double dMax4 = Math.max(d18, Math.max(d16, Math.max(0.0d, d14)));
                    double dMin4 = Math.min(d18, Math.min(d16, Math.min(0.0d, d14)));
                    int iFloor3 = (int) Math.floor(dMax3 - dMin3);
                    iFloor2 = (int) Math.floor(dMax4 - dMin4);
                    iFloor = iFloor3;
                }
            } else {
                matrix = matrix2;
            }
            if (i3 != 0) {
                int iM119518l = m119518l(i3);
                int iM119519m = m119519m(i3);
                if (iM119518l != 0) {
                    matrix.preRotate(iM119518l);
                    if (iM119518l == 90 || iM119518l == 270) {
                        int i22 = iFloor2;
                        iFloor2 = iFloor;
                        iFloor = i22;
                    }
                }
                if (iM119519m != 1) {
                    matrix.postScale(iM119519m, 1.0f);
                }
            }
            if (request.f131090j) {
                if (iFloor != 0) {
                    i6 = width;
                    f11 = iFloor / i6;
                    i7 = height;
                } else {
                    i6 = width;
                    i7 = height;
                    f11 = iFloor2 / i7;
                }
                if (iFloor2 != 0) {
                    f12 = iFloor2;
                    f13 = i7;
                } else {
                    f12 = iFloor;
                    f13 = i6;
                }
                float f18 = f12 / f13;
                if (f11 > f18) {
                    int iCeil = (int) Math.ceil(i7 * (f18 / f11));
                    int i23 = request.f131091k;
                    if ((i23 & 48) == 48) {
                        i17 = 0;
                    } else {
                        i17 = (i23 & 80) == 80 ? i7 - iCeil : (i7 - iCeil) / 2;
                    }
                    f14 = iFloor2 / iCeil;
                    i9 = iCeil;
                    i11 = 0;
                    i10 = i17;
                    i8 = i6;
                } else if (f11 < f18) {
                    int iCeil2 = (int) Math.ceil(i6 * (f11 / f18));
                    int i24 = request.f131091k;
                    if ((i24 & 3) == 3) {
                        i12 = 0;
                    } else {
                        i12 = (i24 & 5) == 5 ? i6 - iCeil2 : (i6 - iCeil2) / 2;
                    }
                    i11 = i12;
                    i8 = iCeil2;
                    i9 = i7;
                    f11 = iFloor / iCeil2;
                    f14 = f18;
                    i10 = 0;
                } else {
                    i8 = i6;
                    i9 = i7;
                    f11 = f18;
                    f14 = f11;
                    i10 = 0;
                    i11 = 0;
                }
                if (m119520v(z2, i6, i7, iFloor, iFloor2)) {
                    matrix.preScale(f11, f14);
                }
                i13 = i10;
                i14 = i9;
                i15 = i11;
                i16 = i8;
            } else {
                i4 = height;
                i5 = width;
                if (request.f131092l) {
                    if (iFloor != 0) {
                        f7 = iFloor;
                        f8 = i5;
                    } else {
                        f7 = iFloor2;
                        f8 = i4;
                    }
                    float f19 = f7 / f8;
                    if (iFloor2 != 0) {
                        f9 = iFloor2;
                        f10 = i4;
                    } else {
                        f9 = iFloor;
                        f10 = i5;
                    }
                    float f20 = f9 / f10;
                    if (f19 >= f20) {
                        f19 = f20;
                    }
                    if (m119520v(z2, i5, i4, iFloor, iFloor2)) {
                        matrix.preScale(f19, f19);
                    }
                } else if ((iFloor != 0 || iFloor2 != 0) && (iFloor != i5 || iFloor2 != i4)) {
                    if (iFloor != 0) {
                        f3 = iFloor;
                        f4 = i5;
                    } else {
                        f3 = iFloor2;
                        f4 = i4;
                    }
                    float f21 = f3 / f4;
                    if (iFloor2 != 0) {
                        f5 = iFloor2;
                        f6 = i4;
                    } else {
                        f5 = iFloor;
                        f6 = i5;
                    }
                    float f22 = f5 / f6;
                    if (m119520v(z2, i5, i4, iFloor, iFloor2)) {
                        matrix.preScale(f21, f22);
                    }
                }
            }
            bitmapCreateBitmap = Bitmap.createBitmap(bitmap, i15, i13, i16, i14, matrix, true);
            if (bitmapCreateBitmap != bitmap) {
                return bitmap;
            }
            bitmap.recycle();
            return bitmapCreateBitmap;
        }
        i5 = width;
        i4 = height;
        matrix = matrix2;
        i16 = i5;
        i14 = i4;
        i15 = 0;
        i13 = 0;
        bitmapCreateBitmap = Bitmap.createBitmap(bitmap, i15, i13, i16, i14, matrix, true);
        if (bitmapCreateBitmap != bitmap) {
            return bitmap;
        }
        bitmap.recycle();
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: z */
    static void m119522z(Request request) {
        String strM119618a = request.m119618a();
        StringBuilder sb = (StringBuilder) f130927w.get();
        sb.ensureCapacity(strM119618a.length() + 8);
        sb.replace(8, sb.length(), strM119618a);
        Thread.currentThread().setName(sb.toString());
    }

    /* JADX INFO: renamed from: b */
    void m119523b(Action action) {
        boolean z2 = this.f130931c.f131034n;
        Request request = action.f130910b;
        if (this.f130940m == null) {
            this.f130940m = action;
            if (z2) {
                List list = this.f130941n;
                if (list == null || list.isEmpty()) {
                    Utils.m119683t("Hunter", "joined", request.m119621d(), "to empty hunter");
                    return;
                } else {
                    Utils.m119683t("Hunter", "joined", request.m119621d(), Utils.m119674k(this, "to "));
                    return;
                }
            }
            return;
        }
        if (this.f130941n == null) {
            this.f130941n = new ArrayList(3);
        }
        this.f130941n.add(action);
        if (z2) {
            Utils.m119683t("Hunter", "joined", request.m119621d(), Utils.m119674k(this, "to "));
        }
        Picasso.Priority priorityM119505h = action.m119505h();
        if (priorityM119505h.ordinal() > this.f130948u.ordinal()) {
            this.f130948u = priorityM119505h;
        }
    }

    /* JADX INFO: renamed from: c */
    boolean m119524c() {
        Future future;
        if (this.f130940m != null) {
            return false;
        }
        List list = this.f130941n;
        return (list == null || list.isEmpty()) && (future = this.f130943p) != null && future.cancel(false);
    }

    /* JADX INFO: renamed from: f */
    void m119525f(Action action) {
        boolean zRemove;
        if (this.f130940m == action) {
            this.f130940m = null;
            zRemove = true;
        } else {
            List list = this.f130941n;
            zRemove = list != null ? list.remove(action) : false;
        }
        if (zRemove && action.m119505h() == this.f130948u) {
            this.f130948u = m119515d();
        }
        if (this.f130931c.f131034n) {
            Utils.m119683t("Hunter", "removed", action.f130910b.m119621d(), Utils.m119674k(this, "from "));
        }
    }

    /* JADX INFO: renamed from: h */
    Action m119526h() {
        return this.f130940m;
    }

    /* JADX INFO: renamed from: i */
    List m119527i() {
        return this.f130941n;
    }

    /* JADX INFO: renamed from: j */
    Request m119528j() {
        return this.f130936i;
    }

    /* JADX INFO: renamed from: k */
    Exception m119529k() {
        return this.f130945r;
    }

    /* JADX INFO: renamed from: n */
    String m119530n() {
        return this.f130935h;
    }

    /* JADX INFO: renamed from: o */
    Picasso.LoadedFrom m119531o() {
        return this.f130944q;
    }

    /* JADX INFO: renamed from: p */
    int m119532p() {
        return this.f130937j;
    }

    /* JADX INFO: renamed from: q */
    Picasso m119533q() {
        return this.f130931c;
    }

    /* JADX INFO: renamed from: r */
    Picasso.Priority m119534r() {
        return this.f130948u;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            try {
                try {
                    try {
                        m119522z(this.f130936i);
                        if (this.f130931c.f131034n) {
                            Utils.m119682s("Hunter", "executing", Utils.m119673j(this));
                        }
                        Bitmap bitmapM119536t = m119536t();
                        this.f130942o = bitmapM119536t;
                        if (bitmapM119536t == null) {
                            this.f130932d.m119555e(this);
                        } else {
                            this.f130932d.m119554d(this);
                        }
                    } catch (IOException e3) {
                        this.f130945r = e3;
                        this.f130932d.m119557g(this);
                    }
                } catch (NetworkRequestHandler.ResponseException e4) {
                    if (!NetworkPolicy.m119584a(e4.f131015c) || e4.f131014b != 504) {
                        this.f130945r = e4;
                    }
                    this.f130932d.m119555e(this);
                }
            } catch (Exception e5) {
                this.f130945r = e5;
                this.f130932d.m119555e(this);
            } catch (OutOfMemoryError e6) {
                StringWriter stringWriter = new StringWriter();
                this.f130934g.m119652a().m119663a(new PrintWriter(stringWriter));
                this.f130945r = new RuntimeException(stringWriter.toString(), e6);
                this.f130932d.m119555e(this);
            }
        } finally {
            Thread.currentThread().setName("Picasso-Idle");
        }
    }

    /* JADX INFO: renamed from: s */
    Bitmap m119535s() {
        return this.f130942o;
    }

    /* JADX INFO: renamed from: t */
    Bitmap m119536t() {
        Bitmap bitmapM119521y;
        if (MemoryPolicy.m119582a(this.f130937j)) {
            bitmapM119521y = this.f130933f.get(this.f130935h);
            if (bitmapM119521y != null) {
                this.f130934g.m119655d();
                this.f130944q = Picasso.LoadedFrom.MEMORY;
                if (this.f130931c.f131034n) {
                    Utils.m119683t("Hunter", "decoded", this.f130936i.m119621d(), "from cache");
                }
                return bitmapM119521y;
            }
        } else {
            bitmapM119521y = null;
        }
        int i3 = this.f130947t == 0 ? NetworkPolicy.OFFLINE.f131011b : this.f130938k;
        this.f130938k = i3;
        RequestHandler.Result resultMo119513f = this.f130939l.mo119513f(this.f130936i, i3);
        if (resultMo119513f != null) {
            this.f130944q = resultMo119513f.m119647c();
            this.f130946s = resultMo119513f.m119646b();
            bitmapM119521y = resultMo119513f.m119645a();
            if (bitmapM119521y == null) {
                Source sourceM119648d = resultMo119513f.m119648d();
                try {
                    Bitmap bitmapM119516e = m119516e(sourceM119648d, this.f130936i);
                    try {
                        sourceM119648d.close();
                    } catch (IOException unused) {
                    }
                    bitmapM119521y = bitmapM119516e;
                } catch (Throwable th) {
                    try {
                        sourceM119648d.close();
                    } catch (IOException unused2) {
                    }
                    throw th;
                }
            }
        }
        if (bitmapM119521y != null) {
            if (this.f130931c.f131034n) {
                Utils.m119682s("Hunter", "decoded", this.f130936i.m119621d());
            }
            this.f130934g.m119653b(bitmapM119521y);
            if (this.f130936i.m119623f() || this.f130946s != 0) {
                synchronized (f130926v) {
                    try {
                        if (this.f130936i.m119622e() || this.f130946s != 0) {
                            bitmapM119521y = m119521y(this.f130936i, bitmapM119521y, this.f130946s);
                            if (this.f130931c.f131034n) {
                                Utils.m119682s("Hunter", "transformed", this.f130936i.m119621d());
                            }
                        }
                        if (this.f130936i.m119619b()) {
                            bitmapM119521y = m119514a(this.f130936i.f131087g, bitmapM119521y);
                            if (this.f130931c.f131034n) {
                                Utils.m119683t("Hunter", "transformed", this.f130936i.m119621d(), "from custom transformations");
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (bitmapM119521y != null) {
                    this.f130934g.m119654c(bitmapM119521y);
                }
            }
        }
        return bitmapM119521y;
    }

    /* JADX INFO: renamed from: u */
    boolean m119537u() {
        Future future = this.f130943p;
        return future != null && future.isCancelled();
    }

    /* JADX INFO: renamed from: w */
    boolean m119538w(boolean z2, NetworkInfo networkInfo) {
        int i3 = this.f130947t;
        if (i3 <= 0) {
            return false;
        }
        this.f130947t = i3 - 1;
        return this.f130939l.mo119589h(z2, networkInfo);
    }

    /* JADX INFO: renamed from: x */
    boolean m119539x() {
        return this.f130939l.mo119590i();
    }
}
