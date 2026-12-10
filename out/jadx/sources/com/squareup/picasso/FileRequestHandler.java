package com.squareup.picasso;

import android.content.Context;
import android.net.Uri;
import androidx.exifinterface.media.ExifInterface;
import com.json.C14170v8;
import okio.Okio;

/* JADX INFO: loaded from: classes8.dex */
class FileRequestHandler extends ContentStreamRequestHandler {
    FileRequestHandler(Context context) {
        super(context);
    }

    /* JADX INFO: renamed from: k */
    static int m119573k(Uri uri) {
        return new ExifInterface(uri.getPath()).m30720c("Orientation", 1);
    }

    @Override // com.squareup.picasso.ContentStreamRequestHandler, com.squareup.picasso.RequestHandler
    /* JADX INFO: renamed from: c */
    public boolean mo119512c(Request request) {
        return C14170v8.h.f104164b.equals(request.f131084d.getScheme());
    }

    @Override // com.squareup.picasso.ContentStreamRequestHandler, com.squareup.picasso.RequestHandler
    /* JADX INFO: renamed from: f */
    public RequestHandler.Result mo119513f(Request request, int i3) {
        return new RequestHandler.Result(null, Okio.source(m119545j(request)), Picasso.LoadedFrom.DISK, m119573k(request.f131084d));
    }
}
