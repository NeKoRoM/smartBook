package com.squareup.picasso;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.NetworkInfo;
import okio.Source;

/* JADX INFO: loaded from: classes9.dex */
public abstract class RequestHandler {

    /* JADX INFO: loaded from: classes.dex */
    public static final class Result {

        /* JADX INFO: renamed from: a */
        private final Picasso.LoadedFrom f131131a;

        /* JADX INFO: renamed from: b */
        private final Bitmap f131132b;

        /* JADX INFO: renamed from: c */
        private final Source f131133c;

        /* JADX INFO: renamed from: d */
        private final int f131134d;

        public Result(Bitmap bitmap, Picasso.LoadedFrom loadedFrom) {
            this((Bitmap) Utils.m119667d(bitmap, "bitmap == null"), null, loadedFrom, 0);
        }

        Result(Bitmap bitmap, Source source, Picasso.LoadedFrom loadedFrom, int i3) {
            if ((bitmap != null) == (source != null)) {
                throw new AssertionError();
            }
            this.f131132b = bitmap;
            this.f131133c = source;
            this.f131131a = (Picasso.LoadedFrom) Utils.m119667d(loadedFrom, "loadedFrom == null");
            this.f131134d = i3;
        }

        public Result(Source source, Picasso.LoadedFrom loadedFrom) {
            this(null, (Source) Utils.m119667d(source, "source == null"), loadedFrom, 0);
        }

        /* JADX INFO: renamed from: a */
        public Bitmap m119645a() {
            return this.f131132b;
        }

        /* JADX INFO: renamed from: b */
        int m119646b() {
            return this.f131134d;
        }

        /* JADX INFO: renamed from: c */
        public Picasso.LoadedFrom m119647c() {
            return this.f131131a;
        }

        /* JADX INFO: renamed from: d */
        public Source m119648d() {
            return this.f131133c;
        }
    }

    /* JADX INFO: renamed from: a */
    static void m119641a(int i3, int i4, int i5, int i6, BitmapFactory.Options options, Request request) {
        int iMax;
        double dFloor;
        if (i6 > i4 || i5 > i3) {
            if (i4 == 0) {
                dFloor = Math.floor(i5 / i3);
            } else if (i3 == 0) {
                dFloor = Math.floor(i6 / i4);
            } else {
                int iFloor = (int) Math.floor(i6 / i4);
                int iFloor2 = (int) Math.floor(i5 / i3);
                iMax = request.f131092l ? Math.max(iFloor, iFloor2) : Math.min(iFloor, iFloor2);
            }
            iMax = (int) dFloor;
        } else {
            iMax = 1;
        }
        options.inSampleSize = iMax;
        options.inJustDecodeBounds = false;
    }

    /* JADX INFO: renamed from: b */
    static void m119642b(int i3, int i4, BitmapFactory.Options options, Request request) {
        m119641a(i3, i4, options.outWidth, options.outHeight, options, request);
    }

    /* JADX INFO: renamed from: d */
    static BitmapFactory.Options m119643d(Request request) {
        boolean zM119620c = request.m119620c();
        boolean z2 = request.f131099s != null;
        if (!zM119620c && !z2 && !request.f131098r) {
            return null;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = zM119620c;
        boolean z3 = request.f131098r;
        options.inInputShareable = z3;
        options.inPurgeable = z3;
        if (z2) {
            options.inPreferredConfig = request.f131099s;
        }
        return options;
    }

    /* JADX INFO: renamed from: g */
    static boolean m119644g(BitmapFactory.Options options) {
        return options != null && options.inJustDecodeBounds;
    }

    /* JADX INFO: renamed from: c */
    public abstract boolean mo119512c(Request request);

    /* JADX INFO: renamed from: e */
    int mo119588e() {
        return 0;
    }

    /* JADX INFO: renamed from: f */
    public abstract Result mo119513f(Request request, int i3);

    /* JADX INFO: renamed from: h */
    boolean mo119589h(boolean z2, NetworkInfo networkInfo) {
        return false;
    }

    /* JADX INFO: renamed from: i */
    boolean mo119590i() {
        return false;
    }
}
