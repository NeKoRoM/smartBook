package com.p346my.target;

import android.content.Context;
import android.graphics.Bitmap;

/* JADX INFO: renamed from: com.my.target.n2 */
/* JADX INFO: loaded from: classes10.dex */
public final class C17924n2 extends AbstractC17791f5 {

    /* JADX INFO: renamed from: b */
    public static volatile C17924n2 f128562b;

    /* JADX INFO: renamed from: a */
    public static C17924n2 m117367a() {
        C17924n2 c17924n2 = f128562b;
        if (c17924n2 == null) {
            synchronized (C17924n2.class) {
                try {
                    c17924n2 = f128562b;
                    if (c17924n2 == null) {
                        c17924n2 = new C17924n2();
                        f128562b = c17924n2;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c17924n2;
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m117368a(String str, AbstractC17791f5.a aVar, Context context) {
        if (m116763a(str, aVar)) {
            AbstractC17864ja.m117087a("ImageLoader: can't load. Image already loading");
        } else {
            m116762a(str, (Bitmap) C18133z1.m118384a().m116485a(str, (String) null, context.getApplicationContext()).m116562c());
        }
    }

    /* JADX INFO: renamed from: b */
    public void m117369b(final String str, final AbstractC17791f5.a aVar, final Context context) {
        AbstractC17733c0.m116551c(new Runnable() { // from class: com.my.target.ad
            @Override // java.lang.Runnable
            public final void run() {
                this.f127860b.m117368a(str, aVar, context);
            }
        });
    }
}
