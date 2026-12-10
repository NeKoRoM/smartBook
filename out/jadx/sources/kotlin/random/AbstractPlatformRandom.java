package kotlin.random;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\u0007J\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u001c8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, m150671d2 = {"Lkotlin/random/AbstractPlatformRandom;", "Lkotlin/random/Random;", "<init>", "()V", "", "bitCount", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)I", "i", "()I", "until", "j", "", "m", "()J", "", "c", "()Z", "", "f", "()D", "", "g", "()F", "", "array", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "([B)[B", "Ljava/util/Random;", TtmlNode.TAG_P, "()Ljava/util/Random;", "impl", "kotlin-stdlib"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public abstract class AbstractPlatformRandom extends Random {
    @Override // kotlin.random.Random
    /* JADX INFO: renamed from: b */
    public int mo151835b(int bitCount) {
        return RandomKt.m151856f(mo151843p().nextInt(), bitCount);
    }

    @Override // kotlin.random.Random
    /* JADX INFO: renamed from: c */
    public boolean mo151836c() {
        return mo151843p().nextBoolean();
    }

    @Override // kotlin.random.Random
    /* JADX INFO: renamed from: d */
    public byte[] mo151837d(byte[] array) {
        Intrinsics.m151744j(array, "array");
        mo151843p().nextBytes(array);
        return array;
    }

    @Override // kotlin.random.Random
    /* JADX INFO: renamed from: f */
    public double mo151838f() {
        return mo151843p().nextDouble();
    }

    @Override // kotlin.random.Random
    /* JADX INFO: renamed from: g */
    public float mo151839g() {
        return mo151843p().nextFloat();
    }

    @Override // kotlin.random.Random
    /* JADX INFO: renamed from: i */
    public int mo151840i() {
        return mo151843p().nextInt();
    }

    @Override // kotlin.random.Random
    /* JADX INFO: renamed from: j */
    public int mo151841j(int until) {
        return mo151843p().nextInt(until);
    }

    @Override // kotlin.random.Random
    /* JADX INFO: renamed from: m */
    public long mo151842m() {
        return mo151843p().nextLong();
    }

    /* JADX INFO: renamed from: p */
    public abstract java.util.Random mo151843p();
}
