package com.squareup.picasso;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.provider.MediaStore;
import com.json.C14170v8;
import okio.Okio;

/* JADX INFO: loaded from: classes8.dex */
class MediaStoreRequestHandler extends ContentStreamRequestHandler {

    /* JADX INFO: renamed from: b */
    private static final String[] f130995b = {"orientation"};

    /* JADX INFO: loaded from: classes7.dex */
    enum PicassoKind {
        MICRO(3, 96, 96),
        MINI(1, 512, 384),
        FULL(2, -1, -1);


        /* JADX INFO: renamed from: b */
        final int f131000b;

        /* JADX INFO: renamed from: c */
        final int f131001c;

        /* JADX INFO: renamed from: d */
        final int f131002d;

        PicassoKind(int i3, int i4, int i5) {
            this.f131000b = i3;
            this.f131001c = i4;
            this.f131002d = i5;
        }
    }

    MediaStoreRequestHandler(Context context) {
        super(context);
    }

    /* JADX INFO: renamed from: k */
    static int m119580k(ContentResolver contentResolver, Uri uri) {
        Cursor cursorQuery = null;
        try {
            cursorQuery = contentResolver.query(uri, f130995b, null, null, null);
            if (cursorQuery != null && cursorQuery.moveToFirst()) {
                int i3 = cursorQuery.getInt(0);
                cursorQuery.close();
                return i3;
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return 0;
        } catch (RuntimeException unused) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return 0;
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: l */
    static PicassoKind m119581l(int i3, int i4) {
        PicassoKind picassoKind = PicassoKind.MICRO;
        if (i3 <= picassoKind.f131001c && i4 <= picassoKind.f131002d) {
            return picassoKind;
        }
        PicassoKind picassoKind2 = PicassoKind.MINI;
        return (i3 > picassoKind2.f131001c || i4 > picassoKind2.f131002d) ? PicassoKind.FULL : picassoKind2;
    }

    @Override // com.squareup.picasso.ContentStreamRequestHandler, com.squareup.picasso.RequestHandler
    /* JADX INFO: renamed from: c */
    public boolean mo119512c(Request request) {
        Uri uri = request.f131084d;
        return "content".equals(uri.getScheme()) && C14170v8.h.f104142I0.equals(uri.getAuthority());
    }

    @Override // com.squareup.picasso.ContentStreamRequestHandler, com.squareup.picasso.RequestHandler
    /* JADX INFO: renamed from: f */
    public RequestHandler.Result mo119513f(Request request, int i3) {
        Bitmap thumbnail;
        ContentResolver contentResolver = this.f130956a.getContentResolver();
        int iM119580k = m119580k(contentResolver, request.f131084d);
        String type = contentResolver.getType(request.f131084d);
        boolean z2 = type != null && type.startsWith("video/");
        if (request.m119620c()) {
            PicassoKind picassoKindM119581l = m119581l(request.f131088h, request.f131089i);
            if (!z2 && picassoKindM119581l == PicassoKind.FULL) {
                return new RequestHandler.Result(null, Okio.source(m119545j(request)), Picasso.LoadedFrom.DISK, iM119580k);
            }
            long id = ContentUris.parseId(request.f131084d);
            BitmapFactory.Options optionsM119643d = RequestHandler.m119643d(request);
            optionsM119643d.inJustDecodeBounds = true;
            RequestHandler.m119641a(request.f131088h, request.f131089i, picassoKindM119581l.f131001c, picassoKindM119581l.f131002d, optionsM119643d, request);
            if (z2) {
                thumbnail = MediaStore.Video.Thumbnails.getThumbnail(contentResolver, id, picassoKindM119581l == PicassoKind.FULL ? 1 : picassoKindM119581l.f131000b, optionsM119643d);
            } else {
                thumbnail = MediaStore.Images.Thumbnails.getThumbnail(contentResolver, id, picassoKindM119581l.f131000b, optionsM119643d);
            }
            if (thumbnail != null) {
                return new RequestHandler.Result(thumbnail, null, Picasso.LoadedFrom.DISK, iM119580k);
            }
        }
        return new RequestHandler.Result(null, Okio.source(m119545j(request)), Picasso.LoadedFrom.DISK, iM119580k);
    }
}
