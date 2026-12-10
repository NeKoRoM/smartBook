package androidx.constraintlayout.compose;

import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.Motion;
import com.json.C13832nb;
import com.json.C14170v8;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0014\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b-\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0000\u0018\u0000 \u0088\u00012\u00020\u0001:\u0002\u0089\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JE\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ?\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010\"\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\"\u0010#J'\u0010$\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u0002H\u0002¢\u0006\u0004\b$\u0010#JG\u0010'\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u00022\u0006\u0010%\u001a\u00020\n2\u0006\u0010&\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b'\u0010(R$\u0010/\u001a\u0004\u0018\u00010)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u00106\u001a\u0002008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u00109\u001a\u00020)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010*\u001a\u0004\b7\u0010,\"\u0004\b8\u0010.R$\u0010@\u001a\u0004\u0018\u00010:8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010F\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\"\u0010I\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010A\u001a\u0004\bG\u0010C\"\u0004\bH\u0010ER\"\u0010L\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010A\u001a\u0004\bJ\u0010C\"\u0004\bK\u0010ER\"\u0010P\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010A\u001a\u0004\bN\u0010C\"\u0004\bO\u0010ER\"\u0010T\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bQ\u0010A\u001a\u0004\bR\u0010C\"\u0004\bS\u0010ER\u0014\u0010V\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010*R\u001a\u0010[\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010ZR\u001a\u0010^\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b\\\u0010X\u001a\u0004\b]\u0010ZR\u001a\u0010a\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b_\u0010X\u001a\u0004\b`\u0010ZR\u001a\u0010d\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\bb\u0010X\u001a\u0004\bc\u0010ZR\u001a\u0010g\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\be\u0010X\u001a\u0004\bf\u0010ZR\"\u0010o\u001a\u00020h8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bi\u0010j\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR\"\u0010t\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bp\u0010X\u001a\u0004\bq\u0010Z\"\u0004\br\u0010sR\"\u0010|\u001a\u00020u8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bv\u0010w\u001a\u0004\bx\u0010y\"\u0004\bz\u0010{R&\u0010\u0083\u0001\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0004\b}\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001\"\u0006\b\u0081\u0001\u0010\u0082\u0001R&\u0010\u0087\u0001\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0084\u0001\u0010X\u001a\u0005\b\u0085\u0001\u0010Z\"\u0005\b\u0086\u0001\u0010s¨\u0006\u008a\u0001"}, m150671d2 = {"Landroidx/constraintlayout/compose/MotionRenderDebug;", "", "", "textSize", "<init>", "(F)V", "Landroid/graphics/Canvas;", "canvas", "Landroidx/constraintlayout/core/motion/Motion;", "motionController", "", IronSourceConstants.EVENTS_DURATION, "layoutWidth", "layoutHeight", "", "drawPath", "drawTicks", "", "a", "(Landroid/graphics/Canvas;Landroidx/constraintlayout/core/motion/Motion;IIIZZ)V", "", "text", "Landroid/graphics/Paint;", "paint", "g", "(Ljava/lang/String;Landroid/graphics/Paint;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/graphics/Canvas;)V", C14170v8.a.f104004s, "keyFrames", "f", "(Landroid/graphics/Canvas;IILandroidx/constraintlayout/core/motion/Motion;II)V", "x", "y", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/graphics/Canvas;FF)V", "c", "viewWidth", "viewHeight", "e", "(Landroid/graphics/Canvas;FFIIII)V", "", "[F", "getMPoints", "()[F", "setMPoints", "([F)V", "mPoints", "", "[I", "getMPathMode", "()[I", "setMPathMode", "([I)V", "mPathMode", "getMKeyFramePoints", "setMKeyFramePoints", "mKeyFramePoints", "Landroid/graphics/Path;", "Landroid/graphics/Path;", "getMPath", "()Landroid/graphics/Path;", "setMPath", "(Landroid/graphics/Path;)V", "mPath", "Landroid/graphics/Paint;", "getMPaint", "()Landroid/graphics/Paint;", "setMPaint", "(Landroid/graphics/Paint;)V", "mPaint", "getMPaintKeyframes", "setMPaintKeyframes", "mPaintKeyframes", "getMPaintGraph", "setMPaintGraph", "mPaintGraph", "h", "getMTextPaint", "setMTextPaint", "mTextPaint", "i", "getMFillPaint", "setMFillPaint", "mFillPaint", "j", "mRectangle", CampaignEx.JSON_KEY_AD_K, "I", "getMRedColor", "()I", "mRedColor", "l", "getMKeyframeColor", "mKeyframeColor", "m", "getMGraphColor", "mGraphColor", C13832nb.f102296q, "getMShadowColor", "mShadowColor", "o", "getMDiamondSize", "mDiamondSize", "Landroid/graphics/DashPathEffect;", TtmlNode.TAG_P, "Landroid/graphics/DashPathEffect;", "getMDashPathEffect", "()Landroid/graphics/DashPathEffect;", "setMDashPathEffect", "(Landroid/graphics/DashPathEffect;)V", "mDashPathEffect", CampaignEx.JSON_KEY_AD_Q, "getMKeyFrameCount", "setMKeyFrameCount", "(I)V", "mKeyFrameCount", "Landroid/graphics/Rect;", "r", "Landroid/graphics/Rect;", "getMBounds", "()Landroid/graphics/Rect;", "setMBounds", "(Landroid/graphics/Rect;)V", "mBounds", "s", "Z", "getMPresentationMode", "()Z", "setMPresentationMode", "(Z)V", "mPresentationMode", "t", "getMShadowTranslate", "setMShadowTranslate", "mShadowTranslate", "u", "Companion", "constraintlayout-compose_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class MotionRenderDebug {

    /* JADX INFO: renamed from: v */
    public static final int f31544v = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private float[] mPoints;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private int[] mPathMode;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private float[] mKeyFramePoints;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private Path mPath;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private Paint mPaint;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private Paint mPaintKeyframes;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private Paint mPaintGraph;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private Paint mTextPaint;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private Paint mFillPaint;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final float[] mRectangle;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private DashPathEffect mDashPathEffect;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private int mKeyFrameCount;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private boolean mPresentationMode;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private int mShadowTranslate;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final int mRedColor = -21965;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final int mKeyframeColor = -2067046;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final int mGraphColor = -13391360;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final int mShadowColor = 1996488704;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final int mDiamondSize = 10;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private Rect mBounds = new Rect();

    public MotionRenderDebug(float f3) {
        this.mShadowTranslate = 1;
        Paint paint = new Paint();
        this.mPaint = paint;
        paint.setAntiAlias(true);
        this.mPaint.setColor(-21965);
        this.mPaint.setStrokeWidth(2.0f);
        Paint paint2 = this.mPaint;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        Paint paint3 = new Paint();
        this.mPaintKeyframes = paint3;
        paint3.setAntiAlias(true);
        this.mPaintKeyframes.setColor(-2067046);
        this.mPaintKeyframes.setStrokeWidth(2.0f);
        this.mPaintKeyframes.setStyle(style);
        Paint paint4 = new Paint();
        this.mPaintGraph = paint4;
        paint4.setAntiAlias(true);
        this.mPaintGraph.setColor(-13391360);
        this.mPaintGraph.setStrokeWidth(2.0f);
        this.mPaintGraph.setStyle(style);
        Paint paint5 = new Paint();
        this.mTextPaint = paint5;
        paint5.setAntiAlias(true);
        this.mTextPaint.setColor(-13391360);
        this.mTextPaint.setTextSize(f3);
        this.mRectangle = new float[8];
        Paint paint6 = new Paint();
        this.mFillPaint = paint6;
        paint6.setAntiAlias(true);
        DashPathEffect dashPathEffect = new DashPathEffect(new float[]{4.0f, 8.0f}, 0.0f);
        this.mDashPathEffect = dashPathEffect;
        this.mPaintGraph.setPathEffect(dashPathEffect);
        this.mKeyFramePoints = new float[100];
        this.mPathMode = new int[50];
        if (this.mPresentationMode) {
            this.mPaint.setStrokeWidth(8.0f);
            this.mFillPaint.setStrokeWidth(8.0f);
            this.mPaintKeyframes.setStrokeWidth(8.0f);
            this.mShadowTranslate = 4;
        }
    }

    /* JADX INFO: renamed from: b */
    private final void m24237b(Canvas canvas) {
        float[] fArr = this.mPoints;
        Intrinsics.m151741g(fArr);
        canvas.drawLines(fArr, this.mPaint);
    }

    /* JADX INFO: renamed from: c */
    private final void m24238c(Canvas canvas, float x2, float y2) {
        float[] fArr = this.mPoints;
        Intrinsics.m151741g(fArr);
        float f3 = fArr[0];
        float[] fArr2 = this.mPoints;
        Intrinsics.m151741g(fArr2);
        float f4 = fArr2[1];
        float[] fArr3 = this.mPoints;
        Intrinsics.m151741g(fArr3);
        float[] fArr4 = this.mPoints;
        Intrinsics.m151741g(fArr4);
        float f5 = fArr3[fArr4.length - 2];
        float[] fArr5 = this.mPoints;
        Intrinsics.m151741g(fArr5);
        float[] fArr6 = this.mPoints;
        Intrinsics.m151741g(fArr6);
        float f6 = fArr5[fArr6.length - 1];
        float fMin = Math.min(f3, f5);
        float fMax = Math.max(f4, f6);
        float fMin2 = x2 - Math.min(f3, f5);
        float fMax2 = Math.max(f4, f6) - y2;
        StringBuilder sb = new StringBuilder();
        sb.append("");
        float f7 = 100;
        sb.append(((int) (((double) ((f7 * fMin2) / Math.abs(f5 - f3))) + 0.5d)) / 100.0f);
        String string = sb.toString();
        m24243g(string, this.mTextPaint);
        float f8 = 2;
        canvas.drawText(string, ((fMin2 / f8) - (this.mBounds.width() / 2)) + fMin, y2 - 20, this.mTextPaint);
        canvas.drawLine(x2, y2, Math.min(f3, f5), y2, this.mPaintGraph);
        String str = "" + (((int) (((double) ((f7 * fMax2) / Math.abs(f6 - f4))) + 0.5d)) / 100.0f);
        m24243g(str, this.mTextPaint);
        canvas.drawText(str, x2 + 5, fMax - ((fMax2 / f8) - (this.mBounds.height() / 2)), this.mTextPaint);
        canvas.drawLine(x2, y2, x2, Math.max(f4, f6), this.mPaintGraph);
    }

    /* JADX INFO: renamed from: d */
    private final void m24239d(Canvas canvas, float x2, float y2) {
        float[] fArr = this.mPoints;
        Intrinsics.m151741g(fArr);
        float f3 = fArr[0];
        float[] fArr2 = this.mPoints;
        Intrinsics.m151741g(fArr2);
        float f4 = fArr2[1];
        float[] fArr3 = this.mPoints;
        Intrinsics.m151741g(fArr3);
        float[] fArr4 = this.mPoints;
        Intrinsics.m151741g(fArr4);
        float f5 = fArr3[fArr4.length - 2];
        float[] fArr5 = this.mPoints;
        Intrinsics.m151741g(fArr5);
        float[] fArr6 = this.mPoints;
        Intrinsics.m151741g(fArr6);
        float f6 = fArr5[fArr6.length - 1];
        float fHypot = (float) Math.hypot(f3 - f5, f4 - f6);
        float f7 = f5 - f3;
        float f8 = f6 - f4;
        float f9 = (((x2 - f3) * f7) + ((y2 - f4) * f8)) / (fHypot * fHypot);
        float f10 = (f7 * f9) + f3;
        float f11 = f4 + (f9 * f8);
        Path path = new Path();
        path.moveTo(x2, y2);
        path.lineTo(f10, f11);
        float fHypot2 = (float) Math.hypot(f10 - x2, f11 - y2);
        String str = "" + (((int) ((100 * fHypot2) / fHypot)) / 100.0f);
        m24243g(str, this.mTextPaint);
        canvas.drawTextOnPath(str, path, (fHypot2 / 2) - (this.mBounds.width() / 2), -20.0f, this.mTextPaint);
        canvas.drawLine(x2, y2, f10, f11, this.mPaintGraph);
    }

    /* JADX INFO: renamed from: e */
    private final void m24240e(Canvas canvas, float x2, float y2, int viewWidth, int viewHeight, int layoutWidth, int layoutHeight) {
        StringBuilder sb = new StringBuilder();
        sb.append("");
        float f3 = 100;
        sb.append(((int) (((double) (((x2 - (viewWidth / 2)) * f3) / (layoutWidth - viewWidth))) + 0.5d)) / 100.0f);
        String string = sb.toString();
        m24243g(string, this.mTextPaint);
        float f4 = 2;
        canvas.drawText(string, ((x2 / f4) - (this.mBounds.width() / 2)) + 0.0f, y2 - 20, this.mTextPaint);
        canvas.drawLine(x2, y2, Math.min(0.0f, 1.0f), y2, this.mPaintGraph);
        String str = "" + (((int) (((double) ((f3 * (y2 - (viewHeight / 2))) / (layoutHeight - viewHeight))) + 0.5d)) / 100.0f);
        m24243g(str, this.mTextPaint);
        canvas.drawText(str, x2 + 5, 0.0f - ((y2 / f4) - (this.mBounds.height() / 2)), this.mTextPaint);
        canvas.drawLine(x2, y2, x2, Math.max(0.0f, 1.0f), this.mPaintGraph);
    }

    /* JADX INFO: renamed from: f */
    private final void m24241f(Canvas canvas, int mode, int keyFrames, Motion motionController, int layoutWidth, int layoutHeight) {
        int iM24577B;
        int iM24599k;
        int i3;
        if (motionController.m24544r() != null) {
            iM24577B = motionController.m24544r().m24577B();
            iM24599k = motionController.m24544r().m24599k();
        } else {
            iM24577B = 0;
            iM24599k = 0;
        }
        int i4 = keyFrames - 1;
        int i5 = 1;
        while (i5 < i4) {
            if (mode == 4 && this.mPathMode[i5 - 1] == 0) {
                i5 = i5;
            } else {
                float[] fArr = this.mKeyFramePoints;
                int i6 = i5 * 2;
                float f3 = fArr[i6];
                float f4 = fArr[i6 + 1];
                Path path = this.mPath;
                Intrinsics.m151741g(path);
                path.reset();
                Path path2 = this.mPath;
                Intrinsics.m151741g(path2);
                path2.moveTo(f3, this.mDiamondSize + f4);
                Path path3 = this.mPath;
                Intrinsics.m151741g(path3);
                path3.lineTo(this.mDiamondSize + f3, f4);
                Path path4 = this.mPath;
                Intrinsics.m151741g(path4);
                path4.lineTo(f3, f4 - this.mDiamondSize);
                Path path5 = this.mPath;
                Intrinsics.m151741g(path5);
                path5.lineTo(f3 - this.mDiamondSize, f4);
                Path path6 = this.mPath;
                Intrinsics.m151741g(path6);
                path6.close();
                if (mode == 4) {
                    int i7 = this.mPathMode[i5 - 1];
                    if (i7 == 1) {
                        m24239d(canvas, f3 - 0.0f, f4 - 0.0f);
                    } else if (i7 == 0) {
                        m24238c(canvas, f3 - 0.0f, f4 - 0.0f);
                    } else {
                        if (i7 == 2) {
                            i3 = 2;
                            m24240e(canvas, f3 - 0.0f, f4 - 0.0f, iM24577B, iM24599k, layoutWidth, layoutHeight);
                        }
                        Path path7 = this.mPath;
                        Intrinsics.m151741g(path7);
                        canvas.drawPath(path7, this.mFillPaint);
                    }
                    i3 = 2;
                    Path path8 = this.mPath;
                    Intrinsics.m151741g(path8);
                    canvas.drawPath(path8, this.mFillPaint);
                } else {
                    f4 = f4;
                    f3 = f3;
                    i5 = i5;
                    i3 = 2;
                }
                if (mode == i3) {
                    m24239d(canvas, f3 - 0.0f, f4 - 0.0f);
                }
                if (mode == 3) {
                    m24238c(canvas, f3 - 0.0f, f4 - 0.0f);
                }
                if (mode == 6) {
                    m24240e(canvas, f3 - 0.0f, f4 - 0.0f, iM24577B, iM24599k, layoutWidth, layoutHeight);
                }
                Path path9 = this.mPath;
                Intrinsics.m151741g(path9);
                canvas.drawPath(path9, this.mFillPaint);
            }
            i5++;
        }
        float[] fArr2 = this.mPoints;
        Intrinsics.m151741g(fArr2);
        if (fArr2.length > 1) {
            float[] fArr3 = this.mPoints;
            Intrinsics.m151741g(fArr3);
            float f5 = fArr3[0];
            float[] fArr4 = this.mPoints;
            Intrinsics.m151741g(fArr4);
            canvas.drawCircle(f5, fArr4[1], 8.0f, this.mPaintKeyframes);
            float[] fArr5 = this.mPoints;
            Intrinsics.m151741g(fArr5);
            float[] fArr6 = this.mPoints;
            Intrinsics.m151741g(fArr6);
            float f6 = fArr5[fArr6.length - 2];
            float[] fArr7 = this.mPoints;
            Intrinsics.m151741g(fArr7);
            float[] fArr8 = this.mPoints;
            Intrinsics.m151741g(fArr8);
            canvas.drawCircle(f6, fArr7[fArr8.length - 1], 8.0f, this.mPaintKeyframes);
        }
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0019  */
    /* JADX INFO: renamed from: a */
    public final void m24242a(Canvas canvas, Motion motionController, int duration, int layoutWidth, int layoutHeight, boolean drawPath, boolean drawTicks) {
        this.mKeyFrameCount = motionController.m24536g(this.mKeyFramePoints, this.mPathMode, null);
        int i3 = duration / 16;
        float[] fArr = this.mPoints;
        if (fArr != null) {
            Intrinsics.m151741g(fArr);
            if (fArr.length != i3 * 2) {
                this.mPoints = new float[i3 * 2];
                this.mPath = new Path();
            }
        } else {
            this.mPoints = new float[i3 * 2];
            this.mPath = new Path();
        }
        int i4 = this.mShadowTranslate;
        canvas.translate(i4, i4);
        this.mPaint.setColor(this.mShadowColor);
        this.mFillPaint.setColor(this.mShadowColor);
        this.mPaintKeyframes.setColor(this.mShadowColor);
        this.mPaintGraph.setColor(this.mShadowColor);
        motionController.m24537h(this.mPoints, i3);
        if (drawPath) {
            m24237b(canvas);
        }
        if (drawTicks) {
            m24241f(canvas, 1, this.mKeyFrameCount, motionController, layoutWidth, layoutHeight);
        }
        this.mPaint.setColor(this.mRedColor);
        this.mPaintKeyframes.setColor(this.mKeyframeColor);
        this.mFillPaint.setColor(this.mKeyframeColor);
        this.mPaintGraph.setColor(this.mGraphColor);
        int i5 = this.mShadowTranslate;
        canvas.translate(-i5, -i5);
        if (drawPath) {
            m24237b(canvas);
        }
        if (drawTicks) {
            m24241f(canvas, 1, this.mKeyFrameCount, motionController, layoutWidth, layoutHeight);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m24243g(String text, Paint paint) {
        paint.getTextBounds(text, 0, text.length(), this.mBounds);
    }
}
