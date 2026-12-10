package io.ktor.util.cio;

import io.ktor.utils.p391io.ByteReadChannel;
import io.ktor.utils.p391io.CoroutinesKt;
import java.io.File;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a/\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Ljava/io/File;", "", "start", "endInclusive", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Lio/ktor/utils/io/ByteReadChannel;", "a", "(Ljava/io/File;JJLkotlin/coroutines/CoroutineContext;)Lio/ktor/utils/io/ByteReadChannel;", "ktor-utils"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class FileChannelsKt {
    /* JADX INFO: renamed from: a */
    public static final ByteReadChannel m148175a(File file, long j3, long j4, CoroutineContext coroutineContext) {
        Intrinsics.m151744j(file, "<this>");
        Intrinsics.m151744j(coroutineContext, "coroutineContext");
        return CoroutinesKt.m148659e(CoroutineScopeKt.m158407a(coroutineContext), new CoroutineName("file-reader").plus(coroutineContext), false, new FileChannelsKt$readChannel$1(j3, j4, file.length(), file, null)).mo148637y();
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ ByteReadChannel m148176b(File file, long j3, long j4, CoroutineContext coroutineContext, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            j3 = 0;
        }
        long j5 = j3;
        if ((i3 & 2) != 0) {
            j4 = -1;
        }
        long j6 = j4;
        if ((i3 & 4) != 0) {
            coroutineContext = Dispatchers.m158454b();
        }
        return m148175a(file, j5, j6, coroutineContext);
    }
}
