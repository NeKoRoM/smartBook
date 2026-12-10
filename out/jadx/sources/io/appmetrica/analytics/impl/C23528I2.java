package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ExternalAttribution;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.I2 */
/* JADX INFO: loaded from: classes6.dex */
public class C23528I2 implements ExternalAttribution {

    /* JADX INFO: renamed from: a */
    public final C24572x9 f163363a;

    public C23528I2(@NotNull C24572x9 c24572x9) {
        this.f163363a = c24572x9;
    }

    @Override // io.appmetrica.analytics.ExternalAttribution
    @NotNull
    public final byte[] toBytes() {
        return MessageNano.toByteArray(this.f163363a);
    }

    @NotNull
    public final String toString() {
        return "ExternalAttribution(type=`" + AbstractC23511H9.m144215a(this.f163363a.f165956a) + "`value=`" + new String(this.f163363a.f165957b, Charsets.UTF_8) + "`)";
    }
}
