package com.yandex.metrica.impl.p356ob;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.V4 */
/* JADX INFO: loaded from: classes6.dex */
public class C20372V4 extends AbstractC20419X1<C20837mh, C21063v0.a> {

    /* JADX INFO: renamed from: o */
    @NonNull
    private final InterfaceC20447Y4 f146466o;

    /* JADX INFO: renamed from: p */
    @NonNull
    private final C20766k0 f146467p;

    /* JADX INFO: renamed from: q */
    @NonNull
    private final C20472Z4 f146468q;

    /* JADX INFO: renamed from: r */
    @NonNull
    private final C20397W4.b f146469r;

    /* JADX INFO: renamed from: s */
    @NonNull
    private final InterfaceC20216Om f146470s;

    /* JADX INFO: renamed from: t */
    @NonNull
    private C21085vm f146471t;

    /* JADX INFO: renamed from: u */
    @NonNull
    private final String f146472u;

    /* JADX INFO: renamed from: v */
    @NonNull
    private final C20052I8 f146473v;

    /* JADX INFO: renamed from: w */
    @Nullable
    private C20422X4 f146474w;

    public C20372V4(@NonNull InterfaceC20447Y4 interfaceC20447Y4, @NonNull C20766k0 c20766k0, @NonNull C20472Z4 c20472z4, @NonNull C20052I8 c20052i8) {
        this(interfaceC20447Y4, c20766k0, c20472z4, c20052i8, new C20397W4.b(), new C20191Nm(), new C21085vm(), new C20837mh(), new C21009t0());
    }

    @VisibleForTesting
    C20372V4(@NonNull InterfaceC20447Y4 interfaceC20447Y4, @NonNull C20766k0 c20766k0, @NonNull C20472Z4 c20472z4, @NonNull C20052I8 c20052i8, @NonNull C20397W4.b bVar, @NonNull InterfaceC20216Om interfaceC20216Om, @NonNull C21085vm c21085vm, @NonNull C20837mh c20837mh, @NonNull C21009t0 c21009t0) {
        super(c21009t0, c20837mh);
        this.f146466o = interfaceC20447Y4;
        this.f146467p = c20766k0;
        this.f146468q = c20472z4;
        this.f146473v = c20052i8;
        this.f146469r = bVar;
        this.f146470s = interfaceC20216Om;
        this.f146471t = c21085vm;
        this.f146472u = C20372V4.class.getName() + "@" + Integer.toHexString(hashCode());
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20319T1
    /* JADX INFO: renamed from: A */
    public boolean mo130710A() {
        return super.mo130710A() & (!m131332m());
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20319T1
    @NonNull
    /* JADX INFO: renamed from: a */
    public String mo130632a() {
        return this.f146472u;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20319T1
    /* JADX INFO: renamed from: a */
    protected void mo130633a(@NonNull Uri.Builder builder) {
        C20837mh c20837mh = (C20837mh) this.f146304j;
        C20422X4 c20422x4 = this.f146474w;
        c20837mh.getClass();
        builder.appendPath("diagnostic");
        builder.appendQueryParameter(CommonUrlParts.DEVICE_ID, c20422x4.m131963g());
        builder.appendQueryParameter(CommonUrlParts.UUID, c20422x4.m131980x());
        builder.appendQueryParameter(CommonUrlParts.APP_PLATFORM, "android");
        builder.appendQueryParameter(CommonUrlParts.ANALYTICS_SDK_VERSION_NAME, "5.0.0");
        builder.appendQueryParameter(CommonUrlParts.ANALYTICS_SDK_BUILD_NUMBER, "45001354");
        builder.appendQueryParameter(CommonUrlParts.ANALYTICS_SDK_BUILD_TYPE, c20422x4.m131967k());
        if (c20422x4.m131967k().contains("source") && !TextUtils.isEmpty("f6c3700f69aeb2f115563bfb01aee99b5faed63c")) {
            builder.appendQueryParameter("commit_hash", "f6c3700f69aeb2f115563bfb01aee99b5faed63c");
        }
        builder.appendQueryParameter(CommonUrlParts.APP_VERSION, c20422x4.m131962f());
        builder.appendQueryParameter(CommonUrlParts.APP_VERSION_CODE, c20422x4.m131954b());
        builder.appendQueryParameter("model", c20422x4.m131970n());
        builder.appendQueryParameter(CommonUrlParts.MANUFACTURER, c20422x4.m131969m());
        builder.appendQueryParameter(CommonUrlParts.OS_VERSION, c20422x4.m131972p());
        builder.appendQueryParameter(CommonUrlParts.OS_API_LEVEL, String.valueOf(c20422x4.m131971o()));
        builder.appendQueryParameter(CommonUrlParts.SCREEN_WIDTH, String.valueOf(c20422x4.m131978v()));
        builder.appendQueryParameter(CommonUrlParts.SCREEN_HEIGHT, String.valueOf(c20422x4.m131977u()));
        builder.appendQueryParameter(CommonUrlParts.SCREEN_DPI, String.valueOf(c20422x4.m131976t()));
        builder.appendQueryParameter(CommonUrlParts.SCALE_FACTOR, String.valueOf(c20422x4.m131975s()));
        builder.appendQueryParameter(CommonUrlParts.LOCALE, c20422x4.m131968l());
        builder.appendQueryParameter(CommonUrlParts.DEVICE_TYPE, c20422x4.m131966j());
        builder.appendQueryParameter("app_id", c20422x4.m131973q());
        builder.appendQueryParameter("api_key_128", c20422x4.m131589C());
        builder.appendQueryParameter("app_debuggable", c20422x4.m132183A());
        builder.appendQueryParameter(CommonUrlParts.ROOT_STATUS, c20422x4.m131965i());
        builder.appendQueryParameter(CommonUrlParts.APP_FRAMEWORK, c20422x4.m131956c());
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20319T1
    @NonNull
    /* JADX INFO: renamed from: b */
    public AbstractC20319T1.a mo130634b() {
        return AbstractC20319T1.a.DIAGNOSTIC;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20319T1
    /* JADX INFO: renamed from: b */
    protected void mo130635b(@Nullable Throwable th) {
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20319T1
    /* JADX INFO: renamed from: o */
    protected boolean mo130637o() {
        byte[] bArrM131473b;
        C20422X4 c20422x4Mo131343a = this.f146466o.mo131343a();
        this.f146474w = c20422x4Mo131343a;
        boolean zM131981y = c20422x4Mo131343a.m131981y();
        boolean zM131423b = C20345U2.m131423b(this.f146474w.m131590D());
        if (!zM131981y || zM131423b) {
            return false;
        }
        m131320a(this.f146474w.m131590D());
        C20397W4.b bVar = this.f146469r;
        C20766k0 c20766k0 = this.f146467p;
        C20422X4 c20422x4 = this.f146474w;
        C20472Z4 c20472z4 = this.f146468q;
        C20052I8 c20052i8 = this.f146473v;
        bVar.getClass();
        byte[] bArrM131557a = new C20397W4(c20766k0, c20422x4, c20472z4, new C20716i4(c20052i8), new C20167Mn(1024, "diagnostic event name", AbstractC21193zm.m133544a()), new C20167Mn(204800, "diagnostic event value", AbstractC21193zm.m133544a()), new C20191Nm()).m131557a();
        try {
            this.f146471t.getClass();
            bArrM131473b = C20368V0.m131473b(bArrM131557a);
        } catch (Throwable unused) {
            bArrM131473b = null;
        }
        if (!C20345U2.m131420a(bArrM131473b)) {
            m131318a("Content-Encoding", "gzip");
            bArrM131557a = bArrM131473b;
        }
        mo131321a(bArrM131557a);
        return true;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20319T1
    /* JADX INFO: renamed from: p */
    public boolean mo131334p() {
        boolean zMo131334p = super.mo131334p();
        m131317a(this.f146470s.mo130849a());
        return zMo131334p;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20319T1
    /* JADX INFO: renamed from: r */
    public boolean mo130638r() {
        C21063v0.a aVarM131583B = m131583B();
        return aVarM131583B != null && "accepted".equals(aVarM131583B.f148930a);
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20319T1
    /* JADX INFO: renamed from: t */
    protected void mo130640t() {
    }
}
