package io.appmetrica.analytics.identifiers.impl;

import android.content.Context;
import android.os.Parcel;
import androidx.annotation.VisibleForTesting;
import io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.identifiers.impl.q */
/* JADX INFO: loaded from: classes4.dex */
public final class C23324q implements InterfaceC23309b {

    /* JADX INFO: renamed from: a */
    public final C23313f f162927a;

    public C23324q() {
        this(new C23313f(AbstractC23325r.f162928a, C23323p.f162926a, "yandex"));
    }

    @VisibleForTesting
    public C23324q(@NotNull C23313f c23313f) {
        this.f162927a = c23313f;
    }

    @Override // io.appmetrica.analytics.identifiers.impl.InterfaceC23309b
    @NotNull
    /* JADX INFO: renamed from: a */
    public final C23310c mo143920a(@NotNull Context context) {
        C23310c c23310c;
        try {
            try {
                try {
                    try {
                        C23310c c23310cM143930b = m143930b(context);
                        try {
                            this.f162927a.m143923b(context);
                            return c23310cM143930b;
                        } catch (Throwable unused) {
                            return c23310cM143930b;
                        }
                    } catch (C23314g e3) {
                        String message = e3.getMessage();
                        if (message == null) {
                            message = "unknown exception while binding yandex adv_id service";
                        }
                        c23310c = new C23310c(IdentifierStatus.IDENTIFIER_PROVIDER_UNAVAILABLE, null, message, 2);
                        this.f162927a.m143923b(context);
                        return c23310c;
                    }
                } catch (C23319l e4) {
                    String message2 = e4.getMessage();
                    if (message2 == null) {
                        message2 = "No yandex adv_id service";
                    }
                    c23310c = new C23310c(IdentifierStatus.IDENTIFIER_PROVIDER_UNAVAILABLE, null, message2, 2);
                    this.f162927a.m143923b(context);
                    return c23310c;
                } catch (Throwable th) {
                    C23310c c23310c2 = new C23310c(IdentifierStatus.UNKNOWN, null, "exception while fetching yandex adv_id: " + th.getMessage(), 2);
                    try {
                        this.f162927a.m143923b(context);
                    } catch (Throwable unused2) {
                    }
                    return c23310c2;
                }
            } catch (Throwable unused3) {
                return c23310c;
            }
        } catch (Throwable th2) {
            try {
                this.f162927a.m143923b(context);
            } catch (Throwable unused4) {
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public final C23310c m143930b(Context context) {
        C23326s c23326s = (C23326s) ((InterfaceC23328u) this.f162927a.m143922a(context));
        c23326s.getClass();
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.yandex.android.advid.service.YandexAdvIdInterface");
            c23326s.f162929a.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            String string = parcelObtain2.readString();
            parcelObtain2.recycle();
            parcelObtain.recycle();
            Parcel parcelObtain3 = Parcel.obtain();
            Parcel parcelObtain4 = Parcel.obtain();
            try {
                parcelObtain3.writeInterfaceToken("com.yandex.android.advid.service.YandexAdvIdInterface");
                c23326s.f162929a.transact(2, parcelObtain3, parcelObtain4, 0);
                parcelObtain4.readException();
                return new C23310c(IdentifierStatus.OK, new C23308a("yandex", string, Boolean.valueOf(parcelObtain4.readInt() != 0)), null, 4);
            } finally {
                parcelObtain4.recycle();
                parcelObtain3.recycle();
            }
        } catch (Throwable th) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            throw th;
        }
    }
}
