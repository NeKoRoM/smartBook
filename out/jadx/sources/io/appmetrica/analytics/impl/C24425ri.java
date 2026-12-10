package io.appmetrica.analytics.impl;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import io.appmetrica.analytics.coreapi.internal.model.ScreenInfo;
import io.appmetrica.analytics.coreutils.internal.AndroidUtils;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ri */
/* JADX INFO: loaded from: classes13.dex */
public final class C24425ri implements InterfaceC24224k {

    /* JADX INFO: renamed from: a */
    public C24291me f165648a;

    /* JADX INFO: renamed from: b */
    public ScreenInfo f165649b;

    /* JADX INFO: renamed from: c */
    public boolean f165650c;

    /* JADX INFO: renamed from: d */
    public boolean f165651d;

    /* JADX INFO: renamed from: e */
    public final C24399qi f165652e = new C24399qi();

    /* JADX INFO: renamed from: f */
    public WeakReference f165653f = new WeakReference(null);

    @WorkerThread
    @Nullable
    /* JADX INFO: renamed from: a */
    public final synchronized ScreenInfo m145771a(@NotNull Context context) {
        try {
            if (!this.f165651d) {
                if (this.f165648a == null) {
                    this.f165648a = new C24291me(C23939Z6.m144815a(context).m144817a());
                }
                C24291me c24291me = this.f165648a;
                Intrinsics.m151741g(c24291me);
                this.f165649b = c24291me.m145503p();
                if (this.f165648a == null) {
                    this.f165648a = new C24291me(C23939Z6.m144815a(context).m144817a());
                }
                C24291me c24291me2 = this.f165648a;
                Intrinsics.m151741g(c24291me2);
                this.f165650c = c24291me2.m145507t();
                this.f165651d = true;
            }
            m145774b((Context) this.f165653f.get());
            if (this.f165649b == null) {
                if (!AndroidUtils.isApiAchieved(30)) {
                    m145774b(context);
                } else if (!this.f165650c) {
                    m145774b(context);
                    this.f165650c = true;
                    if (this.f165648a == null) {
                        this.f165648a = new C24291me(C23939Z6.m144815a(context).m144817a());
                    }
                    C24291me c24291me3 = this.f165648a;
                    Intrinsics.m151741g(c24291me3);
                    c24291me3.m145509v();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f165649b;
    }

    @WorkerThread
    /* JADX INFO: renamed from: a */
    public final synchronized void m145772a(@NotNull Activity activity) {
        try {
            this.f165653f = new WeakReference(activity);
            if (!this.f165651d) {
                if (this.f165648a == null) {
                    this.f165648a = new C24291me(C23939Z6.m144815a(activity).m144817a());
                }
                C24291me c24291me = this.f165648a;
                Intrinsics.m151741g(c24291me);
                this.f165649b = c24291me.m145503p();
                if (this.f165648a == null) {
                    this.f165648a = new C24291me(C23939Z6.m144815a(activity).m144817a());
                }
                C24291me c24291me2 = this.f165648a;
                Intrinsics.m151741g(c24291me2);
                this.f165650c = c24291me2.m145507t();
                this.f165651d = true;
            }
            if (this.f165649b == null) {
                m145774b(activity);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    public final void m145773a(@NotNull C24291me c24291me) {
        this.f165648a = c24291me;
    }

    /* JADX INFO: renamed from: b */
    public final void m145774b(Context context) {
        if (context != null) {
            this.f165652e.getClass();
            ScreenInfo screenInfoM145733a = C24399qi.m145733a(context);
            if (screenInfoM145733a == null || Intrinsics.m151739e(screenInfoM145733a, this.f165649b)) {
                return;
            }
            this.f165649b = screenInfoM145733a;
            if (this.f165648a == null) {
                this.f165648a = new C24291me(C23939Z6.m144815a(context).m144817a());
            }
            C24291me c24291me = this.f165648a;
            Intrinsics.m151741g(c24291me);
            c24291me.m145471a(this.f165649b);
        }
    }
}
