package io.appmetrica.analytics.impl;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.va */
/* JADX INFO: loaded from: classes5.dex */
public final class CallableC24521va implements Callable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24547wa f165864a;

    public CallableC24521va(C24547wa c24547wa) {
        this.f165864a = c24547wa;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Uri uri = Uri.parse("content://com.huawei.appmarket.commondata/item/5");
        ContentResolver contentResolver = this.f165864a.f165902a.getContentResolver();
        C24547wa c24547wa = this.f165864a;
        c24547wa.f165903b = contentResolver.query(uri, null, null, new String[]{c24547wa.f165902a.getPackageName()}, null);
        Cursor cursor = this.f165864a.f165903b;
        if (cursor != null && cursor.moveToFirst()) {
            String string = this.f165864a.f165903b.getString(0);
            if (!TextUtils.isEmpty(string)) {
                return new C23445Ef(string, this.f165864a.f165903b.getLong(1), this.f165864a.f165903b.getLong(2), EnumC23420Df.f163118d);
            }
        }
        return null;
    }
}
