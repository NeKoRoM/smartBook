package io.ktor.utils.p391io;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aO\u0010\r\u001a\u00020\f*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032'\u0010\u000b\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0005¢\u0006\u0002\b\nø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u001aQ\u0010\u0011\u001a\u00020\f*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0010\u001a\u00020\u000f2'\u0010\u000b\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0005¢\u0006\u0002\b\nø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001aO\u0010\u0015\u001a\u00020\u0014*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032'\u0010\u000b\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0005¢\u0006\u0002\b\nø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001aQ\u0010\u0017\u001a\u00020\u0014*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0010\u001a\u00020\u000f2'\u0010\u000b\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0005¢\u0006\u0002\b\nø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001aa\u0010\u001d\u001a\u00020\u001c\"\b\b\u0000\u0010\u0019*\u00020\u0000*\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u000f2'\u0010\u000b\u001a#\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0005¢\u0006\u0002\b\nH\u0002ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001f"}, m150671d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Lio/ktor/utils/io/ByteChannel;", "channel", "Lkotlin/Function2;", "Lio/ktor/utils/io/ReaderScope;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "block", "Lio/ktor/utils/io/ReaderJob;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/CoroutineContext;Lio/ktor/utils/io/ByteChannel;Lkotlin/jvm/functions/Function2;)Lio/ktor/utils/io/ReaderJob;", "", "autoFlush", "c", "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/CoroutineContext;ZLkotlin/jvm/functions/Function2;)Lio/ktor/utils/io/ReaderJob;", "Lio/ktor/utils/io/WriterScope;", "Lio/ktor/utils/io/WriterJob;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/CoroutineContext;Lio/ktor/utils/io/ByteChannel;Lkotlin/jvm/functions/Function2;)Lio/ktor/utils/io/WriterJob;", "e", "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/CoroutineContext;ZLkotlin/jvm/functions/Function2;)Lio/ktor/utils/io/WriterJob;", "S", "context", "attachJob", "Lio/ktor/utils/io/ChannelJob;", "a", "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/CoroutineContext;Lio/ktor/utils/io/ByteChannel;ZLkotlin/jvm/functions/Function2;)Lio/ktor/utils/io/ChannelJob;", "ktor-io"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class CoroutinesKt {
    /* JADX INFO: renamed from: a */
    private static final ChannelJob m148655a(CoroutineScope coroutineScope, CoroutineContext coroutineContext, final ByteChannel byteChannel, boolean z2, Function2 function2) {
        Job jobM158294d = BuildersKt__Builders_commonKt.m158294d(coroutineScope, coroutineContext, null, new CoroutinesKt$launchChannel$job$1(z2, byteChannel, function2, (CoroutineDispatcher) coroutineScope.getCoroutineContext().get(CoroutineDispatcher.INSTANCE), null), 2, null);
        jobM158294d.mo148635r(new Function1<Throwable, Unit>() { // from class: io.ktor.utils.io.CoroutinesKt$launchChannel$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return Unit.f175455a;
            }

            public final void invoke(Throwable th) {
                byteChannel.mo148451f(th);
            }
        });
        return new ChannelJob(jobM158294d, byteChannel);
    }

    /* JADX INFO: renamed from: b */
    public static final ReaderJob m148656b(CoroutineScope coroutineScope, CoroutineContext coroutineContext, ByteChannel channel, Function2 block) {
        Intrinsics.m151744j(coroutineScope, "<this>");
        Intrinsics.m151744j(coroutineContext, "coroutineContext");
        Intrinsics.m151744j(channel, "channel");
        Intrinsics.m151744j(block, "block");
        return m148655a(coroutineScope, coroutineContext, channel, false, block);
    }

    /* JADX INFO: renamed from: c */
    public static final ReaderJob m148657c(CoroutineScope coroutineScope, CoroutineContext coroutineContext, boolean z2, Function2 block) {
        Intrinsics.m151744j(coroutineScope, "<this>");
        Intrinsics.m151744j(coroutineContext, "coroutineContext");
        Intrinsics.m151744j(block, "block");
        return m148655a(coroutineScope, coroutineContext, ByteChannelKt.m148487a(z2), true, block);
    }

    /* JADX INFO: renamed from: d */
    public static final WriterJob m148658d(CoroutineScope coroutineScope, CoroutineContext coroutineContext, ByteChannel channel, Function2 block) {
        Intrinsics.m151744j(coroutineScope, "<this>");
        Intrinsics.m151744j(coroutineContext, "coroutineContext");
        Intrinsics.m151744j(channel, "channel");
        Intrinsics.m151744j(block, "block");
        return m148655a(coroutineScope, coroutineContext, channel, false, block);
    }

    /* JADX INFO: renamed from: e */
    public static final WriterJob m148659e(CoroutineScope coroutineScope, CoroutineContext coroutineContext, boolean z2, Function2 block) {
        Intrinsics.m151744j(coroutineScope, "<this>");
        Intrinsics.m151744j(coroutineContext, "coroutineContext");
        Intrinsics.m151744j(block, "block");
        return m148655a(coroutineScope, coroutineContext, ByteChannelKt.m148487a(z2), true, block);
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ WriterJob m148660f(CoroutineScope coroutineScope, CoroutineContext coroutineContext, ByteChannel byteChannel, Function2 function2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.f175698b;
        }
        return m148658d(coroutineScope, coroutineContext, byteChannel, function2);
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ WriterJob m148661g(CoroutineScope coroutineScope, CoroutineContext coroutineContext, boolean z2, Function2 function2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.f175698b;
        }
        if ((i3 & 2) != 0) {
            z2 = false;
        }
        return m148659e(coroutineScope, coroutineContext, z2, function2);
    }
}
