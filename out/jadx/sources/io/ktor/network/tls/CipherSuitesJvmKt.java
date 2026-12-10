package io.ktor.network.tls;

import io.ktor.network.tls.platform.PlatformVersionKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lio/ktor/network/tls/CipherSuite;", "", "a", "(Lio/ktor/network/tls/CipherSuite;)Z", "ktor-network-tls"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class CipherSuitesJvmKt {
    /* JADX INFO: renamed from: a */
    public static final boolean m147775a(CipherSuite cipherSuite) {
        Intrinsics.m151744j(cipherSuite, "<this>");
        String major = PlatformVersionKt.m148014a().getMajor();
        int iHashCode = major.hashCode();
        if (iHashCode != 46676283) {
            if (iHashCode != 46677244) {
                if (iHashCode == 46678205 && major.equals("1.8.0") && PlatformVersionKt.m148014a().getMinor() < 161 && cipherSuite.getKeyStrength() > 128) {
                    return false;
                }
            } else if (major.equals("1.7.0") && PlatformVersionKt.m148014a().getMinor() < 171 && cipherSuite.getKeyStrength() > 128) {
                return false;
            }
        } else if (major.equals("1.6.0") && PlatformVersionKt.m148014a().getMinor() < 181 && cipherSuite.getKeyStrength() > 128) {
            return false;
        }
        return true;
    }
}
