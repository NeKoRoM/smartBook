package ru.yoomoney.sdk.kassa.payments.contract.p468di;

import com.json.C14170v8;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.security.KeyStoreException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.p400io.CloseableKt;
import ru.yoomoney.sdk.kassa.payments.extensions.C27268i;
import ru.yoomoney.sdk.kassa.payments.secure.C27720a;
import ru.yoomoney.sdk.kassa.payments.secure.C27724e;
import ru.yoomoney.sdk.kassa.payments.secure.C27725f;
import ru.yoomoney.sdk.kassa.payments.secure.C27727h;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.di.a */
/* JADX INFO: loaded from: classes8.dex */
public final class C27103a extends Lambda implements Function0<Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C27727h f192068g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C27720a f192069h;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ C27725f f192070i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C27724e f192071j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27103a(C27727h c27727h, C27720a c27720a, C27725f c27725f, C27724e c27724e) {
        super(0);
        this.f192068g = c27727h;
        this.f192069h = c27720a;
        this.f192070i = c27725f;
        this.f192071j = c27724e;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws KeyStoreException, FileNotFoundException {
        C27727h c27727h = this.f192068g;
        c27727h.getClass();
        Intrinsics.m151744j("cipherIv", C14170v8.h.f104159W);
        C27268i.m167005a(c27727h.f193778a);
        C27720a c27720a = this.f192069h;
        c27720a.getClass();
        Intrinsics.m151744j("cipherKey", C14170v8.h.f104159W);
        c27720a.f193770d.deleteEntry("cipherKey");
        FileOutputStream fileOutputStreamOpenFileOutput = c27720a.f193767a.openFileOutput(c27720a.f193768b, 0);
        try {
            c27720a.f193770d.store(fileOutputStreamOpenFileOutput, c27720a.f193769c);
            Unit unit = Unit.f175455a;
            CloseableKt.m151481a(fileOutputStreamOpenFileOutput, null);
            this.f192070i.m167142b();
            this.f192071j.m167142b();
            return Unit.f175455a;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.m151481a(fileOutputStreamOpenFileOutput, th);
                throw th2;
            }
        }
    }
}
