package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.coreapi.internal.control.DataSendingRestrictionController;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import java.util.HashSet;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.E6 */
/* JADX INFO: loaded from: classes11.dex */
public final class C23436E6 implements DataSendingRestrictionController {

    /* JADX INFO: renamed from: a */
    public final InterfaceC23386C6 f163147a;

    /* JADX INFO: renamed from: b */
    public Boolean f163148b;

    /* JADX INFO: renamed from: c */
    public final HashSet f163149c = new HashSet();

    /* JADX INFO: renamed from: d */
    public final HashSet f163150d = new HashSet();

    public C23436E6(@NonNull InterfaceC23386C6 interfaceC23386C6) {
        this.f163147a = interfaceC23386C6;
        this.f163148b = ((C23411D6) interfaceC23386C6).m144060a();
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m144088a(@Nullable Boolean bool) {
        try {
            if (AbstractC24168hn.m145264a(bool) || this.f163148b == null) {
                boolean zEquals = Boolean.FALSE.equals(bool);
                this.f163148b = Boolean.valueOf(zEquals);
                ((C23411D6) this.f163147a).f163096a.m145721b(zEquals).m145629b();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m144089a(@NonNull String str, @Nullable Boolean bool) {
        try {
            if (AbstractC24168hn.m145264a(bool) || (!this.f163150d.contains(str) && !this.f163149c.contains(str))) {
                if (((Boolean) WrapUtils.getOrDefault(bool, Boolean.TRUE)).booleanValue()) {
                    this.f163150d.add(str);
                    this.f163149c.remove(str);
                } else {
                    this.f163149c.add(str);
                    this.f163150d.remove(str);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // io.appmetrica.analytics.coreapi.internal.control.DataSendingRestrictionController
    public final boolean isRestrictedForBackgroundDataCollection() {
        Boolean bool = this.f163148b;
        if (bool == null) {
            return !this.f163149c.isEmpty() || this.f163150d.isEmpty();
        }
        return bool.booleanValue();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.control.DataSendingRestrictionController
    public final synchronized boolean isRestrictedForReporter() {
        boolean zBooleanValue;
        try {
            Boolean bool = this.f163148b;
            if (bool == null) {
                zBooleanValue = this.f163150d.isEmpty() && this.f163149c.isEmpty();
            } else {
                zBooleanValue = bool.booleanValue();
            }
        } catch (Throwable th) {
            throw th;
        }
        return zBooleanValue;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.control.DataSendingRestrictionController
    public final synchronized boolean isRestrictedForSdk() {
        Boolean bool;
        try {
            bool = this.f163148b;
        } catch (Throwable th) {
            throw th;
        }
        return bool == null ? this.f163150d.isEmpty() : bool.booleanValue();
    }
}
