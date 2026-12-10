package com.airbnb.lottie.utils;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Build;
import android.provider.Settings;
import com.airbnb.lottie.C3826L;
import com.airbnb.lottie.animation.content.TrimPathContent;
import com.airbnb.lottie.animation.keyframe.FloatKeyframeAnimation;
import com.json.mediationsdk.logger.IronSourceError;
import java.io.Closeable;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import java.nio.channels.ClosedChannelException;
import javax.net.ssl.SSLException;

/* JADX INFO: loaded from: classes8.dex */
public final class Utils {

    /* JADX INFO: renamed from: a */
    private static final ThreadLocal f51817a = new ThreadLocal<PathMeasure>() { // from class: com.airbnb.lottie.utils.Utils.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PathMeasure initialValue() {
            return new PathMeasure();
        }
    };

    /* JADX INFO: renamed from: b */
    private static final ThreadLocal f51818b = new ThreadLocal<Path>() { // from class: com.airbnb.lottie.utils.Utils.2
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Path initialValue() {
            return new Path();
        }
    };

    /* JADX INFO: renamed from: c */
    private static final ThreadLocal f51819c = new ThreadLocal<Path>() { // from class: com.airbnb.lottie.utils.Utils.3
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Path initialValue() {
            return new Path();
        }
    };

    /* JADX INFO: renamed from: d */
    private static final ThreadLocal f51820d = new ThreadLocal<float[]>() { // from class: com.airbnb.lottie.utils.Utils.4
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public float[] initialValue() {
            return new float[4];
        }
    };

    /* JADX INFO: renamed from: e */
    private static final float f51821e = (float) (Math.sqrt(2.0d) / 2.0d);

    /* JADX INFO: renamed from: a */
    public static void m44346a(Path path, float f3, float f4, float f5) {
        C3826L.m43569a("applyTrimPathIfNeeded");
        PathMeasure pathMeasure = (PathMeasure) f51817a.get();
        Path path2 = (Path) f51818b.get();
        Path path3 = (Path) f51819c.get();
        pathMeasure.setPath(path, false);
        float length = pathMeasure.getLength();
        if (f3 == 1.0f && f4 == 0.0f) {
            C3826L.m43570b("applyTrimPathIfNeeded");
            return;
        }
        if (length < 1.0f || Math.abs((f4 - f3) - 1.0f) < 0.01d) {
            C3826L.m43570b("applyTrimPathIfNeeded");
            return;
        }
        float f6 = f3 * length;
        float f7 = f4 * length;
        float f8 = f5 * length;
        float fMin = Math.min(f6, f7) + f8;
        float fMax = Math.max(f6, f7) + f8;
        if (fMin >= length && fMax >= length) {
            fMin = MiscUtils.m44340f(fMin, length);
            fMax = MiscUtils.m44340f(fMax, length);
        }
        if (fMin < 0.0f) {
            fMin = MiscUtils.m44340f(fMin, length);
        }
        if (fMax < 0.0f) {
            fMax = MiscUtils.m44340f(fMax, length);
        }
        if (fMin == fMax) {
            path.reset();
            C3826L.m43570b("applyTrimPathIfNeeded");
            return;
        }
        if (fMin >= fMax) {
            fMin -= length;
        }
        path2.reset();
        pathMeasure.getSegment(fMin, fMax, path2, true);
        if (fMax > length) {
            path3.reset();
            pathMeasure.getSegment(0.0f, fMax % length, path3, true);
            path2.addPath(path3);
        } else if (fMin < 0.0f) {
            path3.reset();
            pathMeasure.getSegment(fMin + length, length, path3, true);
            path2.addPath(path3);
        }
        path.set(path2);
        C3826L.m43570b("applyTrimPathIfNeeded");
    }

    /* JADX INFO: renamed from: b */
    public static void m44347b(Path path, TrimPathContent trimPathContent) {
        if (trimPathContent == null || trimPathContent.m43839k()) {
            return;
        }
        m44346a(path, ((FloatKeyframeAnimation) trimPathContent.m43837i()).m43871p() / 100.0f, ((FloatKeyframeAnimation) trimPathContent.m43835g()).m43871p() / 100.0f, ((FloatKeyframeAnimation) trimPathContent.m43836h()).m43871p() / 360.0f);
    }

    /* JADX INFO: renamed from: c */
    public static void m44348c(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e3) {
                throw e3;
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static Path m44349d(PointF pointF, PointF pointF2, PointF pointF3, PointF pointF4) {
        Path path = new Path();
        path.moveTo(pointF.x, pointF.y);
        if (pointF3 == null || pointF4 == null || (pointF3.length() == 0.0f && pointF4.length() == 0.0f)) {
            path.lineTo(pointF2.x, pointF2.y);
        } else {
            float f3 = pointF3.x + pointF.x;
            float f4 = pointF.y + pointF3.y;
            float f5 = pointF2.x;
            float f6 = f5 + pointF4.x;
            float f7 = pointF2.y;
            path.cubicTo(f3, f4, f6, f7 + pointF4.y, f5, f7);
        }
        return path;
    }

    /* JADX INFO: renamed from: e */
    public static float m44350e() {
        return Resources.getSystem().getDisplayMetrics().density;
    }

    /* JADX INFO: renamed from: f */
    public static float m44351f(Context context) {
        return Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
    }

    /* JADX INFO: renamed from: g */
    public static float m44352g(Matrix matrix) {
        float[] fArr = (float[]) f51820d.get();
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        float f3 = f51821e;
        fArr[2] = f3;
        fArr[3] = f3;
        matrix.mapPoints(fArr);
        return (float) Math.hypot(fArr[2] - fArr[0], fArr[3] - fArr[1]);
    }

    /* JADX INFO: renamed from: h */
    public static boolean m44353h(Matrix matrix) {
        float[] fArr = (float[]) f51820d.get();
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        fArr[2] = 37394.73f;
        fArr[3] = 39575.234f;
        matrix.mapPoints(fArr);
        return fArr[0] == fArr[2] || fArr[1] == fArr[3];
    }

    /* JADX INFO: renamed from: i */
    public static int m44354i(float f3, float f4, float f5, float f6) {
        int i3 = f3 != 0.0f ? (int) (IronSourceError.ERROR_NON_EXISTENT_INSTANCE * f3) : 17;
        if (f4 != 0.0f) {
            i3 = (int) (i3 * 31 * f4);
        }
        if (f5 != 0.0f) {
            i3 = (int) (i3 * 31 * f5);
        }
        return f6 != 0.0f ? (int) (i3 * 31 * f6) : i3;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m44355j(int i3, int i4, int i5, int i6, int i7, int i8) {
        if (i3 < i6) {
            return false;
        }
        if (i3 > i6) {
            return true;
        }
        if (i4 < i7) {
            return false;
        }
        return i4 > i7 || i5 >= i8;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m44356k(Throwable th) {
        return (th instanceof SocketException) || (th instanceof ClosedChannelException) || (th instanceof InterruptedIOException) || (th instanceof ProtocolException) || (th instanceof SSLException) || (th instanceof UnknownHostException) || (th instanceof UnknownServiceException);
    }

    /* JADX INFO: renamed from: l */
    public static Bitmap m44357l(Bitmap bitmap, int i3, int i4) {
        if (bitmap.getWidth() == i3 && bitmap.getHeight() == i4) {
            return bitmap;
        }
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i3, i4, true);
        bitmap.recycle();
        return bitmapCreateScaledBitmap;
    }

    /* JADX INFO: renamed from: m */
    public static void m44358m(Canvas canvas, RectF rectF, Paint paint) {
        m44359n(canvas, rectF, paint, 31);
    }

    /* JADX INFO: renamed from: n */
    public static void m44359n(Canvas canvas, RectF rectF, Paint paint, int i3) {
        C3826L.m43569a("Utils#saveLayer");
        if (Build.VERSION.SDK_INT < 23) {
            canvas.saveLayer(rectF, paint, i3);
        } else {
            canvas.saveLayer(rectF, paint);
        }
        C3826L.m43570b("Utils#saveLayer");
    }
}
