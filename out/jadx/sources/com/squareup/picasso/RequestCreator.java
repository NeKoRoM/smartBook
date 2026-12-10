package com.squareup.picasso;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes11.dex */
public class RequestCreator {

    /* JADX INFO: renamed from: m */
    private static final AtomicInteger f131118m = new AtomicInteger();

    /* JADX INFO: renamed from: a */
    private final Picasso f131119a;

    /* JADX INFO: renamed from: b */
    private final Request.Builder f131120b;

    /* JADX INFO: renamed from: c */
    private boolean f131121c;

    /* JADX INFO: renamed from: d */
    private boolean f131122d;

    /* JADX INFO: renamed from: e */
    private boolean f131123e = true;

    /* JADX INFO: renamed from: f */
    private int f131124f;

    /* JADX INFO: renamed from: g */
    private int f131125g;

    /* JADX INFO: renamed from: h */
    private int f131126h;

    /* JADX INFO: renamed from: i */
    private int f131127i;

    /* JADX INFO: renamed from: j */
    private Drawable f131128j;

    /* JADX INFO: renamed from: k */
    private Drawable f131129k;

    /* JADX INFO: renamed from: l */
    private Object f131130l;

    RequestCreator(Picasso picasso, Uri uri, int i3) {
        if (picasso.f131035o) {
            throw new IllegalStateException("Picasso instance already shut down. Cannot submit new requests.");
        }
        this.f131119a = picasso;
        this.f131120b = new Request.Builder(uri, i3, picasso.f131032l);
    }

    /* JADX INFO: renamed from: b */
    private Request m119630b(long j3) {
        int andIncrement = f131118m.getAndIncrement();
        Request requestM119625a = this.f131120b.m119625a();
        requestM119625a.f131081a = andIncrement;
        requestM119625a.f131082b = j3;
        boolean z2 = this.f131119a.f131034n;
        if (z2) {
            Utils.m119683t("Main", "created", requestM119625a.m119624g(), requestM119625a.toString());
        }
        Request requestM119604n = this.f131119a.m119604n(requestM119625a);
        if (requestM119604n != requestM119625a) {
            requestM119604n.f131081a = andIncrement;
            requestM119604n.f131082b = j3;
            if (z2) {
                Utils.m119683t("Main", "changed", requestM119604n.m119621d(), "into " + requestM119604n);
            }
        }
        return requestM119604n;
    }

    /* JADX INFO: renamed from: c */
    private Drawable m119631c() {
        int i3 = this.f131124f;
        return i3 != 0 ? this.f131119a.f131025e.getDrawable(i3) : this.f131128j;
    }

    /* JADX INFO: renamed from: a */
    RequestCreator m119632a() {
        this.f131130l = null;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public void m119633d(ImageView imageView) {
        m119634e(imageView, null);
    }

    /* JADX INFO: renamed from: e */
    public void m119634e(ImageView imageView, Callback callback) {
        Bitmap bitmapM119601k;
        long jNanoTime = System.nanoTime();
        Utils.m119666c();
        if (imageView == null) {
            throw new IllegalArgumentException("Target must not be null.");
        }
        if (!this.f131120b.m119626b()) {
            this.f131119a.m119594b(imageView);
            if (this.f131123e) {
                PicassoDrawable.m119611d(imageView, m119631c());
                return;
            }
            return;
        }
        if (this.f131122d) {
            if (this.f131120b.m119627c()) {
                throw new IllegalStateException("Fit cannot be used with resize.");
            }
            int width = imageView.getWidth();
            int height = imageView.getHeight();
            if (width == 0 || height == 0) {
                if (this.f131123e) {
                    PicassoDrawable.m119611d(imageView, m119631c());
                }
                this.f131119a.m119597e(imageView, new DeferredRequestCreator(this, imageView, callback));
                return;
            }
            this.f131120b.m119628d(width, height);
        }
        Request requestM119630b = m119630b(jNanoTime);
        String strM119669f = Utils.m119669f(requestM119630b);
        if (!MemoryPolicy.m119582a(this.f131126h) || (bitmapM119601k = this.f131119a.m119601k(strM119669f)) == null) {
            if (this.f131123e) {
                PicassoDrawable.m119611d(imageView, m119631c());
            }
            this.f131119a.m119598g(new ImageViewAction(this.f131119a, imageView, requestM119630b, this.f131126h, this.f131127i, this.f131125g, this.f131129k, strM119669f, this.f131130l, callback, this.f131121c));
            return;
        }
        this.f131119a.m119594b(imageView);
        Picasso picasso = this.f131119a;
        Context context = picasso.f131025e;
        Picasso.LoadedFrom loadedFrom = Picasso.LoadedFrom.MEMORY;
        PicassoDrawable.m119610c(imageView, context, bitmapM119601k, loadedFrom, this.f131121c, picasso.f131033m);
        if (this.f131119a.f131034n) {
            Utils.m119683t("Main", "completed", requestM119630b.m119624g(), "from " + loadedFrom);
        }
        if (callback != null) {
            callback.onSuccess();
        }
    }

    /* JADX INFO: renamed from: f */
    public void m119635f(Target target) {
        Bitmap bitmapM119601k;
        long jNanoTime = System.nanoTime();
        Utils.m119666c();
        if (target == null) {
            throw new IllegalArgumentException("Target must not be null.");
        }
        if (this.f131122d) {
            throw new IllegalStateException("Fit cannot be used with a Target.");
        }
        if (!this.f131120b.m119626b()) {
            this.f131119a.m119595c(target);
            target.onPrepareLoad(this.f131123e ? m119631c() : null);
            return;
        }
        Request requestM119630b = m119630b(jNanoTime);
        String strM119669f = Utils.m119669f(requestM119630b);
        if (!MemoryPolicy.m119582a(this.f131126h) || (bitmapM119601k = this.f131119a.m119601k(strM119669f)) == null) {
            target.onPrepareLoad(this.f131123e ? m119631c() : null);
            this.f131119a.m119598g(new TargetAction(this.f131119a, target, requestM119630b, this.f131126h, this.f131127i, this.f131129k, strM119669f, this.f131130l, this.f131125g));
        } else {
            this.f131119a.m119595c(target);
            target.onBitmapLoaded(bitmapM119601k, Picasso.LoadedFrom.MEMORY);
        }
    }

    /* JADX INFO: renamed from: g */
    public RequestCreator m119636g(int i3) {
        if (!this.f131123e) {
            throw new IllegalStateException("Already explicitly declared as no placeholder.");
        }
        if (i3 == 0) {
            throw new IllegalArgumentException("Placeholder image resource invalid.");
        }
        if (this.f131128j != null) {
            throw new IllegalStateException("Placeholder image already set.");
        }
        this.f131124f = i3;
        return this;
    }

    /* JADX INFO: renamed from: h */
    public RequestCreator m119637h(Drawable drawable) {
        if (!this.f131123e) {
            throw new IllegalStateException("Already explicitly declared as no placeholder.");
        }
        if (this.f131124f != 0) {
            throw new IllegalStateException("Placeholder image already set.");
        }
        this.f131128j = drawable;
        return this;
    }

    /* JADX INFO: renamed from: i */
    public RequestCreator m119638i(int i3, int i4) {
        this.f131120b.m119628d(i3, i4);
        return this;
    }

    /* JADX INFO: renamed from: j */
    public RequestCreator m119639j(Transformation transformation) {
        this.f131120b.m119629e(transformation);
        return this;
    }

    /* JADX INFO: renamed from: k */
    RequestCreator m119640k() {
        this.f131122d = false;
        return this;
    }
}
