package io.ktor.util;

import io.ktor.utils.p391io.ByteWriteChannel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, m150671d2 = {"<anonymous>", "", "it", "", "invoke"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
final class ByteChannelsKt$copyToBoth$2 extends Lambda implements Function1<Throwable, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ ByteWriteChannel f169106g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ ByteWriteChannel f169107h;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return Unit.f175455a;
    }

    public final void invoke(Throwable th) {
        if (th == null) {
            return;
        }
        this.f169106g.mo148451f(th);
        this.f169107h.mo148451f(th);
    }
}
