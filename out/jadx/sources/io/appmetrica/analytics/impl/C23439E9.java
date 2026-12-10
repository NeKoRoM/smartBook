package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.parsing.JsonUtils;
import io.appmetrica.analytics.coreutils.internal.time.TimeProvider;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import java.util.Map;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.E9 */
/* JADX INFO: loaded from: classes6.dex */
public final class C23439E9 extends AbstractC24188ig {

    /* JADX INFO: renamed from: b */
    public final C23463F9 f163157b;

    public C23439E9(@NotNull C24123g5 c24123g5, @NotNull TimeProvider timeProvider) {
        super(c24123g5);
        this.f163157b = new C23463F9(c24123g5, timeProvider);
    }

    @Override // io.appmetrica.analytics.impl.AbstractC24188ig
    /* JADX INFO: renamed from: a */
    public final boolean mo144091a(@NotNull C23794T5 c23794t5) {
        long jOptLong;
        C23463F9 c23463f9 = this.f163157b;
        C24598y9 c24598y9 = c23463f9.f163223a.m145182t().f164896C;
        Long lValueOf = c24598y9 != null ? Long.valueOf(c24598y9.f165994a) : null;
        if (lValueOf != null) {
            C24482tn c24482tn = c23463f9.f163223a.f164858v;
            synchronized (c24482tn) {
                jOptLong = c24482tn.f165794a.m145906a().optLong("external_attribution_window_start", -1L);
            }
            if (jOptLong < 0) {
                jOptLong = c23463f9.f163224b.currentTimeMillis();
                c23463f9.f163223a.f164858v.m145852a(jOptLong);
            }
            if (c23463f9.f163224b.currentTimeMillis() - jOptLong <= lValueOf.longValue()) {
                C24572x9 c24572x9 = (C24572x9) MessageNano.mergeFrom(new C24572x9(), c23794t5.getValueBytes());
                int i3 = c24572x9.f165956a;
                String str = new String(c24572x9.f165957b, Charsets.UTF_8);
                String str2 = this.f163157b.f163223a.f164839c.m145588j().get(Integer.valueOf(i3));
                if (str2 != null) {
                    try {
                        if (JsonUtils.isEqualTo(new JSONObject(str), new JSONObject(str2))) {
                            this.f165063a.f164850n.info("Ignoring attribution of type `" + AbstractC23511H9.m144215a(i3) + "` with value `" + str + "` since it is not new", new Object[0]);
                            return true;
                        }
                    } catch (Throwable unused) {
                    }
                }
                C23463F9 c23463f10 = this.f163157b;
                Map<Integer, String> mapM145588j = c23463f10.f163223a.f164839c.m145588j();
                mapM145588j.put(Integer.valueOf(i3), str);
                c23463f10.f163223a.f164839c.m145576a(mapM145588j);
                this.f165063a.f164850n.info("Handling attribution of type `" + AbstractC23511H9.m144215a(i3) + '`', new Object[0]);
                return false;
            }
        }
        this.f165063a.f164850n.info("Ignoring attribution since out of collecting interval", new Object[0]);
        return true;
    }
}
