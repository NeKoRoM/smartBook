package com.json.environment;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.UriMatcher;
import android.database.Cursor;
import android.net.Uri;
import com.json.C14015s9;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: loaded from: classes10.dex */
public class CrashProvider extends ContentProvider {

    /* JADX INFO: renamed from: a */
    Context f100030a;

    /* JADX INFO: renamed from: b */
    C14015s9 f100031b;

    /* JADX INFO: renamed from: c */
    String f100032c;

    /* JADX INFO: renamed from: e */
    Uri f100034e;

    /* JADX INFO: renamed from: h */
    String f100037h;

    /* JADX INFO: renamed from: i */
    String f100038i;

    /* JADX INFO: renamed from: d */
    UriMatcher f100033d = new UriMatcher(-1);

    /* JADX INFO: renamed from: f */
    final int f100035f = 1;

    /* JADX INFO: renamed from: g */
    final int f100036g = 2;

    /* JADX INFO: renamed from: j */
    final String f100039j = "REPORTS";

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        int iMatch = this.f100033d.match(uri);
        if (iMatch == 1) {
            return this.f100037h;
        }
        if (iMatch == 2) {
            return this.f100038i;
        }
        throw new IllegalArgumentException("Invalid URI: " + uri);
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        this.f100030a = getContext();
        this.f100031b = new C14015s9(this.f100030a);
        this.f100032c = this.f100030a.getPackageName();
        this.f100034e = Uri.parse("content://" + this.f100032c + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + "REPORTS");
        this.f100037h = "vnd.android.cursor.dir/CrashReporter.Reports";
        this.f100038i = "vnd.android.cursor.item/CrashReporter/Reports";
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        int iMatch = this.f100033d.match(uri);
        if (iMatch == 1) {
            return C14015s9.m97846c();
        }
        if (iMatch == 2) {
            return C14015s9.m97841a(Integer.parseInt(uri.getLastPathSegment()));
        }
        throw new IllegalArgumentException("Invalid URI: " + uri);
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}
