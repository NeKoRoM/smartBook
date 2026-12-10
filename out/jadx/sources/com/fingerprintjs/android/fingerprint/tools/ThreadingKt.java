package com.fingerprintjs.android.fingerprint.tools;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a4\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\"\u001c\u0010\f\u001a\n \t*\u0004\u0018\u00010\b0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\r"}, m150671d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "timeoutMillis", "Lkotlin/Function0;", "block", "Lkotlin/Result;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(JLkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "a", "Ljava/util/concurrent/ExecutorService;", "executor", "fingerprint_release"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ThreadingKt {

    /* JADX INFO: renamed from: a */
    private static final ExecutorService f72444a = Executors.newCachedThreadPool();

    /* JADX INFO: renamed from: b */
    public static final Object m66475b(long j3, final Function0 block) {
        Intrinsics.m151744j(block, "block");
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        try {
            Future<?> futureSubmit = f72444a.submit(new Runnable() { // from class: com.fingerprintjs.android.fingerprint.tools.a
                @Override // java.lang.Runnable
                public final void run() {
                    ThreadingKt.m66476c(objectRef, block, countDownLatch);
                }
            });
            if (countDownLatch.await(j3, TimeUnit.MILLISECONDS)) {
                Result.Companion companion = Result.INSTANCE;
                return Result.m150685b(objectRef.f175969b);
            }
            futureSubmit.cancel(true);
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m150685b(ResultKt.m150694a(new TimeoutException()));
        } catch (RejectedExecutionException e3) {
            Result.Companion companion3 = Result.INSTANCE;
            return Result.m150685b(ResultKt.m150694a(e3));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m66476c(Ref.ObjectRef res, Function0 block, CountDownLatch countDownLatch) {
        Intrinsics.m151744j(res, "$res");
        Intrinsics.m151744j(block, "$block");
        Intrinsics.m151744j(countDownLatch, "$countDownLatch");
        res.f175969b = block.invoke();
        countDownLatch.countDown();
    }
}
