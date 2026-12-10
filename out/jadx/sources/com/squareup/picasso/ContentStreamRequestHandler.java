package com.squareup.picasso;

import android.content.Context;
import java.io.InputStream;
import okio.Okio;

/* JADX INFO: loaded from: classes7.dex */
class ContentStreamRequestHandler extends RequestHandler {

    /* JADX INFO: renamed from: a */
    final Context f130956a;

    ContentStreamRequestHandler(Context context) {
        this.f130956a = context;
    }

    @Override // com.squareup.picasso.RequestHandler
    /* JADX INFO: renamed from: c */
    public boolean mo119512c(Request request) {
        return "content".equals(request.f131084d.getScheme());
    }

    @Override // com.squareup.picasso.RequestHandler
    /* JADX INFO: renamed from: f */
    public RequestHandler.Result mo119513f(Request request, int i3) {
        return new RequestHandler.Result(Okio.source(m119545j(request)), Picasso.LoadedFrom.DISK);
    }

    /* JADX INFO: renamed from: j */
    InputStream m119545j(Request request) {
        return this.f130956a.getContentResolver().openInputStream(request.f131084d);
    }
}
