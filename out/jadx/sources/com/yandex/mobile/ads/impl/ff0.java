package com.yandex.mobile.ads.impl;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import androidx.annotation.MainThread;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class ff0 {

    /* JADX INFO: renamed from: a */
    private final wj1 f152371a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC21602b f152372b;

    /* JADX INFO: renamed from: c */
    private final HashMap<String, C21601a> f152373c = new HashMap<>();

    /* JADX INFO: renamed from: d */
    private final HashMap<String, C21601a> f152374d = new HashMap<>();

    /* JADX INFO: renamed from: e */
    private final Handler f152375e = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: f */
    private Runnable f152376f;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ff0$a */
    /* JADX INFO: loaded from: classes.dex */
    static class C21601a {

        /* JADX INFO: renamed from: a */
        private final kj1<?> f152377a;

        /* JADX INFO: renamed from: b */
        private Bitmap f152378b;

        /* JADX INFO: renamed from: c */
        private sa2 f152379c;

        /* JADX INFO: renamed from: d */
        private final ArrayList f152380d;

        public C21601a(if0 if0Var, C21603c c21603c) {
            ArrayList arrayList = new ArrayList();
            this.f152380d = arrayList;
            this.f152377a = if0Var;
            arrayList.add(c21603c);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ff0$b */
    /* JADX INFO: loaded from: classes7.dex */
    public interface InterfaceC21602b {
        @Nullable
        /* JADX INFO: renamed from: a */
        Bitmap mo136163a(String str);

        /* JADX INFO: renamed from: a */
        void mo136164a(String str, Bitmap bitmap);
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ff0$c */
    /* JADX INFO: loaded from: classes5.dex */
    public class C21603c {

        /* JADX INFO: renamed from: a */
        private Bitmap f152381a;

        /* JADX INFO: renamed from: b */
        private final InterfaceC21604d f152382b;

        /* JADX INFO: renamed from: c */
        private final String f152383c;

        public C21603c(Bitmap bitmap, String str, InterfaceC21604d interfaceC21604d) {
            this.f152381a = bitmap;
            this.f152383c = str;
            this.f152382b = interfaceC21604d;
        }

        @MainThread
        /* JADX INFO: renamed from: a */
        public final void m136167a() {
            if (Looper.myLooper() != Looper.getMainLooper()) {
                throw new IllegalStateException("Must be invoked from the main thread.");
            }
            if (this.f152382b == null) {
                return;
            }
            C21601a c21601a = (C21601a) ff0.this.f152373c.get(this.f152383c);
            if (c21601a != null) {
                c21601a.f152380d.remove(this);
                if (c21601a.f152380d.size() == 0) {
                    c21601a.f152377a.mo134637a();
                    ff0.this.f152373c.remove(this.f152383c);
                    return;
                }
                return;
            }
            C21601a c21601a2 = (C21601a) ff0.this.f152374d.get(this.f152383c);
            if (c21601a2 != null) {
                c21601a2.f152380d.remove(this);
                if (c21601a2.f152380d.size() == 0) {
                    c21601a2.f152377a.mo134637a();
                }
                if (c21601a2.f152380d.size() == 0) {
                    ff0.this.f152374d.remove(this.f152383c);
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public final Bitmap m136168b() {
            return this.f152381a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ff0$d */
    /* JADX INFO: loaded from: classes4.dex */
    public interface InterfaceC21604d extends kk1.InterfaceC21938a {
        /* JADX INFO: renamed from: a */
        void mo134407a(C21603c c21603c, boolean z2);
    }

    public ff0(wj1 wj1Var, o71.C22167b c22167b) {
        this.f152371a = wj1Var;
        this.f152372b = c22167b;
    }

    /* JADX INFO: renamed from: a */
    public final C21603c m136155a(String str, InterfaceC21604d interfaceC21604d, int i3, int i4) {
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_INSIDE;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new IllegalStateException("Must be invoked from the main thread.");
        }
        String strMo136156a = mo136156a(str, i3, i4, scaleType);
        Bitmap bitmapMo136163a = this.f152372b.mo136163a(strMo136156a);
        if (bitmapMo136163a != null) {
            C21603c c21603c = new C21603c(bitmapMo136163a, null, null);
            interfaceC21604d.mo134407a(c21603c, true);
            return c21603c;
        }
        C21603c c21603c2 = new C21603c(null, strMo136156a, interfaceC21604d);
        interfaceC21604d.mo134407a(c21603c2, true);
        C21601a c21601a = this.f152373c.get(strMo136156a);
        if (c21601a == null) {
            c21601a = this.f152374d.get(strMo136156a);
        }
        if (c21601a != null) {
            c21601a.f152380d.add(c21603c2);
        } else {
            if0 if0Var = new if0(str, new cf0(this, strMo136156a), i3, i4, scaleType, Bitmap.Config.RGB_565, new df0(this, strMo136156a));
            this.f152371a.m142443a(if0Var);
            this.f152373c.put(strMo136156a, new C21601a(if0Var, c21603c2));
        }
        return c21603c2;
    }

    /* JADX INFO: renamed from: a */
    public String mo136156a(String str, int i3, int i4, ImageView.ScaleType scaleType) {
        throw null;
    }
}
