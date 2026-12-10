package io.ktor.utils.p391io.jvm.javaio;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\bÂ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m150671d2 = {"Lio/ktor/utils/io/jvm/javaio/ProhibitParking;", "Lio/ktor/utils/io/jvm/javaio/Parking;", "Ljava/lang/Thread;", "<init>", "()V", "", "c", "()Ljava/lang/Void;", "", "timeNanos", "", "a", "(J)V", "token", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/Thread;)V", "ktor-io"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
final class ProhibitParking implements Parking<Thread> {

    /* JADX INFO: renamed from: a */
    public static final ProhibitParking f170284a = new ProhibitParking();

    private ProhibitParking() {
    }

    /* JADX INFO: renamed from: c */
    private final Void m149161c() {
        throw new UnsupportedOperationException("Parking is prohibited on this thread. Most likely you are using blocking operation on the wrong thread/dispatcher that doesn't allow blocking. Consider wrapping you blocking code withContext(Dispatchers.IO) {...}.");
    }

    @Override // io.ktor.utils.p391io.jvm.javaio.Parking
    /* JADX INFO: renamed from: a */
    public void mo149153a(long timeNanos) {
        m149161c();
        throw new KotlinNothingValueException();
    }

    @Override // io.ktor.utils.p391io.jvm.javaio.Parking
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void mo149154b(Thread token) {
        Intrinsics.m151744j(token, "token");
        DefaultParking.f170262a.mo149154b(token);
    }
}
