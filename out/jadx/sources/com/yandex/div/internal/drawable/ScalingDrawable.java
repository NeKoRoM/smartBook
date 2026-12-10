package com.yandex.div.internal.drawable;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Picture;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u0001:\u0003NOPB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001a\u001a\u00020\u00042\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\"\u0010&\u001a\u00020 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010-\u001a\u00020'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b(\u0010,R\"\u00104\u001a\u00020.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b/\u00103R\u0018\u00106\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u00105R\u0018\u00108\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u00107R\u0014\u0010;\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010:R\u0016\u0010?\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010C\u001a\u00020@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010G\u001a\u00020D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010I\u001a\u00020D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010FR\u0016\u0010K\u001a\u00020D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010FR\u0016\u0010M\u001a\u00020D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010F¨\u0006Q"}, m150671d2 = {"Lcom/yandex/div/internal/drawable/ScalingDrawable;", "Landroid/graphics/drawable/Drawable;", "<init>", "()V", "", "a", "", "value", "setAlpha", "(I)V", "getOpacity", "()I", "Landroid/graphics/Bitmap;", "bitmap", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/graphics/Bitmap;)V", "Landroid/graphics/Picture;", "picture", "f", "(Landroid/graphics/Picture;)V", "Landroid/graphics/Rect;", "bounds", "onBoundsChange", "(Landroid/graphics/Rect;)V", "Landroid/graphics/ColorFilter;", "colorFilter", "setColorFilter", "(Landroid/graphics/ColorFilter;)V", "Landroid/graphics/Canvas;", "canvas", "draw", "(Landroid/graphics/Canvas;)V", "Lcom/yandex/div/internal/drawable/ScalingDrawable$ScaleType;", "Lcom/yandex/div/internal/drawable/ScalingDrawable$ScaleType;", "getCustomScaleType", "()Lcom/yandex/div/internal/drawable/ScalingDrawable$ScaleType;", "e", "(Lcom/yandex/div/internal/drawable/ScalingDrawable$ScaleType;)V", "customScaleType", "Lcom/yandex/div/internal/drawable/ScalingDrawable$AlignmentHorizontal;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div/internal/drawable/ScalingDrawable$AlignmentHorizontal;", "getAlignmentHorizontal", "()Lcom/yandex/div/internal/drawable/ScalingDrawable$AlignmentHorizontal;", "(Lcom/yandex/div/internal/drawable/ScalingDrawable$AlignmentHorizontal;)V", "alignmentHorizontal", "Lcom/yandex/div/internal/drawable/ScalingDrawable$AlignmentVertical;", "c", "Lcom/yandex/div/internal/drawable/ScalingDrawable$AlignmentVertical;", "getAlignmentVertical", "()Lcom/yandex/div/internal/drawable/ScalingDrawable$AlignmentVertical;", "(Lcom/yandex/div/internal/drawable/ScalingDrawable$AlignmentVertical;)V", "alignmentVertical", "Landroid/graphics/Bitmap;", "originalBitmap", "Landroid/graphics/Picture;", "originalPicture", "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "paint", "Landroid/graphics/Matrix;", "g", "Landroid/graphics/Matrix;", "thumbTransformMatrix", "", "h", "Z", "isDirtyRect", "", "i", "F", "xScale", "j", "yScale", CampaignEx.JSON_KEY_AD_K, "xTranslate", "l", "yTranslate", "AlignmentHorizontal", "AlignmentVertical", "ScaleType", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class ScalingDrawable extends Drawable {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private Bitmap originalBitmap;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private Picture originalPicture;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private boolean isDirtyRect;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private float xTranslate;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private float yTranslate;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private ScaleType customScaleType = ScaleType.NO_SCALE;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private AlignmentHorizontal alignmentHorizontal = AlignmentHorizontal.LEFT;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private AlignmentVertical alignmentVertical = AlignmentVertical.TOP;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Paint paint = new Paint(3);

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private Matrix thumbTransformMatrix = new Matrix();

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private float xScale = 1.0f;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private float yScale = 1.0f;

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m150671d2 = {"Lcom/yandex/div/internal/drawable/ScalingDrawable$AlignmentHorizontal;", "", "<init>", "(Ljava/lang/String;I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public enum AlignmentHorizontal {
        LEFT,
        CENTER,
        RIGHT
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m150671d2 = {"Lcom/yandex/div/internal/drawable/ScalingDrawable$AlignmentVertical;", "", "<init>", "(Ljava/lang/String;I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public enum AlignmentVertical {
        TOP,
        CENTER,
        BOTTOM
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m150671d2 = {"Lcom/yandex/div/internal/drawable/ScalingDrawable$ScaleType;", "", "<init>", "(Ljava/lang/String;I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "f", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public enum ScaleType {
        NO_SCALE,
        FIT,
        FILL,
        STRETCH
    }

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f135581a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f135582b;

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ int[] f135583c;

        static {
            int[] iArr = new int[ScaleType.values().length];
            try {
                iArr[ScaleType.FILL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ScaleType.FIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ScaleType.NO_SCALE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f135581a = iArr;
            int[] iArr2 = new int[AlignmentHorizontal.values().length];
            try {
                iArr2[AlignmentHorizontal.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[AlignmentHorizontal.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            f135582b = iArr2;
            int[] iArr3 = new int[AlignmentVertical.values().length];
            try {
                iArr3[AlignmentVertical.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[AlignmentVertical.BOTTOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            f135583c = iArr3;
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m123334a() {
        this.isDirtyRect = true;
        invalidateSelf();
    }

    /* JADX INFO: renamed from: b */
    public final void m123335b(AlignmentHorizontal alignmentHorizontal) {
        Intrinsics.m151744j(alignmentHorizontal, "<set-?>");
        this.alignmentHorizontal = alignmentHorizontal;
    }

    /* JADX INFO: renamed from: c */
    public final void m123336c(AlignmentVertical alignmentVertical) {
        Intrinsics.m151744j(alignmentVertical, "<set-?>");
        this.alignmentVertical = alignmentVertical;
    }

    /* JADX INFO: renamed from: d */
    public final void m123337d(Bitmap bitmap) {
        Intrinsics.m151744j(bitmap, "bitmap");
        this.originalBitmap = bitmap;
        this.originalPicture = null;
        m123334a();
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00bb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x00be  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c4  */
    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int width;
        int height;
        float f3;
        float f4;
        float f5;
        int i3;
        float f6;
        float f7;
        Intrinsics.m151744j(canvas, "canvas");
        canvas.save();
        Bitmap bitmap = this.originalBitmap;
        if (bitmap != null) {
            width = bitmap.getWidth();
        } else {
            Picture picture = this.originalPicture;
            width = picture != null ? picture.getWidth() : 0;
        }
        Bitmap bitmap2 = this.originalBitmap;
        if (bitmap2 != null) {
            height = bitmap2.getHeight();
        } else {
            Picture picture2 = this.originalPicture;
            height = picture2 != null ? picture2.getHeight() : 0;
        }
        if (height <= 0 || width <= 0) {
            Bitmap bitmap3 = this.originalBitmap;
            if (bitmap3 != null) {
                canvas.drawBitmap(bitmap3, this.thumbTransformMatrix, this.paint);
            }
            Picture picture3 = this.originalPicture;
            if (picture3 != null) {
                canvas.drawPicture(picture3);
            }
            canvas.restore();
            return;
        }
        if (this.isDirtyRect) {
            float fWidth = getBounds().width();
            float fHeight = getBounds().height();
            float f8 = width;
            this.xScale = fWidth / f8;
            float f9 = height;
            this.yScale = fHeight / f9;
            int i4 = WhenMappings.f135581a[this.customScaleType.ordinal()];
            if (i4 == 1) {
                float fC = RangesKt.m151902c(this.xScale, this.yScale);
                this.xScale = fC;
                this.yScale = fC;
            } else if (i4 == 2) {
                float fG = RangesKt.m151906g(this.xScale, this.yScale);
                this.xScale = fG;
                this.yScale = fG;
            } else if (i4 == 3) {
                this.xScale = 1.0f;
                this.yScale = 1.0f;
            }
            float f10 = f8 * this.xScale;
            float f11 = f9 * this.yScale;
            int i5 = WhenMappings.f135582b[this.alignmentHorizontal.ordinal()];
            float f12 = 0.0f;
            if (i5 != 1) {
                if (i5 != 2) {
                    f5 = 0.0f;
                } else {
                    f3 = fWidth - f10;
                    f4 = this.xScale;
                }
                this.xTranslate = f5;
                i3 = WhenMappings.f135583c[this.alignmentVertical.ordinal()];
                if (i3 != 1) {
                    if (i3 == 2) {
                        f6 = fHeight - f11;
                        f7 = this.yScale;
                    }
                    this.yTranslate = f12;
                    this.isDirtyRect = false;
                } else {
                    f6 = (fHeight - f11) / 2;
                    f7 = this.yScale;
                }
                f12 = f6 / f7;
                this.yTranslate = f12;
                this.isDirtyRect = false;
            } else {
                f3 = (fWidth - f10) / 2;
                f4 = this.xScale;
            }
            f5 = f3 / f4;
            this.xTranslate = f5;
            i3 = WhenMappings.f135583c[this.alignmentVertical.ordinal()];
            if (i3 != 1) {
                if (i3 == 2) {
                    f6 = fHeight - f11;
                    f7 = this.yScale;
                }
                this.yTranslate = f12;
                this.isDirtyRect = false;
            } else {
                f6 = (fHeight - f11) / 2;
                f7 = this.yScale;
            }
            f12 = f6 / f7;
            this.yTranslate = f12;
            this.isDirtyRect = false;
        }
        canvas.scale(this.xScale, this.yScale);
        canvas.translate(this.xTranslate, this.yTranslate);
        Bitmap bitmap4 = this.originalBitmap;
        if (bitmap4 != null) {
            canvas.drawBitmap(bitmap4, this.thumbTransformMatrix, this.paint);
        }
        Picture picture4 = this.originalPicture;
        if (picture4 != null) {
            canvas.drawPicture(picture4);
        }
        canvas.restore();
    }

    /* JADX INFO: renamed from: e */
    public final void m123338e(ScaleType scaleType) {
        Intrinsics.m151744j(scaleType, "<set-?>");
        this.customScaleType = scaleType;
    }

    /* JADX INFO: renamed from: f */
    public final void m123339f(Picture picture) {
        Intrinsics.m151744j(picture, "picture");
        this.originalPicture = picture;
        this.originalBitmap = null;
        m123334a();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.paint.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect bounds) {
        Intrinsics.m151744j(bounds, "bounds");
        super.onBoundsChange(bounds);
        m123334a();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int value) {
        this.paint.setAlpha(value);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
