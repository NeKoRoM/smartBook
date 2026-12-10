package com.squareup.picasso;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import com.json.C14170v8;
import okio.Okio;

/* JADX INFO: loaded from: classes.dex */
class AssetRequestHandler extends RequestHandler {

    /* JADX INFO: renamed from: d */
    private static final int f130922d = 22;

    /* JADX INFO: renamed from: a */
    private final Context f130923a;

    /* JADX INFO: renamed from: b */
    private final Object f130924b = new Object();

    /* JADX INFO: renamed from: c */
    private AssetManager f130925c;

    AssetRequestHandler(Context context) {
        this.f130923a = context;
    }

    /* JADX INFO: renamed from: j */
    static String m119511j(Request request) {
        return request.f131084d.toString().substring(f130922d);
    }

    @Override // com.squareup.picasso.RequestHandler
    /* JADX INFO: renamed from: c */
    public boolean mo119512c(Request request) {
        Uri uri = request.f131084d;
        return C14170v8.h.f104164b.equals(uri.getScheme()) && !uri.getPathSegments().isEmpty() && "android_asset".equals(uri.getPathSegments().get(0));
    }

    @Override // com.squareup.picasso.RequestHandler
    /* JADX INFO: renamed from: f */
    public RequestHandler.Result mo119513f(Request request, int i3) {
        if (this.f130925c == null) {
            synchronized (this.f130924b) {
                try {
                    if (this.f130925c == null) {
                        this.f130925c = this.f130923a.getAssets();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return new RequestHandler.Result(Okio.source(this.f130925c.open(m119511j(request))), Picasso.LoadedFrom.DISK);
    }
}
