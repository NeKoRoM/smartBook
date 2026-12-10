package com.caverock.androidsvg;

import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes14.dex */
public class SimpleAssetResolver extends SVGExternalFileResolver {

    /* JADX INFO: renamed from: b */
    private static final Set f68180b;

    /* JADX INFO: renamed from: a */
    private AssetManager f68181a;

    static {
        HashSet hashSet = new HashSet(8);
        f68180b = hashSet;
        hashSet.add("image/svg+xml");
        hashSet.add("image/jpeg");
        hashSet.add("image/png");
        hashSet.add("image/pjpeg");
        hashSet.add("image/gif");
        hashSet.add("image/bmp");
        hashSet.add("image/x-windows-bmp");
        hashSet.add("image/webp");
    }

    /* JADX INFO: renamed from: e */
    private String m60639e(String str) throws Throwable {
        Throwable th;
        InputStream inputStreamOpen;
        try {
            inputStreamOpen = this.f68181a.open(str);
            try {
                InputStreamReader inputStreamReader = new InputStreamReader(inputStreamOpen, Charset.forName(C16907C.UTF8_NAME));
                char[] cArr = new char[4096];
                StringBuilder sb = new StringBuilder();
                for (int i3 = inputStreamReader.read(cArr); i3 > 0; i3 = inputStreamReader.read(cArr)) {
                    sb.append(cArr, 0, i3);
                }
                String string = sb.toString();
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                    } catch (IOException unused) {
                    }
                }
                return string;
            } catch (IOException unused2) {
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                    } catch (IOException unused3) {
                    }
                }
                return null;
            } catch (Throwable th2) {
                th = th2;
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                    } catch (IOException unused4) {
                    }
                }
                throw th;
            }
        } catch (IOException unused5) {
            inputStreamOpen = null;
        } catch (Throwable th3) {
            th = th3;
            inputStreamOpen = null;
        }
    }

    @Override // com.caverock.androidsvg.SVGExternalFileResolver
    /* JADX INFO: renamed from: a */
    public boolean mo60477a(String str) {
        return f68180b.contains(str);
    }

    @Override // com.caverock.androidsvg.SVGExternalFileResolver
    /* JADX INFO: renamed from: b */
    public String mo60478b(String str) {
        Log.i("SimpleAssetResolver", "resolveCSSStyleSheet(" + str + ")");
        return m60639e(str);
    }

    @Override // com.caverock.androidsvg.SVGExternalFileResolver
    /* JADX INFO: renamed from: c */
    public Typeface mo60479c(String str, int i3, String str2) {
        Log.i("SimpleAssetResolver", "resolveFont(" + str + StringUtils.COMMA + i3 + StringUtils.COMMA + str2 + ")");
        try {
            try {
                return Typeface.createFromAsset(this.f68181a, str + ".ttf");
            } catch (RuntimeException unused) {
                return Typeface.createFromAsset(this.f68181a, str + ".otf");
            }
        } catch (RuntimeException unused2) {
            return null;
        }
    }

    @Override // com.caverock.androidsvg.SVGExternalFileResolver
    /* JADX INFO: renamed from: d */
    public Bitmap mo60480d(String str) {
        Log.i("SimpleAssetResolver", "resolveImage(" + str + ")");
        try {
            return BitmapFactory.decodeStream(this.f68181a.open(str));
        } catch (IOException unused) {
            return null;
        }
    }
}
