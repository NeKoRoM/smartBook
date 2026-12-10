package com.p346my.target;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.Base64;

/* JADX INFO: renamed from: com.my.target.g0 */
/* JADX INFO: loaded from: classes10.dex */
public abstract class AbstractC17803g0 {
    /* JADX INFO: renamed from: a */
    public static Bitmap m116819a(int i3) {
        Bitmap bitmapCreateBitmap;
        try {
            bitmapCreateBitmap = Bitmap.createBitmap(i3, i3, Bitmap.Config.ARGB_8888);
        } catch (OutOfMemoryError unused) {
            AbstractC17864ja.m117087a("BaseResources: Cannot build icon - OOME");
            bitmapCreateBitmap = null;
        }
        if (bitmapCreateBitmap == null) {
            return null;
        }
        float f3 = i3;
        float f4 = f3 / 100.0f;
        Paint paint = new Paint();
        paint.setColor(0);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        float f5 = 3.0f * f4;
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setColor(-2013265920);
        canvas.drawOval(new RectF(0.0f, 0.0f, f3, f3), paint2);
        Paint paint3 = new Paint();
        paint3.setAntiAlias(true);
        paint3.setStyle(style);
        paint3.setStrokeWidth(f5);
        paint3.setColor(-1);
        float f6 = i3 / 2;
        canvas.drawCircle(f6, f6, f6 - (f5 / 2.0f), paint3);
        paint.setStrokeWidth(f5);
        paint.setColor(-1);
        paint.setAntiAlias(true);
        Path path = new Path();
        path.setFillType(Path.FillType.EVEN_ODD);
        float f7 = 33.0f * f4;
        path.moveTo(f7, f7);
        float f8 = 66.0f * f4;
        path.lineTo(f8, f8);
        path.moveTo(f7, f8);
        float f9 = 50.0f * f4;
        path.lineTo(f9, f9);
        path.moveTo(55.0f * f4, f4 * 45.0f);
        path.lineTo(f8, f7);
        path.close();
        canvas.drawPath(path, paint);
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: a */
    public static Bitmap m116820a(int i3, int i4) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i3, i3, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setStrokeWidth(i4);
        paint.setAntiAlias(true);
        paint.setColor(-7829368);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setStyle(Paint.Style.STROKE);
        float f3 = i3;
        canvas.drawLine(0.0f, 0.0f, f3, f3, paint);
        canvas.drawLine(0.0f, f3, f3, 0.0f, paint);
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: a */
    public static Bitmap m116821a(Context context) {
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        int iM117156a = C17881ka.m117156a(1, context);
        int i3 = iM117156a * 20;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i3, i3, config);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setStrokeWidth(iM117156a * 2);
        paint.setAntiAlias(true);
        paint.setColor(-5131855);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStyle(Paint.Style.STROKE);
        Path path = new Path();
        path.setFillType(Path.FillType.EVEN_ODD);
        float f3 = iM117156a * 7;
        path.moveTo(iM117156a, f3);
        path.lineTo(iM117156a * 10, iM117156a * 14);
        path.lineTo(iM117156a * 19, f3);
        canvas.drawPath(path, paint);
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: b */
    public static Bitmap m116822b(Context context) {
        byte[] bArrDecode = Base64.decode("iVBORw0KGgoAAAANSUhEUgAAAGAAAABgCAQAAABIkb+zAAAAAmJLR0QAAKqNIzIAAAAJcEhZcwAACxMAAAsTAQCanBgAAAAHdElNRQfgAR0KGztQKbC4AAAA8UlEQVR42u2aQQ6EMAzE6IhH8wR+DfeVoCAySRfs82plQ0FNxTQBAAAAAMBXab0frFut4NIeBFTLX4lo4+ufJ+i1z8BI1//sHvz9HSCAAAIIIIAAAiqZo/bl0Vzdi7GECCCAAAJGDlg392wtr77/eEBufXeC/PreBGXoOxOUo+9LUJa+K0F5+p4EZeo7EpSrH5+gbP3oBOXrxyaoQj8yQTX6cQmq0o9KUJ1+TML89A+Ozot+1VznSkxkBBBAAAEEEEAAAQQQ4J8HeqPH3f3+UDMxS4iAgDXt5cVf7iruvVJx/Tuv0aWN//k9AAAAAAB8lx0xVUXCRDTw+wAAAABJRU5ErkJggg==", 0);
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inDensity = 640;
        options.inTargetDensity = C17881ka.m117168b();
        return BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options);
    }
}
