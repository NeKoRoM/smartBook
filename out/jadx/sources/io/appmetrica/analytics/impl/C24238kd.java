package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import io.appmetrica.analytics.ndkcrashesapi.internal.NativeCrash;
import io.appmetrica.analytics.ndkcrashesapi.internal.NativeCrashHandler;
import io.appmetrica.analytics.ndkcrashesapi.internal.NativeCrashSource;
import java.io.File;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.kd */
/* JADX INFO: loaded from: classes4.dex */
public final class C24238kd implements NativeCrashHandler {

    /* JADX INFO: renamed from: a */
    public final C24319ng f165193a;

    /* JADX INFO: renamed from: b */
    public final Function1 f165194b;

    public C24238kd(@NotNull C24319ng c24319ng, @NotNull Function1<? super String, Unit> function1) {
        this.f165193a = c24319ng;
        this.f165194b = function1;
    }

    /* JADX INFO: renamed from: a */
    public static final void m145397a(C24238kd c24238kd, NativeCrash nativeCrash, File file) {
        c24238kd.f165194b.invoke(nativeCrash.getIo.appmetrica.analytics.networktasks.internal.CommonUrlParts.UUID java.lang.String());
    }

    /* JADX INFO: renamed from: b */
    public static final void m145398b(C24238kd c24238kd, NativeCrash nativeCrash, File file) {
        c24238kd.f165194b.invoke(nativeCrash.getIo.appmetrica.analytics.networktasks.internal.CommonUrlParts.UUID java.lang.String());
    }

    /* JADX INFO: renamed from: a */
    public final void m145399a(@NotNull List<NativeCrash> list) {
        C24537w0 c24537w0;
        for (final NativeCrash nativeCrash : list) {
            try {
                NativeCrashSource source = nativeCrash.getSource();
                String handlerVersion = nativeCrash.getHandlerVersion();
                String str = nativeCrash.getIo.appmetrica.analytics.networktasks.internal.CommonUrlParts.UUID java.lang.String();
                String dumpFile = nativeCrash.getDumpFile();
                long creationTime = nativeCrash.getCreationTime();
                C24563x0 c24563x0M145969a = C24589y0.m145969a(nativeCrash.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String());
                Intrinsics.m151741g(c24563x0M145969a);
                c24537w0 = new C24537w0(source, handlerVersion, str, dumpFile, creationTime, c24563x0M145969a);
            } catch (Throwable unused) {
                c24537w0 = null;
            }
            if (c24537w0 != null) {
                C24319ng c24319ng = this.f165193a;
                Consumer consumer = new Consumer() { // from class: io.appmetrica.analytics.impl.ap
                    @Override // io.appmetrica.analytics.coreapi.internal.backport.Consumer
                    public final void consume(Object obj) {
                        C24238kd.m145398b(this.f164373a, nativeCrash, (File) obj);
                    }
                };
                c24319ng.getClass();
                c24319ng.m145589a(c24537w0, consumer, new C24267lg(c24537w0));
            } else {
                this.f165194b.invoke(nativeCrash.getIo.appmetrica.analytics.networktasks.internal.CommonUrlParts.UUID java.lang.String());
            }
        }
    }

    @Override // io.appmetrica.analytics.ndkcrashesapi.internal.NativeCrashHandler
    public final void newCrash(@NotNull final NativeCrash nativeCrash) {
        C24537w0 c24537w0;
        try {
            NativeCrashSource source = nativeCrash.getSource();
            String handlerVersion = nativeCrash.getHandlerVersion();
            String str = nativeCrash.getIo.appmetrica.analytics.networktasks.internal.CommonUrlParts.UUID java.lang.String();
            String dumpFile = nativeCrash.getDumpFile();
            long creationTime = nativeCrash.getCreationTime();
            C24563x0 c24563x0M145969a = C24589y0.m145969a(nativeCrash.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String());
            Intrinsics.m151741g(c24563x0M145969a);
            c24537w0 = new C24537w0(source, handlerVersion, str, dumpFile, creationTime, c24563x0M145969a);
        } catch (Throwable unused) {
            c24537w0 = null;
        }
        if (c24537w0 == null) {
            this.f165194b.invoke(nativeCrash.getIo.appmetrica.analytics.networktasks.internal.CommonUrlParts.UUID java.lang.String());
            return;
        }
        C24319ng c24319ng = this.f165193a;
        Consumer consumer = new Consumer() { // from class: io.appmetrica.analytics.impl.bp
            @Override // io.appmetrica.analytics.coreapi.internal.backport.Consumer
            public final void consume(Object obj) {
                C24238kd.m145397a(this.f164453a, nativeCrash, (File) obj);
            }
        };
        c24319ng.getClass();
        c24319ng.m145589a(c24537w0, consumer, new C24241kg(c24537w0));
    }
}
