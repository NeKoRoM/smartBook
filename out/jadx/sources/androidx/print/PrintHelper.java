package androidx.print;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.pdf.PdfDocument;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.print.PageRange;
import android.print.PrintAttributes;
import android.print.PrintDocumentAdapter;
import android.print.PrintDocumentInfo;
import android.print.pdf.PrintedPdfDocument;
import android.util.Log;
import androidx.annotation.RequiresApi;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes6.dex */
public final class PrintHelper {

    /* JADX INFO: renamed from: e */
    static final boolean f46164e;

    /* JADX INFO: renamed from: f */
    static final boolean f46165f;

    /* JADX INFO: renamed from: a */
    final Context f46166a;

    /* JADX INFO: renamed from: b */
    BitmapFactory.Options f46167b;

    /* JADX INFO: renamed from: c */
    final Object f46168c;

    /* JADX INFO: renamed from: d */
    int f46169d;

    /* JADX INFO: loaded from: classes9.dex */
    public interface OnPrintFinishCallback {
        void onFinish();
    }

    /* JADX INFO: loaded from: classes9.dex */
    @RequiresApi
    private class PrintBitmapAdapter extends PrintDocumentAdapter {

        /* JADX INFO: renamed from: a */
        private final String f46178a;

        /* JADX INFO: renamed from: b */
        private final int f46179b;

        /* JADX INFO: renamed from: c */
        private final Bitmap f46180c;

        /* JADX INFO: renamed from: d */
        private final OnPrintFinishCallback f46181d;

        /* JADX INFO: renamed from: e */
        private PrintAttributes f46182e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ PrintHelper f46183f;

        @Override // android.print.PrintDocumentAdapter
        public void onFinish() {
            OnPrintFinishCallback onPrintFinishCallback = this.f46181d;
            if (onPrintFinishCallback != null) {
                onPrintFinishCallback.onFinish();
            }
        }

        @Override // android.print.PrintDocumentAdapter
        public void onLayout(PrintAttributes printAttributes, PrintAttributes printAttributes2, CancellationSignal cancellationSignal, PrintDocumentAdapter.LayoutResultCallback layoutResultCallback, Bundle bundle) {
            this.f46182e = printAttributes2;
            layoutResultCallback.onLayoutFinished(new PrintDocumentInfo.Builder(this.f46178a).setContentType(1).setPageCount(1).build(), !printAttributes2.equals(printAttributes));
        }

        @Override // android.print.PrintDocumentAdapter
        public void onWrite(PageRange[] pageRangeArr, ParcelFileDescriptor parcelFileDescriptor, CancellationSignal cancellationSignal, PrintDocumentAdapter.WriteResultCallback writeResultCallback) {
            this.f46183f.m39181g(this.f46182e, this.f46179b, this.f46180c, parcelFileDescriptor, cancellationSignal, writeResultCallback);
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    @RequiresApi
    private class PrintUriAdapter extends PrintDocumentAdapter {

        /* JADX INFO: renamed from: a */
        final String f46184a;

        /* JADX INFO: renamed from: b */
        final Uri f46185b;

        /* JADX INFO: renamed from: c */
        final OnPrintFinishCallback f46186c;

        /* JADX INFO: renamed from: d */
        final int f46187d;

        /* JADX INFO: renamed from: e */
        PrintAttributes f46188e;

        /* JADX INFO: renamed from: f */
        AsyncTask f46189f;

        /* JADX INFO: renamed from: g */
        Bitmap f46190g;

        /* JADX INFO: renamed from: h */
        final /* synthetic */ PrintHelper f46191h;

        /* JADX INFO: renamed from: a */
        void m39184a() {
            synchronized (this.f46191h.f46168c) {
                try {
                    BitmapFactory.Options options = this.f46191h.f46167b;
                    if (options != null) {
                        if (Build.VERSION.SDK_INT < 24) {
                            options.requestCancelDecode();
                        }
                        this.f46191h.f46167b = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // android.print.PrintDocumentAdapter
        public void onFinish() {
            super.onFinish();
            m39184a();
            AsyncTask asyncTask = this.f46189f;
            if (asyncTask != null) {
                asyncTask.cancel(true);
            }
            OnPrintFinishCallback onPrintFinishCallback = this.f46186c;
            if (onPrintFinishCallback != null) {
                onPrintFinishCallback.onFinish();
            }
            Bitmap bitmap = this.f46190g;
            if (bitmap != null) {
                bitmap.recycle();
                this.f46190g = null;
            }
        }

        @Override // android.print.PrintDocumentAdapter
        public void onLayout(final PrintAttributes printAttributes, final PrintAttributes printAttributes2, final CancellationSignal cancellationSignal, final PrintDocumentAdapter.LayoutResultCallback layoutResultCallback, Bundle bundle) {
            synchronized (this) {
                this.f46188e = printAttributes2;
            }
            if (cancellationSignal.isCanceled()) {
                layoutResultCallback.onLayoutCancelled();
            } else if (this.f46190g != null) {
                layoutResultCallback.onLayoutFinished(new PrintDocumentInfo.Builder(this.f46184a).setContentType(1).setPageCount(1).build(), !printAttributes2.equals(printAttributes));
            } else {
                this.f46189f = new AsyncTask<Uri, Boolean, Bitmap>() { // from class: androidx.print.PrintHelper.PrintUriAdapter.1
                    /* JADX INFO: Access modifiers changed from: protected */
                    @Override // android.os.AsyncTask
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public Bitmap doInBackground(Uri... uriArr) {
                        try {
                            PrintUriAdapter printUriAdapter = PrintUriAdapter.this;
                            return printUriAdapter.f46191h.m39180f(printUriAdapter.f46185b);
                        } catch (FileNotFoundException unused) {
                            return null;
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: protected */
                    @Override // android.os.AsyncTask
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public void onCancelled(Bitmap bitmap) {
                        layoutResultCallback.onLayoutCancelled();
                        PrintUriAdapter.this.f46189f = null;
                    }

                    /* JADX INFO: Access modifiers changed from: protected */
                    @Override // android.os.AsyncTask
                    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                    public void onPostExecute(Bitmap bitmap) {
                        PrintAttributes.MediaSize mediaSize;
                        super.onPostExecute(bitmap);
                        if (bitmap != null && (!PrintHelper.f46164e || PrintUriAdapter.this.f46191h.f46169d == 0)) {
                            synchronized (this) {
                                mediaSize = PrintUriAdapter.this.f46188e.getMediaSize();
                            }
                            if (mediaSize != null && mediaSize.isPortrait() != PrintHelper.m39178d(bitmap)) {
                                Matrix matrix = new Matrix();
                                matrix.postRotate(90.0f);
                                bitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                            }
                        }
                        PrintUriAdapter.this.f46190g = bitmap;
                        if (bitmap != null) {
                            layoutResultCallback.onLayoutFinished(new PrintDocumentInfo.Builder(PrintUriAdapter.this.f46184a).setContentType(1).setPageCount(1).build(), true ^ printAttributes2.equals(printAttributes));
                        } else {
                            layoutResultCallback.onLayoutFailed(null);
                        }
                        PrintUriAdapter.this.f46189f = null;
                    }

                    @Override // android.os.AsyncTask
                    protected void onPreExecute() {
                        cancellationSignal.setOnCancelListener(new CancellationSignal.OnCancelListener() { // from class: androidx.print.PrintHelper.PrintUriAdapter.1.1
                            @Override // android.os.CancellationSignal.OnCancelListener
                            public void onCancel() {
                                PrintUriAdapter.this.m39184a();
                                cancel(false);
                            }
                        });
                    }
                }.execute(new Uri[0]);
            }
        }

        @Override // android.print.PrintDocumentAdapter
        public void onWrite(PageRange[] pageRangeArr, ParcelFileDescriptor parcelFileDescriptor, CancellationSignal cancellationSignal, PrintDocumentAdapter.WriteResultCallback writeResultCallback) {
            this.f46191h.m39181g(this.f46188e, this.f46187d, this.f46190g, parcelFileDescriptor, cancellationSignal, writeResultCallback);
        }
    }

    static {
        int i3 = Build.VERSION.SDK_INT;
        f46164e = i3 > 23;
        f46165f = i3 != 23;
    }

    /* JADX INFO: renamed from: a */
    static Bitmap m39175a(Bitmap bitmap, int i3) {
        if (i3 != 1) {
            return bitmap;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(0.0f);
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        canvas.setBitmap(null);
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: b */
    private static PrintAttributes.Builder m39176b(PrintAttributes printAttributes) {
        PrintAttributes.Builder minMargins = new PrintAttributes.Builder().setMediaSize(printAttributes.getMediaSize()).setResolution(printAttributes.getResolution()).setMinMargins(printAttributes.getMinMargins());
        if (printAttributes.getColorMode() != 0) {
            minMargins.setColorMode(printAttributes.getColorMode());
        }
        if (Build.VERSION.SDK_INT >= 23 && printAttributes.getDuplexMode() != 0) {
            minMargins.setDuplexMode(printAttributes.getDuplexMode());
        }
        return minMargins;
    }

    /* JADX INFO: renamed from: c */
    static Matrix m39177c(int i3, int i4, RectF rectF, int i5) {
        Matrix matrix = new Matrix();
        float f3 = i3;
        float fWidth = rectF.width() / f3;
        float fMax = i5 == 2 ? Math.max(fWidth, rectF.height() / i4) : Math.min(fWidth, rectF.height() / i4);
        matrix.postScale(fMax, fMax);
        matrix.postTranslate((rectF.width() - (f3 * fMax)) / 2.0f, (rectF.height() - (i4 * fMax)) / 2.0f);
        return matrix;
    }

    /* JADX INFO: renamed from: d */
    static boolean m39178d(Bitmap bitmap) {
        return bitmap.getWidth() <= bitmap.getHeight();
    }

    /* JADX INFO: renamed from: e */
    private Bitmap m39179e(Uri uri, BitmapFactory.Options options) throws Throwable {
        Context context;
        if (uri == null || (context = this.f46166a) == null) {
            throw new IllegalArgumentException("bad argument to loadBitmap");
        }
        InputStream inputStream = null;
        try {
            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            try {
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options);
                if (inputStreamOpenInputStream != null) {
                    try {
                        inputStreamOpenInputStream.close();
                    } catch (IOException e3) {
                        Log.w("PrintHelper", "close fail ", e3);
                    }
                }
                return bitmapDecodeStream;
            } catch (Throwable th) {
                th = th;
                inputStream = inputStreamOpenInputStream;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException e4) {
                        Log.w("PrintHelper", "close fail ", e4);
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: f */
    Bitmap m39180f(Uri uri) throws Throwable {
        BitmapFactory.Options options;
        if (uri == null || this.f46166a == null) {
            throw new IllegalArgumentException("bad argument to getScaledBitmap");
        }
        BitmapFactory.Options options2 = new BitmapFactory.Options();
        options2.inJustDecodeBounds = true;
        m39179e(uri, options2);
        int i3 = options2.outWidth;
        int i4 = options2.outHeight;
        if (i3 > 0 && i4 > 0) {
            int iMax = Math.max(i3, i4);
            int i5 = 1;
            while (iMax > 3500) {
                iMax >>>= 1;
                i5 <<= 1;
            }
            if (i5 > 0 && Math.min(i3, i4) / i5 > 0) {
                synchronized (this.f46168c) {
                    options = new BitmapFactory.Options();
                    this.f46167b = options;
                    options.inMutable = true;
                    options.inSampleSize = i5;
                }
                try {
                    Bitmap bitmapM39179e = m39179e(uri, options);
                    synchronized (this.f46168c) {
                        this.f46167b = null;
                    }
                    return bitmapM39179e;
                } catch (Throwable th) {
                    synchronized (this.f46168c) {
                        this.f46167b = null;
                        throw th;
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    void m39181g(final PrintAttributes printAttributes, final int i3, final Bitmap bitmap, final ParcelFileDescriptor parcelFileDescriptor, final CancellationSignal cancellationSignal, final PrintDocumentAdapter.WriteResultCallback writeResultCallback) {
        final PrintAttributes printAttributesBuild = f46165f ? printAttributes : m39176b(printAttributes).setMinMargins(new PrintAttributes.Margins(0, 0, 0, 0)).build();
        new AsyncTask<Void, Void, Throwable>() { // from class: androidx.print.PrintHelper.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Throwable doInBackground(Void... voidArr) {
                RectF rectF;
                try {
                    if (cancellationSignal.isCanceled()) {
                        return null;
                    }
                    PrintedPdfDocument printedPdfDocument = new PrintedPdfDocument(PrintHelper.this.f46166a, printAttributesBuild);
                    Bitmap bitmapM39175a = PrintHelper.m39175a(bitmap, printAttributesBuild.getColorMode());
                    if (cancellationSignal.isCanceled()) {
                        return null;
                    }
                    try {
                        PdfDocument.Page pageStartPage = printedPdfDocument.startPage(1);
                        boolean z2 = PrintHelper.f46165f;
                        if (z2) {
                            rectF = new RectF(pageStartPage.getInfo().getContentRect());
                        } else {
                            PrintedPdfDocument printedPdfDocument2 = new PrintedPdfDocument(PrintHelper.this.f46166a, printAttributes);
                            PdfDocument.Page pageStartPage2 = printedPdfDocument2.startPage(1);
                            RectF rectF2 = new RectF(pageStartPage2.getInfo().getContentRect());
                            printedPdfDocument2.finishPage(pageStartPage2);
                            printedPdfDocument2.close();
                            rectF = rectF2;
                        }
                        Matrix matrixM39177c = PrintHelper.m39177c(bitmapM39175a.getWidth(), bitmapM39175a.getHeight(), rectF, i3);
                        if (!z2) {
                            matrixM39177c.postTranslate(rectF.left, rectF.top);
                            pageStartPage.getCanvas().clipRect(rectF);
                        }
                        pageStartPage.getCanvas().drawBitmap(bitmapM39175a, matrixM39177c, null);
                        printedPdfDocument.finishPage(pageStartPage);
                        if (cancellationSignal.isCanceled()) {
                            return null;
                        }
                        printedPdfDocument.writeTo(new FileOutputStream(parcelFileDescriptor.getFileDescriptor()));
                        return null;
                    } finally {
                        printedPdfDocument.close();
                        ParcelFileDescriptor parcelFileDescriptor2 = parcelFileDescriptor;
                        if (parcelFileDescriptor2 != null) {
                            try {
                                parcelFileDescriptor2.close();
                            } catch (IOException unused) {
                            }
                        }
                        if (bitmapM39175a != bitmap) {
                            bitmapM39175a.recycle();
                        }
                    }
                } catch (Throwable th) {
                    return th;
                }
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void onPostExecute(Throwable th) {
                if (cancellationSignal.isCanceled()) {
                    writeResultCallback.onWriteCancelled();
                } else if (th == null) {
                    writeResultCallback.onWriteFinished(new PageRange[]{PageRange.ALL_PAGES});
                } else {
                    Log.e("PrintHelper", "Error writing printed content", th);
                    writeResultCallback.onWriteFailed(null);
                }
            }
        }.execute(new Void[0]);
    }
}
