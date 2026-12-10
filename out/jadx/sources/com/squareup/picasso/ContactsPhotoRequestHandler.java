package com.squareup.picasso;

import android.content.ContentResolver;
import android.content.Context;
import android.content.UriMatcher;
import android.net.Uri;
import android.provider.ContactsContract;
import java.io.InputStream;
import okio.Okio;

/* JADX INFO: loaded from: classes12.dex */
class ContactsPhotoRequestHandler extends RequestHandler {

    /* JADX INFO: renamed from: b */
    private static final UriMatcher f130954b;

    /* JADX INFO: renamed from: a */
    private final Context f130955a;

    static {
        UriMatcher uriMatcher = new UriMatcher(-1);
        f130954b = uriMatcher;
        uriMatcher.addURI("com.android.contacts", "contacts/lookup/*/#", 1);
        uriMatcher.addURI("com.android.contacts", "contacts/lookup/*", 1);
        uriMatcher.addURI("com.android.contacts", "contacts/#/photo", 2);
        uriMatcher.addURI("com.android.contacts", "contacts/#", 3);
        uriMatcher.addURI("com.android.contacts", "display_photo/#", 4);
    }

    ContactsPhotoRequestHandler(Context context) {
        this.f130955a = context;
    }

    /* JADX INFO: renamed from: j */
    private InputStream m119544j(Request request) {
        ContentResolver contentResolver = this.f130955a.getContentResolver();
        Uri uriLookupContact = request.f131084d;
        int iMatch = f130954b.match(uriLookupContact);
        if (iMatch != 1) {
            if (iMatch != 2) {
                if (iMatch != 3) {
                    if (iMatch != 4) {
                        throw new IllegalStateException("Invalid uri: " + uriLookupContact);
                    }
                }
            }
            return contentResolver.openInputStream(uriLookupContact);
        }
        uriLookupContact = ContactsContract.Contacts.lookupContact(contentResolver, uriLookupContact);
        if (uriLookupContact == null) {
            return null;
        }
        return ContactsContract.Contacts.openContactPhotoInputStream(contentResolver, uriLookupContact, true);
    }

    @Override // com.squareup.picasso.RequestHandler
    /* JADX INFO: renamed from: c */
    public boolean mo119512c(Request request) {
        Uri uri = request.f131084d;
        return "content".equals(uri.getScheme()) && ContactsContract.Contacts.CONTENT_URI.getHost().equals(uri.getHost()) && f130954b.match(request.f131084d) != -1;
    }

    @Override // com.squareup.picasso.RequestHandler
    /* JADX INFO: renamed from: f */
    public RequestHandler.Result mo119513f(Request request, int i3) {
        InputStream inputStreamM119544j = m119544j(request);
        if (inputStreamM119544j == null) {
            return null;
        }
        return new RequestHandler.Result(Okio.source(inputStreamM119544j), Picasso.LoadedFrom.DISK);
    }
}
