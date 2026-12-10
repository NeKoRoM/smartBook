package io.ktor.util;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.NonCancellable;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import org.slf4j.LoggerFactory;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u00008\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u000f\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001d\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\b\u0010\t\"\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f\" \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0001\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0014\u0010\u0015\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0014\"\u001a\u0010\u001a\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u0012\u0004\b\u0019\u0010\u0002¨\u0006\u001b"}, m150671d2 = {"", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()V", "Ljava/security/SecureRandom;", "f", "()Ljava/security/SecureRandom;", "", "name", "c", "(Ljava/lang/String;)Ljava/security/SecureRandom;", "", "a", "Ljava/util/List;", "SECURE_RANDOM_PROVIDERS", "Lkotlinx/coroutines/channels/Channel;", "Lkotlinx/coroutines/channels/Channel;", "e", "()Lkotlinx/coroutines/channels/Channel;", "seedChannel", "Lkotlinx/coroutines/CoroutineName;", "Lkotlinx/coroutines/CoroutineName;", "NonceGeneratorCoroutineName", "Lkotlinx/coroutines/Job;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlinx/coroutines/Job;", "getNonceGeneratorJob$annotations", "nonceGeneratorJob", "ktor-utils"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class NonceKt {

    /* JADX INFO: renamed from: a */
    private static final List f169212a = kotlin.collections.CollectionsKt.m151045q("NativePRNGNonBlocking", "WINDOWS-PRNG", "DRBG");

    /* JADX INFO: renamed from: b */
    private static final Channel f169213b = ChannelKt.m158891b(1024, null, null, 6, null);

    /* JADX INFO: renamed from: c */
    private static final CoroutineName f169214c;

    /* JADX INFO: renamed from: d */
    private static final Job f169215d;

    static {
        CoroutineName coroutineName = new CoroutineName("nonce-generator");
        f169214c = coroutineName;
        f169215d = BuildersKt.m158284c(GlobalScope.f180758b, Dispatchers.m158454b().plus(NonCancellable.f180804b).plus(coroutineName), CoroutineStart.LAZY, new NonceKt$nonceGeneratorJob$1(null));
    }

    /* JADX INFO: renamed from: b */
    public static final void m148133b() {
        f169215d.start();
    }

    /* JADX INFO: renamed from: c */
    private static final SecureRandom m148134c(String str) {
        try {
            return str != null ? SecureRandom.getInstance(str) : new SecureRandom();
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    static /* synthetic */ SecureRandom m148135d(String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = null;
        }
        return m148134c(str);
    }

    /* JADX INFO: renamed from: e */
    public static final Channel m148136e() {
        return f169213b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final SecureRandom m148137f() {
        SecureRandom secureRandomM148134c;
        String property = System.getProperty("io.ktor.random.secure.random.provider");
        if (property != null && (secureRandomM148134c = m148134c(property)) != null) {
            return secureRandomM148134c;
        }
        Iterator it = f169212a.iterator();
        while (it.hasNext()) {
            SecureRandom secureRandomM148134c2 = m148134c((String) it.next());
            if (secureRandomM148134c2 != null) {
                return secureRandomM148134c2;
            }
        }
        LoggerFactory.m165260j("io.ktor.util.random").mo165250n("None of the " + kotlin.collections.CollectionsKt.m151091E0(f169212a, ", ", null, null, 0, null, null, 62, null) + " found, fallback to default");
        SecureRandom secureRandomM148135d = m148135d(null, 1, null);
        if (secureRandomM148135d != null) {
            return secureRandomM148135d;
        }
        throw new IllegalStateException("No SecureRandom implementation found");
    }
}
