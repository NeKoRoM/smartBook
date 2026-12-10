package com.caverock.androidsvg;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Picture;
import android.graphics.drawable.PictureDrawable;
import android.net.Uri;
import android.os.AsyncTask;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes13.dex */
public class SVGImageView extends ImageView {

    /* JADX INFO: renamed from: d */
    private static Method f68023d;

    /* JADX INFO: renamed from: b */
    private SVG f68024b;

    /* JADX INFO: renamed from: c */
    private RenderOptions f68025c;

    /* JADX INFO: loaded from: classes6.dex */
    private class LoadResourceTask extends AsyncTask<Integer, Integer, SVG> {

        /* JADX INFO: renamed from: a */
        private Context f68026a;

        /* JADX INFO: renamed from: b */
        private int f68027b;

        LoadResourceTask(Context context, int i3) {
            this.f68026a = context;
            this.f68027b = i3;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public SVG doInBackground(Integer... numArr) {
            try {
                return SVG.m60302m(this.f68026a, this.f68027b);
            } catch (SVGParseException e3) {
                Log.e("SVGImageView", String.format("Error loading resource 0x%x: %s", Integer.valueOf(this.f68027b), e3.getMessage()));
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(SVG svg) {
            SVGImageView.this.f68024b = svg;
            SVGImageView.this.m60483c();
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    private class LoadURITask extends AsyncTask<InputStream, Integer, SVG> {
        private LoadURITask() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public SVG doInBackground(InputStream... inputStreamArr) {
            try {
                return SVG.m60301l(inputStreamArr[0]);
            } catch (SVGParseException e3) {
                Log.e("SVGImageView", "Parse error loading URI: " + e3.getMessage());
                try {
                    return null;
                } catch (IOException unused) {
                    return null;
                }
            } finally {
                try {
                    inputStreamArr[0].close();
                } catch (IOException unused2) {
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(SVG svg) {
            SVGImageView.this.f68024b = svg;
            SVGImageView.this.m60483c();
        }
    }

    static {
        try {
            f68023d = View.class.getMethod("setLayerType", Integer.TYPE, Paint.class);
        } catch (NoSuchMethodException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m60483c() {
        SVG svg = this.f68024b;
        if (svg == null) {
            return;
        }
        Picture pictureM60319u = svg.m60319u(this.f68025c);
        m60486f();
        setImageDrawable(new PictureDrawable(pictureM60319u));
    }

    /* JADX INFO: renamed from: d */
    private boolean m60484d(String str) {
        try {
            new LoadURITask().execute(getContext().getAssets().open(str));
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: e */
    private boolean m60485e(Uri uri) {
        try {
            new LoadURITask().execute(getContext().getContentResolver().openInputStream(uri));
            return true;
        } catch (FileNotFoundException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: f */
    private void m60486f() {
        if (f68023d == null) {
            return;
        }
        try {
            f68023d.invoke(this, Integer.valueOf(View.class.getField("LAYER_TYPE_SOFTWARE").getInt(new View(getContext()))), null);
        } catch (Exception e3) {
            Log.w("SVGImageView", "Unexpected failure calling setLayerType", e3);
        }
    }

    private void setFromString(String str) {
        try {
            this.f68024b = SVG.m60304o(str);
            m60483c();
        } catch (SVGParseException unused) {
            Log.e("SVGImageView", "Could not find SVG at: " + str);
        }
    }

    public void setCSS(String str) {
        this.f68025c.m60289a(str);
        m60483c();
    }

    public void setImageAsset(String str) {
        if (m60484d(str)) {
            return;
        }
        Log.e("SVGImageView", "File not found: " + str);
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i3) {
        new LoadResourceTask(getContext(), i3).execute(new Integer[0]);
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        if (m60485e(uri)) {
            return;
        }
        Log.e("SVGImageView", "File not found: " + uri);
    }

    public void setSVG(SVG svg) {
        if (svg == null) {
            throw new IllegalArgumentException("Null value passed to setSVG()");
        }
        this.f68024b = svg;
        m60483c();
    }
}
