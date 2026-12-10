package com.p346my.target;

import android.content.Context;

/* JADX INFO: renamed from: com.my.target.ra */
/* JADX INFO: loaded from: classes9.dex */
public final class C18012ra extends AbstractC17791f5 {

    /* JADX INFO: renamed from: b */
    public static volatile C18012ra f129064b;

    /* JADX INFO: renamed from: a */
    public static C18012ra m117788a() {
        C18012ra c18012ra = f129064b;
        if (c18012ra == null) {
            synchronized (C17924n2.class) {
                try {
                    c18012ra = f129064b;
                    if (c18012ra == null) {
                        c18012ra = new C18012ra();
                        f129064b = c18012ra;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c18012ra;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m117789a(String str, AbstractC17791f5.a aVar, Context context) {
        if (m116763a(str, aVar)) {
            AbstractC17864ja.m117087a("VideoLoader: can't load. Video already loading");
        } else {
            m116762a(str, (String) C17771e2.m116712a().m116485a(str, null, context.getApplicationContext()).m116562c());
        }
    }

    /* JADX INFO: renamed from: b */
    public void m117791b(final String str, final AbstractC17791f5.a aVar, final Context context) {
        AbstractC17733c0.m116551c(new Runnable() { // from class: com.my.target.me
            @Override // java.lang.Runnable
            public final void run() {
                this.f128550b.m117789a(str, aVar, context);
            }
        });
    }
}
