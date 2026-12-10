package com.mbridge.msdk.foundation.controller;

import android.annotation.SuppressLint;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.controller.c */
/* JADX INFO: loaded from: classes14.dex */
public class C16315c extends AbstractC16310a {

    /* JADX INFO: renamed from: f */
    @SuppressLint({"StaticFieldLeak"})
    private static volatile C16315c f122746f;

    private C16315c() {
    }

    /* JADX INFO: renamed from: m */
    public static C16315c m112030m() {
        if (f122746f == null) {
            synchronized (C16315c.class) {
                try {
                    if (f122746f == null) {
                        f122746f = new C16315c();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f122746f;
    }

    @Override // com.mbridge.msdk.foundation.controller.AbstractC16310a
    /* JADX INFO: renamed from: a */
    protected final void mo111974a(AbstractC16310a.a aVar) {
    }
}
