package com.yandex.metrica.impl.p356ob;

import android.content.ContentResolver;
import android.net.Uri;
import android.text.TextUtils;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Hg */
/* JADX INFO: loaded from: classes8.dex */
class CallableC20035Hg implements Callable<C19985Fg> {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ C20060Ig f145321a;

    CallableC20035Hg(C20060Ig c20060Ig) {
        this.f145321a = c20060Ig;
    }

    @Override // java.util.concurrent.Callable
    public C19985Fg call() throws Exception {
        Uri uri = Uri.parse("content://com.huawei.appmarket.commondata/item/5");
        ContentResolver contentResolver = this.f145321a.f145391a.getContentResolver();
        C20060Ig c20060Ig = this.f145321a;
        c20060Ig.f145392b = contentResolver.query(uri, null, null, new String[]{c20060Ig.f145391a.getPackageName()}, null);
        if (this.f145321a.f145392b != null && this.f145321a.f145392b.moveToFirst()) {
            String string = this.f145321a.f145392b.getString(0);
            if (!TextUtils.isEmpty(string)) {
                return new C19985Fg(string, this.f145321a.f145392b.getLong(1), this.f145321a.f145392b.getLong(2), C19985Fg.a.HMS);
            }
        }
        return null;
    }
}
