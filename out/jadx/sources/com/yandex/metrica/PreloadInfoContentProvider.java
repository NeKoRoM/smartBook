package com.yandex.metrica;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.UriMatcher;
import android.database.Cursor;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.impl.p356ob.C19871B2;
import com.yandex.metrica.impl.p356ob.C19958Ee;
import com.yandex.metrica.impl.p356ob.C19983Fe;
import com.yandex.metrica.impl.p356ob.C20172N3;
import com.yandex.metrica.impl.p356ob.C20194O0;
import com.yandex.metrica.impl.p356ob.C20197O3;
import com.yandex.metrica.impl.p356ob.C20658g0;
import com.yandex.metrica.impl.p356ob.C20685h0;

/* JADX INFO: loaded from: classes4.dex */
public class PreloadInfoContentProvider extends ContentProvider {

    /* JADX INFO: renamed from: b */
    private boolean f144489b = false;

    /* JADX INFO: renamed from: c */
    private final UriMatcher f144490c = new UriMatcher(-1);

    @Override // android.content.ContentProvider
    public int delete(@NonNull Uri uri, @Nullable String str, @Nullable String[] strArr) {
        C19871B2.m130089b("Deleting is not supported", new Object[0]);
        return -1;
    }

    public synchronized void disable() {
        this.f144489b = true;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public String getType(@NonNull Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public Uri insert(@NonNull Uri uri, @Nullable ContentValues contentValues) {
        synchronized (this) {
            try {
                if (this.f144489b) {
                    return null;
                }
                if (contentValues != null) {
                    int iMatch = this.f144490c.match(uri);
                    if (iMatch == 1) {
                        C20685h0 c20685h0 = new C20685h0(new C19958Ee(), new C19983Fe(), new C20194O0(), "preload info");
                        Context context = getContext();
                        Context applicationContext = context == null ? null : context.getApplicationContext();
                        if (applicationContext != null) {
                            c20685h0.m132209a(applicationContext, contentValues);
                        }
                    } else if (iMatch != 2) {
                        C19871B2.m130089b("Bad content provider uri: %s", uri);
                    } else {
                        C20685h0 c20685h1 = new C20685h0(new C20172N3(), new C20197O3(), new C20194O0(), "clids");
                        Context context2 = getContext();
                        Context applicationContext2 = context2 == null ? null : context2.getApplicationContext();
                        if (applicationContext2 != null) {
                            c20685h1.m132209a(applicationContext2, contentValues);
                        }
                    }
                }
                C20658g0.m132136a();
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        Context context = getContext();
        Context applicationContext = context == null ? null : context.getApplicationContext();
        String str = (applicationContext != null ? applicationContext.getPackageName() : "") + ".appmetrica.preloadinfo.retail";
        this.f144490c.addURI(str, "preloadinfo", 1);
        this.f144490c.addURI(str, "clids", 2);
        C20658g0.m132138a(this);
        return true;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public Cursor query(@NonNull Uri uri, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2) {
        C19871B2.m130089b("Query is not supported", new Object[0]);
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(@NonNull Uri uri, @Nullable ContentValues contentValues, @Nullable String str, @Nullable String[] strArr) {
        C19871B2.m130089b("Updating is not supported", new Object[0]);
        return -1;
    }
}
