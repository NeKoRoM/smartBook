package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus;
import io.appmetrica.analytics.coreutils.internal.p389io.FileUtils;
import io.appmetrica.analytics.internal.IdentifiersResult;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Yc */
/* JADX INFO: loaded from: classes7.dex */
public final class C23921Yc {

    /* JADX INFO: renamed from: a */
    public final Context f164203a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC23512Ha f164204b;

    /* JADX INFO: renamed from: c */
    public final C24468t9 f164205c;

    /* JADX INFO: renamed from: d */
    public final C23778Sd f164206d;

    /* JADX INFO: renamed from: e */
    public final C24274ln f164207e;

    /* JADX INFO: renamed from: f */
    public volatile IdentifiersResult f164208f;

    public C23921Yc(Context context, InterfaceC23512Ha interfaceC23512Ha) {
        this(context, interfaceC23512Ha, AbstractC23945Zc.m144833a(context), new C23778Sd(context), new C24274ln());
    }

    public C23921Yc(Context context, InterfaceC23512Ha interfaceC23512Ha, C24468t9 c24468t9, C23778Sd c23778Sd, C24274ln c24274ln) {
        this.f164203a = context;
        this.f164204b = interfaceC23512Ha;
        this.f164205c = c24468t9;
        this.f164206d = c23778Sd;
        this.f164207e = c24274ln;
        try {
            c24468t9.m145830a();
            c23778Sd.m144561a();
            c24468t9.m145831b();
        } catch (Throwable unused) {
            this.f164205c.m145831b();
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003f A[Catch: all -> 0x003d, TryCatch #1 {all -> 0x003d, blocks: (B:10:0x0019, B:12:0x0029, B:14:0x002f, B:18:0x003f, B:20:0x0058, B:21:0x0066, B:23:0x0071), top: B:35:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:20:0x0058 A[Catch: all -> 0x003d, TryCatch #1 {all -> 0x003d, blocks: (B:10:0x0019, B:12:0x0029, B:14:0x002f, B:18:0x003f, B:20:0x0058, B:21:0x0066, B:23:0x0071), top: B:35:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x0071 A[Catch: all -> 0x003d, TRY_LEAVE, TryCatch #1 {all -> 0x003d, blocks: (B:10:0x0019, B:12:0x0029, B:14:0x002f, B:18:0x003f, B:20:0x0058, B:21:0x0066, B:23:0x0071), top: B:35:0x0019 }] */
    /* JADX INFO: renamed from: a */
    public final IdentifiersResult m144785a() {
        String strM144187a;
        IdentifiersResult identifiersResult = this.f164208f;
        if (identifiersResult != null && identifiersResult.status == IdentifierStatus.OK) {
            C24274ln c24274ln = this.f164207e;
            String str = identifiersResult.f166092id;
            c24274ln.getClass();
            if (C24274ln.m145448a(str)) {
                return identifiersResult;
            }
        }
        try {
            C24468t9 c24468t9 = this.f164205c;
            c24468t9.f165763a.lock();
            c24468t9.f165764b.m144666a();
            identifiersResult = this.f164208f;
            if (identifiersResult == null || identifiersResult.status != IdentifierStatus.OK) {
                strM144187a = AbstractC23488Ga.m144187a(FileUtils.getFileFromSdkStorage(this.f164206d.f163831a, "uuid.dat"));
                this.f164207e.getClass();
                if (!C24274ln.m145448a(strM144187a)) {
                    strM144187a = this.f164206d.m144560a(this.f164204b.mo144216a(this.f164203a));
                }
                this.f164207e.getClass();
                if (C24274ln.m145448a(strM144187a)) {
                    IdentifiersResult identifiersResult2 = new IdentifiersResult(strM144187a, IdentifierStatus.OK, null);
                    try {
                        this.f164208f = identifiersResult2;
                    } catch (Throwable unused) {
                    }
                    identifiersResult = identifiersResult2;
                }
            } else {
                C24274ln c24274ln2 = this.f164207e;
                String str2 = identifiersResult.f166092id;
                c24274ln2.getClass();
                if (!C24274ln.m145448a(str2)) {
                    strM144187a = AbstractC23488Ga.m144187a(FileUtils.getFileFromSdkStorage(this.f164206d.f163831a, "uuid.dat"));
                    this.f164207e.getClass();
                    if (!C24274ln.m145448a(strM144187a)) {
                        strM144187a = this.f164206d.m144560a(this.f164204b.mo144216a(this.f164203a));
                    }
                    this.f164207e.getClass();
                    if (C24274ln.m145448a(strM144187a)) {
                        IdentifiersResult identifiersResult3 = new IdentifiersResult(strM144187a, IdentifierStatus.OK, null);
                        this.f164208f = identifiersResult3;
                        identifiersResult = identifiersResult3;
                    }
                }
            }
        } catch (Throwable unused2) {
        }
        C24468t9 c24468t10 = this.f164205c;
        c24468t10.f165764b.m144667b();
        c24468t10.f165763a.unlock();
        return identifiersResult != null ? identifiersResult : new IdentifiersResult(null, IdentifierStatus.UNKNOWN, "Uuid must be obtained via async API AppMetrica#requestStartupParams(Context, StartupParamsCallback, List<String>)");
    }
}
