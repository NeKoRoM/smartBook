package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.q3 */
/* JADX INFO: loaded from: classes10.dex */
public final class C24384q3 extends AbstractC23815U2 {
    public C24384q3(int i3, @NonNull String str, @NonNull PublicLogger publicLogger) {
        super(i3, str, publicLogger);
    }

    @NonNull
    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    public final String m145679a() {
        return this.f163900b;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23524Hm
    @Nullable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final byte[] mo144229a(@Nullable byte[] bArr) {
        if (bArr == null) {
            return bArr;
        }
        int length = bArr.length;
        int i3 = this.f163899a;
        if (length <= i3) {
            return bArr;
        }
        byte[] bArr2 = new byte[i3];
        System.arraycopy(bArr, 0, bArr2, 0, i3);
        this.f163901c.warning("\"%s\" %s exceeded limit of %d bytes", this.f163900b, bArr, Integer.valueOf(this.f163899a));
        return bArr2;
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: b */
    public final int m145681b() {
        return this.f163899a;
    }
}
