package io.ktor.network.tls.platform;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u001b\u0010\u0004\u001a\u00020\u00008@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0001\u0010\u0003¨\u0006\u0005"}, m150671d2 = {"Lio/ktor/network/tls/platform/PlatformVersion;", "a", "Lkotlin/Lazy;", "()Lio/ktor/network/tls/platform/PlatformVersion;", "platformVersion", "ktor-network-tls"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class PlatformVersionKt {

    /* JADX INFO: renamed from: a */
    private static final Lazy f169056a = LazyKt.m150666b(new Function0<PlatformVersion>() { // from class: io.ktor.network.tls.platform.PlatformVersionKt$platformVersion$2
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final PlatformVersion invoke() {
            PlatformVersion.Companion companion = PlatformVersion.INSTANCE;
            String property = System.getProperty("java.version");
            Intrinsics.m151743i(property, "getProperty(\"java.version\")");
            return companion.m148013a(property);
        }
    });

    /* JADX INFO: renamed from: a */
    public static final PlatformVersion m148014a() {
        return (PlatformVersion) f169056a.getValue();
    }
}
