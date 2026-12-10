package com.squareup.picasso;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.io.FileNotFoundException;

/* JADX INFO: loaded from: classes2.dex */
class ResourceRequestHandler extends RequestHandler {

    /* JADX INFO: renamed from: a */
    private final Context f131135a;

    ResourceRequestHandler(Context context) {
        this.f131135a = context;
    }

    /* JADX INFO: renamed from: j */
    private static Bitmap m119649j(Resources resources, int i3, Request request) {
        BitmapFactory.Options optionsM119643d = RequestHandler.m119643d(request);
        if (RequestHandler.m119644g(optionsM119643d)) {
            BitmapFactory.decodeResource(resources, i3, optionsM119643d);
            RequestHandler.m119642b(request.f131088h, request.f131089i, optionsM119643d, request);
        }
        return BitmapFactory.decodeResource(resources, i3, optionsM119643d);
    }

    @Override // com.squareup.picasso.RequestHandler
    /* JADX INFO: renamed from: c */
    public boolean mo119512c(Request request) {
        if (request.f131085e != 0) {
            return true;
        }
        return "android.resource".equals(request.f131084d.getScheme());
    }

    @Override // com.squareup.picasso.RequestHandler
    /* JADX INFO: renamed from: f */
    public RequestHandler.Result mo119513f(Request request, int i3) throws FileNotFoundException {
        Resources resourcesM119676m = Utils.m119676m(this.f131135a, request);
        return new RequestHandler.Result(m119649j(resourcesM119676m, Utils.m119675l(resourcesM119676m, request), request), Picasso.LoadedFrom.DISK);
    }
}
