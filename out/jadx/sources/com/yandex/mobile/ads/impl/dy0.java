package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.annotation.VisibleForTesting;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class dy0 implements x71 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Context f151716a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final t71 f151717b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final cz1 f151718c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final String f151719d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final EnumC22231p8 f151720e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final HandlerC21507a f151721f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final C22428s8 f151722g;

    /* JADX INFO: renamed from: h */
    @NotNull
    private final wp1 f151723h;

    /* JADX INFO: renamed from: i */
    @NotNull
    private final kz1 f151724i;

    /* JADX INFO: renamed from: j */
    @NotNull
    private final ArrayList f151725j;

    /* JADX INFO: renamed from: k */
    @Nullable
    private ig0 f151726k;

    /* JADX INFO: renamed from: l */
    private boolean f151727l;

    /* JADX INFO: renamed from: m */
    private boolean f151728m;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.dy0$a */
    /* JADX INFO: loaded from: classes10.dex */
    @VisibleForTesting
    @SourceDebugExtension
    public static final class HandlerC21507a extends Handler {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final t71 f151729a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HandlerC21507a(@NotNull Looper looper, @NotNull t71 noticeReportController) {
            super(looper);
            Intrinsics.m151744j(looper, "looper");
            Intrinsics.m151744j(noticeReportController, "noticeReportController");
            this.f151729a = noticeReportController;
        }

        @Override // android.os.Handler
        public final void handleMessage(@NotNull Message msg) {
            long jElapsedRealtime;
            Intrinsics.m151744j(msg, "msg");
            int i3 = msg.what;
            if (i3 == 1) {
                Object obj = msg.obj;
                Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlin.Pair<java.lang.ref.WeakReference<com.monetization.ads.base.impression.tracking.MrcNoticeTrackingManager>, com.monetization.ads.base.impression.tracking.model.TrackingNotice>");
                Pair pair = (Pair) obj;
                dy0 dy0Var = (dy0) ((WeakReference) pair.m150681e()).get();
                if (dy0Var != null) {
                    jz1 jz1Var = (jz1) pair.m150682f();
                    dl0.m135499d(dy0Var.f151719d);
                    c22 c22VarM135595a = dy0.m135595a(dy0Var, jz1Var);
                    dy0Var.m135598a(jz1Var, c22VarM135595a);
                    if (!dy0.m135599a(c22VarM135595a)) {
                        jz1Var.m137882a(null);
                        dy0Var.mo135609b();
                        return;
                    }
                    dy0Var.f151725j.remove(jz1Var);
                    dy0Var.m135611e();
                    t71 t71Var = this.f151729a;
                    lr1 lr1VarM137884c = jz1Var.m137884c();
                    ArrayList arrayList = dy0Var.f151725j;
                    ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(arrayList, 10));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(((jz1) it.next()).m137884c());
                    }
                    t71Var.mo135558a(lr1VarM137884c, arrayList2);
                    return;
                }
                return;
            }
            if (i3 != 2) {
                return;
            }
            Object obj2 = msg.obj;
            Intrinsics.m151742h(obj2, "null cannot be cast to non-null type java.lang.ref.WeakReference<com.monetization.ads.base.impression.tracking.MrcNoticeTrackingManager?>");
            dy0 dy0Var2 = (dy0) ((WeakReference) obj2).get();
            if (dy0Var2 != null) {
                dl0.m135499d(Integer.valueOf(dy0Var2.f151725j.size()), dy0Var2.f151719d);
                for (jz1 jz1Var2 : dy0Var2.f151725j) {
                    c22 c22VarM135595a2 = dy0.m135595a(dy0Var2, jz1Var2);
                    if (dy0.m135599a(c22VarM135595a2)) {
                        Long lM137883b = jz1Var2.m137883b();
                        if (lM137883b != null) {
                            jElapsedRealtime = lM137883b.longValue();
                        } else {
                            jElapsedRealtime = SystemClock.elapsedRealtime();
                            jz1Var2.m137882a(Long.valueOf(jElapsedRealtime));
                        }
                        if (SystemClock.elapsedRealtime() - jElapsedRealtime >= jz1Var2.m137881a()) {
                            dy0Var2.f151721f.sendMessage(Message.obtain(dy0Var2.f151721f, 1, TuplesKt.m150704a(new WeakReference(dy0Var2), jz1Var2)));
                        }
                        dy0Var2.m135612f();
                        this.f151729a.mo135556a(jz1Var2.m137884c());
                    } else {
                        jz1Var2.m137882a(null);
                        this.f151729a.mo135557a(jz1Var2.m137884c(), c22VarM135595a2);
                    }
                }
                if (dy0Var2.m135602d()) {
                    dy0Var2.f151721f.sendMessageDelayed(Message.obtain(dy0Var2.f151721f, 2, new WeakReference(dy0Var2)), 200L);
                }
            }
        }
    }

    @JvmOverloads
    public dy0(@NotNull Context context, @NotNull C21645g3 adConfiguration, @NotNull t71 noticeReportController, @NotNull cz1 trackingChecker, @NotNull String viewControllerDescription, @NotNull EnumC22231p8 adStructureType, @NotNull HandlerC21507a handler, @NotNull C22428s8 adTracker, @NotNull wp1 sdkSettings, @NotNull kz1 trackingNoticeBuilder) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(noticeReportController, "noticeReportController");
        Intrinsics.m151744j(trackingChecker, "trackingChecker");
        Intrinsics.m151744j(viewControllerDescription, "viewControllerDescription");
        Intrinsics.m151744j(adStructureType, "adStructureType");
        Intrinsics.m151744j(handler, "handler");
        Intrinsics.m151744j(adTracker, "adTracker");
        Intrinsics.m151744j(sdkSettings, "sdkSettings");
        Intrinsics.m151744j(trackingNoticeBuilder, "trackingNoticeBuilder");
        this.f151716a = context;
        this.f151717b = noticeReportController;
        this.f151718c = trackingChecker;
        this.f151719d = viewControllerDescription;
        this.f151720e = adStructureType;
        this.f151721f = handler;
        this.f151722g = adTracker;
        this.f151723h = sdkSettings;
        this.f151724i = trackingNoticeBuilder;
        this.f151725j = new ArrayList();
    }

    /* JADX INFO: renamed from: a */
    public static final c22 m135595a(dy0 dy0Var, jz1 jz1Var) {
        c22 c22VarMo134140b = dy0Var.f151718c.mo134140b(jz1Var.m137886e());
        dl0.m135499d(c22VarMo134140b.m134693b().m134694a());
        return c22VarMo134140b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final synchronized void m135598a(jz1 jz1Var, c22 c22Var) {
        try {
            if (c22Var.m134693b() == c22.EnumC21385a.f150742c) {
                this.f151722g.m140665a(jz1Var.m137885d());
            } else {
                this.f151717b.mo135557a(jz1Var.m137884c(), c22Var);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m135599a(c22 c22Var) {
        return c22Var.m134693b() == c22.EnumC21385a.f150742c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public final synchronized boolean m135602d() {
        return this.f151725j.size() > 0;
    }

    @Override // com.yandex.mobile.ads.impl.x71
    /* JADX INFO: renamed from: a */
    public final synchronized void mo135604a() {
        dl0.m135499d(new Object[0]);
        this.f151721f.removeMessages(2);
        this.f151721f.removeMessages(1);
        Iterator it = this.f151725j.iterator();
        while (it.hasNext()) {
            ((jz1) it.next()).m137882a(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0022 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:14:0x0024 A[Catch: all -> 0x0020, TRY_LEAVE, TryCatch #0 {all -> 0x0020, blocks: (B:3:0x0001, B:10:0x001c, B:14:0x0024), top: B:19:0x0001 }] */
    /* JADX INFO: renamed from: a */
    public final synchronized void m135605a(@NotNull fb1 phoneState, boolean z2) {
        try {
            Intrinsics.m151744j(phoneState, "phoneState");
            Objects.toString(phoneState);
            dl0.m135499d(new Object[0]);
            int iOrdinal = phoneState.ordinal();
            if (iOrdinal == 0) {
                if (z2) {
                    mo135609b();
                }
            } else if (iOrdinal == 1) {
                mo135604a();
            } else if (iOrdinal == 2) {
                if (z2) {
                    mo135609b();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.yandex.mobile.ads.impl.x71
    /* JADX INFO: renamed from: a */
    public final void mo135606a(@NotNull ig0 impressionTrackingListener) {
        Intrinsics.m151744j(impressionTrackingListener, "impressionTrackingListener");
        this.f151726k = impressionTrackingListener;
    }

    @Override // com.yandex.mobile.ads.impl.x71
    /* JADX INFO: renamed from: a */
    public final synchronized void mo135607a(@NotNull C21976l7<?> adResponse, @NotNull List<kr1> showNotices) {
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(showNotices, "showNotices");
        dl0.m135499d(new Object[0]);
        this.f151717b.mo135555a(adResponse);
        this.f151725j.clear();
        this.f151717b.invalidate();
        this.f151728m = false;
        mo135604a();
        m135608a(showNotices);
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    public final synchronized void m135608a(@NotNull List<kr1> showNotices) {
        lr1 lr1Var;
        lr1 lr1Var2;
        try {
            Intrinsics.m151744j(showNotices, "showNotices");
            this.f151725j.clear();
            kz1 kz1Var = this.f151724i;
            EnumC22231p8 adStructureType = this.f151720e;
            kz1Var.getClass();
            Intrinsics.m151744j(adStructureType, "adStructureType");
            Intrinsics.m151744j(showNotices, "showNotices");
            ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(showNotices, 10));
            Iterator<T> it = showNotices.iterator();
            while (it.hasNext()) {
                arrayList.add(((kr1) it.next()).m138307b());
            }
            Set setT1 = CollectionsKt.m151147t1(arrayList);
            int iOrdinal = adStructureType.ordinal();
            if (iOrdinal == 0) {
                if (!(setT1 instanceof Collection) || !setT1.isEmpty()) {
                    Iterator it2 = setT1.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (((lr1) it2.next()) == lr1.f155222c) {
                                lr1Var = null;
                                break;
                            }
                        }
                    }
                }
                lr1Var = lr1.f155221b;
                break;
            }
            if (iOrdinal == 1) {
                lr1Var = lr1.f155222c;
            } else {
                if (iOrdinal != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                lr1Var = lr1.f155221b;
            }
            ArrayList arrayList2 = new ArrayList();
            ArrayList<kr1> arrayList3 = new ArrayList();
            for (Object obj : showNotices) {
                if (((kr1) obj).m138308c() != null) {
                    arrayList3.add(obj);
                }
            }
            for (kr1 kr1Var : arrayList3) {
                String strM138308c = kr1Var.m138308c();
                long jM138306a = kr1Var.m138306a();
                int iM138309d = kr1Var.m138309d();
                if (kr1Var.m138307b() != lr1.f155223d || lr1Var == null) {
                    lr1 lr1VarM138307b = kr1Var.m138307b();
                    lr1Var2 = lr1VarM138307b;
                } else {
                    lr1Var2 = lr1Var;
                }
                if (strM138308c != null) {
                    arrayList2.add(new jz1(iM138309d, jM138306a, lr1Var2, strM138308c));
                }
            }
            this.f151725j.addAll(arrayList2);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.yandex.mobile.ads.impl.x71
    /* JADX INFO: renamed from: b */
    public final synchronized void mo135609b() {
        dl0.m135499d(new Object[0]);
        if (ib1.f153703g.m137412a(this.f151716a).m137411b() && !this.f151725j.isEmpty() && m135602d() && !this.f151721f.hasMessages(2)) {
            HandlerC21507a handlerC21507a = this.f151721f;
            handlerC21507a.sendMessage(Message.obtain(handlerC21507a, 2, new WeakReference(this)));
        }
    }

    @Override // com.yandex.mobile.ads.impl.x71
    /* JADX INFO: renamed from: c */
    public final synchronized void mo135610c() {
        try {
            dl0.m135499d(Integer.valueOf(this.f151725j.size()), this.f151719d);
            mo135604a();
            ArrayList arrayList = new ArrayList();
            Iterator it = this.f151725j.iterator();
            while (it.hasNext()) {
                jz1 jz1Var = (jz1) it.next();
                un1 un1VarM142488a = this.f151723h.m142488a(this.f151716a);
                c22 c22VarMo134139a = (un1VarM142488a == null || !un1VarM142488a.m141515T()) ? this.f151718c.mo134139a(jz1Var.m137886e()) : this.f151718c.mo134140b(jz1Var.m137886e());
                dl0.m135499d(c22VarMo134139a.m134693b().m134694a());
                m135598a(jz1Var, c22VarMo134139a);
                if (c22VarMo134139a.m134693b() == c22.EnumC21385a.f150742c) {
                    it.remove();
                    m135612f();
                    m135611e();
                    this.f151717b.mo135556a(jz1Var.m137884c());
                    t71 t71Var = this.f151717b;
                    lr1 lr1VarM137884c = jz1Var.m137884c();
                    ArrayList arrayList2 = this.f151725j;
                    ArrayList arrayList3 = new ArrayList(CollectionsKt.m151055y(arrayList2, 10));
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        arrayList3.add(((jz1) it2.next()).m137884c());
                    }
                    t71Var.mo135558a(lr1VarM137884c, arrayList3);
                } else {
                    arrayList.add(new z71(jz1Var, c22VarMo134139a));
                }
            }
            this.f151717b.mo135559a(arrayList);
            mo135609b();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m135611e() {
        if (this.f151728m || !this.f151725j.isEmpty()) {
            return;
        }
        this.f151728m = true;
        ig0 ig0Var = this.f151726k;
        if (ig0Var != null) {
            ig0Var.mo135457g();
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m135612f() {
        if (this.f151727l) {
            return;
        }
        this.f151727l = true;
        ig0 ig0Var = this.f151726k;
        if (ig0Var != null) {
            ig0Var.mo135452c();
        }
    }
}
