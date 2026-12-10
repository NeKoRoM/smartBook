package com.bytedance.adsdk.p085Sg.p091vc;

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
import com.bytedance.adsdk.p085Sg.C5772wN;
import com.bytedance.adsdk.p085Sg.YFl.YFl.wXo;
import com.bytedance.adsdk.p085Sg.YFl.p087Sg.AlY;
import java.io.Closeable;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import java.nio.channels.ClosedChannelException;
import javax.net.ssl.SSLException;

/* JADX INFO: renamed from: com.bytedance.adsdk.Sg.vc.vc */
/* JADX INFO: loaded from: classes8.dex */
public final class C5770vc {
    private static final ThreadLocal<PathMeasure> YFl = new ThreadLocal<PathMeasure>() { // from class: com.bytedance.adsdk.Sg.vc.vc.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
        public PathMeasure initialValue() {
            return new PathMeasure();
        }
    };

    /* JADX INFO: renamed from: Sg */
    private static final ThreadLocal<Path> f63362Sg = new ThreadLocal<Path>() { // from class: com.bytedance.adsdk.Sg.vc.vc.2
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
        public Path initialValue() {
            return new Path();
        }
    };

    /* JADX INFO: renamed from: tN */
    private static final ThreadLocal<Path> f63363tN = new ThreadLocal<Path>() { // from class: com.bytedance.adsdk.Sg.vc.vc.3
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
        public Path initialValue() {
            return new Path();
        }
    };
    private static final ThreadLocal<float[]> AlY = new ThreadLocal<float[]>() { // from class: com.bytedance.adsdk.Sg.vc.vc.4
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
        public float[] initialValue() {
            return new float[4];
        }
    };

    /* JADX INFO: renamed from: wN */
    private static final float f63364wN = (float) (Math.sqrt(2.0d) / 2.0d);

    /* JADX INFO: renamed from: Sg */
    public static boolean m56420Sg(Matrix matrix) {
        float[] fArr = AlY.get();
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        fArr[2] = 37394.73f;
        fArr[3] = 39575.234f;
        matrix.mapPoints(fArr);
        return fArr[0] == fArr[2] || fArr[1] == fArr[3];
    }

    public static float YFl() {
        return Resources.getSystem().getDisplayMetrics().density;
    }

    public static float YFl(Context context) {
        return Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
    }

    public static float YFl(Matrix matrix) {
        float[] fArr = AlY.get();
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        float f3 = f63364wN;
        fArr[2] = f3;
        fArr[3] = f3;
        matrix.mapPoints(fArr);
        return (float) Math.hypot(fArr[2] - fArr[0], fArr[3] - fArr[1]);
    }

    public static int YFl(float f3, float f4, float f5, float f6) {
        int i3 = f3 != 0.0f ? (int) (f3 * 527.0f) : 17;
        if (f4 != 0.0f) {
            i3 = (int) (i3 * 31 * f4);
        }
        if (f5 != 0.0f) {
            i3 = (int) (i3 * 31 * f5);
        }
        return f6 != 0.0f ? (int) (i3 * 31 * f6) : i3;
    }

    public static Bitmap YFl(Bitmap bitmap, int i3, int i4) {
        if (bitmap.getWidth() == i3 && bitmap.getHeight() == i4) {
            return bitmap;
        }
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i3, i4, true);
        bitmap.recycle();
        return bitmapCreateScaledBitmap;
    }

    public static Path YFl(PointF pointF, PointF pointF2, PointF pointF3, PointF pointF4) {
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

    public static void YFl(Canvas canvas, RectF rectF, Paint paint) {
        YFl(canvas, rectF, paint, 31);
    }

    public static void YFl(Canvas canvas, RectF rectF, Paint paint, int i3) {
        C5772wN.YFl("Utils#saveLayer");
        if (Build.VERSION.SDK_INT < 23) {
            canvas.saveLayer(rectF, paint, i3);
        } else {
            canvas.saveLayer(rectF, paint);
        }
        C5772wN.m56424Sg("Utils#saveLayer");
    }

    public static void YFl(Path path, float f3, float f4, float f5) {
        C5772wN.YFl("applyTrimPathIfNeeded");
        PathMeasure pathMeasure = YFl.get();
        Path path2 = f63362Sg.get();
        Path path3 = f63363tN.get();
        pathMeasure.setPath(path, false);
        float length = pathMeasure.getLength();
        if (f3 == 1.0f && f4 == 0.0f) {
            C5772wN.m56424Sg("applyTrimPathIfNeeded");
            return;
        }
        if (length < 1.0f || Math.abs((f4 - f3) - 1.0f) < 0.01d) {
            C5772wN.m56424Sg("applyTrimPathIfNeeded");
            return;
        }
        float f6 = f3 * length;
        float f7 = f4 * length;
        float f8 = f5 * length;
        float fMin = Math.min(f6, f7) + f8;
        float fMax = Math.max(f6, f7) + f8;
        if (fMin >= length && fMax >= length) {
            fMin = C5771wN.YFl(fMin, length);
            fMax = C5771wN.YFl(fMax, length);
        }
        if (fMin < 0.0f) {
            fMin = C5771wN.YFl(fMin, length);
        }
        if (fMax < 0.0f) {
            fMax = C5771wN.YFl(fMax, length);
        }
        if (fMin == fMax) {
            path.reset();
            C5772wN.m56424Sg("applyTrimPathIfNeeded");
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
        C5772wN.m56424Sg("applyTrimPathIfNeeded");
    }

    public static void YFl(Path path, wXo wxo) {
        if (wxo == null || wxo.m56254vc()) {
            return;
        }
        YFl(path, ((AlY) wxo.m56253tN()).NjR() / 100.0f, ((AlY) wxo.AlY()).NjR() / 100.0f, ((AlY) wxo.m56255wN()).NjR() / 360.0f);
    }

    public static void YFl(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e3) {
                throw e3;
            } catch (Exception unused) {
            }
        }
    }

    public static boolean YFl(int i3, int i4, int i5, int i6, int i7, int i8) {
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

    public static boolean YFl(Throwable th) {
        return (th instanceof SocketException) || (th instanceof ClosedChannelException) || (th instanceof InterruptedIOException) || (th instanceof ProtocolException) || (th instanceof SSLException) || (th instanceof UnknownHostException) || (th instanceof UnknownServiceException);
    }
}
